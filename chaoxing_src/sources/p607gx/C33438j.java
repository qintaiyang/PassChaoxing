package p607gx;

import com.google.zxing.C26984k;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33438j extends AbstractC33420a {

    /* renamed from: g */
    public static final Pattern f128138g = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    /* renamed from: s */
    public static boolean m135494s(String str) {
        return str != null && f128138g.matcher(str).matches() && str.indexOf(64) >= 0;
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C33434h mo135397k(C26984k c26984k) {
        String[] strArrM135391q;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("MATMSG:") || (strArrM135391q = AbstractC33420a.m135391q("TO:", strM135531c)) == null) {
            return null;
        }
        for (String str : strArrM135391q) {
            if (!m135494s(str)) {
                return null;
            }
        }
        return new C33434h(strArrM135391q, null, null, AbstractC33420a.m135392r("SUB:", strM135531c, false), AbstractC33420a.m135392r("BODY:", strM135531c, false));
    }
}
