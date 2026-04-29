package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.u2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37224u2 extends AbstractC37025i2 {

    /* renamed from: e */
    @NotNull
    public final InterfaceC35446e<C35487h2> f137570e;

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        InterfaceC35446e<C35487h2> interfaceC35446e = this.f137570e;
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37224u2(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        this.f137570e = interfaceC35446e;
    }
}
