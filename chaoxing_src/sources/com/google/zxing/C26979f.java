package com.google.zxing;

import com.google.zxing.oned.C27007o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import mx.C37820a;
import p1065wx.C41249a;
import p528dx.C32664b;
import p727kx.C37270a;
import sx.C40105b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26979f implements InterfaceC26983j {

    /* renamed from: c */
    public static final InterfaceC26983j[] f101604c = new InterfaceC26983j[0];

    /* renamed from: a */
    public Map<DecodeHintType, ?> f101605a;

    /* renamed from: b */
    public InterfaceC26983j[] f101606b;

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException {
        m108600e(null);
        return m108597b(c26953b);
    }

    /* renamed from: b */
    public final C26984k m108597b(C26953b c26953b) throws NotFoundException {
        InterfaceC26983j[] interfaceC26983jArr = this.f101606b;
        if (interfaceC26983jArr != null) {
            for (InterfaceC26983j interfaceC26983j : interfaceC26983jArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                try {
                    return interfaceC26983j.mo108596a(c26953b, this.f101605a);
                } catch (ReaderException unused) {
                }
            }
            Map<DecodeHintType, ?> map = this.f101605a;
            if (map != null && map.containsKey(DecodeHintType.ALSO_INVERTED)) {
                c26953b.m108402b().m136465d();
                for (InterfaceC26983j interfaceC26983j2 : this.f101606b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    try {
                        return interfaceC26983j2.mo108596a(c26953b, this.f101605a);
                    } catch (ReaderException unused2) {
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: d */
    public C26984k m108599d(C26953b c26953b) throws NotFoundException {
        if (this.f101606b == null) {
            m108600e(null);
        }
        return m108597b(c26953b);
    }

    /* renamed from: e */
    public void m108600e(Map<DecodeHintType, ?> map) {
        this.f101605a = map;
        boolean z11 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z12 = collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF) || collection.contains(BarcodeFormat.RSS_14) || collection.contains(BarcodeFormat.RSS_EXPANDED);
            if (z12 && !z11) {
                arrayList.add(new C27007o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new C41249a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new C37270a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new C32664b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new C40105b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new C37820a());
            }
            if (z12 && z11) {
                arrayList.add(new C27007o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z11) {
                arrayList.add(new C27007o(map));
            }
            arrayList.add(new C41249a());
            arrayList.add(new C37270a());
            arrayList.add(new C32664b());
            arrayList.add(new C40105b());
            arrayList.add(new C37820a());
            if (z11) {
                arrayList.add(new C27007o(map));
            }
        }
        this.f101606b = (InterfaceC26983j[]) arrayList.toArray(f101604c);
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
        InterfaceC26983j[] interfaceC26983jArr = this.f101606b;
        if (interfaceC26983jArr != null) {
            for (InterfaceC26983j interfaceC26983j : interfaceC26983jArr) {
                interfaceC26983j.reset();
            }
        }
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException {
        m108600e(map);
        return m108597b(c26953b);
    }
}
