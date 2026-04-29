package com.heytap.msp.push.encrypt;

import com.heytap.mcssdk.utils.C27124d;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AESEncrypt {
    private static final String ALGORITHM = "AES";
    private static final String IV_CONNECT = "%IV1%";
    private static final int KEY_BYTE_SIZE = 256;
    public static final String SDK_APP_SECRET = "isvrbeT7qUywVEZ1Ia0/aUVA/TcFaeV0wC8qFLc8rg4=";
    private static final String TRANSFORMATION = "AES/CTR/NoPadding";

    public static String encrypt(String str) {
        try {
            return encrypt(SDK_APP_SECRET, str);
        } catch (Exception e11) {
            C27124d.m109179b(e11.getLocalizedMessage());
            return "";
        }
    }

    public static String decrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str2.split(IV_CONNECT);
        byte[] bArrM109218b = C27127a.m109218b(strArrSplit[0]);
        byte[] bArrM109218b2 = C27127a.m109218b(strArrSplit[1]);
        SecretKeySpec secretKeySpec = new SecretKeySpec(C27127a.m109218b(str), "AES");
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArrM109218b2));
        return new String(cipher.doFinal(bArrM109218b));
    }

    public static String encrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(C27127a.m109218b(str), "AES");
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, secretKeySpec);
        String strM109221d = C27127a.m109221d(cipher.getIV());
        return C27127a.m109221d(cipher.doFinal(str2.getBytes())) + IV_CONNECT + strM109221d;
    }

    public static String genKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        return C27127a.m109221d(keyGenerator.generateKey().getEncoded());
    }
}
