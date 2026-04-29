package com.networkbench.agent.impl.background;

import com.networkbench.agent.impl.coulometry.CoulometryModuleWrapper;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.p377b.C29132b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p414l.C29517c;
import com.networkbench.agent.impl.p415m.C29539g;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.plugin.p421f.C29597g;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.session.Event;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSApplicationStateMonitor implements Runnable {
    public static final int ALTERNATEPERIOD = 30000;

    /* renamed from: h */
    private static final String f109952h = "InversionScreen#";

    /* renamed from: n */
    private static NBSApplicationStateMonitor f109953n;

    /* renamed from: b */
    private boolean f109955b;

    /* renamed from: c */
    private long f109956c;

    /* renamed from: d */
    private long f109957d;

    /* renamed from: e */
    private long f109958e;

    /* renamed from: f */
    private final Object f109959f;

    /* renamed from: g */
    private Thread f109960g;

    /* renamed from: i */
    private final int f109961i;

    /* renamed from: j */
    private final ArrayList<InterfaceC29150b> f109962j;

    /* renamed from: k */
    private boolean f109963k;

    /* renamed from: l */
    private final Object f109964l;

    /* renamed from: m */
    private C29539g f109965m;
    public String stopName;

    /* renamed from: a */
    private static final InterfaceC29242e f109951a = C29243f.m117462a();

    /* renamed from: o */
    private static Collection<C29539g> f109954o = new ConcurrentLinkedQueue();
    public static boolean isSwitchover = false;

    private NBSApplicationStateMonitor() {
        this(5, 5, TimeUnit.SECONDS, 30000);
    }

    private synchronized void addPageSpanStart(String str) {
        if (Harvest.isUser_action_enabled()) {
            C29245h.m117485l("useraction  addPageSpanStart gather begin!!");
            C29539g c29539g = this.f109965m;
            if (c29539g != null) {
                c29539g.m118807b(System.currentTimeMillis());
                Harvest.mSessionInfo.m118812a(new C29539g(this.f109965m));
                addFragmentInfo();
                this.f109965m.m118809d();
            } else {
                this.f109965m = new C29539g();
            }
            this.f109965m.m118805a(str);
            this.f109965m.m118804a(System.currentTimeMillis());
        }
    }

    private synchronized void addPageSpanStop() {
        try {
        } finally {
        }
        if (Harvest.isUser_action_enabled()) {
            C29245h.m117485l("Useraction addPageSpanStop gather  begin !!");
            C29539g c29539g = this.f109965m;
            if (c29539g != null) {
                c29539g.m118807b(System.currentTimeMillis() - 30000);
                Harvest.mSessionInfo.m118812a(this.f109965m);
                addFragmentInfo();
                this.f109965m = null;
            }
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m117034a() {
    }

    public NBSApplicationStateMonitor(int i11, int i12, TimeUnit timeUnit, int i13) {
        this.f109955b = true;
        this.f109956c = 0L;
        this.f109957d = 0L;
        this.f109958e = 0L;
        this.f109959f = new Object();
        this.f109960g = new C29517c();
        this.f109962j = new ArrayList<>();
        this.f109963k = true;
        this.f109964l = new Object();
        this.stopName = "";
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.networkbench.agent.impl.background.NBSApplicationStateMonitor.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "Tingyun-Monitor");
            }
        });
        this.f109961i = i13;
        scheduledThreadPoolExecutor.scheduleAtFixedRate(this, i11, i12, timeUnit);
    }

    private void addFragmentInfo() {
        Collection<C29539g> collection = f109954o;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        Iterator<C29539g> it = f109954o.iterator();
        while (it.hasNext()) {
            Harvest.mSessionInfo.m118812a(it.next());
        }
        f109954o.clear();
        NBSFragmentSession.getFragmentPageSpans().clear();
    }

    private void executePluginLogicOnBackground() {
        if (C29598h.f111756c) {
            C29597g c29597g = new C29597g(EnumC29586e.on_background);
            C29598h.m119057a(c29597g);
            c29597g.m119066d();
        }
    }

    private void executePluginLogicOnForeground() {
        if (C29598h.f111757d) {
            C29597g c29597g = new C29597g(EnumC29586e.on_background);
            C29598h.m119057a(c29597g);
            c29597g.m119066d();
        }
    }

    public static NBSApplicationStateMonitor getInstance() {
        if (f109953n == null) {
            f109953n = new NBSApplicationStateMonitor();
        }
        return f109953n;
    }

    public static Collection<C29539g> getPageSpanStack() {
        return f109954o;
    }

    private long getSnoozeTime() {
        synchronized (this.f109964l) {
            synchronized (this.f109959f) {
                if (this.f109958e == 0) {
                    return 0L;
                }
                return System.currentTimeMillis() - this.f109958e;
            }
        }
    }

    private void notifyApplicationInForeground() {
        ArrayList arrayList;
        synchronized (this.f109962j) {
            arrayList = new ArrayList(this.f109962j);
        }
        C29149a c29149a = new C29149a(this);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC29150b) it.next()).mo117035a(c29149a);
        }
    }

    public void activityStarted(String str) {
        try {
            C29245h.m117491r(" activityStarted  111111 : " + str);
            synchronized (this.f109964l) {
                synchronized (this.f109959f) {
                    this.f109957d++;
                    C29245h.m117491r(" activityStarted  oldCount : " + this.f109957d);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void activityStopped(String str) {
        try {
            this.stopName = str;
            C29245h.m117491r(" activityStopped  111111 : " + str);
            synchronized (this.f109964l) {
                synchronized (this.f109959f) {
                    try {
                        this.f109957d--;
                        C29245h.m117491r(" activityStopped  oldCount :" + this.f109957d);
                        long j11 = this.f109957d;
                        if (j11 == 0) {
                            isSwitchover = true;
                        }
                        if (j11 < 0) {
                            this.f109957d = 0L;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void addApplicationStateListener(InterfaceC29150b interfaceC29150b) {
        synchronized (this.f109962j) {
            this.f109962j.add(interfaceC29150b);
        }
    }

    public long getCount() {
        return this.f109956c;
    }

    public boolean isForegrounded() {
        return this.f109963k;
    }

    public void onActivityStartMonitor(String str) {
        try {
            Harvest.currentActivity = str;
            addPageSpanStart(str);
            synchronized (this.f109964l) {
                try {
                    synchronized (this.f109959f) {
                        try {
                            long j11 = this.f109956c + 1;
                            this.f109956c = j11;
                            if (j11 == 1) {
                                this.f109958e = 0L;
                                if (!this.f109955b) {
                                    Harvest.addActionAndInteraction("ApplicationInForeground", null, null);
                                    if (C29705p.f112228q == 0) {
                                        HarvestData.getSpanDatas().addEvent(new Event("applicationWillEnterForeground", 1, null));
                                    }
                                    executePluginLogicOnForeground();
                                }
                                this.f109955b = false;
                            }
                        } finally {
                        }
                    }
                    if (!this.f109963k) {
                        setFeatureFunction();
                        notifyApplicationInForeground();
                        this.f109963k = true;
                    }
                    C29245h.m117491r("onActivityStartMonitor cont :  " + this.f109956c);
                    C29245h.m117491r("onActivityStartMonitor oldCount :  " + this.f109957d);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f A[Catch: all -> 0x0059, TryCatch #2 {all -> 0x0059, blocks: (B:6:0x0006, B:8:0x0013, B:16:0x0036, B:18:0x0048, B:21:0x005b, B:15:0x002e, B:22:0x0099, B:24:0x009f, B:25:0x00a1, B:26:0x00cf, B:9:0x0018, B:11:0x0022, B:13:0x0026), top: B:39:0x0006, outer: #0, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityStopMonitor(String str) {
        try {
            synchronized (this.f109964l) {
                synchronized (this.f109959f) {
                    try {
                        long j11 = this.f109956c - 1;
                        this.f109956c = j11;
                        if (j11 == 0) {
                            this.stopName.contains(str);
                            try {
                                if (C29705p.m119822v().m119848Z() && C29705p.f112228q == 0) {
                                    C29132b.m116947a().mo116951e();
                                }
                            } catch (Throwable unused) {
                                f109951a.mo117460d("anrtracer cancel failed");
                            }
                            C29297f.f110663a.m117914a(C29297f.a.BACKGROUND);
                            Harvest.addActionAndInteraction("ApplicationInBackground", null, null);
                            if (C29705p.f112228q == 0) {
                                HarvestData.getSpanDatas().addEvent(new Event("applicationDidEnterBackground", 1, null));
                            }
                            executePluginLogicOnBackground();
                            this.f109958e = System.currentTimeMillis();
                            getInstance().saveSDKData();
                            C29245h.m117491r("  oldCount : " + this.f109957d);
                            C29245h.m117491r("  count : " + this.f109956c);
                            if (this.f109956c < 0) {
                                this.f109956c = 0L;
                            }
                            C29245h.m117491r("onActivityStopMonitor  count : " + this.f109956c);
                            C29245h.m117491r(" onActivityStopMonitor oldCount : " + this.f109957d);
                        } else {
                            if (this.f109956c < 0) {
                            }
                            C29245h.m117491r("onActivityStopMonitor  count : " + this.f109956c);
                            C29245h.m117491r(" onActivityStopMonitor oldCount : " + this.f109957d);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void removeApplicationStateListener(InterfaceC29150b interfaceC29150b) {
        synchronized (this.f109962j) {
            this.f109962j.remove(interfaceC29150b);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f109964l) {
            try {
            } finally {
            }
            if (getSnoozeTime() >= this.f109961i && this.f109963k) {
                C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.background.NBSApplicationStateMonitor.2
                    @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                    public void tryCatchRun() {
                        NBSApplicationStateMonitor.this.notifyApplicationInBackground();
                    }
                });
                this.f109963k = false;
            }
        }
    }

    public void saveSDKData() {
        if (this.f109960g.isAlive()) {
            return;
        }
        C29688c.m119730a().m119733a(this.f109960g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyApplicationInBackground() {
        ArrayList arrayList;
        addPageSpanStop();
        synchronized (this.f109962j) {
            arrayList = new ArrayList(this.f109962j);
        }
        CoulometryModuleWrapper.getInstance().setApplicationBackgrounded(true);
        C29149a c29149a = new C29149a(this);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC29150b) it.next()).mo117036b(c29149a);
        }
    }

    private void setFeatureFunction() {
        String str;
        if (!C29705p.m119822v().m119886ak()) {
            return;
        }
        boolean zM117299b = C29220b.m117299b(C29705p.m119822v().m119833K());
        if (C29705p.m119822v().m119973t() == zM117299b) {
            C29258h.m117603a("ApplicationInForeground", "0", "", -1);
        } else {
            if (zM117299b) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            C29258h.m117603a(f109952h + str, "0", "", -1);
        }
        C29705p.m119822v().m119929g(C29220b.m117299b(C29705p.m119822v().m119833K()));
    }
}
