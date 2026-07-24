// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package com.example.airbnb.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.airbnb.Stays
import genos.ui.DetailScreen
import genos.ui.ListGroup
import genos.ui.ListItem
import genos.ui.sharedElement
import kotlinx.coroutines.launch

@Composable
fun StayDetailScreen(
    id: Long,
    navigateBack: (() -> Unit)? = null,
) {
    val context = LocalContext.current
    DetailScreen(
        title = "Stay",
        load = { Stays.byId(context, id) },
        navigateBack = navigateBack,
    ) { stay, padding ->
        val coroutineScope = rememberCoroutineScope()
        val wishlisted by remember(stay.id) {
            Wishlist.contains(context, stay.id)
        }.collectAsState(initial = false)
        Column(
            modifier =
                Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Photo carousel; the first page is the shared element from the card.
            val pagerState = rememberPagerState(pageCount = { stay.images.size })
            HorizontalPager(state = pagerState, pageSpacing = 8.dp) { page ->
                AsyncImage(
                    model = stay.images[page],
                    contentDescription = stay.title,
                    contentScale = ContentScale.Crop,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.25f)
                            .clip(RoundedCornerShape(16.dp))
                            .then(if (page == 0) Modifier.sharedElement("stay-${stay.id}") else Modifier),
                )
            }
            Row(verticalAlignment = Alignment.Top) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(stay.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(stay.location, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Filled.Star, contentDescription = null)
                        Text("${stay.rating} · ${stay.reviewCount} reviews")
                    }
                }
                IconButton(onClick = { coroutineScope.launch { Wishlist.toggle(context, stay.id) } }) {
                    Icon(
                        if (wishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Wishlist",
                    )
                }
            }
            HorizontalDivider()
            Text(
                "Hosted by ${stay.host} · ${stay.guests} guests · ${stay.bedrooms} bedrooms · ${stay.beds} beds",
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(stay.description)
            ListGroup(title = "Amenities") {
                stay.amenities.forEach { amenity ->
                    item { ListItem(title = amenity) }
                }
            }
            Text(
                "$${stay.pricePerNight} night",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}
