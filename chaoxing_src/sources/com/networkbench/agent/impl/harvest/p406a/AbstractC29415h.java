package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.harvest.p409c.C29432b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import java.net.HttpURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29415h {

    /* renamed from: a */
    private boolean f111120a;

    /* renamed from: b */
    private String f111121b;

    /* renamed from: d */
    protected final InterfaceC29242e f111122d = C29243f.m117462a();

    /* renamed from: e */
    protected String f111123e;

    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        return abstractC29433c;
    }

    /* renamed from: a */
    public abstract String mo118345a();

    /* renamed from: b */
    public void m118425b(String str) {
        this.f111121b = str;
    }

    /* renamed from: b */
    public abstract void mo118347b(HttpURLConnection httpURLConnection);

    /* renamed from: c */
    public void mo118427c(HttpURLConnection httpURLConnection) {
    }

    /* renamed from: c */
    private String m118423c(String str) {
        return str.startsWith("04") ? str.substring(2) : str;
    }

    /* renamed from: a */
    public void mo118421a(long j11) {
    }

    /* renamed from: b */
    public AbstractC29433c mo118420b() {
        return new C29432b();
    }

    public AbstractC29415h(String str, boolean z11) {
        this.f111123e = str;
        this.f111120a = z11;
    }

    /* renamed from: a */
    public String m118424a(String str) {
        if (this.f111123e.startsWith("http")) {
            return this.f111123e + str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f111120a ? "https://" : "http://");
        sb2.append(this.f111123e);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: c */
    public String m118426c() {
        return this.f111121b;
    }

    /* renamed from: a */
    public HttpURLConnection mo118346a(HttpURLConnection httpURLConnection) {
        if (C29705p.m119822v().f112239C) {
            this.f111122d.mo117454a("SM4_SECRET_VALUE:" + C29412e.f111116b);
            if (!C29713x.m120074c(C29412e.f111116b)) {
                String strM118423c = m118423c(C29412e.f111116b);
                this.f111122d.mo117454a("format secret value:" + strM118423c);
                httpURLConnection.setRequestProperty(C29412e.f111115a, strM118423c);
            }
        }
        return httpURLConnection;
    }
}
