package com.networkbench.agent.impl.oom.fastdump;

import android.os.Debug;
import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.base.Monitor_ApplicationKt;
import com.networkbench.agent.impl.base.Monitor_SoKt;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ForkJvmHeapDumper implements HeapDumper {
    private static final String TAG = "OOMMonitor_ForkJvmHeapDumper";
    private boolean mLoadSuccess;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Holder {
        private static final ForkJvmHeapDumper INSTANCE = new ForkJvmHeapDumper();

        private Holder() {
        }
    }

    private native void exitProcess();

    private native void nativeInit();

    private native boolean resumeAndWait(int i11);

    private native int suspendAndFork();

    @Override // com.networkbench.agent.impl.oom.fastdump.HeapDumper
    public synchronized boolean dump(String str) {
        MonitorLog.m117051i(TAG, "dump " + str);
        if (!Monitor_ApplicationKt.sdkVersionMatch()) {
            throw new UnsupportedOperationException("dump failed caused by sdk version not supported!");
        }
        init();
        boolean zResumeAndWait = false;
        if (!this.mLoadSuccess) {
            MonitorLog.m117049e(TAG, "dump failed caused by so not loaded!");
            return false;
        }
        try {
            MonitorLog.m117051i(TAG, "before suspend and fork.");
            int iSuspendAndFork = suspendAndFork();
            MonitorLog.m117051i(TAG, "pid is " + iSuspendAndFork);
            if (iSuspendAndFork == 0) {
                MonitorLog.m117051i(TAG, "pid == 0, use debug dumpHprofData");
                Debug.dumpHprofData(str);
                MonitorLog.m117051i(TAG, "pid == 0, dumpHprofData end");
                exitProcess();
            } else if (iSuspendAndFork > 0) {
                MonitorLog.m117051i(TAG, "child pid is " + iSuspendAndFork + ", begin resume AndWait");
                zResumeAndWait = resumeAndWait(iSuspendAndFork);
                MonitorLog.m117051i(TAG, "dump " + zResumeAndWait + ", notify from pid " + iSuspendAndFork);
            }
        } catch (IOException e11) {
            MonitorLog.m117049e(TAG, "dump failed caused by " + e11);
            e11.printStackTrace();
        }
        return zResumeAndWait;
    }

    private ForkJvmHeapDumper() {
    }

    private void init() {
        if (!this.mLoadSuccess && Monitor_SoKt.loadSoQuietly("tingyun-fast-dump")) {
            this.mLoadSuccess = true;
            nativeInit();
        }
    }

    public static ForkJvmHeapDumper getInstance() {
        return Holder.INSTANCE;
    }
}
