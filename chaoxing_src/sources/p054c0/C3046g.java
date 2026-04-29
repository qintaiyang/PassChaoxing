package p054c0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3046g {

    /* renamed from: d */
    public static final String f3414d = "\r";

    /* renamed from: a */
    public final String f3415a;

    /* renamed from: b */
    public final float f3416b;

    /* renamed from: c */
    public final float f3417c;

    /* renamed from: a */
    public float m4859a() {
        return this.f3417c;
    }

    /* renamed from: b */
    public String m4860b() {
        return this.f3415a;
    }

    /* renamed from: c */
    public float m4861c() {
        return this.f3416b;
    }

    /* renamed from: d */
    public boolean m4862d(String str) {
        if (this.f3415a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f3415a.endsWith(f3414d)) {
            String str2 = this.f3415a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public C3046g(String str, float f11, float f12) {
        this.f3415a = str;
        this.f3417c = f12;
        this.f3416b = f11;
    }
}
