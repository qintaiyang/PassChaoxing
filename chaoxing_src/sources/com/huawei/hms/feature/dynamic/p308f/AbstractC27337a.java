package com.huawei.hms.feature.dynamic.p308f;

import android.util.Base64;
import com.huawei.hms.common.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27337a {

    /* renamed from: a */
    public static final String f103018a = "Base64";

    /* renamed from: a */
    public static String m109836a(byte[] bArr) {
        String strEncodeToString;
        if (bArr == null) {
            return "";
        }
        try {
            strEncodeToString = Base64.encodeToString(bArr, 2);
        } catch (AssertionError e11) {
            Logger.m109753e(f103018a, "An exception occurred while encoding with Base64,AssertionError:", e11);
        }
        return strEncodeToString != null ? strEncodeToString : "";
    }

    /* renamed from: a */
    public static byte[] m109837a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode != null) {
                return bArrDecode;
            }
        } catch (IllegalArgumentException e11) {
            Logger.m109753e(f103018a, "Decoding with Base64 IllegalArgumentException:", e11);
        }
        return new byte[0];
    }
}
