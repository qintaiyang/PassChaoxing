package k10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C35242a {

    /* renamed from: a */
    public final int f133132a;

    /* renamed from: b */
    public final int f133133b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C35242a)) {
            return false;
        }
        C35242a c35242a = (C35242a) obj;
        return this.f133132a == c35242a.f133132a && this.f133133b == c35242a.f133133b;
    }

    public int hashCode() {
        return (this.f133132a * 31) + this.f133133b;
    }

    public String toString() {
        return "ScalableVideoCoding(spatialLayers=" + this.f133132a + ", temporalLayers=" + this.f133133b + ")";
    }

    public C35242a(int i11, int i12) {
        this.f133132a = i11;
        this.f133133b = i12;
    }
}
