package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import java.net.HttpURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29404a extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public HttpURLConnection mo118346a(HttpURLConnection httpURLConnection) {
        return httpURLConnection;
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118424a("/getMobileAPIHost");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
    }

    public C29404a(String str, boolean z11) {
        super(str, z11);
        m118425b("ActionSelectUrl");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        abstractC29433c.m118479b(str);
        try {
            abstractC29433c.mo118470a(str);
        } catch (Throwable th2) {
            this.f111122d.mo117455a("ActionSelectUrl get response error", th2);
        }
        return super.mo118344a(str, abstractC29433c);
    }
}
