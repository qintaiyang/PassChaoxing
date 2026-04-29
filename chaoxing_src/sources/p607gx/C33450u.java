package p607gx;

import com.google.zxing.C26984k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33450u extends AbstractC33449t {
    /* renamed from: q */
    public static void m135544q(Collection<String> collection, Collection<String> collection2, String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            collection.add(str);
            collection2.add(null);
        } else {
            collection.add(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            collection2.add(strSubstring.startsWith("via=") ? strSubstring.substring(4) : null);
        }
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C33451v mo135397k(C26984k c26984k) {
        boolean z11;
        String str;
        String strSubstring;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        String str2 = null;
        if (!strM135531c.startsWith("sms:") && !strM135531c.startsWith("SMS:") && !strM135531c.startsWith("mms:") && !strM135531c.startsWith("MMS:")) {
            return null;
        }
        Map<String, String> mapM135540m = AbstractC33449t.m135540m(strM135531c);
        if (mapM135540m != null && !mapM135540m.isEmpty()) {
            str2 = mapM135540m.get("subject");
            str = mapM135540m.get("body");
            z11 = true;
        } else {
            z11 = false;
            str = null;
        }
        int iIndexOf = strM135531c.indexOf(63, 4);
        if (iIndexOf >= 0 && z11) {
            strSubstring = strM135531c.substring(4, iIndexOf);
        } else {
            strSubstring = strM135531c.substring(4);
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        int i11 = -1;
        while (true) {
            int i12 = i11 + 1;
            int iIndexOf2 = strSubstring.indexOf(44, i12);
            if (iIndexOf2 > i11) {
                m135544q(arrayList, arrayList2, strSubstring.substring(i12, iIndexOf2));
                i11 = iIndexOf2;
            } else {
                m135544q(arrayList, arrayList2, strSubstring.substring(i12));
                String[] strArr = AbstractC33449t.f128170f;
                return new C33451v((String[]) arrayList.toArray(strArr), (String[]) arrayList2.toArray(strArr), str2, str);
            }
        }
    }
}
