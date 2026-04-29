package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.SharkLog;
import com.networkbench.agent.impl.kshark.internal.KeyedWeakReferenceMirror;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class KeyedWeakReferenceFinder implements LeakingObjectFinder {

    @NotNull
    public static final KeyedWeakReferenceFinder INSTANCE = new KeyedWeakReferenceFinder();

    @NotNull
    public final List<KeyedWeakReferenceMirror> findKeyedWeakReferences$shark(@NotNull final HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        return (List) graph.getContext().getOrPut(ObjectInspectors.KEYED_WEAK_REFERENCE.name(), new InterfaceC39199a<List<? extends KeyedWeakReferenceMirror>>() { // from class: com.networkbench.agent.impl.kshark.KeyedWeakReferenceFinder$findKeyedWeakReferences$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends KeyedWeakReferenceMirror> invoke() {
                HeapObject.HeapClass heapClassFindClassByName = graph.findClassByName("leakcanary.KeyedWeakReference");
                final long objectId = heapClassFindClassByName != null ? heapClassFindClassByName.getObjectId() : 0L;
                HeapObject.HeapClass heapClassFindClassByName2 = graph.findClassByName("com.squareup.leakcanary.KeyedWeakReference");
                final long objectId2 = heapClassFindClassByName2 != null ? heapClassFindClassByName2.getObjectId() : 0L;
                final Long lHeapDumpUptimeMillis = KeyedWeakReferenceFinder.INSTANCE.heapDumpUptimeMillis(graph);
                List<? extends KeyedWeakReferenceMirror> listM149335I3 = SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(SequencesKt___SequencesKt.m149360P0(graph.getInstances(), new InterfaceC39210l<HeapObject.HeapInstance, Boolean>() { // from class: com.networkbench.agent.impl.kshark.KeyedWeakReferenceFinder$findKeyedWeakReferences$1$addedToContext$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapInstance heapInstance) {
                        return Boolean.valueOf(invoke2(heapInstance));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final boolean invoke2(@NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(instance, "instance");
                        return instance.getInstanceClassId() == objectId || instance.getInstanceClassId() == objectId2;
                    }
                }), new InterfaceC39210l<HeapObject.HeapInstance, KeyedWeakReferenceMirror>() { // from class: com.networkbench.agent.impl.kshark.KeyedWeakReferenceFinder$findKeyedWeakReferences$1$addedToContext$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final KeyedWeakReferenceMirror invoke(@NotNull HeapObject.HeapInstance it) {
                        C35645f0.m144277q(it, "it");
                        return KeyedWeakReferenceMirror.Companion.fromInstance(it, lHeapDumpUptimeMillis);
                    }
                }));
                graph.getContext().set(ObjectInspectors.KEYED_WEAK_REFERENCE.name(), listM149335I3);
                return listM149335I3;
            }
        });
    }

    @Override // com.networkbench.agent.impl.kshark.LeakingObjectFinder
    @NotNull
    public Set<Long> findLeakingObjectIds(@NotNull HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        List<KeyedWeakReferenceMirror> listFindKeyedWeakReferences$shark = findKeyedWeakReferences$shark(graph);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFindKeyedWeakReferences$shark) {
            KeyedWeakReferenceMirror keyedWeakReferenceMirror = (KeyedWeakReferenceMirror) obj;
            if (keyedWeakReferenceMirror.getHasReferent() && keyedWeakReferenceMirror.isRetained()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((KeyedWeakReferenceMirror) it.next()).getReferent().getValue()));
        }
        return C35411r0.m143313f6(arrayList2);
    }

    @Nullable
    public final Long heapDumpUptimeMillis(@NotNull final HeapGraph graph) {
        C35645f0.m144277q(graph, "graph");
        return (Long) graph.getContext().getOrPut("heapDumpUptimeMillis", new InterfaceC39199a<Long>() { // from class: com.networkbench.agent.impl.kshark.KeyedWeakReferenceFinder.heapDumpUptimeMillis.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @Nullable
            public final Long invoke() {
                SharkLog.Logger logger;
                HeapField heapField;
                HeapValue value;
                HeapObject.HeapClass heapClassFindClassByName = graph.findClassByName("leakcanary.KeyedWeakReference");
                Long asLong = null;
                if (heapClassFindClassByName != null && (heapField = heapClassFindClassByName.get("heapDumpUptimeMillis")) != null && (value = heapField.getValue()) != null) {
                    asLong = value.getAsLong();
                }
                if (asLong == null && (logger = SharkLog.INSTANCE.getLogger()) != null) {
                    logger.mo118655d("leakcanary.KeyedWeakReference.heapDumpUptimeMillis field not found");
                }
                return asLong;
            }
        });
    }

    private KeyedWeakReferenceFinder() {
    }
}
