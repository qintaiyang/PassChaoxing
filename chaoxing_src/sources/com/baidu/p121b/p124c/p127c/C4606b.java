package com.baidu.p121b.p124c.p127c;

import java.math.BigInteger;

/* renamed from: com.baidu.b.c.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4606b {

    /* renamed from: a */
    private static byte[] f10115a;

    /* renamed from: b */
    private static byte[] f10116b;

    /* renamed from: a */
    public static byte[] m12515a() {
        byte[] bArr = f10115a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C4605a.f10110a).modPow(new BigInteger(C4605a.f10111b), new BigInteger(C4605a.f10114e)).toByteArray();
        f10115a = byteArray;
        return byteArray;
    }

    /* renamed from: b */
    public static byte[] m12516b() {
        byte[] bArr = f10116b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(C4605a.f10112c).modPow(new BigInteger(C4605a.f10113d), new BigInteger(C4605a.f10114e)).toByteArray();
        f10116b = byteArray;
        return byteArray;
    }
}
