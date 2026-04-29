package com.networkbench.agent.impl.kshark;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ApplicationLeak extends Leak {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = 524928276700576863L;
    private final LeakTrace leakTrace;

    @NotNull
    private final List<LeakTrace> leakTraces;
    private final Integer retainedHeapByteSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationLeak(@NotNull List<LeakTrace> leakTraces) {
        super(null);
        C35645f0.m144277q(leakTraces, "leakTraces");
        this.leakTraces = leakTraces;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApplicationLeak copy$default(ApplicationLeak applicationLeak, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = applicationLeak.getLeakTraces();
        }
        return applicationLeak.copy(list);
    }

    @NotNull
    public final ApplicationLeak copy(@NotNull List<LeakTrace> leakTraces) {
        C35645f0.m144277q(leakTraces, "leakTraces");
        return new ApplicationLeak(leakTraces);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof ApplicationLeak) && C35645f0.m144267g(getLeakTraces(), ((ApplicationLeak) obj).getLeakTraces());
        }
        return true;
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public List<LeakTrace> getLeakTraces() {
        return this.leakTraces;
    }

    @NotNull
    public final LeakTrace leakTraceFromV20$shark() {
        LeakTrace leakTrace = this.leakTrace;
        if (leakTrace == null) {
            C35645f0.m144253L();
        }
        return leakTrace.fromV20$shark(this.retainedHeapByteSize);
    }

    @NotNull
    public final List<LeakTrace> component1() {
        return getLeakTraces();
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String getShortDescription() {
        LeakTrace leakTrace = (LeakTrace) C35411r0.m143185G2(getLeakTraces());
        LeakTraceReference leakTraceReference = (LeakTraceReference) SequencesKt___SequencesKt.m149436i1(leakTrace.getSuspectReferenceSubpath());
        if (leakTraceReference != null) {
            String str = leakTraceReference.getOriginObject().getClassSimpleName() + C3734b.f7400h + leakTraceReference.getReferenceGenericName();
            if (str != null) {
                return str;
            }
        }
        return leakTrace.getLeakingObject().getClassName();
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String getSignature() {
        return ((LeakTrace) C35411r0.m143185G2(getLeakTraces())).getSignature();
    }

    public int hashCode() {
        List<LeakTrace> leakTraces = getLeakTraces();
        if (leakTraces != null) {
            return leakTraces.hashCode();
        }
        return 0;
    }

    @Override // com.networkbench.agent.impl.kshark.Leak
    @NotNull
    public String toString() {
        return super.toString();
    }
}
