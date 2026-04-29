package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27691l7 extends AbstractC27741q7 {

    /* renamed from: h */
    private final AbstractC27741q7 f104425h = new C27716o2();

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111644a(int i11, int i12, C27742r c27742r) {
        return c27742r.m111914a(i12, (i12 - i11) + i12, false, false);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public C27758s6 mo111643a(int i11, C27742r c27742r, int[] iArr, Map<EnumC27685l1, ?> map) throws C27573a {
        return m111640a(this.f104425h.mo111643a(i11, c27742r, iArr, map));
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7, com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        return m111640a(this.f104425h.mo111091a(i11, c27742r, map));
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5, com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        return m111640a(this.f104425h.mo111040a(c27723p, map));
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public BarcodeFormat mo111642a() {
        return BarcodeFormat.UPC_A;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public int mo111641a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a {
        return this.f104425h.mo111641a(c27742r, iArr, sb2);
    }

    /* renamed from: a */
    private static C27758s6 m111640a(C27758s6 c27758s6) throws C27573a {
        String strM112045k = c27758s6.m112045k();
        if (strM112045k.charAt(0) == '0') {
            return new C27758s6(strM112045k.substring(1), null, c27758s6.m112044j(), BarcodeFormat.UPC_A);
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111645a(int[] iArr, int[] iArr2) throws C27573a {
        int i11 = iArr2[1];
        int i12 = i11 - iArr2[0];
        int i13 = iArr[1];
        int i14 = iArr[0];
        return Math.abs(((int) Math.round(((double) (i11 - i14)) / (((double) (i12 + (i13 - i14))) / 6.0d))) + (-113)) <= 5;
    }
}
