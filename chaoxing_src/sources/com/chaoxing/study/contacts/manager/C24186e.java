package com.chaoxing.study.contacts.manager;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24186e {

    /* renamed from: b */
    public static C24186e f91039b;

    /* renamed from: a */
    public Map<String, b> f91040a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.e$b */
    public class b {

        /* renamed from: a */
        public Object f91041a;

        /* renamed from: b */
        public long f91042b;

        /* renamed from: c */
        public int f91043c;

        public b() {
            this.f91043c = 10000;
        }
    }

    /* renamed from: a */
    public void m98489a(String key, Object obj) {
        m98490b(key, obj, 0);
    }

    /* renamed from: d */
    public <T> T m98492d(String str) {
        return (T) m98493e(str, true);
    }

    /* renamed from: f */
    public static C24186e m98488f() {
        if (f91039b == null) {
            f91039b = new C24186e();
        }
        return f91039b;
    }

    /* renamed from: c */
    public final void m98491c() {
        synchronized (this.f91040a) {
            try {
                Iterator<Map.Entry<String, b>> it = this.f91040a.entrySet().iterator();
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (it.hasNext()) {
                    if (jCurrentTimeMillis - it.next().getValue().f91042b > r4.f91043c) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public <T> T m98493e(String str, boolean z11) {
        b bVarRemove;
        if (z11) {
            synchronized (this.f91040a) {
                bVarRemove = this.f91040a.remove(str);
            }
        } else {
            bVarRemove = this.f91040a.get(str);
            if (bVarRemove != null) {
                bVarRemove.f91042b = System.currentTimeMillis();
            }
        }
        m98491c();
        if (bVarRemove == null) {
            return null;
        }
        return (T) bVarRemove.f91041a;
    }

    /* renamed from: b */
    public void m98490b(String key, Object obj, int validity) {
        m98491c();
        b bVar = new b();
        bVar.f91041a = obj;
        bVar.f91042b = System.currentTimeMillis();
        if (validity > 0) {
            bVar.f91043c = validity;
        }
        synchronized (this.f91040a) {
            this.f91040a.put(key, bVar);
        }
    }
}
