package p1065wx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26983j;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.qrcode.decoder.C27058d;
import com.google.zxing.qrcode.decoder.C27060f;
import com.google.zxing.qrcode.detector.C27065c;
import java.util.List;
import java.util.Map;
import p637hx.C33702b;
import p637hx.C33704d;
import p637hx.C33706f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41249a implements InterfaceC26983j {

    /* renamed from: b */
    public static final C26985l[] f149773b = new C26985l[0];

    /* renamed from: a */
    public final C27058d f149774a = new C27058d();

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, ChecksumException, FormatException {
        return mo108596a(c26953b, null);
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public final C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C26985l[] c26985lArrM136507b;
        C33704d c33704dM108881d;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            C33706f c33706fM108940f = new C27065c(c26953b.m108402b()).m108940f(map);
            C33704d c33704dM108881d2 = this.f149774a.m108881d(c33706fM108940f.m136506a(), map);
            c26985lArrM136507b = c33706fM108940f.m136507b();
            c33704dM108881d = c33704dM108881d2;
        } else {
            c33704dM108881d = this.f149774a.m108881d(m166808e(c26953b.m108402b()), map);
            c26985lArrM136507b = f149773b;
        }
        if (c33704dM108881d.m136493f() instanceof C27060f) {
            ((C27060f) c33704dM108881d.m136493f()).m108889a(c26985lArrM136507b);
        }
        C26984k c26984k = new C26984k(c33704dM108881d.m136498k(), c33704dM108881d.m136494g(), c26985lArrM136507b, BarcodeFormat.QR_CODE);
        List<byte[]> listM136488a = c33704dM108881d.m136488a();
        if (listM136488a != null) {
            c26984k.m108616j(ResultMetadataType.BYTE_SEGMENTS, listM136488a);
        }
        String strM136489b = c33704dM108881d.m136489b();
        if (strM136489b != null) {
            c26984k.m108616j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strM136489b);
        }
        if (c33704dM108881d.m136499l()) {
            c26984k.m108616j(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c33704dM108881d.m136496i()));
            c26984k.m108616j(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(c33704dM108881d.m136495h()));
        }
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]Q" + c33704dM108881d.m136497j());
        return c26984k;
    }

    /* renamed from: f */
    public final C27058d m166810f() {
        return this.f149774a;
    }

    /* renamed from: e */
    private static C33702b m166808e(C33702b c33702b) throws NotFoundException {
        int[] iArrM136473n = c33702b.m136473n();
        int[] iArrM136468g = c33702b.m136468g();
        if (iArrM136473n != null && iArrM136468g != null) {
            float fM166809g = m166809g(iArrM136473n, c33702b);
            int i11 = iArrM136473n[1];
            int i12 = iArrM136468g[1];
            int i13 = iArrM136473n[0];
            int i14 = iArrM136468g[0];
            if (i13 < i14 && i11 < i12) {
                int i15 = i12 - i11;
                if (i15 != i14 - i13 && (i14 = i13 + i15) >= c33702b.m136474o()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int iRound = Math.round(((i14 - i13) + 1) / fM166809g);
                int iRound2 = Math.round((i15 + 1) / fM166809g);
                if (iRound > 0 && iRound2 > 0) {
                    if (iRound2 == iRound) {
                        int i16 = (int) (fM166809g / 2.0f);
                        int i17 = i11 + i16;
                        int i18 = i13 + i16;
                        int i19 = (((int) ((iRound - 1) * fM166809g)) + i18) - i14;
                        if (i19 > 0) {
                            if (i19 <= i16) {
                                i18 -= i19;
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        int i21 = (((int) ((iRound2 - 1) * fM166809g)) + i17) - i12;
                        if (i21 > 0) {
                            if (i21 <= i16) {
                                i17 -= i21;
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        C33702b c33702b2 = new C33702b(iRound, iRound2);
                        for (int i22 = 0; i22 < iRound2; i22++) {
                            int i23 = ((int) (i22 * fM166809g)) + i17;
                            for (int i24 = 0; i24 < iRound; i24++) {
                                if (c33702b.m136467f(((int) (i24 * fM166809g)) + i18, i23)) {
                                    c33702b2.m136478u(i24, i22);
                                }
                            }
                        }
                        return c33702b2;
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: g */
    public static float m166809g(int[] iArr, C33702b c33702b) throws NotFoundException {
        int iM136470k = c33702b.m136470k();
        int iM136474o = c33702b.m136474o();
        int i11 = iArr[0];
        boolean z11 = true;
        int i12 = iArr[1];
        int i13 = 0;
        while (i11 < iM136474o && i12 < iM136470k) {
            if (z11 != c33702b.m136467f(i11, i12)) {
                i13++;
                if (i13 == 5) {
                    break;
                }
                z11 = !z11;
            }
            i11++;
            i12++;
        }
        if (i11 != iM136474o && i12 != iM136470k) {
            return (i11 - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
