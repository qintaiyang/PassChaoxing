package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.instrumentation.NBSTraceEngine;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29301j extends C29307p {

    /* renamed from: f */
    private static final String f110689f = "NBSAgent.FragmentTrace";

    /* renamed from: a */
    public C29302k f110690a;

    /* renamed from: b */
    public C29302k f110691b;

    /* renamed from: c */
    public C29302k f110692c;

    /* renamed from: g */
    private boolean f110693g;

    /* renamed from: a */
    public void m117940a(boolean z11) {
        this.f110693g = z11;
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: b */
    public void mo117941b() {
        if (this.f110690a.m117946a()) {
            super.mo117941b();
        }
    }

    /* renamed from: e */
    private void m117938e() {
        this.f110690a = new C29302k();
        this.f110691b = new C29302k();
        this.f110692c = new C29302k();
        m117940a(true);
    }

    /* renamed from: f */
    private void m117939f() {
        this.f110690a.m117947b();
        this.f110691b.m117947b();
        this.f110692c.m117947b();
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public void mo117883a(String str, String str2, EnumC29308q enumC29308q) {
        if (this.f110690a.m117946a()) {
            super.mo117883a(str, str2, enumC29308q);
        }
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: c */
    public void mo117943c() {
        if (this.f110691b.m117946a()) {
            super.mo117943c();
        }
    }

    public C29301j() {
        m117938e();
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: b */
    public void mo117942b(String str, EnumC29308q enumC29308q) {
        if (C29705p.m119822v().m119886ak() && this.f110691b.m117946a()) {
            if (!this.f110693g) {
                Logger.debug(f110689f, "fragment start is not from onCreateView, so get newest traceEngineManager");
                this.f110703d = C29127q.m116889a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(jCurrentTimeMillis);
                nBSTraceUnit.metricName = SlowStartState.UEType.pageLoading.name();
                nBSTraceUnit.unitType = EnumC29308q.FRAGMENT_ROOT_UNIT;
                C29306o c29306oMo117881a = mo117881a(nBSTraceUnit, str);
                this.f110704e = c29306oMo117881a;
                this.f110703d.m116898a(c29306oMo117881a);
                NBSTraceEngine.enterMethodWithTime(str + "#onStart", SlowStartState.SegmentType.OTHER.getValue(), enumC29308q, jCurrentTimeMillis);
                return;
            }
            super.mo117942b(str, enumC29308q);
        }
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public void mo117882a(String str, EnumC29308q enumC29308q) {
        if (this.f110692c.m117946a()) {
            super.mo117882a(str, enumC29308q);
        }
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public C29306o mo117880a() {
        if (!this.f110692c.m117946a()) {
            return null;
        }
        C29306o c29306oMo117880a = super.mo117880a();
        m117939f();
        return c29306oMo117880a;
    }
}
