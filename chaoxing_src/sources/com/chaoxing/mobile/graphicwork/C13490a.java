package com.chaoxing.mobile.graphicwork;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.graphicwork.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13490a {
    /* renamed from: a */
    public static String m52014a(int time) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        int i11 = time / 60;
        int i12 = time - (i11 * 60);
        if (i11 == 0) {
            if (i11 != 0) {
                strValueOf = "";
            } else if (i12 < 10) {
                strValueOf = "0" + String.valueOf(i12);
            } else {
                strValueOf = String.valueOf(i12);
            }
            return strValueOf + "''";
        }
        if (i12 >= 60) {
            i12 %= 60;
            i11 += i12 / 60;
        }
        if (i11 >= 60) {
            i11 %= 60;
        }
        if (i11 < 10) {
            strValueOf2 = "0" + String.valueOf(i11);
        } else {
            strValueOf2 = String.valueOf(i11);
        }
        if (i12 < 10) {
            strValueOf3 = "0" + String.valueOf(i12);
        } else {
            strValueOf3 = String.valueOf(i12);
        }
        return strValueOf2 + "'" + strValueOf3 + "''";
    }

    /* renamed from: b */
    public static String m52015b(long time) {
        String strValueOf;
        String strValueOf2;
        long j11 = time / 60;
        long j12 = time - (j11 * 60);
        if (j12 >= 60) {
            j12 %= 60;
            j11 += j12 / 60;
        }
        if (j11 >= 60) {
            j11 %= 60;
        }
        if (j11 < 10) {
            strValueOf = "0" + String.valueOf(j11);
        } else {
            strValueOf = String.valueOf(j11);
        }
        if (j12 < 10) {
            strValueOf2 = "0" + String.valueOf(j12);
        } else {
            strValueOf2 = String.valueOf(j12);
        }
        return strValueOf + Constants.COLON_SEPARATOR + strValueOf2;
    }
}
