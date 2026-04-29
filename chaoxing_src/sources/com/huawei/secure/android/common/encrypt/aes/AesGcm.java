package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class AesGcm {

    /* renamed from: a */
    private static final String f105197a = "security:";

    /* renamed from: b */
    private static final String f105198b = "AES/GCM/NoPadding";

    /* renamed from: c */
    private static final String f105199c = "AES";

    /* renamed from: d */
    private static final String f105200d = "GCM";

    /* renamed from: e */
    private static final String f105201e = "";

    /* renamed from: f */
    private static final int f105202f = 16;

    /* renamed from: g */
    private static final int f105203g = 12;

    /* renamed from: h */
    private static final int f105204h = 2;

    /* renamed from: a */
    private static byte[] m112658a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "encrypt 5 content is null");
            return new byte[0];
        }
        if (bArr == null) {
            C27868b.m112717b(f105200d, "encrypt 5 key is null");
            return new byte[0];
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105200d, "encrypt 5 key error: 5 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105200d, "encrypt 5 iv is null");
            return new byte[0];
        }
        if (bArr2.length < 12) {
            C27868b.m112717b(f105200d, "encrypt 5 iv error: 5 iv length less than 16 bytes.");
            return new byte[0];
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 5 build version not higher than 19");
            return new byte[0];
        }
        try {
            return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105200d, "GCM encrypt data error" + e11.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: b */
    private static byte[] m112661b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr.length - 12);
        return bArr2;
    }

    public static String decrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "decrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105200d, "decrypt 1 key is null");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "decrypt 1 build version not higher than 19");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length >= 16) {
            return decrypt(str, bArrHexStr2ByteArray);
        }
        C27868b.m112717b(f105200d, "decrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strM112653c = AesCbc.m112653c(str);
            if ("".equals(strM112653c)) {
                return "";
            }
            int iIndexOf = strM112653c.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strM112653c.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strM112653c.substring(0, iIndexOf)));
            }
            C27868b.m112717b(f105200d, " gcm cipherText data missing colon");
        }
        return "";
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        byte[] bArrM112655d = AesCbc.m112655d(bArr);
        if (bArrM112655d.length == 0) {
            return new byte[0];
        }
        int iM112656a = m112656a(bArrM112655d);
        if (iM112656a < 0) {
            C27868b.m112717b(f105200d, " gcm cipherText data missing colon");
            return new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArrM112655d, iM112656a);
        int length = (bArrM112655d.length - bArrCopyOf.length) - 1;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArrM112655d, iM112656a + 1, bArr3, 0, length);
        return decrypt(bArr3, bArr2, bArrCopyOf);
    }

    public static String encrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "encrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105200d, "encrypt 1 key is null");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 1 build version not higher than 19");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length >= 16) {
            return encrypt(str, bArrHexStr2ByteArray);
        }
        C27868b.m112717b(f105200d, "encrypt key error: key length less than 16 bytes.");
        return "";
    }

    public static boolean isBuildVersionHigherThan19() {
        return true;
    }

    /* renamed from: c */
    private static byte[] m112662c(byte[] bArr) {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        return bArr2;
    }

    public static AlgorithmParameterSpec getGcmAlgorithmParams(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    private AesGcm() {
    }

    /* renamed from: b */
    private static String m112660b(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 24) {
            return str.substring(0, 24);
        }
        C27868b.m112717b(f105200d, "IV is invalid.");
        return "";
    }

    public static String decryptWithCryptHead(byte[] bArr, byte[] bArr2) {
        try {
            return new String(decryptWithCryptHeadReturnByte(bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C27868b.m112717b(f105200d, "UnsupportedEncodingException");
            return "";
        }
    }

    public static String decrypt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "decrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105200d, "decrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105200d, "decrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "decrypt 2 build version not higher than 19");
            return "";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance(f105198b);
            String strM112660b = m112660b(str);
            String strM112657a = m112657a(str);
            if (TextUtils.isEmpty(strM112660b)) {
                C27868b.m112717b(f105200d, "decrypt 2 iv is null");
                return "";
            }
            if (TextUtils.isEmpty(strM112657a)) {
                C27868b.m112717b(f105200d, "decrypt 2 encrypt content is null");
                return "";
            }
            cipher.init(2, secretKeySpec, getGcmAlgorithmParams(HexUtil.hexStr2ByteArray(strM112660b)));
            return new String(cipher.doFinal(HexUtil.hexStr2ByteArray(strM112657a)), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            C27868b.m112717b(f105200d, "GCM decrypt data exception: " + e.getMessage());
            return "";
        } catch (NullPointerException e12) {
            e = e12;
            C27868b.m112717b(f105200d, "GCM decrypt data exception: " + e.getMessage());
            return "";
        } catch (GeneralSecurityException e13) {
            e = e13;
            C27868b.m112717b(f105200d, "GCM decrypt data exception: " + e.getMessage());
            return "";
        }
    }

    public static String encrypt(String str, byte[] bArr) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "encrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105200d, "encrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105200d, "encrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 2 build version not higher than 19");
            return "";
        }
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        byte[] bArrM112658a = m112658a(str, bArr, bArrGenerateSecureRandom);
        if (bArrM112658a == null || bArrM112658a.length == 0) {
            return "";
        }
        return HexUtil.byteArray2HexStr(bArrGenerateSecureRandom) + HexUtil.byteArray2HexStr(bArrM112658a);
    }

    /* renamed from: a */
    private static byte[] m112659a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: a */
    private static String m112657a(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
    }

    public static String encrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "encrypt 3 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105200d, "encrypt 3 key is null");
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            C27868b.m112717b(f105200d, "encrypt 3 iv is null");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 3 build version not higher than 19");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16) {
            C27868b.m112717b(f105200d, "encrypt 3 key error: 3 key length less than 16 bytes.");
            return "";
        }
        if (bArrHexStr2ByteArray2.length < 12) {
            C27868b.m112717b(f105200d, "encrypt 3 iv error: 3 iv length less than 16 bytes.");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    /* renamed from: a */
    private static int m112656a(byte[] bArr) {
        return bArr[12] == 58 ? 12 : -1;
    }

    public static String decrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "decrypt 3 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105200d, "decrypt 3 key is null");
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            C27868b.m112717b(f105200d, "decrypt 3 iv is null");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "decrypt 3 build version not higher than 19");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16) {
            C27868b.m112717b(f105200d, "decrypt 3 key error: 3 key length less than 16 bytes.");
            return "";
        }
        if (bArrHexStr2ByteArray2.length < 12) {
            C27868b.m112717b(f105200d, "decrypt 3 iv error: 3 iv length less than 16 bytes.");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "encrypt 4 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105200d, "encrypt 4 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105200d, "encrypt 4 key error: 3 key length less than 16 bytes.");
            return "";
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105200d, "encrypt 4 iv is null");
            return "";
        }
        if (bArr2.length < 12) {
            C27868b.m112717b(f105200d, "encrypt 3 iv error: 3 iv length less than 16 bytes.");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 4 build version not higher than 19");
            return "";
        }
        return HexUtil.byteArray2HexStr(m112658a(str, bArr, bArr2));
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105200d, "decrypt 4 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105200d, "decrypt 4 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105200d, "decrypt 4 key error: 4 key length less than 16 bytes.");
            return "";
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105200d, "decrypt 4 iv is null");
            return "";
        }
        if (bArr2.length < 12) {
            C27868b.m112717b(f105200d, "decrypt 4 iv error: 4 iv length less than 16 bytes.");
            return "";
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "decrypt 4 build version not higher than 19");
            return "";
        }
        try {
            return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105200d, "GCM decrypt data exception: " + e11.getMessage());
            return "";
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null) {
            C27868b.m112717b(f105200d, "encrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            C27868b.m112717b(f105200d, "encrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105200d, "encrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105200d, "encrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            C27868b.m112717b(f105200d, "encrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 12) {
            C27868b.m112717b(f105200d, "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "encrypt 6 build version not higher than 19");
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f105198b);
            cipher.init(1, secretKeySpec, getGcmAlgorithmParams(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e11) {
            C27868b.m112717b(f105200d, "GCM encrypt data error" + e11.getMessage());
            return new byte[0];
        } catch (GeneralSecurityException e12) {
            C27868b.m112717b(f105200d, "GCM encrypt data error" + e12.getMessage());
            return new byte[0];
        }
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null) {
            C27868b.m112717b(f105200d, "decrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            C27868b.m112717b(f105200d, "decrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105200d, "decrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105200d, "decrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            C27868b.m112717b(f105200d, "decrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 12) {
            C27868b.m112717b(f105200d, "decrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        if (!isBuildVersionHigherThan19()) {
            C27868b.m112717b(f105200d, "decrypt 6 build version not higher than 19");
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f105198b);
            cipher.init(2, secretKeySpec, getGcmAlgorithmParams(bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e11) {
            C27868b.m112717b(f105200d, "GCM decrypt data exception: " + e11.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        return m112659a(bArrGenerateSecureRandom, encrypt(bArr, bArr2, bArrGenerateSecureRandom));
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(m112661b(bArr), bArr2, m112662c(bArr));
    }
}
