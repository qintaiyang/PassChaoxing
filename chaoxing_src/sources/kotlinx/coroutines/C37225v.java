package kotlinx.coroutines;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37225v extends AbstractC36830d2 implements InterfaceC37221u {

    /* renamed from: e */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC37229w f137571e;

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        this.f137571e.parentCancelled(m152391B());
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    public C37225v(@NotNull InterfaceC37229w interfaceC37229w) {
        this.f137571e = interfaceC37229w;
    }

    @Override // kotlinx.coroutines.InterfaceC37221u
    /* renamed from: a */
    public boolean mo152728a(@NotNull Throwable th2) {
        return m152391B().childCancelled(th2);
    }

    @Override // kotlinx.coroutines.InterfaceC37221u
    @NotNull
    public InterfaceC36798c2 getParent() {
        return m152391B();
    }
}
