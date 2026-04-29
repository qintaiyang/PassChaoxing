package com.huawei.hms.scankit.p319p;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27693m {

    /* renamed from: a */
    private final Map<Integer, Integer> f104426a = new HashMap();

    /* renamed from: a */
    public void m111646a(int i11) {
        Integer num = this.f104426a.get(Integer.valueOf(i11));
        if (num == null) {
            num = 0;
        }
        this.f104426a.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() + 1));
    }

    /* renamed from: a */
    public int[] m111647a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f104426a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return C27709n5.m111750a(arrayList);
    }
}
