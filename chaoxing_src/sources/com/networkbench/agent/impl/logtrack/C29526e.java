package com.networkbench.agent.impl.logtrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29526e {

    /* renamed from: a */
    a f111410a;

    /* renamed from: b */
    C29532k f111411b;

    /* renamed from: c */
    C29529h f111412c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.e$a */
    public enum a {
        WRITE,
        SEND,
        FLUSH
    }

    /* renamed from: a */
    public boolean m118732a() {
        C29532k c29532k;
        C29529h c29529h;
        a aVar = this.f111410a;
        if (aVar == null) {
            return false;
        }
        if (aVar == a.SEND && (c29529h = this.f111412c) != null && c29529h.m118751a()) {
            return true;
        }
        return (this.f111410a == a.WRITE && (c29532k = this.f111411b) != null && c29532k.m118763a()) || this.f111410a == a.FLUSH;
    }
}
