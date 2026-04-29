package com.efs.sdk.base.core.util.secure;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EncodeUtil {
    public static byte[] base64Decode(byte[] bArr) {
        return Base64.decode(bArr, 11);
    }

    public static String base64DecodeToStr(byte[] bArr) {
        try {
            return new String(base64Decode(bArr));
        } catch (Throwable th2) {
            Log.m104356e("efs.base", "decode error", th2);
            return "";
        }
    }

    public static byte[] base64Encode(byte[] bArr) {
        return Base64.encode(bArr, 11);
    }

    public static String base64EncodeToStr(byte[] bArr) {
        return new String(base64Encode(bArr));
    }

    public static String md5(String str) {
        if (str != null && str.length() > 0) {
            try {
                return String.format(Locale.CHINA, "%032x", new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())));
            } catch (NoSuchAlgorithmException e11) {
                Log.m104356e("efs.base", "md5 error", e11);
            }
        }
        return "";
    }

    public static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            Log.m104356e("efs.base", "urlEncode error", e11);
            return "";
        }
    }
}
