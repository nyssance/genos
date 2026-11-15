// SPDX-FileCopyrightText: 2020-2026 NY <nyssance@icloud.com>
// SPDX-License-Identifier: Apache-2.0

package genos.ui.activity

import android.content.Intent
import android.net.Uri
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import genos.Global
import genos.Router
import genos.ui.DeepLink
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class BaseActivityTest {
    private data class UserDetail(
        val username: String,
    ) : NavKey

    class TestActivity : BaseActivity() {
        val currentDeepLink: DeepLink?
            get() = deepLink

        @Composable
        override fun Content() {
            Text("Content")
        }
    }

    @Before
    fun setUp() {
        Global.appScheme = "genos-test"
        Router.reset()
        Router.route("users/{username}") { UserDetail(requireNotNull(it["username"])) }
    }

    @After
    fun tearDown() {
        Router.reset()
        Global.appScheme = "genos"
    }

    private fun link(username: String) = Intent(Intent.ACTION_VIEW, Uri.parse("genos-test://users/$username"))

    @Test
    fun coldStartResolvesTheLaunchIntent() {
        val activity = Robolectric.buildActivity(TestActivity::class.java, link("emilys")).setup().get()
        assertEquals(UserDetail("emilys"), activity.currentDeepLink?.key)
    }

    @Test
    fun launchWithoutDataHasNoDeepLink() {
        val activity = Robolectric.buildActivity(TestActivity::class.java).setup().get()
        assertNull(activity.currentDeepLink)
    }

    @Test
    fun newIntentsBecomeFreshEvents() {
        val controller = Robolectric.buildActivity(TestActivity::class.java, link("emilys")).setup()
        val first = controller.get().currentDeepLink
        controller.newIntent(link("emilys"))
        val second = controller.get().currentDeepLink
        assertEquals(first?.key, second?.key)
        assertNotSame(first, second)
    }

    @Test
    fun recreationDoesNotReplayTheLaunchIntent() {
        val controller = Robolectric.buildActivity(TestActivity::class.java, link("emilys")).setup()
        controller.recreate()
        assertNull(controller.get().currentDeepLink)
    }
}
