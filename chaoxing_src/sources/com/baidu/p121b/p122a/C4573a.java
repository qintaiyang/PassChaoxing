package com.baidu.p121b.p122a;

import java.util.Arrays;

/* renamed from: com.baidu.b.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4573a {

    /* renamed from: a */
    AbstractC4579g[] f9978a = {new C4580h(8, 0), new C4582j(0, 1), new C4582j(1, 1), new C4580h(7, 1)};

    /* renamed from: a */
    public byte[] m12347a(byte[] bArr) {
        C4578f c4578f = new C4578f();
        byte[] bArrM12375a = C4575c.m12375a(bArr, bArr.length + ((this.f9978a.length + 1) * C4578f.f9984a));
        C4575c.m12374a(bArrM12375a, c4578f.m12387a(), bArr.length);
        int i11 = 0;
        while (true) {
            AbstractC4579g[] abstractC4579gArr = this.f9978a;
            if (i11 >= abstractC4579gArr.length) {
                return Arrays.copyOf(c4578f.m12387a(), C4578f.f9984a);
            }
            AbstractC4579g abstractC4579g = abstractC4579gArr[i11];
            i11++;
            int length = bArr.length + (C4578f.f9984a * i11);
            c4578f.m12386a(abstractC4579g.mo12389a(bArrM12375a, 0, length), abstractC4579g.m12388a(), abstractC4579g.m12390b(), abstractC4579g.m12391c());
            C4575c.m12374a(bArrM12375a, c4578f.m12387a(), length);
        }
    }
}
