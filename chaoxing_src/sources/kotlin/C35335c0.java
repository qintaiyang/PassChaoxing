package kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35335c0 implements Comparable<C35335c0> {

    /* renamed from: f */
    public static final int f133359f = 255;

    /* renamed from: a */
    public final int f133361a;

    /* renamed from: b */
    public final int f133362b;

    /* renamed from: c */
    public final int f133363c;

    /* renamed from: d */
    public final int f133364d;

    /* renamed from: e */
    @NotNull
    public static final a f133358e = new a(null);

    /* renamed from: g */
    @InterfaceC38922g
    @NotNull
    public static final C35335c0 f133360g = C35465d0.m143554a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.c0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C35335c0(int i11, int i12, int i13) {
        this.f133361a = i11;
        this.f133362b = i12;
        this.f133363c = i13;
        this.f133364d = m140711i(i11, i12, i13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        C35335c0 c35335c0 = obj instanceof C35335c0 ? (C35335c0) obj : null;
        return c35335c0 != null && this.f133364d == c35335c0.f133364d;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C35335c0 other) {
        C35645f0.m144276p(other, "other");
        return this.f133364d - other.f133364d;
    }

    /* renamed from: b */
    public final int m140706b() {
        return this.f133361a;
    }

    /* renamed from: c */
    public final int m140707c() {
        return this.f133362b;
    }

    /* renamed from: d */
    public final int m140708d() {
        return this.f133363c;
    }

    /* renamed from: e */
    public final boolean m140709e(int i11, int i12) {
        int i13 = this.f133361a;
        if (i13 <= i11) {
            return i13 == i11 && this.f133362b >= i12;
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m140710h(int i11, int i12, int i13) {
        int i14 = this.f133361a;
        if (i14 > i11) {
            return true;
        }
        if (i14 != i11) {
            return false;
        }
        int i15 = this.f133362b;
        if (i15 <= i12) {
            return i15 == i12 && this.f133363c >= i13;
        }
        return true;
    }

    public int hashCode() {
        return this.f133364d;
    }

    /* renamed from: i */
    public final int m140711i(int i11, int i12, int i13) {
        if (i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256 && i13 >= 0 && i13 < 256) {
            return (i11 << 16) + (i12 << 8) + i13;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i11 + '.' + i12 + '.' + i13).toString());
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f133361a);
        sb2.append('.');
        sb2.append(this.f133362b);
        sb2.append('.');
        sb2.append(this.f133363c);
        return sb2.toString();
    }

    public C35335c0(int i11, int i12) {
        this(i11, i12, 0);
    }
}
