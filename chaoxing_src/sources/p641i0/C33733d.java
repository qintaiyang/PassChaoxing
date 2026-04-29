package p641i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33733d {
    /* renamed from: c */
    public static int m136623c(float f11, int i11, int i12) {
        if (i11 == i12) {
            return i11;
        }
        float f12 = ((i11 >> 24) & 255) / 255.0f;
        float fM136621a = m136621a(((i11 >> 16) & 255) / 255.0f);
        float fM136621a2 = m136621a(((i11 >> 8) & 255) / 255.0f);
        float fM136621a3 = m136621a((i11 & 255) / 255.0f);
        float fM136621a4 = m136621a(((i12 >> 16) & 255) / 255.0f);
        float f13 = f12 + (((((i12 >> 24) & 255) / 255.0f) - f12) * f11);
        float fM136621a5 = fM136621a2 + ((m136621a(((i12 >> 8) & 255) / 255.0f) - fM136621a2) * f11);
        float fM136621a6 = fM136621a3 + (f11 * (m136621a((i12 & 255) / 255.0f) - fM136621a3));
        return (Math.round(m136622b(fM136621a + ((fM136621a4 - fM136621a) * f11)) * 255.0f) << 16) | (Math.round(f13 * 255.0f) << 24) | (Math.round(m136622b(fM136621a5) * 255.0f) << 8) | Math.round(m136622b(fM136621a6) * 255.0f);
    }

    /* renamed from: a */
    public static float m136621a(float f11) {
        if (f11 <= 0.04045f) {
            return f11 / 12.92f;
        }
        return (float) Math.pow((f11 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: b */
    public static float m136622b(float f11) {
        if (f11 <= 0.0031308f) {
            return f11 * 12.92f;
        }
        return (float) ((Math.pow(f11, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }
}
