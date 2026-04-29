package com.fanzhou.util;

import android.util.Base64;
import com.chaoxing.mobile.chat.util.C10021j;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26111q {
    /* renamed from: b */
    public static String m106695b(String encryptedString, String encryptKey) {
        return m106696c(encryptedString, encryptKey, null);
    }

    /* renamed from: c */
    public static String m106696c(String encryptedString, String encryptKey, byte[] iv2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM106703j = m106703j(2, encryptedString.getBytes(), encryptKey, iv2);
        if (bArrM106703j != null) {
            return new String(bArrM106703j);
        }
        return null;
    }

    /* renamed from: d */
    public static String m106697d(String decryptString, String encryptKey) {
        return m106698e(decryptString, encryptKey, null);
    }

    /* renamed from: f */
    public static String m106699f(String encryptString, String encryptKey) {
        return m106700g(encryptString, encryptKey, null);
    }

    /* renamed from: g */
    public static String m106700g(String encryptString, String encryptKey, byte[] iv2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM106703j = m106703j(1, encryptString.getBytes(), encryptKey, iv2);
        if (bArrM106703j != null) {
            return Base64.encodeToString(bArrM106703j, 0);
        }
        return null;
    }

    /* renamed from: h */
    public static String m106701h(String encryptString, String encryptKey) {
        return m106702i(encryptString, encryptKey, null);
    }

    /* renamed from: i */
    public static String m106702i(String encryptString, String encryptKey, byte[] iv2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM106703j = m106703j(1, encryptString.getBytes(), encryptKey, iv2);
        if (bArrM106703j != null) {
            return new String(bArrM106703j);
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m106694a(InputStream fis) throws Exception {
        int i11;
        byte[] bArr = new byte[524288];
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        long jAvailable = fis.available();
        if (jAvailable > 1048576) {
            fis.read(bArr);
            messageDigest.update(bArr);
            fis.skip(jAvailable - 1048576);
            fis.read(bArr);
            messageDigest.update(bArr);
        } else {
            do {
                i11 = fis.read(bArr);
                if (i11 > 0) {
                    messageDigest.update(bArr, 0, i11);
                }
            } while (i11 != -1);
        }
        messageDigest.update(Long.toHexString(jAvailable).getBytes());
        fis.close();
        return messageDigest.digest();
    }

    /* renamed from: j */
    public static byte[] m106703j(int mode, byte[] encryptData, String encryptKey, byte[] iv2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (iv2 == null) {
            iv2 = new byte[]{1, 2, 3, 4, 5, 6, 7, 8};
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(encryptKey.getBytes(), C10021j.f33519d);
        try {
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(mode, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(encryptData);
        } catch (InvalidAlgorithmParameterException e11) {
            e11.printStackTrace();
            return null;
        } catch (InvalidKeyException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e13) {
            e13.printStackTrace();
            return null;
        } catch (BadPaddingException e14) {
            e14.printStackTrace();
            return null;
        } catch (IllegalBlockSizeException e15) {
            e15.printStackTrace();
            return null;
        } catch (NoSuchPaddingException e16) {
            e16.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public static String m106704k(File file) throws Exception {
        String str = "";
        if (file != null && file.exists() && file.isFile()) {
            for (byte b11 : m106694a(new FileInputStream(file))) {
                str = str + Integer.toString((b11 & 255) + 256, 16).substring(1);
            }
        }
        return str;
    }

    /* renamed from: e */
    public static String m106698e(String decryptString, String encryptKey, byte[] iv2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM106703j = m106703j(2, Base64.decode(decryptString.getBytes(), 0), encryptKey, iv2);
        if (bArrM106703j != null) {
            return new String(bArrM106703j);
        }
        return null;
    }
}
