package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37089k extends AbstractC37099m {

    /* renamed from: a */
    @NotNull
    public final Future<?> f137283a;

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151744l(th2);
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.AbstractC37104n
    /* renamed from: l */
    public void mo151744l(@Nullable Throwable th2) {
        if (th2 != null) {
            this.f137283a.cancel(false);
        }
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.f137283a + ']';
    }

    public C37089k(@NotNull Future<?> future) {
        this.f137283a = future;
    }
}
