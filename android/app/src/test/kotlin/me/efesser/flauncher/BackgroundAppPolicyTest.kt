/*
 * FLauncher
 * Copyright (C) 2021  Étienne Fesser
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package me.efesser.flauncher

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackgroundAppPolicyTest {
    private val selfPackage = "com.amian.flauncherami"
    private val targetPackage = "com.plexapp.android"

    @Test
    fun closesOtherUserApps() {
        assertTrue(BackgroundAppPolicy.shouldClose("tv.pluto.android", selfPackage, targetPackage))
        assertTrue(BackgroundAppPolicy.shouldClose("com.amazon.amazonvideo.livingroom", selfPackage, targetPackage))
    }

    @Test
    fun keepsLauncherAndTarget() {
        assertFalse(BackgroundAppPolicy.shouldClose(selfPackage, selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose(targetPackage, selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose(null, selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("", selfPackage, targetPackage))
    }

    @Test
    fun keepsSystemPackages() {
        assertFalse(BackgroundAppPolicy.shouldClose("com.google.android.gms", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.google.android.gms.persistent", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.google.android.webview", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.android.webview", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.google.android.apps.mediashell", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("android", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("android.ext.services", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.android.systemui", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.android.phone", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.xiaomi.mitv.updateservice", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.mediatek.tvinput", selfPackage, targetPackage))
    }

    @Test
    fun doesNotTreatAndroidSuffixAsTheAndroidPackage() {
        assertTrue(BackgroundAppPolicy.shouldClose("com.plexapp.android", "com.amian.flauncherami", "tv.pluto.android"))
    }

    @Test
    fun keepsInputMethods() {
        assertFalse(BackgroundAppPolicy.shouldClose("com.google.android.inputmethod.latin", selfPackage, targetPackage))
        assertFalse(BackgroundAppPolicy.shouldClose("com.android.latinime", selfPackage, targetPackage))
    }
}
