package kotlinx.coroutines.scheduling;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import kotlin.InterfaceC36762y0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
@NBSInstrumented
/* renamed from: kotlinx.coroutines.scheduling.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractRunnableC37184j implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @InterfaceC38922g
    public long submissionTime;

    @InterfaceC38922g
    @NotNull
    public InterfaceC37185k taskContext;

    public AbstractRunnableC37184j(long j11, @NotNull InterfaceC37185k interfaceC37185k) {
        this.submissionTime = j11;
        this.taskContext = interfaceC37185k;
    }

    public final int getMode$kotlinx_coroutines_core() {
        return this.taskContext.mo152981f0();
    }

    public AbstractRunnableC37184j() {
        this(0L, C37188n.f137476i);
    }
}
