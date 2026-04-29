package p607gx;

import com.google.zxing.C26984k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33430f extends AbstractC33420a {
    @Override // p607gx.AbstractC33449t
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C33423b0 mo135397k(C26984k c26984k) {
        String strM108613g = c26984k.m108613g();
        if (!strM108613g.startsWith("MEBKM:")) {
            return null;
        }
        String strM135392r = AbstractC33420a.m135392r("TITLE:", strM108613g, true);
        String[] strArrM135391q = AbstractC33420a.m135391q("URL:", strM108613g);
        if (strArrM135391q == null) {
            return null;
        }
        String str = strArrM135391q[0];
        if (!C33425c0.m135406q(str)) {
            return null;
        }
        return new C33423b0(str, strM135392r);
    }
}
