package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.p060b.C3785a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3844h {

    /* renamed from: a */
    private final C3843g f7564a = new C3843g();

    /* renamed from: a */
    private final HashMap<String, C3843g> f7566a = new HashMap<>();

    /* renamed from: a */
    private final Object f7565a = new Object();

    /* renamed from: a */
    public C3843g m8320a(String str) {
        C3843g c3843g;
        if (str == null || str.isEmpty()) {
            return this.f7564a;
        }
        C3843g c3843g2 = this.f7566a.get(str);
        if (c3843g2 != null) {
            return c3843g2;
        }
        synchronized (this.f7565a) {
            try {
                c3843g = this.f7566a.get(str);
                if (c3843g == null) {
                    c3843g = new C3843g();
                    this.f7566a.put(str, c3843g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3843g;
    }

    /* renamed from: a */
    public List<C3785a> m8321a() {
        ArrayList arrayList = new ArrayList(this.f7564a.m8317a());
        if (this.f7566a.size() <= 0) {
            return arrayList;
        }
        synchronized (this.f7565a) {
            try {
                Iterator<C3843g> it = this.f7566a.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(it.next().m8317a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public List<C3785a> m8322a(List<String> list) {
        ArrayList arrayList = new ArrayList(this.f7564a.m8318a(list));
        if (this.f7566a.size() <= 0) {
            return arrayList;
        }
        synchronized (this.f7565a) {
            try {
                Iterator<C3843g> it = this.f7566a.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(it.next().m8318a(list));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
