// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

object Global {
    var appScheme = "genos"
    var authHeader = "Authorization"
    var authPrefix = "Bearer"
    var authToken = ""
    var listStartPage = 1
    var listPageSize = 30

    /** Invoked whenever any screen load hits a 401; show your sign-in UI here (Genos 2's showLoginUI). */
    var onUnauthorized: () -> Unit = {}
}
