package com.baidu.p121b.p124c.p125a;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.p121b.p124c.p127c.C4606b;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* renamed from: com.baidu.b.c.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4599g {

    /* renamed from: a */
    private static volatile byte[] f10105a;

    /* renamed from: a */
    public static byte[] m12494a() throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (f10105a == null) {
            synchronized (C4599g.class) {
                try {
                    if (f10105a == null) {
                        byte[] bArr = new byte[16];
                        System.arraycopy(C4606b.m12516b(), 0, bArr, 0, 16);
                        C4595c c4595c = new C4595c();
                        c4595c.m12479a(2, bArr, bArr);
                        f10105a = c4595c.m12480a(new byte[]{InterfaceC3877j.a.f7795D, -100, -115, 26, 39, ISO7816.INS_GET_CHALLENGE, 14, 14, -31, ISO7816.INS_WRITE_RECORD, InterfaceC3877j.a.f7810R, 1, 25, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -99, -107, -54, 51, 46, 14, 68, InterfaceC3877j.a.f7799G, -19, 28, 66, 19, -113, 5, 25, -11, -123, 50});
                    }
                } finally {
                }
            }
        }
        return f10105a;
    }
}
