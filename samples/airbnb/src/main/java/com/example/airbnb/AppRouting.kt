// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb

import com.example.airbnb.ui.Settings
import com.example.airbnb.ui.StayDetail
import com.example.airbnb.ui.UserDetail
import genos.Global
import genos.Router

fun router() {
    Global.appScheme = "genos-airbnb"
    Router.route("stays/{id}") { StayDetail(requireNotNull(it["id"]).toLong()) }
    Router.route("users/{id}") { UserDetail(requireNotNull(it["id"]).toLong()) }
    Router.route("settings") { Settings }
}
