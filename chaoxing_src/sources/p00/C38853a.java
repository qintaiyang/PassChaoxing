package p00;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38853a {

    /* renamed from: a */
    public final String f141669a;

    /* renamed from: b */
    public final int f141670b;

    /* renamed from: c */
    public final int f141671c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38853a)) {
            return false;
        }
        C38853a c38853a = (C38853a) obj;
        return C35645f0.m144267g(this.f141669a, c38853a.f141669a) && this.f141670b == c38853a.f141670b && this.f141671c == c38853a.f141671c;
    }

    /* renamed from: a */
    public final int m158645a() {
        return this.f141671c;
    }

    /* renamed from: b */
    public final int m158646b() {
        return this.f141670b;
    }

    /* renamed from: c */
    public final String m158647c() {
        return this.f141669a;
    }

    public int hashCode() {
        return (((this.f141669a.hashCode() * 31) + this.f141670b) * 31) + this.f141671c;
    }

    public String toString() {
        return "NetworkQualityBean(uid=" + this.f141669a + ", tx=" + this.f141670b + ", rx=" + this.f141671c + ")";
    }

    public C38853a(String uid, int i11, int i12) {
        C35645f0.m144276p(uid, "uid");
        this.f141669a = uid;
        this.f141670b = i11;
        this.f141671c = i12;
    }
}
