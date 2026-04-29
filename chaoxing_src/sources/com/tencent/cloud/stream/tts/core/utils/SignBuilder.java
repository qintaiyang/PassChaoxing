package com.tencent.cloud.stream.tts.core.utils;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SignBuilder {
    private static final String REQUEST_ENCODE = "UTF-8";
    private static final String SIGN_TYPE = "HmacSHA1";
    private static final Set<String> VALIDE_REQUEST_TYPES;

    static {
        HashSet hashSet = new HashSet();
        VALIDE_REQUEST_TYPES = hashSet;
        hashSet.add("GET");
        hashSet.add("POST");
    }

    public static String base64_hmac_sha1(String originalText, String secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(secretKey.getBytes("UTF-8"), "HmacSHA1"));
            return Base64.encodeToString(mac.doFinal(originalText.getBytes("UTF-8")), 2);
        } catch (Exception unused) {
            AAILogger.m122760e(SignBuilder.class.getSimpleName(), "签名编码失败");
            return "";
        }
    }
}
