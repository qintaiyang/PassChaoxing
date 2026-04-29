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
import p866px.C39151e;
import p901qx.C39347d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27007o extends AbstractC27009q {

    /* renamed from: b */
    public static final AbstractC27009q[] f101734b = new AbstractC27009q[0];

    /* renamed from: a */
    public final AbstractC27009q[] f101735a;

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException {
        for (AbstractC27009q abstractC27009q : this.f101735a) {
            try {
                return abstractC27009q.mo108644b(i11, c33701a, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    public void reset() {
        for (AbstractC27009q abstractC27009q : this.f101735a) {
            abstractC27009q.reset();
        }
    }

    public C27007o(Map<DecodeHintType, ?> map) {
        Collection collection;
        boolean z11;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        }
        if (map != null && map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C27008p(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new C26996d(z11));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new C26998f());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new C26995c());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new C27005m());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new C26992a());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new C39151e());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new C39347d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C27008p(map));
            arrayList.add(new C26996d());
            arrayList.add(new C26992a());
            arrayList.add(new C26998f());
            arrayList.add(new C26995c());
            arrayList.add(new C27005m());
            arrayList.add(new C39151e());
            arrayList.add(new C39347d());
        }
        this.f101735a = (AbstractC27009q[]) arrayList.toArray(f101734b);
    }
}
