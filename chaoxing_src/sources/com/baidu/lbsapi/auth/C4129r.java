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
import p203f2.C5836d;

/* renamed from: com.baidu.lbsapi.auth.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4129r {

    /* renamed from: a */
    private static KeyPair f8630a;

    /* renamed from: a */
    public static String m9471a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && f8630a != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, f8630a.getPrivate());
                Charset charset = StandardCharsets.UTF_8;
                return C4114c.m9430a(cipher.doFinal(str.getBytes(charset)), charset.name());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m9473b() {
        PublicKey publicKey;
        KeyPair keyPair = f8630a;
        if (keyPair == null || (publicKey = keyPair.getPublic()) == null) {
            return null;
        }
        try {
            return C4114c.m9430a(publicKey.getEncoded(), StandardCharsets.UTF_8.name());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static KeyPair m9472a() throws NoSuchAlgorithmException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C5836d.f18331a);
            keyPairGenerator.initialize(2048, new SecureRandom());
            if (f8630a == null) {
                f8630a = keyPairGenerator.generateKeyPair();
            }
            return f8630a;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m9474b(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && f8630a != null) {
            try {
                byte[] bArrM9431a = C4114c.m9431a(str.getBytes(StandardCharsets.UTF_8));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, f8630a.getPrivate());
                return cipher.doFinal(bArrM9431a);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }
}
