package io.element.android.x

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.app.LocaleManager
import android.os.LocaleList
import java.util.Locale
import androidx.core.app.ActivityCompat
import org.json.JSONArray
import java.net.URL
import kotlin.concurrent.thread

/** 灵犀默认: 中文、通知权限首启申请、应用内更新检查 (浅色/气泡/已读/在线为代码默认). */
object LingxiDefaults {
    fun apply(activity: Activity) {
        val prefs = activity.getSharedPreferences("lingxi", Activity.MODE_PRIVATE)
        if (!prefs.getBoolean("defaultsApplied", false)) {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.getSystemService(LocaleManager::class.java)?.applicationLocales = LocaleList.forLanguageTags("zh-CN")
            } else {
                @Suppress("DEPRECATION")
                activity.resources.updateConfiguration(
                    android.content.res.Configuration(activity.resources.configuration).apply { setLocale(Locale.SIMPLIFIED_CHINESE) },
                    activity.resources.displayMetrics,
                )
            }
            prefs.edit().putBoolean("defaultsApplied", true).apply()
        }
        if (Build.VERSION.SDK_INT >= 33 &&
            ActivityCompat.checkSelfPermission(activity, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(activity, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
        }
        checkUpdate(activity)
    }

    private fun checkUpdate(activity: Activity) {
        thread {
            runCatching {
                val json = URL("https://api.github.com/repos/TUTAjimha/element-x-android/releases?per_page=20")
                    .openConnection().apply { setRequestProperty("Accept", "application/vnd.github+json") }
                    .getInputStream().bufferedReader().readText()
                val releases = JSONArray(json)
                for (i in 0 until releases.length()) {
                    val r = releases.getJSONObject(i)
                    val tag = r.optString("tag_name")
                    val run = tag.removePrefix("lingxi-").toIntOrNull() ?: continue
                    if (run <= BuildConfig.LINGXI_RUN) return@runCatching
                    val assets = r.optJSONArray("assets") ?: continue
                    var apk: String? = null
                    for (j in 0 until assets.length()) {
                        val a = assets.getJSONObject(j)
                        if (a.optString("name").endsWith(".apk")) apk = a.optString("browser_download_url")
                    }
                    val url = apk ?: return@runCatching
                    activity.runOnUiThread {
                        if (!activity.isFinishing) {
                            AlertDialog.Builder(activity)
                                .setTitle("灵犀有新版本")
                                .setMessage("发现新版 (lingxi-$run)，点更新下载安装，数据不会丢。")
                                .setPositiveButton("更新") { _, _ ->
                                    activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                }
                                .setNegativeButton("稍后", null)
                                .show()
                        }
                    }
                    return@runCatching
                }
            }
        }
    }
}
