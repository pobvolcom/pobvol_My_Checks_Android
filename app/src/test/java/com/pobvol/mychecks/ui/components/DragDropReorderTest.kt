/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class DragDropReorderTest {

    @Test
    fun moveItemInList_movesDownAndUp() {
        val items = listOf("A", "B", "C", "D")

        assertEquals(listOf("B", "C", "A", "D"), moveItemInList(items, 0, 2))
        assertEquals(listOf("D", "A", "B", "C"), moveItemInList(items, 3, 0))
        assertEquals(listOf("A", "C", "B", "D"), moveItemInList(items, 1, 2))
    }

    @Test
    fun moveItemInList_handlesNoOpAndOutOfBounds() {
        val items = listOf("A", "B", "C")

        assertEquals(items, moveItemInList(items, 1, 1))
        assertEquals(items, moveItemInList(items, -1, 1))
        assertEquals(items, moveItemInList(items, 1, 5))
        assertEquals(emptyList<String>(), moveItemInList(emptyList<String>(), 0, 0))
    }

    @Test
    fun computeDragSwap_equalHeightCards_downwardCrossingMidpoint() {
        val visible = listOf(
            DragItemBounds(index = 0, offset = 0, size = 200),
            DragItemBounds(index = 1, offset = 220, size = 200),
        )

        // Leading bottom = 200 + 110 = 310 <= target center 320 -> no swap yet
        assertNull(
            computeDragSwap(
                currentItem = visible[0],
                draggedDistance = 110f,
                visibleItems = visible,
                dragDeltaY = 10f,
            )
        )

        // Leading bottom = 200 + 125 = 325 > target center 320 -> swap to index 1
        val swap = computeDragSwap(
            currentItem = visible[0],
            draggedDistance = 125f,
            visibleItems = visible,
            dragDeltaY = 15f,
        )
        assertNotNull(swap)
        assertEquals(1, swap!!.targetIndex)
        assertEquals(220f, swap.offsetAdjustment, 0.001f)

        // Visual position stays glued beneath finger: old (0 + 125) == new (220 + (125 - 220))
        val newDraggedDistance = 125f - swap.offsetAdjustment
        assertEquals(125f, 220f + newDraggedDistance, 0.001f)
    }

    @Test
    fun computeDragSwap_variableHeight_shortDownOverTall_noJumpOrOscillation() {
        // Short card A (120px) at index 1 above tall card B (350px) at index 2 (20px gap)
        val itemA = DragItemBounds(index = 1, offset = 200, size = 120)
        val itemB = DragItemBounds(index = 2, offset = 340, size = 350) // center = 515
        val visibleBefore = listOf(itemA, itemB)

        // Drag A down by +200px -> visual span 400..520 (bottom 520 > 515)
        val swap = computeDragSwap(
            currentItem = itemA,
            draggedDistance = 200f,
            visibleItems = visibleBefore,
            dragDeltaY = 10f,
        )
        assertNotNull(swap)
        assertEquals(2, swap!!.targetIndex)
        // New layout offset of A after B moves to 200..550 is 570 -> delta = 570 - 200 = 370
        assertEquals(370f, swap.offsetAdjustment, 0.001f)

        val adjustedDistance = 200f - swap.offsetAdjustment // -170f
        // Visual span after swap: 570 + (-170) = 400..520 (exact zero jump!)
        assertEquals(400f, 570f + adjustedDistance, 0.001f)

        // Verify no immediate reverse oscillation if user jitters upward slightly
        val itemBAfter = DragItemBounds(index = 1, offset = 200, size = 350) // center = 375
        val itemAAfter = DragItemBounds(index = 2, offset = 570, size = 120)
        assertNull(
            computeDragSwap(
                currentItem = itemAAfter,
                draggedDistance = adjustedDistance,
                visibleItems = listOf(itemBAfter, itemAAfter),
                dragDeltaY = -1f,
            )
        )
    }

    @Test
    fun computeDragSwap_variableHeight_tallUpOverShort_noJumpOrOscillation() {
        // Short card A (120px) at index 1 above tall card B (350px) at index 2 (20px gap)
        val itemA = DragItemBounds(index = 1, offset = 200, size = 120) // center = 260
        val itemB = DragItemBounds(index = 2, offset = 340, size = 350)
        val visibleBefore = listOf(itemA, itemB)

        // Drag B up by -90px -> visual span 250..600 (top 250 < 260)
        val swap = computeDragSwap(
            currentItem = itemB,
            draggedDistance = -90f,
            visibleItems = visibleBefore,
            dragDeltaY = -10f,
        )
        assertNotNull(swap)
        assertEquals(1, swap!!.targetIndex)
        // New layout offset of B is 200 -> delta = 200 - 340 = -140
        assertEquals(-140f, swap.offsetAdjustment, 0.001f)

        val adjustedDistance = -90f - swap.offsetAdjustment // +50f
        // Visual span after swap: 200 + 50 = 250..600 (exact zero jump!)
        assertEquals(250f, 200f + adjustedDistance, 0.001f)

        // Verify no immediate reverse oscillation if user jitters downward slightly
        val itemBAfter = DragItemBounds(index = 1, offset = 200, size = 350)
        val itemAAfter = DragItemBounds(index = 2, offset = 570, size = 120) // center = 630
        assertNull(
            computeDragSwap(
                currentItem = itemBAfter,
                draggedDistance = adjustedDistance,
                visibleItems = listOf(itemBAfter, itemAAfter),
                dragDeltaY = 1f,
            )
        )
    }

    @Test
    fun computeDragSwap_returnsNullAtBoundariesOrWhenIdle() {
        val visible = listOf(
            DragItemBounds(index = 0, offset = 0, size = 200),
            DragItemBounds(index = 1, offset = 220, size = 200),
        )

        // Dragging first item further up -> null
        assertNull(computeDragSwap(visible[0], -150f, visible, -10f))
        // Dragging last item further down -> null
        assertNull(computeDragSwap(visible[1], 150f, visible, 10f))
        // Idle (delta == 0) -> null
        assertNull(computeDragSwap(visible[0], 180f, visible, 0f))
    }
}
