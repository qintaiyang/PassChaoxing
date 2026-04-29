package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27589b5 extends AbstractC27639g5 {

    /* renamed from: a */
    private final AbstractC27741q7[] f103916a;

    public C27589b5(Map<EnumC27685l1, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(EnumC27685l1.f104399c);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new C27716o2());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new C27691l7());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new C27736q2());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C27759s7());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C27716o2());
            arrayList.add(new C27736q2());
            arrayList.add(new C27759s7());
        }
        this.f103916a = (AbstractC27741q7[]) arrayList.toArray(new AbstractC27741q7[arrayList.size()]);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        boolean z11;
        Collection collection;
        boolean z12;
        Iterator<int[]> it = AbstractC27741q7.m111902b(c27742r).iterator();
        while (it.hasNext()) {
            int[] next = it.next();
            for (AbstractC27741q7 abstractC27741q7 : this.f103916a) {
                try {
                    C27758s6 c27758s6Mo111643a = abstractC27741q7.mo111643a(i11, c27742r, next, map);
                    if (c27758s6Mo111643a.m112036c() == BarcodeFormat.EAN_13 && c27758s6Mo111643a.m112045k().charAt(0) == '0') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (map == null) {
                        collection = null;
                    } else {
                        collection = (Collection) map.get(EnumC27685l1.f104399c);
                    }
                    if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z11 && z12) {
                        return new C27758s6(c27758s6Mo111643a.m112045k().substring(1), c27758s6Mo111643a.m112043i(), c27758s6Mo111643a.m112044j(), BarcodeFormat.UPC_A);
                    }
                    return c27758s6Mo111643a;
                } catch (C27573a unused) {
                }
            }
        }
        throw C27573a.m110993a();
    }
}
