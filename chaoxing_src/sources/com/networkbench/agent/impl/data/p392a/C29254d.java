package com.networkbench.agent.impl.data.p392a;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29254d {

    /* renamed from: c */
    private static final InterfaceC29242e f110398c = C29243f.m117462a();

    /* renamed from: a */
    public static ConcurrentHashMap<String, C29253c> f110396a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public static List<C29253c> f110397b = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static synchronized void m117560a(C29316a c29316a) {
        if (C29705p.m119822v().m119883ah()) {
            if (f110396a.size() == 0) {
                return;
            }
            Iterator<C29253c> it = f110396a.values().iterator();
            while (it.hasNext()) {
                it.next().f110380b.m117572a(c29316a);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m117561a(String str) {
        if (f110396a.get(str) != null) {
            C29253c c29253c = f110396a.get(str);
            if (!c29253c.f110379a) {
                return;
            } else {
                f110396a.remove(c29253c);
            }
        }
        f110396a.put(str, new C29253c(str, ScreenNameManager.getCurrentScreenName()));
    }

    /* renamed from: a */
    public static synchronized void m117562a(String str, String str2, Map<String, Object> map) {
        C29253c c29253c = f110396a.get(str);
        if (c29253c != null) {
            if (System.currentTimeMillis() - c29253c.m117556a() > 60000) {
                f110398c.mo117454a("trace 超时60秒, 数据清除...");
            } else if (!c29253c.f110379a) {
                c29253c.f110380b.m117571a(System.currentTimeMillis());
                c29253c.m117558a(map);
                c29253c.m117557a(str2);
                f110397b.add(c29253c);
                c29253c.f110379a = true;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m117559a() {
        try {
            ArrayList arrayList = new ArrayList();
            for (C29253c c29253c : f110397b) {
                if (System.currentTimeMillis() - c29253c.f110380b.m117573b() >= 5) {
                    Harvest.getInstance().getHarvestData().getNbsEventActions().mo117699a(c29253c);
                    arrayList.add(c29253c);
                }
            }
            f110397b.removeAll(arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
