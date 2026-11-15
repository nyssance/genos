// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

import android.net.Uri
import androidx.navigation3.runtime.NavKey

/**
 * Deep link routing: `scheme://users/{username}` ↔ NavKey ↔ REST endpoint, one vocabulary.
 * Navigation 3 has no built-in deep links; Genos wires them up by convention.
 */
public object Router {
    private class Route(
        val segments: List<String>,
        val create: (parameters: Map<String, String>) -> NavKey,
    )

    private val routes = mutableListOf<Route>()

    public fun route(
        pattern: String,
        create: (parameters: Map<String, String>) -> NavKey,
    ) {
        routes += Route(pattern.trim('/').split('/'), create)
    }

    /** Test support: clears all registered routes. */
    internal fun reset() {
        routes.clear()
    }

    public fun resolve(uri: Uri): NavKey? {
        if (uri.scheme != Global.appScheme) {
            return null
        }
        val segments = listOfNotNull(uri.host) + uri.pathSegments
        return routes.firstNotNullOfOrNull { route ->
            if (route.segments.size != segments.size) {
                return@firstNotNullOfOrNull null
            }
            val parameters = mutableMapOf<String, String>()
            for ((expected, actual) in route.segments.zip(segments)) {
                when {
                    expected.startsWith("{") && expected.endsWith("}") -> {
                        parameters[expected.substring(1, expected.length - 1)] = actual
                    }

                    expected != actual -> {
                        return@firstNotNullOfOrNull null
                    }
                }
            }
            route.create(parameters)
        }
    }
}
