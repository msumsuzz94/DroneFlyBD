package com.example

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name and applicationId match Drone Fly BD release config`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Drone Fly BD", appName)
        assertTrue(context.packageName.startsWith("com.aistudio.droneflybd"))
    }

    @Test
    fun `manifest uses least-privilege permissions and no broad storage permissions`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val packageInfo = context.packageManager.getPackageInfo(
            context.packageName,
            PackageManager.GET_PERMISSIONS
        )
        val perms = packageInfo.requestedPermissions?.toSet().orEmpty()
        assertTrue(Manifest.permission.INTERNET in perms)
        assertFalse(Manifest.permission.READ_EXTERNAL_STORAGE in perms)
        assertFalse(Manifest.permission.WRITE_EXTERNAL_STORAGE in perms)
        assertFalse("android.permission.READ_MEDIA_IMAGES" in perms)
    }

    @Test
    fun `app is native Compose and not a WebView wrapper`() {
        val mainActivityClass = MainActivity::class.java
        val fields = mainActivityClass.declaredFields.map { it.type.name }
        assertFalse(fields.any { it.contains("WebView", ignoreCase = true) })
    }
}
