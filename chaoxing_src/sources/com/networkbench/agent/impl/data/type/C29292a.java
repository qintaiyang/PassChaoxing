package com.networkbench.agent.impl.data.type;

import android.app.Activity;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p395d.C29274a;
import com.networkbench.agent.impl.data.p395d.C29279f;
import com.networkbench.agent.impl.data.p395d.C29281h;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29292a extends C29307p implements InterfaceC29303l {

    /* renamed from: a */
    private static final String f110635a = "NBSAgent.ActivityTrace";

    /* renamed from: b */
    private String f110636b;

    /* renamed from: c */
    private C29305n f110637c = new C29305n();

    /* renamed from: b */
    private void m117875b(String str) {
        Logger.debug(f110635a, "resetActivityFeatureData uuid:" + str);
        if (C29281h.m117776a(str)) {
            Logger.debug(f110635a, "change to No_Catched_Action:");
            C29274a c29274a = new C29274a();
            C29258h.f110430b = c29274a;
            c29274a.m117733a("No_Catched_Action");
            C29258h.f110430b.m117737c("");
        }
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public void mo117883a(String str, String str2, EnumC29308q enumC29308q) {
        super.mo117883a(str, str2, enumC29308q);
        if (m117877f()) {
            if (m117874a(C29297f.f110663a.m117915b())) {
                C29297f.f110663a.m117914a(C29297f.a.HOT_RUN);
            } else {
                C29297f.f110663a.m117914a(C29297f.a.BACKGROUND_SWITCH);
            }
        }
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: e */
    public void mo116991e(Activity activity) {
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: f */
    public void mo116992f(Activity activity) {
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: g */
    public void mo116993g(Activity activity) {
    }

    /* renamed from: e */
    private boolean m117876e() {
        return C29297f.f110663a.m117916b(C29297f.a.FIRST_RUN) || C29297f.f110663a.m117916b(C29297f.a.COLD_RUN);
    }

    /* renamed from: f */
    private boolean m117877f() {
        return C29297f.f110663a.m117916b(C29297f.a.BACKGROUND);
    }

    /* renamed from: g */
    private void m117878g() {
        C29306o c29306o = this.f110704e;
        C29293b.m117884a().m117889b(c29306o != null ? c29306o.m116931m() : 0L);
    }

    /* renamed from: h */
    private boolean m117879h() {
        return C29297f.f110663a.m117916b(C29297f.a.HOT_RUN);
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: c */
    public void mo116989c(Activity activity) {
        if (C29682ag.m119607a((Class) activity.getClass())) {
            Logger.debug(f110635a, "activity is instrument, skip");
            return;
        }
        Logger.debug(f110635a, "activity is not instrument, do lifecycle");
        ScreenNameManager.setCurrentActivityName(activity.getClass().getName());
        this.f110637c.m117951c();
        NBSAppInstrumentation.activityResumeBeginIns(activity);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public C29306o mo117881a(NBSTraceUnit nBSTraceUnit, String str) {
        if (!m117876e()) {
            Logger.debug(f110635a, "reset data when activity switch");
            this.f110703d.m116901b();
        }
        if (m117877f()) {
            return new C29296e(nBSTraceUnit);
        }
        return super.mo117881a(nBSTraceUnit, str);
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: b */
    public void mo116988b(Activity activity) {
        if (C29682ag.m119607a((Class) activity.getClass())) {
            Logger.debug(f110635a, "activity is instrument, skip");
            return;
        }
        Logger.debug(f110635a, "activity is not instrument, do lifecycle");
        this.f110637c.m117950b();
        m117873a((Object) activity);
        NBSAppInstrumentation.activityStartBeginIns(activity);
        NBSAppInstrumentation.activityStartEndIns();
    }

    /* renamed from: a */
    private boolean m117874a(long j11) {
        long hotStartThreshold = HarvestConfiguration.HOT_START_THRESHOLD;
        if (NBSAgent.getImpl() != null && NBSAgent.getImpl().m119278p() != null) {
            hotStartThreshold = NBSAgent.getImpl().m119278p().m119514k().getHotStartThreshold();
        }
        boolean z11 = System.currentTimeMillis() - j11 >= 1000 * hotStartThreshold;
        Logger.debug(f110635a, "hotStartThreshold is:" + hotStartThreshold + ", isHotStart:" + z11);
        return z11;
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public void mo117882a(String str, EnumC29308q enumC29308q) {
        super.mo117882a(str, enumC29308q);
        this.f110636b = str;
    }

    @Override // com.networkbench.agent.impl.data.type.C29307p
    /* renamed from: a */
    public C29306o mo117880a() {
        if (m117879h()) {
            C29294c.m117900a().m117902c();
        }
        if (!C29705p.m119822v().m119883ah()) {
            C29293b.m117884a().m117887a(true);
            return null;
        }
        C29306o c29306oMo117880a = super.mo117880a();
        if (c29306oMo117880a != null) {
            m117875b(C29258h.f110430b.m117732a());
            C29279f c29279fM117872a = m117872a(c29306oMo117880a);
            if (!c29279fM117872a.m117763n()) {
                C29258h.f110430b.m117735b(C29252b.f110375a.m117550a(this.f110636b));
                C29279f.f110547a = C29258h.f110430b;
                C29111b.f109797a.m116826a(c29279fM117872a);
                C29281h.m117773a(c29279fM117872a, C29258h.f110430b.m117732a());
            }
            if (m117879h()) {
                C29111b.f109797a.m116826a(new C29298g(C29297f.f110663a.m117913a(), c29306oMo117880a));
            } else {
                Logger.debug(f110635a, "is not hot launch");
            }
        }
        m117878g();
        return c29306oMo117880a;
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: d */
    public void mo116990d(Activity activity) {
    }

    /* renamed from: a */
    private C29279f m117872a(C29306o c29306o) {
        return new C29279f(0, this.f110636b, c29306o);
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: a */
    public void mo116987a(Activity activity) {
        Logger.debug(f110635a, "onActivityCreated activity name is " + activity.getClass().getName());
        if (C29682ag.m119607a((Class) activity.getClass())) {
            Logger.debug(f110635a, "activity is instrument, skip");
            return;
        }
        Logger.debug(f110635a, "activity is not instrument, do lifecycle");
        this.f110637c.m117949a();
        NBSAppInstrumentation.activityCreateBeginIns(activity);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    /* renamed from: a */
    private void m117873a(Object obj) {
        if (this.f110637c.m117952d() || !m117877f()) {
            return;
        }
        Logger.debug(f110635a, "background return to foreground, not run onCreate, add onRestart invoke");
        NBSAppInstrumentation.activityRestartBeginIns(obj);
        NBSAppInstrumentation.activityRestartEndIns();
    }
}
