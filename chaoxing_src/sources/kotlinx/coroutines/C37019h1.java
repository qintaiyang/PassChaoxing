package kotlinx.coroutines;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37019h1 extends AbstractC37099m {

    /* renamed from: a */
    @NotNull
    public final InterfaceC37014g1 f137158a;

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151744l(th2);
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.AbstractC37104n
    /* renamed from: l */
    public void mo151744l(@Nullable Throwable th2) {
        this.f137158a.dispose();
    }

    @NotNull
    public String toString() {
        return "DisposeOnCancel[" + this.f137158a + ']';
    }

    public C37019h1(@NotNull InterfaceC37014g1 interfaceC37014g1) {
        this.f137158a = interfaceC37014g1;
    }
}
