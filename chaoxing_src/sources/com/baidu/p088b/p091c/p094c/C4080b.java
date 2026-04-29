package com.baidu.p088b.p091c.p094c;

import java.math.BigInteger;

/* renamed from: com.baidu.b.c.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4080b {

    /* renamed from: a */
    private static byte[] f8388a;

    /* renamed from: b */
    private static byte[] f8389b;

    /* renamed from: a */
    public static byte[] m9234a() {
        byte[] bArr = f8388a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C4079a.f8383a).modPow(new BigInteger(C4079a.f8384b), new BigInteger(C4079a.f8387e)).toByteArray();
        f8388a = byteArray;
        return byteArray;
    }

    /* renamed from: b */
    public static byte[] m9235b() {
        byte[] bArr = f8389b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C4079a.f8385c).modPow(new BigInteger(C4079a.f8386d), new BigInteger(C4079a.f8387e)).toByteArray();
        f8389b = byteArray;
        return byteArray;
    }
}
