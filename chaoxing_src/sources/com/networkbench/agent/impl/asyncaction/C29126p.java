package com.networkbench.agent.impl.asyncaction;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.instrumentation.MetricEventListener;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.util.Logger;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29126p {

    /* renamed from: c */
    private static final String f109824c = "NBSAgent.TraceEngineAdapter";

    /* renamed from: d */
    private static C29126p f109825d = new C29126p();

    /* renamed from: a */
    protected final C29125o f109826a = new C29125o();

    /* renamed from: b */
    protected Stack<NBSUnit> f109827b = new Stack<>();

    /* renamed from: a */
    public static C29126p m116874a() {
        return f109825d;
    }

    /* renamed from: b */
    public boolean m116883b(NBSTraceUnit nBSTraceUnit) {
        Logger.debug(f109824c, "rootUnits remove:" + nBSTraceUnit.hashCode());
        this.f109827b.remove(nBSTraceUnit);
        return this.f109826a.m116869b(nBSTraceUnit);
    }

    /* renamed from: h */
    private NBSUnit m116877h() {
        Logger.debug(f109824c, "rootUnits.size():" + this.f109827b.size());
        NBSUnit nBSUnit = null;
        if (this.f109827b.size() > 0) {
            Iterator<NBSUnit> it = this.f109827b.iterator();
            while (it.hasNext()) {
                NBSUnit next = it.next();
                if (next != null && next.unitType == EnumC29308q.ACTIVITY_ROOT_UNIT) {
                    nBSUnit = next;
                }
            }
        }
        if (nBSUnit != null) {
            Logger.debug(f109824c, "result unitType:" + nBSUnit.unitType);
        }
        return nBSUnit;
    }

    /* renamed from: a */
    public void m116880a(NBSTraceUnit nBSTraceUnit) {
        NBSUnit nBSUnitM116875a = m116875a(nBSTraceUnit.unitType);
        if (nBSUnitM116875a != null) {
            nBSTraceUnit.parentUUID = nBSUnitM116875a.myUUID;
            nBSUnitM116875a.addChild(nBSTraceUnit);
        }
        this.f109826a.m116866a(nBSTraceUnit);
        this.f109827b.add(nBSTraceUnit);
        Logger.debug(f109824c, "rootUnits add:" + nBSTraceUnit.hashCode() + ", roots size is " + this.f109827b.size());
    }

    /* renamed from: c */
    public NBSUnit m116884c() {
        NBSUnit nBSUnitM116868b = this.f109826a.m116868b();
        if (nBSUnitM116868b == null) {
            return null;
        }
        this.f109826a.m116864a();
        return nBSUnitM116868b;
    }

    /* renamed from: d */
    public NBSUnit m116885d() {
        return this.f109826a.m116868b();
    }

    /* renamed from: e */
    public void m116886e() {
        this.f109826a.m116864a();
    }

    /* renamed from: f */
    public int m116887f() {
        return this.f109826a.m116872e();
    }

    /* renamed from: g */
    public void m116888g() {
        this.f109827b.clear();
        this.f109826a.m116871d();
    }

    @VisibleForTesting
    public C29126p() {
    }

    /* renamed from: b */
    private boolean m116876b(EnumC29308q enumC29308q) {
        return enumC29308q == EnumC29308q.ACTIVITY_ONCREATE || enumC29308q == EnumC29308q.ACTIVITY_ONSTART || enumC29308q == EnumC29308q.ACTIVITY_ONRESUME || enumC29308q == EnumC29308q.ACTIVITY_ONRESTART;
    }

    /* renamed from: b */
    public MetricEventListener m116882b() throws C29116f {
        if (this.f109826a.m116870c() != null) {
            return this.f109826a.m116870c();
        }
        throw new C29116f("current metric listener is empty");
    }

    /* renamed from: a */
    public NBSTraceUnit m116878a(String str, int i11, EnumC29308q enumC29308q) {
        NBSUnit nBSUnitM116875a = m116875a(enumC29308q);
        if (nBSUnitM116875a == null) {
            return null;
        }
        NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(str, i11, m116873a(nBSUnitM116875a.threadId), System.currentTimeMillis());
        nBSTraceUnit.parentUUID = nBSUnitM116875a.myUUID;
        nBSTraceUnit.unitType = enumC29308q;
        nBSUnitM116875a.addChild(nBSTraceUnit);
        this.f109826a.m116867a((NBSUnit) nBSTraceUnit);
        return nBSTraceUnit;
    }

    /* renamed from: a */
    private NBSUnit m116875a(EnumC29308q enumC29308q) {
        NBSUnit nBSUnitM116877h;
        if (m116876b(enumC29308q) && (nBSUnitM116877h = m116877h()) != null) {
            Logger.debug(f109824c, "get activityRoot for unitType:" + enumC29308q);
            return nBSUnitM116877h;
        }
        NBSUnit nBSUnitM116868b = this.f109826a.m116868b();
        NBSUnit nBSUnitPeek = this.f109827b.size() > 0 ? this.f109827b.peek() : null;
        if (nBSUnitM116868b == null && nBSUnitPeek != null) {
            return nBSUnitPeek;
        }
        if (nBSUnitPeek == null || nBSUnitM116868b == null || nBSUnitPeek.entryTimestamp <= nBSUnitM116868b.entryTimestamp) {
            return nBSUnitM116868b;
        }
        Logger.debug(f109824c, "find rootUnit is near then context trace");
        return nBSUnitPeek;
    }

    /* renamed from: a */
    public void m116879a(MetricEventListener metricEventListener) {
        this.f109826a.m116865a(metricEventListener);
    }

    /* renamed from: a */
    private int m116873a(long j11) {
        return j11 == Thread.currentThread().getId() ? 1 : 2;
    }

    /* renamed from: a */
    public void m116881a(NBSUnit nBSUnit) {
        this.f109826a.m116867a(nBSUnit);
    }
}
