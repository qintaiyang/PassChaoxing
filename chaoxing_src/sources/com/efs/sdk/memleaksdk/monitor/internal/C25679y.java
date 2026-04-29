package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import android.os.SystemClock;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorConfigJava;
import com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult;
import com.efs.sdk.memleaksdk.monitor.UMonitorReporter;
import com.efs.sdk.memleaksdk.monitor.UMonitorService;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC25625c;
import com.efs.sdk.memleaksdk.monitor.internal.C25665k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25679y extends AbstractCallableC25625c<UMonitorConfigJava> {

    /* renamed from: b */
    public static final C25679y f98192b = new C25679y();

    /* renamed from: e */
    private long f98195e;

    /* renamed from: g */
    private volatile boolean f98197g;

    /* renamed from: h */
    private volatile boolean f98198h;

    /* renamed from: i */
    private volatile boolean f98199i;

    /* renamed from: j */
    private volatile boolean f98200j;

    /* renamed from: c */
    private final List<AbstractC25576ae> f98193c = Arrays.asList(new C25574ac(), new C25578ag(), new C25573ab(), new C25577af(), new C25575ad());

    /* renamed from: d */
    private final List<String> f98194d = new ArrayList();

    /* renamed from: f */
    private final List<Runnable> f98196f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m105051i() throws IOException {
        if (this.f98200j) {
            return;
        }
        this.f98200j = true;
        File[] fileArrListFiles = C25659e.m104962c().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.exists() && !file.isDirectory()) {
                if (!file.getName().startsWith(UMUtils.getAppVersionName(UMonitor.getContext()))) {
                    file.delete();
                } else if (!file.getName().endsWith(".hprof")) {
                    file.delete();
                } else if (!new File(C25659e.m104959b(), file.getName()).exists()) {
                    file.delete();
                }
            }
        }
        m105052j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m105053k() {
        try {
            C25661g.m104973b(UMonitor.TAG, "dump and analysis");
            if (!C25659e.m104966f()) {
                C25661g.m104976d(UMonitor.TAG, "available space not enough");
                return;
            }
            if (this.f98199i) {
                return;
            }
            this.f98199i = true;
            Date date = new Date();
            File fileM104960b = C25659e.m104960b(date);
            File fileM104954a = C25659e.m104954a(date);
            if (fileM104954a.exists()) {
                fileM104954a.delete();
            }
            fileM104954a.createNewFile();
            fileM104954a.setWritable(true);
            fileM104954a.setReadable(true);
            File fileM104963c = C25659e.m104963c(date);
            if (fileM104963c.exists()) {
                fileM104963c.delete();
            }
            fileM104963c.createNewFile();
            fileM104963c.setWritable(true);
            fileM104963c.setReadable(true);
            C25665k.a.f98162a.m104987a(fileM104954a.getPath(), fileM104963c.getPath());
            C25661g.m104973b(UMonitor.TAG, "end hprof dump");
            Thread.sleep(C23470c.f86893b);
            C25661g.m104973b(UMonitor.TAG, "start hprof analysis");
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = this.f98194d.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
            sb2.setLength(sb2.length() - 1);
            m105044a(fileM104954a, fileM104960b, sb2.toString());
        } catch (Throwable th2) {
            C25661g.m104972a(UMonitor.TAG, "dump and analysis failed", th2);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC25625c
    /* renamed from: b */
    public long mo104758b() {
        return m104668a().getLoopInterval();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC25625c
    /* renamed from: c */
    public void mo104759c() {
        if (this.f97683a && UMUtils.isMainProgress(UMonitor.getContext())) {
            super.mo104759c();
            C25661g.m104973b(UMonitor.TAG, "stopLoop()");
            this.f98197g = false;
        }
    }

    /* renamed from: d */
    public AbstractCallableC25625c.a m105055d() {
        if (!UMonitor.isNotSupport()) {
            return this.f98199i ? AbstractCallableC25625c.a.Terminate : m105050h();
        }
        C25661g.m104975c(UMonitor.TAG, "not supported! android sdk version: " + Build.VERSION.SDK_INT);
        return AbstractCallableC25625c.a.Terminate;
    }

    private C25679y() {
    }

    /* renamed from: f */
    private boolean m105048f() {
        boolean z11 = false;
        if (m104668a().isDebugMode()) {
            return false;
        }
        int iM104977a = C25662h.m104977a();
        C25661g.m104973b(UMonitor.TAG, "sp getAnalysisTimes: " + iM104977a);
        if (iM104977a > m104668a().getAnalysisMaxTimesPerVersion()) {
            z11 = true;
        }
        if (z11) {
            C25661g.m104976d(UMonitor.TAG, "current version is out of max analysis times");
        }
        return z11;
    }

    /* renamed from: g */
    private boolean m105049g() {
        boolean z11 = false;
        if (m104668a().isDebugMode()) {
            return false;
        }
        long jM104981c = C25662h.m104981c();
        C25661g.m104973b(UMonitor.TAG, "sp getFirstAnalysisTime: " + jM104981c);
        if (System.currentTimeMillis() - jM104981c > m104668a().getAnalysisPeriodPerVersion()) {
            z11 = true;
        }
        if (z11) {
            C25661g.m104976d(UMonitor.TAG, "current version is out of max analysis period!");
        }
        return z11;
    }

    /* renamed from: h */
    private AbstractCallableC25625c.a m105050h() throws Throwable {
        C25579ah.m104460a();
        this.f98194d.clear();
        for (AbstractC25576ae abstractC25576ae : this.f98193c) {
            if (abstractC25576ae.mo104453b()) {
                this.f98194d.add(abstractC25576ae.mo104455d());
            }
        }
        if (!this.f98194d.isEmpty() && m104668a().getEnableHprofDumpAnalysis()) {
            if (!m105049g() && !m105048f()) {
                C25652d.m104906a(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            C25661g.m104973b(UMonitor.TAG, "reason: " + C25679y.this.f98194d);
                            C25679y.this.m105053k();
                        } catch (Throwable th2) {
                            C25661g.m104974b(UMonitor.TAG, "startAnalysisService", th2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 0L);
            } else {
                C25661g.m104976d(UMonitor.TAG, "trigger, but exec analysis times or period!");
            }
            return AbstractCallableC25625c.a.Terminate;
        }
        return AbstractCallableC25625c.a.Continue;
    }

    /* renamed from: j */
    private void m105052j() throws IOException {
        File[] fileArrListFiles = C25659e.m104959b().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.exists() && !file.isDirectory()) {
                    if (!file.getName().startsWith(UMUtils.getAppVersionName(UMonitor.getContext()))) {
                        C25661g.m104973b(UMonitor.TAG, "delete other version file: " + file.getName());
                        file.delete();
                    } else if (!file.getName().endsWith(".hprof")) {
                        File file2 = new File(file.getPath().replace(".hprof", ".json"));
                        if (!file2.exists()) {
                            try {
                                file2.createNewFile();
                            } catch (Exception unused) {
                            }
                            m105044a(file, file2, "re-analysis");
                        } else {
                            C25661g.m104973b(UMonitor.TAG, "json file is exist, skip analysis");
                            file2.delete();
                            file.delete();
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ AbstractCallableC25625c.a call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractCallableC25625c.a aVarM105055d = m105055d();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVarM105055d;
    }

    /* renamed from: e */
    public final void m105056e() {
        if (C25660f.m104967a().m104970c()) {
            C25661g.m104973b(UMonitor.TAG, "foreground");
            if (!this.f98199i && this.f98198h) {
                mo104757a(0L);
            }
            Iterator<Runnable> it = this.f98196f.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.f98196f.clear();
            return;
        }
        this.f98198h = this.f98197g;
        C25661g.m104973b(UMonitor.TAG, "background");
        mo104759c();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25598b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo104669a(UMonitorConfigJava uMonitorConfigJava) {
        super.mo104669a((C25679y) uMonitorConfigJava);
        this.f98195e = SystemClock.elapsedRealtime();
        C25662h.m104979a(UMonitor.getContext());
        C25659e.m104958a(new File(UMonitor.getContext().getFilesDir(), "u_monitor").getPath());
        Iterator<AbstractC25576ae> it = this.f98193c.iterator();
        while (it.hasNext()) {
            it.next().mo104669a(uMonitorConfigJava);
        }
        C25661g.m104973b(UMonitor.TAG, "init");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC25625c
    /* renamed from: a */
    public void mo104757a(long j11) {
        if (this.f97683a && UMUtils.isMainProgress(UMonitor.getContext())) {
            C25661g.m104973b(UMonitor.TAG, "startLoop");
            if (this.f98197g) {
                return;
            }
            this.f98197g = true;
            super.mo104757a(j11);
            C25652d.m104906a(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C25679y.this.m105051i();
                    } catch (Throwable th2) {
                        C25661g.m104974b(UMonitor.TAG, "startLoop task", th2);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m105044a(final File file, final File file2, final String str) {
        if (file.length() == 0) {
            file.delete();
            C25661g.m104973b(UMonitor.TAG, "hprof file size 0");
        } else {
            if (!C25660f.m104967a().m104970c()) {
                C25661g.m104976d(UMonitor.TAG, "try start service, but not foreground");
                this.f98196f.add(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C25679y.this.m105044a(file, file2, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return;
            }
            C25662h.m104980b();
            C25680z c25680z = new C25680z();
            c25680z.f98210a = str;
            c25680z.f98212c = C25660f.m104967a().m104969b();
            c25680z.f98211b = String.valueOf((SystemClock.elapsedRealtime() - this.f98195e) / 1000);
            UMonitorService.startAnalysisService(UMonitor.getContext(), file.getPath(), file2.getPath(), c25680z, new UMonitorHeapResult.InterfaceC25565a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.4
                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult.InterfaceC25565a
                /* renamed from: a */
                public void mo104440a() {
                    C25661g.m104973b(UMonitor.TAG, "heap analysis found leak, do upload");
                    UMonitorReporter reporter = ((UMonitorConfigJava) C25679y.this.m104668a()).getReporter();
                    if (reporter == null) {
                        return;
                    }
                    try {
                        reporter.onJavaHeap(new File(C25659e.m104962c(), file.getName()), new JSONObject(C25659e.m104961b(file2)));
                        file.delete();
                        file2.delete();
                    } catch (Throwable th2) {
                        C25661g.m104974b(UMonitor.TAG, "startService result failed", th2);
                    }
                }

                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult.InterfaceC25565a
                /* renamed from: b */
                public void mo104441b() {
                    C25661g.m104976d(UMonitor.TAG, "heap analysis end, file delete");
                    file.delete();
                    file2.delete();
                }
            });
        }
    }
}
