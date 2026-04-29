package com.baidu.p088b.p091c.p095d;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.baidu.b.c.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4081a {

    /* renamed from: a */
    private C4083c f8390a;

    /* renamed from: a */
    public static C4081a m9236a() throws NoSuchPaddingException {
        C4081a c4081a = new C4081a();
        C4083c c4083c = new C4083c();
        c4081a.f8390a = c4083c;
        c4083c.m9249a("PKCS1Padding");
        return c4081a;
    }

    /* renamed from: a */
    public void m9237a(int i9, InterfaceC4084d interfaceC4084d) throws InvalidKeyException {
        this.f8390a.m9248a(i9, interfaceC4084d, C4082b.f8391a);
    }

    private C4081a() {
    }

    /* renamed from: a */
    public final byte[] m9238a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f8390a.m9250a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }
}
