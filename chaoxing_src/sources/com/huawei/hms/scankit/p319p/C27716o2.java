package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27716o2 extends AbstractC27741q7 {

    /* renamed from: j */
    public static final int[] f104542j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: i */
    private String f104544i = "";

    /* renamed from: h */
    private final int[] f104543h = new int[4];

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111644a(int i11, int i12, C27742r c27742r) {
        return c27742r.m111914a(i12, (i12 - i11) + i12, false, false);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public int mo111641a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a {
        int[] iArr2 = this.f104543h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM111924e = c27742r.m111924e();
        int i11 = iArr[1];
        int i12 = 0;
        for (int i13 = 0; i13 < 6 && i11 < iM111924e; i13++) {
            int iM111895a = AbstractC27741q7.m111895a(c27742r, iArr2, i11, AbstractC27741q7.f104621g);
            sb2.append((char) ((iM111895a % 10) + 48));
            for (int i14 : iArr2) {
                i11 += i14;
            }
            if (iM111895a >= 10) {
                i12 |= 1 << (5 - i13);
            }
        }
        m111774a(sb2, i12);
        this.f104544i = sb2.substring(0, 1);
        int i15 = AbstractC27741q7.m111899a(c27742r, i11, true, AbstractC27741q7.f104618d)[1];
        for (int i16 = 0; i16 < 6 && i15 < iM111924e; i16++) {
            sb2.append((char) (AbstractC27741q7.m111895a(c27742r, iArr2, i15, AbstractC27741q7.f104620f) + 48));
            for (int i17 : iArr2) {
                i15 += i17;
            }
        }
        if (m111775a(sb2)) {
            return i15;
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public BarcodeFormat mo111642a() {
        return BarcodeFormat.EAN_13;
    }

    /* renamed from: a */
    private static void m111774a(StringBuilder sb2, int i11) throws C27573a {
        for (int i12 = 0; i12 < 10; i12++) {
            if (i11 == f104542j[i12]) {
                sb2.insert(0, (char) (i12 + 48));
                return;
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static boolean m111775a(StringBuilder sb2) {
        int iCharAt = sb2.charAt(sb2.length() - 1) - '0';
        int iCharAt2 = 0;
        for (int i11 = 0; i11 < sb2.length() - 1; i11++) {
            iCharAt2 += i11 % 2 == 0 ? sb2.charAt(i11) - '0' : (sb2.charAt(i11) - '0') * 3;
        }
        return (iCharAt2 + iCharAt) % 10 == 0;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111645a(int[] iArr, int[] iArr2) throws C27573a {
        int i11 = iArr2[1] - iArr2[0];
        int i12 = iArr[1];
        int i13 = iArr[0];
        int iRound = (int) Math.round((r1 - i13) / ((i11 + (i12 - i13)) / 6.0d));
        return this.f104544i.equals("0") ? ((double) Math.abs(iRound + (-95))) <= 18.05d || ((double) Math.abs(iRound + (-113))) <= 21.47d : ((double) Math.abs(iRound + (-95))) <= 18.05d;
    }
}
