package com.woundcopilot.android

import android.media.MediaRecorder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MicModeTest {
    @Test fun normalMicrophoneIsTheDefault() {
        assertEquals(MediaRecorder.AudioSource.MIC, MicMode.audioSource(null))
        assertEquals(MediaRecorder.AudioSource.MIC, MicMode.audioSource("normal"))
        assertEquals(MediaRecorder.AudioSource.MIC, MicMode.audioSource("anything else"))
        assertFalse(MicMode.isSpeech(null))
    }

    @Test fun speechMicrophoneOnlyWhenChosen() {
        assertTrue(MicMode.isSpeech("speech"))
        assertEquals(MediaRecorder.AudioSource.VOICE_RECOGNITION, MicMode.audioSource("speech"))
    }
}
