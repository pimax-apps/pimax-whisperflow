package com.pimax.whisperflow

import org.junit.Assert.*
import org.junit.Test

/**
 * Tests for SettingsDataStore constants — pins the owner-baked fresh-install
 * defaults (Dec 2026) so a future release can't silently revert them.
 */
class SettingsDefaultsTest {

    @Test
    fun `DEFAULT_SERVER_URL is the owner's Mac Tailscale IP`() {
        assertEquals("100.77.85.77", SettingsDataStore.DEFAULT_SERVER_URL)
    }

    @Test
    fun `DEFAULT_TASKS_URL is empty — derived from server URL`() {
        assertEquals("", SettingsDataStore.DEFAULT_TASKS_URL)
    }

    @Test
    fun `DEFAULT_STREAK_URL is empty — derived from server URL`() {
        assertEquals("", SettingsDataStore.DEFAULT_STREAK_URL)
    }

    @Test
    fun `DEFAULT_ASSISTANT_URL is empty — derived from server URL`() {
        assertEquals("", SettingsDataStore.DEFAULT_ASSISTANT_URL)
    }

    @Test
    fun `DEFAULT_GATEWAY_URL points at the owner's Mac gateway`() {
        assertEquals("http://100.77.85.77:8068", SettingsDataStore.DEFAULT_GATEWAY_URL)
    }

    @Test
    fun `gateway default host matches server default host`() {
        val serverHost = SettingsDataStore.DEFAULT_SERVER_URL
        val gatewayHost = SettingsDataStore.DEFAULT_GATEWAY_URL
            .removePrefix("http://").removePrefix("https://").substringBefore(':')
        assertEquals(serverHost, gatewayHost)
    }

    @Test
    fun `DEFAULT_LANGUAGE is English — owner hard-lock`() {
        assertEquals("English", SettingsDataStore.DEFAULT_LANGUAGE)
    }

    @Test
    fun `DEFAULT_TASK is transcribe`() {
        assertEquals("transcribe", SettingsDataStore.DEFAULT_TASK)
    }

    @Test
    fun `DEFAULT_INFERENCE_MODE is LLM_GATEWAY`() {
        assertEquals("LLM_GATEWAY", SettingsDataStore.DEFAULT_INFERENCE_MODE)
    }

    @Test
    fun `DEFAULT_LOCAL_MODEL is TINY`() {
        assertEquals("TINY", SettingsDataStore.DEFAULT_LOCAL_MODEL)
    }

    @Test
    fun `DEFAULT_CHUNK_INTERVAL_MS is positive and reasonable`() {
        val v = SettingsDataStore.DEFAULT_CHUNK_INTERVAL_MS
        assertTrue("chunk interval should be >= 500ms", v >= 500L)
        assertTrue("chunk interval should be <= 5000ms", v <= 5000L)
    }

    @Test
    fun `DEFAULT_SILENCE_TIMEOUT_MS is positive and reasonable`() {
        val v = SettingsDataStore.DEFAULT_SILENCE_TIMEOUT_MS
        assertTrue("silence timeout should be >= 500ms", v >= 500L)
        assertTrue("silence timeout should be <= 10000ms", v <= 10000L)
    }

    @Test
    fun `DEFAULT_HALLUCINATION_THRESHOLD is between 0 and 1`() {
        val v = SettingsDataStore.DEFAULT_HALLUCINATION_THRESHOLD
        assertTrue("hallucination threshold should be > 0", v > 0f)
        assertTrue("hallucination threshold should be < 1", v < 1f)
    }

    @Test
    fun `DEFAULT_SERVER_PORT is a valid port number`() {
        val p = SettingsDataStore.DEFAULT_SERVER_PORT
        assertTrue("server port should be > 1024", p > 1024)
        assertTrue("server port should be < 65536", p < 65536)
    }

    @Test
    fun `DEFAULT_TASKS_ENABLED is true — owner has Tasks on`() {
        assertEquals("true", SettingsDataStore.DEFAULT_TASKS_ENABLED)
    }

    @Test
    fun `DEFAULT_MC_ENABLED is true — owner has Mac Continuity on`() {
        assertTrue(SettingsDataStore.DEFAULT_MC_ENABLED)
    }

    @Test
    fun `DEFAULT_MC_TARGET is mac`() {
        assertEquals(SettingsDataStore.MC_TARGET_MAC, SettingsDataStore.DEFAULT_MC_TARGET)
    }

    @Test
    fun `DEFAULT_ASSISTANT_STOP_MODE is manual — owner preference`() {
        assertEquals(SettingsDataStore.ASSISTANT_STOP_MANUAL, SettingsDataStore.DEFAULT_ASSISTANT_STOP_MODE)
    }

    @Test
    fun `DEFAULT_TOAST_TEMPLATE is the owner's task template`() {
        assertEquals("✅ Task: {text}", SettingsDataStore.DEFAULT_TOAST_TEMPLATE)
    }
}
