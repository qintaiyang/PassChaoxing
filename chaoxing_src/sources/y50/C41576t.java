package y50;

import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41576t {
    /* renamed from: a */
    public static final void m168239a(boolean z11, @NotNull Number step) {
        C35645f0.m144276p(step, "step");
        if (z11) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Ly50/g<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: b */
    public static final boolean m168240b(InterfaceC41563g interfaceC41563g, Object obj) {
        C35645f0.m144276p(interfaceC41563g, "<this>");
        return obj != null && interfaceC41563g.contains((Comparable) obj);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Ly50/r<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35063f
    /* renamed from: c */
    public static final boolean m168241c(InterfaceC41574r interfaceC41574r, Object obj) {
        C35645f0.m144276p(interfaceC41574r, "<this>");
        return obj != null && interfaceC41574r.contains((Comparable) obj);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: d */
    public static final InterfaceC41562f<Double> m168242d(double d11, double d12) {
        return new C41560d(d11, d12);
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: e */
    public static final InterfaceC41562f<Float> m168243e(float f11, float f12) {
        return new C41561e(f11, f12);
    }

    @NotNull
    /* renamed from: f */
    public static final <T extends Comparable<? super T>> InterfaceC41563g<T> m168244f(@NotNull T t11, @NotNull T that) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(that, "that");
        return new C41565i(t11, that);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: g */
    public static final InterfaceC41574r<Double> m168245g(double d11, double d12) {
        return new C41572p(d11, d12);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: h */
    public static final InterfaceC41574r<Float> m168246h(float f11, float f12) {
        return new C41573q(f11, f12);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: i */
    public static final <T extends Comparable<? super T>> InterfaceC41574r<T> m168247i(@NotNull T t11, @NotNull T that) {
        C35645f0.m144276p(t11, "<this>");
        C35645f0.m144276p(that, "that");
        return new C41564h(t11, that);
    }
}
