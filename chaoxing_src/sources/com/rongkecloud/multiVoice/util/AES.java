package com.rongkecloud.multiVoice.util;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class AES {
    public static final int CBC_MODE = 1;
    private static final String CBC_TRANSFORMATION = "AES/CBC/PKCS5Padding";
    public static final int ECB_MODE = 0;
    private static final String ECB_TRANSFORMATION = "AES/ECB/PKCS5Padding";
    private static AES aes;
    private Cipher m_decryptCipher;
    private Cipher m_encryptCipher;
    private byte[] m_iv = new byte[16];
    private byte[] m_secretKey;
    private String m_transformation;

    public static byte[] fromHexString(String str) {
        if (str == null || str.length() % 2 != 0) {
            return new byte[0];
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            int iChar2int = char2int(str.charAt(i12));
            int iChar2int2 = char2int(str.charAt(i12 + 1));
            if (iChar2int == -1 || iChar2int2 == -1) {
                return null;
            }
            bArr[i11] = (byte) ((iChar2int * 16) + iChar2int2);
        }
        return bArr;
    }

    private static int char2int(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'A' && c11 <= 'F') {
            return c11 - '7';
        }
        if (c11 < 'a' || c11 > 'f') {
            return -1;
        }
        return c11 - 'W';
    }

    public static AES getInstance(byte[] bArr, byte[] bArr2, int i11) {
        if (aes == null) {
            try {
                aes = new AES(bArr, bArr2, i11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return aes;
    }

    public static String toHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if ((bArr[i11] & 255) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toString(bArr[i11] & 255, 16));
        }
        return stringBuffer.toString();
    }

    public byte[] decrypt(byte[] bArr) throws Exception {
        return this.m_decryptCipher.doFinal(bArr);
    }

    public byte[] encrypt(byte[] bArr) throws Exception {
        return this.m_encryptCipher.doFinal(bArr);
    }

    public String getMode() {
        return this.m_transformation;
    }

    private AES(byte[] bArr, byte[] bArr2, int i11) throws Exception {
        this.m_transformation = null;
        byte[] bArr3 = new byte[16];
        this.m_secretKey = bArr3;
        this.m_encryptCipher = null;
        this.m_decryptCipher = null;
        if (i11 == 0) {
            if (bArr != null && bArr.length == 16) {
                System.arraycopy(bArr, 0, bArr3, 0, 16);
                this.m_transformation = "AES/ECB/PKCS5Padding";
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.m_secretKey, C37811a.f139583c);
                this.m_encryptCipher = Cipher.getInstance(this.m_transformation);
                this.m_decryptCipher = Cipher.getInstance(this.m_transformation);
                this.m_encryptCipher.init(1, secretKeySpec);
                this.m_decryptCipher.init(2, secretKeySpec);
                return;
            }
            throw new RuntimeException("Secret key must be 16 bytes");
        }
        if (i11 == 1) {
            if (bArr != null && bArr.length == 16) {
                if (bArr2 != null && bArr2.length == 16) {
                    System.arraycopy(bArr, 0, bArr3, 0, 16);
                    System.arraycopy(bArr2, 0, this.m_iv, 0, 16);
                    this.m_transformation = CBC_TRANSFORMATION;
                    SecretKeySpec secretKeySpec2 = new SecretKeySpec(this.m_secretKey, C37811a.f139583c);
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(this.m_iv);
                    this.m_encryptCipher = Cipher.getInstance(this.m_transformation);
                    this.m_decryptCipher = Cipher.getInstance(this.m_transformation);
                    this.m_encryptCipher.init(1, secretKeySpec2, ivParameterSpec);
                    this.m_decryptCipher.init(2, secretKeySpec2, ivParameterSpec);
                    return;
                }
                throw new RuntimeException("IV must be 16 bytes");
            }
            throw new RuntimeException("Secret key must be 16 bytes");
        }
        throw new RuntimeException("Unknown Mode:" + i11);
    }
}
