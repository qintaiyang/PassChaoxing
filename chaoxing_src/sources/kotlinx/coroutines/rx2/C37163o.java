package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34824k0;
import io.reactivex.InterfaceC34828m0;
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
@InterfaceC35673t0({"SMAP\nRxSingle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxSingle.kt\nkotlinx/coroutines/rx2/RxSingleKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
/* renamed from: kotlinx.coroutines.rx2.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37163o {
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC34356i0<T> m152923b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return m152927f(C37223u1.f137569a, interfaceC35450i, interfaceC39214p);
        }
        throw new IllegalArgumentException(("Single context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had " + interfaceC35450i).toString());
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC34356i0 m152925d(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152923b(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC34356i0 m152926e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152927f(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: f */
    public static final <T> AbstractC34356i0<T> m152927f(final InterfaceC37110o0 interfaceC37110o0, final InterfaceC35450i interfaceC35450i, final InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        return AbstractC34356i0.m137972A(new InterfaceC34828m0() { // from class: kotlinx.coroutines.rx2.n
            @Override // io.reactivex.InterfaceC34828m0
            /* renamed from: a */
            public final void mo2140a(InterfaceC34824k0 interfaceC34824k0) {
                C37163o.m152928g(interfaceC37110o0, interfaceC35450i, interfaceC39214p, interfaceC34824k0);
            }
        });
    }

    /* renamed from: g */
    public static final void m152928g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, InterfaceC34824k0 interfaceC34824k0) {
        C37161m c37161m = new C37161m(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), interfaceC34824k0);
        interfaceC34824k0.setCancellable(new C37149a(c37161m));
        c37161m.start(CoroutineStart.DEFAULT, c37161m, interfaceC39214p);
    }
}
