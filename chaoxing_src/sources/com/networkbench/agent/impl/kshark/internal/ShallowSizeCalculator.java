package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapGraph;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HeapValue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ShallowSizeCalculator {
    private final HeapGraph graph;

    public ShallowSizeCalculator(@NotNull HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        this.graph = graph;
    }

    public final int computeShallowSize(long j11) throws IllegalArgumentException {
        HeapValue value;
        HeapObject heapObjectFindObjectById = this.graph.findObjectById(j11);
        Long lValueOf = null;
        if (heapObjectFindObjectById instanceof HeapObject.HeapInstance) {
            HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObjectFindObjectById;
            if (!C35645f0.m144267g(heapInstance.getInstanceClassName(), "java.lang.String")) {
                return heapInstance.getByteSize();
            }
            HeapField heapField = heapInstance.get("java.lang.String", "value");
            if (heapField != null && (value = heapField.getValue()) != null) {
                lValueOf = value.getAsNonNullObjectId();
            }
            return heapInstance.getByteSize() + (lValueOf != null ? computeShallowSize(lValueOf.longValue()) : 0);
        }
        if (!(heapObjectFindObjectById instanceof HeapObject.HeapObjectArray)) {
            if (heapObjectFindObjectById instanceof HeapObject.HeapPrimitiveArray) {
                return ((HeapObject.HeapPrimitiveArray) heapObjectFindObjectById).readByteSize();
            }
            if (heapObjectFindObjectById instanceof HeapObject.HeapClass) {
                return heapObjectFindObjectById.getRecordSize();
            }
            throw new NoWhenBranchMatchedException();
        }
        HeapObject.HeapObjectArray heapObjectArray = (HeapObject.HeapObjectArray) heapObjectFindObjectById;
        if (!PathFinderKt.isSkippablePrimitiveWrapperArray(heapObjectArray)) {
            return heapObjectArray.readByteSize();
        }
        long[] elementIds = heapObjectArray.readRecord().getElementIds();
        int length = elementIds.length * this.graph.getIdentifierByteSize();
        int length2 = elementIds.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            long j12 = elementIds[i11];
            if (j12 != 0) {
                lValueOf = Long.valueOf(j12);
                break;
            }
            i11++;
        }
        if (lValueOf == null) {
            return length;
        }
        int iComputeShallowSize = computeShallowSize(lValueOf.longValue());
        int length3 = elementIds.length;
        int i12 = 0;
        while (i < length3) {
            if (elementIds[i] != 0) {
                i12++;
            }
            i++;
        }
        return length + (iComputeShallowSize * i12);
    }
}
