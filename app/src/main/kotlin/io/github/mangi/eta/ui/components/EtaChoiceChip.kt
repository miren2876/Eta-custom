package io.github.mangi.eta.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.squircle.squircleBorder
import top.yukonga.miuix.kmp.squircle.squircleSurface
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 可选中的胶囊标签：用于筛选与少量互斥/多选项。
 * COUI 模式使用柔和无描边胶囊（未选中浅灰微底，选中主题色浅底 + 强调色文字）；
 * Miuix 模式保留细描边与选中容器底色。
 */
@Composable
internal fun EtaChoiceChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
        val container by animateColorAsState(
            targetValue = if (selected) {
                MiuixTheme.colorScheme.tertiaryContainer
            } else {
                Color.Transparent
            },
            animationSpec = tween(durationMillis = 160),
            label = "choice_chip_container",
        )
        val content by animateColorAsState(
            targetValue = when {
                !enabled -> MiuixTheme.colorScheme.disabledOnSecondaryVariant
                selected -> MiuixTheme.colorScheme.onTertiaryContainer
                else -> MiuixTheme.colorScheme.onSurface
            },
            animationSpec = tween(durationMillis = 160),
            label = "choice_chip_content",
        )
        val border by animateColorAsState(
            targetValue = if (selected) Color.Transparent else MiuixTheme.colorScheme.dividerLine,
            animationSpec = tween(durationMillis = 160),
            label = "choice_chip_border",
        )
        Text(
            text = text,
            style = MiuixTheme.textStyles.footnote1,
            color = content,
            maxLines = 1,
            modifier = modifier
                .semantics { this.selected = selected }
                .squircleBorder(width = 1.dp, color = border, cornerRadius = 16.dp)
                .squircleSurface(color = container, cornerRadius = 16.dp)
                .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
                .padding(horizontal = 14.dp, vertical = 7.dp),
        )
}
