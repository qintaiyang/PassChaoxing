package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.C37125r0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37187m extends AbstractRunnableC37184j {

    @InterfaceC38922g
    @NotNull
    public final Runnable block;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.block.run();
        } finally {
            this.taskContext.mo152980D();
        }
    }

    @NotNull
    public String toString() {
        return "Task[" + C37125r0.m152748a(this.block) + '@' + C37125r0.m152749b(this.block) + ", " + this.submissionTime + ", " + this.taskContext + ']';
    }

    public C37187m(@NotNull Runnable runnable, long j11, @NotNull InterfaceC37185k interfaceC37185k) {
        super(j11, interfaceC37185k);
        this.block = runnable;
    }
}
