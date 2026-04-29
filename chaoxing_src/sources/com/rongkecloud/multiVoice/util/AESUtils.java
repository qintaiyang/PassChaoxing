package com.rongkecloud.multiVoice.util;

import com.rongkecloud.sdkbase.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AESUtils {
    private static final String TAG = "AESUtils";

    /* renamed from: iv */
    static String f113879iv = "%^&*()xStw_GYUI<";
    static String secretKey = "xver#$%F36456dsG";

    public static String aesDecrypt(String str) {
        try {
            return new String(AES.getInstance(secretKey.getBytes(), f113879iv.getBytes(), 1).decrypt(AES.fromHexString(str)));
        } catch (Exception e11) {
            e11.printStackTrace();
            RKCloudLog.m121570w(TAG, "de--exception info=" + e11.getMessage());
            return null;
        }
    }

    public static String aesEncrypt(String str) {
        try {
            return AES.toHexString(AES.getInstance(secretKey.getBytes(), f113879iv.getBytes(), 1).encrypt(str.getBytes()));
        } catch (Exception e11) {
            e11.printStackTrace();
            RKCloudLog.m121570w(TAG, "en--exception info=" + e11.getMessage());
            return null;
        }
    }
}
