package p901qx;

import java.util.List;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39344a {
    /* renamed from: a */
    public static C33701a m160061a(List<C39345b> list) {
        int size = list.size() * 2;
        int i11 = size - 1;
        if (list.get(list.size() - 1).m160064c() == null) {
            i11 = size - 2;
        }
        C33701a c33701a = new C33701a(i11 * 12);
        int i12 = 0;
        int iM159440b = list.get(0).m160064c().m159440b();
        for (int i13 = 11; i13 >= 0; i13--) {
            if (((1 << i13) & iM159440b) != 0) {
                c33701a.m136454s(i12);
            }
            i12++;
        }
        for (int i14 = 1; i14 < list.size(); i14++) {
            C39345b c39345b = list.get(i14);
            int iM159440b2 = c39345b.m160063b().m159440b();
            for (int i15 = 11; i15 >= 0; i15--) {
                if (((1 << i15) & iM159440b2) != 0) {
                    c33701a.m136454s(i12);
                }
                i12++;
            }
            if (c39345b.m160064c() != null) {
                int iM159440b3 = c39345b.m160064c().m159440b();
                for (int i16 = 11; i16 >= 0; i16--) {
                    if (((1 << i16) & iM159440b3) != 0) {
                        c33701a.m136454s(i12);
                    }
                    i12++;
                }
            }
        }
        return c33701a;
    }
}
