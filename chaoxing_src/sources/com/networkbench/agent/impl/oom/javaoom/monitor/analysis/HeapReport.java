package com.networkbench.agent.impl.oom.javaoom.monitor.analysis;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HeapReport {
    public Boolean analysisDone;
    public Integer reAnalysisTimes;
    public RunningInfo runningInfo = new RunningInfo();
    public List<GCPath> gcPaths = new ArrayList();
    public List<ClassInfo> classInfos = new ArrayList();
    public List<LeakObject> leakObjects = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassInfo {
        public String className;
        public String instanceCount;
        public String leakInstanceCount;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class GCPath {
        public String gcRoot;
        public Integer instanceCount;
        public String leakObjectId;
        public String leakReason;
        public List<PathItem> path = new ArrayList();
        public List<PathItem> selfTracePath = new ArrayList();
        public String signature;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class PathItem {
            String declaredClass;
            String reference;
            String referenceId;
            String referenceType;
            int retainedHeapByteSize;
            int retainedObjectCount;
            int shallowSize;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LeakObject {
        public String className;
        public String extDetail;
        public String objectId;
        public String size;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RunningInfo {
        public String analysisReason;
        public String appVersion;
        public String buildModel;
        public String currentPage;
        public String deviceMemAvaliable;
        public String deviceMemTotal;
        public String dumpReason;
        public String fdCount;
        public String filterInstanceTime;
        public String findGCPathTime;
        public String heapMetaData;
        public String jvmMax;
        public String jvmUsed;
        public String koomVersion;
        public String manufacture;
        public String nowTime;
        public String pss;
        public String rss;
        public String sdkInt;
        public String threadCount;
        public String usageSeconds;
        public String vss;
        public List<String> threadList = new ArrayList();
        public List<String> fdList = new ArrayList();
    }
}
