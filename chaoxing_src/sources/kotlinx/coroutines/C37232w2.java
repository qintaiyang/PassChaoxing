package kotlinx.coroutines;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37232w2 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n*L\n1#1,18:1\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.w2$a */
    public static final class a implements Runnable {
        final /* synthetic */ InterfaceC39199a<C35487h2> $block;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC39199a<C35487h2> interfaceC39199a) {
            this.$block = interfaceC39199a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.$block.invoke();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Runnable m153176a(@NotNull InterfaceC39199a<C35487h2> interfaceC39199a) {
        return new a(interfaceC39199a);
    }
}
