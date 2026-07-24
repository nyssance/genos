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
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.NavKey
import genos.Router

abstract class BaseActivity : ComponentActivity() {
    /** Resolved deep link, updated on cold start and at runtime (onNewIntent, requires manifest singleTop); pass straight to GenosApp's deepLink. */
    protected val deepLink = mutableStateOf<NavKey?>(null)

    @Composable
    protected abstract fun Content()

    /** Material You dynamic color by default (the official recommendation); branded apps override this. */
    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    @Composable
    protected open fun Theme(content: @Composable () -> Unit) {
        val context = LocalContext.current
        MaterialExpressiveTheme(
            colorScheme =
                if (isSystemInDarkTheme()) {
                    dynamicDarkColorScheme(context)
                } else {
                    dynamicLightColorScheme(context)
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
