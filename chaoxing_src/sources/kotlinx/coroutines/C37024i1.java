package kotlinx.coroutines;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37024i1 extends AbstractC37025i2 {

    /* renamed from: e */
    @NotNull
    public final InterfaceC37014g1 f137162e;

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        this.f137162e.dispose();
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    public C37024i1(@NotNull InterfaceC37014g1 interfaceC37014g1) {
        this.f137162e = interfaceC37014g1;
    }
}
