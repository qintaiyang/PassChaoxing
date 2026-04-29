package com.networkbench.agent.impl.asyncaction;

import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.instrumentation.MetricEventListener;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29686a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29127q implements MetricEventListener {

    /* renamed from: c */
    private static final String f109828c = "NBSAgent.TraceEngineManager";

    /* renamed from: d */
    private static final int f109829d = 50;

    /* renamed from: e */
    private static volatile C29127q f109830e;

    /* renamed from: a */
    protected List<InterfaceC29115e> f109831a;

    /* renamed from: b */
    @VisibleForTesting
    protected C29126p f109832b;

    /* renamed from: f */
    private boolean f109833f;

    @VisibleForTesting
    public C29127q() {
        this(C29126p.m116874a());
    }

    /* renamed from: c */
    public boolean m116903c() {
        return this.f109833f;
    }

    @VisibleForTesting
    public C29127q(C29126p c29126p) {
        this.f109833f = false;
        this.f109831a = new CopyOnWriteArrayList();
        this.f109832b = c29126p;
        f109830e = this;
    }

    /* renamed from: a */
    public static C29127q m116889a() {
        C29127q c29127q;
        C29127q c29127q2 = f109830e;
        if (c29127q2 != null) {
            return c29127q2;
        }
        synchronized (C29127q.class) {
            try {
                c29127q = f109830e;
                if (c29127q == null) {
                    c29127q = new C29127q();
                    f109830e = c29127q;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c29127q;
    }

    /* renamed from: c */
    private boolean m116894c(InterfaceC29115e interfaceC29115e) {
        return interfaceC29115e.mo116834b() != null && System.currentTimeMillis() - interfaceC29115e.mo116834b().entryTimestamp > 20000;
    }

    /* renamed from: d */
    public static void m116895d() {
        C29127q c29127q = f109830e;
        if (c29127q == null) {
            return;
        }
        c29127q.m116897f();
    }

    /* renamed from: f */
    private void m116897f() {
        ArrayList<InterfaceC29115e> arrayList = new ArrayList();
        arrayList.addAll(this.f109831a);
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC29115e interfaceC29115e : arrayList) {
            if (interfaceC29115e.mo116837c() || m116894c(interfaceC29115e)) {
                arrayList2.add(interfaceC29115e);
            }
        }
        this.f109831a.removeAll(arrayList2);
    }

    @Override // com.networkbench.agent.impl.instrumentation.MetricEventListener
    public void addNetworkToTraces(NBSTransactionState nBSTransactionState, NBSUnit nBSUnit) {
        if (nBSUnit == null) {
            Logger.warning(f109828c, "addNetworkToTraces error currentUnit == null");
            return;
        }
        nBSUnit.complete();
        ArrayList<InterfaceC29115e> arrayList = new ArrayList();
        arrayList.addAll(this.f109831a);
        for (InterfaceC29115e interfaceC29115e : arrayList) {
            if (interfaceC29115e.mo116836b(nBSUnit.myUUID)) {
                Logger.debug(f109828c, "traceMetrics contains current context trace:" + nBSUnit.myUUID + ", currentUnit.hashCode:" + nBSUnit.hashCode());
                interfaceC29115e.mo116832a(nBSUnit, nBSTransactionState);
            }
        }
    }

    /* renamed from: b */
    public void m116901b() {
        Logger.debug(f109828c, "traceEngineManager reset data");
        for (InterfaceC29115e interfaceC29115e : this.f109831a) {
            if (!interfaceC29115e.mo116837c()) {
                Logger.warning(f109828c, "not complete trace metrics is " + interfaceC29115e.hashCode());
                interfaceC29115e.mo116830a(System.currentTimeMillis());
            }
        }
        this.f109833f = true;
        this.f109832b.m116888g();
        f109830e = null;
    }

    @Override // com.networkbench.agent.impl.instrumentation.MetricEventListener
    public void enterMethod(final NBSUnit nBSUnit) {
        if (nBSUnit == null) {
            Logger.warning(f109828c, "new unit is null");
            return;
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f109831a);
        if (m116896e()) {
            C29686a.m119725b().m119728a(new Runnable() { // from class: com.networkbench.agent.impl.asyncaction.q.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C29127q.this.m116891a(nBSUnit, (List<InterfaceC29115e>) arrayList);
                    } catch (Throwable th2) {
                        Logger.error(C29127q.f109828c, "addTraceInEnterMethod", th2);
                    }
                }
            });
        } else {
            m116891a(nBSUnit, arrayList);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.MetricEventListener
    public void exitMethod(final NBSUnit nBSUnit) {
        try {
            if (nBSUnit == null) {
                Logger.warning(f109828c, "current trace is null");
                return;
            }
            nBSUnit.complete();
            final ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f109831a);
            if (m116896e()) {
                C29686a.m119725b().m119728a(new Runnable() { // from class: com.networkbench.agent.impl.asyncaction.q.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C29127q.this.m116893b(nBSUnit, arrayList);
                    }
                });
            } else {
                m116893b(nBSUnit, arrayList);
            }
        } catch (Throwable th2) {
            Logger.error(f109828c, "error exitMethod", th2);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.MetricEventListener
    public void exitMethodCustom(String str, NBSUnit nBSUnit) {
        if (str == null || !m116900a(nBSUnit)) {
            Logger.warning(f109828c, "custom trace name is wrong");
            return;
        }
        if (nBSUnit == null || !str.equals(nBSUnit.metricName)) {
            Logger.debug(f109828c, "drop current unit from context");
            return;
        }
        nBSUnit.complete();
        ArrayList<InterfaceC29115e> arrayList = new ArrayList();
        arrayList.addAll(this.f109831a);
        for (InterfaceC29115e interfaceC29115e : arrayList) {
            if (interfaceC29115e.mo116836b(nBSUnit.myUUID)) {
                Logger.debug(f109828c, "exitMethodCustom traceMetrics addCompletedTrace:" + nBSUnit.myUUID + ", hashCode:" + interfaceC29115e.hashCode());
                interfaceC29115e.mo116835b(nBSUnit);
            }
        }
    }

    /* renamed from: e */
    private boolean m116896e() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m116898a(InterfaceC29115e interfaceC29115e) {
        this.f109832b.m116879a(this);
        this.f109832b.m116880a(interfaceC29115e.mo116834b());
        Iterator<InterfaceC29115e> it = this.f109831a.iterator();
        while (it.hasNext()) {
            it.next().mo116835b(interfaceC29115e.mo116834b());
        }
        if (this.f109831a.size() >= 50) {
            Logger.debug(f109828c, "current traceMetrics is overflow, skip");
        } else {
            this.f109831a.add(interfaceC29115e);
        }
    }

    /* renamed from: b */
    public void m116902b(InterfaceC29115e interfaceC29115e) {
        if (interfaceC29115e == null || !this.f109831a.contains(interfaceC29115e)) {
            return;
        }
        this.f109831a.remove(interfaceC29115e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m116893b(NBSUnit nBSUnit, List<InterfaceC29115e> list) {
        for (InterfaceC29115e interfaceC29115e : list) {
            if (interfaceC29115e.mo116836b(nBSUnit.myUUID)) {
                interfaceC29115e.mo116835b(nBSUnit);
            }
        }
    }

    /* renamed from: a */
    public void m116899a(InterfaceC29115e interfaceC29115e, long j11) {
        if (interfaceC29115e == null) {
            Logger.error(f109828c, "traceMetrics is null, please check");
            return;
        }
        Logger.debug(f109828c, "endSegment traceMetrics.hashCode:" + interfaceC29115e.hashCode());
        interfaceC29115e.mo116830a(j11);
        if (this.f109832b.m116883b(interfaceC29115e.mo116834b())) {
            Logger.debug(f109828c, "endSegment success");
            this.f109833f = true;
            f109830e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m116891a(NBSUnit nBSUnit, List<InterfaceC29115e> list) {
        for (InterfaceC29115e interfaceC29115e : list) {
            if (interfaceC29115e.mo116836b(nBSUnit.parentUUID)) {
                interfaceC29115e.mo116831a(nBSUnit);
            }
        }
    }

    /* renamed from: a */
    public boolean m116900a(NBSUnit nBSUnit) {
        return nBSUnit != null && nBSUnit.metricName.startsWith(C29705p.f112237z);
    }
}
