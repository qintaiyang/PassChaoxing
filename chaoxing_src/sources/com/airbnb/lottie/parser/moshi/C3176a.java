package com.airbnb.lottie.parser.moshi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.parser.moshi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3176a {

    /* renamed from: a */
    public static final int f5490a = 1;

    /* renamed from: b */
    public static final int f5491b = 2;

    /* renamed from: c */
    public static final int f5492c = 3;

    /* renamed from: d */
    public static final int f5493d = 4;

    /* renamed from: e */
    public static final int f5494e = 5;

    /* renamed from: f */
    public static final int f5495f = 6;

    /* renamed from: g */
    public static final int f5496g = 7;

    /* renamed from: h */
    public static final int f5497h = 8;

    /* renamed from: a */
    public static String m6268a(int i9, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            if (i11 == 1 || i11 == 2) {
                sb.append('[');
                sb.append(iArr2[i10]);
                sb.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb.append('.');
                String str = strArr[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
