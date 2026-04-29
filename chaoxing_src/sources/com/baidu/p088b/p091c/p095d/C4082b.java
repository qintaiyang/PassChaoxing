package com.baidu.p088b.p091c.p095d;

import java.math.BigInteger;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;

/* renamed from: com.baidu.b.c.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4082b {

    /* renamed from: a */
    public static final SecureRandom f8391a = new SecureRandom();

    /* renamed from: a */
    public static int m9239a(BigInteger bigInteger) {
        return (bigInteger.bitLength() + 7) >> 3;
    }

    /* renamed from: a */
    private static BigInteger m9240a(byte[] bArr, BigInteger bigInteger) throws BadPaddingException {
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        if (bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        throw new BadPaddingException("Message is larger than modulus");
    }

    /* renamed from: a */
    private static byte[] m9241a(BigInteger bigInteger, int i9) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i9) {
            return byteArray;
        }
        if (length == i9 + 1 && byteArray[0] == 0) {
            byte[] bArr = new byte[i9];
            System.arraycopy(byteArray, 1, bArr, 0, i9);
            return bArr;
        }
        if (length >= i9) {
            return null;
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(byteArray, 0, bArr2, i9 - length, length);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m9242a(byte[] bArr, int i9, int i10) {
        if (i9 == 0 && i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m9243a(byte[] bArr, InterfaceC4084d interfaceC4084d) throws BadPaddingException {
        return m9244a(bArr, interfaceC4084d.mo9251a(), interfaceC4084d.mo9252b());
    }

    /* renamed from: a */
    private static byte[] m9244a(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws BadPaddingException {
        return m9241a(m9240a(bArr, bigInteger).modPow(bigInteger2, bigInteger), m9239a(bigInteger));
    }
}
