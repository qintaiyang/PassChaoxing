package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.TimeUnit;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37230w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxScheduler.kt\nkotlinx/coroutines/rx2/SchedulerCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
/* renamed from: kotlinx.coroutines.rx2.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37166r extends CoroutineDispatcher implements InterfaceC37230w0 {

    /* renamed from: a */
    @NotNull
    public final AbstractC34354h0 f137418a;

    /* renamed from: p0 */
    public static final void m152932p0(InterfaceC37109o interfaceC37109o, C37166r c37166r) {
        interfaceC37109o.resumeUndispatched(c37166r, C35487h2.f133515a);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        this.f137418a.mo137966f(runnable);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C37166r) && ((C37166r) obj).f137418a == this.f137418a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f137418a);
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        final InterfaceC34340b interfaceC34340bMo137967g = this.f137418a.mo137967g(runnable, j11, TimeUnit.MILLISECONDS);
        return new InterfaceC37014g1() { // from class: kotlinx.coroutines.rx2.p
            @Override // kotlinx.coroutines.InterfaceC37014g1
            public final void dispose() {
                C37166r.m152931o0(interfaceC34340bMo137967g);
            }
        };
    }

    @NotNull
    /* renamed from: n0 */
    public final AbstractC34354h0 m152933n0() {
        return this.f137418a;
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    public void scheduleResumeAfterDelay(long j11, @NotNull final InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        RxAwaitKt.m152848p(interfaceC37109o, this.f137418a.mo137967g(new Runnable() { // from class: kotlinx.coroutines.rx2.q
            @Override // java.lang.Runnable
            public final void run() {
                C37166r.m152932p0(interfaceC37109o, this);
            }
        }, j11, TimeUnit.MILLISECONDS));
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return this.f137418a.toString();
    }

    public C37166r(@NotNull AbstractC34354h0 abstractC34354h0) {
        this.f137418a = abstractC34354h0;
    }

    /* renamed from: o0 */
    public static final void m152931o0(InterfaceC34340b interfaceC34340b) {
        interfaceC34340b.dispose();
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return InterfaceC37230w0.a.m153174a(this, j11, interfaceC35446e);
    }
}
