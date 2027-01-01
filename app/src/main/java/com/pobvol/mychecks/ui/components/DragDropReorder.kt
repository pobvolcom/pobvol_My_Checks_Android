/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.lazy.LazyListItemInfo
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

/**
 * Lightweight item geometry snapshot used by [computeDragSwap] so the swap logic
 * stays pure and directly unit-testable.
 */
data class DragItemBounds(
    val index: Int,
    val offset: Int,
    val size: Int,
)

/**
 * Result of a drag swap calculation: the [targetIndex] to move the dragged item to
 * and the [offsetAdjustment] to subtract from the current drag translation so the
 * card stays visually glued beneath the user's finger.
 */
data class DragSwapResult(
    val targetIndex: Int,
    val offsetAdjustment: Float,
)

/**
 * Returns a new list with the element at [fromIndex] moved to [toIndex].
 * Returns the original list unchanged if either index is out of bounds or equal.
 */
fun <T> moveItemInList(list: List<T>, fromIndex: Int, toIndex: Int): List<T> {
    if (fromIndex == toIndex) return list
    if (fromIndex !in list.indices || toIndex !in list.indices) return list
    val mutable = list.toMutableList()
    val moved = mutable.removeAt(fromIndex)
    mutable.add(toIndex, moved)
    return mutable
}

/**
 * Determines whether the currently dragged item should swap with an adjacent item,
 * and computes the exact layout-offset delta to subtract from `draggedDistance`
 * so variable-height cards never jump or oscillate.
 *
 * @param currentItem Layout bounds of the dragged item at its current index.
 * @param draggedDistance Current vertical translation applied to the dragged item.
 * @param visibleItems Layout bounds of all currently visible items in the list.
 * @param dragDeltaY Signed direction of motion (> 0 moving down, < 0 moving up, 0 idle).
 */
fun computeDragSwap(
    currentItem: DragItemBounds,
    draggedDistance: Float,
    visibleItems: List<DragItemBounds>,
    dragDeltaY: Float,
): DragSwapResult? {
    if (dragDeltaY == 0f) return null

    val draggedTop = currentItem.offset + draggedDistance
    val draggedBottom = draggedTop + currentItem.size

    if (dragDeltaY > 0f) {
        val nextItem = visibleItems.firstOrNull { it.index == currentItem.index + 1 } ?: return null
        val targetCenter = nextItem.offset + nextItem.size / 2f
        if (draggedBottom > targetCenter) {
            val newOffset = nextItem.offset + nextItem.size - currentItem.size
            val adjustment = (newOffset - currentItem.offset).toFloat()
            return DragSwapResult(
                targetIndex = nextItem.index,
                offsetAdjustment = adjustment,
            )
        }
    } else {
        val prevItem = visibleItems.firstOrNull { it.index == currentItem.index - 1 } ?: return null
        val targetCenter = prevItem.offset + prevItem.size / 2f
        if (draggedTop < targetCenter) {
            val newOffset = prevItem.offset
            val adjustment = (newOffset - currentItem.offset).toFloat()
            return DragSwapResult(
                targetIndex = prevItem.index,
                offsetAdjustment = adjustment,
            )
        }
    }

    return null
}

/**
 * Holds interactive long-press drag-and-drop reordering state for a [LazyListState],
 * including live local list reordering, haptic feedback, edge auto-scrolling, and
 * flicker-free persistence handoff on drop.
 */
@Stable
class ReorderableLazyListState<T>(
    initialItems: List<T>,
    val lazyListState: LazyListState,
    private val itemKey: (T) -> Any,
    private val coroutineScope: CoroutineScope,
    private val hapticFeedback: HapticFeedback,
    private val edgeThresholdPx: Float,
    private val maxAutoScrollSpeedPxPerSec: Float,
    private val onCommitReorder: (List<T>) -> Unit,
) {
    var displayItems by mutableStateOf(initialItems)
        private set

    var draggedItemKey by mutableStateOf<Any?>(null)
        private set

    var draggedDistance by mutableFloatStateOf(0f)
        private set

    private var initialOrderKeys: List<Any>? = null
    private var pendingCommittedKeys by mutableStateOf<List<Any>?>(null)
    private var autoScrollJob: Job? = null

    val isDragging: Boolean
        get() = draggedItemKey != null

    fun isItemDragged(key: Any): Boolean = draggedItemKey == key

    internal fun syncExternalItems(externalItems: List<T>) {
        if (isDragging) return
        val pending = pendingCommittedKeys
        if (pending != null) {
            val externalKeys = externalItems.map(itemKey)
            if (externalKeys == pending || externalKeys.toSet() != pending.toSet()) {
                pendingCommittedKeys = null
                displayItems = externalItems
            }
            return
        }
        displayItems = externalItems
    }

    internal fun clearPendingCommitAndSync(externalItems: List<T>) {
        pendingCommittedKeys = null
        if (!isDragging) {
            displayItems = externalItems
        }
    }

    internal val currentPendingCommittedKeys: List<Any>?
        get() = pendingCommittedKeys

    fun onDragStart(offset: Offset) {
        if (displayItems.size < 2) return
        val layoutInfo = lazyListState.layoutInfo
        val touchInContentSpace = offset.y + layoutInfo.viewportStartOffset
        val hitItem = layoutInfo.visibleItemsInfo.firstOrNull { info ->
            touchInContentSpace >= info.offset && touchInContentSpace <= info.offset + info.size
        } ?: return

        val key = hitItem.key
        if (displayItems.none { itemKey(it) == key }) return

        draggedItemKey = key
        draggedDistance = 0f
        initialOrderKeys = displayItems.map(itemKey)
        hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
        startAutoScrollLoop()
    }

    fun onDrag(deltaY: Float) {
        if (!isDragging) return
        draggedDistance += deltaY
        checkAndPerformSwap(deltaY)
    }

    fun onDragEnd() {
        stopAutoScrollLoop()
        val initialKeys = initialOrderKeys
        val finalItems = displayItems
        val finalKeys = finalItems.map(itemKey)

        draggedItemKey = null
        draggedDistance = 0f
        initialOrderKeys = null

        if (initialKeys != null && finalKeys != initialKeys) {
            pendingCommittedKeys = finalKeys
            onCommitReorder(finalItems)
        }
    }

    fun onDragCancel() {
        stopAutoScrollLoop()
        val initialKeys = initialOrderKeys
        if (initialKeys != null) {
            val byKey = displayItems.associateBy(itemKey)
            val restored = initialKeys.mapNotNull { byKey[it] }
            if (restored.size == displayItems.size) {
                displayItems = restored
            }
        }
        draggedItemKey = null
        draggedDistance = 0f
        initialOrderKeys = null
    }

    private fun currentDraggedItemInfo(): LazyListItemInfo? {
        val key = draggedItemKey ?: return null
        return lazyListState.layoutInfo.visibleItemsInfo.firstOrNull { it.key == key }
    }

    private fun checkAndPerformSwap(directionY: Float) {
        val currentInfo = currentDraggedItemInfo() ?: return
        val visibleBounds = lazyListState.layoutInfo.visibleItemsInfo.map {
            DragItemBounds(index = it.index, offset = it.offset, size = it.size)
        }
        val currentBounds = DragItemBounds(
            index = currentInfo.index,
            offset = currentInfo.offset,
            size = currentInfo.size,
        )

        val swap = computeDragSwap(
            currentItem = currentBounds,
            draggedDistance = draggedDistance,
            visibleItems = visibleBounds,
            dragDeltaY = directionY,
        ) ?: return

        val fromIndex = currentBounds.index
        val toIndex = swap.targetIndex
        if (fromIndex !in displayItems.indices || toIndex !in displayItems.indices) return

        val wasAtTop = lazyListState.firstVisibleItemIndex == 0
        val topOffset = lazyListState.firstVisibleItemScrollOffset

        displayItems = moveItemInList(displayItems, fromIndex, toIndex)
        draggedDistance -= swap.offsetAdjustment
        hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)

        if (wasAtTop && (fromIndex == 0 || toIndex == 0)) {
            coroutineScope.launch {
                lazyListState.scrollToItem(0, topOffset)
            }
        }
    }

    private fun computeAutoScrollSpeedPxPerSec(): Float {
        val currentInfo = currentDraggedItemInfo() ?: return 0f
        val layoutInfo = lazyListState.layoutInfo
        val viewportStart = layoutInfo.viewportStartOffset.toFloat()
        val viewportEnd = layoutInfo.viewportEndOffset.toFloat()
        val draggedTop = currentInfo.offset + draggedDistance
        val draggedBottom = draggedTop + currentInfo.size

        return when {
            draggedTop < viewportStart + edgeThresholdPx && lazyListState.canScrollBackward -> {
                val ratio = ((viewportStart + edgeThresholdPx - draggedTop) / edgeThresholdPx)
                    .coerceIn(0f, 1f)
                -maxAutoScrollSpeedPxPerSec * ratio
            }

            draggedBottom > viewportEnd - edgeThresholdPx && lazyListState.canScrollForward -> {
                val ratio = ((draggedBottom - (viewportEnd - edgeThresholdPx)) / edgeThresholdPx)
                    .coerceIn(0f, 1f)
                maxAutoScrollSpeedPxPerSec * ratio
            }

            else -> 0f
        }
    }

    private fun startAutoScrollLoop() {
        autoScrollJob?.cancel()
        autoScrollJob = coroutineScope.launch {
            var lastFrameTimeNanos = 0L
            while (isActive && isDragging) {
                val frameTimeNanos = withFrameNanos { it }
                if (lastFrameTimeNanos != 0L) {
                    val deltaSec = ((frameTimeNanos - lastFrameTimeNanos) / 1_000_000_000f)
                        .coerceIn(0f, 0.05f)
                    val speedPxPerSec = computeAutoScrollSpeedPxPerSec()
                    if (speedPxPerSec != 0f) {
                        val requestedScroll = speedPxPerSec * deltaSec
                        val actualScrolled = lazyListState.scrollBy(requestedScroll)
                        if (actualScrolled != 0f) {
                            draggedDistance += actualScrolled
                            checkAndPerformSwap(actualScrolled)
                        }
                    }
                }
                lastFrameTimeNanos = frameTimeNanos
            }
        }
    }

    private fun stopAutoScrollLoop() {
        autoScrollJob?.cancel()
        autoScrollJob = null
    }
}

@Composable
fun <T> rememberReorderableLazyListState(
    items: List<T>,
    lazyListState: LazyListState,
    itemKey: (T) -> Any,
    onReorder: (List<T>) -> Unit,
): ReorderableLazyListState<T> {
    val coroutineScope = rememberCoroutineScope()
    val hapticFeedback = LocalHapticFeedback.current
    val density = LocalDensity.current
    val latestOnReorder by rememberUpdatedState(onReorder)
    val latestItemKey by rememberUpdatedState(itemKey)
    val latestItems by rememberUpdatedState(items)

    val edgeThresholdPx = with(density) { 80.dp.toPx() }
    val maxAutoScrollSpeedPxPerSec = with(density) { 640.dp.toPx() }

    val state = remember(lazyListState) {
        ReorderableLazyListState<T>(
            initialItems = items,
            lazyListState = lazyListState,
            itemKey = { latestItemKey(it) },
            coroutineScope = coroutineScope,
            hapticFeedback = hapticFeedback,
            edgeThresholdPx = edgeThresholdPx,
            maxAutoScrollSpeedPxPerSec = maxAutoScrollSpeedPxPerSec,
            onCommitReorder = { latestOnReorder(it) },
        )
    }

    // Synchronize external Room/ViewModel updates into displayItems when not actively dragging.
    LaunchedEffect(items, state.isDragging) {
        state.syncExternalItems(items)
    }

    // Safety net: if onReorder is a no-op (e.g. in previews), release pending lock after 600ms.
    LaunchedEffect(state.currentPendingCommittedKeys) {
        if (state.currentPendingCommittedKeys != null) {
            delay(600.milliseconds)
            state.clearPendingCommitAndSync(latestItems)
        }
    }

    return state
}

/**
 * Attaches long-press-and-drag gesture detection to a `LazyColumn` backed by [state].
 */
fun <T> Modifier.dragDropReorderContainer(
    state: ReorderableLazyListState<T>,
): Modifier = pointerInput(state) {
    detectDragGesturesAfterLongPress(
        onDragStart = { offset -> state.onDragStart(offset) },
        onDragEnd = { state.onDragEnd() },
        onDragCancel = { state.onDragCancel() },
        onDrag = { change, dragAmount ->
            if (state.isDragging) {
                change.consume()
                state.onDrag(dragAmount.y)
            }
        },
    )
}
