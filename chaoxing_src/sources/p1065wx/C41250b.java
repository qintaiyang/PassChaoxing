package p1065wx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.encoder.C27072b;
import com.google.zxing.qrcode.encoder.C27073c;
import com.google.zxing.qrcode.encoder.C27076f;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C41250b implements InterfaceC26990n {

    /* renamed from: a */
    public static final int f149775a = 4;

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) throws WriterException {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* renamed from: c */
    public static C33702b m166811c(C27076f c27076f, int i11, int i12, int i13) {
        C27072b c27072bM109052c = c27076f.m109052c();
        if (c27072bM109052c != null) {
            int iM108994e = c27072bM109052c.m108994e();
            int iM108993d = c27072bM109052c.m108993d();
            int i14 = i13 * 2;
            int i15 = iM108994e + i14;
            int i16 = i14 + iM108993d;
            int iMax = Math.max(i11, i15);
            int iMax2 = Math.max(i12, i16);
            int iMin = Math.min(iMax / i15, iMax2 / i16);
            int i17 = (iMax - (iM108994e * iMin)) / 2;
            int i18 = (iMax2 - (iM108993d * iMin)) / 2;
            C33702b c33702b = new C33702b(iMax, iMax2);
            int i19 = 0;
            while (i19 < iM108993d) {
                int i21 = i17;
                int i22 = 0;
                while (i22 < iM108994e) {
                    if (c27072bM109052c.m108991b(i22, i19) == 1) {
                        c33702b.m136479v(i21, i18, iMin, iMin);
                    }
                    i22++;
                    i21 += iMin;
                }
                i19++;
                i18 += iMin;
            }
            return c33702b;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws NumberFormatException, WriterException {
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.QR_CODE) {
                if (i11 >= 0 && i12 >= 0) {
                    ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
                    int i13 = 4;
                    if (map != null) {
                        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
                        if (map.containsKey(encodeHintType)) {
                            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
                        }
                        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
                        if (map.containsKey(encodeHintType2)) {
                            i13 = Integer.parseInt(map.get(encodeHintType2).toString());
                        }
                    }
                    return m166811c(C27073c.m109013p(str, errorCorrectionLevelValueOf, map), i11, i12, i13);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
