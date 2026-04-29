package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeStringBuilder {

    /* renamed from: a */
    private static final String f105457a = "SafeStringBuilder";

    /* renamed from: b */
    private static final String f105458b = "";

    public static String substring(StringBuilder sb2, int i11) {
        if (!TextUtils.isEmpty(sb2) && sb2.length() >= i11 && i11 >= 0) {
            try {
                return sb2.substring(i11);
            } catch (Exception e11) {
                Log.e(f105457a, "substring exception: " + e11.getMessage());
            }
        }
        return "";
    }

    public static String substring(StringBuilder sb2, int i11, int i12) {
        if (!TextUtils.isEmpty(sb2) && i11 >= 0 && i12 <= sb2.length() && i12 >= i11) {
            try {
                return sb2.substring(i11, i12);
            } catch (Exception e11) {
                Log.e(f105457a, "substring: " + e11.getMessage());
            }
        }
        return "";
    }
}
