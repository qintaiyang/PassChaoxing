package kotlinx.coroutines;

import f70.C32987a;
import f70.C32988b;
import h50.C33548f;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37055l0;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,273:1\n95#2,5:274\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n166#1:274,5\n*E\n"})
/* renamed from: kotlinx.coroutines.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C37084j {

    /* renamed from: a */
    public static final int f137265a = 0;

    /* renamed from: b */
    public static final int f137266b = 1;

    /* renamed from: c */
    public static final int f137267c = 2;

    /* renamed from: d */
    public static final <T> Object m152650d(CoroutineDispatcher coroutineDispatcher, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        C35639c0.m144234e(0);
        Object objM152350h = C37017h.m152350h(coroutineDispatcher, interfaceC39214p, interfaceC35446e);
        C35639c0.m144234e(1);
        return objM152350h;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC37222u0 m152648b(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, CoroutineStart coroutineStart, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return C37017h.m152343a(interfaceC37110o0, interfaceC35450i, coroutineStart, interfaceC39214p);
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC36798c2 m152652f(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, CoroutineStart coroutineStart, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return C37017h.m152346d(interfaceC37110o0, interfaceC35450i, coroutineStart, interfaceC39214p);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC37222u0<T> m152647a(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, @NotNull CoroutineStart coroutineStart, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        C37226v0 c37226v0;
        InterfaceC35450i interfaceC35450iM151012e = CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i);
        if (coroutineStart.isLazy()) {
            c37226v0 = new C37092k2(interfaceC35450iM151012e, interfaceC39214p);
        } else {
            c37226v0 = new C37226v0(interfaceC35450iM151012e, true);
        }
        ((AbstractC36777a) c37226v0).start(coroutineStart, c37226v0, interfaceC39214p);
        return (InterfaceC37222u0<T>) c37226v0;
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m152649c(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return C37017h.m152350h(coroutineDispatcher, interfaceC39214p, interfaceC35446e);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC36798c2 m152651e(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, @NotNull CoroutineStart coroutineStart, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        AbstractC36777a c37240y2;
        InterfaceC35450i interfaceC35450iM151012e = CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i);
        if (coroutineStart.isLazy()) {
            c37240y2 = new C37097l2(interfaceC35450iM151012e, interfaceC39214p);
        } else {
            c37240y2 = new C37240y2(interfaceC35450iM151012e, true);
        }
        c37240y2.start(coroutineStart, c37240y2, interfaceC39214p);
        return c37240y2;
    }

    @Nullable
    /* renamed from: g */
    public static final <T> Object m152653g(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        Object objM153197k0;
        InterfaceC35450i context = interfaceC35446e.getContext();
        InterfaceC35450i interfaceC35450iM151011d = CoroutineContextKt.m151011d(context, interfaceC35450i);
        C36859f2.m151785z(interfaceC35450iM151011d);
        if (interfaceC35450iM151011d == context) {
            C37055l0 c37055l0 = new C37055l0(interfaceC35450iM151011d, interfaceC35446e);
            objM153197k0 = C32988b.m134065e(c37055l0, c37055l0, interfaceC39214p);
        } else {
            InterfaceC35447f.b bVar = InterfaceC35447f.f133496v0;
            if (C35645f0.m144267g(interfaceC35450iM151011d.get(bVar), context.get(bVar))) {
                C37103m3 c37103m3 = new C37103m3(interfaceC35450iM151011d, interfaceC35446e);
                InterfaceC35450i context2 = c37103m3.getContext();
                Object objM152433c = ThreadContextKt.m152433c(context2, null);
                try {
                    Object objM134065e = C32988b.m134065e(c37103m3, c37103m3, interfaceC39214p);
                    ThreadContextKt.m152431a(context2, objM152433c);
                    objM153197k0 = objM134065e;
                } catch (Throwable th2) {
                    ThreadContextKt.m152431a(context2, objM152433c);
                    throw th2;
                }
            } else {
                C37242z0 c37242z0 = new C37242z0(interfaceC35450iM151011d, interfaceC35446e);
                C32987a.m134060f(interfaceC39214p, c37242z0, c37242z0, null, 4, null);
                objM153197k0 = c37242z0.m153197k0();
            }
        }
        if (objM153197k0 == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM153197k0;
    }
}
