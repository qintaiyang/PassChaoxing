package p607gx;

import androidx.core.net.MailTo;
import com.google.zxing.C26984k;
import com.umeng.ccg.C30869a;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33436i extends AbstractC33449t {

    /* renamed from: g */
    public static final Pattern f128129g = Pattern.compile(",");

    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33434h mo135397k(C26984k c26984k) {
        String[] strArrSplit;
        String[] strArr;
        String[] strArr2;
        String str;
        String str2;
        String[] strArrSplit2;
        String str3;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        String[] strArrSplit3 = null;
        if (!strM135531c.startsWith(MailTo.MAILTO_SCHEME) && !strM135531c.startsWith("MAILTO:")) {
            if (!C33438j.m135494s(strM135531c)) {
                return null;
            }
            return new C33434h(strM135531c);
        }
        String strSubstring = strM135531c.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strM135543p = AbstractC33449t.m135543p(strSubstring);
            if (!strM135543p.isEmpty()) {
                strArrSplit = f128129g.split(strM135543p);
            } else {
                strArrSplit = null;
            }
            Map<String, String> mapM135540m = AbstractC33449t.m135540m(strM135531c);
            if (mapM135540m != null) {
                if (strArrSplit == null && (str3 = mapM135540m.get("to")) != null) {
                    strArrSplit = f128129g.split(str3);
                }
                String str4 = mapM135540m.get(C30869a.f118750a);
                if (str4 != null) {
                    strArrSplit2 = f128129g.split(str4);
                } else {
                    strArrSplit2 = null;
                }
                String str5 = mapM135540m.get("bcc");
                if (str5 != null) {
                    strArrSplit3 = f128129g.split(str5);
                }
                String str6 = mapM135540m.get("subject");
                str2 = mapM135540m.get("body");
                strArr2 = strArrSplit3;
                strArr = strArrSplit2;
                str = str6;
            } else {
                strArr = null;
                strArr2 = null;
                str = null;
                str2 = null;
            }
            return new C33434h(strArrSplit, strArr, strArr2, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
