package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27008p extends AbstractC27009q {

    /* renamed from: b */
    public static final AbstractC27034x[] f101736b = new AbstractC27034x[0];

    /* renamed from: a */
    public final AbstractC27034x[] f101737a;

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    public void reset() {
        for (AbstractC27034x abstractC27034x : this.f101737a) {
            abstractC27034x.reset();
        }
    }

    public C27008p(Map<DecodeHintType, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new C27000h());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new C27029s());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new C27002j());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C27036z());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C27000h());
            arrayList.add(new C27002j());
            arrayList.add(new C27036z());
        }
        this.f101737a = (AbstractC27034x[]) arrayList.toArray(f101736b);
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z11;
        Collection collection;
        boolean z12;
        int[] iArrM108760p = AbstractC27034x.m108760p(c33701a);
        for (AbstractC27034x abstractC27034x : this.f101737a) {
            try {
                C26984k c26984kMo108745m = abstractC27034x.mo108745m(i11, c33701a, iArrM108760p, map);
                if (c26984kMo108745m.m108608b() == BarcodeFormat.EAN_13 && c26984kMo108745m.m108613g().charAt(0) == '0') {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                }
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11 && z12) {
                    C26984k c26984k = new C26984k(c26984kMo108745m.m108613g().substring(1), c26984kMo108745m.m108610d(), c26984kMo108745m.m108612f(), BarcodeFormat.UPC_A);
                    c26984k.m108615i(c26984kMo108745m.m108611e());
                    return c26984k;
                }
                return c26984kMo108745m;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
