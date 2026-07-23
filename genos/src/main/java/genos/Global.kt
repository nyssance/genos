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

    /** 任意界面加载遇 401 时回调, app 在此弹登录(对应 Genos 2 的 showLoginUI)。 */
    var onUnauthorized: () -> Unit = {}
}
