package com.chaoxing.mobile.note.manager;

import com.chaoxing.mobile.note.bean.C17326a;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17369k {

    /* renamed from: b */
    public static C17369k f62247b;

    /* renamed from: a */
    public List<C17326a> f62248a = new ArrayList();

    /* renamed from: c */
    public static C17369k m67541c() {
        if (f62247b == null) {
            f62247b = new C17369k();
        }
        return f62247b;
    }

    /* renamed from: a */
    public void m67542a() {
        this.f62248a.clear();
    }

    /* renamed from: b */
    public int m67543b(String cid) {
        new ArrayList(this.f62248a);
        for (C17326a c17326a : this.f62248a) {
            if (C26117w.m106852d(cid, c17326a.m67052a())) {
                return c17326a.m67053b();
            }
        }
        return 0;
    }

    /* renamed from: d */
    public void m67544d(String cid, int count) {
        Iterator it = new ArrayList(this.f62248a).iterator();
        while (it.hasNext()) {
            C17326a c17326a = (C17326a) it.next();
            if (C26117w.m106852d(cid, c17326a.m67052a())) {
                c17326a.m67055d(count);
                return;
            }
        }
        this.f62248a.add(new C17326a(cid, count));
    }
}
