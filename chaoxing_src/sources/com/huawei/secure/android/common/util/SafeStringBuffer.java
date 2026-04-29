package com.huawei.secure.android.common.util;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeStringBuffer {

    /* renamed from: a */
    private static final String f105455a = "SafeStringBuffer";

    /* renamed from: b */
    private static final String f105456b = "";

    public static String substring(StringBuffer stringBuffer, int i11) {
        if (stringBuffer != null && stringBuffer.length() >= i11 && i11 >= 0) {
            try {
                return stringBuffer.substring(i11);
            } catch (Exception e11) {
                Log.e(f105455a, "substring exception: " + e11.getMessage());
            }
        }
        return "";
    }

    public static String substring(StringBuffer stringBuffer, int i11, int i12) {
        if (stringBuffer != null && i11 >= 0 && i12 <= stringBuffer.length() && i12 >= i11) {
            try {
                return stringBuffer.substring(i11, i12);
            } catch (Exception e11) {
                Log.e(f105455a, "substring: " + e11.getMessage());
            }
        }
        return "";
    }
}
