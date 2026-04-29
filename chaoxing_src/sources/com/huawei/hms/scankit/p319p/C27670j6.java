package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27670j6 implements InterfaceC27720o6 {

    /* renamed from: a */
    private final C27780v1 f104353a = new C27780v1();

    /* renamed from: a */
    public static void m111570a(AbstractC27728p4 abstractC27728p4) {
        int iM111849a = abstractC27728p4.m111849a();
        if (iM111849a == abstractC27728p4.m111850c() && iM111849a == 805) {
            C27746r3.f104652v[0] = true;
        }
    }

    /* renamed from: a */
    public static void m111571a(AbstractC27728p4 abstractC27728p4, C27758s6 c27758s6) {
        boolean z11;
        int iM111849a = abstractC27728p4.m111849a();
        int iM111850c = abstractC27728p4.m111850c();
        while (true) {
            if (C27746r3.f104653w.size() == 0) {
                z11 = false;
                break;
            }
            int iIntValue = C27746r3.f104653w.pop().intValue();
            if (iIntValue != 0 && iM111849a % iIntValue == 0) {
                z11 = true;
                break;
            }
        }
        if (iM111849a != iM111850c || !z11 || c27758s6 == null || c27758s6.m112044j() == null) {
            return;
        }
        float fMin = Math.min(Math.min(c27758s6.m112044j()[0].m112153b(), c27758s6.m112044j()[1].m112153b()), c27758s6.m112044j()[2].m112153b());
        if ((Math.max(Math.max(c27758s6.m112044j()[0].m112153b(), c27758s6.m112044j()[1].m112153b()), c27758s6.m112044j()[2].m112153b()) - fMin) * (Math.max(Math.max(c27758s6.m112044j()[0].m112154c(), c27758s6.m112044j()[1].m112154c()), c27758s6.m112044j()[2].m112154c()) - Math.min(Math.min(c27758s6.m112044j()[0].m112154c(), c27758s6.m112044j()[1].m112154c()), c27758s6.m112044j()[2].m112154c())) > iM111849a * iM111850c * 0.8d) {
            C27746r3.f104652v[1] = true;
        }
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public final C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27789w1 c27789w1M112177a;
        boolean z11 = true;
        C27746r3.f104640j++;
        try {
            C27666j2 c27666j2M111364a = new C27636g2(c27723p.m111811b()).m111364a(map);
            boolean z12 = m111569a(c27666j2M111364a) > 0;
            try {
                c27789w1M112177a = this.f104353a.m112177a(c27666j2M111364a.m111539a(), map);
                z11 = false;
            } catch (Exception unused) {
                c27789w1M112177a = null;
            }
            if (z11 && z12) {
                return new C27758s6(null, null, c27666j2M111364a.m111540b(), BarcodeFormat.QR_CODE);
            }
            if (z11) {
                throw C27573a.m110993a();
            }
            if (c27789w1M112177a == null) {
                return null;
            }
            C27776u6[] c27776u6ArrM111542d = c27666j2M111364a.m111542d();
            if (c27789w1M112177a.m112201b() instanceof C27660i6) {
                ((C27660i6) c27789w1M112177a.m112201b()).m111498a(c27776u6ArrM111542d);
            }
            C27758s6 c27758s6 = new C27758s6(c27789w1M112177a.m112204d(), c27789w1M112177a.m112203c(), c27776u6ArrM111542d, BarcodeFormat.QR_CODE);
            c27758s6.m112035b(c27666j2M111364a.m111540b());
            return c27758s6;
        } catch (C27573a unused2) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private int m111569a(C27666j2 c27666j2) {
        C27746r3.f104639i = c27666j2.m111541c();
        C27751s c27751sM111539a = c27666j2.m111539a();
        int[] iArr = {3, c27751sM111539a.m111984e() - 4, 3};
        int[] iArr2 = {3, 3, c27751sM111539a.m111981c() - 4};
        int i11 = 0;
        for (int i12 = 0; i12 < 3; i12++) {
            if (m111572a(c27751sM111539a, iArr[i12], iArr2[i12])) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* renamed from: a */
    private boolean m111572a(C27751s c27751s, int i11, int i12) {
        if (c27751s != null && c27751s.m111981c() >= 21 && c27751s.m111984e() >= 21) {
            ?? M111980b = c27751s.m111980b(i11, i12);
            int i13 = M111980b;
            if (c27751s.m111980b(i11 + 1, i12)) {
                i13 = M111980b + 1;
            }
            int i14 = i13;
            if (!c27751s.m111980b(i11 + 2, i12)) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (c27751s.m111980b(i11 + 3, i12)) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (c27751s.m111980b(i11 - 1, i12)) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (!c27751s.m111980b(i11 - 2, i12)) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (c27751s.m111980b(i11 - 3, i12)) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (c27751s.m111980b(i11, i12 + 1)) {
                i19 = i18 + 1;
            }
            int i21 = i19;
            if (!c27751s.m111980b(i11, i12 + 2)) {
                i21 = i19 + 1;
            }
            int i22 = i21;
            if (c27751s.m111980b(i11, i12 + 3)) {
                i22 = i21 + 1;
            }
            int i23 = i22;
            if (c27751s.m111980b(i11, i12 - 1)) {
                i23 = i22 + 1;
            }
            int i24 = i23;
            if (!c27751s.m111980b(i11, i12 - 2)) {
                i24 = i23 + 1;
            }
            int i25 = i24;
            if (c27751s.m111980b(i11, i12 - 3)) {
                i25 = i24 + 1;
            }
            if (i25 > 10) {
                return true;
            }
        }
        return false;
    }
}
