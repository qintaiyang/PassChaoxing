package com.networkbench.agent.impl.data.type;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.instrumentation.NBSTraceEngine;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29293b {

    /* renamed from: a */
    private static final String f110638a = "NBSAgent.AppColdLaunch";

    /* renamed from: b */
    private static final InterfaceC29242e f110639b = C29243f.m117462a();

    /* renamed from: c */
    private static C29293b f110640c = new C29293b();

    /* renamed from: d */
    private C29295d f110641d;

    /* renamed from: e */
    private C29127q f110642e;

    /* renamed from: f */
    private C29306o f110643f;

    /* renamed from: g */
    private Context f110644g;

    /* renamed from: i */
    private boolean f110646i = false;

    /* renamed from: j */
    private boolean f110647j = false;

    /* renamed from: m */
    private int f110650m = 1;

    /* renamed from: h */
    private boolean f110645h = true;

    /* renamed from: k */
    private boolean f110648k = false;

    /* renamed from: l */
    private boolean f110649l = false;

    /* renamed from: o */
    private C29300i f110652o = null;

    /* renamed from: n */
    private boolean f110651n = false;

    /* renamed from: a */
    public static C29293b m117884a() {
        return f110640c;
    }

    /* renamed from: b */
    public void m117889b(long j11) {
        if (!this.f110645h) {
            f110639b.mo117461e("ui is disable, skip appLaunchStop");
            this.f110648k = true;
            return;
        }
        if (this.f110648k) {
            return;
        }
        C29127q c29127q = this.f110642e;
        if (c29127q == null) {
            Logger.error(f110638a, "nbsSlowStartEngine is not init, please check if application is exist");
            return;
        }
        c29127q.m116899a(this.f110643f, j11);
        this.f110648k = true;
        int iM117913a = C29297f.f110663a.m117913a();
        if (!C29297f.f110663a.m117917c()) {
            Logger.error(f110638a, "error launch phase is wrong, appPhase:" + iM117913a);
            iM117913a = C29297f.a.COLD_RUN.m117920a();
        }
        if (!C29297f.f110663a.m117917c()) {
            Logger.error(f110638a, "error launch phase is wrong, appPhase:" + iM117913a);
            iM117913a = C29297f.a.COLD_RUN.m117920a();
        }
        C29298g c29298g = new C29298g(iM117913a, this.f110643f);
        if (this.f110651n) {
            this.f110652o = new C29300i(c29298g);
        } else {
            C29111b.f109797a.m116826a(c29298g);
        }
        this.f110642e = null;
        this.f110643f = null;
    }

    /* renamed from: c */
    public void m117892c() {
        if (this.f110645h) {
            NBSTraceEngine.enterMethod(this.f110644g.getApplicationInfo().className + "#onCreate", SlowStartState.SegmentType.OTHER.getValue(), EnumC29308q.APPLICATION_ONCREATE);
        }
    }

    /* renamed from: h */
    public void m117898h() {
        this.f110650m = 0;
    }

    /* renamed from: a */
    public void m117887a(boolean z11) {
        this.f110648k = z11;
    }

    /* renamed from: d */
    public void m117894d() {
        if (this.f110645h) {
            NBSTraceEngine.exitMethod();
        }
    }

    /* renamed from: e */
    public String m117895e() {
        C29295d c29295d = this.f110641d;
        return c29295d == null ? "" : c29295d.f110658a;
    }

    /* renamed from: f */
    public boolean m117896f() {
        return this.f110649l;
    }

    /* renamed from: g */
    public int m117897g() {
        return this.f110650m;
    }

    /* renamed from: i */
    public boolean m117899i() {
        C29295d c29295d = this.f110641d;
        if (c29295d == null) {
            return false;
        }
        return c29295d.m117911b();
    }

    /* renamed from: a */
    public void m117886a(Context context) {
        C29677ab c29677ab = new C29677ab(context);
        C29705p.m119822v().m119854a(context);
        if (System.currentTimeMillis() < c29677ab.m119467O()) {
            Logger.info(f110638a, "attachBaseContextBeginIns  sdk disable!");
            return;
        }
        C29295d c29295dM117904a = C29295d.m117904a(context);
        this.f110641d = c29295dM117904a;
        this.f110649l = true;
        this.f110644g = context;
        if (this.f110647j) {
            return;
        }
        c29295dM117904a.m117909a(c29677ab);
        boolean zM117910a = this.f110641d.m117910a();
        this.f110645h = zM117910a;
        if (!zM117910a) {
            f110639b.mo117461e("ui is disable, skip app trace monitor");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m117885a(jCurrentTimeMillis);
        NBSTraceEngine.enterMethodWithTime(context.getApplicationInfo().className + "#attachBaseContext", SlowStartState.SegmentType.OTHER.getValue(), EnumC29308q.APPLICATION_ATTACH_BASE_CONTEXT, jCurrentTimeMillis);
    }

    /* renamed from: c */
    public void m117893c(long j11) {
        C29300i c29300i = this.f110652o;
        if (c29300i != null && this.f110651n && !this.f110646i) {
            c29300i.m117937a(j11);
            this.f110646i = true;
            return;
        }
        Logger.debug(f110638a, "customAppLaunchEnd isCustomLaunchApiSet:" + this.f110651n + ", complete:" + this.f110646i);
        this.f110651n = false;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m117885a(long j11) {
        this.f110642e = C29127q.m116889a();
        NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(j11);
        nBSTraceUnit.metricName = SlowStartState.UEType.appstart.name();
        nBSTraceUnit.unitType = EnumC29308q.APP_COLD_LAUNCH_ROOT_UNIT;
        C29306o c29306o = new C29306o(nBSTraceUnit);
        this.f110643f = c29306o;
        this.f110642e.m116898a(c29306o);
    }

    /* renamed from: b */
    public void m117888b() {
        if (!this.f110647j) {
            if (!this.f110645h) {
                return;
            } else {
                NBSTraceEngine.exitMethod();
            }
        }
        this.f110647j = true;
    }

    /* renamed from: b */
    public void m117890b(Context context) {
        if (this.f110644g == null) {
            this.f110644g = context;
        }
        C29295d c29295dM117904a = C29295d.m117904a(context);
        this.f110641d = c29295dM117904a;
        c29295dM117904a.m117909a(new C29677ab(context));
    }

    /* renamed from: b */
    public void m117891b(boolean z11) {
        this.f110651n = z11;
    }
}
