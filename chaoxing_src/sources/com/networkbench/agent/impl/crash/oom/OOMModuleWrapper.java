package com.networkbench.agent.impl.crash.oom;

import com.networkbench.agent.impl.base.DefaultInitTask;
import com.networkbench.agent.impl.harvest.PreInitializationInterface;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class OOMModuleWrapper implements PreInitializationInterface {
    public static OOMModuleWrapper INSTANCE = new OOMModuleWrapper();
    private static String OOM_JAVA_LEAK_MODULE_CLASS_NAME = "com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor";
    private static String OOM_MONITOR_BASE_MODULE_CLASS_NAME = "com.networkbench.agent.impl.base.DefaultInitTask";
    private static final String TAG = "NBSAgent.OOMModuleWrapper";
    private boolean isInitOOMModule;
    private boolean isOOMModuleExist;

    private void initJavaMonitorTask() {
        if (!this.isOOMModuleExist) {
            Logger.debug(TAG, "oom module is not exist, skip");
            return;
        }
        Logger.debug(TAG, "init oom java monitor");
        C29233c.f110276a.init(C29682ag.m119645e());
        OOMMonitor.INSTANCE.startLoop(true, false, 5000L);
    }

    @Override // com.networkbench.agent.impl.harvest.PreInitializationInterface
    public void execute() {
        Logger.debug(TAG, "init oom module");
        DefaultInitTask.INSTANCE.init(C29682ag.m119645e());
        initJavaMonitorTask();
        this.isInitOOMModule = true;
    }

    public void initOOMModule() {
        try {
            if (!this.isOOMModuleExist) {
                Logger.warning(TAG, "oom module is not exist, skip");
                return;
            }
            if (this.isInitOOMModule) {
                Logger.debug(TAG, "oom module is inited, skip");
            } else if (checkUserAgreement()) {
                execute();
            } else {
                Logger.debug(TAG, "user agreement is not agreed, skip");
            }
        } catch (Throwable unused) {
        }
    }

    public OOMModuleWrapper() {
        boolean z11;
        if (C29682ag.m119666i(OOM_MONITOR_BASE_MODULE_CLASS_NAME) && C29682ag.m119666i(OOM_JAVA_LEAK_MODULE_CLASS_NAME)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isOOMModuleExist = z11;
        this.isInitOOMModule = false;
    }

    @Override // com.networkbench.agent.impl.harvest.PreInitializationInterface
    public boolean checkUserAgreement() {
        return C29682ag.m119642d(C29705p.m119822v().m119833K());
    }
}
