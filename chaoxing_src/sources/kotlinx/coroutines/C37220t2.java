package kotlinx.coroutines;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/ResumeAwaitOnCompletion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1454:1\n1#2:1455\n*E\n"})
/* renamed from: kotlinx.coroutines.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37220t2<T> extends AbstractC37025i2 {

    /* renamed from: e */
    @NotNull
    public final C37114p<T> f137568e;

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151063A(th2);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37220t2(@NotNull C37114p<? super T> c37114p) {
        this.f137568e = c37114p;
    }

    @Override // kotlinx.coroutines.AbstractC36852e0
    /* renamed from: A */
    public void mo151063A(@Nullable Throwable th2) {
        Object state$kotlinx_coroutines_core = m152391B().getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof C36796c0) {
            C37114p<T> c37114p = this.f137568e;
            Result.C35324a c35324a = Result.Companion;
            c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(((C36796c0) state$kotlinx_coroutines_core).f136713a)));
        } else {
            C37114p<T> c37114p2 = this.f137568e;
            Result.C35324a c35324a2 = Result.Companion;
            c37114p2.resumeWith(Result.m170506constructorimpl(C37087j2.m152661h(state$kotlinx_coroutines_core)));
        }
    }
}
