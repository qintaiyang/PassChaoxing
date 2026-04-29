package p607gx;

import com.google.zxing.C26984k;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33422b extends AbstractC33449t {
    /* renamed from: q */
    public static String[] m135396q(String str, String str2) {
        ArrayList arrayList = null;
        for (int i11 = 1; i11 <= 3; i11++) {
            String strM135535g = AbstractC33449t.m135535g(str + i11 + ':', str2, '\r', true);
            if (strM135535g == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(strM135535g);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(AbstractC33449t.f128170f);
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C33426d mo135397k(C26984k c26984k) {
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        String[] strArr = null;
        if (!strM135531c.contains("MEMORY") || !strM135531c.contains("\r\n")) {
            return null;
        }
        String strM135535g = AbstractC33449t.m135535g("NAME1:", strM135531c, '\r', true);
        String strM135535g2 = AbstractC33449t.m135535g("NAME2:", strM135531c, '\r', true);
        String[] strArrM135396q = m135396q("TEL", strM135531c);
        String[] strArrM135396q2 = m135396q("MAIL", strM135531c);
        String strM135535g3 = AbstractC33449t.m135535g("MEMORY:", strM135531c, '\r', false);
        String strM135535g4 = AbstractC33449t.m135535g("ADD:", strM135531c, '\r', true);
        if (strM135535g4 != null) {
            strArr = new String[]{strM135535g4};
        }
        return new C33426d(AbstractC33449t.m135538j(strM135535g), null, strM135535g2, strArrM135396q, null, strArrM135396q2, null, null, strM135535g3, strArr, null, null, null, null, null, null);
    }
}
