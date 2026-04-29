package com.chaoxing.aivoiceui.p209ui.chat.selection;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6076e {

    /* renamed from: b */
    public static final C6076e f18360b = new C6076e();

    /* renamed from: a */
    public final Map<Integer, C6088q> f18361a = new HashMap();

    /* renamed from: c */
    public static C6076e m21446c() {
        return f18360b;
    }

    /* renamed from: a */
    public void m21447a(int i11, C6088q c6088q) {
        if (c6088q != null) {
            this.f18361a.put(Integer.valueOf(i11), c6088q);
        }
    }

    /* renamed from: b */
    public C6088q m21448b(int i11) {
        return this.f18361a.get(Integer.valueOf(i11));
    }

    /* renamed from: d */
    public void m21449d(int i11) {
        this.f18361a.remove(Integer.valueOf(i11));
    }

    /* renamed from: e */
    public void m21450e(C6088q c6088q) {
        if (this.f18361a.isEmpty()) {
            return;
        }
        for (C6088q c6088q2 : this.f18361a.values()) {
            if (c6088q != c6088q2 && !c6088q2.m21564t()) {
                c6088q2.m21565u();
            }
        }
    }
}
