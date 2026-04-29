package com.meizu.p364q0;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.p371x.C29038a;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.q0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29011c {

    /* renamed from: a */
    private static final Charset f109137a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static String m116141a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return new String(m116143a(m116144b(str), m116142a(str2)), f109137a);
        } catch (Exception e11) {
            DebugLogger.m115483e("RSAUtils", "decrypt " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m116142a(String str) {
        return C29038a.m116421a(str);
    }

    /* renamed from: b */
    private static RSAPublicKey m116144b(String str) {
        StringBuilder sb2;
        String str2;
        try {
            return (RSAPublicKey) KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(m116142a(str)));
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            sb2 = new StringBuilder();
            str2 = "loadPublicKey NoSuchAlgorithmException ";
            sb2.append(str2);
            sb2.append(e.getMessage());
            DebugLogger.m115483e("RSAUtils", sb2.toString());
            return null;
        } catch (InvalidKeySpecException e12) {
            e = e12;
            sb2 = new StringBuilder();
            str2 = "loadPublicKey InvalidKeySpecException ";
            sb2.append(str2);
            sb2.append(e.getMessage());
            DebugLogger.m115483e("RSAUtils", sb2.toString());
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m116143a(PublicKey publicKey, byte[] bArr) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }
}
