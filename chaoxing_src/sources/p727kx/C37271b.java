package p727kx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26954c;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import com.google.zxing.datamatrix.encoder.C26969e;
import com.google.zxing.datamatrix.encoder.C26973i;
import com.google.zxing.datamatrix.encoder.C26974j;
import com.google.zxing.datamatrix.encoder.C26975k;
import com.google.zxing.datamatrix.encoder.MinimalEncoder;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.encoder.C27072b;
import java.nio.charset.Charset;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C37271b implements InterfaceC26990n {
    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* renamed from: c */
    public static C33702b m153234c(C27072b c27072b, int i11, int i12) {
        C33702b c33702b;
        int iM108994e = c27072b.m108994e();
        int iM108993d = c27072b.m108993d();
        int iMax = Math.max(i11, iM108994e);
        int iMax2 = Math.max(i12, iM108993d);
        int iMin = Math.min(iMax / iM108994e, iMax2 / iM108993d);
        int i13 = (iMax - (iM108994e * iMin)) / 2;
        int i14 = (iMax2 - (iM108993d * iMin)) / 2;
        if (i12 >= iM108993d && i11 >= iM108994e) {
            c33702b = new C33702b(i11, i12);
        } else {
            c33702b = new C33702b(iM108994e, iM108993d);
            i13 = 0;
            i14 = 0;
        }
        c33702b.m136463b();
        int i15 = 0;
        while (i15 < iM108993d) {
            int i16 = i13;
            int i17 = 0;
            while (i17 < iM108994e) {
                if (c27072b.m108991b(i17, i15) == 1) {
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

    /* renamed from: d */
    public static C33702b m153235d(C26969e c26969e, C26975k c26975k, int i11, int i12) {
        boolean z11;
        boolean z12;
        int iM108590i = c26975k.m108590i();
        int iM108589h = c26975k.m108589h();
        C27072b c27072b = new C27072b(c26975k.m108592k(), c26975k.m108591j());
        int i13 = 0;
        for (int i14 = 0; i14 < iM108589h; i14++) {
            if (i14 % c26975k.f101598e == 0) {
                int i15 = 0;
                for (int i16 = 0; i16 < c26975k.m108592k(); i16++) {
                    if (i16 % 2 == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c27072b.m108997h(i15, i13, z12);
                    i15++;
                }
                i13++;
            }
            int i17 = 0;
            for (int i18 = 0; i18 < iM108590i; i18++) {
                if (i18 % c26975k.f101597d == 0) {
                    c27072b.m108997h(i17, i13, true);
                    i17++;
                }
                c27072b.m108997h(i17, i13, c26969e.m108524e(i18, i14));
                int i19 = i17 + 1;
                int i21 = c26975k.f101597d;
                if (i18 % i21 == i21 - 1) {
                    if (i14 % 2 == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c27072b.m108997h(i19, i13, z11);
                    i17 += 2;
                } else {
                    i17 = i19;
                }
            }
            int i22 = i13 + 1;
            int i23 = c26975k.f101598e;
            if (i14 % i23 == i23 - 1) {
                int i24 = 0;
                for (int i25 = 0; i25 < c26975k.m108592k(); i25++) {
                    c27072b.m108997h(i24, i22, true);
                    i24++;
                }
                i13 += 2;
            } else {
                i13 = i22;
            }
        }
        return m153234c(c27072b, i11, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) {
        C26954c c26954c;
        C26954c c26954c2;
        String strM108561d;
        int i13;
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.DATA_MATRIX) {
                if (i11 >= 0 && i12 >= 0) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    Charset charsetForName = null;
                    if (map != null) {
                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                        if (symbolShapeHint2 != null) {
                            symbolShapeHint = symbolShapeHint2;
                        }
                        c26954c = (C26954c) map.get(EncodeHintType.MIN_SIZE);
                        if (c26954c == null) {
                            c26954c = null;
                        }
                        c26954c2 = (C26954c) map.get(EncodeHintType.MAX_SIZE);
                        if (c26954c2 == null) {
                            c26954c2 = null;
                        }
                    } else {
                        c26954c = null;
                        c26954c2 = null;
                    }
                    boolean z11 = false;
                    if (map != null) {
                        EncodeHintType encodeHintType = EncodeHintType.DATA_MATRIX_COMPACT;
                        if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                            EncodeHintType encodeHintType2 = EncodeHintType.GS1_FORMAT;
                            if (map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString())) {
                                z11 = true;
                            }
                            EncodeHintType encodeHintType3 = EncodeHintType.CHARACTER_SET;
                            if (map.containsKey(encodeHintType3)) {
                                charsetForName = Charset.forName(map.get(encodeHintType3).toString());
                            }
                            if (z11) {
                                i13 = 29;
                            } else {
                                i13 = -1;
                            }
                            strM108561d = MinimalEncoder.m108467i(str, charsetForName, i13, symbolShapeHint);
                        } else {
                            if (map != null) {
                                EncodeHintType encodeHintType4 = EncodeHintType.FORCE_C40;
                                if (map.containsKey(encodeHintType4) && Boolean.parseBoolean(map.get(encodeHintType4).toString())) {
                                    z11 = true;
                                }
                            }
                            strM108561d = C26974j.m108561d(str, symbolShapeHint, c26954c, c26954c2, z11);
                        }
                    }
                    C26975k c26975kM108580o = C26975k.m108580o(strM108561d.length(), symbolShapeHint, c26954c, c26954c2, true);
                    C26969e c26969e = new C26969e(C26973i.m108557b(strM108561d, c26975kM108580o), c26975kM108580o.m108590i(), c26975kM108580o.m108589h());
                    c26969e.m108530k();
                    return m153235d(c26969e, c26975kM108580o, i11, i12);
                }
                throw new IllegalArgumentException("Requested dimensions can't be negative: " + i11 + 'x' + i12);
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
