package p727kx;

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
import com.google.zxing.datamatrix.decoder.C26959c;
import java.util.List;
import java.util.Map;
import p637hx.C33702b;
import p637hx.C33704d;
import p637hx.C33706f;
import p752lx.C37568a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C37270a implements InterfaceC26983j {

    /* renamed from: b */
    public static final C26985l[] f137607b = new C26985l[0];

    /* renamed from: a */
    public final C26959c f137608a = new C26959c();

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, ChecksumException, FormatException {
        return mo108596a(c26953b, null);
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C26985l[] c26985lArrM136507b;
        C33704d c33704dM108444b;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            C33706f c33706fM154476b = new C37568a(c26953b.m108402b()).m154476b();
            C33704d c33704dM108444b2 = this.f137608a.m108444b(c33706fM154476b.m136506a());
            c26985lArrM136507b = c33706fM154476b.m136507b();
            c33704dM108444b = c33704dM108444b2;
        } else {
            c33704dM108444b = this.f137608a.m108444b(m153232b(c26953b.m108402b()));
            c26985lArrM136507b = f137607b;
        }
        C26984k c26984k = new C26984k(c33704dM108444b.m136498k(), c33704dM108444b.m136494g(), c26985lArrM136507b, BarcodeFormat.DATA_MATRIX);
        List<byte[]> listM136488a = c33704dM108444b.m136488a();
        if (listM136488a != null) {
            c26984k.m108616j(ResultMetadataType.BYTE_SEGMENTS, listM136488a);
        }
        String strM136489b = c33704dM108444b.m136489b();
        if (strM136489b != null) {
            c26984k.m108616j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strM136489b);
        }
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]d" + c33704dM108444b.m136497j());
        return c26984k;
    }

    /* renamed from: b */
    public static C33702b m153232b(C33702b c33702b) throws NotFoundException {
        int[] iArrM136473n = c33702b.m136473n();
        int[] iArrM136468g = c33702b.m136468g();
        if (iArrM136473n != null && iArrM136468g != null) {
            int iM153233d = m153233d(iArrM136473n, c33702b);
            int i11 = iArrM136473n[1];
            int i12 = iArrM136468g[1];
            int i13 = iArrM136473n[0];
            int i14 = ((iArrM136468g[0] - i13) + 1) / iM153233d;
            int i15 = ((i12 - i11) + 1) / iM153233d;
            if (i14 > 0 && i15 > 0) {
                int i16 = iM153233d / 2;
                int i17 = i11 + i16;
                int i18 = i13 + i16;
                C33702b c33702b2 = new C33702b(i14, i15);
                for (int i19 = 0; i19 < i15; i19++) {
                    int i21 = (i19 * iM153233d) + i17;
                    for (int i22 = 0; i22 < i14; i22++) {
                        if (c33702b.m136467f((i22 * iM153233d) + i18, i21)) {
                            c33702b2.m136478u(i22, i19);
                        }
                    }
                }
                return c33702b2;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: d */
    public static int m153233d(int[] iArr, C33702b c33702b) throws NotFoundException {
        int iM136474o = c33702b.m136474o();
        int i11 = iArr[0];
        int i12 = iArr[1];
        while (i11 < iM136474o && c33702b.m136467f(i11, i12)) {
            i11++;
        }
        if (i11 != iM136474o) {
            int i13 = i11 - iArr[0];
            if (i13 != 0) {
                return i13;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
