package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C30812da;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.dj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30821dj {

    /* renamed from: a */
    private static int f118277a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m125596a(int i11) {
        f118277a = i11;
    }

    /* renamed from: a */
    public static void m125597a(AbstractC30818dg abstractC30818dg, byte b11) throws C30798cn {
        m125598a(abstractC30818dg, b11, f118277a);
    }

    /* renamed from: a */
    public static void m125598a(AbstractC30818dg abstractC30818dg, byte b11, int i11) throws C30798cn {
        if (i11 > 0) {
            int i12 = 0;
            switch (b11) {
                case 2:
                    abstractC30818dg.mo125554t();
                    return;
                case 3:
                    abstractC30818dg.mo125555u();
                    return;
                case 4:
                    abstractC30818dg.mo125559y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    abstractC30818dg.mo125556v();
                    return;
                case 8:
                    abstractC30818dg.mo125557w();
                    return;
                case 10:
                    abstractC30818dg.mo125558x();
                    return;
                case 11:
                    abstractC30818dg.mo125517A();
                    return;
                case 12:
                    abstractC30818dg.mo125544j();
                    while (true) {
                        byte b12 = abstractC30818dg.mo125546l().f118254b;
                        if (b12 == 0) {
                            abstractC30818dg.mo125545k();
                            return;
                        } else {
                            m125598a(abstractC30818dg, b12, i11 - 1);
                            abstractC30818dg.mo125547m();
                        }
                    }
                case 13:
                    C30815dd c30815ddMo125548n = abstractC30818dg.mo125548n();
                    while (i12 < c30815ddMo125548n.f118260c) {
                        int i13 = i11 - 1;
                        m125598a(abstractC30818dg, c30815ddMo125548n.f118258a, i13);
                        m125598a(abstractC30818dg, c30815ddMo125548n.f118259b, i13);
                        i12++;
                    }
                    abstractC30818dg.mo125549o();
                    return;
                case 14:
                    C30822dk c30822dkMo125552r = abstractC30818dg.mo125552r();
                    while (i12 < c30822dkMo125552r.f118279b) {
                        m125598a(abstractC30818dg, c30822dkMo125552r.f118278a, i11 - 1);
                        i12++;
                    }
                    abstractC30818dg.mo125553s();
                    return;
                case 15:
                    C30814dc c30814dcMo125550p = abstractC30818dg.mo125550p();
                    while (i12 < c30814dcMo125550p.f118257b) {
                        m125598a(abstractC30818dg, c30814dcMo125550p.f118256a, i11 - 1);
                        i12++;
                    }
                    abstractC30818dg.mo125551q();
                    return;
            }
        } else {
            throw new C30798cn("Maximum skip depth exceeded");
        }
    }

    /* renamed from: a */
    public static InterfaceC30820di m125595a(byte[] bArr, InterfaceC30820di interfaceC30820di) {
        if (bArr[0] > 16) {
            return new C30812da.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? interfaceC30820di : new C30812da.a();
    }
}
