package p607gx;

import com.google.zxing.C26984k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33427d0 extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33423b0 mo135397k(C26984k c26984k) {
        int iIndexOf;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        String strSubstring = null;
        if ((!strM135531c.startsWith("urlto:") && !strM135531c.startsWith("URLTO:")) || (iIndexOf = strM135531c.indexOf(58, 6)) < 0) {
            return null;
        }
        if (iIndexOf > 6) {
            strSubstring = strM135531c.substring(6, iIndexOf);
        }
        return new C33423b0(strM135531c.substring(iIndexOf + 1), strSubstring);
    }
}
