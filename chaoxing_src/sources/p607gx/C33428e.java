package p607gx;

import com.google.zxing.C26984k;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33428e extends AbstractC33420a {
    /* renamed from: s */
    public static String m135426s(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + C34207e.f129636e + str2;
    }

    /* renamed from: t */
    public static String[] m135427t(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public C33426d mo135397k(C26984k c26984k) {
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("BIZCARD:")) {
            return null;
        }
        String strM135426s = m135426s(AbstractC33420a.m135392r("N:", strM135531c, true), AbstractC33420a.m135392r("X:", strM135531c, true));
        String strM135392r = AbstractC33420a.m135392r("T:", strM135531c, true);
        String strM135392r2 = AbstractC33420a.m135392r("C:", strM135531c, true);
        return new C33426d(AbstractC33449t.m135538j(strM135426s), null, null, m135427t(AbstractC33420a.m135392r("B:", strM135531c, true), AbstractC33420a.m135392r("M:", strM135531c, true), AbstractC33420a.m135392r("F:", strM135531c, true)), null, AbstractC33449t.m135538j(AbstractC33420a.m135392r("E:", strM135531c, true)), null, null, null, AbstractC33420a.m135391q("A:", strM135531c), null, strM135392r2, null, strM135392r, null, null);
    }
}
