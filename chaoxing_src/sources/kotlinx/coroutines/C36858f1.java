package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36858f1 implements InterfaceC37014g1 {

    /* renamed from: a */
    @NotNull
    public final Future<?> f136893a;

    @Override // kotlinx.coroutines.InterfaceC37014g1
    public void dispose() {
        this.f136893a.cancel(false);
    }

    @NotNull
    public String toString() {
        return "DisposableFutureHandle[" + this.f136893a + ']';
    }

    public C36858f1(@NotNull Future<?> future) {
        this.f136893a = future;
    }
}
