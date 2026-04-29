package com.huawei.secure.android.common.encrypt.utils;

import android.os.Build;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;
import p775n3.C37860b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EncryptUtil {

    /* renamed from: a */
    private static final String f105278a = "EncryptUtil";

    /* renamed from: b */
    private static final String f105279b = "RSA";

    /* renamed from: c */
    private static boolean f105280c = true;

    /* renamed from: d */
    private static boolean f105281d = true;

    /* renamed from: a */
    private static SecureRandom m112698a() {
        C27868b.m112715a(f105278a, "generateSecureRandomNew ");
        try {
        } catch (NoSuchAlgorithmException unused) {
            C27868b.m112717b(f105278a, "getSecureRandomBytes: NoSuchAlgorithmException");
        }
        SecureRandom instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : null;
        if (instanceStrong == null) {
            try {
                instanceStrong = SecureRandom.getInstance("SHA1PRNG");
            } catch (NoSuchAlgorithmException unused2) {
                C27868b.m112717b(f105278a, "NoSuchAlgorithmException");
                return instanceStrong;
            } catch (Throwable th2) {
                if (f105281d) {
                    C27868b.m112717b(f105278a, "exception : " + th2.getMessage() + " , you should implementation bcprov-jdk15on library");
                    f105281d = false;
                }
                return instanceStrong;
            }
        }
        AESEngine aESEngine = new AESEngine();
        byte[] bArr = new byte[32];
        instanceStrong.nextBytes(bArr);
        return new SP800SecureRandomBuilder(instanceStrong, true).setEntropyBitsRequired(C37860b.f139807b).buildCTR(aESEngine, 256, bArr, false);
    }

    public static SecureRandom genSecureRandom() {
        if (f105280c) {
            return m112698a();
        }
        try {
            return Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException unused) {
            C27868b.m112717b(f105278a, "genSecureRandom: NoSuchAlgorithmException");
            return null;
        }
    }

    public static byte[] generateSecureRandom(int i11) throws NoSuchAlgorithmException {
        if (f105280c) {
            return m112699a(i11);
        }
        byte[] bArr = new byte[i11];
        try {
        } catch (NoSuchAlgorithmException unused) {
            C27868b.m112717b(f105278a, "getSecureRandomBytes: NoSuchAlgorithmException");
        }
        SecureRandom instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : null;
        if (instanceStrong == null) {
            try {
                instanceStrong = SecureRandom.getInstance("SHA1PRNG");
            } catch (NoSuchAlgorithmException unused2) {
                C27868b.m112717b(f105278a, "getSecureRandomBytes getInstance: NoSuchAlgorithmException");
                return new byte[0];
            } catch (Exception e11) {
                C27868b.m112717b(f105278a, "getSecureRandomBytes getInstance: exception : " + e11.getMessage());
                return new byte[0];
            }
        }
        instanceStrong.nextBytes(bArr);
        return bArr;
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105278a, "load Key Exception:" + e11.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            C27868b.m112717b(f105278a, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e12) {
            C27868b.m112717b(f105278a, "base64 decode Exception" + e12.getMessage());
            return null;
        }
    }

    public static RSAPublicKey getPublicKey(String str) {
        try {
            try {
                return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105278a, "load Key Exception:" + e11.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            C27868b.m112717b(f105278a, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e12) {
            C27868b.m112717b(f105278a, "base64 decode Exception" + e12.getMessage());
            return null;
        }
    }

    public static boolean isBouncycastleFlag() {
        return f105280c;
    }

    public static void setBouncycastleFlag(boolean z11) {
        C27868b.m112718c(f105278a, "setBouncycastleFlag: " + z11);
        f105280c = z11;
    }

    public static String generateSecureRandomStr(int i11) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(i11));
    }

    /* renamed from: a */
    private static byte[] m112699a(int i11) {
        SecureRandom secureRandomM112698a = m112698a();
        if (secureRandomM112698a == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[i11];
        secureRandomM112698a.nextBytes(bArr);
        return bArr;
    }
}
