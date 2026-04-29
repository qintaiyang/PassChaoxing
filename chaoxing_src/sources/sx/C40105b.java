package sx;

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
import com.google.zxing.pdf417.decoder.C27046i;
import java.util.ArrayList;
import java.util.Map;
import p1002ux.C40584a;
import p1002ux.C40585b;
import p637hx.C33704d;
import p842ox.InterfaceC38847c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40105b implements InterfaceC26983j, InterfaceC38847c {

    /* renamed from: a */
    public static final C26984k[] f146175a = new C26984k[0];

    /* renamed from: f */
    public static int m163038f(C26985l[] c26985lArr) {
        return Math.max(Math.max(m163039g(c26985lArr[0], c26985lArr[4]), (m163039g(c26985lArr[6], c26985lArr[2]) * 17) / 18), Math.max(m163039g(c26985lArr[1], c26985lArr[5]), (m163039g(c26985lArr[7], c26985lArr[3]) * 17) / 18));
    }

    /* renamed from: h */
    public static int m163040h(C26985l[] c26985lArr) {
        return Math.min(Math.min(m163041i(c26985lArr[0], c26985lArr[4]), (m163041i(c26985lArr[6], c26985lArr[2]) * 17) / 18), Math.min(m163041i(c26985lArr[1], c26985lArr[5]), (m163041i(c26985lArr[7], c26985lArr[3]) * 17) / 18));
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C26984k c26984k;
        C26984k[] c26984kArrM163037e = m163037e(c26953b, map, false);
        if (c26984kArrM163037e.length == 0 || (c26984k = c26984kArrM163037e[0]) == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        return c26984k;
    }

    @Override // p842ox.InterfaceC38847c
    /* renamed from: b */
    public C26984k[] mo108624b(C26953b c26953b) throws NotFoundException {
        return mo108625d(c26953b, null);
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, ChecksumException, FormatException {
        return mo108596a(c26953b, null);
    }

    @Override // p842ox.InterfaceC38847c
    /* renamed from: d */
    public C26984k[] mo108625d(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException {
        try {
            return m163037e(c26953b, map, true);
        } catch (ChecksumException | FormatException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: e */
    public static C26984k[] m163037e(C26953b c26953b, Map<DecodeHintType, ?> map, boolean z11) throws NotFoundException, ChecksumException, FormatException {
        ArrayList arrayList = new ArrayList();
        C40585b c40585bM165154d = C40584a.m165154d(c26953b, map, z11);
        for (C26985l[] c26985lArr : c40585bM165154d.m165160b()) {
            C33704d c33704dM108844i = C27046i.m108844i(c40585bM165154d.m165159a(), c26985lArr[4], c26985lArr[5], c26985lArr[6], c26985lArr[7], m163040h(c26985lArr), m163038f(c26985lArr));
            C26984k c26984k = new C26984k(c33704dM108844i.m136498k(), c33704dM108844i.m136494g(), c26985lArr, BarcodeFormat.PDF_417);
            c26984k.m108616j(ResultMetadataType.ERROR_CORRECTION_LEVEL, c33704dM108844i.m136489b());
            C40106c c40106c = (C40106c) c33704dM108844i.m136493f();
            if (c40106c != null) {
                c26984k.m108616j(ResultMetadataType.PDF417_EXTRA_METADATA, c40106c);
            }
            c26984k.m108616j(ResultMetadataType.ORIENTATION, Integer.valueOf(c40585bM165154d.m165161c()));
            c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]L" + c33704dM108844i.m136497j());
            arrayList.add(c26984k);
        }
        return (C26984k[]) arrayList.toArray(f146175a);
    }

    /* renamed from: g */
    public static int m163039g(C26985l c26985l, C26985l c26985l2) {
        if (c26985l == null || c26985l2 == null) {
            return 0;
        }
        return (int) Math.abs(c26985l.m108620c() - c26985l2.m108620c());
    }

    /* renamed from: i */
    public static int m163041i(C26985l c26985l, C26985l c26985l2) {
        if (c26985l == null || c26985l2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(c26985l.m108620c() - c26985l2.m108620c());
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
