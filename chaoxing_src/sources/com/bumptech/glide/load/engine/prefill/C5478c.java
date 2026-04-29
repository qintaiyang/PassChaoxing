package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5478c {

    /* renamed from: a */
    public final Map<C5479d, Integer> f16087a;

    /* renamed from: b */
    public final List<C5479d> f16088b;

    /* renamed from: c */
    public int f16089c;

    /* renamed from: d */
    public int f16090d;

    /* renamed from: a */
    public int m17894a() {
        return this.f16089c;
    }

    /* renamed from: b */
    public boolean m17895b() {
        return this.f16089c == 0;
    }

    /* renamed from: c */
    public C5479d m17896c() {
        C5479d c5479d = this.f16088b.get(this.f16090d);
        Integer num = this.f16087a.get(c5479d);
        if (num.intValue() == 1) {
            this.f16087a.remove(c5479d);
            this.f16088b.remove(this.f16090d);
        } else {
            this.f16087a.put(c5479d, Integer.valueOf(num.intValue() - 1));
        }
        this.f16089c--;
        this.f16090d = this.f16088b.isEmpty() ? 0 : (this.f16090d + 1) % this.f16088b.size();
        return c5479d;
    }

    public C5478c(Map<C5479d, Integer> map) {
        this.f16087a = map;
        this.f16088b = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.f16089c += it.next().intValue();
        }
    }
}
