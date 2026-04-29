package p607gx;

import com.google.zxing.C26984k;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33439j0 extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33437i0 mo135397k(C26984k c26984k) {
        String strSubstring;
        String strM135535g;
        String str;
        boolean z11;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("WIFI:") || (strM135535g = AbstractC33449t.m135535g("S:", (strSubstring = strM135531c.substring(5)), ';', false)) == null || strM135535g.isEmpty()) {
            return null;
        }
        String strM135535g2 = AbstractC33449t.m135535g("P:", strSubstring, ';', false);
        String strM135535g3 = AbstractC33449t.m135535g("T:", strSubstring, ';', false);
        if (strM135535g3 == null) {
            strM135535g3 = "nopass";
        }
        String str2 = strM135535g3;
        String strM135535g4 = AbstractC33449t.m135535g("PH2:", strSubstring, ';', false);
        String strM135535g5 = AbstractC33449t.m135535g("H:", strSubstring, ';', false);
        if (strM135535g5 != null) {
            if (strM135535g4 == null && !C40111a.f146200j.equalsIgnoreCase(strM135535g5) && !"false".equalsIgnoreCase(strM135535g5)) {
                str = strM135535g5;
            } else {
                str = strM135535g4;
                z11 = Boolean.parseBoolean(strM135535g5);
                return new C33437i0(str2, strM135535g, strM135535g2, z11, AbstractC33449t.m135535g("I:", strSubstring, ';', false), AbstractC33449t.m135535g("A:", strSubstring, ';', false), AbstractC33449t.m135535g("E:", strSubstring, ';', false), str);
            }
        } else {
            str = strM135535g4;
        }
        z11 = false;
        return new C33437i0(str2, strM135535g, strM135535g2, z11, AbstractC33449t.m135535g("I:", strSubstring, ';', false), AbstractC33449t.m135535g("A:", strSubstring, ';', false), AbstractC33449t.m135535g("E:", strSubstring, ';', false), str);
    }
}
