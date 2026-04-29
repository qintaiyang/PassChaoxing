package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AppSingletonInspector implements ObjectInspector {
    private final String[] singletonClasses;

    @Override // com.networkbench.agent.impl.kshark.ObjectInspector
    public void inspect(@NotNull ObjectReporter reporter) {
        C35645f0.m144277q(reporter, "reporter");
        if (reporter.getHeapObject() instanceof HeapObject.HeapInstance) {
            for (HeapObject.HeapClass heapClass : ((HeapObject.HeapInstance) reporter.getHeapObject()).getInstanceClass().getClassHierarchy()) {
                if (C35340a0.m140778B8(this.singletonClasses, heapClass.getName())) {
                    reporter.getNotLeakingReasons().add(heapClass.getName() + " is an app singleton");
                }
            }
        }
    }

    public AppSingletonInspector(@NotNull String... singletonClasses) {
        C35645f0.m144277q(singletonClasses, "singletonClasses");
        this.singletonClasses = singletonClasses;
    }
}
