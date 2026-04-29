package com.networkbench.agent.impl.data.p392a;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29261k {

    /* renamed from: b */
    private static final InterfaceC29242e f110461b = C29243f.m117462a();

    /* renamed from: a */
    public static ConcurrentHashMap<String, C29260j> f110460a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static synchronized void m117637a(C29316a c29316a) {
        c29316a.f110733c = Thread.currentThread().getId();
        c29316a.f110734d = Thread.currentThread().getName();
        Iterator<C29260j> it = f110460a.values().iterator();
        while (it.hasNext()) {
            it.next().f110447d.f110484a.add(c29316a);
        }
    }

    /* renamed from: b */
    public static synchronized C29260j m117639b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.contains("#")) {
                str = "custom#" + str;
            }
            C29260j c29260j = f110460a.get(str);
            if (c29260j == null) {
                return null;
            }
            c29260j.m117631a(System.currentTimeMillis());
            return c29260j;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m117638a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!str.contains("#")) {
            str = "custom#" + str;
        }
        if (f110460a.get(str) != null) {
            m117639b(str);
        }
        f110460a.put(str, new C29260j(System.currentTimeMillis(), -1, str));
    }

    /* renamed from: a */
    public static synchronized void m117636a() {
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : f110460a.keySet()) {
                C29260j c29260j = f110460a.get(str);
                if (c29260j != null && c29260j.m117633b() <= 18000) {
                    f110461b.mo117460d("action add to nbs event actions");
                    if (System.currentTimeMillis() - c29260j.f110447d.m117674b() >= 5) {
                        Harvest.getInstance().getHarvestData().getNbsEventActions().mo117699a(c29260j);
                        arrayList.add(str);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f110460a.remove((String) it.next());
            }
        } catch (Throwable unused) {
        }
    }
}
