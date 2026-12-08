package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.TextPrimary

@Composable
fun ScreenHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leadingIconRes: Int = R.drawable.ic_back,
    leadingDescription: String? = null,
    onLeading: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onLeading != null) {
            IconBadge(
                iconRes = leadingIconRes,
                contentDescription = leadingDescription,
                size = 48,
                iconSize = 22,
                accent = AccentLilac,
                onClick = onLeading
            )
            Spacer(modifier = Modifier.width(12.dp))
        } else {
            Spacer(modifier = Modifier.size(4.dp))
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentLilac
                )
            }
        }
        if (trailing != null) {
            Box(contentAlignment = Alignment.CenterEnd) {
                trailing()
            }
        } else {
            Spacer(modifier = Modifier.width(4.dp))
        }
    }
}

@Composable
fun SectionLabel(
    text: String,
    modifier: Modifier = Modifier,
    align: TextAlign = TextAlign.Start
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = AccentLilac,
        textAlign = align,
        modifier = modifier
    )
}
