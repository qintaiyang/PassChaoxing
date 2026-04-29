package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.instrumentation.MetricEventListener;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.instrumentation.TraceStack;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29125o {

    /* renamed from: d */
    private static final String f109819d = "NBSAgent.TraceEngine";

    /* renamed from: a */
    protected ThreadLocal<NBSUnit> f109820a = new ThreadLocal<>();

    /* renamed from: b */
    protected ThreadLocal<TraceStack<NBSUnit>> f109821b = new ThreadLocal<>();

    /* renamed from: c */
    protected ThreadLocal<MetricEventListener> f109822c = new ThreadLocal<>();

    /* renamed from: e */
    private int f109823e = 0;

    /* renamed from: a */
    public void m116866a(NBSTraceUnit nBSTraceUnit) {
        nBSTraceUnit.isRootUnit = true;
        if (nBSTraceUnit.shouldPushPop) {
            m116867a((NBSUnit) nBSTraceUnit);
        }
        this.f109823e++;
    }

    /* renamed from: b */
    public boolean m116869b(NBSTraceUnit nBSTraceUnit) {
        this.f109823e--;
        if (nBSTraceUnit.shouldPushPop) {
            m116864a();
        }
        if (m116861f()) {
            m116871d();
            return true;
        }
        Logger.debug(f109819d, "rootUnit is not equals real rootUnitTrace, skip end");
        return false;
    }

    /* renamed from: f */
    private boolean m116861f() {
        return this.f109823e == 0;
    }

    /* renamed from: g */
    private TraceStack m116862g() {
        TraceStack<NBSUnit> traceStack = this.f109821b.get();
        return traceStack == null ? new TraceStack() : traceStack;
    }

    /* renamed from: h */
    private void m116863h() {
        if (this.f109821b.get() == null || this.f109821b.get().isEmpty()) {
            this.f109820a.set(null);
        } else {
            this.f109820a.set(this.f109821b.get().peek());
        }
    }

    /* renamed from: c */
    public MetricEventListener m116870c() {
        return this.f109822c.get();
    }

    /* renamed from: d */
    public void m116871d() {
        this.f109820a.remove();
        if (this.f109821b.get() != null) {
            this.f109821b.get().clear();
        }
        this.f109822c.remove();
    }

    /* renamed from: e */
    public int m116872e() {
        if (this.f109821b.get() != null) {
            return this.f109821b.get().size();
        }
        return 0;
    }

    /* renamed from: a */
    public void m116867a(NBSUnit nBSUnit) {
        if (nBSUnit == null) {
            Logger.warning(f109819d, "traceEngine pushTraceContext unit is null, please check");
            return;
        }
        TraceStack<NBSUnit> traceStackM116862g = m116862g();
        if (traceStackM116862g == null) {
            Logger.warning(f109819d, "trace stack is null, please check");
            return;
        }
        this.f109821b.set(traceStackM116862g);
        if (traceStackM116862g.isEmpty() || traceStackM116862g.peek() != nBSUnit) {
            traceStackM116862g.push(nBSUnit);
        }
        this.f109820a.set(nBSUnit);
    }

    /* renamed from: b */
    public NBSUnit m116868b() {
        return this.f109820a.get();
    }

    /* renamed from: a */
    public void m116864a() {
        this.f109820a.remove();
        if (this.f109821b.get() != null) {
            if (this.f109821b.get().isEmpty()) {
                Logger.error(f109819d, "traceStackThreadLocal is empty, please check");
            } else {
                this.f109821b.get().pop();
            }
        }
        m116863h();
    }

    /* renamed from: a */
    public void m116865a(MetricEventListener metricEventListener) {
        this.f109822c.set(metricEventListener);
    }
}
