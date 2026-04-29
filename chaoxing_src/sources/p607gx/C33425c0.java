package p607gx;

import com.google.zxing.C26984k;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33425c0 extends AbstractC33449t {

    /* renamed from: g */
    public static final Pattern f128069g = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* renamed from: h */
    public static final Pattern f128070h = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: i */
    public static final Pattern f128071i = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* renamed from: j */
    public static final Pattern f128072j = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* renamed from: q */
    public static boolean m135406q(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f128071i.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f128072j.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    /* renamed from: r */
    public static boolean m135407r(String str) {
        return !f128069g.matcher(str).matches() || f128070h.matcher(str).find();
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C33423b0 mo135397k(C26984k c26984k) {
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("URL:") && !strM135531c.startsWith("URI:")) {
            String strTrim = strM135531c.trim();
            if (!m135406q(strTrim) || m135407r(strTrim)) {
                return null;
            }
            return new C33423b0(strTrim, null);
        }
        return new C33423b0(strM135531c.substring(4).trim(), null);
    }
}
