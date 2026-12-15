package com.olvera.mira.ui

import com.olvera.mira.ui.camera.tiltFromGravity
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.math.cos
import kotlin.math.sin

class TiltTest {

    private fun gravity(degrees: Double): Pair<Float, Float> {
        val r = Math.toRadians(degrees)
        return (9.8 * sin(r)).toFloat() to (9.8 * cos(r)).toFloat()
    }

    @Test
    fun `upright portrait is level`() {
        assertEquals(0f, tiltFromGravity(0f, 9.8f), 0.01f)
    }

    @Test
    fun `small portrait tilt is reported`() {
        val (x, y) = gravity(5.0)
        assertEquals(5f, tiltFromGravity(x, y), 0.01f)
    }

    @Test
    fun `landscape hold snaps to the nearest orientation`() {
        val (x, y) = gravity(87.0)
        assertEquals(-3f, tiltFromGravity(x, y), 0.01f)
    }
}
