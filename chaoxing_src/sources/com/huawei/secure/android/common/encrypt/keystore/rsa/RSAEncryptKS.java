package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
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
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import p540e9.C32783f;
import p540e9.C32784g;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class RSAEncryptKS {

    /* renamed from: a */
    private static final String f105249a = "RSAEncryptKS";

    /* renamed from: b */
    private static final String f105250b = "AndroidKeyStore";

    /* renamed from: c */
    private static final String f105251c = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";

    /* renamed from: d */
    private static final String f105252d = "";

    /* renamed from: e */
    private static final int f105253e = 2048;

    /* renamed from: f */
    private static final int f105254f = 3072;

    /* renamed from: a */
    private static byte[] m112681a(String str, byte[] bArr, boolean z11) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C27868b.m112717b(f105249a, "alias or content is null");
            return bArr2;
        }
        if (!m112680a()) {
            C27868b.m112717b(f105249a, "sdk version is too low");
            return bArr2;
        }
        PublicKey publicKeyM112682b = m112682b(str, z11);
        if (publicKeyM112682b == null) {
            C27868b.m112717b(f105249a, "Public key is null");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f105251c);
            cipher.init(1, publicKeyM112682b, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e11) {
            C27868b.m112717b(f105249a, "InvalidAlgorithmParameterException: " + e11.getMessage());
            return bArr2;
        } catch (InvalidKeyException e12) {
            C27868b.m112717b(f105249a, "InvalidKeyException: " + e12.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
            return bArr2;
        } catch (BadPaddingException e14) {
            C27868b.m112717b(f105249a, "BadPaddingException: " + e14.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e15) {
            C27868b.m112717b(f105249a, "IllegalBlockSizeException: " + e15.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e16) {
            C27868b.m112717b(f105249a, "NoSuchPaddingException: " + e16.getMessage());
            return bArr2;
        } catch (Exception e17) {
            C27868b.m112717b(f105249a, "Exception: " + e17.getMessage());
            return bArr2;
        }
    }

    /* renamed from: b */
    private static PublicKey m112682b(String str, boolean z11) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (!m112683b(str)) {
            m112678a(str, z11);
        }
        Certificate certificateM112684c = m112684c(str);
        if (certificateM112684c != null) {
            return certificateM112684c.getPublicKey();
        }
        return null;
    }

    /* renamed from: c */
    private static Certificate m112684c(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(f105250b);
            keyStore.load(null);
            return keyStore.getCertificate(str);
        } catch (IOException e11) {
            C27868b.m112717b(f105249a, "IOException: " + e11.getMessage());
            return null;
        } catch (KeyStoreException e12) {
            C27868b.m112717b(f105249a, "KeyStoreException: " + e12.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
            return null;
        } catch (CertificateException e14) {
            C27868b.m112717b(f105249a, "CertificateException: " + e14.getMessage());
            return null;
        } catch (Exception e15) {
            C27868b.m112717b(f105249a, "Exception: " + e15.getMessage());
            return null;
        }
    }

    @Deprecated
    public static String decrpyt(String str, String str2) {
        try {
            return new String(decrpyt(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105249a, "UnsupportedEncodingException: " + e11.getMessage());
            return "";
        } catch (Exception e12) {
            C27868b.m112717b(f105249a, "Exception: " + e12.getMessage());
            return "";
        }
    }

    public static String decrpytNew(String str, String str2) {
        try {
            return new String(decrpytNew(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105249a, "UnsupportedEncodingException: " + e11.getMessage());
            return "";
        } catch (Exception e12) {
            C27868b.m112717b(f105249a, "Exception: " + e12.getMessage());
            return "";
        }
    }

    @Deprecated
    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return Base64.encodeToString(encrypt(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105249a, "UnsupportedEncodingException: " + e11.getMessage());
            return "";
        }
    }

    public static String encryptNew(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return Base64.encodeToString(encryptNew(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105249a, "UnsupportedEncodingException: " + e11.getMessage());
            return "";
        }
    }

    @Deprecated
    public static byte[] decrpyt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!m112680a()) {
                C27868b.m112717b(f105249a, "sdk version is too low");
                return bArr2;
            }
            PrivateKey privateKeyM112679a = m112679a(str);
            if (privateKeyM112679a == null) {
                C27868b.m112717b(f105249a, "Private key is null");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance(f105251c);
                cipher.init(2, privateKeyM112679a, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e11) {
                C27868b.m112717b(f105249a, "InvalidAlgorithmParameterException: " + e11.getMessage());
                return bArr2;
            } catch (InvalidKeyException e12) {
                C27868b.m112717b(f105249a, "InvalidKeyException: " + e12.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e13) {
                C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
                return bArr2;
            } catch (BadPaddingException e14) {
                C27868b.m112717b(f105249a, "BadPaddingException: " + e14.getMessage());
                return bArr2;
            } catch (IllegalBlockSizeException e15) {
                C27868b.m112717b(f105249a, "IllegalBlockSizeException: " + e15.getMessage());
                return bArr2;
            } catch (NoSuchPaddingException e16) {
                C27868b.m112717b(f105249a, "NoSuchPaddingException: " + e16.getMessage());
                return bArr2;
            } catch (Exception e17) {
                C27868b.m112717b(f105249a, "Exception: " + e17.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105249a, "alias or encrypted content is null");
        return bArr2;
    }

    public static byte[] decrpytNew(String str, byte[] bArr) {
        return decrpyt(str, bArr);
    }

    @Deprecated
    public static byte[] encrypt(String str, byte[] bArr) {
        return m112681a(str, bArr, false);
    }

    public static byte[] encryptNew(String str, byte[] bArr) {
        return m112681a(str, bArr, true);
    }

    /* renamed from: b */
    private static boolean m112683b(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(f105250b);
            keyStore.load(null);
            return keyStore.getKey(str, null) != null;
        } catch (IOException e11) {
            C27868b.m112717b(f105249a, "IOException: " + e11.getMessage());
            return false;
        } catch (KeyStoreException e12) {
            C27868b.m112717b(f105249a, "KeyStoreException: " + e12.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
            return false;
        } catch (UnrecoverableKeyException e14) {
            C27868b.m112717b(f105249a, "UnrecoverableKeyException: " + e14.getMessage());
            return false;
        } catch (CertificateException e15) {
            C27868b.m112717b(f105249a, "CertificateException: " + e15.getMessage());
            return false;
        } catch (Exception e16) {
            C27868b.m112717b(f105249a, "Exception: " + e16.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private static synchronized KeyPair m112678a(String str, boolean z11) {
        KeyPair keyPairGenerateKeyPair = null;
        if (m112683b(str)) {
            C27868b.m112717b(f105249a, "Key pair exits");
            return null;
        }
        C27868b.m112718c(f105249a, "generate key pair.");
        try {
            try {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, f105250b);
                    if (!z11) {
                        C32784g.m133277a();
                        keyPairGenerator.initialize(C32783f.m133276a(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(2048).build());
                    } else {
                        C32784g.m133277a();
                        keyPairGenerator.initialize(C32783f.m133276a(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(3072).build());
                    }
                    keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                } catch (NoSuchProviderException e11) {
                    C27868b.m112717b(f105249a, "NoSuchProviderException: " + e11.getMessage());
                }
            } catch (InvalidAlgorithmParameterException e12) {
                C27868b.m112717b(f105249a, "InvalidAlgorithmParameterException: " + e12.getMessage());
            }
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
        } catch (Exception e14) {
            C27868b.m112717b(f105249a, "Exception: " + e14.getMessage());
        }
        return keyPairGenerateKeyPair;
    }

    /* renamed from: a */
    private static PrivateKey m112679a(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (!m112683b(str)) {
            return null;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(f105250b);
            keyStore.load(null);
            return (PrivateKey) keyStore.getKey(str, null);
        } catch (IOException e11) {
            C27868b.m112717b(f105249a, "IOException: " + e11.getMessage());
            return null;
        } catch (KeyStoreException e12) {
            C27868b.m112717b(f105249a, "KeyStoreException: " + e12.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e13) {
            C27868b.m112717b(f105249a, "NoSuchAlgorithmException: " + e13.getMessage());
            return null;
        } catch (UnrecoverableKeyException e14) {
            C27868b.m112717b(f105249a, "UnrecoverableKeyException: " + e14.getMessage());
            return null;
        } catch (CertificateException e15) {
            C27868b.m112717b(f105249a, "CertificateException: " + e15.getMessage());
            return null;
        } catch (Exception e16) {
            C27868b.m112717b(f105249a, "Exception: " + e16.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m112680a() {
        return Build.VERSION.SDK_INT >= 23;
    }
}
