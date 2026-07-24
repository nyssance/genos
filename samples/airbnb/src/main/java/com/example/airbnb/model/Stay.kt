// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.model

import kotlinx.serialization.Serializable

@Serializable
data class Stay(
    val id: Long,
    val title: String,
    val location: String,
    val category: String,
    val pricePerNight: Int,
    val rating: Double,
    val reviewCount: Int,
    val host: String,
    val guests: Int,
    val bedrooms: Int,
    val beds: Int,
    val amenities: List<String>,
    val description: String,
    val images: List<String>,
)
