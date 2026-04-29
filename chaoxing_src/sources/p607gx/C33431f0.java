package p607gx;

import androidx.core.net.MailTo;
import com.google.zxing.C26984k;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33431f0 extends AbstractC33449t {
    /* renamed from: q */
    public static String m135441q(CharSequence charSequence, String str) {
        List<String> listM135433t = C33429e0.m135433t(charSequence, str, true, false);
        if (listM135433t == null || listM135433t.isEmpty()) {
            return null;
        }
        return listM135433t.get(0);
    }

    /* renamed from: r */
    public static String[] m135442r(CharSequence charSequence, String str) {
        List<List<String>> listM135434u = C33429e0.m135434u(charSequence, str, true, false);
        if (listM135434u == null || listM135434u.isEmpty()) {
            return null;
        }
        int size = listM135434u.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = listM135434u.get(i11).get(0);
        }
        return strArr;
    }

    /* renamed from: t */
    public static String m135443t(String str) {
        return str != null ? (str.startsWith(MailTo.MAILTO_SCHEME) || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C33432g mo135397k(C26984k c26984k) throws NumberFormatException {
        double d11;
        double d12;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (strM135531c.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String strM135441q = m135441q("SUMMARY", strM135531c);
        String strM135441q2 = m135441q("DTSTART", strM135531c);
        if (strM135441q2 == null) {
            return null;
        }
        String strM135441q3 = m135441q("DTEND", strM135531c);
        String strM135441q4 = m135441q("DURATION", strM135531c);
        String strM135441q5 = m135441q("LOCATION", strM135531c);
        String strM135443t = m135443t(m135441q("ORGANIZER", strM135531c));
        String[] strArrM135442r = m135442r("ATTENDEE", strM135531c);
        if (strArrM135442r != null) {
            for (int i11 = 0; i11 < strArrM135442r.length; i11++) {
                strArrM135442r[i11] = m135443t(strArrM135442r[i11]);
            }
        }
        String strM135441q6 = m135441q("DESCRIPTION", strM135531c);
        String strM135441q7 = m135441q("GEO", strM135531c);
        if (strM135441q7 == null) {
            d11 = Double.NaN;
            d12 = Double.NaN;
        } else {
            int iIndexOf = strM135441q7.indexOf(59);
            if (iIndexOf < 0) {
                return null;
            }
            try {
                d11 = Double.parseDouble(strM135441q7.substring(0, iIndexOf));
                d12 = Double.parseDouble(strM135441q7.substring(iIndexOf + 1));
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new C33432g(strM135441q, strM135441q2, strM135441q3, strM135441q4, strM135441q5, strM135443t, strArrM135442r, strM135441q6, d11, d12);
    }
}
