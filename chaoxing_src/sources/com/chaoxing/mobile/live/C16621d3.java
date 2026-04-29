package com.chaoxing.mobile.live;

import com.chaoxing.study.account.AccountManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16621d3 {

    /* renamed from: a */
    public static final Map<String, Boolean> f59331a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final Map<String, Boolean> f59332b = new ConcurrentHashMap();

    /* renamed from: d */
    public static void m64610d(boolean status) {
        f59332b.put(AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(status));
    }

    /* renamed from: e */
    public static void m64611e(boolean status) {
        f59331a.put(AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(status));
    }

    /* renamed from: a */
    public static boolean m64607a() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (f59332b.get(puid) == null) {
            return false;
        }
        return f59331a.get(puid).booleanValue();
    }

    /* renamed from: b */
    public static boolean m64608b() {
        if (!m64609c() && !m64607a()) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m64609c() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Map<String, Boolean> map = f59331a;
        if (map.get(puid) == null) {
            return false;
        }
        return map.get(puid).booleanValue();
    }
}
