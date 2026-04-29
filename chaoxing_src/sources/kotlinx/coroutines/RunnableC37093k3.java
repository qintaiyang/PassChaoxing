package kotlinx.coroutines;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.internal.C37055l0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: kotlinx.coroutines.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RunnableC37093k3<U, T extends U> extends C37055l0<T> implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @InterfaceC38922g
    public final long time;

    public RunnableC37093k3(long j11, @NotNull InterfaceC35446e<? super U> interfaceC35446e) {
        super(interfaceC35446e.getContext(), interfaceC35446e);
        this.time = j11;
    }

    @Override // kotlinx.coroutines.AbstractC36777a, kotlinx.coroutines.JobSupport
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core() + "(timeMillis=" + this.time + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        cancelCoroutine(TimeoutKt.m151078a(this.time, DelayKt.m151020d(getContext()), this));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
