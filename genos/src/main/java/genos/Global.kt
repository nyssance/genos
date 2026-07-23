// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

object Global {
    var APP_SCHEME = "genos"
    var AUTH_HEADER = "Authorization"
    var AUTH_PREFIX = "Bearer"
    var AUTH_TOKEN = ""
    var LIST_START_PAGE = 1
    var LIST_PAGE_SIZE = 30

    /** 任意界面加载遇 401 时回调, app 在此弹登录(对应 Genos 2 的 showLoginUI)。 */
    var onUnauthorized: () -> Unit = {}
}
