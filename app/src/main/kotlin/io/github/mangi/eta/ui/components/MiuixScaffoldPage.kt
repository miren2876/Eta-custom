package io.github.mangi.eta.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 定制页面的统一骨架：上游 4.0.0 把页面骨架收口成 [PageScaffold]（内容改为普通 composable），
 * 定制页面（脚本页、后台任务页、档案页等）原先基于列表式骨架编写。
 * 这里保留旧的列表式签名，内部转成 [PageScaffold] + LazyColumn，避免逐页重写。
 */
@Composable
fun MiuixScaffoldPage(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    overlay: @Composable () -> Unit = {},
    listState: LazyListState = rememberLazyListState(),
    compactTitle: Boolean = false,
    content: LazyListScope.() -> Unit,
) {
    PageScaffold(
        title = title,
        onBack = onBack,
        modifier = modifier,
        actions = actions,
        overlay = overlay,
    ) { paddingValues: PaddingValues, _, _ ->
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = paddingValues,
            content = content,
        )
    }
}
