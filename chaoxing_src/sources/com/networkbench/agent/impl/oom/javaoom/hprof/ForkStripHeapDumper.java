package com.networkbench.agent.impl.oom.javaoom.hprof;

import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.base.Monitor_ApplicationKt;
import com.networkbench.agent.impl.base.Monitor_SoKt;
import com.networkbench.agent.impl.oom.fastdump.ForkJvmHeapDumper;
import com.networkbench.agent.impl.oom.fastdump.HeapDumper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ForkStripHeapDumper implements HeapDumper {
    private static final String TAG = "OOMMonitor_ForkStripHeapDumper";
    private boolean mLoadSuccess;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Holder {
        private static final ForkStripHeapDumper INSTANCE = new ForkStripHeapDumper();

        private Holder() {
        }
    }

    @Override // com.networkbench.agent.impl.oom.fastdump.HeapDumper
    public synchronized boolean dump(String str) {
        MonitorLog.m117051i(TAG, "dump " + str);
        if (!Monitor_ApplicationKt.sdkVersionMatch()) {
            throw new UnsupportedOperationException("dump failed caused by sdk version not supported!");
        }
        init();
        boolean zDump = false;
        if (!this.mLoadSuccess) {
            MonitorLog.m117049e(TAG, "dump failed caused by so not loaded!");
            return false;
        }
        try {
            hprofName(str);
            zDump = ForkJvmHeapDumper.getInstance().dump(str);
            MonitorLog.m117051i(TAG, "dump result " + zDump);
        } catch (Exception e11) {
            MonitorLog.m117049e(TAG, "dump failed caused by " + e11);
            e11.printStackTrace();
        }
        return zDump;
    }

    public native void hprofName(String str);

    public native void initStripDump();

    private ForkStripHeapDumper() {
    }

    private void init() {
        if (!this.mLoadSuccess && Monitor_SoKt.loadSoQuietly("tingyun-strip-dump")) {
            this.mLoadSuccess = true;
            initStripDump();
        }
    }

    public static ForkStripHeapDumper getInstance() {
        return Holder.INSTANCE;
    }
}
