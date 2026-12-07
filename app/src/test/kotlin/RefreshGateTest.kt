package ru.nto.guestmanagement.mobile.ui.refresh

import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.Assert.*

class RefreshGateTest {

    @Test
    fun firstLaunch() = runBlocking {
        val gate = RefreshGate()

        val job = gate.launch(this) {}

        assertNotNull(job)
    }

    @Test
    fun doubleLaunch() = runBlocking {
        val gate = RefreshGate()
        val job = gate.launch(this) {
            awaitCancellation()
        }
        val job2 = gate.launch(this) {}
        assertNotNull(job)
        assertNull(job2)
        gate.cancel()
    }

    @Test
    fun launchNext() = runBlocking {
        val gate = RefreshGate()
        val job = gate.launch(this) {}
        job?.join()
        val job2 = gate.launch(this) {}
        assertNotNull(job)
        assertNotNull(job2)
    }

    @Test
    fun cancelLaunch() = runBlocking {
        val gate = RefreshGate()
        val job = gate.launch(this) {
            awaitCancellation()
        }
        assertNotNull(job)
        gate.cancel()
        job?.join()
        assertTrue(job?.isCancelled == true)
    }

    @Test
    fun afterCancel() = runBlocking {
        val gate = RefreshGate()
        val job = gate.launch(this) {
            awaitCancellation()
        }
        assertNotNull(job)
        gate.cancel()
        val job2 = gate.launch(this) {}
        assertNotNull(job2)
    }

    @Test
    fun cancelWithoutLaunch()  {
        val gate = RefreshGate()
        gate.cancel()
    }
}