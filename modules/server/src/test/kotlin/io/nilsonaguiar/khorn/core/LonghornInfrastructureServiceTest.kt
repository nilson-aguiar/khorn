package io.nilsonaguiar.khorn.core

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class LonghornInfrastructureServiceTest {

    @Autowired
    lateinit var longhornInfrastructureService: LonghornInfrastructureService

    @Test
    fun `should provide VolumeSnapshot v1 context`() {
        val context = longhornInfrastructureService.volumeSnapshotContextV1
        assertThat(context.version).isEqualTo("v1")
        assertThat(context.group).isEqualTo("snapshot.storage.k8s.io")
        assertThat(context.plural).isEqualTo("volumesnapshots")
    }

    @Test
    fun `should provide VolumeSnapshot v1beta1 context`() {
        val context = longhornInfrastructureService.volumeSnapshotContextV1Beta1
        assertThat(context.version).isEqualTo("v1beta1")
        assertThat(context.group).isEqualTo("snapshot.storage.k8s.io")
        assertThat(context.plural).isEqualTo("volumesnapshots")
    }

    @Test
    fun `should provide Longhorn Snapshot v1beta2 context`() {
        val context = longhornInfrastructureService.longhornSnapshotContextV1
        assertThat(context.version).isEqualTo("longhorn.io/v1beta2")
        assertThat(context.group).isEqualTo("longhorn.io")
        assertThat(context.plural).isEqualTo("snapshots")
    }
}
