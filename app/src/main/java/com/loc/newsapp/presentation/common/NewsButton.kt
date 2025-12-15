package com.loc.newsapp.presentation.common

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.loc.newsapp.ui.theme.NewsAppTheme

@Composable
fun NewsButton(
    text: String,
    reverse: Boolean = false,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (reverse) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primary,
            contentColor = if (reverse) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onPrimary
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

@Preview
@Composable
fun NewsButtonPreview() {
    NewsAppTheme {
        NewsButton(text = "Button") {
            // This is onClick
        }
    }
}