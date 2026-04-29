package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27819z4 extends AbstractC27639g5 {

    /* renamed from: b */
    private static final AbstractC27639g5[] f104973b = new AbstractC27639g5[0];

    /* renamed from: a */
    private final AbstractC27639g5[] f104974a;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        for (AbstractC27639g5 abstractC27639g5 : this.f104974a) {
            try {
                return abstractC27639g5.mo111091a(i11, c27742r, map);
            } catch (C27573a unused) {
            }
        }
        throw C27573a.m110993a();
    }

    public C27819z4(Map<EnumC27685l1, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(EnumC27685l1.f104399c);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C27589b5(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new C27761t0(false));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new C27779v0());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new C27743r0());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new C27668j4());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new C27724p0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C27589b5(map));
            arrayList.add(new C27761t0());
            arrayList.add(new C27724p0());
            arrayList.add(new C27779v0());
            arrayList.add(new C27743r0());
            arrayList.add(new C27668j4());
        }
        this.f104974a = (AbstractC27639g5[]) arrayList.toArray(f104973b);
    }
}
