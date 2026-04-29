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
import javax.crypto.spec.IvParameterSpec;
import mt.C37811a;
import p540e9.C32783f;
import p540e9.C32784g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AesCbcKS {

    /* renamed from: a */
    private static final String f105235a = "CBCKS";

    /* renamed from: b */
    private static final String f105236b = "AndroidKeyStore";

    /* renamed from: c */
    private static final String f105237c = "AES/CBC/PKCS7Padding";

    /* renamed from: d */
    private static final String f105238d = "";

    /* renamed from: e */
    private static final int f105239e = 16;

    /* renamed from: f */
    private static final int f105240f = 256;

    /* renamed from: g */
    private static Map<String, SecretKey> f105241g = new HashMap();

    /* renamed from: a */
    private static synchronized SecretKey m112672a(String str) {
        SecretKey secretKeyGenerateKey;
        try {
            C27868b.m112718c(f105235a, "load key");
            secretKeyGenerateKey = null;
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    KeyStore keyStore = KeyStore.getInstance(f105236b);
                                    keyStore.load(null);
                                    Key key = keyStore.getKey(str, null);
                                    if (key == null || !(key instanceof SecretKey)) {
                                        C27868b.m112718c(f105235a, "generate key");
                                        KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c, f105236b);
                                        C32784g.m133277a();
                                        keyGenerator.init(C32783f.m133276a(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setKeySize(256).build());
                                        secretKeyGenerateKey = keyGenerator.generateKey();
                                    } else {
                                        secretKeyGenerateKey = (SecretKey) key;
                                    }
                                } catch (Exception e11) {
                                    C27868b.m112717b(f105235a, "Exception: " + e11.getMessage());
                                }
                            } catch (KeyStoreException e12) {
                                C27868b.m112717b(f105235a, "KeyStoreException: " + e12.getMessage());
                            }
                        } catch (InvalidAlgorithmParameterException e13) {
                            C27868b.m112717b(f105235a, "InvalidAlgorithmParameterException: " + e13.getMessage());
                        }
                    } catch (NoSuchProviderException e14) {
                        C27868b.m112717b(f105235a, "NoSuchProviderException: " + e14.getMessage());
                    }
                } catch (IOException e15) {
                    C27868b.m112717b(f105235a, "IOException: " + e15.getMessage());
                } catch (CertificateException e16) {
                    C27868b.m112717b(f105235a, "CertificateException: " + e16.getMessage());
                }
            } catch (NoSuchAlgorithmException e17) {
                C27868b.m112717b(f105235a, "NoSuchAlgorithmException: " + e17.getMessage());
            } catch (UnrecoverableKeyException e18) {
                C27868b.m112717b(f105235a, "UnrecoverableKeyException: " + e18.getMessage());
            }
            f105241g.put(str, secretKeyGenerateKey);
        } catch (Throwable th2) {
            throw th2;
        }
        return secretKeyGenerateKey;
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105235a, "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C27868b.m112717b(f105235a, "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105235a, "encrypt 1 content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            C27868b.m112717b(f105235a, "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    /* renamed from: b */
    private static SecretKey m112674b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f105241g.get(str) == null) {
            m112672a(str);
        }
        return f105241g.get(str);
    }

    public static byte[] encrypt(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!m112673a()) {
                C27868b.m112717b(f105235a, "sdk version is too low");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance(f105237c);
                SecretKey secretKeyM112674b = m112674b(str);
                if (secretKeyM112674b == null) {
                    C27868b.m112717b(f105235a, "encrypt secret key is null");
                    return bArr2;
                }
                cipher.init(1, secretKeyM112674b);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                byte[] iv2 = cipher.getIV();
                if (iv2 != null && iv2.length == 16) {
                    byte[] bArrCopyOf = Arrays.copyOf(iv2, iv2.length + bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv2.length, bArrDoFinal.length);
                    return bArrCopyOf;
                }
                C27868b.m112717b(f105235a, "IV is invalid.");
                return bArr2;
            } catch (InvalidKeyException e11) {
                C27868b.m112717b(f105235a, "InvalidKeyException: " + e11.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e12) {
                C27868b.m112717b(f105235a, "NoSuchAlgorithmException: " + e12.getMessage());
                return bArr2;
            } catch (BadPaddingException e13) {
                C27868b.m112717b(f105235a, "BadPaddingException: " + e13.getMessage());
                return bArr2;
            } catch (IllegalBlockSizeException e14) {
                C27868b.m112717b(f105235a, "IllegalBlockSizeException: " + e14.getMessage());
                return bArr2;
            } catch (NoSuchPaddingException e15) {
                C27868b.m112717b(f105235a, "NoSuchPaddingException: " + e15.getMessage());
                return bArr2;
            } catch (Exception e16) {
                C27868b.m112717b(f105235a, "Exception: " + e16.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105235a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] decrypt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!m112673a()) {
                C27868b.m112717b(f105235a, "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 16) {
                C27868b.m112717b(f105235a, "Decrypt source data is invalid.");
                return bArr2;
            }
            SecretKey secretKeyM112674b = m112674b(str);
            if (secretKeyM112674b == null) {
                C27868b.m112717b(f105235a, "decrypt secret key is null");
                return bArr2;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
            try {
                Cipher cipher = Cipher.getInstance(f105237c);
                cipher.init(2, secretKeyM112674b, new IvParameterSpec(bArrCopyOf));
                return cipher.doFinal(bArr, 16, bArr.length - 16);
            } catch (InvalidAlgorithmParameterException e11) {
                C27868b.m112717b(f105235a, "InvalidAlgorithmParameterException: " + e11.getMessage());
                return bArr2;
            } catch (InvalidKeyException e12) {
                C27868b.m112717b(f105235a, "InvalidKeyException: " + e12.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e13) {
                C27868b.m112717b(f105235a, "NoSuchAlgorithmException: " + e13.getMessage());
                return bArr2;
            } catch (BadPaddingException e14) {
                C27868b.m112717b(f105235a, "BadPaddingException: " + e14.getMessage());
                return bArr2;
            } catch (IllegalBlockSizeException e15) {
                C27868b.m112717b(f105235a, "IllegalBlockSizeException: " + e15.getMessage());
                return bArr2;
            } catch (NoSuchPaddingException e16) {
                C27868b.m112717b(f105235a, "NoSuchPaddingException: " + e16.getMessage());
                return bArr2;
            } catch (Exception e17) {
                C27868b.m112717b(f105235a, "Exception: " + e17.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105235a, "alias or encrypt content is null");
        return bArr2;
    }

    /* renamed from: a */
    private static boolean m112673a() {
        return Build.VERSION.SDK_INT >= 23;
    }
}
