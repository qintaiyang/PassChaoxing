package com.xiaomi.push;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ba */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31896ba {
    /* renamed from: a */
    private static String m128755a(byte b11) {
        int i11 = (b11 & Byte.MAX_VALUE) + (b11 < 0 ? 128 : 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11 < 16 ? "0" : "");
        sb2.append(Integer.toHexString(i11).toLowerCase());
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m128756a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuffer stringBuffer = new StringBuffer();
            messageDigest.update(str.getBytes(), 0, str.length());
            for (byte b11 : messageDigest.digest()) {
                stringBuffer.append(m128755a(b11));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m128758b(String str) {
        return m128756a(str).subSequence(8, 24).toString();
    }

    /* renamed from: a */
    public static byte[] m128757a(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }
}
