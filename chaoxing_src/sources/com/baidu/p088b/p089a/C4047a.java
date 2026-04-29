package com.baidu.p088b.p089a;

import java.util.Arrays;

/* renamed from: com.baidu.b.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4047a {

    /* renamed from: a */
    AbstractC4053g[] f8251a = {new C4054h(8, 0), new C4056j(0, 1), new C4056j(1, 1), new C4054h(7, 1)};

    /* renamed from: a */
    public byte[] m9066a(byte[] bArr) {
        C4052f c4052f = new C4052f();
        byte[] bArrM9094a = C4049c.m9094a(bArr, bArr.length + ((this.f8251a.length + 1) * C4052f.f8257a));
        C4049c.m9093a(bArrM9094a, c4052f.m9106a(), bArr.length);
        int i9 = 0;
        while (true) {
            AbstractC4053g[] abstractC4053gArr = this.f8251a;
            if (i9 >= abstractC4053gArr.length) {
                return Arrays.copyOf(c4052f.m9106a(), C4052f.f8257a);
            }
            AbstractC4053g abstractC4053g = abstractC4053gArr[i9];
            i9++;
            int length = bArr.length + (C4052f.f8257a * i9);
            c4052f.m9105a(abstractC4053g.mo9108a(bArrM9094a, 0, length), abstractC4053g.m9107a(), abstractC4053g.m9109b(), abstractC4053g.m9110c());
            C4049c.m9093a(bArrM9094a, c4052f.m9106a(), length);
        }
    }
}
