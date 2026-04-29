package p607gx;

import com.google.zxing.C26984k;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33443n extends AbstractC33449t {

    /* renamed from: g */
    public static final Pattern f128160g = Pattern.compile("geo:([\\-0-9.]+),([\\-0-9.]+)(?:,([\\-0-9.]+))?(?:\\?(.*))?", 2);

    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33442m mo135397k(C26984k c26984k) throws NumberFormatException {
        Matcher matcher = f128160g.matcher(AbstractC33449t.m135531c(c26984k));
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(4);
        try {
            double d11 = Double.parseDouble(matcher.group(1));
            if (d11 <= 90.0d && d11 >= -90.0d) {
                double d12 = Double.parseDouble(matcher.group(2));
                if (d12 <= 180.0d && d12 >= -180.0d) {
                    double d13 = 0.0d;
                    if (matcher.group(3) != null) {
                        double d14 = Double.parseDouble(matcher.group(3));
                        if (d14 < 0.0d) {
                            return null;
                        }
                        d13 = d14;
                    }
                    return new C33442m(d11, d12, d13, strGroup);
                }
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
