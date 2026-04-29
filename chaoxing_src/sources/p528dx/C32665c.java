package p528dx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import java.nio.charset.Charset;
import java.util.Map;
import p588fx.C33171a;
import p588fx.C33173c;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32665c implements InterfaceC26990n {
    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws NumberFormatException {
        String str2;
        BarcodeFormat barcodeFormat2;
        int i13;
        int i14;
        Charset charset;
        int i15;
        int i16;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
            Charset charsetForName = map.containsKey(encodeHintType) ? Charset.forName(map.get(encodeHintType).toString()) : null;
            EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
            int i17 = map.containsKey(encodeHintType2) ? Integer.parseInt(map.get(encodeHintType2).toString()) : 33;
            EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
            if (map.containsKey(encodeHintType3)) {
                int i18 = Integer.parseInt(map.get(encodeHintType3).toString());
                str2 = str;
                barcodeFormat2 = barcodeFormat;
                i13 = i11;
                i14 = i12;
                charset = charsetForName;
                i15 = i17;
                i16 = i18;
                return m132821c(str2, barcodeFormat2, i13, i14, charset, i15, i16);
            }
            str2 = str;
            barcodeFormat2 = barcodeFormat;
            i13 = i11;
            i14 = i12;
            charset = charsetForName;
            i15 = i17;
        } else {
            str2 = str;
            barcodeFormat2 = barcodeFormat;
            i13 = i11;
            i14 = i12;
            charset = null;
            i15 = 33;
        }
        i16 = 0;
        return m132821c(str2, barcodeFormat2, i13, i14, charset, i15, i16);
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* renamed from: c */
    public static C33702b m132821c(String str, BarcodeFormat barcodeFormat, int i11, int i12, Charset charset, int i13, int i14) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m132822d(C33173c.m134792f(str, i13, i14, charset), i11, i12);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + barcodeFormat);
    }

    /* renamed from: d */
    public static C33702b m132822d(C33171a c33171a, int i11, int i12) {
        C33702b c33702bM134778c = c33171a.m134778c();
        if (c33702bM134778c != null) {
            int iM136474o = c33702bM134778c.m136474o();
            int iM136470k = c33702bM134778c.m136470k();
            int iMax = Math.max(i11, iM136474o);
            int iMax2 = Math.max(i12, iM136470k);
            int iMin = Math.min(iMax / iM136474o, iMax2 / iM136470k);
            int i13 = (iMax - (iM136474o * iMin)) / 2;
            int i14 = (iMax2 - (iM136470k * iMin)) / 2;
            C33702b c33702b = new C33702b(iMax, iMax2);
            int i15 = 0;
            while (i15 < iM136470k) {
                int i16 = i13;
                int i17 = 0;
                while (i17 < iM136474o) {
                    if (c33702bM134778c.m136467f(i17, i15)) {
                        c33702b.m136479v(i16, i14, iMin, iMin);
                    }
                    i17++;
                    i16 += iMin;
                }
                i15++;
                i14 += iMin;
            }
            return c33702b;
        }
        throw new IllegalStateException();
    }
}
