package com.cmic.gen.sdk.p279e;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.text.TextUtils;
import android.util.Base64;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.Calendar;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.security.auth.x500.X500Principal;
import mt.C37811a;
import p540e9.C32783f;
import p540e9.C32784g;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25243b {

    /* renamed from: a */
    private static byte[] f95921a;

    /* renamed from: a */
    public static boolean m103179a(Context context, boolean z11) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.getKey("CMCC_SDK_V1", null) != null) {
                return true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (z11) {
            return m103183b(context);
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m103183b(Context context) throws InterruptedException, NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c, "AndroidKeyStore");
                C32784g.m133277a();
                keyGenerator.init(C32783f.m133276a("CMCC_SDK_V1", 3).setDigests("SHA-256", "SHA-512").setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setKeySize(256).build());
                Thread.sleep(1000L);
                keyGenerator.generateKey();
                return true;
            } catch (Exception e11) {
                C25244c.m103186a("KeystoreUtil", e11.getMessage());
                return false;
            }
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 30);
        try {
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias("CMCC_SDK_V1").setSubject(new X500Principal("CN=CMCC_SDK_V1")).setSerialNumber(BigInteger.TEN).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            Thread.sleep(1000L);
            keyPairGenerator.generateKeyPair();
            return true;
        } catch (Exception e12) {
            C25244c.m103186a("KeystoreUtil", e12.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static String m103185c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrM103180a = m103180a(context);
        if (bArrM103180a != null) {
            return C25242a.m103176b(bArrM103180a, str, f95921a);
        }
        m103178a();
        return null;
    }

    /* renamed from: c */
    private static String m103184c() {
        return C25253l.m103239b("AES_IV", "");
    }

    /* renamed from: a */
    public static String m103177a(Context context, String str) {
        byte[] bArrM103180a = m103180a(context);
        if (bArrM103180a != null) {
            return C25242a.m103174a(bArrM103180a, str, f95921a);
        }
        m103178a();
        return null;
    }

    /* renamed from: a */
    public static synchronized byte[] m103180a(Context context) {
        Cipher cipher;
        byte[] bArrDoFinal;
        Cipher cipher2;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (!m103179a(context, false)) {
                    return null;
                }
                String strM103181b = m103181b();
                if (TextUtils.isEmpty(strM103181b)) {
                    bArrDoFinal = C25259r.m103263a();
                    f95921a = C25259r.m103263a();
                    Key key = keyStore.getKey("CMCC_SDK_V1", null);
                    if (key instanceof SecretKey) {
                        C25244c.m103188b("KeystoreUtil", "随机生成aes秘钥");
                        cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        cipher2.init(1, key, new IvParameterSpec(f95921a));
                    } else {
                        if (!(key instanceof PrivateKey)) {
                            return null;
                        }
                        PublicKey publicKey = keyStore.getCertificate("CMCC_SDK_V1").getPublicKey();
                        Cipher cipher3 = Cipher.getInstance("RSA/ECB/OAEPWithSHA256AndMGF1Padding");
                        C25244c.m103188b("KeystoreUtil", "生成rsa密");
                        cipher3.init(1, publicKey);
                        cipher2 = cipher3;
                    }
                    String strEncodeToString = Base64.encodeToString(cipher2.doFinal(bArrDoFinal), 0);
                    String strEncodeToString2 = Base64.encodeToString(f95921a, 0);
                    HashMap map = new HashMap();
                    map.put("AES_IV", strEncodeToString2);
                    map.put("AES_KEY", strEncodeToString);
                    C25253l.m103237a(map);
                } else {
                    f95921a = Base64.decode(m103184c(), 0);
                    byte[] bArrDecode = Base64.decode(strM103181b, 0);
                    Key key2 = keyStore.getKey("CMCC_SDK_V1", null);
                    if (key2 == null) {
                        return null;
                    }
                    if (key2 instanceof SecretKey) {
                        cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        cipher.init(2, key2, new IvParameterSpec(f95921a));
                        C25244c.m103188b("KeystoreUtil", "使用aes");
                    } else {
                        if (!(key2 instanceof PrivateKey)) {
                            return null;
                        }
                        cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA256AndMGF1Padding");
                        cipher.init(2, key2);
                        C25244c.m103188b("KeystoreUtil", "使用rsa");
                    }
                    bArrDoFinal = cipher.doFinal(bArrDecode);
                    C25244c.m103188b("KeystoreUtil", "是否解密出秘钥：" + (true ^ TextUtils.isEmpty(Base64.encodeToString(bArrDoFinal, 0))));
                }
                C25244c.m103188b("KeystoreUtil", "是否解密出秘钥：" + Base64.encodeToString(bArrDoFinal, 0));
                return bArrDoFinal;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static String m103182b(Context context, String str) {
        byte[] bArrM103180a = m103180a(context);
        if (bArrM103180a != null) {
            return C25242a.m103174a(bArrM103180a, str, f95921a);
        }
        m103178a();
        return null;
    }

    /* renamed from: b */
    private static String m103181b() {
        return C25253l.m103239b("AES_KEY", "");
    }

    /* renamed from: a */
    public static void m103178a() {
        C25253l.m103235a("AES_KEY");
    }
}
