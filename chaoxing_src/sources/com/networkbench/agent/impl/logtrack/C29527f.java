package com.networkbench.agent.impl.logtrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29527f implements LoganProtocolHandler {

    /* renamed from: d */
    private static C29527f f111417d;

    /* renamed from: a */
    private LoganProtocolHandler f111418a;

    /* renamed from: b */
    private boolean f111419b;

    /* renamed from: c */
    private OnLoganProtocolStatus f111420c;

    /* renamed from: a */
    public static C29527f m118733a() {
        if (f111417d == null) {
            synchronized (C29527f.class) {
                f111417d = new C29527f();
            }
        }
        return f111417d;
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_debug(boolean z11) {
        LoganProtocolHandler loganProtocolHandler = this.f111418a;
        if (loganProtocolHandler != null) {
            loganProtocolHandler.logan_debug(z11);
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_flush() {
        LoganProtocolHandler loganProtocolHandler = this.f111418a;
        if (loganProtocolHandler != null) {
            loganProtocolHandler.logan_flush();
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_init(String str, String str2, int i11, String str3, String str4) {
        if (this.f111419b) {
            return;
        }
        if (!CLoganProtocol.m118682a()) {
            this.f111418a = null;
            return;
        }
        CLoganProtocol cLoganProtocolM118683b = CLoganProtocol.m118683b();
        this.f111418a = cLoganProtocolM118683b;
        cLoganProtocolM118683b.setOnLoganProtocolStatus(this.f111420c);
        this.f111418a.logan_init(str, str2, i11, str3, str4);
        this.f111419b = true;
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_open(String str) {
        LoganProtocolHandler loganProtocolHandler = this.f111418a;
        if (loganProtocolHandler != null) {
            loganProtocolHandler.logan_open(str);
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_write(String str, String str2, long j11, String str3, String str4, String str5, String str6, int i11, int i12) {
        LoganProtocolHandler loganProtocolHandler = this.f111418a;
        if (loganProtocolHandler != null) {
            loganProtocolHandler.logan_write(str, str2, j11, str3, str4, str5, str6, i11, i12);
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void setOnLoganProtocolStatus(OnLoganProtocolStatus onLoganProtocolStatus) {
        this.f111420c = onLoganProtocolStatus;
    }

    private C29527f() {
    }
}
