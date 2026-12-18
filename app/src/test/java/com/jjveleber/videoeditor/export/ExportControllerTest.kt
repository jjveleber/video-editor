package com.jjveleber.videoeditor.export

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class ExportControllerTest {
    @After
    fun tearDown() {
        ExportController.update(ExportState.Idle)
    }

    @Test
    fun resetDoesNotInterruptRunning() {
        ExportController.update(ExportState.Running(40))
        ExportController.reset()
        assertEquals(ExportState.Running(40), ExportController.state.value)
    }

    @Test
    fun resetClearsFinishedStates() {
        ExportController.update(ExportState.Done("content://x"))
        ExportController.reset()
        assertEquals(ExportState.Idle, ExportController.state.value)
        ExportController.update(ExportState.Failed("boom"))
        ExportController.reset()
        assertEquals(ExportState.Idle, ExportController.state.value)
    }

    @Test
    fun failIfRunningFailsARunningExport() {
        ExportController.begin(setOf("content://a"))
        assertEquals(true, ExportController.failIfRunning("Export timed out"))
        assertEquals(ExportState.Failed("Export timed out"), ExportController.state.value)
        assertEquals(emptySet<String>(), ExportController.activeUris)
    }

    @Test
    fun failIfRunningKeepsTheFirstResult() {
        ExportController.update(ExportState.Failed("first"))
        assertEquals(false, ExportController.failIfRunning("second"))
        assertEquals(ExportState.Failed("first"), ExportController.state.value)
        ExportController.update(ExportState.Done("content://x"))
        assertEquals(false, ExportController.failIfRunning("late"))
        assertEquals(ExportState.Done("content://x"), ExportController.state.value)
    }
}
