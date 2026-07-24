// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos

import android.net.Uri
import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class RouterTest {
    private data object Users : NavKey

    private data class UserDetail(
        val username: String,
    ) : NavKey

    private data class Comment(
        val postId: String,
        val commentId: String,
    ) : NavKey

    @Before
    fun setUp() {
        Global.appScheme = "genos-test"
        Router.reset()
        Router.route("users") { Users }
        Router.route("users/{username}") { UserDetail(requireNotNull(it["username"])) }
        Router.route("posts/{postId}/comments/{commentId}") {
            Comment(requireNotNull(it["postId"]), requireNotNull(it["commentId"]))
        }
    }

    @Test
    fun staticRouteMatches() {
        assertEquals(Users, Router.resolve(Uri.parse("genos-test://users")))
    }

    @Test
    fun parameterIsExtracted() {
        assertEquals(UserDetail("emilys"), Router.resolve(Uri.parse("genos-test://users/emilys")))
    }

    @Test
    fun multipleParametersAreExtracted() {
        assertEquals(Comment("7", "42"), Router.resolve(Uri.parse("genos-test://posts/7/comments/42")))
    }

    @Test
    fun wrongSchemeResolvesToNothing() {
        assertNull(Router.resolve(Uri.parse("other-scheme://users")))
    }

    @Test
    fun unknownPathResolvesToNothing() {
        assertNull(Router.resolve(Uri.parse("genos-test://stays")))
    }

    @Test
    fun segmentCountMustMatch() {
        assertNull(Router.resolve(Uri.parse("genos-test://users/emilys/followers")))
    }
}
