package com.baidu.p121b.p124c.p128d;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.baidu.b.c.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4607a {

    /* renamed from: a */
    private C4609c f10117a;

    /* renamed from: a */
    public static C4607a m12517a() throws NoSuchPaddingException {
        C4607a c4607a = new C4607a();
        C4609c c4609c = new C4609c();
        c4607a.f10117a = c4609c;
        c4609c.m12530a("PKCS1Padding");
        return c4607a;
    }

    /* renamed from: a */
    public void m12518a(int i11, InterfaceC4610d interfaceC4610d) throws InvalidKeyException {
        this.f10117a.m12529a(i11, interfaceC4610d, C4608b.f10118a);
    }

    private C4607a() {
    }

    /* renamed from: a */
    public final byte[] m12519a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f10117a.m12531a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }
}
