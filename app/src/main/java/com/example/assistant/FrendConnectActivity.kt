package com.example.assistant

import android.app.Activity
import android.content.Intent
import android.os.Bundle

/**
 * Frend Connect — вход для голосового ассистента Frend.
 * Ассистент открывает этот невидимый экран с extra "command": экран открывает нужный раздел приложения и сразу закрывается.
 * Какие команды есть и какими фразами их просить — в AndroidManifest.xml (meta-data com.frend.capabilities).
 */
class FrendConnectActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val target = route(intent?.getStringExtra("command") ?: "open")
        target.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        try {
            startActivity(target)
        } catch (_: RuntimeException) {
            // раздел недоступен на этом телефоне — просто закрываемся
        }
        finish()
    }

    private fun route(command: String): Intent = when (command) {
        "player" -> Intent(this, PlayerActivity::class.java)
        else -> Intent(this, MusicActivity::class.java)
    }
}
