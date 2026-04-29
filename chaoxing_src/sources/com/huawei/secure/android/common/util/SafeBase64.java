package com.huawei.secure.android.common.util;

import android.util.Base64;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeBase64 {

    /* renamed from: a */
    private static final String f105452a = "SafeBase64";

    public static byte[] decode(byte[] bArr, int i11) {
        try {
            return Base64.decode(bArr, i11);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message0 : " + e11.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encode(byte[] bArr, int i11) {
        try {
            return Base64.encode(bArr, i11);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message3 : " + e11.getMessage());
            return new byte[0];
        }
    }

    public static String encodeToString(byte[] bArr, int i11) {
        try {
            return Base64.encodeToString(bArr, i11);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message5 : " + e11.getMessage());
            return "";
        }
    }

    private SafeBase64() {
    }

    public static String encodeToString(byte[] bArr, int i11, int i12, int i13) {
        try {
            return Base64.encodeToString(bArr, i11, i12, i13);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message6 : " + e11.getMessage());
            return "";
        }
    }

    public static byte[] decode(byte[] bArr, int i11, int i12, int i13) {
        try {
            return Base64.decode(bArr, i11, i12, i13);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message1 : " + e11.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encode(byte[] bArr, int i11, int i12, int i13) {
        try {
            return Base64.encode(bArr, i11, i12, i13);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message4 : " + e11.getMessage());
            return new byte[0];
        }
    }

    public static byte[] decode(String str, int i11) {
        try {
            return Base64.decode(str, i11);
        } catch (Exception e11) {
            Log.e(f105452a, e11.getClass().getSimpleName() + " , message2 : " + e11.getMessage());
            return new byte[0];
        }
    }
}
