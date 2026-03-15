package io.nilsonaguiar.longhorn

import kotlin.test.Test
import kotlin.test.assertEquals

class ModelsTest {
    @Test
    fun testPVCInfoCreation() {
        val pvc = PVCInfo("test-pvc", "default", "vol-1", "longhorn", "10Gi", "Bound")
        assertEquals("test-pvc", pvc.name)
        assertEquals("default", pvc.namespace)
    }
}
