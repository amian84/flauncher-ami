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

import java.util.Locale

internal object BackgroundAppPolicy {
    private val protectedPrefixes = listOf(
            "com.xiaomi.mitv.updateservice",
            "com.mediatek",
            "mitv.service",
            "com.xiaomi.mitv.hotkey.dispatcher",
            "hotkey.dispatcher",
            "partnercustomizer",
            "tv.remote.service",
            "mediaexplorer",
            "com.google.android.gms",
            "com.google.android.webview",
            "com.android.webview",
            "com.google.android.apps.mediashell",
            "android",
            "com.android.systemui",
            "com.android.phone",
    )

    fun shouldClose(packageName: String?, selfPackage: String, targetPackage: String): Boolean {
        if (packageName.isNullOrEmpty()) {
            return false
        }
        if (packageName == selfPackage || packageName == targetPackage) {
            return false
        }
        if (isInputMethod(packageName) || isProtected(packageName)) {
            return false
        }
        return true
    }

    private fun isProtected(pkg: String): Boolean = protectedPrefixes.any { matchesProtected(pkg, it) }

    private fun isInputMethod(pkg: String): Boolean {
        val lower = pkg.lowercase(Locale.US)
        return lower.contains("inputmethod")
                || lower.contains("keyboard")
                || lower.contains(".ime")
                || lower.endsWith(".ime")
                || lower.contains("latinime")
    }

    private fun matchesProtected(pkg: String, token: String): Boolean {
        if (token == "android") {
            return pkg == "android" || pkg.startsWith("android.")
        }
        if (pkg == token || pkg.startsWith(token)) {
            return true
        }
        return pkg.contains(".$token")
    }
}
