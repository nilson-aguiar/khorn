package io.nilsonaguiar.khorn.core

import io.fabric8.kubernetes.client.dsl.base.CustomResourceDefinitionContext
import org.springframework.stereotype.Service

@Service
class LonghornInfrastructureService {

    // VolumeSnapshot CRD context (v1 - try first)
    val volumeSnapshotContextV1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("v1")
            .withScope("Namespaced")
            .withGroup("snapshot.storage.k8s.io")
            .withPlural("volumesnapshots")
            .withName("volumesnapshots.snapshot.storage.k8s.io")
            .withKind("VolumeSnapshot")
            .build()

    // VolumeSnapshot CRD context (v1beta1 - fallback for older clusters)
    val volumeSnapshotContextV1Beta1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("v1beta1")
            .withScope("Namespaced")
            .withGroup("snapshot.storage.k8s.io")
            .withPlural("volumesnapshots")
            .withName("volumesnapshots.snapshot.storage.k8s.io")
            .withKind("VolumeSnapshot")
            .build()

    val longhornSnapshotContextV1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("longhorn.io/v1beta2")
            .withScope("Namespaced")
            .withGroup("longhorn.io")
            .withPlural("snapshots")
            .withName("snapshots.longhorn.io")
            .withKind("Snapshot")
            .build()
}
