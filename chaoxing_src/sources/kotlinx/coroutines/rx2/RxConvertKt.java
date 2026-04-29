package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34860q;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34344e0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37222u0;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.reactive.C37137f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxConvertKt {
    @NotNull
    /* renamed from: b */
    public static final AbstractC34329a m152858b(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC35450i interfaceC35450i) {
        return C37153e.m152902b(interfaceC35450i, new RxConvertKt$asCompletable$1(interfaceC36798c2, null));
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m152859c(@NotNull InterfaceC34344e0<T> interfaceC34344e0) {
        return C36953g.m152211s(new RxConvertKt$asFlow$1(interfaceC34344e0, null));
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC34821j m152861e(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152860d(interfaceC36951e, interfaceC35450i);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> AbstractC34860q<T> m152862f(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC35450i interfaceC35450i) {
        return C37157i.m152909b(interfaceC35450i, new RxConvertKt$asMaybe$1(interfaceC37222u0, null));
    }

    @NotNull
    /* renamed from: h */
    public static final <T> AbstractC34882z<T> m152864h(@NotNull final InterfaceC36951e<? extends T> interfaceC36951e, @NotNull final InterfaceC35450i interfaceC35450i) {
        return AbstractC34882z.create(new InterfaceC34336c0() { // from class: kotlinx.coroutines.rx2.f
            @Override // io.reactivex.InterfaceC34336c0
            /* renamed from: a */
            public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                RxConvertKt.m152866j(interfaceC35450i, interfaceC36951e, interfaceC34334b0);
            }
        });
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC34882z m152865i(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152864h(interfaceC36951e, interfaceC35450i);
    }

    /* renamed from: j */
    public static final void m152866j(InterfaceC35450i interfaceC35450i, InterfaceC36951e interfaceC36951e, InterfaceC34334b0 interfaceC34334b0) {
        interfaceC34334b0.setCancellable(new C37149a(C37017h.m152346d(C37223u1.f137569a, C36829d1.m151625g().plus(interfaceC35450i), CoroutineStart.ATOMIC, new RxConvertKt$asObservable$1$job$1(interfaceC36951e, interfaceC34334b0, null))));
    }

    @NotNull
    /* renamed from: k */
    public static final <T> AbstractC34356i0<T> m152867k(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC35450i interfaceC35450i) {
        return C37163o.m152923b(interfaceC35450i, new RxConvertKt$asSingle$1(interfaceC37222u0, null));
    }

    /* renamed from: p */
    public static /* synthetic */ AbstractC34821j m152872p(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152860d(interfaceC36951e, interfaceC35450i);
    }

    /* renamed from: q */
    public static /* synthetic */ AbstractC34882z m152873q(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152864h(interfaceC36951e, interfaceC35450i);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> AbstractC34821j<T> m152860d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        return AbstractC34821j.fromPublisher(C37137f.m152827c(interfaceC36951e, interfaceC35450i));
    }
}
