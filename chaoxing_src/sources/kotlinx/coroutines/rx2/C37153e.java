package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34335c;
import io.reactivex.InterfaceC34343e;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxCompletable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxCompletable.kt\nkotlinx/coroutines/rx2/RxCompletableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* renamed from: kotlinx.coroutines.rx2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37153e {
    @NotNull
    /* renamed from: b */
    public static final AbstractC34329a m152902b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return m152906f(C37223u1.f137569a, interfaceC35450i, interfaceC39214p);
        }
        throw new IllegalArgumentException(("Completable context cannot contain job in it. Its lifecycle should be managed via Disposable handle. Had " + interfaceC35450i).toString());
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC34329a m152904d(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152902b(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC34329a m152905e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152906f(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: f */
    public static final AbstractC34329a m152906f(final InterfaceC37110o0 interfaceC37110o0, final InterfaceC35450i interfaceC35450i, final InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return AbstractC34329a.m137860z(new InterfaceC34343e() { // from class: kotlinx.coroutines.rx2.d
            @Override // io.reactivex.InterfaceC34343e
            /* renamed from: a */
            public final void mo137955a(InterfaceC34335c interfaceC34335c) {
                C37153e.m152907g(interfaceC37110o0, interfaceC35450i, interfaceC39214p, interfaceC34335c);
            }
        });
    }

    /* renamed from: g */
    public static final void m152907g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, InterfaceC34335c interfaceC34335c) {
        C37151c c37151c = new C37151c(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), interfaceC34335c);
        interfaceC34335c.setCancellable(new C37149a(c37151c));
        c37151c.start(CoroutineStart.DEFAULT, c37151c, interfaceC39214p);
    }
}
