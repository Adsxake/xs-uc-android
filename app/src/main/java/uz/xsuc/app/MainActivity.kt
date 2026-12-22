package uz.xsuc.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 16, 14)
    private val panel = Color.rgb(27, 33, 28)
    private val gold = Color.rgb(220, 177, 82)
    private val muted = Color.rgb(174, 181, 171)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun showHome() {
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(24))
        }
        scroll.addView(page)

        page.addView(text("XS UC", 30, gold, true))
        page.addView(text("PLAYER REWARDS PLATFORM", 11, muted, true))
        page.addView(space(24))
        page.addView(card("UC BALANSI", "0 UC", "Mukofotlaringiz shu yerda ko‘rinadi"))
        page.addView(space(16))
        page.addView(text("XIZMATLAR", 14, gold, true))
        page.addView(space(8))
        page.addView(actionButton("Vazifalar", "Topshiriqlarni bajarib mukofot oling") {
            showInfo("Vazifalar", "Vazifalar server API ulangandan keyin shu yerda ko‘rinadi.")
        })
        page.addView(actionButton("Referal", "Do‘stlaringizni taklif qiling") {
            showInfo("Referal", "Shaxsiy taklif havolangiz server bilan bog‘langandan keyin ko‘rinadi.")
        })
        page.addView(actionButton("UC yechish", "Mukofot uchun so‘rov yuborish") {
            showInfo("UC yechish", "UC so‘rovlari server orqali qo‘lda ko‘rib chiqiladi.")
        })
        page.addView(actionButton("Profil", "Hisobingiz va sozlamalar") {
            showInfo("Profil", "Profil va kirish oynasi keyingi bosqichda API bilan ulanadi.")
        })
        page.addView(space(20))
        page.addView(text("XS UC • Native Android", 12, muted, false))
        setContentView(scroll)
    }

    private fun showInfo(title: String, message: String) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(24), dp(24), dp(24), dp(24))
            setBackgroundColor(bg)
        }
        layout.addView(text(title, 25, gold, true))
        layout.addView(space(16))
        layout.addView(text(message, 16, Color.WHITE, false))
        layout.addView(space(24))
        layout.addView(button("Orqaga") { showHome() })
        setContentView(layout)
    }

    private fun card(title: String, value: String, subtitle: String): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(panel)
        }
        box.addView(text(title, 12, muted, true))
        box.addView(space(8))
        box.addView(text(value, 32, gold, true))
        box.addView(text(subtitle, 13, muted, false))
        return box
    }

    private fun actionButton(title: String, subtitle: String, click: () -> Unit): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            setBackgroundColor(panel)
            isClickable = true
            isFocusable = true
            setOnClickListener { click() }
        }
        box.addView(text(title, 17, Color.WHITE, true))
        box.addView(space(4))
        box.addView(text(subtitle, 12, muted, false))
        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = dp(10)
        box.layoutParams = params
        return box
    }

    private fun button(label: String, click: () -> Unit) = Button(this).apply {
        text = label
        setTextColor(Color.BLACK)
        setBackgroundColor(gold)
        setOnClickListener { click() }
    }

    private fun text(value: String, size: Int, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
