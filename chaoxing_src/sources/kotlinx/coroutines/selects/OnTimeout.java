package kotlinx.coroutines.selects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nOnTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,66:1\n17#2:67\n*S KotlinDebug\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n56#1:67\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class OnTimeout {

    /* renamed from: a */
    public final long f137492a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n1#1,18:1\n57#2,2:19\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.selects.OnTimeout$a */
    public static final class RunnableC37192a implements Runnable {
        final /* synthetic */ InterfaceC37204j $select$inlined;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ OnTimeout this$0;

        public RunnableC37192a(InterfaceC37204j interfaceC37204j, OnTimeout onTimeout) {
            this.$select$inlined = interfaceC37204j;
            this.this$0 = onTimeout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.$select$inlined.mo153046k(this.this$0, C35487h2.f133515a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC37197c m153010b() {
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        C35645f0.m144274n(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new C37198d(this, (InterfaceC39215q) C35679w0.m144486q(onTimeout$selectClause$1, 3), null, 4, null);
    }

    /* renamed from: d */
    public final void m153011d(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        if (this.f137492a <= 0) {
            interfaceC37204j.mo153043g(C35487h2.f133515a);
            return;
        }
        RunnableC37192a runnableC37192a = new RunnableC37192a(interfaceC37204j, this);
        C35645f0.m144274n(interfaceC37204j, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        InterfaceC35450i context = interfaceC37204j.getContext();
        interfaceC37204j.mo153044h(DelayKt.m151020d(context).invokeOnTimeout(this.f137492a, runnableC37192a, context));
    }

    public OnTimeout(long j11) {
        this.f137492a = j11;
    }

    /* renamed from: c */
    public static /* synthetic */ void m153009c() {
    }
}
