package p607gx;

import com.google.zxing.C26984k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33455z extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33454y mo135397k(C26984k c26984k) {
        String str;
        String strSubstring;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("tel:") && !strM135531c.startsWith("TEL:")) {
            return null;
        }
        if (strM135531c.startsWith("TEL:")) {
            str = "tel:" + strM135531c.substring(4);
        } else {
            str = strM135531c;
        }
        int iIndexOf = strM135531c.indexOf(63, 4);
        if (iIndexOf < 0) {
            strSubstring = strM135531c.substring(4);
        } else {
            strSubstring = strM135531c.substring(4, iIndexOf);
        }
        return new C33454y(strSubstring, str, null);
    }
}
