package com.networkbench.agent.impl.oom.javaoom.monitor.tracker;

import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35505l;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ThreadOOMTracker extends OOMTracker {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OOMMonitor_ThreadOOMTracker";
    private static final int THREAD_COUNT_THRESHOLD_GAP = 50;
    private int mLastThreadCount;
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
        this.mLastThreadCount = 0;
        this.mOverThresholdCount = 0;
    }

    private final void dumpThreadIfNeed() {
        Object objM170506constructorimpl;
        Collection collectionM142535J;
        Object objM170506constructorimpl2;
        MonitorLog.m117051i(TAG, "over threshold dumpThreadIfNeed");
        if (this.mOverThresholdCount > getMonitorConfig().getMaxOverThresholdCount()) {
            return;
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(new File("/proc/self/task").listFiles());
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl) != null) {
            MonitorLog.m117051i(TAG, "/proc/self/task child files is empty");
            objM170506constructorimpl = new File[0];
        }
        File[] fileArr = (File[]) objM170506constructorimpl;
        if (fileArr != null) {
            ArrayList<String> arrayList = new ArrayList(fileArr.length);
            for (File file : fileArr) {
                try {
                    Result.C35324a c35324a3 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(C35505l.m143825D(new File(file, "comm"), null, 1, null));
                } catch (Throwable th3) {
                    Result.C35324a c35324a4 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th3));
                }
                Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(objM170506constructorimpl2);
                if (thM170509exceptionOrNullimpl != null) {
                    objM170506constructorimpl2 = "failed to read " + thM170509exceptionOrNullimpl + "/comm";
                }
                arrayList.add((String) objM170506constructorimpl2);
            }
            collectionM142535J = new ArrayList(C35384i0.m142570d0(arrayList, 10));
            for (String strSubstring : arrayList) {
                if (C36670g0.m149919b2(strSubstring, "\n", false, 2, null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    C35645f0.m144275o(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                collectionM142535J.add(strSubstring);
            }
        } else {
            collectionM142535J = C35381h0.m142535J();
        }
        MonitorLog.m117051i(TAG, "threadNames = " + collectionM142535J);
        File fileCreateDumpFile = OOMFileManager.createDumpFile(OOMFileManager.getThreadDumpDir());
        try {
            Result.C35324a c35324a5 = Result.Companion;
            C35505l.m143832K(fileCreateDumpFile, C35411r0.m143370r3(collectionM142535J, ",", null, null, 0, null, null, 62, null), null, 2, null);
            Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th4) {
            Result.C35324a c35324a6 = Result.Companion;
            Result.m170506constructorimpl(C35328a1.m140684a(th4));
        }
    }

    private final int getThreadCount() {
        return SystemInfo.INSTANCE.getProcStatus().getThread();
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    @NotNull
    public String reason() {
        return "reason_thread_oom";
    }

    @Override // com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker
    public boolean track() {
        int threadCount = getThreadCount();
        if (threadCount > getMonitorConfig().getThreadThreshold() && threadCount >= this.mLastThreadCount - 50) {
            this.mOverThresholdCount++;
            MonitorLog.m117051i(TAG, "[meet condition] overThresholdCount:" + this.mOverThresholdCount + ", threadCount: " + threadCount);
            dumpThreadIfNeed();
        } else {
            reset();
        }
        this.mLastThreadCount = threadCount;
        if (this.mOverThresholdCount >= getMonitorConfig().getMaxOverThresholdCount()) {
            return true;
        }
        return false;
    }
}
