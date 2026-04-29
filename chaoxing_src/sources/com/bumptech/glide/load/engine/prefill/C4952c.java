package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4952c {

    /* renamed from: a */
    public final Map<C4953d, Integer> f14360a;

    /* renamed from: b */
    public final List<C4953d> f14361b;

    /* renamed from: c */
    public int f14362c;

    /* renamed from: d */
    public int f14363d;

    /* renamed from: a */
    public int m14624a() {
        return this.f14362c;
    }

    /* renamed from: b */
    public boolean m14625b() {
        return this.f14362c == 0;
    }

    /* renamed from: c */
    public C4953d m14626c() {
        C4953d c4953d = this.f14361b.get(this.f14363d);
        Integer num = this.f14360a.get(c4953d);
        if (num.intValue() == 1) {
            this.f14360a.remove(c4953d);
            this.f14361b.remove(this.f14363d);
        } else {
            this.f14360a.put(c4953d, Integer.valueOf(num.intValue() - 1));
        }
        this.f14362c--;
        this.f14363d = this.f14361b.isEmpty() ? 0 : (this.f14363d + 1) % this.f14361b.size();
        return c4953d;
    }

    public C4952c(Map<C4953d, Integer> map) {
        this.f14360a = map;
        this.f14361b = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.f14362c += it.next().intValue();
        }
    }
}
