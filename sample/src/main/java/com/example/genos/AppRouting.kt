// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.genos

import com.example.genos.ui.Settings
import com.example.genos.ui.UserDetail
import com.example.genos.ui.Users
import genos.Global
import genos.Router

fun router() {
    Global.APP_SCHEME = "genos-sample"
    Router.route("users") { Users }
    Router.route("users/{id}") { UserDetail(requireNotNull(it["id"]).toLong()) }
    Router.route("settings") { Settings }
}
