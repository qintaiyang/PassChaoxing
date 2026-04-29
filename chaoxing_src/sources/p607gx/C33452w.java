package p607gx;

import com.google.zxing.C26984k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33452w extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33451v mo135397k(C26984k c26984k) {
        String strSubstring;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!strM135531c.startsWith("smsto:") && !strM135531c.startsWith("SMSTO:") && !strM135531c.startsWith("mmsto:") && !strM135531c.startsWith("MMSTO:")) {
            return null;
        }
        String strSubstring2 = strM135531c.substring(6);
        int iIndexOf = strSubstring2.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring2.substring(iIndexOf + 1);
            strSubstring2 = strSubstring2.substring(0, iIndexOf);
        } else {
            strSubstring = null;
        }
        return new C33451v(strSubstring2, (String) null, (String) null, strSubstring);
    }
}
