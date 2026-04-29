package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30887b implements InterfaceC30891f {

    /* renamed from: a */
    private static Map<String, Boolean> f118866a = new HashMap();

    /* renamed from: b */
    private static Object f118867b = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    public static class a {

        /* renamed from: a */
        private static final C30887b f118868a = new C30887b();

        private a() {
        }
    }

    /* renamed from: a */
    public void m125939a() {
        synchronized (f118867b) {
            f118866a.clear();
        }
    }

    private C30887b() {
    }

    /* renamed from: b */
    public static C30887b m125938b() {
        return a.f118868a;
    }

    /* renamed from: a */
    public static boolean m125937a(String str) {
        if (!C30889d.m125943a(str)) {
            return false;
        }
        synchronized (f118867b) {
            try {
                if (!f118866a.containsKey(str)) {
                    return true;
                }
                return f118866a.get(str).booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.umeng.commonsdk.config.InterfaceC30891f
    /* renamed from: a */
    public void mo125940a(String str, Boolean bool) {
        if (C30889d.m125943a(str)) {
            synchronized (f118867b) {
                try {
                    Map<String, Boolean> map = f118866a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
