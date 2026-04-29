package com.google.zxing.pdf417.decoder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import sx.C40104a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27039b {

    /* renamed from: a */
    public final Map<Integer, Integer> f101837a = new HashMap();

    /* renamed from: a */
    public Integer m108778a(int i11) {
        return this.f101837a.get(Integer.valueOf(i11));
    }

    /* renamed from: b */
    public int[] m108779b() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f101837a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return C40104a.m163036c(arrayList);
    }

    /* renamed from: c */
    public void m108780c(int i11) {
        Integer num = this.f101837a.get(Integer.valueOf(i11));
        if (num == null) {
            num = 0;
        }
        this.f101837a.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() + 1));
    }
}
