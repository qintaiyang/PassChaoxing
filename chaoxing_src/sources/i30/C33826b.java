package i30;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33826b {

    /* renamed from: e */
    public static final C33826b f129204e = new C33826b();

    /* renamed from: a */
    public int f129205a = 0;

    /* renamed from: b */
    public int f129206b = 0;

    /* renamed from: c */
    public int f129207c = 0;

    /* renamed from: d */
    public int f129208d = -1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C33826b c33826b = (C33826b) obj;
            if (this.f129205a == c33826b.f129205a && this.f129206b == c33826b.f129206b && this.f129207c == c33826b.f129207c && this.f129208d == c33826b.f129208d) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C33826b clone() {
        C33826b c33826b = new C33826b();
        c33826b.f129205a = this.f129205a;
        c33826b.f129206b = this.f129206b;
        c33826b.f129207c = this.f129207c;
        c33826b.f129208d = this.f129208d;
        return c33826b;
    }

    public int hashCode() {
        return (((((this.f129205a * 31) + this.f129206b) * 31) + this.f129207c) * 31) + this.f129208d;
    }

    public String toString() {
        return "Line{itemCount=" + this.f129205a + ", totalWidth=" + this.f129206b + ", maxHeight=" + this.f129207c + ", maxHeightIndex=" + this.f129208d + '}';
    }
}
