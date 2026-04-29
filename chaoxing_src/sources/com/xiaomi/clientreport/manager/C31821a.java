package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.C31820a;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C31904bi;
import com.xiaomi.push.C31905bj;
import com.xiaomi.push.C31907bl;
import com.xiaomi.push.C31908bm;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.RunnableC31906bk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.clientreport.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31821a {

    /* renamed from: a */
    private static final int f121734a;

    /* renamed from: a */
    private static volatile C31821a f121735a;

    /* renamed from: a */
    private Context f121736a;

    /* renamed from: a */
    private Config f121737a;

    /* renamed from: a */
    private IEventProcessor f121738a;

    /* renamed from: a */
    private IPerfProcessor f121739a;

    /* renamed from: a */
    private String f121740a;

    /* renamed from: a */
    private ExecutorService f121742a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    private HashMap<String, HashMap<String, C31820a>> f121741a = new HashMap<>();

    /* renamed from: b */
    private HashMap<String, ArrayList<C31820a>> f121743b = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m128257d() {
        try {
            this.f121738a.mo128283b();
        } catch (Exception e11) {
            AbstractC31818b.m128241d("we: " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m128258e() {
        try {
            this.f121739a.mo128283b();
        } catch (Exception e11) {
            AbstractC31818b.m128241d("wp: " + e11.getMessage());
        }
    }

    /* renamed from: f */
    private void m128259f() {
        if (m128246a(this.f121736a).m128261a().isEventUploadSwitchOpen()) {
            final C31904bi c31904bi = new C31904bi(this.f121736a);
            int eventUploadFrequency = (int) m128246a(this.f121736a).m128261a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - C31908bm.m128807a(this.f121736a).m128808a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                C31873ae.m128579a(this.f121736a).m128585a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.5
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        c31904bi.run();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 10);
            }
            synchronized (C31821a.class) {
                try {
                    if (!C31873ae.m128579a(this.f121736a).m128587a((C31873ae.a) c31904bi, eventUploadFrequency)) {
                        C31873ae.m128579a(this.f121736a).m128590a("100886");
                        C31873ae.m128579a(this.f121736a).m128587a((C31873ae.a) c31904bi, eventUploadFrequency);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: g */
    private void m128260g() {
        if (m128246a(this.f121736a).m128261a().isPerfUploadSwitchOpen()) {
            final C31905bj c31905bj = new C31905bj(this.f121736a);
            int perfUploadFrequency = (int) m128246a(this.f121736a).m128261a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - C31908bm.m128807a(this.f121736a).m128808a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                C31873ae.m128579a(this.f121736a).m128585a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.6
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        c31905bj.run();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 15);
            }
            synchronized (C31821a.class) {
                try {
                    if (!C31873ae.m128579a(this.f121736a).m128587a((C31873ae.a) c31905bj, perfUploadFrequency)) {
                        C31873ae.m128579a(this.f121736a).m128590a("100887");
                        C31873ae.m128579a(this.f121736a).m128587a((C31873ae.a) c31905bj, perfUploadFrequency);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    static {
        int i11;
        if (C32097j.m130561a()) {
            i11 = 30;
        } else {
            i11 = 10;
        }
        f121734a = i11;
    }

    private C31821a(Context context) {
        this.f121736a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m128254b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f121738a;
        if (iEventProcessor != null) {
            iEventProcessor.mo128280a(eventClientReport);
            if (m128244a() >= 10) {
                m128257d();
                C31873ae.m128579a(this.f121736a).m128590a("100888");
            } else {
                m128251a(new C31873ae.a() { // from class: com.xiaomi.clientreport.manager.a.3
                    @Override // com.xiaomi.push.C31873ae.a
                    /* renamed from: a */
                    public String mo128271a() {
                        return "100888";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (C31821a.this.m128244a() > 0) {
                            C31821a.this.f121742a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.3.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    C31821a.this.m128257d();
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                        }
                    }
                }, f121734a);
            }
        }
    }

    /* renamed from: c */
    public void m128270c() {
        if (m128261a().isPerfUploadSwitchOpen()) {
            RunnableC31906bk runnableC31906bk = new RunnableC31906bk();
            runnableC31906bk.m128797a(this.f121739a);
            runnableC31906bk.m128796a(this.f121736a);
            this.f121742a.execute(runnableC31906bk);
        }
    }

    /* renamed from: a */
    public static C31821a m128246a(Context context) {
        if (f121735a == null) {
            synchronized (C31821a.class) {
                try {
                    if (f121735a == null) {
                        f121735a = new C31821a(context);
                    }
                } finally {
                }
            }
        }
        return f121735a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m128255b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f121739a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo128280a(perfClientReport);
            if (m128252b() >= 10) {
                m128258e();
                C31873ae.m128579a(this.f121736a).m128590a("100889");
            } else {
                m128251a(new C31873ae.a() { // from class: com.xiaomi.clientreport.manager.a.4
                    @Override // com.xiaomi.push.C31873ae.a
                    /* renamed from: a */
                    public String mo128271a() {
                        return "100889";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (C31821a.this.m128252b() > 0) {
                            C31821a.this.f121742a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.4.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    C31821a.this.m128258e();
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                        }
                    }
                }, f121734a);
            }
        }
    }

    /* renamed from: a */
    public synchronized Config m128261a() {
        try {
            if (this.f121737a == null) {
                this.f121737a = Config.defaultConfig(this.f121736a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f121737a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m128252b() {
        HashMap<String, HashMap<String, C31820a>> map = this.f121741a;
        int i11 = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, C31820a> map2 = this.f121741a.get(it.next());
                if (map2 != null) {
                    Iterator<String> it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        C31820a c31820a = map2.get(it2.next());
                        if (c31820a instanceof PerfClientReport) {
                            i11 = (int) (i11 + ((PerfClientReport) c31820a).perfCounts);
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: a */
    public void m128263a() {
        m128246a(this.f121736a).m128259f();
        m128246a(this.f121736a).m128260g();
    }

    /* renamed from: a */
    public void m128267a(String str) {
        this.f121740a = str;
    }

    /* renamed from: a */
    public void m128264a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f121737a = config;
        this.f121738a = iEventProcessor;
        this.f121739a = iPerfProcessor;
        iEventProcessor.setEventMap(this.f121743b);
        this.f121739a.setPerfMap(this.f121741a);
    }

    /* renamed from: a */
    public void m128268a(boolean z11, boolean z12, long j11, long j12) {
        Config config = this.f121737a;
        if (config != null) {
            if (z11 == config.isEventUploadSwitchOpen() && z12 == this.f121737a.isPerfUploadSwitchOpen() && j11 == this.f121737a.getEventUploadFrequency() && j12 == this.f121737a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f121737a.getEventUploadFrequency();
            long perfUploadFrequency = this.f121737a.getPerfUploadFrequency();
            Config configBuild = Config.getBuilder().setAESKey(C31907bl.m128799a(this.f121736a)).setEventEncrypted(this.f121737a.isEventEncrypted()).setEventUploadSwitchOpen(z11).setEventUploadFrequency(j11).setPerfUploadSwitchOpen(z12).setPerfUploadFrequency(j12).build(this.f121736a);
            this.f121737a = configBuild;
            if (!configBuild.isEventUploadSwitchOpen()) {
                C31873ae.m128579a(this.f121736a).m128590a("100886");
            } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                AbstractC31818b.m128239c(this.f121736a.getPackageName() + "reset event job " + configBuild.getEventUploadFrequency());
                m128259f();
            }
            if (!this.f121737a.isPerfUploadSwitchOpen()) {
                C31873ae.m128579a(this.f121736a).m128590a("100887");
                return;
            }
            if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                AbstractC31818b.m128239c(this.f121736a.getPackageName() + " reset perf job " + configBuild.getPerfUploadFrequency());
                m128260g();
            }
        }
    }

    /* renamed from: b */
    public void m128269b() {
        if (m128261a().isEventUploadSwitchOpen()) {
            RunnableC31906bk runnableC31906bk = new RunnableC31906bk();
            runnableC31906bk.m128796a(this.f121736a);
            runnableC31906bk.m128797a(this.f121738a);
            this.f121742a.execute(runnableC31906bk);
        }
    }

    /* renamed from: a */
    private void m128251a(C31873ae.a aVar, int i11) {
        C31873ae.m128579a(this.f121736a).m128591b(aVar, i11);
    }

    /* renamed from: a */
    public void m128265a(final EventClientReport eventClientReport) {
        if (m128261a().isEventUploadSwitchOpen()) {
            this.f121742a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C31821a.this.m128254b(eventClientReport);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* renamed from: a */
    public void m128266a(final PerfClientReport perfClientReport) {
        if (m128261a().isPerfUploadSwitchOpen()) {
            this.f121742a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C31821a.this.m128255b(perfClientReport);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m128244a() {
        HashMap<String, ArrayList<C31820a>> map = this.f121743b;
        if (map == null) {
            return 0;
        }
        Iterator<String> it = map.keySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            ArrayList<C31820a> arrayList = this.f121743b.get(it.next());
            size += arrayList != null ? arrayList.size() : 0;
        }
        return size;
    }

    /* renamed from: a */
    public EventClientReport m128262a(int i11, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i11;
        eventClientReport.eventId = C31897bb.m128759a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f121736a.getPackageName());
        eventClientReport.setSdkVersion(this.f121740a);
        return eventClientReport;
    }
}
