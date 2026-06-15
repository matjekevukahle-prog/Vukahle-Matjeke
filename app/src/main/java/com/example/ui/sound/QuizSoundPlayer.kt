package com.example.ui.sound

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

class QuizSoundPlayer {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun playCorrectSound() {
        scope.launch {
            try {
                // Play double upbeat retro chime: C5 (523 Hz) then E5 (659 Hz)
                playTone(523.25, 80)
                kotlinx.coroutines.delay(40)
                playTone(659.25, 140)
            } catch (e: Exception) {
                Log.e("SoundPlayer", "Error playing correct sound", e)
            }
        }
    }

    fun playIncorrectSound() {
        scope.launch {
            try {
                // Play a low downward buzzer: 220 Hz down to 164 Hz
                playTone(220.0, 100)
                kotlinx.coroutines.delay(30)
                playTone(164.81, 240)
            } catch (e: Exception) {
                Log.e("SoundPlayer", "Error playing incorrect sound", e)
            }
        }
    }

    private fun playTone(frequency: Double, durationMs: Int) {
        val sampleRate = 22050
        val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
        val generatedSnd = ShortArray(numSamples)

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val rawSine = sin(2.0 * Math.PI * frequency * t)

            // Dynamic volume envelope (fade-in 10%, steady 60%, fade-out 30%) to eliminate popping noises
            val volume = when {
                i < numSamples * 0.1 -> i.toDouble() / (numSamples * 0.1)
                i > numSamples * 0.7 -> 1.0 - (i - numSamples * 0.7) / (numSamples * 0.3)
                else -> 1.0
            }

            generatedSnd[i] = (rawSine * 32767.0 * volume * 0.5).toInt().toShort() // Keep a comfortable volume scale (0.5)
        }

        val audioTrack = AudioTrack(
            AudioManager.STREAM_MUSIC,
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            numSamples * 2,
            AudioTrack.MODE_STATIC
        )
        audioTrack.write(generatedSnd, 0, numSamples)
        audioTrack.play()

        try {
            // Block this helper thread just until the sound completes, then immediately release the hardware resource
            Thread.sleep(durationMs.toLong() + 15)
        } catch (_: InterruptedException) {
        } finally {
            audioTrack.release()
        }
    }
}
