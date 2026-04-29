package com.networkbench.agent.impl.oom.javaoom.monitor;

import android.app.Activity;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.networkbench.agent.impl.base.CommonConfig;
import com.networkbench.agent.impl.base.MonitorBuildConfig;
import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.base.MonitorLogger;
import com.networkbench.agent.impl.base.MonitorManager;
import com.networkbench.agent.impl.base.Monitor_ApplicationKt;
import com.networkbench.agent.impl.base.Monitor_ProcessKt;
import com.networkbench.agent.impl.base.Monitor_ThreadKt;
import com.networkbench.agent.impl.base.loop.LoopMonitor;
import com.networkbench.agent.impl.crash.oom.NBSCrashTransaction;
import com.networkbench.agent.impl.oom.fastdump.ForkJvmHeapDumper;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMHprofUploader;
import com.networkbench.agent.impl.oom.javaoom.monitor.analysis.AnalysisExtraData;
import com.networkbench.agent.impl.oom.javaoom.monitor.analysis.AnalysisReceiver;
import com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapAnalysisService;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.FastHugeMemoryOOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.FdOOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.HeapOOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.OOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.PhysicalMemoryOOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.ThreadOOMTracker;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35505l;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class OOMMonitor extends LoopMonitor<OOMMonitorConfig> implements LifecycleEventObserver {
    private static final String TAG = "OOMMonitor";
    private static volatile boolean mHasDumped;
    private static volatile boolean mHasProcessOldHprof;
    private static volatile boolean mIsLoopPendingStart;
    private static volatile boolean mIsLoopStarted;
    private static long mMonitorInitTime;

    @NotNull
    public static final OOMMonitor INSTANCE = new OOMMonitor();
    private static final List<OOMTracker> mOOMTrackers = C35381h0.m142546U(new HeapOOMTracker(), new ThreadOOMTracker(), new FdOOMTracker(), new PhysicalMemoryOOMTracker(), new FastHugeMemoryOOMTracker());
    private static final List<String> mTrackReasons = new ArrayList();
    private static List<Runnable> mForegroundPendingRunnables = new ArrayList();

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
        }
    }

    public static final /* synthetic */ List access$getMTrackReasons$p(OOMMonitor oOMMonitor) {
        return mTrackReasons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dumpAndAnalysis() {
        Object objM170506constructorimpl;
        MonitorLog.m117051i(TAG, "dumpAndAnalysis");
        try {
            Result.C35324a c35324a = Result.Companion;
            if (!OOMFileManager.isSpaceEnough()) {
                MonitorLog.m117050e(TAG, "available space not enough", true);
            } else {
                if (mHasDumped) {
                    return;
                }
                mHasDumped = true;
                Date date = new Date();
                File fileCreateJsonAnalysisFile = OOMFileManager.createJsonAnalysisFile(date);
                File fileCreateOOMContextFile = OOMFileManager.createOOMContextFile(date);
                File fileCreateHprofAnalysisFile = OOMFileManager.createHprofAnalysisFile(date);
                fileCreateHprofAnalysisFile.createNewFile();
                fileCreateHprofAnalysisFile.setWritable(true);
                fileCreateHprofAnalysisFile.setReadable(true);
                MonitorLog.m117051i(TAG, "write crash content to file");
                String crashAsString = NBSCrashTransaction.formatCrashAsString(date.getTime());
                C35645f0.m144275o(crashAsString, "NBSCrashTransaction.formatCrashAsString(date.time)");
                C35505l.m143832K(fileCreateOOMContextFile, crashAsString, null, 2, null);
                MonitorLog.m117051i(TAG, "hprof analysis dir:" + OOMFileManager.getHprofAnalysisDir());
                ForkJvmHeapDumper.getInstance().dump(fileCreateHprofAnalysisFile.getAbsolutePath());
                MonitorLog.m117052i(TAG, "end hprof dump", true);
                Thread.sleep(1000L);
                MonitorLog.m117051i(TAG, "start hprof analysis");
                startAnalysisService(fileCreateHprofAnalysisFile, fileCreateJsonAnalysisFile, C35411r0.m143370r3(mTrackReasons, null, null, null, 0, null, null, 63, null));
            }
            objM170506constructorimpl = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(objM170506constructorimpl);
        if (thM170509exceptionOrNullimpl != null) {
            thM170509exceptionOrNullimpl.printStackTrace();
            MonitorLog.m117052i(TAG, "onJvmThreshold Exception " + thM170509exceptionOrNullimpl.getMessage(), true);
        }
    }

    private final boolean isExceedAnalysisPeriod() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("OOMPreferenceManager.getFirstAnalysisTime():");
        OOMPreferenceManager oOMPreferenceManager = OOMPreferenceManager.INSTANCE;
        sb2.append(oOMPreferenceManager.getFirstLaunchTime());
        MonitorLog.m117051i(TAG, sb2.toString());
        if (MonitorBuildConfig.getDEBUG()) {
            return false;
        }
        boolean z11 = System.currentTimeMillis() - oOMPreferenceManager.getFirstLaunchTime() > ((long) getMonitorConfig().getAnalysisPeriodPerVersion());
        if (z11) {
            MonitorLog.m117049e(TAG, "current version is out of max analysis period!");
        }
        return z11;
    }

    private final boolean isExceedAnalysisTimes() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("OOMPreferenceManager.getAnalysisTimes:");
        OOMPreferenceManager oOMPreferenceManager = OOMPreferenceManager.INSTANCE;
        sb2.append(oOMPreferenceManager.getAnalysisTimes());
        MonitorLog.m117051i(TAG, sb2.toString());
        if (MonitorBuildConfig.getDEBUG()) {
            return false;
        }
        boolean z11 = oOMPreferenceManager.getAnalysisTimes() > getMonitorConfig().getAnalysisMaxTimesPerVersion();
        if (z11) {
            MonitorLog.m117049e(TAG, "current version is out of max analysis times!");
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processOldHprofFile() throws IOException {
        MonitorLog.m117051i(TAG, "processHprofFile");
        if (mHasProcessOldHprof) {
            return;
        }
        mHasProcessOldHprof = true;
        reAnalysisHprof();
        manualDumpHprof();
    }

    private final LoopMonitor.LoopState trackOOM() {
        SystemInfo.INSTANCE.refresh();
        mTrackReasons.clear();
        for (OOMTracker oOMTracker : mOOMTrackers) {
            if (oOMTracker.track()) {
                mTrackReasons.add(oOMTracker.reason());
            }
        }
        if (mTrackReasons.isEmpty() || !getMonitorConfig().getEnableHprofDumpAnalysis()) {
            return LoopMonitor.LoopState.Continue.INSTANCE;
        }
        Monitor_ThreadKt.async$default(0L, new InterfaceC39199a<C35487h2>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor.trackOOM.1
            @Override // q50.InterfaceC39199a
            public /* bridge */ /* synthetic */ C35487h2 invoke() {
                invoke2();
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("mTrackReasons:");
                    OOMMonitor oOMMonitor = OOMMonitor.INSTANCE;
                    sb2.append(OOMMonitor.access$getMTrackReasons$p(oOMMonitor));
                    MonitorLog.m117051i(OOMMonitor.TAG, sb2.toString());
                    oOMMonitor.dumpAndAnalysis();
                } catch (Exception unused) {
                    MonitorLog.m117050e(OOMMonitor.TAG, "dumpAndAnalysis error", true);
                }
            }
        }, 1, null);
        return LoopMonitor.LoopState.Terminate.INSTANCE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    @NotNull
    public LoopMonitor.LoopState call() {
        return !Monitor_ApplicationKt.sdkVersionMatch() ? LoopMonitor.LoopState.Terminate.INSTANCE : mHasDumped ? LoopMonitor.LoopState.Terminate.INSTANCE : trackOOM();
    }

    @Override // com.networkbench.agent.impl.base.Monitor
    public void init(@NotNull CommonConfig commonConfig, @NotNull OOMMonitorConfig monitorConfig) {
        C35645f0.m144276p(commonConfig, "commonConfig");
        C35645f0.m144276p(monitorConfig, "monitorConfig");
        super.init(commonConfig, (CommonConfig) monitorConfig);
        mMonitorInitTime = SystemClock.elapsedRealtime();
        OOMPreferenceManager.INSTANCE.init(commonConfig.getSharedPreferencesInvoker());
        OOMFileManager.init(commonConfig.getRootFileInvoker());
        Iterator<OOMTracker> it = mOOMTrackers.iterator();
        while (it.hasNext()) {
            it.next().init(commonConfig, monitorConfig);
        }
        Monitor_ApplicationKt.registerProcessLifecycleObserver(MonitorManager.getApplication(), this);
    }

    private OOMMonitor() {
    }

    public static final /* synthetic */ OOMMonitorConfig access$getMonitorConfig$p(OOMMonitor oOMMonitor) {
        return oOMMonitor.getMonitorConfig();
    }

    private final void manualDumpHprof() {
        File[] fileArrListFiles = OOMFileManager.getManualDumpDir().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File hprofFile : fileArrListFiles) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("manualDumpHprof upload:");
            C35645f0.m144275o(hprofFile, "hprofFile");
            sb2.append(hprofFile.getAbsolutePath());
            MonitorLog.m117051i(TAG, sb2.toString());
            OOMHprofUploader hprofUploader = getMonitorConfig().getHprofUploader();
            if (hprofUploader != null) {
                hprofUploader.upload(hprofFile, OOMHprofUploader.HprofType.STRIPPED);
            }
        }
    }

    private final void reAnalysisHprof() throws IOException {
        String str;
        File[] fileArrListFiles = OOMFileManager.getHprofAnalysisDir().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            if (file.exists()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("file canonicalPath is:");
                C35645f0.m144275o(file, "file");
                sb2.append(file.getCanonicalPath());
                MonitorLog.m117051i(TAG, sb2.toString());
                String name = file.getName();
                C35645f0.m144275o(name, "file.name");
                if (!C36670g0.m149884J2(name, MonitorBuildConfig.getVERSION_NAME(), false, 2, null)) {
                    MonitorLog.m117051i(TAG, "delete other version files " + file.getName());
                    file.delete();
                } else {
                    String canonicalPath = file.getCanonicalPath();
                    C35645f0.m144275o(canonicalPath, "file.canonicalPath");
                    if (C36670g0.m149919b2(canonicalPath, ".hprof", false, 2, null)) {
                        String canonicalPath2 = file.getCanonicalPath();
                        C35645f0.m144275o(canonicalPath2, "file.canonicalPath");
                        File file2 = new File(C36670g0.m149948z2(canonicalPath2, ".hprof", ".json", false, 4, null));
                        if (!file2.exists()) {
                            MonitorLog.m117051i(TAG, "create json file and then start service");
                            file2.createNewFile();
                            startAnalysisService(file, file2, "reanalysis");
                        } else {
                            if (file2.length() == 0) {
                                str = "last analysis isn't succeed, delete file";
                            } else {
                                str = "delete old files";
                            }
                            MonitorLog.m117052i(TAG, str, true);
                            file.delete();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAnalysisService(final File file, final File file2, final String str) {
        String localClassName;
        if (file.length() == 0) {
            file.delete();
            MonitorLog.m117052i(TAG, "hprof file size 0", true);
            return;
        }
        if (!Monitor_ApplicationKt.isForeground(MonitorManager.getApplication())) {
            MonitorLog.m117049e(TAG, "try startAnalysisService, but not foreground");
            mForegroundPendingRunnables.add(new Runnable() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor.startAnalysisService.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        OOMMonitor.INSTANCE.startAnalysisService(file, file2, str);
                    } catch (Exception unused) {
                        MonitorLog.m117052i(OOMMonitor.TAG, "startAnalysisService error", true);
                    }
                }
            });
            return;
        }
        OOMPreferenceManager.INSTANCE.increaseAnalysisTimes();
        AnalysisExtraData analysisExtraData = new AnalysisExtraData();
        analysisExtraData.setReason(str);
        Activity currentActivity = Monitor_ApplicationKt.getCurrentActivity(MonitorManager.getApplication());
        if (currentActivity != null) {
            localClassName = currentActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (localClassName == null) {
            localClassName = "";
        }
        analysisExtraData.setCurrentPage(localClassName);
        analysisExtraData.setUsageSeconds(String.valueOf((SystemClock.elapsedRealtime() - mMonitorInitTime) / 1000));
        HeapAnalysisService.Companion.startAnalysisService(MonitorManager.getApplication(), mForegroundPendingRunnables, file, file2, analysisExtraData, new AnalysisReceiver.ResultCallBack() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor.startAnalysisService.2
            @Override // com.networkbench.agent.impl.oom.javaoom.monitor.analysis.AnalysisReceiver.ResultCallBack
            public void onError() {
                MonitorLog.m117050e(OOMMonitor.TAG, "heap analysis error, do file delete", true);
                file.delete();
                file2.delete();
            }

            @Override // com.networkbench.agent.impl.oom.javaoom.monitor.analysis.AnalysisReceiver.ResultCallBack
            public void onSuccess() {
                MonitorLog.m117052i(OOMMonitor.TAG, "heap analysis success, do upload", true);
                String strM143825D = C35505l.m143825D(file2, null, 1, null);
                MonitorLogger.INSTANCE.addExceptionEvent(strM143825D, 2);
                OOMMonitor oOMMonitor = OOMMonitor.INSTANCE;
                OOMReportUploader reportUploader = OOMMonitor.access$getMonitorConfig$p(oOMMonitor).getReportUploader();
                if (reportUploader != null) {
                    reportUploader.upload(file2, strM143825D);
                }
                OOMHprofUploader hprofUploader = OOMMonitor.access$getMonitorConfig$p(oOMMonitor).getHprofUploader();
                if (hprofUploader != null) {
                    hprofUploader.upload(file, OOMHprofUploader.HprofType.ORIGIN);
                }
            }
        });
    }

    @Override // com.networkbench.agent.impl.base.loop.LoopMonitor
    public long getLoopInterval() {
        return getMonitorConfig().getLoopInterval();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(event, "event");
        int i11 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            mIsLoopPendingStart = mIsLoopStarted;
            MonitorLog.m117051i(TAG, "background");
            stopLoop();
            return;
        }
        if (!mHasDumped && mIsLoopPendingStart) {
            MonitorLog.m117051i(TAG, "foreground");
            LoopMonitor.startLoop$default(this, false, false, 0L, 7, null);
        }
        Iterator<T> it = mForegroundPendingRunnables.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        mForegroundPendingRunnables.clear();
    }

    @Override // com.networkbench.agent.impl.base.loop.LoopMonitor
    public void startLoop(boolean z11, boolean z12, long j11) {
        if (isInitialized()) {
            if (Monitor_ProcessKt.isMainProcess()) {
                MonitorLog.m117051i(TAG, "startLoop()");
                if (mIsLoopStarted) {
                    return;
                }
                mIsLoopStarted = true;
                super.startLoop(z11, z12, j11);
                getLoopHandler().postDelayed(new Runnable() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor.startLoop.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Monitor_ThreadKt.async$default(0L, new InterfaceC39199a<C35487h2>() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.OOMMonitor.startLoop.2.1
                            @Override // q50.InterfaceC39199a
                            public /* bridge */ /* synthetic */ C35487h2 invoke() {
                                invoke2();
                                return C35487h2.f133515a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                try {
                                    OOMMonitor.INSTANCE.processOldHprofFile();
                                } catch (Throwable unused) {
                                    MonitorLog.m117050e(OOMMonitor.TAG, "processOldHprofFile error", true);
                                }
                            }
                        }, 1, null);
                    }
                }, j11);
                return;
            }
            return;
        }
        if (!MonitorBuildConfig.getDEBUG()) {
        } else {
            throw new RuntimeException("Monitor is not initialized");
        }
    }

    @Override // com.networkbench.agent.impl.base.loop.LoopMonitor
    public void stopLoop() {
        if (isInitialized()) {
            if (!Monitor_ProcessKt.isMainProcess()) {
                return;
            }
            super.stopLoop();
            MonitorLog.m117051i(TAG, "stopLoop()");
            mIsLoopStarted = false;
            return;
        }
        if (!MonitorBuildConfig.getDEBUG()) {
        } else {
            throw new RuntimeException("Monitor is not initialized");
        }
    }
}
