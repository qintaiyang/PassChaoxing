package com.xiaomi.push;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31870ab {

    /* renamed from: a */
    static final char[] f121900a = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static boolean m128573a(Context context) {
        return C31869aa.f121899a;
    }

    /* renamed from: a */
    public static String m128572a(byte[] bArr, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(i12 * 2);
        for (int i13 = 0; i13 < i12; i13++) {
            byte b11 = bArr[i11 + i13];
            char[] cArr = f121900a;
            sb2.append(cArr[(b11 & 255) >> 4]);
            sb2.append(cArr[b11 & 15]);
        }
        return sb2.toString();
    }
}
