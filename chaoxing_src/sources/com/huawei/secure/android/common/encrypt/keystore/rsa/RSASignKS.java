package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import p540e9.C32783f;
import p540e9.C32784g;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class RSASignKS {

    /* renamed from: a */
    private static final String f105255a = "RSASignKS";

    /* renamed from: b */
    private static final String f105256b = "AndroidKeyStore";

    /* renamed from: c */
    private static final String f105257c = "SHA256withRSA/PSS";

    /* renamed from: d */
    private static final String f105258d = "";

    /* renamed from: e */
    private static final int f105259e = 2048;

    /* renamed from: f */
    private static final int f105260f = 3072;

    /* renamed from: a */
    private static byte[] m112688a(String str, byte[] bArr, boolean z11) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C27868b.m112717b(f105255a, "alias or content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C27868b.m112717b(f105255a, "sdk version is too low");
            return bArr2;
        }
        KeyStore.Entry entryM112689b = m112689b(str, z11);
        if (!(entryM112689b instanceof KeyStore.PrivateKeyEntry)) {
            C27868b.m112717b(f105255a, "Not an instance of a PrivateKeyEntry");
            return bArr2;
        }
        try {
            Signature signature = Signature.getInstance(f105257c);
            signature.initSign(((KeyStore.PrivateKeyEntry) entryM112689b).getPrivateKey());
            signature.update(bArr);
            return signature.sign();
        } catch (InvalidKeyException e11) {
            C27868b.m112717b(f105255a, "InvalidKeyException: " + e11.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e12) {
            C27868b.m112717b(f105255a, "NoSuchAlgorithmException: " + e12.getMessage());
            return bArr2;
        } catch (SignatureException e13) {
            C27868b.m112717b(f105255a, "SignatureException: " + e13.getMessage());
            return bArr2;
        } catch (Exception e14) {
            C27868b.m112717b(f105255a, "Exception: " + e14.getMessage());
            return bArr2;
        }
    }

    @Deprecated
    public static String sign(String str, String str2) {
        try {
            return Base64.encodeToString(sign(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e11) {
            Log.e(f105255a, "sign UnsupportedEncodingException : " + e11.getMessage());
            return "";
        }
    }

    public static String signNew(String str, String str2) {
        try {
            return Base64.encodeToString(signNew(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e11) {
            Log.e(f105255a, "sign UnsupportedEncodingException : " + e11.getMessage());
            return "";
        }
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        try {
            return verifySign(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e11) {
            Log.e(f105255a, "verifySign UnsupportedEncodingException: " + e11.getMessage());
            return false;
        } catch (Exception e12) {
            C27868b.m112717b(f105255a, "base64 decode Exception" + e12.getMessage());
            return false;
        }
    }

    public static boolean verifySignNew(String str, String str2, String str3) {
        try {
            return verifySignNew(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e11) {
            Log.e(f105255a, "verifySign UnsupportedEncodingException: " + e11.getMessage());
            return false;
        } catch (Exception e12) {
            C27868b.m112717b(f105255a, "base64 decode Exception" + e12.getMessage());
            return false;
        }
    }

    public static boolean isBuildVersionHigherThan22() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: b */
    private static KeyStore.Entry m112689b(String str, boolean z11) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (!m112686a(str)) {
            m112685a(str, z11);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(f105256b);
            keyStore.load(null);
            return keyStore.getEntry(str, null);
        } catch (IOException e11) {
            C27868b.m112717b(f105255a, "IOException: " + e11.getMessage());
            return null;
        } catch (KeyStoreException e12) {
            C27868b.m112717b(f105255a, "KeyStoreException: " + e12.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105255a, "NoSuchAlgorithmException: " + e13.getMessage());
            return null;
        } catch (UnrecoverableEntryException e14) {
            C27868b.m112717b(f105255a, "UnrecoverableEntryException: " + e14.getMessage());
            return null;
        } catch (CertificateException e15) {
            C27868b.m112717b(f105255a, "CertificateException: " + e15.getMessage());
            return null;
        }
    }

    @Deprecated
    public static byte[] sign(String str, byte[] bArr) {
        return m112688a(str, bArr, false);
    }

    public static byte[] signNew(String str, byte[] bArr) {
        return m112688a(str, bArr, true);
    }

    @Deprecated
    public static boolean verifySign(String str, byte[] bArr, byte[] bArr2) {
        return m112687a(str, bArr, bArr2, false);
    }

    public static boolean verifySignNew(String str, byte[] bArr, byte[] bArr2) {
        return m112687a(str, bArr, bArr2, true);
    }

    /* renamed from: a */
    private static boolean m112687a(String str, byte[] bArr, byte[] bArr2, boolean z11) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr2 != null) {
            if (!isBuildVersionHigherThan22()) {
                C27868b.m112717b(f105255a, "sdk version is too low");
                return false;
            }
            KeyStore.Entry entryM112689b = m112689b(str, z11);
            if (!(entryM112689b instanceof KeyStore.PrivateKeyEntry)) {
                C27868b.m112717b(f105255a, "Not an instance of a PrivateKeyEntry");
                return false;
            }
            try {
                Signature signature = Signature.getInstance(f105257c);
                signature.initVerify(((KeyStore.PrivateKeyEntry) entryM112689b).getCertificate());
                signature.update(bArr);
                return signature.verify(bArr2);
            } catch (InvalidKeyException e11) {
                C27868b.m112717b(f105255a, "InvalidKeyException: " + e11.getMessage());
                return false;
            } catch (NoSuchAlgorithmException e12) {
                C27868b.m112717b(f105255a, "NoSuchAlgorithmException: " + e12.getMessage());
                return false;
            } catch (SignatureException e13) {
                C27868b.m112717b(f105255a, "SignatureException: " + e13.getMessage());
                return false;
            } catch (Exception e14) {
                C27868b.m112717b(f105255a, "Exception: " + e14.getMessage());
                return false;
            }
        }
        C27868b.m112717b(f105255a, "alias or content or sign value is null");
        return false;
    }

    /* renamed from: a */
    private static synchronized KeyPair m112685a(String str, boolean z11) {
        KeyPair keyPairGenerateKeyPair = null;
        if (m112686a(str)) {
            C27868b.m112717b(f105255a, "Key pair exits");
            return null;
        }
        try {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, f105256b);
                if (!z11) {
                    C32784g.m133277a();
                    keyPairGenerator.initialize(C32783f.m133276a(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(2048).build());
                } else {
                    C32784g.m133277a();
                    keyPairGenerator.initialize(C32783f.m133276a(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(3072).build());
                }
                keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            } catch (NoSuchProviderException e11) {
                C27868b.m112717b(f105255a, "NoSuchProviderException: " + e11.getMessage());
            }
        } catch (InvalidAlgorithmParameterException e12) {
            C27868b.m112717b(f105255a, "InvalidAlgorithmParameterException: " + e12.getMessage());
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105255a, "NoSuchAlgorithmException: " + e13.getMessage());
        }
        return keyPairGenerateKeyPair;
    }

    /* renamed from: a */
    private static boolean m112686a(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(f105256b);
            keyStore.load(null);
            return keyStore.getKey(str, null) != null;
        } catch (IOException e11) {
            C27868b.m112717b(f105255a, "IOException: " + e11.getMessage());
            return false;
        } catch (KeyStoreException e12) {
            C27868b.m112717b(f105255a, "KeyStoreException: " + e12.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105255a, "NoSuchAlgorithmException: " + e13.getMessage());
            return false;
        } catch (UnrecoverableKeyException e14) {
            C27868b.m112717b(f105255a, "UnrecoverableKeyException: " + e14.getMessage());
            return false;
        } catch (CertificateException e15) {
            C27868b.m112717b(f105255a, "CertificateException: " + e15.getMessage());
            return false;
        }
    }
}
