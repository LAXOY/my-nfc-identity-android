package com.mynfcidentity

import android.content.Intent
import android.nfc.NfcAdapter
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * MY NFC IDENTITY ana ekranı.
 * NFC donanımını ve açık/kapalı durumunu kontrol eder; yedek paylaşım sunar.
 */
class MainActivity : AppCompatActivity() {

    private var nfcAdapter: NfcAdapter? = null
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        val title = TextView(this).apply {
            text = "MY NFC IDENTITY"
            textSize = 24f
        }

        statusText = TextView(this).apply {
            textSize = 16f
            setPadding(0, 32, 0, 32)
        }

        val settingsButton = Button(this).apply {
            text = "NFC Ayarlarını Aç"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NFC_SETTINGS))
            }
        }

        val shareButton = Button(this).apply {
            text = "Profil Bağlantısını Paylaş (Yedek)"
            setOnClickListener {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "https://example.com")
                }
                startActivity(Intent.createChooser(shareIntent, "Profili Paylaş"))
            }
        }

        layout.addView(title)
        layout.addView(statusText)
        layout.addView(settingsButton)
        layout.addView(shareButton)
        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        refreshNfcStatus()
    }

    private fun refreshNfcStatus() {
        val adapter = nfcAdapter
        statusText.text = when {
            adapter == null -> "Durum: Bu cihazda NFC donanımı bulunamadı."
            !adapter.isEnabled -> "Durum: NFC kapalı. HCE ve paylaşım için NFC'yi açın."
            else -> "Durum: NFC açık ve hazır. (iPhone HCE testi fiziksel olarak doğrulanmalıdır.)"
        }
    }
}
