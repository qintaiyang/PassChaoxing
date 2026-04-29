package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29705p;
import java.net.HttpURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29423p extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118446d();
    }

    /* renamed from: d */
    private String m118446d() {
        return m118424a("/reportSpanData?version=" + NBSAgent.getTaskDataVersion() + "&token=" + C29705p.m119822v().m119834L());
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        abstractC29433c.m118482d(str);
        try {
            this.f111122d.mo117454a("TransactionSpanUrl response body is:" + str);
            abstractC29433c.mo118470a(str);
        } catch (Exception e11) {
            this.f111122d.mo117455a("error parseResult in TransactionSpanUrl", e11);
        }
        return super.mo118344a(str, abstractC29433c);
    }

    public C29423p(String str, boolean z11) {
        super(str, z11);
        m118425b("TransactionSpanUrl");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }
}
