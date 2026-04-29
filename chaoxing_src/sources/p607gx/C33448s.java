package p607gx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.oned.C27036z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33448s extends AbstractC33449t {
    @Override // p607gx.AbstractC33449t
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C33447r mo135397k(C26984k c26984k) {
        String strM108764s;
        BarcodeFormat barcodeFormatM108608b = c26984k.m108608b();
        if (barcodeFormatM108608b != BarcodeFormat.UPC_A && barcodeFormatM108608b != BarcodeFormat.UPC_E && barcodeFormatM108608b != BarcodeFormat.EAN_8 && barcodeFormatM108608b != BarcodeFormat.EAN_13) {
            return null;
        }
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        if (!AbstractC33449t.m135532d(strM135531c, strM135531c.length())) {
            return null;
        }
        if (barcodeFormatM108608b == BarcodeFormat.UPC_E && strM135531c.length() == 8) {
            strM108764s = C27036z.m108764s(strM135531c);
        } else {
            strM108764s = strM135531c;
        }
        return new C33447r(strM135531c, strM108764s);
    }
}
