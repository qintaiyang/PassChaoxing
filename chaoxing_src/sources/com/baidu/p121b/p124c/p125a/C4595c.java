package com.baidu.p121b.p124c.p125a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* renamed from: com.baidu.b.c.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4595c {

    /* renamed from: a */
    public static final SecureRandom f10087a = new SecureRandom();

    /* renamed from: b */
    private C4597e f10088b;

    /* renamed from: a */
    public void m12479a(int i11, byte[] bArr, byte[] bArr2) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f10088b.m12490a(i11, bArr, bArr2, f10087a);
    }

    /* renamed from: a */
    public final byte[] m12480a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f10088b.m12491a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }

    public C4595c() {
        this.f10088b = null;
        this.f10088b = new C4597e(new C4594b(), 16);
    }

    /* renamed from: a */
    public static byte[] m12478a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        C4595c c4595c = new C4595c();
        c4595c.m12479a(2, bArr, bArr2);
        return c4595c.m12480a(bArr3);
    }
}
