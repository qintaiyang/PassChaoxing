package com.baidu.platform.comapi.util;

import com.baidu.platform.comjni.JNIBaseApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class URLEncodeUtils extends JNIBaseApi {
    public static String generateSign(int i11, String str) {
        return i11 == 1 ? nativeMD5Sign(str) : i11 == 2 ? nativeWebSign(str) : i11 == 3 ? nativeOperSign(str) : "";
    }

    private static native String nativeMD5Sign(String str);

    private static native String nativeOperSign(String str);

    private static native String nativeUrlEncode(String str);

    private static native String nativeWebSign(String str);

    public static String getMD5String(String str) {
        return MD5.getMD5String(str);
    }

    public static String urlEncode(String str) {
        return nativeUrlEncode(str);
    }
}
