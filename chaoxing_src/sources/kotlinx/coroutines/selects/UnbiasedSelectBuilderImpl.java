package kotlinx.coroutines.selects;

import kotlin.C35328a1;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UnbiasedSelectBuilderImpl<R> extends C37208n<R> {

    /* renamed from: h */
    @NotNull
    public final C37114p<R> f137519h;

    @InterfaceC36762y0
    /* renamed from: R */
    public final void m153072R(@NotNull Throwable th2) {
        C37114p<R> c37114p = this.f137519h;
        Result.C35324a c35324a = Result.Companion;
        c37114p.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: S */
    public final Object m153073S() {
        if (this.f137519h.isCompleted()) {
            return this.f137519h.getResult();
        }
        C37084j.m152652f(C37115p0.m152713a(getContext()), null, CoroutineStart.UNDISPATCHED, new UnbiasedSelectBuilderImpl$initSelectResult$1(this, null), 1, null);
        return this.f137519h.getResult();
    }

    public UnbiasedSelectBuilderImpl(@NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        super(interfaceC35446e.getContext());
        this.f137519h = new C37114p<>(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
    }
}
