// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

public object Global {
    @Volatile
    public var appScheme: String = "genos"

    @Volatile
    public var authHeader: String = "Authorization"

    @Volatile
    public var authPrefix: String = "Bearer"

    @Volatile
    public var authToken: String = ""

    @Volatile
    public var listStartPage: Int = 1

    @Volatile
    public var listPageSize: Int = 30

    /**
     * Invoked whenever any screen load hits a 401; show your sign-in UI here (Genos 2's showLoginUI).
     * The framework always delivers this callback on the main thread, even when the failing
     * load ran on an IO thread (e.g. Paging).
     */
    @Volatile
    public var onUnauthorized: () -> Unit = {}
}
