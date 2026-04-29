package com.baidu.p088b.p091c.p092a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* renamed from: com.baidu.b.c.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4069c {

    /* renamed from: a */
    public static final SecureRandom f8360a = new SecureRandom();

    /* renamed from: b */
    private C4071e f8361b;

    /* renamed from: a */
    public void m9198a(int i9, byte[] bArr, byte[] bArr2) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f8361b.m9209a(i9, bArr, bArr2, f8360a);
    }

    /* renamed from: a */
    public final byte[] m9199a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f8361b.m9210a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }

    public C4069c() {
        this.f8361b = null;
        this.f8361b = new C4071e(new C4068b(), 16);
    }

    /* renamed from: a */
    public static byte[] m9197a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        C4069c c4069c = new C4069c();
        c4069c.m9198a(2, bArr, bArr2);
        return c4069c.m9199a(bArr3);
    }
}
