package com.networkbench.agent.impl.oom.javaoom.monitor.analysis;

import android.app.Application;
import android.app.IntentService;
import android.content.Intent;
import android.os.Build;
import android.os.Debug;
import android.os.ResultReceiver;
import com.networkbench.agent.impl.base.MonitorLog;
import com.networkbench.agent.impl.base.Monitor_ApplicationKt;
import com.networkbench.agent.impl.kshark.AndroidMetadataExtractor;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.networkbench.agent.impl.kshark.ApplicationLeak;
import com.networkbench.agent.impl.kshark.HeapAnalyzer;
import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapGraph;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HprofHeapGraph;
import com.networkbench.agent.impl.kshark.HprofRecordTag;
import com.networkbench.agent.impl.kshark.LeakTrace;
import com.networkbench.agent.impl.kshark.LeakTraceObject;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import com.networkbench.agent.impl.kshark.LibraryLeak;
import com.networkbench.agent.impl.kshark.OnAnalysisProgressListener;
import com.networkbench.agent.impl.kshark.ProguardMapping;
import com.networkbench.agent.impl.kshark.SharkLog;
import com.networkbench.agent.impl.kshark.internal.AndroidNativeSizeMapper;
import com.networkbench.agent.impl.kshark.internal.ShallowSizeCalculator;
import com.networkbench.agent.impl.oom.javaoom.monitor.OOMFileManager;
import com.networkbench.agent.impl.oom.javaoom.monitor.analysis.AnalysisReceiver;
import com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapReport;
import com.networkbench.agent.impl.oom.javaoom.monitor.tracker.model.SystemInfo;
import com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit;
import com.networkbench.com.google.gson.Gson;
import io.noties.markwon.ext.latex.C34207e;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35505l;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36661c;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapAnalysisService extends IntentService {
    private static final String ACTIVITY_CLASS_NAME = "android.app.Activity";
    private static final String ANDROIDX_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";

    @NotNull
    public static final String BITMAP_CLASS_NAME = "android.graphics.Bitmap";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_BIG_BITMAP = 1049089;
    private static final int DEFAULT_BIG_OBJECT_ARRAY = 262144;
    private static final int DEFAULT_BIG_PRIMITIVE_ARRAY = 262144;
    private static final String DESTROYED_FIELD_NAME = "mDestroyed";
    private static final String FINISHED_FIELD_NAME = "mFinished";
    private static final String FRAGMENT_MANAGER_FIELD_NAME = "mFragmentManager";
    private static final String FRAGMENT_MCALLED_FIELD_NAME = "mCalled";
    private static final String NATIVE_ALLOCATION_CLASS_NAME = "libcore.util.NativeAllocationRegistry";
    private static final String NATIVE_ALLOCATION_CLEANER_THUNK_CLASS_NAME = "libcore.util.NativeAllocationRegistry$CleanerThunk";
    private static final String NATIVE_FRAGMENT_CLASS_NAME = "android.app.Fragment";
    private static final String OOM_ANALYSIS_EXCEPTION_TAG = "OOMMonitor_Exception";
    private static final String OOM_ANALYSIS_TAG = "OOMMonitor";
    private static final int SAME_CLASS_LEAK_OBJECT_PATH_THRESHOLD = 45;
    private static final String SUPPORT_FRAGMENT_CLASS_NAME = "android.support.v4.app.Fragment";
    private static final String TAG = "OOMMonitor_HeapAnalysisService";
    private static final String WINDOW_CLASS_NAME = "android.view.Window";
    private HeapGraph mHeapGraph;
    private final HeapReport mLeakModel;
    private final Map<Long, String> mLeakReasonTable;
    private final Set<Long> mLeakingObjectIds;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @Retention(RetentionPolicy.RUNTIME)
        public @interface Info {

            @NotNull
            public static final String CURRENT_PAGE = "CURRENT_PAGE";

            @NotNull
            public static final C42220Companion Companion = C42220Companion.$$INSTANCE;

            @NotNull
            public static final String DEVICE_AVA_MEM = "DEVICE_AVA_MEM";

            @NotNull
            public static final String DEVICE_MAX_MEM = "DEVICE_MAX_MEM";

            /* renamed from: FD */
            @NotNull
            public static final String f111567FD = "FD";

            @NotNull
            public static final String HPROF_FILE = "HPROF_FILE";

            @NotNull
            public static final String JAVA_MAX_MEM = "JAVA_MAX_MEM";

            @NotNull
            public static final String JAVA_USED_MEM = "JAVA_USED_MEM";

            @NotNull
            public static final String JSON_FILE = "JSON_FILE";

            @NotNull
            public static final String MANUFACTURE = "MANUFACTURE";

            @NotNull
            public static final String MODEL = "MODEL";

            @NotNull
            public static final String PSS = "PSS";

            @NotNull
            public static final String REASON = "REASON";

            @NotNull
            public static final String RESULT_RECEIVER = "RESULT_RECEIVER";

            @NotNull
            public static final String ROOT_PATH = "ROOT_PATH";

            @NotNull
            public static final String RSS = "RSS";

            @NotNull
            public static final String SDK = "SDK";

            @NotNull
            public static final String THREAD = "THREAD";

            @NotNull
            public static final String TIME = "TIME";

            @NotNull
            public static final String USAGE_TIME = "USAGE_TIME";

            @NotNull
            public static final String VSS = "VSS";

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapAnalysisService$Companion$Info$Companion, reason: collision with other inner class name */
            public static final class C42220Companion {
                static final /* synthetic */ C42220Companion $$INSTANCE = new C42220Companion();

                @NotNull
                public static final String CURRENT_PAGE = "CURRENT_PAGE";

                @NotNull
                public static final String DEVICE_AVA_MEM = "DEVICE_AVA_MEM";

                @NotNull
                public static final String DEVICE_MAX_MEM = "DEVICE_MAX_MEM";

                /* renamed from: FD */
                @NotNull
                public static final String f111568FD = "FD";

                @NotNull
                public static final String HPROF_FILE = "HPROF_FILE";

                @NotNull
                public static final String JAVA_MAX_MEM = "JAVA_MAX_MEM";

                @NotNull
                public static final String JAVA_USED_MEM = "JAVA_USED_MEM";

                @NotNull
                public static final String JSON_FILE = "JSON_FILE";

                @NotNull
                public static final String MANUFACTURE = "MANUFACTURE";

                @NotNull
                public static final String MODEL = "MODEL";

                @NotNull
                public static final String PSS = "PSS";

                @NotNull
                public static final String REASON = "REASON";

                @NotNull
                public static final String RESULT_RECEIVER = "RESULT_RECEIVER";

                @NotNull
                public static final String ROOT_PATH = "ROOT_PATH";

                @NotNull
                public static final String RSS = "RSS";

                @NotNull
                public static final String SDK = "SDK";

                @NotNull
                public static final String THREAD = "THREAD";

                @NotNull
                public static final String TIME = "TIME";

                @NotNull
                public static final String USAGE_TIME = "USAGE_TIME";

                @NotNull
                public static final String VSS = "VSS";

                private C42220Companion() {
                }
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAnalysisService(@NotNull final Application context, @NotNull List<Runnable> mForegroundPendingRunnables, @Nullable File file, @Nullable File file2, @NotNull AnalysisExtraData extraData, @Nullable AnalysisReceiver.ResultCallBack resultCallBack) {
            C35645f0.m144276p(context, "context");
            C35645f0.m144276p(mForegroundPendingRunnables, "mForegroundPendingRunnables");
            C35645f0.m144276p(extraData, "extraData");
            MonitorLog.m117051i(HeapAnalysisService.TAG, "startAnalysisService");
            AnalysisReceiver analysisReceiver = new AnalysisReceiver();
            analysisReceiver.setResultCallBack(resultCallBack);
            final Intent intent = new Intent(context, (Class<?>) HeapAnalysisService.class);
            if (file != null) {
                intent.putExtra("HPROF_FILE", file.getCanonicalPath());
            }
            if (file2 != null) {
                intent.putExtra("JSON_FILE", file2.getCanonicalPath());
            }
            intent.putExtra("ROOT_PATH", OOMFileManager.INSTANCE.getRootDir().getAbsolutePath());
            intent.putExtra("RESULT_RECEIVER", analysisReceiver);
            SizeUnit.BYTE r92 = SizeUnit.BYTE.INSTANCE;
            SystemInfo systemInfo = SystemInfo.INSTANCE;
            intent.putExtra("JAVA_MAX_MEM", String.valueOf(r92.toMB(systemInfo.getJavaHeap().getMax())));
            intent.putExtra("JAVA_USED_MEM", String.valueOf(r92.toMB(systemInfo.getJavaHeap().getTotal() - systemInfo.getJavaHeap().getFree())));
            SizeUnit.C29563KB c29563kb = SizeUnit.C29563KB.INSTANCE;
            intent.putExtra("DEVICE_MAX_MEM", String.valueOf(c29563kb.toMB(systemInfo.getMemInfo().getTotalInKb())));
            intent.putExtra("DEVICE_AVA_MEM", String.valueOf(c29563kb.toMB(systemInfo.getMemInfo().getAvailableInKb())));
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
            intent.putExtra("FD", String.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            long pss = Debug.getPss();
            MonitorLog.m117051i(HeapAnalysisService.TAG, "startAnalysisService get Pss:" + pss);
            intent.putExtra("PSS", String.valueOf(c29563kb.toMB(pss)) + "mb");
            intent.putExtra("VSS", String.valueOf(c29563kb.toMB(systemInfo.getProcStatus().getVssInKb())) + "mb");
            intent.putExtra("RSS", String.valueOf(c29563kb.toMB(systemInfo.getProcStatus().getRssInKb())) + "mb");
            intent.putExtra("THREAD", String.valueOf(systemInfo.getProcStatus().getThread()));
            intent.putExtra("MANUFACTURE", Build.MANUFACTURER.toString());
            intent.putExtra("SDK", String.valueOf(Build.VERSION.SDK_INT));
            intent.putExtra("MODEL", Build.MODEL.toString());
            intent.putExtra("TIME", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            if (extraData.getReason() != null) {
                intent.putExtra("REASON", extraData.getReason());
            }
            if (extraData.getCurrentPage() != null) {
                intent.putExtra("CURRENT_PAGE", extraData.getCurrentPage());
            }
            if (extraData.getUsageSeconds() != null) {
                intent.putExtra("USAGE_TIME", extraData.getUsageSeconds());
            }
            if (!Monitor_ApplicationKt.isForeground(context)) {
                mForegroundPendingRunnables.add(new Runnable() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapAnalysisService$Companion$startAnalysisService$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            context.startService(intent);
                        } catch (Throwable th2) {
                            MonitorLog.m117051i("OOMMonitor_HeapAnalysisService", "startService failed, exception is " + th2.getMessage());
                        }
                    }
                });
                MonitorLog.m117051i(HeapAnalysisService.TAG, "startService failed, context is not foreground");
                return;
            }
            try {
                MonitorLog.m117051i(HeapAnalysisService.TAG, "startService result is" + context.startService(intent));
            } catch (Throwable th2) {
                MonitorLog.m117051i(HeapAnalysisService.TAG, "startService failed, exception is " + th2.getMessage());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ObjectCounter {
        private int allCnt;
        private int leakCnt;

        public final int getAllCnt() {
            return this.allCnt;
        }

        public final int getLeakCnt() {
            return this.leakCnt;
        }

        public final void setAllCnt(int i11) {
            this.allCnt = i11;
        }

        public final void setLeakCnt(int i11) {
            this.leakCnt = i11;
        }
    }

    public HeapAnalysisService() {
        super("HeapAnalysisService");
        this.mLeakModel = new HeapReport();
        this.mLeakingObjectIds = new LinkedHashSet();
        this.mLeakReasonTable = new LinkedHashMap();
    }

    private final void buildIndex(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        MonitorLog.m117051i(TAG, "start analyze");
        SharkLog.INSTANCE.setLogger(new SharkLog.Logger() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapAnalysisService.buildIndex.1
            @Override // com.networkbench.agent.impl.kshark.SharkLog.Logger
            /* renamed from: d */
            public void mo118655d(@NotNull String message) {
                C35645f0.m144276p(message, "message");
                System.out.println((Object) message);
            }

            @Override // com.networkbench.agent.impl.kshark.SharkLog.Logger
            /* renamed from: d */
            public void mo118656d(@NotNull Throwable throwable, @NotNull String message) {
                C35645f0.m144276p(throwable, "throwable");
                C35645f0.m144276p(message, "message");
                System.out.println((Object) message);
                throwable.printStackTrace();
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mHeapGraph = HprofHeapGraph.Companion.openHeapGraph(new File(str), (ProguardMapping) null, C35424v1.m143446u(HprofRecordTag.ROOT_JNI_GLOBAL, HprofRecordTag.ROOT_JNI_LOCAL, HprofRecordTag.ROOT_NATIVE_STACK, HprofRecordTag.ROOT_STICKY_CLASS, HprofRecordTag.ROOT_THREAD_BLOCK, HprofRecordTag.ROOT_THREAD_OBJECT));
        MonitorLog.m117051i(TAG, "build index cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private final void buildJson(Intent intent) {
        HeapReport heapReport = this.mLeakModel;
        HeapReport.RunningInfo runningInfo = new HeapReport.RunningInfo();
        runningInfo.jvmMax = intent != null ? intent.getStringExtra("JAVA_MAX_MEM") : null;
        runningInfo.jvmUsed = intent != null ? intent.getStringExtra("JAVA_USED_MEM") : null;
        runningInfo.threadCount = intent != null ? intent.getStringExtra("THREAD") : null;
        runningInfo.fdCount = intent != null ? intent.getStringExtra("FD") : null;
        runningInfo.vss = intent != null ? intent.getStringExtra("VSS") : null;
        runningInfo.pss = intent != null ? intent.getStringExtra("PSS") : null;
        runningInfo.rss = intent != null ? intent.getStringExtra("RSS") : null;
        runningInfo.sdkInt = intent != null ? intent.getStringExtra("SDK") : null;
        runningInfo.manufacture = intent != null ? intent.getStringExtra("MANUFACTURE") : null;
        runningInfo.buildModel = intent != null ? intent.getStringExtra("MODEL") : null;
        runningInfo.usageSeconds = intent != null ? intent.getStringExtra("USAGE_TIME") : null;
        runningInfo.currentPage = intent != null ? intent.getStringExtra("CURRENT_PAGE") : null;
        runningInfo.nowTime = intent != null ? intent.getStringExtra("TIME") : null;
        runningInfo.deviceMemTotal = intent != null ? intent.getStringExtra("DEVICE_MAX_MEM") : null;
        runningInfo.deviceMemAvaliable = intent != null ? intent.getStringExtra("DEVICE_AVA_MEM") : null;
        runningInfo.dumpReason = intent != null ? intent.getStringExtra("REASON") : null;
        MonitorLog.m117051i(TAG, "handle Intent, fdCount:" + runningInfo.fdCount + " pss:" + runningInfo.pss + " rss:" + runningInfo.rss + " vss:" + runningInfo.vss + C34207e.f129636e + "threadCount:" + runningInfo.threadCount);
        OOMFileManager.createDumpFile(OOMFileManager.getFdDumpDir()).delete();
        OOMFileManager.createDumpFile(OOMFileManager.getThreadDumpDir()).delete();
        C35487h2 c35487h2 = C35487h2.f133515a;
        heapReport.runningInfo = runningInfo;
    }

    private final String convertObjectIdToHex(long j11) {
        return "0x" + Long.toHexString(j11);
    }

    private final void fillJsonFile(String str) {
        String json = new Gson().toJson(this.mLeakModel);
        if (str != null) {
            try {
                File file = new File(str);
                C35645f0.m144275o(json, "json");
                C35505l.m143832K(file, json, null, 2, null);
            } catch (IOException e11) {
                e11.printStackTrace();
                MonitorLog.m117052i(OOM_ANALYSIS_TAG, "JSON write exception: " + json, true);
                return;
            }
        }
        MonitorLog.m117051i(OOM_ANALYSIS_TAG, "JSON write success: " + json);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void filterLeakingObjects() {
        long j11;
        HeapObject.HeapClass heapClass;
        HeapObject.HeapClass heapClass2;
        HeapObject.HeapClass heapClass3;
        HeapObject.HeapClass heapClass4;
        Pair pair;
        HeapObject.HeapClass heapClass5;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "filterLeakingObjects " + Thread.currentThread();
        String str3 = TAG;
        MonitorLog.m117051i(TAG, str2);
        HeapGraph heapGraph = this.mHeapGraph;
        String str4 = "mHeapGraph";
        if (heapGraph == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName = heapGraph.findClassByName(ACTIVITY_CLASS_NAME);
        HeapGraph heapGraph2 = this.mHeapGraph;
        if (heapGraph2 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName2 = heapGraph2.findClassByName(ANDROIDX_FRAGMENT_CLASS_NAME);
        if (heapClassFindClassByName2 == null) {
            HeapGraph heapGraph3 = this.mHeapGraph;
            if (heapGraph3 == null) {
                C35645f0.m144260S("mHeapGraph");
            }
            heapClassFindClassByName2 = heapGraph3.findClassByName(NATIVE_FRAGMENT_CLASS_NAME);
        }
        if (heapClassFindClassByName2 == null) {
            HeapGraph heapGraph4 = this.mHeapGraph;
            if (heapGraph4 == null) {
                C35645f0.m144260S("mHeapGraph");
            }
            heapClassFindClassByName2 = heapGraph4.findClassByName(SUPPORT_FRAGMENT_CLASS_NAME);
        }
        HeapGraph heapGraph5 = this.mHeapGraph;
        if (heapGraph5 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName3 = heapGraph5.findClassByName(BITMAP_CLASS_NAME);
        HeapGraph heapGraph6 = this.mHeapGraph;
        if (heapGraph6 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName4 = heapGraph6.findClassByName(NATIVE_ALLOCATION_CLASS_NAME);
        HeapGraph heapGraph7 = this.mHeapGraph;
        if (heapGraph7 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName5 = heapGraph7.findClassByName(NATIVE_ALLOCATION_CLEANER_THUNK_CLASS_NAME);
        HeapGraph heapGraph8 = this.mHeapGraph;
        if (heapGraph8 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapObject.HeapClass heapClassFindClassByName6 = heapGraph8.findClassByName(WINDOW_CLASS_NAME);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HeapGraph heapGraph9 = this.mHeapGraph;
        if (heapGraph9 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        Iterator<HeapObject.HeapInstance> it = heapGraph9.getInstances().iterator();
        while (true) {
            j11 = jCurrentTimeMillis;
            HeapObject.HeapClass heapClass6 = heapClassFindClassByName;
            if (!it.hasNext()) {
                break;
            }
            String str5 = str4;
            HeapObject.HeapInstance next = it.next();
            if (next.isPrimitiveWrapper()) {
                str = str3;
                heapClass = heapClassFindClassByName2;
                heapClass2 = heapClassFindClassByName3;
                heapClass3 = heapClassFindClassByName4;
                heapClass4 = heapClassFindClassByName5;
                heapClass5 = heapClassFindClassByName6;
            } else {
                heapClass = heapClassFindClassByName2;
                heapClass2 = heapClassFindClassByName3;
                long instanceClassId = next.getInstanceClassId();
                heapClass3 = heapClassFindClassByName4;
                if (linkedHashMap.get(Long.valueOf(instanceClassId)) != null) {
                    Object obj = linkedHashMap.get(Long.valueOf(instanceClassId));
                    C35645f0.m144273m(obj);
                    pair = (Pair) obj;
                    heapClass4 = heapClassFindClassByName5;
                    heapClass5 = heapClassFindClassByName6;
                } else {
                    List listM149335I3 = SequencesKt___SequencesKt.m149335I3(next.getInstanceClass().getClassHierarchy());
                    heapClass4 = heapClassFindClassByName5;
                    HeapObject.HeapClass heapClass7 = (HeapObject.HeapClass) C35411r0.m143290b3(listM149335I3, listM149335I3.size() - 2);
                    long objectId = heapClass7 != null ? heapClass7.getObjectId() : 0L;
                    HeapObject.HeapClass heapClass8 = (HeapObject.HeapClass) C35411r0.m143290b3(listM149335I3, listM149335I3.size() - 5);
                    heapClass5 = heapClassFindClassByName6;
                    pair = new Pair(Long.valueOf(objectId), Long.valueOf(heapClass8 != null ? heapClass8.getObjectId() : 0L));
                    linkedHashMap.put(Long.valueOf(instanceClassId), pair);
                    C35487h2 c35487h2 = C35487h2.f133515a;
                }
                long jLongValue = ((Number) pair.component1()).longValue();
                long jLongValue2 = ((Number) pair.component2()).longValue();
                if (heapClass6 == null || heapClass6.getObjectId() != jLongValue2) {
                    boolean z11 = false;
                    if (heapClass != null && heapClass.getObjectId() == jLongValue) {
                        HeapField heapField = next.get(heapClass.getName(), FRAGMENT_MANAGER_FIELD_NAME);
                        if (heapField != null && heapField.getValue().getAsObject() == null) {
                            HeapField heapField2 = next.get(heapClass.getName(), FRAGMENT_MCALLED_FIELD_NAME);
                            if (heapField2 != null) {
                                Boolean asBoolean = heapField2.getValue().getAsBoolean();
                                C35645f0.m144273m(asBoolean);
                                if (asBoolean.booleanValue()) {
                                    z11 = true;
                                }
                            }
                            ObjectCounter objectCounterUpdateClassObjectCounterMap = updateClassObjectCounterMap(linkedHashMap2, instanceClassId, z11);
                            MonitorLog.m117051i(str3, "fragment name:" + next.getInstanceClassName() + " isLeak:" + z11);
                            if (objectCounterUpdateClassObjectCounterMap.getLeakCnt() <= 45 && z11) {
                                this.mLeakingObjectIds.add(Long.valueOf(next.getObjectId()));
                                this.mLeakReasonTable.put(Long.valueOf(next.getObjectId()), "Fragment Leak");
                                MonitorLog.m117051i(OOM_ANALYSIS_TAG, next.getInstanceClassName() + " objectId:" + next.getObjectId() + " recordSize:" + next.getRecordSize());
                            }
                        }
                    } else if (heapClass2 == null || heapClass2.getObjectId() != jLongValue) {
                        str = str3;
                        if ((heapClass3 != null && heapClass3.getObjectId() == jLongValue) || ((heapClass4 != null && heapClass4.getObjectId() == jLongValue) || (heapClass5 != null && heapClass5.getObjectId() == jLongValue))) {
                            updateClassObjectCounterMap(linkedHashMap2, instanceClassId, false);
                        }
                    } else {
                        HeapField heapField3 = next.get(BITMAP_CLASS_NAME, "mWidth");
                        HeapField heapField4 = next.get(BITMAP_CLASS_NAME, "mHeight");
                        C35645f0.m144273m(heapField3);
                        Integer asInt = heapField3.getValue().getAsInt();
                        C35645f0.m144273m(asInt);
                        int iIntValue = asInt.intValue();
                        C35645f0.m144273m(heapField4);
                        Integer asInt2 = heapField4.getValue().getAsInt();
                        C35645f0.m144273m(asInt2);
                        int iIntValue2 = asInt2.intValue();
                        int i11 = iIntValue * iIntValue2;
                        if (i11 >= DEFAULT_BIG_BITMAP) {
                            ObjectCounter objectCounterUpdateClassObjectCounterMap2 = updateClassObjectCounterMap(linkedHashMap2, instanceClassId, true);
                            MonitorLog.m117049e(str3, "suspect leak! bitmap name: " + next.getInstanceClassName() + " width: " + iIntValue + " height:" + iIntValue2);
                            if (objectCounterUpdateClassObjectCounterMap2.getLeakCnt() <= 45) {
                                this.mLeakingObjectIds.add(Long.valueOf(next.getObjectId()));
                                Map<Long, String> map = this.mLeakReasonTable;
                                Long lValueOf = Long.valueOf(next.getObjectId());
                                StringBuilder sb2 = new StringBuilder();
                                str = str3;
                                sb2.append("Bitmap Size Over Threshold, ");
                                sb2.append(iIntValue);
                                sb2.append('x');
                                sb2.append(iIntValue2);
                                map.put(lValueOf, sb2.toString());
                                MonitorLog.m117051i(OOM_ANALYSIS_TAG, next.getInstanceClassName() + " objectId:" + next.getObjectId() + " recordSize:" + next.getRecordSize());
                                HeapReport.LeakObject leakObject = new HeapReport.LeakObject();
                                leakObject.className = next.getInstanceClassName();
                                leakObject.size = String.valueOf(i11);
                                leakObject.extDetail = iIntValue + " x " + iIntValue2;
                                leakObject.objectId = convertObjectIdToHex(next.getObjectId() & 4294967295L);
                                C35487h2 c35487h22 = C35487h2.f133515a;
                                this.mLeakModel.leakObjects.add(leakObject);
                            }
                        }
                    }
                } else {
                    HeapField heapField5 = next.get(ACTIVITY_CLASS_NAME, DESTROYED_FIELD_NAME);
                    C35645f0.m144273m(heapField5);
                    HeapField heapField6 = next.get(ACTIVITY_CLASS_NAME, FINISHED_FIELD_NAME);
                    C35645f0.m144273m(heapField6);
                    Boolean asBoolean2 = heapField5.getValue().getAsBoolean();
                    C35645f0.m144273m(asBoolean2);
                    if (!asBoolean2.booleanValue()) {
                        Boolean asBoolean3 = heapField6.getValue().getAsBoolean();
                        C35645f0.m144273m(asBoolean3);
                        if (asBoolean3.booleanValue()) {
                            ObjectCounter objectCounterUpdateClassObjectCounterMap3 = updateClassObjectCounterMap(linkedHashMap2, instanceClassId, true);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("activity name : ");
                            sb3.append(next.getInstanceClassName());
                            sb3.append(" mDestroyed:");
                            sb3.append(heapField5.getValue().getAsBoolean());
                            sb3.append(" mFinished:");
                            sb3.append(heapField6.getValue().getAsBoolean());
                            sb3.append(" objectId:");
                            sb3.append(next.getObjectId() & 4294967295L);
                            sb3.append(" objectId tt:");
                            sb3.append(next.getObjectId());
                            sb3.append(" recordSize:");
                            sb3.append(next.getRecordSize());
                            sb3.append(" objectIdOO:");
                            String string = Long.toString(next.getObjectId(), C36661c.m149711a(16));
                            C35645f0.m144275o(string, "java.lang.Long.toString(this, checkRadix(radix))");
                            sb3.append(string);
                            MonitorLog.m117051i(str3, sb3.toString());
                            if (objectCounterUpdateClassObjectCounterMap3.getLeakCnt() <= 45) {
                                this.mLeakingObjectIds.add(Long.valueOf(next.getObjectId()));
                                this.mLeakReasonTable.put(Long.valueOf(next.getObjectId()), "Activity Leak");
                                MonitorLog.m117051i(OOM_ANALYSIS_TAG, next.getInstanceClassName() + " objectId:" + next.getObjectId());
                            }
                        }
                    }
                }
                str = str3;
            }
            heapClassFindClassByName2 = heapClass;
            jCurrentTimeMillis = j11;
            heapClassFindClassByName = heapClass6;
            str4 = str5;
            heapClassFindClassByName3 = heapClass2;
            heapClassFindClassByName4 = heapClass3;
            heapClassFindClassByName6 = heapClass5;
            heapClassFindClassByName5 = heapClass4;
            str3 = str;
        }
        String str6 = str4;
        for (Map.Entry<Long, ObjectCounter> entry : linkedHashMap2.entrySet()) {
            long jLongValue3 = entry.getKey().longValue();
            ObjectCounter value = entry.getValue();
            HeapReport.ClassInfo classInfo = new HeapReport.ClassInfo();
            HeapGraph heapGraph10 = this.mHeapGraph;
            if (heapGraph10 == null) {
                C35645f0.m144260S(str6);
            }
            HeapObject.HeapClass asClass = heapGraph10.findObjectById(jLongValue3).getAsClass();
            classInfo.className = asClass != null ? asClass.getName() : null;
            classInfo.instanceCount = String.valueOf(value.getAllCnt());
            MonitorLog.m117051i(OOM_ANALYSIS_TAG, "leakClass.className: " + classInfo.className + " leakClass.objectCount: " + classInfo.instanceCount);
            C35487h2 c35487h23 = C35487h2.f133515a;
            this.mLeakModel.classInfos.add(classInfo);
        }
        HeapGraph heapGraph11 = this.mHeapGraph;
        if (heapGraph11 == null) {
            C35645f0.m144260S(str6);
        }
        for (HeapObject.HeapPrimitiveArray heapPrimitiveArray : heapGraph11.getPrimitiveArrays()) {
            int recordSize = heapPrimitiveArray.getRecordSize();
            if (recordSize >= 262144) {
                String arrayClassName = heapPrimitiveArray.getArrayClassName();
                MonitorLog.m117049e(OOM_ANALYSIS_TAG, "suspect leak! primitive arrayName:" + arrayClassName + " size:" + recordSize + " typeName:" + heapPrimitiveArray.getPrimitiveType().toString() + ", objectId:" + (heapPrimitiveArray.getObjectId() & 4294967295L) + ", hexObjectId:" + convertObjectIdToHex(heapPrimitiveArray.getObjectId() & 4294967295L) + " recordSize:" + recordSize + ", toString:" + heapPrimitiveArray.toString());
                this.mLeakingObjectIds.add(Long.valueOf(heapPrimitiveArray.getObjectId()));
                Map<Long, String> map2 = this.mLeakReasonTable;
                Long lValueOf2 = Long.valueOf(heapPrimitiveArray.getObjectId());
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Primitive Array Size Over Threshold, ");
                sb4.append(recordSize);
                map2.put(lValueOf2, sb4.toString());
                HeapReport.LeakObject leakObject2 = new HeapReport.LeakObject();
                leakObject2.className = arrayClassName;
                leakObject2.size = String.valueOf(recordSize);
                leakObject2.objectId = convertObjectIdToHex(heapPrimitiveArray.getObjectId() & 4294967295L);
                C35487h2 c35487h24 = C35487h2.f133515a;
                this.mLeakModel.leakObjects.add(leakObject2);
            }
        }
        HeapGraph heapGraph12 = this.mHeapGraph;
        if (heapGraph12 == null) {
            C35645f0.m144260S(str6);
        }
        for (HeapObject.HeapObjectArray heapObjectArray : heapGraph12.getObjectArrays()) {
            int recordSize2 = heapObjectArray.getRecordSize();
            if (recordSize2 >= 262144) {
                String arrayClassName2 = heapObjectArray.getArrayClassName();
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "object arrayName:" + arrayClassName2 + " objectId:" + heapObjectArray.getObjectId() + " recordSize:" + recordSize2);
                this.mLeakingObjectIds.add(Long.valueOf(heapObjectArray.getObjectId()));
                HeapReport.LeakObject leakObject3 = new HeapReport.LeakObject();
                leakObject3.className = arrayClassName2;
                leakObject3.size = String.valueOf(recordSize2);
                leakObject3.objectId = convertObjectIdToHex(heapObjectArray.getObjectId() & 4294967295L);
                C35487h2 c35487h25 = C35487h2.f133515a;
                this.mLeakModel.leakObjects.add(leakObject3);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HeapReport.RunningInfo runningInfo = this.mLeakModel.runningInfo;
        if (runningInfo != null) {
            runningInfo.filterInstanceTime = String.valueOf((jCurrentTimeMillis2 - j11) / 1000);
        }
        MonitorLog.m117051i(OOM_ANALYSIS_TAG, "filterLeakingObjects time:" + (((jCurrentTimeMillis2 - j11) * 1.0f) / 1000));
    }

    private final void findPathsToGcRoot() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HeapAnalyzer heapAnalyzer = new HeapAnalyzer(new OnAnalysisProgressListener() { // from class: com.networkbench.agent.impl.oom.javaoom.monitor.analysis.HeapAnalysisService$findPathsToGcRoot$heapAnalyzer$1
            @Override // com.networkbench.agent.impl.kshark.OnAnalysisProgressListener
            public final void onAnalysisProgress(@NotNull OnAnalysisProgressListener.Step step) {
                C35645f0.m144276p(step, "step");
                MonitorLog.m117051i("OOMMonitor_HeapAnalysisService", "step:" + step.name() + ", leaking obj size:" + this.this$0.mLeakingObjectIds.size());
            }
        });
        HeapGraph heapGraph = this.mHeapGraph;
        if (heapGraph == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        HeapAnalyzer.LeaksAndUnreachableObjects leaksAndUnreachableObjectsFindLeaks = heapAnalyzer.findLeaks(new HeapAnalyzer.FindLeakInput(heapGraph, AndroidReferenceMatchers.Companion.getAppDefaults(), true, new ArrayList()), this.mLeakingObjectIds);
        List<ApplicationLeak> listComponent1 = leaksAndUnreachableObjectsFindLeaks.component1();
        List<LibraryLeak> listComponent2 = leaksAndUnreachableObjectsFindLeaks.component2();
        leaksAndUnreachableObjectsFindLeaks.component3();
        HeapGraph heapGraph2 = this.mHeapGraph;
        if (heapGraph2 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        Map<Long, Integer> mapMapNativeSizes = new AndroidNativeSizeMapper(heapGraph2).mapNativeSizes();
        HeapGraph heapGraph3 = this.mHeapGraph;
        if (heapGraph3 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        ShallowSizeCalculator shallowSizeCalculator = new ShallowSizeCalculator(heapGraph3);
        AndroidMetadataExtractor androidMetadataExtractor = AndroidMetadataExtractor.INSTANCE;
        HeapGraph heapGraph4 = this.mHeapGraph;
        if (heapGraph4 == null) {
            C35645f0.m144260S("mHeapGraph");
        }
        Map<String, String> mapExtractMetadata = androidMetadataExtractor.extractMetadata(heapGraph4);
        if (mapExtractMetadata != null) {
            for (Map.Entry<String, String> entry : mapExtractMetadata.entrySet()) {
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "OOMMmetadata " + entry.getKey() + " == " + entry.getValue());
            }
            String str2 = mapExtractMetadata.get("Heap total bytes");
            Integer numValueOf = str2 != null ? Integer.valueOf(Integer.parseInt(str2) + calcAllNativeSize(mapMapNativeSizes)) : null;
            MonitorLog.m117051i(OOM_ANALYSIS_TAG, "totalNativeCount:" + calcAllNativeSize(mapMapNativeSizes) + ", heapMetaData:" + mapExtractMetadata.get("Heap total bytes"));
            HeapReport.RunningInfo runningInfo = this.mLeakModel.runningInfo;
            C35645f0.m144273m(runningInfo);
            runningInfo.heapMetaData = String.valueOf(numValueOf);
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
        MonitorLog.m117051i(OOM_ANALYSIS_TAG, "---------------------------Application Leak---------------------------------------");
        MonitorLog.m117051i(OOM_ANALYSIS_TAG, "ApplicationLeak size:" + listComponent1.size());
        Iterator<ApplicationLeak> it = listComponent1.iterator();
        while (true) {
            String str3 = ", referenceGenericName:";
            String str4 = ", referenceDisplayName:";
            long j11 = jCurrentTimeMillis;
            Iterator<ApplicationLeak> it2 = it;
            List<LibraryLeak> list = listComponent2;
            String str5 = "[";
            if (!it.hasNext()) {
                Map<Long, Integer> map = mapMapNativeSizes;
                String str6 = ", referenceType:";
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "=======================================================================");
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "----------------------------Library Leak--------------------------------------");
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "LibraryLeak size:" + list.size());
                Iterator<LibraryLeak> it3 = list.iterator();
                if (it3.hasNext()) {
                    LibraryLeak next = it3.next();
                    MonitorLog.m117051i(OOM_ANALYSIS_TAG, "description:" + next.getDescription() + ", shortDescription:" + next.getShortDescription() + ", pattern:" + next.getPattern().toString());
                    LeakTrace leakTrace = next.getLeakTraces().get(0);
                    LeakTrace.GcRootType gcRootTypeComponent1 = leakTrace.component1();
                    List<LeakTraceReference> listComponent22 = leakTrace.component2();
                    LeakTraceObject leakTraceObjectComponent3 = leakTrace.component3();
                    String description = gcRootTypeComponent1.getDescription();
                    ShallowSizeCalculator shallowSizeCalculator2 = shallowSizeCalculator;
                    Object[] array = leakTraceObjectComponent3.getLabels().toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    leakTraceObjectComponent3.setLeakingStatusReason(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(leakTraceObjectComponent3.getObjectId()))));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("GC Root:");
                    sb2.append(description);
                    sb2.append(", leakClazz:");
                    sb2.append(leakTraceObjectComponent3.getClassName());
                    sb2.append(", labels:");
                    String string = Arrays.toString((String[]) array);
                    C35645f0.m144275o(string, "java.util.Arrays.toString(this)");
                    sb2.append(string);
                    sb2.append(", leaking reason:");
                    sb2.append(leakTraceObjectComponent3.getLeakingStatusReason());
                    sb2.append(", leaking obj:");
                    sb2.append(leakTraceObjectComponent3.getObjectId() & 4294967295L);
                    MonitorLog.m117051i(OOM_ANALYSIS_TAG, sb2.toString());
                    HeapReport.GCPath gCPath = new HeapReport.GCPath();
                    gCPath.instanceCount = Integer.valueOf(next.getLeakTraces().size());
                    gCPath.leakReason = leakTraceObjectComponent3.getLeakingStatusReason();
                    gCPath.leakObjectId = convertObjectIdToHex(leakTraceObjectComponent3.getObjectId() & 4294967295L);
                    gCPath.signature = next.getSignature();
                    gCPath.gcRoot = description;
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    this.mLeakModel.gcPaths.add(gCPath);
                    Iterator<LeakTraceReference> it4 = listComponent22.iterator();
                    while (it4.hasNext()) {
                        LeakTraceReference next2 = it4.next();
                        String className = next2.getOriginObject().getClassName();
                        String referenceName = next2.getReferenceName();
                        String referenceDisplayName = next2.getReferenceDisplayName();
                        String referenceGenericName = next2.getReferenceGenericName();
                        String string2 = next2.getReferenceType().toString();
                        String owningClassName = next2.getOwningClassName();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("clazz:");
                        sb3.append(className);
                        sb3.append(", referenceName:");
                        sb3.append(referenceName);
                        sb3.append(", referenceDisplayName:");
                        sb3.append(referenceDisplayName);
                        Iterator<LeakTraceReference> it5 = it4;
                        sb3.append(", referenceGenericName:");
                        sb3.append(referenceGenericName);
                        String str7 = str6;
                        sb3.append(str7);
                        sb3.append(string2);
                        sb3.append(", declaredClassName:");
                        sb3.append(owningClassName);
                        MonitorLog.m117051i(OOM_ANALYSIS_TAG, sb3.toString());
                        HeapReport.GCPath.PathItem pathItem = new HeapReport.GCPath.PathItem();
                        pathItem.reference = C36670g0.m149884J2(referenceDisplayName, str5, false, 2, null) ? className : className + '.' + referenceDisplayName;
                        pathItem.referenceType = string2;
                        pathItem.declaredClass = owningClassName;
                        Integer retainedObjectCount = next2.getOriginObject().getRetainedObjectCount();
                        pathItem.retainedObjectCount = retainedObjectCount != null ? retainedObjectCount.intValue() : 0;
                        Integer retainedHeapByteSize = next2.getOriginObject().getRetainedHeapByteSize();
                        pathItem.retainedHeapByteSize = retainedHeapByteSize != null ? retainedHeapByteSize.intValue() : 0;
                        pathItem.referenceId = convertObjectIdToHex(next2.getOriginObject().getObjectId() & 4294967295L);
                        pathItem.shallowSize = calcuShallowSize(next2.getOriginObject().getObjectId(), map, shallowSizeCalculator2);
                        C35487h2 c35487h23 = C35487h2.f133515a;
                        gCPath.path.add(pathItem);
                        str6 = str7;
                        it4 = it5;
                    }
                    for (LeakTrace leakTrace2 : next.getLeakTraces()) {
                        List<HeapReport.GCPath.PathItem> list2 = gCPath.selfTracePath;
                        HeapReport.GCPath.PathItem pathItem2 = new HeapReport.GCPath.PathItem();
                        pathItem2.reference = leakTrace2.getLeakingObject().getClassName();
                        pathItem2.referenceType = leakTrace2.getLeakingObject().getTypeName();
                        Integer retainedObjectCount2 = leakTrace2.getLeakingObject().getRetainedObjectCount();
                        pathItem2.retainedObjectCount = retainedObjectCount2 != null ? retainedObjectCount2.intValue() : 0;
                        Integer retainedHeapByteSize2 = leakTrace2.getLeakingObject().getRetainedHeapByteSize();
                        pathItem2.retainedHeapByteSize = retainedHeapByteSize2 != null ? retainedHeapByteSize2.intValue() : 0;
                        pathItem2.referenceId = convertObjectIdToHex(leakTrace2.getLeakingObject().getObjectId() & 4294967295L);
                        pathItem2.shallowSize = calcuShallowSize(leakTrace2.getLeakingObject().getObjectId(), map, shallowSizeCalculator2);
                        C35487h2 c35487h24 = C35487h2.f133515a;
                        list2.add(pathItem2);
                    }
                    C35487h2 c35487h25 = C35487h2.f133515a;
                    str = "=======================================================================";
                } else {
                    str = "=======================================================================";
                }
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, str);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                HeapReport.RunningInfo runningInfo2 = this.mLeakModel.runningInfo;
                C35645f0.m144273m(runningInfo2);
                float f11 = (jCurrentTimeMillis2 - j11) / 1000;
                runningInfo2.findGCPathTime = String.valueOf(f11);
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, "findPathsToGcRoot cost time: " + f11);
                return;
            }
            ApplicationLeak next3 = it2.next();
            MonitorLog.m117051i(OOM_ANALYSIS_TAG, "shortDescription:" + next3.getShortDescription() + ", signature:" + next3.getSignature() + " same leak size:" + next3.getLeakTraces().size() + " totalRetainedHeapByteSize:" + next3.getTotalRetainedHeapByteSize() + " totalRetainedCount:" + next3.getTotalRetainedObjectCount());
            LeakTrace leakTrace3 = next3.getLeakTraces().get(0);
            LeakTrace.GcRootType gcRootTypeComponent12 = leakTrace3.component1();
            List<LeakTraceReference> listComponent23 = leakTrace3.component2();
            LeakTraceObject leakTraceObjectComponent32 = leakTrace3.component3();
            Map<Long, Integer> map2 = mapMapNativeSizes;
            String description2 = gcRootTypeComponent12.getDescription();
            ShallowSizeCalculator shallowSizeCalculator3 = shallowSizeCalculator;
            Object[] array2 = leakTraceObjectComponent32.getLabels().toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            leakTraceObjectComponent32.setLeakingStatusReason(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(leakTraceObjectComponent32.getObjectId()))));
            StringBuilder sb4 = new StringBuilder();
            sb4.append("GC Root:");
            sb4.append(description2);
            sb4.append(", leakObjClazz:");
            sb4.append(leakTraceObjectComponent32.getClassName());
            sb4.append(", leakObjType:");
            sb4.append(leakTraceObjectComponent32.getTypeName());
            sb4.append(", labels:");
            String string3 = Arrays.toString((String[]) array2);
            C35645f0.m144275o(string3, "java.util.Arrays.toString(this)");
            sb4.append(string3);
            sb4.append(", retainedHeapByteSize:");
            sb4.append(leakTraceObjectComponent32.getRetainedHeapByteSize());
            sb4.append(", retainedObjectCount:");
            sb4.append(leakTraceObjectComponent32.getRetainedObjectCount());
            sb4.append(", leaking reason:");
            sb4.append(leakTraceObjectComponent32.getLeakingStatusReason());
            sb4.append(", leaking obj:");
            sb4.append(leakTraceObjectComponent32.getObjectId() & 4294967295L);
            MonitorLog.m117051i(OOM_ANALYSIS_TAG, sb4.toString());
            HeapReport.GCPath gCPath2 = new HeapReport.GCPath();
            gCPath2.instanceCount = Integer.valueOf(next3.getLeakTraces().size());
            gCPath2.leakReason = leakTraceObjectComponent32.getLeakingStatusReason();
            gCPath2.leakObjectId = convertObjectIdToHex(leakTraceObjectComponent32.getObjectId() & 4294967295L);
            gCPath2.gcRoot = description2;
            gCPath2.signature = next3.getSignature();
            C35487h2 c35487h26 = C35487h2.f133515a;
            this.mLeakModel.gcPaths.add(gCPath2);
            Iterator<LeakTraceReference> it6 = listComponent23.iterator();
            while (it6.hasNext()) {
                LeakTraceReference next4 = it6.next();
                String referenceName2 = next4.getReferenceName();
                String className2 = next4.getOriginObject().getClassName();
                String referenceDisplayName2 = next4.getReferenceDisplayName();
                String referenceGenericName2 = next4.getReferenceGenericName();
                String string4 = next4.getReferenceType().toString();
                String owningClassName2 = next4.getOwningClassName();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("clazz:");
                sb5.append(className2);
                sb5.append(", referenceName:");
                sb5.append(referenceName2);
                sb5.append(str4);
                sb5.append(referenceDisplayName2);
                sb5.append(str3);
                sb5.append(referenceGenericName2);
                sb5.append(", referenceType:");
                sb5.append(string4);
                sb5.append(", reference.originObject.retainedSize:");
                sb5.append(next4.getOriginObject().getRetainedHeapByteSize());
                sb5.append(", reference.originObject.ObjectCount:");
                sb5.append(next4.getOriginObject().getRetainedObjectCount());
                sb5.append(", shallowSize:");
                Iterator<LeakTraceReference> it7 = it6;
                Map<Long, Integer> map3 = map2;
                ShallowSizeCalculator shallowSizeCalculator4 = shallowSizeCalculator3;
                sb5.append(calcuShallowSize(next4.getOriginObject().getObjectId(), map3, shallowSizeCalculator4));
                sb5.append(", declaredClassName:");
                sb5.append(owningClassName2);
                MonitorLog.m117051i(OOM_ANALYSIS_TAG, sb5.toString());
                HeapReport.GCPath.PathItem pathItem3 = new HeapReport.GCPath.PathItem();
                String str8 = str4;
                String str9 = str5;
                String str10 = str3;
                if (!C36670g0.m149884J2(referenceDisplayName2, str9, false, 2, null)) {
                    className2 = className2 + '.' + referenceDisplayName2;
                }
                pathItem3.reference = className2;
                pathItem3.referenceType = string4;
                pathItem3.declaredClass = owningClassName2;
                Integer retainedObjectCount3 = next4.getOriginObject().getRetainedObjectCount();
                pathItem3.retainedObjectCount = retainedObjectCount3 != null ? retainedObjectCount3.intValue() : 0;
                Integer retainedHeapByteSize3 = next4.getOriginObject().getRetainedHeapByteSize();
                pathItem3.retainedHeapByteSize = retainedHeapByteSize3 != null ? retainedHeapByteSize3.intValue() : 0;
                pathItem3.referenceId = convertObjectIdToHex(next4.getOriginObject().getObjectId() & 4294967295L);
                pathItem3.shallowSize = calcuShallowSize(next4.getOriginObject().getObjectId(), map3, shallowSizeCalculator4);
                C35487h2 c35487h27 = C35487h2.f133515a;
                gCPath2.path.add(pathItem3);
                shallowSizeCalculator3 = shallowSizeCalculator4;
                str3 = str10;
                it6 = it7;
                str4 = str8;
                str5 = str9;
                map2 = map3;
            }
            Map<Long, Integer> map4 = map2;
            shallowSizeCalculator = shallowSizeCalculator3;
            for (LeakTrace leakTrace4 : next3.getLeakTraces()) {
                List<HeapReport.GCPath.PathItem> list3 = gCPath2.selfTracePath;
                HeapReport.GCPath.PathItem pathItem4 = new HeapReport.GCPath.PathItem();
                pathItem4.reference = leakTrace4.getLeakingObject().getClassName();
                pathItem4.referenceType = leakTrace4.getLeakingObject().getTypeName();
                Integer retainedObjectCount4 = leakTrace4.getLeakingObject().getRetainedObjectCount();
                pathItem4.retainedObjectCount = retainedObjectCount4 != null ? retainedObjectCount4.intValue() : 0;
                Integer retainedHeapByteSize4 = leakTrace4.getLeakingObject().getRetainedHeapByteSize();
                pathItem4.retainedHeapByteSize = retainedHeapByteSize4 != null ? retainedHeapByteSize4.intValue() : 0;
                pathItem4.referenceId = convertObjectIdToHex(leakTrace4.getLeakingObject().getObjectId() & 4294967295L);
                pathItem4.shallowSize = calcuShallowSize(leakTrace4.getLeakingObject().getObjectId(), map4, shallowSizeCalculator);
                C35487h2 c35487h28 = C35487h2.f133515a;
                list3.add(pathItem4);
            }
            C35487h2 c35487h29 = C35487h2.f133515a;
            mapMapNativeSizes = map4;
            jCurrentTimeMillis = j11;
            it = it2;
            listComponent2 = list;
        }
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        Object objM170506constructorimpl;
        Object objM170506constructorimpl2;
        Object objM170506constructorimpl3;
        MonitorLog.m117051i(TAG, "onHandleIntent happened");
        ResultReceiver resultReceiver = intent != null ? (ResultReceiver) intent.getParcelableExtra("RESULT_RECEIVER") : null;
        String stringExtra = intent != null ? intent.getStringExtra("HPROF_FILE") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("JSON_FILE") : null;
        OOMFileManager.init(intent != null ? intent.getStringExtra("ROOT_PATH") : null);
        try {
            Result.C35324a c35324a = Result.Companion;
            buildIndex(stringExtra);
            objM170506constructorimpl = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(objM170506constructorimpl);
        if (thM170509exceptionOrNullimpl != null) {
            thM170509exceptionOrNullimpl.printStackTrace();
            MonitorLog.m117050e(OOM_ANALYSIS_EXCEPTION_TAG, "build index exception " + thM170509exceptionOrNullimpl.getMessage(), true);
            if (resultReceiver != null) {
                resultReceiver.send(1002, null);
                return;
            }
            return;
        }
        buildJson(intent);
        try {
            Result.C35324a c35324a3 = Result.Companion;
            filterLeakingObjects();
            objM170506constructorimpl2 = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th3) {
            Result.C35324a c35324a4 = Result.Companion;
            objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th3));
        }
        Throwable thM170509exceptionOrNullimpl2 = Result.m170509exceptionOrNullimpl(objM170506constructorimpl2);
        if (thM170509exceptionOrNullimpl2 != null) {
            MonitorLog.m117052i(OOM_ANALYSIS_EXCEPTION_TAG, "find leak objects exception " + thM170509exceptionOrNullimpl2.getMessage(), true);
            if (resultReceiver != null) {
                resultReceiver.send(1002, null);
                return;
            }
            return;
        }
        try {
            Result.C35324a c35324a5 = Result.Companion;
            findPathsToGcRoot();
            objM170506constructorimpl3 = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th4) {
            Result.C35324a c35324a6 = Result.Companion;
            objM170506constructorimpl3 = Result.m170506constructorimpl(C35328a1.m140684a(th4));
        }
        Throwable thM170509exceptionOrNullimpl3 = Result.m170509exceptionOrNullimpl(objM170506constructorimpl3);
        if (thM170509exceptionOrNullimpl3 == null) {
            fillJsonFile(stringExtra2);
            if (resultReceiver != null) {
                resultReceiver.send(1001, null);
            }
            System.exit(0);
            return;
        }
        thM170509exceptionOrNullimpl3.printStackTrace();
        MonitorLog.m117052i(OOM_ANALYSIS_EXCEPTION_TAG, "find gc path exception " + thM170509exceptionOrNullimpl3.getMessage(), true);
        if (resultReceiver != null) {
            resultReceiver.send(1002, null);
        }
    }

    private final int calcAllNativeSize(Map<Long, Integer> map) {
        int iIntValue = 0;
        for (Map.Entry<Long, Integer> entry : map.entrySet()) {
            entry.getKey().longValue();
            iIntValue += entry.getValue().intValue();
        }
        return iIntValue;
    }

    private final int calcuShallowSize(long j11, Map<Long, Integer> map, ShallowSizeCalculator shallowSizeCalculator) {
        int iIntValue;
        Integer num = map.get(Long.valueOf(j11));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iIntValue + shallowSizeCalculator.computeShallowSize(j11);
    }

    private final ObjectCounter updateClassObjectCounterMap(Map<Long, ObjectCounter> map, long j11, boolean z11) {
        ObjectCounter objectCounter = map.get(Long.valueOf(j11));
        if (objectCounter == null) {
            objectCounter = new ObjectCounter();
            map.put(Long.valueOf(j11), objectCounter);
        }
        objectCounter.setAllCnt(objectCounter.getAllCnt() + 1);
        if (z11) {
            objectCounter.setLeakCnt(objectCounter.getLeakCnt() + 1);
        }
        return objectCounter;
    }
}
