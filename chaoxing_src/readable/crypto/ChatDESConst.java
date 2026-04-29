package com.chaoxing.mobile.chat.util;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10021j {

    /* renamed from: a */
    public static final String f33516a = "12345678";

    /* renamed from: b */
    public static final String f33517b = "O)s$hk1D";

    /* renamed from: c */
    public static final String f33518c = "UTF-8";

    /* renamed from: d */
    public static final String f33519d = "DES";

    /* renamed from: a */
    public static String m38256a(byte b11) {
        String hexString = Integer.toHexString(b11 & 255);
        if (hexString.length() < 2) {
            hexString = String.valueOf(0) + hexString;
        }
        return hexString.toLowerCase();
    }

    /* renamed from: b */
    public static String m38257b(byte[] bytes) {
        StringBuffer stringBuffer = new StringBuffer();
        if (bytes != null && bytes.length > 0) {
            for (byte b11 : bytes) {
                stringBuffer.append(m38256a(b11));
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m38258c(String key, String data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (key == null || key.length() < 8) {
            throw new RuntimeException("加密失败，key不能小于8位");
        }
        if (data == null) {
            return null;
        }
        try {
            Key keyM38259d = m38259d(key);
            Cipher cipher = Cipher.getInstance(f33519d);
            cipher.init(1, keyM38259d);
            return m38257b(cipher.doFinal(data.getBytes("UTF-8")));
        } catch (Exception e11) {
            e11.printStackTrace();
            return data;
        }
    }

    /* renamed from: d */
    public static Key m38259d(String password) throws Exception {
        return SecretKeyFactory.getInstance(f33519d).generateSecret(new DESKeySpec(password.getBytes("UTF-8")));
    }
}
