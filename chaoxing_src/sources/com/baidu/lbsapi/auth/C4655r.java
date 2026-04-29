package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p563f2.C32950d;

/* renamed from: com.baidu.lbsapi.auth.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4655r {

    /* renamed from: a */
    private static KeyPair f10357a;

    /* renamed from: a */
    public static String m12752a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && f10357a != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, f10357a.getPrivate());
                Charset charset = StandardCharsets.UTF_8;
                return C4640c.m12711a(cipher.doFinal(str.getBytes(charset)), charset.name());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m12754b() {
        PublicKey publicKey;
        KeyPair keyPair = f10357a;
        if (keyPair == null || (publicKey = keyPair.getPublic()) == null) {
            return null;
        }
        try {
            return C4640c.m12711a(publicKey.getEncoded(), StandardCharsets.UTF_8.name());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static KeyPair m12753a() throws NoSuchAlgorithmException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a);
            keyPairGenerator.initialize(2048, new SecureRandom());
            if (f10357a == null) {
                f10357a = keyPairGenerator.generateKeyPair();
            }
            return f10357a;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m12755b(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && f10357a != null) {
            try {
                byte[] bArrM12712a = C4640c.m12712a(str.getBytes(StandardCharsets.UTF_8));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, f10357a.getPrivate());
                return cipher.doFinal(bArrM12712a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }
}
