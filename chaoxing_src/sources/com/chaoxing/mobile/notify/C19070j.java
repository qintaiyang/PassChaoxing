package com.chaoxing.mobile.notify;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19070j {

    /* renamed from: b */
    public static C19070j f69728b;

    /* renamed from: a */
    public List<String> f69729a = new ArrayList();

    /* renamed from: c */
    public static C19070j m75056c() {
        if (f69728b == null) {
            f69728b = new C19070j();
        }
        return f69728b;
    }

    /* renamed from: a */
    public void m75057a(String id2) {
        if (this.f69729a.contains(id2)) {
            return;
        }
        if (this.f69729a.size() > 99) {
            for (int i11 = 10; i11 >= 0; i11--) {
                this.f69729a.remove(i11);
            }
        }
        this.f69729a.add(id2);
    }

    /* renamed from: b */
    public boolean m75058b(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        return this.f69729a.contains(id2);
    }
}
