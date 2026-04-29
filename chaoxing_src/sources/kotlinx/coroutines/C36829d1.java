package kotlinx.coroutines;

import kotlinx.coroutines.internal.C37034b0;
import kotlinx.coroutines.scheduling.C37177c;
import kotlinx.coroutines.scheduling.ExecutorC37176b;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36829d1 {

    /* renamed from: a */
    @NotNull
    public static final C36829d1 f136814a = new C36829d1();

    /* renamed from: b */
    @NotNull
    public static final CoroutineDispatcher f136815b = C37177c.f137449g;

    /* renamed from: c */
    @NotNull
    public static final CoroutineDispatcher f136816c = C37098l3.f137291a;

    /* renamed from: d */
    @NotNull
    public static final CoroutineDispatcher f136817d = ExecutorC37176b.f137447b;

    @NotNull
    /* renamed from: a */
    public static final CoroutineDispatcher m151619a() {
        return f136815b;
    }

    @NotNull
    /* renamed from: c */
    public static final CoroutineDispatcher m151621c() {
        return f136817d;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC37102m2 m151623e() {
        return C37034b0.f137184c;
    }

    @NotNull
    /* renamed from: g */
    public static final CoroutineDispatcher m151625g() {
        return f136816c;
    }

    @InterfaceC37238y0
    /* renamed from: i */
    public final void m151627i() {
        RunnableC37169s0.INSTANCE.shutdown();
        C37177c.f137449g.m152974r0();
    }

    @InterfaceC38930o
    /* renamed from: b */
    public static /* synthetic */ void m151620b() {
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static /* synthetic */ void m151622d() {
    }

    @InterfaceC38930o
    /* renamed from: f */
    public static /* synthetic */ void m151624f() {
    }

    @InterfaceC38930o
    /* renamed from: h */
    public static /* synthetic */ void m151626h() {
    }
}
