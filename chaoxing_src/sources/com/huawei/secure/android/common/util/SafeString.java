package com.huawei.secure.android.common.util;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeString {

    /* renamed from: a */
    private static final String f105453a = "SafeString";

    /* renamed from: b */
    private static final String f105454b = "";

    public static String substring(String str, int i11) {
        if (str != null && str.length() >= i11 && i11 >= 0) {
            try {
                return str.substring(i11);
            } catch (Exception e11) {
                Log.e(f105453a, "substring exception: " + e11.getMessage());
            }
        }
        return "";
    }

    public static String replace(String str, CharSequence charSequence, CharSequence charSequence2) {
        if (str != null && charSequence != null && charSequence2 != null) {
            try {
                return str.replace(charSequence, charSequence2);
            } catch (Exception e11) {
                Log.e(f105453a, "replace: " + e11.getMessage());
            }
        }
        return str;
    }

    public static String substring(String str, int i11, int i12) {
        if (str != null && i11 >= 0 && i12 <= str.length() && i12 >= i11) {
            try {
                return str.substring(i11, i12);
            } catch (Exception e11) {
                Log.e(f105453a, "substring: " + e11.getMessage());
            }
        }
        return "";
    }
}
