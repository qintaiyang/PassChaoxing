package kotlinx.coroutines;

import f70.C32988b;
import h50.C33548f;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.internal.C37046h;
import kotlinx.coroutines.internal.C37055l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37115p0 {
    /* renamed from: i */
    public static final Object m152721i(InterfaceC35446e<? super InterfaceC35450i> interfaceC35446e) {
        C35639c0.m144234e(3);
        throw null;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37110o0 m152713a(@NotNull InterfaceC35450i interfaceC35450i) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            interfaceC35450i = interfaceC35450i.plus(C37020h2.m152359c(null, 1, null));
        }
        return new C37046h(interfaceC35450i);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC37110o0 m152714b() {
        return new C37046h(C36794b3.m151145c(null, 1, null).plus(C36829d1.m151623e()));
    }

    /* renamed from: e */
    public static /* synthetic */ void m152717e(InterfaceC37110o0 interfaceC37110o0, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        m152715c(interfaceC37110o0, str, th2);
    }

    /* renamed from: f */
    public static /* synthetic */ void m152718f(InterfaceC37110o0 interfaceC37110o0, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        m152716d(interfaceC37110o0, cancellationException);
    }

    @Nullable
    /* renamed from: g */
    public static final <R> Object m152719g(@NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        C37055l0 c37055l0 = new C37055l0(interfaceC35446e.getContext(), interfaceC35446e);
        Object objM134065e = C32988b.m134065e(c37055l0, c37055l0, interfaceC39214p);
        if (objM134065e == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM134065e;
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC37110o0 m152725m(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i) {
        return new C37046h(interfaceC37110o0.getCoroutineContext().plus(interfaceC35450i));
    }

    /* renamed from: c */
    public static final void m152715c(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull String str, @Nullable Throwable th2) {
        m152716d(interfaceC37110o0, C37116p1.m152726a(str, th2));
    }

    /* renamed from: d */
    public static final void m152716d(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable CancellationException cancellationException) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC37110o0.getCoroutineContext().get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            interfaceC36798c2.cancel(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC37110o0).toString());
    }

    @Nullable
    /* renamed from: h */
    public static final Object m152720h(@NotNull InterfaceC35446e<? super InterfaceC35450i> interfaceC35446e) {
        return interfaceC35446e.getContext();
    }

    /* renamed from: j */
    public static final void m152722j(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        C36859f2.m151785z(interfaceC37110o0.getCoroutineContext());
    }

    /* renamed from: k */
    public static final boolean m152723k(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC37110o0.getCoroutineContext().get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            return interfaceC36798c2.isActive();
        }
        return true;
    }

    /* renamed from: l */
    public static /* synthetic */ void m152724l(InterfaceC37110o0 interfaceC37110o0) {
    }
}
