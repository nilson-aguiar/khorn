package io.nilsonaguiar.khorn

class TerminalDetector {
    fun isTerminalAvailable(): Boolean {
        // In JVM, System.console() returns non-null if there is a TTY.
        return System.console() != null
    }
}
