/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material.icons.rounded.Schedule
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.ui.theme.CardTypographyTheme
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun SubmissionItem(
    checklist: ChecklistEntity,
    onQuestionsClick: (ChecklistEntity) -> Unit,
    onEditClick: (ChecklistEntity) -> Unit,
    onDeleteClick: (ChecklistEntity) -> Unit,
    modifier: Modifier = Modifier,
    onSelectChecklist: (ChecklistEntity) -> Unit = {},
) {
    val appearance = LocalAppAppearance.current
    val cardStyle = appearance.logCardStyle
    CardTypographyTheme(CardType.LOG) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .clickable { onSelectChecklist(checklist) },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = appearance.logCardColor,
                contentColor = cardStyle.textColor,
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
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
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = cardStyle.titleFontWeight,
                        color = cardStyle.resolvedTitleColor(cardStyle.textColor),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )

                    AssistChip(
                        onClick = { },
                        label = {
                            Text(
                                text = checklist.category,
                                style = MaterialTheme.typography.labelSmall,
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            labelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        ),
                        shape = RoundedCornerShape(12.dp),
                    )
                }

                if (checklist.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = checklist.description,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = cardStyle.textFontWeight,
                        color = cardStyle.textColor,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = formatTimestamp(checklist.timestamp),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.outline,
                    )
                }

                Row {
                    IconButton(onClick = { onSelectChecklist(checklist) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Assignment,
                            contentDescription = "Fill out checklist",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }

                    IconButton(onClick = { onQuestionsClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.QuestionAnswer,
                            contentDescription = "Manage questions",
                            tint = MaterialTheme.colorScheme.secondary,
                        )
                    }

                    IconButton(onClick = { onEditClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit checklist",
                            tint = MaterialTheme.colorScheme.outline,
                        )
                    }

                    IconButton(onClick = { onDeleteClick(checklist) }) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = "Delete checklist",
                            tint = MaterialTheme.colorScheme.error,
                        )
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
fun SubmissionItemPreview() {
    MyChecksTheme {
        SubmissionItem(
            checklist = ChecklistEntity(
                id = "1",
                title = "Database Migration Notes",
                language = "en",
                description = "Updated Room database to version 2 with indices for title and timestamp.",
                category = "Work",
                icon = "Null",
                timestamp = System.currentTimeMillis(),
            ),
            onSelectChecklist = {},
            onQuestionsClick = {},
            onEditClick = {},
            onDeleteClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
