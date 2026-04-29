package com.chaoxing.aivoiceui.p176ui.chat.selection;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5550e {

    /* renamed from: b */
    public static final C5550e f16633b = new C5550e();

    /* renamed from: a */
    public final Map<Integer, C5562q> f16634a = new HashMap();

    /* renamed from: c */
    public static C5550e m18197c() {
        return f16633b;
    }

    /* renamed from: a */
    public void m18198a(int i9, C5562q c5562q) {
        if (c5562q != null) {
            this.f16634a.put(Integer.valueOf(i9), c5562q);
        }
    }

    /* renamed from: b */
    public C5562q m18199b(int i9) {
        return this.f16634a.get(Integer.valueOf(i9));
    }

    /* renamed from: d */
    public void m18200d(int i9) {
        this.f16634a.remove(Integer.valueOf(i9));
    }

    /* renamed from: e */
    public void m18201e(C5562q c5562q) {
        if (this.f16634a.isEmpty()) {
            return;
        }
        for (C5562q c5562q2 : this.f16634a.values()) {
            if (c5562q != c5562q2 && !c5562q2.m18315t()) {
                c5562q2.m18316u();
            }
        }
    }
}
