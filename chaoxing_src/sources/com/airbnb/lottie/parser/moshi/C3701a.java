package com.airbnb.lottie.parser.moshi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.parser.moshi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3701a {

    /* renamed from: a */
    public static final int f7217a = 1;

    /* renamed from: b */
    public static final int f7218b = 2;

    /* renamed from: c */
    public static final int f7219c = 3;

    /* renamed from: d */
    public static final int f7220d = 4;

    /* renamed from: e */
    public static final int f7221e = 5;

    /* renamed from: f */
    public static final int f7222f = 6;

    /* renamed from: g */
    public static final int f7223g = 7;

    /* renamed from: h */
    public static final int f7224h = 8;

    /* renamed from: a */
    public static String m9556a(int i11, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i13 == 1 || i13 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i12]);
                sb2.append(']');
            } else if (i13 == 3 || i13 == 4 || i13 == 5) {
                sb2.append('.');
                String str = strArr[i12];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }
}
