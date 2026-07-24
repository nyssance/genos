// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.instagram

import com.example.instagram.ui.PostDetail
import genos.Global
import genos.Router

fun router() {
    Global.appScheme = "genos-instagram"
    Router.route("posts/{id}") { PostDetail(requireNotNull(it["id"]).toLong()) }
}
