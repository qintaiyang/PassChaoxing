package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapGraph;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HeapValue;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AndroidNativeSizeMapper {
    private final HeapGraph graph;

    public AndroidNativeSizeMapper(@NotNull HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        this.graph = graph;
    }

    @NotNull
    public final Map<Long, Integer> mapNativeSizes() {
        HeapField heapField;
        HeapValue value;
        Long asLong;
        HeapValue value2;
        HeapValue value3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HeapObject.HeapClass heapClassFindClassByName = this.graph.findClassByName("sun.misc.Cleaner");
        if (heapClassFindClassByName != null) {
            for (HeapObject.HeapInstance heapInstance : heapClassFindClassByName.getDirectInstances()) {
                HeapField heapField2 = heapInstance.get("sun.misc.Cleaner", "thunk");
                Long asNonNullObjectId = null;
                Long asNonNullObjectId2 = (heapField2 == null || (value3 = heapField2.getValue()) == null) ? null : value3.getAsNonNullObjectId();
                HeapField heapField3 = heapInstance.get("java.lang.ref.Reference", "referent");
                if (heapField3 != null && (value2 = heapField3.getValue()) != null) {
                    asNonNullObjectId = value2.getAsNonNullObjectId();
                }
                if (asNonNullObjectId2 != null && asNonNullObjectId != null) {
                    HeapObject asObject = heapField2.getValue().getAsObject();
                    if (asObject instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance2 = (HeapObject.HeapInstance) asObject;
                        if (heapInstance2.instanceOf("libcore.util.NativeAllocationRegistry$CleanerThunk") && (heapField = heapInstance2.get("libcore.util.NativeAllocationRegistry$CleanerThunk", "this$0")) != null && heapField.getValue().isNonNullReference()) {
                            HeapObject asObject2 = heapField.getValue().getAsObject();
                            if (asObject2 instanceof HeapObject.HeapInstance) {
                                HeapObject.HeapInstance heapInstance3 = (HeapObject.HeapInstance) asObject2;
                                if (heapInstance3.instanceOf("libcore.util.NativeAllocationRegistry")) {
                                    Integer num = (Integer) linkedHashMap.get(asNonNullObjectId);
                                    int iLongValue = 0;
                                    int iIntValue = num != null ? num.intValue() : 0;
                                    HeapField heapField4 = heapInstance3.get("libcore.util.NativeAllocationRegistry", "size");
                                    if (heapField4 != null && (value = heapField4.getValue()) != null && (asLong = value.getAsLong()) != null) {
                                        iLongValue = (int) asLong.longValue();
                                    }
                                    linkedHashMap.put(asNonNullObjectId, Integer.valueOf(iIntValue + iLongValue));
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
