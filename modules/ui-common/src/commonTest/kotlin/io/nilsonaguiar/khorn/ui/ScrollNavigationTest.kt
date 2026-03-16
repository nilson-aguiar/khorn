package io.nilsonaguiar.khorn.ui

import kotlinx.coroutines.runBlocking
import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class ScrollNavigationTest {

    @Test
    fun `adjustScroll scrolls down when item is below viewport`() {
        runBlocking {
            val state = GlobalUIState()
            val viewportHeight = 100
            val rowHeight = 25f
            
            // Viewport at root [50, 150]
            state.viewportYInRoot = 50f
            
            // Item is below viewport. Item bottom is at 175 relative to root.
            state.focusYInRoot = 150f
            state.focusHeight = rowHeight
            
            // Initial scroll is 0
            state.adjustScroll(viewportHeight)
            
            // viewportBottomInRoot is 150. itemBottomInRoot is 175.
            // currentScroll is 0. 
            // scroll to currentScroll + (175 - 150) = 25.
            assertThat(state.scrollState.value).isEqualTo(25)
        }
    }

    @Test
    fun `adjustScroll scrolls up when item is above viewport`() {
        runBlocking {
            val state = GlobalUIState()
            val viewportHeight = 100
            val rowHeight = 25f
            
            // Viewport at root [50, 150].
            state.viewportYInRoot = 50f
            
            // Initial scroll is 200.
            state.scrollState.scrollTo(200)
            
            // Item is above viewport. Item top is at 25 relative to root.
            state.focusYInRoot = 25f
            state.focusHeight = rowHeight
            
            state.adjustScroll(viewportHeight)
            
            // viewportTopInRoot is 50. itemTopInRoot is 25.
            // currentScroll is 200.
            // scroll to 200 - (50 - 25) = 175.
            assertThat(state.scrollState.value).isEqualTo(175)
        }
    }

    @Test
    fun `adjustScroll does not scroll when item is visible`() {
        runBlocking {
            val state = GlobalUIState()
            val viewportHeight = 100
            val rowHeight = 25f
            
            // Viewport at root [50, 150]
            state.viewportYInRoot = 50f
            
            // Initial scroll is 100.
            state.scrollState.scrollTo(100)
            
            // Item at 75..100 relative to root (middle of viewport)
            state.focusYInRoot = 75f
            state.focusHeight = rowHeight
            
            state.adjustScroll(viewportHeight)
            
            // Should stay at 100.
            assertThat(state.scrollState.value).isEqualTo(100)
        }
    }
}
