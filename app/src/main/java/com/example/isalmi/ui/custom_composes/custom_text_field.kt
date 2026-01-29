package com.example.isalmi.ui.custom_composes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String, // النص اللي بيظهر لما الحقل يكون فاضي (Placeholder/Label)
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    val goldColor = Color(0xFFE2BE7F)
    val textColor = Color(0xFFFEFFE8)
    val containerColor = Color(0xFF202020).copy(alpha = 0.7f)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        label = {
            Text(
                text = hint,
                color = textColor.copy(alpha = 0.7f)
            )
        },

        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = goldColor,
            focusedTextColor = textColor,
            focusedLabelColor = goldColor,
            cursorColor = goldColor,

            unfocusedBorderColor = goldColor,
            unfocusedTextColor = textColor,
            unfocusedLabelColor = textColor,
            focusedContainerColor = containerColor,
            unfocusedContainerColor = containerColor,
            errorContainerColor = containerColor,
        ),
        shape = RoundedCornerShape(16.dp),

        keyboardOptions = keyboardOptions,
        textStyle = TextStyle(
            fontSize = 16.sp,
            color = textColor
        ),
        singleLine = true
    )
}