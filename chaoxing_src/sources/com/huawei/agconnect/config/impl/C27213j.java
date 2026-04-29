package com.huawei.agconnect.config.impl;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* renamed from: com.huawei.agconnect.config.impl.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27213j {
    /* renamed from: a */
    public static SecretKey m109342a(C27207d c27207d) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (c27207d == null || !c27207d.m109326a()) {
            throw new IllegalArgumentException("invalid data for generating the key.");
        }
        Log.d("AGC_Keys", "build aes key, iterationCount:" + c27207d.m109332g());
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(c27207d.m109331f()).generateSecret(new PBEKeySpec(Hex.encodeHexString(m109346a(Hex.decodeHexString(c27207d.m109327b()), Hex.decodeHexString(c27207d.m109328c()), Hex.decodeHexString(c27207d.m109329d()))).toCharArray(), Hex.decodeHexString(c27207d.m109330e()), c27207d.m109332g(), c27207d.m109333h() * 8));
        Log.d("AGC_Keys", "build aes key end");
        return new SecretKeySpec(secretKeyGenerateSecret.getEncoded(), C37811a.f139583c);
    }

    /* renamed from: a */
    public static byte[] m109343a(SecretKey secretKey, byte[] bArr) throws GeneralSecurityException {
        if (secretKey == null || bArr == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKey, new IvParameterSpec(bArrCopyOfRange));
        return cipher.doFinal(bArr, bArrCopyOfRange.length + 1, (bArr.length - bArrCopyOfRange.length) - 1);
    }

    /* renamed from: a */
    private static byte[] m109344a(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new NullPointerException("bytes must not be null.");
        }
        for (int i12 = 0; i12 < bArr.length; i12++) {
            if (i11 < 0) {
                bArr[i12] = (byte) (bArr[i12] << (-i11));
            } else {
                bArr[i12] = (byte) (bArr[i12] >> i11);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    private static byte[] m109345a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            throw new NullPointerException("left or right must not be null.");
        }
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("left and right must be the same length.");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m109346a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return m109345a(m109344a(m109345a(m109344a(bArr, -4), bArr2), 6), bArr3);
    }
}
