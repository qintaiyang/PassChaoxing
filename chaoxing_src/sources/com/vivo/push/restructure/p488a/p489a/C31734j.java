package com.vivo.push.restructure.p488a.p489a;

import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.restructure.p491c.InterfaceC31747a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31734j implements InterfaceC31733i<InterfaceC31724a> {

    /* renamed from: a */
    private AbstractC31725a f121545a;

    /* renamed from: b */
    private InterfaceC31738n f121546b;

    /* renamed from: c */
    private InterfaceC31735k f121547c;

    /* renamed from: d */
    private InterfaceC31747a f121548d;

    @Override // com.vivo.push.restructure.p488a.p489a.InterfaceC31733i
    /* renamed from: a */
    public final /* synthetic */ void mo127944a(AbstractC31725a abstractC31725a, InterfaceC31724a interfaceC31724a, int i11) {
        InterfaceC31724a interfaceC31724a2 = interfaceC31724a;
        if (interfaceC31724a2 == null) {
            C31802u.m128140a("onNodeError() receivedMsg is null ");
            return;
        }
        C31802u.m128140a("onNodeError() , msgID = " + interfaceC31724a2.mo127919a() + ", nodeName = " + abstractC31725a.mo127937b());
        InterfaceC31747a interfaceC31747a = this.f121548d;
        if (interfaceC31747a != null) {
            interfaceC31747a.mo127978a(i11, interfaceC31724a2.mo127919a());
        }
        a2(interfaceC31724a2);
    }

    public C31734j(InterfaceC31738n interfaceC31738n, InterfaceC31735k interfaceC31735k, InterfaceC31747a interfaceC31747a) {
        this.f121546b = interfaceC31738n;
        this.f121547c = interfaceC31735k;
        this.f121548d = interfaceC31747a;
    }

    @Override // com.vivo.push.restructure.p488a.p489a.InterfaceC31733i
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo127945a(InterfaceC31724a interfaceC31724a) {
        InterfaceC31724a interfaceC31724a2 = interfaceC31724a;
        if (interfaceC31724a2 == null) {
            C31802u.m128140a("onAllNodeExecuteComplete, receivedMsg is null");
        } else if (this.f121545a == null) {
            C31802u.m128140a("onAllNodeExecuteComplete, mFirstNode is null");
        } else {
            a2(interfaceC31724a2);
        }
    }

    @Override // com.vivo.push.restructure.p488a.p489a.InterfaceC31733i
    /* renamed from: a */
    public final void mo127943a(AbstractC31725a abstractC31725a) {
        this.f121545a = abstractC31725a;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private void a2(InterfaceC31724a interfaceC31724a) {
        if (interfaceC31724a == null) {
            return;
        }
        if (!interfaceC31724a.mo127923e()) {
            C31802u.m128140a("core is not support monitor report");
            return;
        }
        C31802u.m128140a("reportNodeMonitorInfo() , isNeedCollectNodeMonitor: " + interfaceC31724a.mo127924f());
        if (interfaceC31724a.mo127924f()) {
            InterfaceC31738n interfaceC31738n = this.f121546b;
            if (interfaceC31738n != null) {
                interfaceC31738n.mo127948a(interfaceC31724a, this.f121545a);
            }
            InterfaceC31735k interfaceC31735k = this.f121547c;
            if (interfaceC31735k != null) {
                interfaceC31735k.mo127946a(interfaceC31724a, this.f121545a.m127938c().toString());
                C31802u.m128140a("reportNodeMonitorInfo() , report client NodeInfo！！！");
            } else {
                C31802u.m128140a("onNodeError , mReporter is null， can not report");
            }
        }
    }
}
