package com.networkbench.agent.impl.data.p392a;

import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29264n {

    /* renamed from: a */
    public static C29263m f110480a;

    /* renamed from: b */
    public static C29263m f110481b;

    /* renamed from: d */
    private static final InterfaceC29242e f110483d = C29243f.m117462a();

    /* renamed from: c */
    public static ConcurrentHashMap<Integer, C29263m> f110482c = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static void m117664a(C29316a c29316a) {
        C29265o c29265o;
        C29265o c29265o2;
        if (f110480a == null && f110481b == null) {
            return;
        }
        c29316a.f110733c = Thread.currentThread().getId() + new SecureRandom().nextInt(20) + 1;
        c29316a.f110734d = Thread.currentThread().getName() + c29316a.f110733c;
        C29107b c29107bM117990c = c29316a.m117990c();
        C29263m c29263m = f110480a;
        c29107bM117990c.m116773a(c29263m == null ? f110481b.f110468g : c29263m.f110468g);
        C29263m c29263m2 = f110480a;
        if (c29263m2 != null && (c29265o2 = c29263m2.f110467f) != null) {
            c29265o2.m117673a(c29316a);
            return;
        }
        C29263m c29263m3 = f110481b;
        if (c29263m3 == null || (c29265o = c29263m3.f110467f) == null) {
            return;
        }
        c29265o.m117673a(c29316a);
    }

    /* renamed from: a */
    public static synchronized void m117663a(SlowStartState.ListenerActionType listenerActionType, String str, boolean z11, int i11, long j11, int i12) {
        if (z11) {
            try {
                Harvest.addActionAndInteraction(C37120q0.f137321d + listenerActionType.name(), str, str);
                if (Harvest.isDisabled()) {
                    return;
                }
                C29258h.f110429a = str;
                C29258h.m117603a(listenerActionType.name(), str, str, i11);
                C29263m c29263m = new C29263m(j11, -1, str);
                C29263m c29263m2 = f110480a;
                if (c29263m2 == null) {
                    f110480a = c29263m;
                } else {
                    c29263m2.m117654a(c29263m2, c29263m);
                }
                c29263m.m117659b(f110480a.f110466e);
                f110482c.put(Integer.valueOf(i12), c29263m);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static synchronized C29263m m117662a(int i11, long j11, String str, Map<String, Object> map) {
        try {
            C29263m c29263m = f110482c.get(Integer.valueOf(i11));
            if (c29263m == null) {
                return null;
            }
            if (map != null && map.size() > 0) {
                c29263m.f110464c.putAll(map);
            }
            c29263m.m117655a(str);
            return m117661a(i11, j11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized C29263m m117661a(int i11, long j11) {
        try {
            C29263m c29263m = f110482c.get(Integer.valueOf(i11));
            if (c29263m == null) {
                return null;
            }
            c29263m.m117652a(j11);
            C29263m c29263m2 = f110480a;
            if (c29263m2 == null) {
                return null;
            }
            if (c29263m.equals(c29263m2)) {
                if (c29263m.m117650a() <= 18000) {
                    f110483d.mo117460d("action add to nbs event actions");
                    Harvest.getInstance().getHarvestData().getNbsEventActions().mo117699a(c29263m);
                }
                f110483d.mo117460d("action : " + c29263m.asJsonArray());
                f110480a = null;
                f110482c.clear();
            }
            C29258h.f110429a = "";
            return c29263m;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
