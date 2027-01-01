/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.ui.screens.EditableFieldHeaderLabel
import com.pobvol.mychecks.ui.screens.EditableOutlinedTextField
import com.pobvol.mychecks.ui.screens.appPrimaryButtonColors
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder

@Composable
fun CopyChecklistDialog(
    sourceChecklist: ChecklistEntity,
    onDismiss: () -> Unit,
    onCopy: (newTitle: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var newTitle by remember(sourceChecklist) {
        mutableStateOf("${sourceChecklist.title} 2")
    }
    var isTitleError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.copy_checklist),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 8.dp),
            ) {
                Text(
                    text = "Source: ${sourceChecklist.title}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(16.dp))

                EditableFieldHeaderLabel(
                    text = stringResource(R.string.title_required),
                )
                EditableOutlinedTextField(
                    value = newTitle,
                    onValueChange = {
                        newTitle = it
                        if (it.isNotBlank()) isTitleError = false
                    },
                    isError = isTitleError,
                    supportingText = if (isTitleError) {
                        {
                            Text(
                                stringResource(R.string.title_is_required),
                                color = MaterialTheme.colorScheme.error,
                            )
                        }
                    } else null,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (newTitle.isBlank()) {
                        isTitleError = true
                    } else {
                        onCopy(newTitle)
                    }
                },
                colors = appPrimaryButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 4.dp),
                )
                Text(stringResource(R.string.duplicate))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
    )
}
