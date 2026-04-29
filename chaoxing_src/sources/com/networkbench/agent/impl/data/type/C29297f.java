package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.util.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29297f {

    /* renamed from: a */
    public static C29297f f110663a = new C29297f();

    /* renamed from: b */
    private static final String f110664b = "NBSAgent.AppPhaseManager";

    /* renamed from: c */
    private AtomicInteger f110665c = new AtomicInteger(0);

    /* renamed from: d */
    private long f110666d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.type.f$a */
    public enum a {
        RUNNING(0),
        FIRST_RUN(1),
        COLD_RUN(2),
        HOT_RUN(3),
        BACKGROUND_SWITCH(8),
        BACKGROUND(9);


        /* renamed from: g */
        private int f110674g;

        /* renamed from: a */
        public int m117920a() {
            return this.f110674g;
        }

        a(int i11) {
            this.f110674g = i11;
        }
    }

    /* renamed from: a */
    public void m117914a(a aVar) {
        Logger.debug(f110664b, "set app phase to " + aVar.name());
        this.f110665c.set(aVar.m117920a());
        this.f110666d = System.currentTimeMillis();
    }

    /* renamed from: b */
    public long m117915b() {
        return this.f110666d;
    }

    /* renamed from: b */
    public boolean m117916b(a aVar) {
        return this.f110665c.get() == aVar.f110674g;
    }

    /* renamed from: c */
    public boolean m117917c() {
        return this.f110665c.get() == a.FIRST_RUN.f110674g || this.f110665c.get() == a.COLD_RUN.f110674g;
    }

    /* renamed from: d */
    public boolean m117918d() {
        return this.f110665c.get() == a.BACKGROUND.f110674g;
    }

    private C29297f() {
        m117914a(a.RUNNING);
    }

    /* renamed from: a */
    public int m117913a() {
        return this.f110665c.get();
    }
}
