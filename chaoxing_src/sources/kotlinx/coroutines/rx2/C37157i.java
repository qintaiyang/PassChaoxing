package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34862s;
import io.reactivex.InterfaceC34877u;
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
@InterfaceC35673t0({"SMAP\nRxMaybe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxMaybe.kt\nkotlinx/coroutines/rx2/RxMaybeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* renamed from: kotlinx.coroutines.rx2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37157i {
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC34860q<T> m152909b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return m152913f(C37223u1.f137569a, interfaceC35450i, interfaceC39214p);
        }
        throw new IllegalArgumentException(("Maybe context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had " + interfaceC35450i).toString());
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC34860q m152911d(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152909b(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC34860q m152912e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152913f(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: f */
    public static final <T> AbstractC34860q<T> m152913f(final InterfaceC37110o0 interfaceC37110o0, final InterfaceC35450i interfaceC35450i, final InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        return AbstractC34860q.create(new InterfaceC34877u() { // from class: kotlinx.coroutines.rx2.h
            @Override // io.reactivex.InterfaceC34877u
            /* renamed from: a */
            public final void mo138795a(InterfaceC34862s interfaceC34862s) {
                C37157i.m152914g(interfaceC37110o0, interfaceC35450i, interfaceC39214p, interfaceC34862s);
            }
        });
    }

    /* renamed from: g */
    public static final void m152914g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, InterfaceC34862s interfaceC34862s) {
        C37155g c37155g = new C37155g(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), interfaceC34862s);
        interfaceC34862s.setCancellable(new C37149a(c37155g));
        c37155g.start(CoroutineStart.DEFAULT, c37155g, interfaceC39214p);
    }
}
