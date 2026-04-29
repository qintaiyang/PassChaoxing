package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37217t extends AbstractC36830d2 {

    /* renamed from: e */
    @InterfaceC38922g
    @NotNull
    public final C37114p<?> f137565e;

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        C37114p<?> c37114p = this.f137565e;
        c37114p.parentCancelled$kotlinx_coroutines_core(c37114p.getContinuationCancellationCause(m152391B()));
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    public C37217t(@NotNull C37114p<?> c37114p) {
        this.f137565e = c37114p;
    }
}
