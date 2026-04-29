package p232i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6000d {
    /* renamed from: c */
    public static int m20194c(float f10, int i9, int i10) {
        if (i9 == i10) {
            return i9;
        }
        float f11 = ((i9 >> 24) & 255) / 255.0f;
        float fM20192a = m20192a(((i9 >> 16) & 255) / 255.0f);
        float fM20192a2 = m20192a(((i9 >> 8) & 255) / 255.0f);
        float fM20192a3 = m20192a((i9 & 255) / 255.0f);
        float fM20192a4 = m20192a(((i10 >> 16) & 255) / 255.0f);
        float f12 = f11 + (((((i10 >> 24) & 255) / 255.0f) - f11) * f10);
        float fM20192a5 = fM20192a2 + ((m20192a(((i10 >> 8) & 255) / 255.0f) - fM20192a2) * f10);
        float fM20192a6 = fM20192a3 + (f10 * (m20192a((i10 & 255) / 255.0f) - fM20192a3));
        return (Math.round(m20193b(fM20192a + ((fM20192a4 - fM20192a) * f10)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(m20193b(fM20192a5) * 255.0f) << 8) | Math.round(m20193b(fM20192a6) * 255.0f);
    }

    /* renamed from: a */
    public static float m20192a(float f10) {
        if (f10 <= 0.04045f) {
            return f10 / 12.92f;
        }
        return (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: b */
    public static float m20193b(float f10) {
        if (f10 <= 0.0031308f) {
            return f10 * 12.92f;
        }
        return (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }
}
