package com.woundcopilot.android

import android.media.MediaRecorder

/**
 * Which microphone setting the recorder asks Android for. "speech" uses the setting Android tunes for voices
 * (it usually applies less music-style processing). The normal setting stays the default, and the recorder falls
 * back to it if a phone refuses the speech setting, so recording never fails because of this choice.
 */
internal object MicMode {
    const val VAULT_KEY = "mic-mode"
    const val SPEECH = "speech"

    fun isSpeech(stored: String?): Boolean = stored == SPEECH

    fun audioSource(stored: String?): Int =
        if (isSpeech(stored)) MediaRecorder.AudioSource.VOICE_RECOGNITION else MediaRecorder.AudioSource.MIC
}
