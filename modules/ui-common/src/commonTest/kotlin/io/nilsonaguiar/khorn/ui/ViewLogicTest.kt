package io.nilsonaguiar.khorn.ui

import kotlin.test.Test
import kotlin.test.assertEquals

class ViewLogicTest {
    @Test
    fun `navigation from cluster selection to main menu`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.ClusterSelection, state)
        val testCluster = "minikube"

        // Simulate selecting a cluster
        state.selectedCluster = testCluster
        navController.navigateTo(Screen.MainMenu)

        assertEquals(testCluster, state.selectedCluster)
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `navigation from main menu to namespace selection`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        // Simulate click on "Select Namespace"
        navController.navigateTo(Screen.NamespaceSelection)
        assertEquals(Screen.NamespaceSelection, navController.currentScreen)
    }

    @Test
    fun `select namespace and navigate to pvc selection`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.NamespaceSelection, state)
        val testNamespace = "longhorn-system"

        // Simulate selecting a namespace
        state.selectedNamespace = testNamespace
        navController.navigateTo(Screen.PVCSelection)

        assertEquals(testNamespace, state.selectedNamespace)
        assertEquals(Screen.PVCSelection, navController.currentScreen)
    }

    @Test
    fun `select pvc and navigate to snapshot backup view`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.PVCSelection, state)
        val testPvc = "pvc-1"

        // Simulate clicking on a PVC
        state.selectedPVC = testPvc
        navController.navigateTo(Screen.SnapshotBackup)

        assertEquals(testPvc, state.selectedPVC)
        assertEquals(Screen.SnapshotBackup, navController.currentScreen)
    }

    @Test
    fun `navigate to restore snapshot view from snapshot selection`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.SnapshotBackup, state)

        // Simulate clicking on a snapshot
        navController.navigateTo(Screen.RestoreSnapshot)

        assertEquals(Screen.RestoreSnapshot, navController.currentScreen)
    }

    @Test
    fun `restore workflow completes and returns to main menu`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.RestoreSnapshot, state)

        // Simulate clicking "Restore"
        // After restore, we should navigate back to MainMenu
        navController.navigateTo(Screen.MainMenu)

        assertEquals(Screen.MainMenu, navController.currentScreen)
    }
}
