package com.huawei.secure.android.common.encrypt.rsa;

import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class RSAEncrypt {

    /* renamed from: a */
    private static final String f105261a = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";

    /* renamed from: b */
    private static final String f105262b = "RSAEncrypt";

    /* renamed from: c */
    private static final String f105263c = "UTF-8";

    /* renamed from: d */
    private static final String f105264d = "";

    /* renamed from: e */
    private static final int f105265e = 2048;

    /* renamed from: f */
    private static final String f105266f = "RSA";

    public static String decrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return decrypt(str, EncryptUtil.getPrivateKey(str2));
        }
        C27868b.m112717b(f105262b, "content or private key is null");
        return "";
    }

    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return encrypt(str, EncryptUtil.getPublicKey(str2));
        }
        C27868b.m112717b(f105262b, "content or public key is null");
        return "";
    }

    public static boolean isPrivateKeyLengthRight(RSAPrivateKey rSAPrivateKey) {
        return rSAPrivateKey != null && rSAPrivateKey.getModulus().bitLength() >= 2048;
    }

    public static boolean isPublicKeyLengthRight(RSAPublicKey rSAPublicKey) {
        return rSAPublicKey != null && rSAPublicKey.getModulus().bitLength() >= 2048;
    }

    public static Map<String, Key> generateRSAKeyPair(int i11) throws NoSuchAlgorithmException {
        HashMap map = new HashMap(2);
        if (i11 < 2048) {
            C27868b.m112717b(f105262b, "generateRSAKeyPair: key length is too short");
            return map;
        }
        SecureRandom secureRandomGenSecureRandom = EncryptUtil.genSecureRandom();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(i11, secureRandomGenSecureRandom);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        map.put("publicKey", publicKey);
        map.put("privateKey", privateKey);
        return map;
    }

    public static String decrypt(String str, PrivateKey privateKey) {
        if (!TextUtils.isEmpty(str) && privateKey != null && isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                return new String(decrypt(Base64.decode(str, 0), privateKey), "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                C27868b.m112717b(f105262b, "RSA decrypt exception : " + e11.getMessage());
                return "";
            } catch (Exception e12) {
                C27868b.m112717b(f105262b, "exception : " + e12.getMessage());
                return "";
            }
        }
        C27868b.m112717b(f105262b, "content or privateKey is null , or length is too short");
        return "";
    }

    public static String encrypt(String str, PublicKey publicKey) {
        if (!TextUtils.isEmpty(str) && publicKey != null && isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                return Base64.encodeToString(encrypt(str.getBytes("UTF-8"), publicKey), 0);
            } catch (UnsupportedEncodingException unused) {
                C27868b.m112717b(f105262b, "encrypt: UnsupportedEncodingException");
                return "";
            } catch (Exception e11) {
                C27868b.m112717b(f105262b, "exception : " + e11.getMessage());
                return "";
            }
        }
        C27868b.m112717b(f105262b, "content or PublicKey is null , or length is too short");
        return "";
    }

    public static byte[] decrypt(byte[] bArr, PrivateKey privateKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (bArr != null && privateKey != null && isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                Cipher cipher = Cipher.getInstance(f105261a);
                cipher.init(2, privateKey);
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105262b, "RSA decrypt exception : " + e11.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105262b, "content or privateKey is null , or length is too short");
        return bArr2;
    }

    public static byte[] encrypt(byte[] bArr, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (bArr != null && publicKey != null && isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                Cipher cipher = Cipher.getInstance(f105261a);
                cipher.init(1, publicKey);
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105262b, "RSA encrypt exception : " + e11.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105262b, "content or PublicKey is null , or length is too short");
        return bArr2;
    }
}
