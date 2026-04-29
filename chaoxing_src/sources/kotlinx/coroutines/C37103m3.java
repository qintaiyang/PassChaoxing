package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37055l0;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCoroutineContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,314:1\n1#2:315\n107#3,13:316\n*S KotlinDebug\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n*L\n269#1:316,13\n*E\n"})
/* renamed from: kotlinx.coroutines.m3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37103m3<T> extends C37055l0<T> {

    /* renamed from: a */
    @NotNull
    public final ThreadLocal<Pair<InterfaceC35450i, Object>> f137294a;
    private volatile boolean threadLocalIsSet;

    /* renamed from: l0 */
    public final void m152691l0(@NotNull InterfaceC35450i interfaceC35450i, @Nullable Object obj) {
        this.threadLocalIsSet = true;
        this.f137294a.set(C35632j1.m144207a(interfaceC35450i, obj));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C37103m3(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37108n3 c37108n3 = C37108n3.f137297a;
        super(interfaceC35450i.get(c37108n3) == null ? interfaceC35450i.plus(c37108n3) : interfaceC35450i, interfaceC35446e);
        this.f137294a = new ThreadLocal<>();
        if (interfaceC35446e.getContext().get(InterfaceC35447f.f133496v0) instanceof CoroutineDispatcher) {
            return;
        }
        Object objM152433c = ThreadContextKt.m152433c(interfaceC35450i, null);
        ThreadContextKt.m152431a(interfaceC35450i, objM152433c);
        m152691l0(interfaceC35450i, objM152433c);
    }

    @Override // kotlinx.coroutines.internal.C37055l0, kotlinx.coroutines.AbstractC36777a
    public void afterResume(@Nullable Object obj) {
        if (this.threadLocalIsSet) {
            Pair<InterfaceC35450i, Object> pair = this.f137294a.get();
            if (pair != null) {
                ThreadContextKt.m152431a(pair.component1(), pair.component2());
            }
            this.f137294a.remove();
        }
        Object objM152351a = C37018h0.m152351a(obj, this.uCont);
        InterfaceC35446e<T> interfaceC35446e = this.uCont;
        InterfaceC35450i context = interfaceC35446e.getContext();
        Object objM152433c = ThreadContextKt.m152433c(context, null);
        C37103m3<?> c37103m3M151014g = objM152433c != ThreadContextKt.f137172a ? CoroutineContextKt.m151014g(interfaceC35446e, context, objM152433c) : null;
        try {
            this.uCont.resumeWith(objM152351a);
            C35487h2 c35487h2 = C35487h2.f133515a;
            if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                ThreadContextKt.m152431a(context, objM152433c);
            }
        } catch (Throwable th2) {
            if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                ThreadContextKt.m152431a(context, objM152433c);
            }
            throw th2;
        }
    }

    /* renamed from: k0 */
    public final boolean m152690k0() {
        boolean z11 = this.threadLocalIsSet && this.f137294a.get() == null;
        this.f137294a.remove();
        return !z11;
    }
}
