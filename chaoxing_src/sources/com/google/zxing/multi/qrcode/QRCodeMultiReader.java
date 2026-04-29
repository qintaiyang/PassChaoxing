package com.google.zxing.multi.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.multi.qrcode.detector.C26989a;
import com.google.zxing.qrcode.decoder.C27060f;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p1065wx.C41249a;
import p637hx.C33704d;
import p637hx.C33706f;
import p842ox.InterfaceC38847c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class QRCodeMultiReader extends C41249a implements InterfaceC38847c {

    /* renamed from: c */
    public static final C26984k[] f101628c = new C26984k[0];

    /* renamed from: d */
    public static final C26985l[] f101629d = new C26985l[0];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SAComparator implements Comparator<C26984k>, Serializable {
        private SAComparator() {
        }

        @Override // java.util.Comparator
        public int compare(C26984k c26984k, C26984k c26984k2) {
            Map<ResultMetadataType, Object> mapM108611e = c26984k.m108611e();
            ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
            return Integer.compare(((Integer) mapM108611e.get(resultMetadataType)).intValue(), ((Integer) c26984k2.m108611e().get(resultMetadataType)).intValue());
        }
    }

    @Override // p842ox.InterfaceC38847c
    /* renamed from: b */
    public C26984k[] mo108624b(C26953b c26953b) throws NotFoundException {
        return mo108625d(c26953b, null);
    }

    /* renamed from: h */
    public static List<C26984k> m108623h(List<C26984k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<C26984k> arrayList2 = new ArrayList();
        for (C26984k c26984k : list) {
            if (c26984k.m108611e().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(c26984k);
            } else {
                arrayList.add(c26984k);
            }
        }
        if (arrayList2.isEmpty()) {
            return list;
        }
        Collections.sort(arrayList2, new SAComparator());
        StringBuilder sb2 = new StringBuilder();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        for (C26984k c26984k2 : arrayList2) {
            sb2.append(c26984k2.m108613g());
            byte[] bArrM108610d = c26984k2.m108610d();
            byteArrayOutputStream.write(bArrM108610d, 0, bArrM108610d.length);
            Iterable<byte[]> iterable = (Iterable) c26984k2.m108611e().get(ResultMetadataType.BYTE_SEGMENTS);
            if (iterable != null) {
                for (byte[] bArr : iterable) {
                    byteArrayOutputStream2.write(bArr, 0, bArr.length);
                }
            }
        }
        C26984k c26984k3 = new C26984k(sb2.toString(), byteArrayOutputStream.toByteArray(), f101629d, BarcodeFormat.QR_CODE);
        if (byteArrayOutputStream2.size() > 0) {
            c26984k3.m108616j(ResultMetadataType.BYTE_SEGMENTS, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
        }
        arrayList.add(c26984k3);
        return arrayList;
    }

    @Override // p842ox.InterfaceC38847c
    /* renamed from: d */
    public C26984k[] mo108625d(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        for (C33706f c33706f : new C26989a(c26953b.m108402b()).m108628n(map)) {
            try {
                C33704d c33704dM108881d = m166810f().m108881d(c33706f.m136506a(), map);
                C26985l[] c26985lArrM136507b = c33706f.m136507b();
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
                arrayList.add(c26984k);
            } catch (ReaderException unused) {
            }
        }
        return arrayList.isEmpty() ? f101628c : (C26984k[]) m108623h(arrayList).toArray(f101628c);
    }
}
