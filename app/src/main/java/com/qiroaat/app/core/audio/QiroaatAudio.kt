package com.qiroaat.app.core.audio

import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import androidx.annotation.RawRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.qiroaat.app.R
import java.util.Locale

object QiroaatAudio {
    fun letterSpeechText(letterId: Int): String? = when (letterId) {
        1 -> "أَ"
        2 -> "بَ"
        3 -> "تَ"
        4 -> "ثَ"
        5 -> "جَ"
        6 -> "حَ"
        7 -> "خَ"
        else -> null
    }

    fun letterSpeechText(arabic: String): String? = when (arabic.filterNot { it.isWhitespace() }) {
        "اَ", "ا", "أَ", "أ" -> "أَ"
        "بَ", "ب" -> "بَ"
        "تَ", "ت" -> "تَ"
        "ثَ", "ث" -> "ثَ"
        "جَ", "ج" -> "جَ"
        "حَ", "ح" -> "حَ"
        "خَ", "خ" -> "خَ"
        else -> null
    }

    @RawRes
    fun letterAudioRes(letterId: Int): Int? = when (letterId) {
        1 -> R.raw.letter_a
        2 -> R.raw.letter_ba
        3 -> R.raw.letter_ta
        4 -> R.raw.letter_tsa
        5 -> R.raw.letter_ja
        6 -> R.raw.letter_ha
        7 -> R.raw.letter_kha
        else -> null
    }

    @RawRes
    fun letterAudioRes(arabic: String): Int? = when (arabic.filterNot { it.isWhitespace() }) {
        "اَ", "ا" -> R.raw.letter_a
        "بَ", "ب" -> R.raw.letter_ba
        "تَ", "ت" -> R.raw.letter_ta
        "ثَ", "ث" -> R.raw.letter_tsa
        "جَ", "ج" -> R.raw.letter_ja
        "حَ", "ح" -> R.raw.letter_ha
        "خَ", "خ" -> R.raw.letter_kha
        else -> null
    }
}

@Composable
fun rememberQiroaatAudioPlayer(): (Int) -> Unit {
    val context = LocalContext.current
    val playerState: MutableState<MediaPlayer?> = remember { mutableStateOf(null) }

    DisposableEffect(Unit) {
        onDispose {
            playerState.value?.release()
            playerState.value = null
        }
    }

    return remember(context) {
        { resId ->
            playerState.value?.release()
            playerState.value = MediaPlayer.create(context, resId)?.apply {
                setOnCompletionListener { player ->
                    player.release()
                    if (playerState.value === player) {
                        playerState.value = null
                    }
                }
                start()
            }
        }
    }
}

@Composable
fun rememberQiroaatSpeechPlayer(): (String) -> Unit {
    val context = LocalContext.current
    val ttsState: MutableState<TextToSpeech?> = remember { mutableStateOf(null) }
    val isReadyState = remember { mutableStateOf(false) }
    val pendingTextState: MutableState<String?> = remember { mutableStateOf(null) }
    val mainHandler = remember { Handler(Looper.getMainLooper()) }

    fun speakNow(tts: TextToSpeech, text: String) {
        tts.stop()
        tts.playSilentUtterance(80, TextToSpeech.QUEUE_FLUSH, "qiroaat_silence_${System.nanoTime()}")
        tts.speak(text, TextToSpeech.QUEUE_ADD, null, "qiroaat_${System.nanoTime()}")
    }

    DisposableEffect(context) {
        val ttsHolder = arrayOfNulls<TextToSpeech>(1)
        val tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val arabicLocale = Locale("ar")
                val currentTts = ttsHolder[0] ?: ttsState.value
                currentTts?.language = arabicLocale
                currentTts?.setSpeechRate(0.72f)
                currentTts?.setPitch(1.05f)
                currentTts?.playSilentUtterance(100, TextToSpeech.QUEUE_FLUSH, "qiroaat_warmup")
                isReadyState.value = true
                val pendingText = pendingTextState.value
                if (currentTts != null && pendingText != null) {
                    pendingTextState.value = null
                    mainHandler.postDelayed({ speakNow(currentTts, pendingText) }, 160)
                }
            }
        }
        ttsHolder[0] = tts
        ttsState.value = tts

        onDispose {
            mainHandler.removeCallbacksAndMessages(null)
            tts.stop()
            tts.shutdown()
            ttsState.value = null
            isReadyState.value = false
            pendingTextState.value = null
        }
    }

    return remember(context) {
        { text ->
            val tts = ttsState.value
            if (tts != null && isReadyState.value) {
                speakNow(tts, text)
            } else {
                pendingTextState.value = text
            }
        }
    }
}
