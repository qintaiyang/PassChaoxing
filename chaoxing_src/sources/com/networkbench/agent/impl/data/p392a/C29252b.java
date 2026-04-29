package com.networkbench.agent.impl.data.p392a;

import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29252b {

    /* renamed from: a */
    public static C29252b f110375a = new C29252b();

    /* renamed from: b */
    private static final String f110376b = "NBSAgent.ActionPageManager";

    /* renamed from: c */
    private static final int f110377c = 256;

    /* renamed from: d */
    private final Map<String, String> f110378d = new ConcurrentHashMap();

    /* renamed from: a */
    public void m117551a(String str, String str2) {
        if (!C29713x.m120074c(str) && !C29713x.m120074c(str2)) {
            if (this.f110378d.size() >= 256) {
                Logger.warning(f110376b, "page alias is over flow");
                return;
            } else {
                this.f110378d.put(str, str2);
                return;
            }
        }
        Logger.warning(f110376b, "realPageName:" + str + ", aliasName:" + str2);
    }

    private C29252b() {
    }

    /* renamed from: b */
    public String m117552b(String str) {
        if (C29713x.m120074c(str) || !this.f110378d.containsKey(str)) {
            return "";
        }
        return this.f110378d.get(str);
    }

    /* renamed from: a */
    public String m117550a(String str) {
        if (C29713x.m120074c(str)) {
            return "";
        }
        return !this.f110378d.containsKey(str) ? str : this.f110378d.get(str);
    }
}
