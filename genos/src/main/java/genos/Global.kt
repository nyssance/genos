// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

object Global {
    @Volatile
    var appScheme = "genos"

    @Volatile
    var authHeader = "Authorization"

    @Volatile
    var authPrefix = "Bearer"

    @Volatile
    var authToken = ""

    @Volatile
    var listStartPage = 1

    @Volatile
    var listPageSize = 30

    /**
     * Invoked whenever any screen load hits a 401; show your sign-in UI here (Genos 2's showLoginUI).
     * The framework always delivers this callback on the main thread, even when the failing
     * load ran on an IO thread (e.g. Paging).
     */
    @Volatile
    var onUnauthorized: () -> Unit = {}
}
