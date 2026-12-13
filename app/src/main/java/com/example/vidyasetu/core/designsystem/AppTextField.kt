package com.example.vidyasetu.core.designsystem

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation

/**
 * A reusable, styled text field composable for VidyaSetu using Material 3 [OutlinedTextField].
 *
 * Supports labels, placeholders, supporting text, error messages, leading/trailing icons,
 * single/multiline inputs, keyboard options, and read-only states.
 *
 * @param value Current text value in the text field.
 * @param onValueChange Callback invoked when the text changes.
 * @param modifier Modifier to be applied to the text field.
 * @param label Optional label text displayed above or inside the field.
 * @param placeholder Optional placeholder text displayed when the field is empty.
 * @param supportingText Optional supporting helper text displayed below the field.
 * @param errorMessage Optional error message displayed when [isError] is true.
 * @param isError Controls whether the text field is in an error state.
 * @param enabled Controls the enabled state of the text field.
 * @param readOnly Controls whether the text field is read-only.
 * @param singleLine When true, restricts input to a single line.
 * @param maxLines Maximum number of lines for multiline inputs.
 * @param leadingIcon Optional composable icon displayed at the start of the field.
 * @param trailingIcon Optional composable icon displayed at the end of the field.
 * @param visualTransformation Transforms the visual representation of the input (e.g., password masking).
 * @param keyboardType Keyboard type configuration.
 * @param imeAction IME action configuration (e.g., Next, Done, Search).
 * @param onImeAction Callback invoked when the IME action button is pressed.
 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    supportingText: String? = null,
    errorMessage: String? = null,
    isError: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Default,
    onImeAction: () -> Unit = {}
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        readOnly = readOnly,
        textStyle = MaterialTheme.typography.bodyLarge,
        label = label?.let { { Text(text = it) } },
        placeholder = placeholder?.let { { Text(text = it) } },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        supportingText = {
            val displayMessage = if (isError && !errorMessage.isNullOrBlank()) {
                errorMessage
            } else {
                supportingText
            }
            if (!displayMessage.isNullOrBlank()) {
                Text(
                    text = displayMessage,
                    color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        isError = isError,
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        keyboardActions = KeyboardActions(
            onAny = { onImeAction() }
        ),
        singleLine = singleLine,
        maxLines = maxLines,
        shape = MaterialTheme.shapes.small,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            errorBorderColor = MaterialTheme.colorScheme.error,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            errorLabelColor = MaterialTheme.colorScheme.error,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )
}
