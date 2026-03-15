package io.nilsonaguiar.khorn.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import org.junit.jupiter.api.Test

class FallbackWindowTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun `fallback content should display the correct text`() = runComposeUiTest {
        setContent {
            FallbackContent()
        }

        onNodeWithText("No terminal detected. Fallback window active.").assertExists()
    }
}
