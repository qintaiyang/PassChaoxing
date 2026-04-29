package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AndroidMetadataExtractor implements MetadataExtractor {

    @NotNull
    public static final AndroidMetadataExtractor INSTANCE = new AndroidMetadataExtractor();

    private final String readLeakCanaryVersion(HeapGraph heapGraph) {
        HeapField heapField;
        HeapValue value;
        String asJavaString;
        HeapObject.HeapClass heapClassFindClassByName = heapGraph.findClassByName("leakcanary.internal.InternalLeakCanary");
        return (heapClassFindClassByName == null || (heapField = heapClassFindClassByName.get("version")) == null || (value = heapField.getValue()) == null || (asJavaString = value.readAsJavaString()) == null) ? "Unknown" : asJavaString;
    }

    private final String readProcessName(HeapGraph heapGraph) {
        HeapField heapField;
        HeapObject.HeapInstance valueAsInstance;
        String asJavaString;
        HeapField heapField2;
        HeapField heapField3;
        HeapField heapField4;
        HeapObject.HeapClass heapClassFindClassByName = heapGraph.findClassByName("android.app.ActivityThread");
        HeapObject.HeapInstance valueAsInstance2 = null;
        HeapObject.HeapInstance valueAsInstance3 = (heapClassFindClassByName == null || (heapField4 = heapClassFindClassByName.get("sCurrentActivityThread")) == null) ? null : heapField4.getValueAsInstance();
        HeapObject.HeapInstance valueAsInstance4 = (valueAsInstance3 == null || (heapField3 = valueAsInstance3.get("android.app.ActivityThread", "mBoundApplication")) == null) ? null : heapField3.getValueAsInstance();
        if (valueAsInstance4 != null && (heapField2 = valueAsInstance4.get("android.app.ActivityThread$AppBindData", "appInfo")) != null) {
            valueAsInstance2 = heapField2.getValueAsInstance();
        }
        return (valueAsInstance2 == null || (heapField = valueAsInstance2.get("android.content.pm.ApplicationInfo", "processName")) == null || (valueAsInstance = heapField.getValueAsInstance()) == null || (asJavaString = valueAsInstance.readAsJavaString()) == null) ? "Unknown" : asJavaString;
    }

    @Override // com.networkbench.agent.impl.kshark.MetadataExtractor
    @NotNull
    public Map<String, String> extractMetadata(@NotNull HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        AndroidBuildMirror androidBuildMirrorFromHeapGraph = AndroidBuildMirror.Companion.fromHeapGraph(graph);
        return C35391k1.m142631W(C35632j1.m144207a("Build.VERSION.SDK_INT", String.valueOf(androidBuildMirrorFromHeapGraph.getSdkInt())), C35632j1.m144207a("Build.MANUFACTURER", androidBuildMirrorFromHeapGraph.getManufacturer()), C35632j1.m144207a("LeakCanary version", readLeakCanaryVersion(graph)), C35632j1.m144207a("App process name", readProcessName(graph)), C35632j1.m144207a("Heap total bytes", String.valueOf(readHeapTotalBytes(graph))));
    }

    private AndroidMetadataExtractor() {
    }

    private final int readHeapTotalBytes(HeapGraph heapGraph) {
        int byteSize;
        int i11 = 0;
        for (HeapObject heapObject : heapGraph.getObjects()) {
            if (heapObject instanceof HeapObject.HeapInstance) {
                byteSize = ((HeapObject.HeapInstance) heapObject).getByteSize();
            } else if (heapObject instanceof HeapObject.HeapClass) {
                byteSize = heapObject.getRecordSize();
            } else if (heapObject instanceof HeapObject.HeapObjectArray) {
                byteSize = ((HeapObject.HeapObjectArray) heapObject).readByteSize();
            } else if (heapObject instanceof HeapObject.HeapPrimitiveArray) {
                byteSize = ((HeapObject.HeapPrimitiveArray) heapObject).readByteSize();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i11 += byteSize;
        }
        return i11;
    }
}
