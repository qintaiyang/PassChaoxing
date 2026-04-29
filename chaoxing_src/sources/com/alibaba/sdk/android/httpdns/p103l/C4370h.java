package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.p093b.C4311a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4370h {

    /* renamed from: a */
    private final C4369g f9291a = new C4369g();

    /* renamed from: a */
    private final HashMap<String, C4369g> f9293a = new HashMap<>();

    /* renamed from: a */
    private final Object f9292a = new Object();

    /* renamed from: a */
    public C4369g m11602a(String str) {
        C4369g c4369g;
        if (str == null || str.isEmpty()) {
            return this.f9291a;
        }
        C4369g c4369g2 = this.f9293a.get(str);
        if (c4369g2 != null) {
            return c4369g2;
        }
        synchronized (this.f9292a) {
            try {
                c4369g = this.f9293a.get(str);
                if (c4369g == null) {
                    c4369g = new C4369g();
                    this.f9293a.put(str, c4369g);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4369g;
    }

    /* renamed from: a */
    public List<C4311a> m11603a() {
        ArrayList arrayList = new ArrayList(this.f9291a.m11599a());
        if (this.f9293a.size() <= 0) {
            return arrayList;
        }
        synchronized (this.f9292a) {
            try {
                Iterator<C4369g> it = this.f9293a.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(it.next().m11599a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public List<C4311a> m11604a(List<String> list) {
        ArrayList arrayList = new ArrayList(this.f9291a.m11600a(list));
        if (this.f9293a.size() <= 0) {
            return arrayList;
        }
        synchronized (this.f9292a) {
            try {
                Iterator<C4369g> it = this.f9293a.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(it.next().m11600a(list));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }
}
