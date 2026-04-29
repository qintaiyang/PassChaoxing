package kotlinx.coroutines;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36793b2 extends AbstractC37025i2 {

    /* renamed from: e */
    @NotNull
    public final InterfaceC39210l<Throwable, C35487h2> f136710e;

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        this.f136710e.invoke(th2);
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36793b2(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f136710e = interfaceC39210l;
    }
}
