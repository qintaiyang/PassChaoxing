package com.baidu.p088b.p091c.p092a;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.p088b.p091c.p094c.C4080b;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* renamed from: com.baidu.b.c.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4073g {

    /* renamed from: a */
    private static volatile byte[] f8378a;

    /* renamed from: a */
    public static byte[] m9213a() throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (f8378a == null) {
            synchronized (C4073g.class) {
                try {
                    if (f8378a == null) {
                        byte[] bArr = new byte[16];
                        System.arraycopy(C4080b.m9235b(), 0, bArr, 0, 16);
                        C4069c c4069c = new C4069c();
                        c4069c.m9198a(2, bArr, bArr);
                        f8378a = c4069c.m9199a(new byte[]{InterfaceC3351j.a.f6068D, -100, -115, 26, 39, -124, 14, 14, -31, -46, InterfaceC3351j.a.f6083R, 1, 25, -127, -99, -107, -54, 51, 46, 14, InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6072G, -19, 28, 66, 19, -113, 5, 25, -11, -123, 50});
                    }
                } finally {
                }
            }
        }
        return f8378a;
    }
}
