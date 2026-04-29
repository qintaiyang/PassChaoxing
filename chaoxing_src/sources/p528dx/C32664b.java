package p528dx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26983j;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.aztec.decoder.Decoder;
import java.util.List;
import java.util.Map;
import p557ex.C32911a;
import p637hx.C33704d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32664b implements InterfaceC26983j {
    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, FormatException {
        return mo108596a(c26953b, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065 A[LOOP:0: B:34:0x0063->B:35:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        C26985l[] c26985lArrM136507b;
        NotFoundException notFoundException;
        C26985l[] c26985lArr;
        FormatException formatException;
        C26985l[] c26985lArr2;
        List<byte[]> listM136488a;
        String strM136489b;
        InterfaceC26986m interfaceC26986m;
        C32911a c32911a = new C32911a(c26953b.m108402b());
        C33704d c33704dM108397c = null;
        try {
            C32663a c32663aM133833b = c32911a.m133833b(false);
            c26985lArrM136507b = c32663aM133833b.m136507b();
            try {
                formatException = null;
                c33704dM108397c = new Decoder().m108397c(c32663aM133833b);
                c26985lArr = c26985lArrM136507b;
                notFoundException = null;
            } catch (FormatException e11) {
                e = e11;
                formatException = e;
                c26985lArr = c26985lArrM136507b;
                notFoundException = null;
                if (c33704dM108397c == null) {
                }
                if (map != null) {
                    while (i < r0) {
                    }
                }
                C26984k c26984k = new C26984k(c33704dM108397c.m136498k(), c33704dM108397c.m136494g(), c33704dM108397c.m136492e(), c26985lArr2, BarcodeFormat.AZTEC, System.currentTimeMillis());
                listM136488a = c33704dM108397c.m136488a();
                if (listM136488a != null) {
                }
                strM136489b = c33704dM108397c.m136489b();
                if (strM136489b != null) {
                }
                c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + c33704dM108397c.m136497j());
                return c26984k;
            } catch (NotFoundException e12) {
                e = e12;
                C26985l[] c26985lArr3 = c26985lArrM136507b;
                notFoundException = e;
                c26985lArr = c26985lArr3;
                formatException = null;
                if (c33704dM108397c == null) {
                }
                if (map != null) {
                }
                C26984k c26984k2 = new C26984k(c33704dM108397c.m136498k(), c33704dM108397c.m136494g(), c33704dM108397c.m136492e(), c26985lArr2, BarcodeFormat.AZTEC, System.currentTimeMillis());
                listM136488a = c33704dM108397c.m136488a();
                if (listM136488a != null) {
                }
                strM136489b = c33704dM108397c.m136489b();
                if (strM136489b != null) {
                }
                c26984k2.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + c33704dM108397c.m136497j());
                return c26984k2;
            }
        } catch (FormatException e13) {
            e = e13;
            c26985lArrM136507b = null;
        } catch (NotFoundException e14) {
            e = e14;
            c26985lArrM136507b = null;
        }
        if (c33704dM108397c == null) {
            try {
                C32663a c32663aM133833b2 = c32911a.m133833b(true);
                C26985l[] c26985lArrM136507b2 = c32663aM133833b2.m136507b();
                c33704dM108397c = new Decoder().m108397c(c32663aM133833b2);
                c26985lArr2 = c26985lArrM136507b2;
            } catch (FormatException | NotFoundException e15) {
                if (notFoundException != null) {
                    throw notFoundException;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e15;
            }
        } else {
            c26985lArr2 = c26985lArr;
        }
        if (map != null && (interfaceC26986m = (InterfaceC26986m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (C26985l c26985l : c26985lArr2) {
                interfaceC26986m.m108622a(c26985l);
            }
        }
        C26984k c26984k22 = new C26984k(c33704dM108397c.m136498k(), c33704dM108397c.m136494g(), c33704dM108397c.m136492e(), c26985lArr2, BarcodeFormat.AZTEC, System.currentTimeMillis());
        listM136488a = c33704dM108397c.m136488a();
        if (listM136488a != null) {
            c26984k22.m108616j(ResultMetadataType.BYTE_SEGMENTS, listM136488a);
        }
        strM136489b = c33704dM108397c.m136489b();
        if (strM136489b != null) {
            c26984k22.m108616j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strM136489b);
        }
        c26984k22.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + c33704dM108397c.m136497j());
        return c26984k22;
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
