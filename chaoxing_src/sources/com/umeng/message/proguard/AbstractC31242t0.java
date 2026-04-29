package com.umeng.message.proguard;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31242t0 {
    /* renamed from: a */
    public static String m126821a(String str) {
        return TextUtils.isEmpty(str) ? "UMUnion" : "UMUnion.".concat(str);
    }

    /* renamed from: a */
    public static String m126822a(Object... objArr) {
        if (objArr.length == 0) {
            return "";
        }
        if (objArr.length == 1) {
            return String.valueOf(objArr[0]);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(objArr[0]);
        for (int i11 = 1; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj != null) {
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }
}
