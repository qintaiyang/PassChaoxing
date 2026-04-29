package com.networkbench.agent.impl.p396e.p398b;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p374a.p375a.C29106a;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p396e.C29315b;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29318c extends C29315b {

    /* renamed from: c */
    NBSTransactionState f110758c;

    /* renamed from: d */
    C29107b f110759d;

    /* renamed from: e */
    private C29316a f110760e;

    /* renamed from: f */
    private C29317b f110761f;

    /* renamed from: g */
    private C29106a f110762g;

    public C29318c(NBSTransactionState nBSTransactionState) {
        super(EnumC29327f.MixNetwork);
        this.f110758c = nBSTransactionState;
        this.f110759d = nBSTransactionState.getTransactionData();
        if (nBSTransactionState.isNetworkExist()) {
            this.f110762g = nBSTransactionState.getErrorData();
        }
        if (nBSTransactionState.getStatusCode() == 0) {
            nBSTransactionState.setStatusCode(-1);
        }
        m118020f();
    }

    /* renamed from: f */
    private void m118020f() {
        this.f110759d.m116789e(C29705p.m119822v().m119912d(this.f110759d.m116757B()));
        if (this.f110762g != null) {
            NBSTransactionState nBSTransactionState = this.f110758c;
            C29106a c29106a = this.f110762g;
            C29317b c29317b = new C29317b(nBSTransactionState, c29106a.f109748a, c29106a.f109749b, c29106a.f109750c);
            this.f110761f = c29317b;
            c29317b.m117997a(this.f110759d.m116808s());
        }
        C29316a c29316a = new C29316a(this.f110759d);
        this.f110760e = c29316a;
        C29709t.m120042b(c29316a);
    }

    /* renamed from: a */
    public void m118021a(String str) {
        C29317b c29317b = this.f110761f;
        if (c29317b != null) {
            if (str == null) {
                str = "";
            }
            c29317b.m118003c(str);
        }
    }

    /* renamed from: c */
    public boolean m118022c() {
        return C29709t.m120051d(this.f110759d.m116807r());
    }

    /* renamed from: d */
    public C29316a m118023d() {
        return this.f110760e;
    }

    /* renamed from: e */
    public C29317b m118024e() {
        return this.f110761f;
    }
}
