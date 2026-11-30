package com.example.assistant

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Frend Connect — тихие команды плеера Harmonia от голосового ассистента Frend: пауза, дальше, назад, лайк,
 * что играет. Команда уходит в MusicService; ответ для ассистента — в resultData.
 */
class FrendConnectReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val command = intent.getStringExtra("command") ?: run { resultData = "Нет команды"; return }
        resultData = when (command) {
            "status" -> PlayerState.track?.let { t ->
                (if (PlayerState.playing) "Играет: " else "На паузе: ") + t.title + if (t.artist.isNotBlank()) " — ${t.artist}" else ""
            } ?: "Сейчас ничего не играет"
            "pause" -> send(context, MusicService.ACTION_PAUSE, "Пауза")
            "resume" -> send(context, MusicService.ACTION_RESUME, "Продолжаю")
            "next" -> send(context, MusicService.ACTION_NEXT, "Следующий трек")
            "prev" -> send(context, MusicService.ACTION_PREV, "Предыдущий трек")
            "like" -> send(context, MusicService.ACTION_LIKE, "Лайк")
            "stop" -> send(context, MusicService.ACTION_STOP, "Стоп")
            else -> "Harmonia не знает команду «$command»"
        }
    }

    /** Плеер работает (играет или на паузе) — команда сразу в MusicService; не запущен — подскажем открыть. */
    private fun send(context: Context, action: String, done: String): String {
        if (PlayerState.track == null) return "Плеер Harmonia сейчас не запущен — скажи «открой гармонию»"
        return try {
            context.startService(Intent(context, MusicService::class.java).setAction(action))
            done
        } catch (_: Exception) {
            "Плеер Harmonia сейчас не отвечает — открой его"
        }
    }
}
