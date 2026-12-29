package com.mynfcidentity.hce

import android.nfc.cardemulation.HostApduService
import android.os.Bundle
import android.util.Log

/**
 * MY NFC IDENTITY için temel Host Card Emulation (HCE) servisi.
 * Okuyucu cihazdan gelen APDU komutlarını karşılar.
 */
class IdentityHceService : HostApduService() {

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        val hex = commandApdu?.joinToString("") { "%02X".format(it) } ?: ""
        Log.d("MyNfcIdentityHce", "Gelen APDU: $hex")

        // Geçici durum kodu: 6A82 (Dosya/uygulama bulunamadı) - NDEF adımı eklenince güncellenecek.
        return byteArrayOf(0x6A.toByte(), 0x82.toByte())
    }

    override fun onDeactivated(reason: Int) {
        Log.d("MyNfcIdentityHce", "HCE bağlantısı kapandı. Sebep: $reason")
    }
}
