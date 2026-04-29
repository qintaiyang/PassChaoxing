package com.hyphenate.chat.adapter;

import android.util.Base64;
import com.hyphenate.util.EMLog;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAREncryptUtils {
    public static final String TAG = "EMAREncryptUtils";
    private Cipher gcmEncryptCipher;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum B64_ENCODE_FLAG {
        ONESDK_B64_DEFAULT,
        ONESDK_B64_NO_WRAP
    }

    public static byte[] b64Decode(String str) {
        return Base64.decode(str, 0);
    }

    public static String b64Encode(byte[] bArr, int i11) {
        return Base64.encodeToString(bArr, 0, bArr.length, i11 == B64_ENCODE_FLAG.ONESDK_B64_NO_WRAP.ordinal() ? 2 : 0);
    }

    public static String messageDigest(int i11, byte[] bArr) {
        MessageDigest messageDigest;
        try {
            messageDigest = i11 == 1 ? MessageDigest.getInstance("SHA-256") : MessageDigest.getInstance("MD5");
        } catch (Exception e11) {
            e11.printStackTrace();
            messageDigest = null;
        }
        byte[] bArrDigest = messageDigest != null ? messageDigest.digest(bArr) : null;
        StringBuffer stringBuffer = new StringBuffer();
        if (bArrDigest != null) {
            for (byte b11 : bArrDigest) {
                int i12 = b11 & 255;
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
        }
        return stringBuffer.toString();
    }

    public static byte[] b64Decode(String str, int i11) {
        return Base64.decode(str, i11 == B64_ENCODE_FLAG.ONESDK_B64_NO_WRAP.ordinal() ? 2 : 0);
    }

    public static byte[] encryptByRSAPublicKey(String str, byte[] bArr, AtomicBoolean atomicBoolean) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("\n", "").getBytes(), 2)));
            EMLog.m113210d(TAG, "publicKey.getFormat:" + publicKeyGeneratePublic.getFormat());
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            atomicBoolean.set(true);
            return bArrDoFinal;
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113210d(TAG, Arrays.toString(e11.getStackTrace()));
            return null;
        }
    }

    public static byte[] generateAESKey(int i11) throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c);
            keyGenerator.init(i11 * 8);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static byte[] generateAESKey256() throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(C37811a.f139583c);
            keyGenerator.init(256);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public String aesGcmEncrypt(String str, int i11) throws BadPaddingException, IllegalBlockSizeException, UnsupportedEncodingException {
        try {
            byte[] bArrDoFinal = this.gcmEncryptCipher.doFinal(str.getBytes("UTF-8"));
            byte[] iv2 = this.gcmEncryptCipher.getIV();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iv2.length + 1 + bArrDoFinal.length);
            byteBufferAllocate.put((byte) iv2.length);
            byteBufferAllocate.put(iv2);
            byteBufferAllocate.put(bArrDoFinal);
            return b64Encode(byteBufferAllocate.array(), i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113210d(TAG, Arrays.toString(e11.getStackTrace()));
            return null;
        }
    }

    public void initAESgcm(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C37811a.f139583c);
            byte[] bArr2 = new byte[12];
            new SecureRandom().nextBytes(bArr2);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            this.gcmEncryptCipher = cipher;
            cipher.init(1, secretKeySpec, gCMParameterSpec);
            EMLog.m113210d("encrypt", "init for AES gcm");
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113210d(TAG, Arrays.toString(e11.getStackTrace()));
        }
    }

    public String aesGcmDecrypt(String str, byte[] bArr, int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(b64Decode(str, i11));
            byte[] bArr2 = new byte[byteBufferWrap.get()];
            byteBufferWrap.get(bArr2);
            byte[] bArr3 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr3);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bArr, C37811a.f139583c), gCMParameterSpec);
            return new String(cipher.doFinal(bArr3));
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113210d(TAG, Arrays.toString(e11.getStackTrace()));
            return null;
        }
    }
}
