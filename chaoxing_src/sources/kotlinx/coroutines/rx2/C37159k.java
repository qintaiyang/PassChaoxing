package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxObservable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxObservable.kt\nkotlinx/coroutines/rx2/RxObservableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
/* renamed from: kotlinx.coroutines.rx2.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37159k {

    /* renamed from: a */
    public static final int f137407a = 0;

    /* renamed from: b */
    public static final int f137408b = -1;

    /* renamed from: c */
    public static final int f137409c = -2;

    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC34882z<T> m152916b(@NotNull InterfaceC35450i interfaceC35450i, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return m152920f(C37223u1.f137569a, interfaceC35450i, interfaceC39214p);
        }
        throw new IllegalArgumentException(("Observable context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had " + interfaceC35450i).toString());
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC34882z m152918d(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152916b(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC34882z m152919e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152920f(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: f */
    public static final <T> AbstractC34882z<T> m152920f(final InterfaceC37110o0 interfaceC37110o0, final InterfaceC35450i interfaceC35450i, final InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return AbstractC34882z.create(new InterfaceC34336c0() { // from class: kotlinx.coroutines.rx2.j
            @Override // io.reactivex.InterfaceC34336c0
            /* renamed from: a */
            public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                C37159k.m152921g(interfaceC37110o0, interfaceC35450i, interfaceC39214p, interfaceC34334b0);
            }
        });
    }

    /* renamed from: g */
    public static final void m152921g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, InterfaceC34334b0 interfaceC34334b0) {
        RxObservableCoroutine rxObservableCoroutine = new RxObservableCoroutine(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), interfaceC34334b0);
        interfaceC34334b0.setCancellable(new C37149a(rxObservableCoroutine));
        rxObservableCoroutine.start(CoroutineStart.DEFAULT, rxObservableCoroutine, interfaceC39214p);
    }
}
