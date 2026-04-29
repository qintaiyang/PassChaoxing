package kotlinx.coroutines;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37243z1 extends AbstractC37099m {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39210l<Throwable, C35487h2> f137575a;

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151744l(th2);
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.AbstractC37104n
    /* renamed from: l */
    public void mo151744l(@Nullable Throwable th2) {
        this.f137575a.invoke(th2);
    }

    @NotNull
    public String toString() {
        return "InvokeOnCancel[" + C37125r0.m152748a(this.f137575a) + '@' + C37125r0.m152749b(this) + ']';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37243z1(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        this.f137575a = interfaceC39210l;
    }
}
