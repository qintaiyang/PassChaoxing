package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ObjectReporter {

    @NotNull
    private final HeapObject heapObject;

    @NotNull
    private final LinkedHashSet<String> labels;

    @NotNull
    private final Set<String> leakingReasons;

    @NotNull
    private final Set<String> notLeakingReasons;

    public final void whenInstanceOf(@NotNull InterfaceC35725d<? extends Object> expectedClass, @NotNull InterfaceC39214p<? super ObjectReporter, ? super HeapObject.HeapInstance, C35487h2> block) {
        C35645f0.m144277q(expectedClass, "expectedClass");
        C35645f0.m144277q(block, "block");
        String name = C38917b.m158879e(expectedClass).getName();
        C35645f0.m144268h(name, "expectedClass.java.name");
        whenInstanceOf(name, block);
    }

    public ObjectReporter(@NotNull HeapObject heapObject) {
        C35645f0.m144277q(heapObject, "heapObject");
        this.heapObject = heapObject;
        this.labels = new LinkedHashSet<>();
        this.leakingReasons = new LinkedHashSet();
        this.notLeakingReasons = new LinkedHashSet();
    }

    @NotNull
    public final HeapObject getHeapObject() {
        return this.heapObject;
    }

    @NotNull
    public final LinkedHashSet<String> getLabels() {
        return this.labels;
    }

    @NotNull
    public final Set<String> getLeakingReasons() {
        return this.leakingReasons;
    }

    @NotNull
    public final Set<String> getLikelyLeakingReasons() {
        return this.leakingReasons;
    }

    @NotNull
    public final Set<String> getNotLeakingReasons() {
        return this.notLeakingReasons;
    }

    public final void whenInstanceOf(@NotNull String expectedClassName, @NotNull InterfaceC39214p<? super ObjectReporter, ? super HeapObject.HeapInstance, C35487h2> block) {
        C35645f0.m144277q(expectedClassName, "expectedClassName");
        C35645f0.m144277q(block, "block");
        HeapObject heapObject = this.heapObject;
        if ((heapObject instanceof HeapObject.HeapInstance) && ((HeapObject.HeapInstance) heapObject).instanceOf(expectedClassName)) {
            block.invoke(this, heapObject);
        }
    }

    @InterfaceC35700o(message = "Replace likelyLeakingReasons with leakingReasons", replaceWith = @InterfaceC36765z0(expression = "leakingReasons", imports = {}))
    public static /* synthetic */ void getLikelyLeakingReasons$annotations() {
    }
}
