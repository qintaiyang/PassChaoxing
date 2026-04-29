package p607gx;

import com.google.zxing.C26984k;
import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33424c extends AbstractC33420a {
    /* renamed from: t */
    public static String m135404t(String str) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf < 0) {
            return str;
        }
        return str.substring(iIndexOf + 1) + C34207e.f129636e + str.substring(0, iIndexOf);
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C33426d mo135397k(C26984k c26984k) {
        String[] strArrM135391q;
        String str;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("MECARD:") || (strArrM135391q = AbstractC33420a.m135391q("N:", strM135531c)) == null) {
            return null;
        }
        String strM135404t = m135404t(strArrM135391q[0]);
        String strM135392r = AbstractC33420a.m135392r("SOUND:", strM135531c, true);
        String[] strArrM135391q2 = AbstractC33420a.m135391q("TEL:", strM135531c);
        String[] strArrM135391q3 = AbstractC33420a.m135391q("EMAIL:", strM135531c);
        String strM135392r2 = AbstractC33420a.m135392r("NOTE:", strM135531c, false);
        String[] strArrM135391q4 = AbstractC33420a.m135391q("ADR:", strM135531c);
        String strM135392r3 = AbstractC33420a.m135392r("BDAY:", strM135531c, true);
        if (!AbstractC33449t.m135532d(strM135392r3, 8)) {
            str = null;
        } else {
            str = strM135392r3;
        }
        return new C33426d(AbstractC33449t.m135538j(strM135404t), null, strM135392r, strArrM135391q2, null, strArrM135391q3, null, null, strM135392r2, strArrM135391q4, null, AbstractC33420a.m135392r("ORG:", strM135531c, true), str, null, AbstractC33420a.m135391q("URL:", strM135531c), null);
    }
}
