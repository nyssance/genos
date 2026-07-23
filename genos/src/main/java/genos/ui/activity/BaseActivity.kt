// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.expressiveLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.navigation3.runtime.NavKey
import genos.Router

abstract class BaseActivity : ComponentActivity() {
    /** 深链解析结果, 冷启动与运行中(onNewIntent, 需 manifest singleTop)都会更新; 直接传给 GenosApp 的 deepLink。 */
    protected val deepLink = mutableStateOf<NavKey?>(null)

    @Composable
    protected abstract fun Content()

    /** 默认 Material 3 Expressive; 有品牌主题的 app 覆写此方法。 */
    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    @Composable
    protected open fun Theme(content: @Composable () -> Unit) {
        MaterialExpressiveTheme(
            colorScheme =
                if (isSystemInDarkTheme()) {
                    darkColorScheme()
                } else {
                    expressiveLightColorScheme()
                },
            content = content,
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        deepLink.value = intent.data?.let(Router::resolve)
        enableEdgeToEdge()
        setContent {
            Theme {
                Content()
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLink.value = intent.data?.let(Router::resolve)
    }
}
