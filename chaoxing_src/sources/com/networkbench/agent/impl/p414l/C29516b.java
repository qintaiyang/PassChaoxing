package com.networkbench.agent.impl.p414l;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.util.C29705p;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.l.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29516b {

    /* renamed from: b */
    public AtomicBoolean f111325b = new AtomicBoolean(false);

    /* renamed from: a */
    C29515a f111324a = new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.BROWSER_DATA_STORE_PATH);

    /* renamed from: a */
    public static C29516b m118669a() {
        return a.f111326a;
    }

    /* renamed from: b */
    public synchronized Map<String, ?> m118673b() {
        return this.f111324a.m118663a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.l.b$a */
    public static class a {

        /* renamed from: a */
        public static C29516b f111326a = new C29516b();

        private a() {
        }
    }

    /* renamed from: a */
    public synchronized void m118672a(String str, long j11) {
        this.f111324a.m118665a(str, j11);
    }

    /* renamed from: a */
    public synchronized void m118671a(String str) {
        this.f111324a.m118664a(str);
    }

    /* renamed from: a */
    public static void m118670a(String str, long j11, String str2) {
        new C29515a(C29705p.m119822v().m119833K(), str2).m118665a(str, j11);
    }
}
