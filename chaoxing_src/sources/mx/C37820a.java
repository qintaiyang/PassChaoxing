package mx;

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
import java.util.Map;
import p637hx.C33702b;
import p637hx.C33704d;
import p794nx.C38028c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C37820a implements InterfaceC26983j {

    /* renamed from: b */
    public static final C26985l[] f139636b = new C26985l[0];

    /* renamed from: c */
    public static final int f139637c = 30;

    /* renamed from: d */
    public static final int f139638d = 33;

    /* renamed from: a */
    public final C38028c f139639a = new C38028c();

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, ChecksumException, FormatException {
        return mo108596a(c26953b, null);
    }

    /* renamed from: b */
    private static C33702b m155583b(C33702b c33702b) throws NotFoundException {
        int[] iArrM136469j = c33702b.m136469j();
        if (iArrM136469j != null) {
            int i11 = iArrM136469j[0];
            int i12 = iArrM136469j[1];
            int i13 = iArrM136469j[2];
            int i14 = iArrM136469j[3];
            C33702b c33702b2 = new C33702b(30, 33);
            for (int i15 = 0; i15 < 33; i15++) {
                int iMin = Math.min((((i15 * i14) + (i14 / 2)) / 33) + i12, i14 - 1);
                for (int i16 = 0; i16 < 30; i16++) {
                    if (c33702b.m136467f(Math.min((((i16 * i13) + (i13 / 2)) + (((i15 & 1) * i13) / 2)) / 30, i13 - 1) + i11, iMin)) {
                        c33702b2.m136478u(i16, i15);
                    }
                }
            }
            return c33702b2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C33704d c33704dM156651c = this.f139639a.m156651c(m155583b(c26953b.m108402b()), map);
        C26984k c26984k = new C26984k(c33704dM156651c.m136498k(), c33704dM156651c.m136494g(), f139636b, BarcodeFormat.MAXICODE);
        String strM136489b = c33704dM156651c.m136489b();
        if (strM136489b != null) {
            c26984k.m108616j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strM136489b);
        }
        return c26984k;
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
