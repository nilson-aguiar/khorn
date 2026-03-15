package io.nilsonaguiar.khorn

import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

class TerminalDetectorTest {
    @Test
    fun `isTerminalAvailable should return a boolean`() {
        val detector = TerminalDetector()
        val result = detector.isTerminalAvailable()
        // We just care that it returns a boolean, not necessarily true or false
        // since it depends on the environment where the test is running.
        assertNotNull(result)
    }
}
