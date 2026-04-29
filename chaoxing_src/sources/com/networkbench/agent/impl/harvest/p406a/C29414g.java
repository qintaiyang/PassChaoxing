package com.networkbench.agent.impl.harvest.p406a;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29705p;
import java.net.HttpURLConnection;
import java.text.MessageFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29414g extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return TextUtils.isEmpty(C29705p.m119822v().m119834L()) ? MessageFormat.format("{0}?version={1}", m118424a("/reportCrash"), NBSAgent.getHttpDataVersion()) : MessageFormat.format("{0}?version={1}&token={2}", m118424a("/reportCrash"), NBSAgent.getHttpDataVersion(), C29705p.m119822v().m119834L());
    }

    public C29414g(String str, boolean z11) {
        super(str, z11);
        m118425b("CrashDataUrl");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        try {
            abstractC29433c.mo118470a(str);
        } catch (Throwable unused) {
        }
        return super.mo118344a(str, abstractC29433c);
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }
}
