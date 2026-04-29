package p607gx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33445p extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33444o mo135397k(C26984k c26984k) {
        if (c26984k.m108608b() != BarcodeFormat.EAN_13) {
            return null;
        }
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (strM135531c.length() != 13) {
            return null;
        }
        if (!strM135531c.startsWith("978") && !strM135531c.startsWith("979")) {
            return null;
        }
        return new C33444o(strM135531c);
    }
}
