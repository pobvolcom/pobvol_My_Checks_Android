/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.ui.theme.CardTypographyTheme
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ChecklistItem(
    checklist: ChecklistEntity,
    onQuestionsClick: (ChecklistEntity) -> Unit,
    onEditClick: (ChecklistEntity) -> Unit,
    onDeleteClick: (ChecklistEntity) -> Unit,
    modifier: Modifier = Modifier,
    categoryDisplayTitle: String = checklist.category,
    submissionCount: Int = 0,
    onSelectChecklist: (ChecklistEntity) -> Unit = {},
    onCopyClick: (ChecklistEntity) -> Unit = {},
    onChartClick: (ChecklistEntity) -> Unit = {},
) {
    val appearance = LocalAppAppearance.current
    val cardStyle = appearance.checklistCardStyle
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val defaultTitleColor = if (!isDark && appearance.checklistCardColor == Color.White) {
        Color(0xFF5E35B1)
    } else {
        cardStyle.textColor
    }
    val titleColor = cardStyle.resolvedTitleColor(defaultTitleColor)
    val iconTint = MaterialTheme.colorScheme.primary

    CardTypographyTheme(CardType.CHECKLIST) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onSelectChecklist(checklist) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = appearance.checklistCardColor,
            contentColor = cardStyle.textColor,
        ),
        border = cardBorder,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = checklist.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp * cardStyle.titleSizeScale,
                        lineHeight = 26.sp * cardStyle.titleSizeScale,
                    ),
                    fontWeight = cardStyle.titleFontWeight,
                    color = titleColor,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                )

                AssistChip(
                    onClick = { },
                    label = {
                        Text(
                            text = categoryDisplayTitle,
                            style = MaterialTheme.typography.labelSmall,
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    border = if (isDark) {
                        BorderStroke(1.dp, Color.White.copy(alpha = 0.25f))
                    } else {
                        null
                    },
                    shape = RoundedCornerShape(12.dp),
                )
            }

            if (checklist.description.isNotBlank()) {
                Text(
                    text = checklist.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = cardStyle.textFontWeight,
                    color = cardStyle.textColor,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Left group: Edit checklist, answers (questions), and delete
                Row(
                    horizontalArrangement = Arrangement.spacedBy(0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // EDIT CHECKLIST
                    IconButton(onClick = { onEditClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = stringResource(R.string.edit_checklist),
                            tint = iconTint,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    // DUPLICATE / COPY CHECKLIST
                    IconButton(onClick = { onCopyClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = stringResource(R.string.copy_checklist),
                            tint = iconTint,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    // CHECKPOINTS/QUESTIONS
                    IconButton(onClick = { onQuestionsClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.QuestionAnswer,
                            contentDescription = stringResource(R.string.manage_questions),
                            tint = iconTint,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    // DELETE CHECKLIST (Only visible if no submissions are assigned)
                    if (submissionCount == 0) {
                        IconButton(onClick = { onDeleteClick(checklist) }) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = stringResource(R.string.delete_checklist),
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    // CHART (Only if more than 2 submissions are recorded)
                    if (submissionCount > 2) {
                        IconButton(onClick = { onChartClick(checklist) }) {
                            Icon(
                                imageVector = Icons.Rounded.Analytics,
                                contentDescription = stringResource(R.string.checklist_analytics),
                                tint = iconTint,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                }
            }
        }
    }
    }
}

private fun formatTimestamp(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy • HH:mm", Locale.getDefault())
    return formatter.format(Date(timestamp))
}

@Preview(showBackground = true)
@Composable
fun ChecklistItemPreview() {
    MyChecksTheme {
        ChecklistItem(
            checklist = ChecklistEntity(
                id = "1",
                title = "Database Migration Notes",
                language = "en",
                description = "Updated Room database to version 2 with indices for title and timestamp.",
                category = "Work",
                icon = "Null",
                timestamp = System.currentTimeMillis(),
            ),
            submissionCount = 3,
            onSelectChecklist = {},
            onQuestionsClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onChartClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
