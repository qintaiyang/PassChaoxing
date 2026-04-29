package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import java.util.List;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface HeapGraph {
    @Nullable
    HeapObject.HeapClass findClassByName(@NotNull String str);

    @NotNull
    HeapObject findObjectById(long j11) throws IllegalArgumentException;

    @Nullable
    HeapObject findObjectByIdOrNull(long j11);

    @NotNull
    HeapObject findObjectByIndex(int i11) throws IllegalArgumentException;

    int getClassCount();

    @NotNull
    InterfaceC36625m<HeapObject.HeapClass> getClasses();

    @NotNull
    GraphContext getContext();

    @NotNull
    List<GcRoot> getGcRoots();

    int getIdentifierByteSize();

    int getInstanceCount();

    @NotNull
    InterfaceC36625m<HeapObject.HeapInstance> getInstances();

    int getObjectArrayCount();

    @NotNull
    InterfaceC36625m<HeapObject.HeapObjectArray> getObjectArrays();

    int getObjectCount();

    @NotNull
    InterfaceC36625m<HeapObject> getObjects();

    int getPrimitiveArrayCount();

    @NotNull
    InterfaceC36625m<HeapObject.HeapPrimitiveArray> getPrimitiveArrays();

    boolean objectExists(long j11);
}
