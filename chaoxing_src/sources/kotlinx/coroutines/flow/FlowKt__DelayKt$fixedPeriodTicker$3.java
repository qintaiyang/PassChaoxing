package kotlinx.coroutines.flow;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3", m135786f = "Delay.kt", m135787i = {0, 1, 2}, m135788l = {TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_PIVOT_TARGET, 319}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$produce", "$this$produce"}, m135791s = {"L$0", "L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$fixedPeriodTicker$3 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super C35487h2>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ long $initialDelayMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$fixedPeriodTicker$3(long j11, long j12, InterfaceC35446e<? super FlowKt__DelayKt$fixedPeriodTicker$3> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$initialDelayMillis = j11;
        this.$delayMillis = j12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__DelayKt$fixedPeriodTicker$3 flowKt__DelayKt$fixedPeriodTicker$3 = new FlowKt__DelayKt$fixedPeriodTicker$3(this.$initialDelayMillis, this.$delayMillis, interfaceC35446e);
        flowKt__DelayKt$fixedPeriodTicker$3.L$0 = obj;
        return flowKt__DelayKt$fixedPeriodTicker$3;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super C35487h2> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__DelayKt$fixedPeriodTicker$3) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[PHI: r1
  0x0051: PHI (r1v4 kotlinx.coroutines.channels.q) = (r1v3 kotlinx.coroutines.channels.q), (r1v8 kotlinx.coroutines.channels.q) binds: [B:16:0x004e, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005b -> B:15:0x0040). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36823q interfaceC36823q;
        long j11;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    interfaceC36823q = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    j11 = this.$delayMillis;
                    this.L$0 = interfaceC36823q;
                    this.label = 3;
                    if (DelayKt.m151018b(j11, this) != objM143544l) {
                    }
                    return objM143544l;
                }
            }
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            long j12 = this.$initialDelayMillis;
            this.L$0 = interfaceC36823q;
            this.label = 1;
            if (DelayKt.m151018b(j12, this) != objM143544l) {
            }
            return objM143544l;
        }
        InterfaceC36825s interfaceC36825sMo151483g = interfaceC36823q.mo151483g();
        C35487h2 c35487h2 = C35487h2.f133515a;
        this.L$0 = interfaceC36823q;
        this.label = 2;
        if (interfaceC36825sMo151483g.mo151192x(c35487h2, this) != objM143544l) {
            j11 = this.$delayMillis;
            this.L$0 = interfaceC36823q;
            this.label = 3;
            if (DelayKt.m151018b(j11, this) != objM143544l) {
                InterfaceC36825s interfaceC36825sMo151483g2 = interfaceC36823q.mo151483g();
                C35487h2 c35487h22 = C35487h2.f133515a;
                this.L$0 = interfaceC36823q;
                this.label = 2;
                if (interfaceC36825sMo151483g2.mo151192x(c35487h22, this) != objM143544l) {
                }
            }
        }
        return objM143544l;
    }
}
