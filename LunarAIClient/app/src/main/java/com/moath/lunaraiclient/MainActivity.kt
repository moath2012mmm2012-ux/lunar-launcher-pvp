package com.moath.lunaraiclient

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 16, 24)
    private val panel = Color.rgb(26, 31, 43)
    private val cyan = Color.rgb(67, 205, 245)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 22)
            setBackgroundColor(bg)
        }
        page.addView(label("LUNAR  •  AI CLIENT", 23f, Color.WHITE, true))
        page.addView(label("تجربة Java بأسلوب Lunar لماين كرافت Bedrock", 14f, cyan, false))
        page.addView(space(22))

        val status = TextView(this).apply {
            text = "المساعد الذكي • الواجهة التجريبية"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(16, 18, 16, 18)
            setBackgroundColor(panel)
        }
        page.addView(status)

        page.addView(section("القائمة الرئيسية"))
        page.addView(action("Singleplayer  •  لاعب واحد") {
            toast("هذه واجهة تصميمية؛ تشغيل العالم يتم من Minecraft.")
        })
        page.addView(action("Multiplayer  •  اللعب الجماعي") {
            toast("افتح Minecraft للانضمام إلى الخوادم.")
        })
        page.addView(action("Options  •  الإعدادات") {
            toast("إعدادات تخصيص الواجهة ستضاف في الإصدارات القادمة.")
        })

        page.addView(section("مساعد ChatGPT"))
        page.addView(action("تفعيل الزر العائم") { enableOverlay() })
        page.addView(action("إيقاف الزر العائم") {
            stopService(Intent(this, FloatingAssistantService::class.java))
            toast("تم طلب إيقاف المساعد العائم.")
        })
        page.addView(label(
            "ملاحظة: هذه نسخة أولية للواجهة والزر العائم. مشاهدة اللعبة، ربط ChatGPT، والتحكم التلقائي لم تُنفّذ بعد.",
            12f, Color.LTGRAY, false
        ))
        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun enableOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName"))
            startActivity(intent)
            toast("اسمح بالظهور فوق التطبيقات، ثم ارجع واضغط تفعيل.")
        } else {
            startService(Intent(this, FloatingAssistantService::class.java))
            toast("تم تشغيل الزر العائم.")
        }
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 7, 0, 7)
        }

    private fun section(text: String) = label(text, 16f, cyan, true).apply {
        setPadding(0, 20, 0, 8)
    }

    private fun action(text: String, run: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(panel)
            setOnClickListener { run() }
            val p = LinearLayout.LayoutParams(-1, -2)
            p.bottomMargin = 8
            layoutParams = p
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, height)
    }

    private fun toast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}
