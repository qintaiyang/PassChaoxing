package com.networkbench.agent.impl.p396e.p397a;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.NetworkPerfMetrics;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.p396e.InterfaceC29309a;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p396e.p398b.C29317b;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.plugin.p421f.C29593c;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29314e extends C29313d {

    /* renamed from: c */
    private static final InterfaceC29242e f110726c = C29243f.m117462a();

    /* renamed from: a */
    private C29310a f110727a;

    /* renamed from: b */
    private C29311b f110728b;

    @Override // com.networkbench.agent.impl.p396e.p397a.C29313d, com.networkbench.agent.impl.p396e.p397a.InterfaceC29312c
    /* renamed from: a */
    public void mo117975a(InterfaceC29309a interfaceC29309a) {
        super.mo117975a(interfaceC29309a);
        if (interfaceC29309a instanceof C29318c) {
            C29318c c29318c = (C29318c) interfaceC29309a;
            if (!C29598h.f111755b || c29318c.m118024e() == null) {
                m117982a(c29318c);
                return;
            }
            f110726c.mo117454a("enter TransactionStateMeasurementConsumer after_error scene");
            ActionData actionDataM117974a = this.f110727a.m117974a(c29318c.m118023d());
            C29285f c29285f = new C29285f(c29318c.m118024e());
            actionDataM117974a.setErrorInfo(c29285f.m117817m(), c29285f.m117809e());
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NetworkPerfMetrics networkPerfMetrics = new NetworkPerfMetrics();
                    networkPerfMetrics.getActionDatas().add(actionDataM117974a);
                    networkPerfMetrics.getErrorDatas().m117826a(c29285f);
                    NBSAppAgent.debugLog(networkPerfMetrics.asJsonObject().toString(), "TingyunSDK_network");
                }
            } catch (Throwable th2) {
                C29245h.m117490q("addNetwork error debuglog has error :" + th2.getMessage());
            }
            if (!c29285f.m117814j().startsWith("http")) {
                m117982a(c29318c);
                return;
            }
            C29593c c29593c = new C29593c(actionDataM117974a, c29285f);
            C29598h.m119057a(c29593c);
            c29593c.m119066d();
        }
    }

    public C29314e(C29310a c29310a, C29311b c29311b) {
        super(EnumC29327f.MixNetwork);
        this.f110727a = c29310a;
        this.f110728b = c29311b;
    }

    /* renamed from: a */
    public void m117982a(C29318c c29318c) {
        f110726c.mo117454a("not NetworkErrorScene");
        C29316a c29316aM118023d = c29318c.m118023d();
        C29317b c29317bM118024e = c29318c.m118024e();
        if (c29318c.m118024e() != null) {
            this.f110728b.mo117975a(c29317bM118024e);
            C29285f c29285f = new C29285f(c29317bM118024e);
            c29316aM118023d.m117989a(c29285f.m117817m(), c29285f.m117809e());
        }
        this.f110727a.mo117975a((InterfaceC29309a) c29316aM118023d);
    }
}
