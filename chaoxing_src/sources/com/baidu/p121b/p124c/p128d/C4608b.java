package com.baidu.p121b.p124c.p128d;

import java.math.BigInteger;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;

/* renamed from: com.baidu.b.c.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4608b {

    /* renamed from: a */
    public static final SecureRandom f10118a = new SecureRandom();

    /* renamed from: a */
    public static int m12520a(BigInteger bigInteger) {
        return (bigInteger.bitLength() + 7) >> 3;
    }

    /* renamed from: a */
    private static BigInteger m12521a(byte[] bArr, BigInteger bigInteger) throws BadPaddingException {
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        if (bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        throw new BadPaddingException("Message is larger than modulus");
    }

    /* renamed from: a */
    private static byte[] m12522a(BigInteger bigInteger, int i11) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i11) {
            return byteArray;
        }
        if (length == i11 + 1 && byteArray[0] == 0) {
            byte[] bArr = new byte[i11];
            System.arraycopy(byteArray, 1, bArr, 0, i11);
            return bArr;
        }
        if (length >= i11) {
            return null;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(byteArray, 0, bArr2, i11 - length, length);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m12523a(byte[] bArr, int i11, int i12) {
        if (i11 == 0 && i12 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m12524a(byte[] bArr, InterfaceC4610d interfaceC4610d) throws BadPaddingException {
        return m12525a(bArr, interfaceC4610d.mo12532a(), interfaceC4610d.mo12533b());
    }

    /* renamed from: a */
    private static byte[] m12525a(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws BadPaddingException {
        return m12522a(m12521a(bArr, bigInteger).modPow(bigInteger2, bigInteger), m12520a(bigInteger));
    }
}
