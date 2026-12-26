package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Generates a soft, serene Indian-inspired ambient melody (warm tanpura Sa-Pa drone
 * layered with delicate pentatonic chime plucks in Raga Bhupali) completely on-device.
 * Never autoplays — only starts when explicitly triggered by a user gesture.
 */
class AmbientMusicEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var playJob: Job? = null
    private var audioTrack: AudioTrack? = null

    private val sampleRate = 22050
    // Gentle Bhupali / pentatonic frequencies in Hz (Sa=D4, Re=E4, Ga=F#4, Pa=A4, Dha=B4, Sa'=D5)
    private val melodyNotes = doubleArrayOf(
        293.66, 329.63, 369.99, 440.00, 493.88, 587.33,
        493.88, 440.00, 369.99, 440.00, 329.63, 293.66,
    )

    @Volatile
    private var isPlaying = false

    fun start() {
        if (isPlaying) return
        isPlaying = true
        playJob = scope.launch {
            try {
                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                ).coerceAtLeast(sampleRate / 4)

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build(),
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build(),
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                audioTrack = track
                track.play()

                val chunkSize = 1024
                val buffer = ShortArray(chunkSize)
                val noteIntervalSamples = (sampleRate * 2.4).toLong() // gentle calm cadence
                var sampleIndex = 0L
                var noteIndex = 0
                var currentFreq = melodyNotes[0]
                var noteStartSample = 0L

                val saDrone = 146.83 // D3
                val paDrone = 220.00 // A3
                val saOctave = 293.66 // D4 (very soft)

                while (isActive && isPlaying) {
                    for (i in 0 until chunkSize) {
                        val t = sampleIndex.toDouble() / sampleRate

                        // Trigger next delicate chime/harp pluck
                        if (sampleIndex - noteStartSample >= noteIntervalSamples) {
                            noteStartSample = sampleIndex
                            noteIndex = (noteIndex + 1) % melodyNotes.size
                            currentFreq = melodyNotes[noteIndex]
                        }

                        // Soft fade-in over first 1.2s
                        val masterFade = ((sampleIndex.toDouble() / (sampleRate * 1.2)).coerceIn(0.0, 1.0))

                        // Warm breathing tanpura drone
                        val breath = 0.72 + 0.28 * sin(2.0 * PI * 0.12 * t)
                        val drone = (
                            0.18 * sin(2.0 * PI * saDrone * t) +
                                0.08 * sin(2.0 * PI * (saDrone * 2.0) * t) +
                                0.12 * sin(2.0 * PI * paDrone * t) +
                                0.05 * sin(2.0 * PI * saOctave * t)
                            ) * breath

                        // Soft plucked sitar/chime overtone
                        val nt = (sampleIndex - noteStartSample).toDouble() / sampleRate
                        val attack = (nt / 0.03).coerceIn(0.0, 1.0)
                        val decay = exp(-nt * 1.65)
                        val pluckEnv = attack * decay
                        val pluck = (
                            0.42 * sin(2.0 * PI * currentFreq * nt) +
                                0.16 * sin(2.0 * PI * currentFreq * 2.0 * nt) * exp(-nt * 2.6) +
                                0.07 * sin(2.0 * PI * currentFreq * 3.0 * nt) * exp(-nt * 4.0)
                            ) * pluckEnv

                        val mixed = (drone + pluck) * masterFade * 0.34
                        buffer[i] = (mixed.coerceIn(-0.98, 0.98) * Short.MAX_VALUE).toInt().toShort()
                        sampleIndex++
                    }
                    track.write(buffer, 0, chunkSize)
                }
            } catch (_: Throwable) {
                // Swallow gracefully on devices without audio output hardware
            } finally {
                releaseTrack()
            }
        }
    }

    fun stop() {
        isPlaying = false
        playJob?.cancel()
        playJob = null
        releaseTrack()
    }

    fun release() {
        stop()
        scope.cancel()
    }

    private fun releaseTrack() {
        val track = audioTrack
        audioTrack = null
        if (track != null) {
            try {
                if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    track.pause()
                    track.flush()
                }
                track.release()
            } catch (_: Throwable) {
                // Ignore already released
            }
        }
    }
}
