/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.TextBlockEntity
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.appDeleteButtonColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder

@Composable
fun DeleteTextBlockConfirmationDialog(
    textBlock: TextBlockEntity,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.delete_text_block),
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(stringResource(R.string.delete_text_block_confirmation))
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = appDeleteButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.delete))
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
