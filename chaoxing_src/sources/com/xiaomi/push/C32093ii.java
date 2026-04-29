package com.xiaomi.push;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ii */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32093ii extends AbstractC32095ik {

    /* renamed from: a */
    private int f123784a;

    /* renamed from: a */
    private C32076hs f123785a;

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public int mo130543a(byte[] bArr, int i11, int i12) {
        byte[] bArrM130467a = this.f123785a.m130467a();
        if (i12 > this.f123785a.m130466a() - this.f123784a) {
            i12 = this.f123785a.m130466a() - this.f123784a;
        }
        if (i12 > 0) {
            System.arraycopy(bArrM130467a, this.f123784a, bArr, i11, i12);
            this.f123784a += i12;
        }
        return i12;
    }

    public C32093ii(int i11) {
        this.f123785a = new C32076hs(i11);
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public void mo130544a(byte[] bArr, int i11, int i12) throws IOException {
        this.f123785a.write(bArr, i11, i12);
    }

    /* renamed from: a */
    public int m130545a() {
        return this.f123785a.size();
    }
}
