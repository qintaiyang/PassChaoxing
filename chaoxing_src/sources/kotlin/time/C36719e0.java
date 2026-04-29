package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36719e0<T> {

    /* renamed from: a */
    public final T f136607a;

    /* renamed from: b */
    public final long f136608b;

    public /* synthetic */ C36719e0(Object obj, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, j11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36719e0)) {
            return false;
        }
        C36719e0 c36719e0 = (C36719e0) obj;
        return C35645f0.m144267g(this.f136607a, c36719e0.f136607a) && C36723h.m150690q(this.f136608b, c36719e0.f136608b);
    }

    public C36719e0(T t11, long j11) {
        this.f136607a = t11;
        this.f136608b = j11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ C36719e0 m150624d(C36719e0 c36719e0, Object obj, long j11, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = c36719e0.f136607a;
        }
        if ((i11 & 2) != 0) {
            j11 = c36719e0.f136608b;
        }
        return c36719e0.m150627c(obj, j11);
    }

    /* renamed from: a */
    public final T m150625a() {
        return this.f136607a;
    }

    /* renamed from: b */
    public final long m150626b() {
        return this.f136608b;
    }

    @NotNull
    /* renamed from: c */
    public final C36719e0<T> m150627c(T t11, long j11) {
        return new C36719e0<>(t11, j11, null);
    }

    /* renamed from: e */
    public final long m150628e() {
        return this.f136608b;
    }

    /* renamed from: f */
    public final T m150629f() {
        return this.f136607a;
    }

    public int hashCode() {
        T t11 = this.f136607a;
        return ((t11 == null ? 0 : t11.hashCode()) * 31) + C36723h.m150654O(this.f136608b);
    }

    @NotNull
    public String toString() {
        return "TimedValue(value=" + this.f136607a + ", duration=" + ((Object) C36723h.m150680j0(this.f136608b)) + ')';
    }
}
