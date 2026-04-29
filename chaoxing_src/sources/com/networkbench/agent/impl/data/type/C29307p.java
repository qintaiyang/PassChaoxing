package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.instrumentation.NBSTraceEngine;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29307p {

    /* renamed from: a */
    private static final String f110702a = "NBSAgent.PageTrace";

    /* renamed from: d */
    protected C29127q f110703d = C29127q.m116889a();

    /* renamed from: e */
    protected C29306o f110704e;

    /* renamed from: a */
    public void mo117883a(String str, String str2, EnumC29308q enumC29308q) {
        if (m117968d()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(jCurrentTimeMillis);
            nBSTraceUnit.metricName = SlowStartState.UEType.pageLoading.name();
            this.f110704e = mo117881a(nBSTraceUnit, str);
            C29127q c29127qM116889a = C29127q.m116889a();
            this.f110703d = c29127qM116889a;
            if (this instanceof C29292a) {
                nBSTraceUnit.unitType = EnumC29308q.ACTIVITY_ROOT_UNIT;
            } else if (this instanceof C29301j) {
                nBSTraceUnit.unitType = EnumC29308q.FRAGMENT_ROOT_UNIT;
            }
            c29127qM116889a.m116898a(this.f110704e);
            NBSTraceEngine.enterMethodWithTime(str + str2, SlowStartState.SegmentType.OTHER.getValue(), enumC29308q, jCurrentTimeMillis);
        }
    }

    /* renamed from: b */
    public void mo117941b() {
        if (m117968d()) {
            NBSTraceEngine.exitMethod();
        }
    }

    /* renamed from: b */
    public void mo117942b(String str, EnumC29308q enumC29308q) {
        if (m117968d()) {
            NBSTraceEngine.enterMethod(str + "#onStart", SlowStartState.SegmentType.OTHER.getValue(), enumC29308q);
        }
    }

    /* renamed from: c */
    public void mo117943c() {
        if (!m117968d()) {
            return;
        }
        NBSTraceEngine.exitMethod();
    }

    /* renamed from: d */
    public boolean m117968d() {
        return C29705p.m119822v().m119886ak();
    }

    /* renamed from: a */
    public C29306o mo117881a(NBSTraceUnit nBSTraceUnit, String str) {
        return new C29306o(nBSTraceUnit);
    }

    /* renamed from: a */
    public void mo117882a(String str, EnumC29308q enumC29308q) {
        if (m117968d()) {
            C29306o c29306o = this.f110704e;
            if (c29306o != null && c29306o.m116930l()) {
                Logger.debug(f110702a, "pageOnResumeBeginIns" + getClass().getSimpleName() + "pageTraceMetric is complete");
                return;
            }
            NBSTraceEngine.enterMethod(str + "#onResume", SlowStartState.SegmentType.OTHER.getValue(), enumC29308q);
        }
    }

    /* renamed from: a */
    public C29306o mo117880a() {
        if (!m117968d()) {
            return null;
        }
        Logger.debug(f110702a, "pageOnResumeEndIns invoke in " + getClass().getSimpleName());
        C29306o c29306o = this.f110704e;
        if (c29306o != null && c29306o.m116930l()) {
            Logger.debug(f110702a, "pageOnResumeBeginIns" + getClass().getSimpleName() + "pageTraceMetric is complete");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NBSTraceEngine.exitMethodWithTime(jCurrentTimeMillis);
        this.f110703d.m116899a(this.f110704e, jCurrentTimeMillis);
        return this.f110704e;
    }

    /* renamed from: a */
    public void m117967a(String str) {
        this.f110704e.m117960a(str);
    }
}
