package com.huawei.secure.android.common.encrypt.hash;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PBKDF2 {

    /* renamed from: a */
    private static final String f105222a = "PBKDF2";

    /* renamed from: b */
    private static final String f105223b = "PBKDF2WithHmacSHA1";

    /* renamed from: c */
    private static final String f105224c = "PBKDF2WithHmacSHA256";

    /* renamed from: d */
    private static final String f105225d = "";

    /* renamed from: e */
    private static final int f105226e = 8;

    /* renamed from: f */
    private static final int f105227f = 16;

    /* renamed from: g */
    private static final int f105228g = 32;

    /* renamed from: h */
    private static final int f105229h = 10000;

    /* renamed from: i */
    private static final int f105230i = 1000;

    /* renamed from: a */
    private static byte[] m112670a(char[] cArr, byte[] bArr, int i11, int i12, boolean z11) {
        try {
            return (z11 ? SecretKeyFactory.getInstance(f105224c) : SecretKeyFactory.getInstance(f105223b)).generateSecret(new PBEKeySpec(cArr, bArr, i11, i12)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e11) {
            C27868b.m112717b(f105222a, "pbkdf exception : " + e11.getMessage());
            return new byte[0];
        }
    }

    public static byte[] pbkdf2(char[] cArr, byte[] bArr, int i11, int i12) {
        return m112670a(cArr, bArr, i11, i12, false);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str) {
        return pbkdf2Encrypt(str, 10000);
    }

    public static String pbkdf2EncryptNew(String str) {
        return pbkdf2EncryptNew(str, 10000);
    }

    public static byte[] pbkdf2SHA256(char[] cArr, byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[0];
        if (Build.VERSION.SDK_INT >= 26) {
            return m112670a(cArr, bArr, i11, i12, true);
        }
        C27868b.m112717b(f105222a, "system version not high than 26");
        return bArr2;
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2) {
        return validatePassword(str, str2, 10000);
    }

    public static boolean validatePasswordNew(String str, String str2) {
        return validatePasswordNew(str, str2, 10000);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, int i11) {
        return pbkdf2Encrypt(str, EncryptUtil.generateSecureRandom(8), i11, 32);
    }

    public static String pbkdf2EncryptNew(String str, int i11) {
        return pbkdf2EncryptNew(str, EncryptUtil.generateSecureRandom(16), i11, 32);
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2, int i11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 16) {
            return false;
        }
        return m112669a(pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(str2.substring(0, 16)), i11, 256), HexUtil.hexStr2ByteArray(str2.substring(16)));
    }

    public static boolean validatePasswordNew(String str, String str2, int i11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 32) {
            return false;
        }
        String strSubstring = str2.substring(0, 32);
        return m112669a(Build.VERSION.SDK_INT < 26 ? pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i11, 256) : pbkdf2SHA256(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i11, 256), HexUtil.hexStr2ByteArray(str2.substring(32)));
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, byte[] bArr, int i11, int i12) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105222a, "pwd is null.");
            return "";
        }
        if (i11 < 1000) {
            C27868b.m112717b(f105222a, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 8) {
            C27868b.m112717b(f105222a, "salt parameter is null or length is not enough");
            return "";
        }
        if (i12 < 32) {
            C27868b.m112717b(f105222a, "cipherLen length is not enough");
            return "";
        }
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(pbkdf2(str.toCharArray(), bArr, i11, i12 * 8));
    }

    public static String pbkdf2EncryptNew(String str, byte[] bArr, int i11, int i12) {
        byte[] bArrPbkdf2SHA256;
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105222a, "pwd is null.");
            return "";
        }
        if (i11 < 1000) {
            C27868b.m112717b(f105222a, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 16) {
            C27868b.m112717b(f105222a, "salt parameter is null or length is not enough");
            return "";
        }
        if (i12 < 32) {
            C27868b.m112717b(f105222a, "cipherLen length is not enough");
            return "";
        }
        if (Build.VERSION.SDK_INT < 26) {
            C27868b.m112718c(f105222a, "sha 1");
            bArrPbkdf2SHA256 = pbkdf2(str.toCharArray(), bArr, i11, i12 * 8);
        } else {
            C27868b.m112718c(f105222a, "sha 256");
            bArrPbkdf2SHA256 = pbkdf2SHA256(str.toCharArray(), bArr, i11, i12 * 8);
        }
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(bArrPbkdf2SHA256);
    }

    /* renamed from: a */
    private static boolean m112669a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            int length = bArr.length ^ bArr2.length;
            for (int i11 = 0; i11 < bArr.length && i11 < bArr2.length; i11++) {
                length |= bArr[i11] ^ bArr2[i11];
            }
            if (length == 0) {
                return true;
            }
        }
        return false;
    }
}
