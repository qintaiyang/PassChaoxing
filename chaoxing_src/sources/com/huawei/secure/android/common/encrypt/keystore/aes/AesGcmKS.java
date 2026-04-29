package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import mt.C37811a;
import p540e9.C32783f;
import p540e9.C32784g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AesGcmKS {

    /* renamed from: a */
    private static final String f105242a = "GCMKS";

    /* renamed from: b */
    private static final String f105243b = "AndroidKeyStore";

    /* renamed from: c */
    private static final String f105244c = "AES/GCM/NoPadding";

    /* renamed from: d */
    private static final String f105245d = "";

    /* renamed from: e */
    private static final int f105246e = 12;

    /* renamed from: f */
    private static final int f105247f = 256;

    /* renamed from: g */
    private static Map<String, SecretKey> f105248g = new HashMap();

    /* renamed from: a */
    private static SecretKey m112675a(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        C27868b.m112718c(f105242a, "load key");
        SecretKey secretKeyGenerateKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance(f105243b);
            keyStore.load(null);
            Key key = keyStore.getKey(str, null);
            if (key instanceof SecretKey) {
                secretKeyGenerateKey = (SecretKey) key;
            } else {
                C27868b.m112718c(f105242a, "generate key");
                KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c, f105243b);
                C32784g.m133277a();
                keyGenerator.init(C32783f.m133276a(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                secretKeyGenerateKey = keyGenerator.generateKey();
            }
        } catch (IOException e11) {
            C27868b.m112717b(f105242a, "IOException : " + e11.getMessage());
        } catch (InvalidAlgorithmParameterException e12) {
            C27868b.m112717b(f105242a, "InvalidAlgorithmParameterException : " + e12.getMessage());
        } catch (KeyStoreException e13) {
            C27868b.m112717b(f105242a, "KeyStoreException : " + e13.getMessage());
        } catch (NoSuchAlgorithmException e14) {
            C27868b.m112717b(f105242a, "NoSuchAlgorithmException : " + e14.getMessage());
        } catch (NoSuchProviderException e15) {
            C27868b.m112717b(f105242a, "NoSuchProviderException : " + e15.getMessage());
        } catch (UnrecoverableKeyException e16) {
            C27868b.m112717b(f105242a, "UnrecoverableKeyException : " + e16.getMessage());
        } catch (CertificateException e17) {
            C27868b.m112717b(f105242a, "CertificateException : " + e17.getMessage());
        } catch (Exception e18) {
            C27868b.m112717b(f105242a, "Exception: " + e18.getMessage());
        }
        f105248g.put(str, secretKeyGenerateKey);
        return secretKeyGenerateKey;
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105242a, "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105242a, "decrypt: UnsupportedEncodingException : " + e11.getMessage());
            return "";
        }
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105242a, "alias or encrypt content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105242a, "encrypt: UnsupportedEncodingException : " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static SecretKey m112677b(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f105248g.get(str) == null) {
            m112675a(str);
        }
        return f105248g.get(str);
    }

    public static byte[] decrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!m112676a()) {
                C27868b.m112717b(f105242a, "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 12) {
                C27868b.m112717b(f105242a, "Decrypt source data is invalid.");
                return bArr2;
            }
            return decrypt(m112677b(str), bArr);
        }
        C27868b.m112717b(f105242a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!m112676a()) {
                C27868b.m112717b(f105242a, "sdk version is too low");
                return bArr2;
            }
            return encrypt(m112677b(str), bArr);
        }
        C27868b.m112717b(f105242a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(SecretKey secretKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (bArr == null) {
            C27868b.m112717b(f105242a, "content is null");
            return bArr2;
        }
        if (secretKey == null) {
            C27868b.m112717b(f105242a, "secret key is null");
            return bArr2;
        }
        if (!m112676a()) {
            C27868b.m112717b(f105242a, "sdk version is too low");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f105244c);
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv2 = cipher.getIV();
            if (iv2 != null && iv2.length == 12) {
                byte[] bArrCopyOf = Arrays.copyOf(iv2, iv2.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv2.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            C27868b.m112717b(f105242a, "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e11) {
            C27868b.m112717b(f105242a, "InvalidKeyException : " + e11.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e12) {
            C27868b.m112717b(f105242a, "NoSuchAlgorithmException : " + e12.getMessage());
            return bArr2;
        } catch (BadPaddingException e13) {
            C27868b.m112717b(f105242a, "BadPaddingException : " + e13.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e14) {
            C27868b.m112717b(f105242a, "IllegalBlockSizeException : " + e14.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e15) {
            C27868b.m112717b(f105242a, "NoSuchPaddingException : " + e15.getMessage());
            return bArr2;
        } catch (Exception e16) {
            C27868b.m112717b(f105242a, "Exception: " + e16.getMessage());
            return bArr2;
        }
    }

    public static byte[] decrypt(SecretKey secretKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (secretKey == null) {
            C27868b.m112717b(f105242a, "Decrypt secret key is null");
            return bArr2;
        }
        if (bArr == null) {
            C27868b.m112717b(f105242a, "content is null");
            return bArr2;
        }
        if (!m112676a()) {
            C27868b.m112717b(f105242a, "sdk version is too low");
            return bArr2;
        }
        if (bArr.length <= 12) {
            C27868b.m112717b(f105242a, "Decrypt source data is invalid.");
            return bArr2;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance(f105244c);
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e11) {
            C27868b.m112717b(f105242a, "InvalidAlgorithmParameterException : " + e11.getMessage());
            return bArr2;
        } catch (InvalidKeyException e12) {
            C27868b.m112717b(f105242a, "InvalidKeyException : " + e12.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105242a, "NoSuchAlgorithmException : " + e13.getMessage());
            return bArr2;
        } catch (BadPaddingException e14) {
            C27868b.m112717b(f105242a, "BadPaddingException : " + e14.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e15) {
            C27868b.m112717b(f105242a, "IllegalBlockSizeException : " + e15.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e16) {
            C27868b.m112717b(f105242a, "NoSuchPaddingException : " + e16.getMessage());
            return bArr2;
        } catch (Exception e17) {
            C27868b.m112717b(f105242a, "Exception: " + e17.getMessage());
            return bArr2;
        }
    }

    /* renamed from: a */
    private static boolean m112676a() {
        return Build.VERSION.SDK_INT >= 23;
    }
}
