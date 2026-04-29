package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class AesCbc {

    /* renamed from: a */
    private static final String f105190a = "security:";

    /* renamed from: b */
    private static final String f105191b = "AES/CBC/PKCS5Padding";

    /* renamed from: c */
    private static final String f105192c = "AES";

    /* renamed from: d */
    private static final String f105193d = "CBC";

    /* renamed from: e */
    private static final String f105194e = "";

    /* renamed from: f */
    private static final int f105195f = 16;

    /* renamed from: g */
    private static final int f105196g = 16;

    /* renamed from: a */
    private static byte[] m112649a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "encrypt 5 content is null");
            return new byte[0];
        }
        if (bArr == null) {
            C27868b.m112717b(f105193d, "encrypt 5 key is null");
            return new byte[0];
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 5 key error: 5 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105193d, "encrypt 5 iv is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 5 iv error: 5 iv length less than 16 bytes.");
            return new byte[0];
        }
        try {
            return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105193d, " cbc encrypt data error" + e11.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: b */
    private static byte[] m112652b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 16, bArr2, 0, bArr.length - 16);
        return bArr2;
    }

    /* renamed from: c */
    private static byte[] m112654c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        return bArr2;
    }

    public static String decrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "decrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105193d, "decrypt 1 key is null");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length >= 16) {
            return decrypt(str, bArrHexStr2ByteArray);
        }
        C27868b.m112717b(f105193d, "decrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strM112653c = m112653c(str);
            if ("".equals(strM112653c)) {
                return "";
            }
            int iIndexOf = strM112653c.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strM112653c.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strM112653c.substring(0, iIndexOf)));
            }
            C27868b.m112717b(f105193d, " cbc cipherText data missing colon");
        }
        return "";
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        byte[] bArrM112655d = m112655d(bArr);
        if (bArrM112655d.length == 0) {
            return new byte[0];
        }
        int iM112646a = m112646a(bArrM112655d);
        if (iM112646a < 0) {
            C27868b.m112717b(f105193d, " cbc cipherText data missing colon");
            return new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArrM112655d, iM112646a);
        int length = (bArrM112655d.length - bArrCopyOf.length) - 1;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArrM112655d, iM112646a + 1, bArr3, 0, length);
        return decrypt(bArr3, bArr2, bArrCopyOf);
    }

    public static String encrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "encrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105193d, "encrypt 1 key is null");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length >= 16) {
            return encrypt(str, bArrHexStr2ByteArray);
        }
        C27868b.m112717b(f105193d, "encrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    /* renamed from: d */
    public static byte[] m112655d(byte[] bArr) {
        String str;
        try {
            str = new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105193d, "stripCryptHead: exception : " + e11.getMessage());
            str = "";
        }
        if (!str.startsWith(f105190a)) {
            return new byte[0];
        }
        if (bArr.length <= 9) {
            return new byte[0];
        }
        int length = bArr.length - 9;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 9, bArr2, 0, length);
        return bArr2;
    }

    private AesCbc() {
    }

    /* renamed from: b */
    private static String m112651b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
        } catch (Exception e11) {
            C27868b.m112717b(f105193d, "getIv exception : " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static String m112653c(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf(f105190a) == -1) ? "" : str.substring(9);
    }

    public static String decrypt(String str, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "decrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105193d, "decrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        String strM112651b = m112651b(str);
        String strM112647a = m112647a(str);
        if (TextUtils.isEmpty(strM112651b)) {
            C27868b.m112717b(f105193d, "decrypt 2 iv is null");
            return "";
        }
        if (TextUtils.isEmpty(strM112647a)) {
            C27868b.m112717b(f105193d, "decrypt 2 encrypt content is null");
            return "";
        }
        return decrypt(strM112647a, bArr, HexUtil.hexStr2ByteArray(strM112651b));
    }

    public static String decryptWithCryptHead(byte[] bArr, byte[] bArr2) {
        try {
            return new String(decryptWithCryptHeadReturnByte(bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C27868b.m112717b(f105193d, "decryptWithCryptHead UnsupportedEncodingException ");
            return "";
        }
    }

    public static String encrypt(String str, byte[] bArr) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "encrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105193d, "encrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
        byte[] bArrM112649a = m112649a(str, bArr, bArrGenerateSecureRandom);
        return (bArrM112649a == null || bArrM112649a.length == 0) ? "" : m112648a(HexUtil.byteArray2HexStr(bArrGenerateSecureRandom), HexUtil.byteArray2HexStr(bArrM112649a));
    }

    /* renamed from: a */
    private static String m112648a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return str2.substring(0, 6) + str.substring(0, 6) + str2.substring(6, 10) + str.substring(6, 16) + str2.substring(10, 16) + str.substring(16) + str2.substring(16);
            } catch (Exception e11) {
                C27868b.m112717b(f105193d, "mix exception: " + e11.getMessage());
            }
        }
        return "";
    }

    public static String encrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "encrypt 3 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105193d, "encrypt 3 key is null");
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            C27868b.m112717b(f105193d, "encrypt 3 iv is null");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 3 key error: 3 key length less than 16 bytes.");
            return "";
        }
        if (bArrHexStr2ByteArray2.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 3 iv error: 3 iv length less than 16 bytes.");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String decrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "decrypt 3 content is null");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105193d, "decrypt 3 key is null");
            return "";
        }
        if (TextUtils.isEmpty(str3)) {
            C27868b.m112717b(f105193d, "decrypt 3 iv is null");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 3 key error: 3 key length less than 16 bytes.");
            return "";
        }
        if (bArrHexStr2ByteArray2.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 3 iv error: 3 iv length less than 16 bytes.");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    /* renamed from: a */
    private static byte[] m112650a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: a */
    private static String m112647a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
        } catch (Exception e11) {
            C27868b.m112717b(f105193d, "get encryptword exception : " + e11.getMessage());
            return "";
        }
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "encrypt 4 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105193d, "encrypt 4 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 4 key error: 4 key length less than 16 bytes.");
            return "";
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105193d, "encrypt 4 iv is null");
            return "";
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 4 iv error: 4 iv length less than 16 bytes.");
            return "";
        }
        return HexUtil.byteArray2HexStr(m112649a(str, bArr, bArr2));
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105193d, "decrypt 4 content is null");
            return "";
        }
        if (bArr == null) {
            C27868b.m112717b(f105193d, "decrypt 4 key is null");
            return "";
        }
        if (bArr.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 4 key error: 4 key length less than 16 bytes.");
            return "";
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105193d, "decrypt 4 iv is null");
            return "";
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 4 iv error: 4 iv length less than 16 bytes.");
            return "";
        }
        try {
            return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105193d, " cbc decrypt data error" + e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    private static int m112646a(byte[] bArr) {
        return bArr[16] == 58 ? 16 : -1;
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null) {
            C27868b.m112717b(f105193d, "encrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            C27868b.m112717b(f105193d, "encrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105193d, "encrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            C27868b.m112717b(f105193d, "encrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            C27868b.m112717b(f105193d, "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance(f105191b);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e11) {
            C27868b.m112717b(f105193d, "NullPointerException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e12) {
            C27868b.m112717b(f105193d, "InvalidAlgorithmParameterException: " + e12.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e13) {
            C27868b.m112717b(f105193d, "InvalidKeyException: " + e13.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e14) {
            C27868b.m112717b(f105193d, "NoSuchAlgorithmException: " + e14.getMessage());
            return new byte[0];
        } catch (BadPaddingException e15) {
            C27868b.m112717b(f105193d, "BadPaddingException: " + e15.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e16) {
            C27868b.m112717b(f105193d, "IllegalBlockSizeException: " + e16.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e17) {
            C27868b.m112717b(f105193d, "NoSuchPaddingException: " + e17.getMessage());
            return new byte[0];
        }
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null) {
            C27868b.m112717b(f105193d, "decrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            C27868b.m112717b(f105193d, "decrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            C27868b.m112717b(f105193d, "decrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            C27868b.m112717b(f105193d, "decrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            C27868b.m112717b(f105193d, "decrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance(f105191b);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e11) {
            C27868b.m112717b(f105193d, "NullPointerException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e12) {
            C27868b.m112717b(f105193d, "InvalidAlgorithmParameterException: " + e12.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e13) {
            C27868b.m112717b(f105193d, "InvalidKeyException: " + e13.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e14) {
            C27868b.m112717b(f105193d, "NoSuchAlgorithmException: " + e14.getMessage());
            return new byte[0];
        } catch (BadPaddingException e15) {
            C27868b.m112717b(f105193d, "BadPaddingException: " + e15.getMessage());
            C27868b.m112717b(f105193d, "key is not right");
            return new byte[0];
        } catch (IllegalBlockSizeException e16) {
            C27868b.m112717b(f105193d, "IllegalBlockSizeException: " + e16.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e17) {
            C27868b.m112717b(f105193d, "NoSuchPaddingException: " + e17.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
        return m112650a(bArrGenerateSecureRandom, encrypt(bArr, bArr2, bArrGenerateSecureRandom));
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(m112652b(bArr), bArr2, m112654c(bArr));
    }
}
