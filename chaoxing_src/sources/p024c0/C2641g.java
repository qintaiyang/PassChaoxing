package p024c0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2641g {

    /* renamed from: d */
    public static final String f2054d = "\r";

    /* renamed from: a */
    public final String f2055a;

    /* renamed from: b */
    public final float f2056b;

    /* renamed from: c */
    public final float f2057c;

    /* renamed from: a */
    public float m2055a() {
        return this.f2057c;
    }

    /* renamed from: b */
    public String m2056b() {
        return this.f2055a;
    }

    /* renamed from: c */
    public float m2057c() {
        return this.f2056b;
    }

    /* renamed from: d */
    public boolean m2058d(String str) {
        if (this.f2055a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f2055a.endsWith(f2054d)) {
            String str2 = this.f2055a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public C2641g(String str, float f10, float f11) {
        this.f2055a = str;
        this.f2057c = f11;
        this.f2056b = f10;
    }
}
