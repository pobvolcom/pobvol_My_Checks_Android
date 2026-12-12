/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.mikepenz.markdown.coil2.Coil2ImageTransformerImpl
import com.mikepenz.markdown.compose.MarkdownElement
import com.mikepenz.markdown.m3.Markdown
import com.mikepenz.markdown.m3.markdownColor
import com.mikepenz.markdown.m3.markdownTypography
import com.mikepenz.markdown.model.ImageData
import com.mikepenz.markdown.model.ImageTransformer
import com.mikepenz.markdown.model.ImageWidth
import com.mikepenz.markdown.model.MarkdownTypography
import com.mikepenz.markdown.model.PlaceholderConfig
import com.mikepenz.markdown.model.State
import com.mikepenz.markdown.model.markdownPadding
import com.mikepenz.markdown.model.rememberMarkdownState
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import kotlinx.coroutines.launch
import org.intellij.markdown.MarkdownElementTypes
import org.intellij.markdown.MarkdownTokenTypes
import org.intellij.markdown.ast.ASTNode
import java.net.URLDecoder

private const val ANDROID_ASSET_BASE_URI = "file:///android_asset/"

private val PREVIEW_SAMPLE_MARKDOWN = """
    🌐 **Language:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

    # My Checks - User Help

    With the Android app **pobvol My Checks**, you can easily and quickly create custom checklists with checkpoints and questions, and then record, analyze, and output the results in PDF reports.

    ## Contents

    - 🔗 [Dashboard & Navigation](#dashboard--navigation)
    - 🔗 [Settings](#settings)
    - 🔗 [My Checklists](#my-checklists)

    ---

    ## Dashboard & Navigation

    The dashboard is your starting point. Use the cards to navigate to your checklists and logs, and access settings and help via the top bar.
""".trimIndent()

@Composable
fun HelpScreen(
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val isInPreview = LocalInspectionMode.current
    val defaultUriHandler = LocalUriHandler.current
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    BackHandler(onBack = onBackClick)

    val darkTheme = when (uiState.userSettings.themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val initialLang =
        uiState.userSettings.preferredLanguage.takeIf { it.isNotBlank() }?.lowercase() ?: "en"
    var activeLanguage by remember(initialLang) { mutableStateOf(initialLang) }
    var textZoomPercent by remember { mutableIntStateOf(100) }
    var zoomedImageUri by remember { mutableStateOf<String?>(null) }

    val assetFileName = when (activeLanguage) {
        "de" -> "help_de.md"
        "es" -> "help_es.md"
        "fr" -> "help_fr.md"
        else -> "help_en.md"
    }

    val markdownContent = remember(assetFileName, isInPreview) {
        val raw = try {
            context.assets.open(assetFileName).bufferedReader().use { it.readText() }
                .replace("\r\n", "\n")
                .replace("\r", "\n")
        } catch (_: Exception) {
            if (isInPreview) {
                PREVIEW_SAMPLE_MARKDOWN
            } else {
                "# Help\n\nError loading help content."
            }
        }
        preprocessHtmlImages(raw)
    }

    val markdownState = rememberMarkdownState(
        content = markdownContent,
        retainState = true,
    )
    val parsedState by markdownState.state.collectAsStateWithLifecycle()

    val headingIndexBySlug = remember(parsedState) {
        val successState = parsedState as? State.Success ?: return@remember emptyMap()
        val visibleNodes = filterVisibleMarkdownNodes(successState.node.children)
        buildHeadingIndexBySlug(visibleNodes, successState.content)
    }

    val helpUriHandler =
        remember(headingIndexBySlug, defaultUriHandler, coroutineScope, listState) {
            object : UriHandler {
                override fun openUri(uri: String) {
                    val trimmed = uri.trim()
                    when {
                        trimmed.startsWith("#") -> {
                            val rawAnchor = trimmed.removePrefix("#")
                            val decodedAnchor = runCatching {
                                URLDecoder.decode(rawAnchor, Charsets.UTF_8.name())
                            }.getOrDefault(rawAnchor).lowercase()
                            val targetIndex = headingIndexBySlug[decodedAnchor]
                                ?: if (decodedAnchor.startsWith("my-checks")) 0 else null
                            if (targetIndex != null) {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(targetIndex)
                                }
                            }
                        }

                        trimmed.removePrefix("./").lowercase() in setOf(
                            "help_en.md",
                            "help_de.md",
                            "help_es.md",
                            "help_fr.md",
                        ) -> {
                            val nextLang = trimmed.removePrefix("./")
                                .lowercase()
                                .removePrefix("help_")
                                .removeSuffix(".md")
                            if (nextLang != activeLanguage) {
                                activeLanguage = nextLang
                                coroutineScope.launch {
                                    listState.scrollToItem(0)
                                }
                            }
                        }

                        else -> {
                            try {
                                defaultUriHandler.openUri(trimmed)
                            } catch (_: Exception) {
                            }
                        }
                    }
                }
            }
        }

    val assetImageTransformer = remember {
        object : ImageTransformer {
            @Composable
            override fun transform(link: String): ImageData? {
                val parsed = parseHelpImageLink(link)
                val base = Coil2ImageTransformerImpl.transform(parsed.uri) ?: return null
                var sizedModifier = base.modifier
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                when {
                    parsed.widthDp != null -> {
                        sizedModifier = sizedModifier.width(parsed.widthDp.dp)
                    }

                    parsed.widthFraction != null -> {
                        sizedModifier = sizedModifier.fillMaxWidth(parsed.widthFraction)
                    }
                }
                return base.copy(
                    modifier = sizedModifier.clickable { zoomedImageUri = parsed.uri },
                )
            }

            @Composable
            override fun intrinsicSize(painter: Painter): Size {
                return Coil2ImageTransformerImpl.intrinsicSize(painter)
            }

            override fun placeholderConfig(
                link: String,
                density: Density,
                containerSize: Size,
                imageWidth: ImageWidth,
                imageSize: Size,
                imageSizeChanged: ((link: String, Size) -> Unit)?,
            ): PlaceholderConfig {
                val parsed = parseHelpImageLink(link)
                val targetWidthDp = when {
                    parsed.widthDp != null -> parsed.widthDp
                    parsed.widthFraction != null && containerSize.isSpecified -> {
                        with(density) { containerSize.width.toDp().value * parsed.widthFraction }
                    }

                    else -> null
                }
                if (targetWidthDp != null && targetWidthDp > 0f) {
                    val targetHeightDp = if (imageSize.isSpecified && imageSize.width > 0f) {
                        targetWidthDp * (imageSize.height / imageSize.width)
                    } else {
                        targetWidthDp
                    }
                    return PlaceholderConfig(Size(targetWidthDp, targetHeightDp))
                }
                return super.placeholderConfig(
                    link = link,
                    density = density,
                    containerSize = containerSize,
                    imageWidth = imageWidth,
                    imageSize = imageSize,
                    imageSizeChanged = imageSizeChanged,
                )
            }
        }
    }

    val scale = textZoomPercent / 100f
    val colors = markdownColor(darkTheme = darkTheme)
    val typography = scaledMarkdownTypography(scale = scale)
    val padding = markdownPadding(
        block = (12 * scale).dp,
        list = (8 * scale).dp,
        listItemTop = (4 * scale).dp,
        listItemBottom = (4 * scale).dp,
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.help),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.back_to_dashboard),
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        textZoomPercent = maxOf(70, textZoomPercent - 15)
                    }) {
                        Icon(
                            imageVector = Icons.Rounded.ZoomOut,
                            contentDescription = "Zoom Out",
                        )
                    }
                    IconButton(onClick = {
                        textZoomPercent = minOf(190, textZoomPercent + 15)
                    }) {
                        Icon(
                            imageVector = Icons.Rounded.ZoomIn,
                            contentDescription = "Zoom In",
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
            )
        },
    ) { innerPadding ->
        CompositionLocalProvider(LocalUriHandler provides helpUriHandler) {
            Markdown(
                state = parsedState,
                colors = colors,
                typography = typography,
                padding = padding,
                imageTransformer = assetImageTransformer,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                loading = { loadingModifier ->
                    Box(
                        modifier = loadingModifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator()
                    }
                },
                success = { state, components, successModifier ->
                    val nodes = remember(state.node) {
                        filterVisibleMarkdownNodes(state.node.children)
                    }
                    LazyColumn(
                        state = listState,
                        modifier = successModifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy((14 * scale).dp),
                    ) {
                        items(
                            items = nodes,
                            key = { node -> node.startOffset },
                            contentType = { node -> node.type },
                        ) { node ->
                            if (isHeadingNode(node) && node !== nodes.firstOrNull()) {
                                Column {
                                    Spacer(Modifier.height((6 * scale).dp))
                                    MarkdownElement(
                                        node = node,
                                        components = components,
                                        content = state.content,
                                        includeSpacer = false,
                                    )
                                }
                            } else {
                                MarkdownElement(
                                    node = node,
                                    components = components,
                                    content = state.content,
                                    includeSpacer = false,
                                )
                            }
                        }
                    }
                },
            )
        }
    }

    zoomedImageUri?.let { imageUri ->
        HelpImageLightboxDialog(
            imageUri = imageUri,
            onDismiss = { zoomedImageUri = null },
        )
    }
}

@Composable
private fun HelpImageLightboxDialog(
    imageUri: String,
    onDismiss: () -> Unit,
) {
    var scale by remember(imageUri) { mutableFloatStateOf(1f) }
    var offset by remember(imageUri) { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.92f))
                .pointerInput(imageUri) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val nextScale = (scale * zoom).coerceIn(1f, 4f)
                        scale = nextScale
                        offset = if (nextScale > 1f) {
                            offset + pan
                        } else {
                            Offset.Zero
                        }
                    }
                },
        ) {
            AsyncImage(
                model = imageUri,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y,
                    ),
            )
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .background(Color.Black.copy(alpha = 0.55f), CircleShape),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = stringResource(R.string.close),
                    tint = Color.White,
                )
            }
        }
    }
}

@Composable
private fun scaledMarkdownTypography(scale: Float): MarkdownTypography {
    val base = MaterialTheme.typography
    val bodyScaled = base.bodyLarge.scaleFont(scale)
    val linkColor = MaterialTheme.colorScheme.primary
    return markdownTypography(
        h1 = base.headlineMedium.copy(fontWeight = FontWeight.Bold).scaleFont(scale),
        h2 = base.headlineSmall.copy(fontWeight = FontWeight.SemiBold).scaleFont(scale),
        h3 = base.titleLarge.copy(fontWeight = FontWeight.SemiBold).scaleFont(scale),
        h4 = base.titleMedium.copy(fontWeight = FontWeight.SemiBold).scaleFont(scale),
        h5 = base.titleSmall.copy(fontWeight = FontWeight.SemiBold).scaleFont(scale),
        h6 = base.labelLarge.copy(fontWeight = FontWeight.Medium).scaleFont(scale),
        text = bodyScaled,
        code = base.bodyMedium.copy(fontFamily = FontFamily.Monospace).scaleFont(scale),
        inlineCode = bodyScaled.copy(
            fontFamily = FontFamily.Monospace,
            fontSize = TextUnit.Unspecified,
        ),
        quote = base.bodyMedium.copy(fontStyle = FontStyle.Italic).scaleFont(scale),
        paragraph = bodyScaled,
        ordered = bodyScaled,
        bullet = bodyScaled,
        list = bodyScaled,
        textLink = TextLinkStyles(
            style = SpanStyle(
                color = linkColor,
                fontWeight = FontWeight.SemiBold,
                textDecoration = TextDecoration.Underline,
            ),
        ),
        table = bodyScaled,
        alertTitle = bodyScaled.copy(fontWeight = FontWeight.Bold),
    )
}

private fun TextStyle.scaleFont(scale: Float): TextStyle = copy(
    fontSize = if (fontSize.isSpecified) fontSize * scale else fontSize,
    lineHeight = if (lineHeight.isSpecified) lineHeight * scale else lineHeight,
)

private val HTML_IMG_TAG_REGEX = Regex("""<img\s+([^>]*?)/?>""", RegexOption.IGNORE_CASE)
private val HTML_ATTR_REGEX =
    Regex("""([a-zA-Z0-9_-]+)\s*=\s*(?:"([^"]*)"|'([^']*)'|([^\s"'=<>`]+))""")

private data class ParsedHelpImageLink(
    val uri: String,
    val widthDp: Float?,
    val widthFraction: Float?,
)

private fun preprocessHtmlImages(markdown: String): String {
    return HTML_IMG_TAG_REGEX.replace(markdown) { match ->
        val attrs = HashMap<String, String>()
        HTML_ATTR_REGEX.findAll(match.groupValues[1]).forEach { attrMatch ->
            val key = attrMatch.groupValues[1].lowercase()
            val value = attrMatch.groupValues[2].ifEmpty {
                attrMatch.groupValues[3].ifEmpty { attrMatch.groupValues[4] }
            }
            attrs[key] = value
        }
        val src = attrs["src"]?.trim() ?: return@replace match.value
        val alt = attrs["alt"].orEmpty()
        val widthAttr = attrs["width"]?.trim()?.lowercase()
        val sizeFragment = when {
            widthAttr == null -> ""
            widthAttr.endsWith("%") -> {
                val pct = widthAttr.removeSuffix("%").toFloatOrNull()
                if (pct != null && pct in 1f..100f) "#widthPct=$pct" else ""
            }

            else -> {
                val px = widthAttr.removeSuffix("px").toFloatOrNull()
                if (px != null && px > 0f) "#width=$px" else ""
            }
        }
        "![$alt]($src$sizeFragment)"
    }
}

private fun parseHelpImageLink(link: String): ParsedHelpImageLink {
    val rawPath = link.substringBefore('#')
    val fragment = link.substringAfter('#', missingDelimiterValue = "")
    var widthDp: Float? = null
    var widthFraction: Float? = null
    when {
        fragment.startsWith("width=") -> {
            widthDp = fragment.removePrefix("width=").toFloatOrNull()?.takeIf { it > 0f }
        }

        fragment.startsWith("widthPct=") -> {
            val pct = fragment.removePrefix("widthPct=").toFloatOrNull()
            if (pct != null && pct in 1f..100f) {
                widthFraction = pct / 100f
            }
        }
    }
    return ParsedHelpImageLink(
        uri = resolveHelpImageUri(rawPath),
        widthDp = widthDp,
        widthFraction = widthFraction,
    )
}

private fun resolveHelpImageUri(link: String): String {
    val trimmed = link.trim()
    if (trimmed.startsWith("http://") ||
        trimmed.startsWith("https://") ||
        trimmed.startsWith("file://") ||
        trimmed.startsWith("content://")
    ) {
        return trimmed
    }

    val segments = ArrayDeque<String>()
    trimmed.split('/').forEach { segment ->
        when (segment) {
            "", "." -> Unit
            ".." -> if (segments.isNotEmpty()) segments.removeLast()
            else -> segments.addLast(segment)
        }
    }
    return ANDROID_ASSET_BASE_URI + segments.joinToString("/")
}

private fun filterVisibleMarkdownNodes(nodes: List<ASTNode>): List<ASTNode> =
    nodes.filter {
        it.type != MarkdownTokenTypes.EOL && it.type != MarkdownTokenTypes.WHITE_SPACE
    }

private fun isHeadingNode(node: ASTNode): Boolean = when (node.type) {
    MarkdownElementTypes.ATX_1,
    MarkdownElementTypes.ATX_2,
    MarkdownElementTypes.ATX_3,
    MarkdownElementTypes.ATX_4,
    MarkdownElementTypes.ATX_5,
    MarkdownElementTypes.ATX_6,
    MarkdownElementTypes.SETEXT_1,
    MarkdownElementTypes.SETEXT_2,
        -> true

    else -> false
}

private fun buildHeadingIndexBySlug(nodes: List<ASTNode>, content: String): Map<String, Int> {
    val result = LinkedHashMap<String, Int>()
    val seenCounts = HashMap<String, Int>()
    nodes.forEachIndexed { index, node ->
        val headingText = extractHeadingText(node, content) ?: return@forEachIndexed
        val baseSlug = toGitHubSlug(headingText)
        if (baseSlug.isEmpty()) return@forEachIndexed
        val count = seenCounts.getOrDefault(baseSlug, 0)
        seenCounts[baseSlug] = count + 1
        val uniqueSlug = if (count == 0) baseSlug else "$baseSlug-$count"
        result.putIfAbsent(uniqueSlug, index)
    }
    return result
}

private fun extractHeadingText(node: ASTNode, content: String): String? {
    return when (node.type) {
        MarkdownElementTypes.ATX_1,
        MarkdownElementTypes.ATX_2,
        MarkdownElementTypes.ATX_3,
        MarkdownElementTypes.ATX_4,
        MarkdownElementTypes.ATX_5,
        MarkdownElementTypes.ATX_6,
            -> content.substring(node.startOffset, node.endOffset)
            .trim()
            .trimStart('#')
            .trimEnd('#')
            .trim()

        MarkdownElementTypes.SETEXT_1,
        MarkdownElementTypes.SETEXT_2,
            -> content.substring(node.startOffset, node.endOffset)
            .lineSequence()
            .firstOrNull()
            ?.trim()

        else -> null
    }
}

private fun toGitHubSlug(heading: String): String {
    val sb = StringBuilder(heading.length)
    for (ch in heading.lowercase()) {
        when {
            ch.isLetterOrDigit() || ch == '-' || ch == '_' -> sb.append(ch)
            ch == ' ' -> sb.append('-')
        }
    }
    return sb.toString()
}

@Preview(showBackground = true)
@Composable
fun HelpScreenPreview() {
    MyChecksTheme {
        HelpScreen(
            uiState = ChecklistUiState(),
            onBackClick = {},
        )
    }
}
