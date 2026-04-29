package com.umeng.analytics.pro;

import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.dm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30824dm extends C30812da {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.dm$a */
    public static class a implements InterfaceC30820di {
        @Override // com.umeng.analytics.pro.InterfaceC30820di
        /* renamed from: a */
        public AbstractC30818dg mo125561a(AbstractC30832du abstractC30832du) {
            return new C30824dm(abstractC30832du);
        }
    }

    /* renamed from: a */
    public void m125601a(BitSet bitSet, int i11) throws C30798cn {
        for (byte b11 : m125600b(bitSet, i11)) {
            mo125519a(b11);
        }
    }

    /* renamed from: b */
    public BitSet m125602b(int i11) throws C30798cn {
        int iCeil = (int) Math.ceil(i11 / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i12 = 0; i12 < iCeil; i12++) {
            bArr[i12] = mo125555u();
        }
        return m125599a(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC30818dg
    /* renamed from: D */
    public Class<? extends InterfaceC30826do> mo125593D() {
        return AbstractC30829dr.class;
    }

    public C30824dm(AbstractC30832du abstractC30832du) {
        super(abstractC30832du);
    }

    /* renamed from: a */
    public static BitSet m125599a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i11 = 0; i11 < bArr.length * 8; i11++) {
            if ((bArr[(bArr.length - (i11 / 8)) - 1] & (1 << (i11 % 8))) > 0) {
                bitSet.set(i11);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m125600b(BitSet bitSet, int i11) {
        int iCeil = (int) Math.ceil(i11 / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i12 = 0; i12 < bitSet.length(); i12++) {
            if (bitSet.get(i12)) {
                int i13 = (iCeil - (i12 / 8)) - 1;
                bArr[i13] = (byte) ((1 << (i12 % 8)) | bArr[i13]);
            }
        }
        return bArr;
    }
}
