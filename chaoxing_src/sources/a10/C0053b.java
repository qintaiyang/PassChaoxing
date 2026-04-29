package a10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0053b {

    /* renamed from: a */
    public final int f122a;

    /* renamed from: b */
    public final int f123b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0053b)) {
            return false;
        }
        C0053b c0053b = (C0053b) obj;
        return this.f122a == c0053b.f122a && this.f123b == c0053b.f123b;
    }

    /* renamed from: d */
    public static /* synthetic */ C0053b m145d(C0053b c0053b, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = c0053b.f122a;
        }
        if ((i13 & 2) != 0) {
            i12 = c0053b.f123b;
        }
        return c0053b.m148c(i11, i12);
    }

    /* renamed from: a */
    public final int m146a() {
        return this.f122a;
    }

    /* renamed from: b */
    public final int m147b() {
        return this.f123b;
    }

    /* renamed from: c */
    public final C0053b m148c(int i11, int i12) {
        return new C0053b(i11, i12);
    }

    /* renamed from: e */
    public final int m149e() {
        return this.f123b;
    }

    /* renamed from: f */
    public final int m150f() {
        return this.f122a;
    }

    public int hashCode() {
        return (this.f122a * 31) + this.f123b;
    }

    public String toString() {
        return "Size(width=" + this.f122a + ", height=" + this.f123b + ")";
    }

    public C0053b(int i11, int i12) {
        this.f122a = i11;
        this.f123b = i12;
    }
}
