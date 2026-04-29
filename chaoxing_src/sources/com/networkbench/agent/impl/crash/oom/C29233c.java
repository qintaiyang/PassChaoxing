package com.networkbench.agent.impl.crash.oom;

import android.app.Application;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.base.InitTask;
import com.networkbench.agent.impl.base.MonitorManager;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMHprofUploader;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitorConfig;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMReportUploader;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29655a;
import com.networkbench.agent.impl.util.C29697h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29233c implements InitTask {

    /* renamed from: a */
    public static final C29233c f110276a = new C29233c();

    /* renamed from: b */
    private static final String f110277b = "NBSAgent.OOMJavaMonitorTask";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m117408a(String str) {
        return !C29655a.f112053a.m119282c(C29237g.m117424a(str));
    }

    @Override // com.networkbench.agent.impl.base.InitTask
    public void init(@NonNull Application application) {
        MonitorManager.addMonitorConfig(new OOMMonitorConfig.Builder().setEnableHprofDumpAnalysis(true).setHprofUploader(new OOMHprofUploader() { // from class: com.networkbench.agent.impl.crash.oom.c.2
            @Override // com.networkbench.agent.impl.oom.javaoom.monitor.OOMHprofUploader
            public void upload(@NonNull File file, @NonNull OOMHprofUploader.HprofType hprofType) {
                try {
                    Logger.debug(C29233c.f110277b, "todo, upload hprof " + file.getName() + " if necessary");
                    file.delete();
                } catch (Throwable th2) {
                    Logger.error(C29233c.f110277b, "hprof process error", th2);
                }
            }
        }).setReportUploader(new OOMReportUploader() { // from class: com.networkbench.agent.impl.crash.oom.c.1
            @Override // com.networkbench.agent.impl.oom.javaoom.monitor.OOMReportUploader
            public void upload(@NonNull File file, @NonNull String str) {
                if (file != null) {
                    try {
                        C29234d c29234d = new C29234d(file.getParentFile());
                        if (c29234d.m117418b()) {
                            Logger.debug(C29233c.f110277b, "isFileOverThreshold true");
                            c29234d.m117419c();
                        }
                        if (!C29233c.this.m117408a(file.getName())) {
                            c29234d.m117415a(file);
                            return;
                        }
                        Logger.debug(C29233c.f110277b, "report oom file now");
                        String strM119796b = C29697h.m119796b(file);
                        c29234d.m117417a(strM119796b, file);
                        try {
                            if (C29705p.m119822v().m119870aG()) {
                                NBSAppAgent.debugLog(strM119796b, "TingyunSDK_OOM");
                            }
                        } catch (Throwable th2) {
                            C29245h.m117483j("NBSPageData addAll() has an error : " + th2);
                        }
                    } catch (Throwable th3) {
                        Logger.error(C29233c.f110277b, "report json process error", th3);
                    }
                }
            }
        }).build());
    }
}
