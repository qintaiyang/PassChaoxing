package com.networkbench.agent.impl.oom.javaoom.monitor.tracker;

import android.system.Os;
import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35505l;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FdOOMTracker extends OOMTracker {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int FD_COUNT_THRESHOLD_GAP = 50;
    private static final String TAG = "OOMMonitor_FdOOMTracker";
    private int mLastFdCount;
    private int mOverThresholdCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public void reset() {
        this.mLastFdCount = 0;
        this.mOverThresholdCount = 0;
    }

    private final void dumpFdIfNeed() {
        Object objM170506constructorimpl;
        Collection collectionM142535J;
        Object objM170506constructorimpl2;
        MonitorLog.m117051i(TAG, "over threshold dumpFdIfNeed");
        if (this.mOverThresholdCount > getMonitorConfig().getMaxOverThresholdCount()) {
            return;
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(new File("/proc/self/fd").listFiles());
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl) != null) {
            MonitorLog.m117051i(TAG, "/proc/self/fd child files is empty");
            objM170506constructorimpl = new File[0];
        }
        File[] fileArr = (File[]) objM170506constructorimpl;
        if (fileArr != null) {
            collectionM142535J = new ArrayList(fileArr.length);
            for (File file : fileArr) {
                try {
                    Result.C35324a c35324a3 = Result.Companion;
                    C35645f0.m144275o(file, "file");
                    objM170506constructorimpl2 = Result.m170506constructorimpl(Os.readlink(file.getPath()));
                } catch (Throwable th3) {
                    Result.C35324a c35324a4 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th3));
                }
                if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl2) != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("failed to read link ");
                    C35645f0.m144275o(file, "file");
                    sb2.append(file.getPath());
                    objM170506constructorimpl2 = sb2.toString();
                }
                collectionM142535J.add((String) objM170506constructorimpl2);
            }
        } else {
            collectionM142535J = C35381h0.m142535J();
        }
        File fileCreateDumpFile = OOMFileManager.createDumpFile(OOMFileManager.getFdDumpDir());
        try {
            Result.C35324a c35324a5 = Result.Companion;
            C35505l.m143832K(fileCreateDumpFile, C35411r0.m143370r3(C35411r0.m143391v5(collectionM142535J), ",", null, null, 0, null, null, 62, null), null, 2, null);
            Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th4) {
            Result.C35324a c35324a6 = Result.Companion;
            Result.m170506constructorimpl(C35328a1.m140684a(th4));
        }
    }

    private final int getFdCount() {
        File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles.length;
        }
        return 0;
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    @NotNull
    public String reason() {
        return "reason_fd_oom";
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public boolean track() {
        int fdCount = getFdCount();
        if (fdCount > getMonitorConfig().getFdThreshold() && fdCount >= this.mLastFdCount - 50) {
            this.mOverThresholdCount++;
            MonitorLog.m117051i(TAG, "[meet condition] overThresholdCount: " + this.mOverThresholdCount + ", fdCount: " + fdCount);
            dumpFdIfNeed();
        } else {
            reset();
        }
        this.mLastFdCount = fdCount;
        if (this.mOverThresholdCount >= getMonitorConfig().getMaxOverThresholdCount()) {
            return true;
        }
        return false;
    }
}
