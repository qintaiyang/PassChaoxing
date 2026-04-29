package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapAnalyzer;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HprofHeapGraph;
import com.networkbench.agent.impl.kshark.LeakTrace;
import com.networkbench.agent.impl.kshark.LeakTraceObject;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import com.networkbench.agent.impl.kshark.OnAnalysisProgressListener;
import com.networkbench.agent.impl.kshark.SharkLog;
import com.networkbench.agent.impl.kshark.internal.AndroidNativeSizeMapper;
import com.networkbench.agent.impl.kshark.internal.DominatorTree;
import com.networkbench.agent.impl.kshark.internal.KeyedWeakReferenceMirror;
import com.networkbench.agent.impl.kshark.internal.PathFinder;
import com.networkbench.agent.impl.kshark.internal.ReferencePathNode;
import com.networkbench.agent.impl.kshark.internal.ShallowSizeCalculator;
import com.networkbench.agent.impl.kshark.internal.StringsKt;
import io.noties.markwon.ext.latex.C34207e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.p721io.C35493b;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HeapAnalyzer {
    private final OnAnalysisProgressListener listener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FindLeakInput {
        private final boolean computeRetainedHeapSize;

        @NotNull
        private final HeapGraph graph;

        @NotNull
        private final List<ObjectInspector> objectInspectors;

        @NotNull
        private final List<ReferenceMatcher> referenceMatchers;

        /* JADX WARN: Multi-variable type inference failed */
        public FindLeakInput(@NotNull HeapGraph graph, @NotNull List<? extends ReferenceMatcher> referenceMatchers, boolean z11, @NotNull List<? extends ObjectInspector> objectInspectors) {
            C35645f0.m144277q(graph, "graph");
            C35645f0.m144277q(referenceMatchers, "referenceMatchers");
            C35645f0.m144277q(objectInspectors, "objectInspectors");
            this.graph = graph;
            this.referenceMatchers = referenceMatchers;
            this.computeRetainedHeapSize = z11;
            this.objectInspectors = objectInspectors;
        }

        public final boolean getComputeRetainedHeapSize() {
            return this.computeRetainedHeapSize;
        }

        @NotNull
        public final HeapGraph getGraph() {
            return this.graph;
        }

        @NotNull
        public final List<ObjectInspector> getObjectInspectors() {
            return this.objectInspectors;
        }

        @NotNull
        public final List<ReferenceMatcher> getReferenceMatchers() {
            return this.referenceMatchers;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InspectedObject {

        @NotNull
        private final HeapObject heapObject;

        @NotNull
        private final Set<String> labels;

        @NotNull
        private final LeakTraceObject.LeakingStatus leakingStatus;

        @NotNull
        private final String leakingStatusReason;

        public InspectedObject(@NotNull HeapObject heapObject, @NotNull LeakTraceObject.LeakingStatus leakingStatus, @NotNull String leakingStatusReason, @NotNull Set<String> labels) {
            C35645f0.m144277q(heapObject, "heapObject");
            C35645f0.m144277q(leakingStatus, "leakingStatus");
            C35645f0.m144277q(leakingStatusReason, "leakingStatusReason");
            C35645f0.m144277q(labels, "labels");
            this.heapObject = heapObject;
            this.leakingStatus = leakingStatus;
            this.leakingStatusReason = leakingStatusReason;
            this.labels = labels;
        }

        @NotNull
        public final HeapObject getHeapObject() {
            return this.heapObject;
        }

        @NotNull
        public final Set<String> getLabels() {
            return this.labels;
        }

        @NotNull
        public final LeakTraceObject.LeakingStatus getLeakingStatus() {
            return this.leakingStatus;
        }

        @NotNull
        public final String getLeakingStatusReason() {
            return this.leakingStatusReason;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LeaksAndUnreachableObjects {

        @NotNull
        private final List<ApplicationLeak> applicationLeaks;

        @NotNull
        private final List<LibraryLeak> libraryLeaks;

        @NotNull
        private final List<LeakTraceObject> unreachableObjects;

        public LeaksAndUnreachableObjects(@NotNull List<ApplicationLeak> applicationLeaks, @NotNull List<LibraryLeak> libraryLeaks, @NotNull List<LeakTraceObject> unreachableObjects) {
            C35645f0.m144277q(applicationLeaks, "applicationLeaks");
            C35645f0.m144277q(libraryLeaks, "libraryLeaks");
            C35645f0.m144277q(unreachableObjects, "unreachableObjects");
            this.applicationLeaks = applicationLeaks;
            this.libraryLeaks = libraryLeaks;
            this.unreachableObjects = unreachableObjects;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LeaksAndUnreachableObjects copy$default(LeaksAndUnreachableObjects leaksAndUnreachableObjects, List list, List list2, List list3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = leaksAndUnreachableObjects.applicationLeaks;
            }
            if ((i11 & 2) != 0) {
                list2 = leaksAndUnreachableObjects.libraryLeaks;
            }
            if ((i11 & 4) != 0) {
                list3 = leaksAndUnreachableObjects.unreachableObjects;
            }
            return leaksAndUnreachableObjects.copy(list, list2, list3);
        }

        @NotNull
        public final List<ApplicationLeak> component1() {
            return this.applicationLeaks;
        }

        @NotNull
        public final List<LibraryLeak> component2() {
            return this.libraryLeaks;
        }

        @NotNull
        public final List<LeakTraceObject> component3() {
            return this.unreachableObjects;
        }

        @NotNull
        public final LeaksAndUnreachableObjects copy(@NotNull List<ApplicationLeak> applicationLeaks, @NotNull List<LibraryLeak> libraryLeaks, @NotNull List<LeakTraceObject> unreachableObjects) {
            C35645f0.m144277q(applicationLeaks, "applicationLeaks");
            C35645f0.m144277q(libraryLeaks, "libraryLeaks");
            C35645f0.m144277q(unreachableObjects, "unreachableObjects");
            return new LeaksAndUnreachableObjects(applicationLeaks, libraryLeaks, unreachableObjects);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LeaksAndUnreachableObjects)) {
                return false;
            }
            LeaksAndUnreachableObjects leaksAndUnreachableObjects = (LeaksAndUnreachableObjects) obj;
            return C35645f0.m144267g(this.applicationLeaks, leaksAndUnreachableObjects.applicationLeaks) && C35645f0.m144267g(this.libraryLeaks, leaksAndUnreachableObjects.libraryLeaks) && C35645f0.m144267g(this.unreachableObjects, leaksAndUnreachableObjects.unreachableObjects);
        }

        @NotNull
        public final List<ApplicationLeak> getApplicationLeaks() {
            return this.applicationLeaks;
        }

        @NotNull
        public final List<LibraryLeak> getLibraryLeaks() {
            return this.libraryLeaks;
        }

        @NotNull
        public final List<LeakTraceObject> getUnreachableObjects() {
            return this.unreachableObjects;
        }

        public int hashCode() {
            List<ApplicationLeak> list = this.applicationLeaks;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            List<LibraryLeak> list2 = this.libraryLeaks;
            int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<LeakTraceObject> list3 = this.unreachableObjects;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LeaksAndUnreachableObjects(applicationLeaks=" + this.applicationLeaks + ", libraryLeaks=" + this.libraryLeaks + ", unreachableObjects=" + this.unreachableObjects + ")";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ShortestPath {

        @NotNull
        private final List<ReferencePathNode.ChildNode> childPath;

        @NotNull
        private final ReferencePathNode.RootNode root;

        /* JADX WARN: Multi-variable type inference failed */
        public ShortestPath(@NotNull ReferencePathNode.RootNode root, @NotNull List<? extends ReferencePathNode.ChildNode> childPath) {
            C35645f0.m144277q(root, "root");
            C35645f0.m144277q(childPath, "childPath");
            this.root = root;
            this.childPath = childPath;
        }

        @NotNull
        public final List<ReferencePathNode> asList() {
            return C35411r0.m143197I4(C35378g0.m142517l(this.root), this.childPath);
        }

        @NotNull
        public final List<ReferencePathNode.ChildNode> getChildPath() {
            return this.childPath;
        }

        @NotNull
        public final ReferencePathNode.RootNode getRoot() {
            return this.root;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class TrieNode {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class LeafNode extends TrieNode {
            private final long objectId;

            @NotNull
            private final ReferencePathNode pathNode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LeafNode(long j11, @NotNull ReferencePathNode pathNode) {
                super(null);
                C35645f0.m144277q(pathNode, "pathNode");
                this.objectId = j11;
                this.pathNode = pathNode;
            }

            @Override // com.networkbench.agent.impl.kshark.HeapAnalyzer.TrieNode
            public long getObjectId() {
                return this.objectId;
            }

            @NotNull
            public final ReferencePathNode getPathNode() {
                return this.pathNode;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ParentNode extends TrieNode {

            @NotNull
            private final Map<Long, TrieNode> children;
            private final long objectId;

            public ParentNode(long j11) {
                super(null);
                this.objectId = j11;
                this.children = new LinkedHashMap();
            }

            @NotNull
            public final Map<Long, TrieNode> getChildren() {
                return this.children;
            }

            @Override // com.networkbench.agent.impl.kshark.HeapAnalyzer.TrieNode
            public long getObjectId() {
                return this.objectId;
            }

            @NotNull
            public String toString() {
                return "ParentNode(objectId=" + getObjectId() + ", children=" + this.children + ')';
            }
        }

        private TrieNode() {
        }

        public abstract long getObjectId();

        public /* synthetic */ TrieNode(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ HeapAnalysis analyze$default(HeapAnalyzer heapAnalyzer, File file, LeakingObjectFinder leakingObjectFinder, List list, boolean z11, List list2, MetadataExtractor metadataExtractor, ProguardMapping proguardMapping, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list = C35381h0.m142535J();
        }
        List list3 = list;
        boolean z12 = (i11 & 8) != 0 ? false : z11;
        if ((i11 & 16) != 0) {
            list2 = C35381h0.m142535J();
        }
        List list4 = list2;
        if ((i11 & 32) != 0) {
            metadataExtractor = MetadataExtractor.Companion.getNO_OP();
        }
        return heapAnalyzer.analyze(file, leakingObjectFinder, (List<? extends ReferenceMatcher>) list3, z12, (List<? extends ObjectInspector>) list4, metadataExtractor, (i11 & 64) != 0 ? null : proguardMapping);
    }

    @NotNull
    public final HeapAnalysis analyze(@NotNull File heapDumpFile, @NotNull LeakingObjectFinder leakingObjectFinder, @NotNull List<? extends ReferenceMatcher> referenceMatchers, boolean z11, @NotNull List<? extends ObjectInspector> objectInspectors, @NotNull MetadataExtractor metadataExtractor, @Nullable ProguardMapping proguardMapping) {
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(leakingObjectFinder, "leakingObjectFinder");
        C35645f0.m144277q(referenceMatchers, "referenceMatchers");
        C35645f0.m144277q(objectInspectors, "objectInspectors");
        C35645f0.m144277q(metadataExtractor, "metadataExtractor");
        long jNanoTime = System.nanoTime();
        if (!heapDumpFile.exists()) {
            return new HeapAnalysisFailure(heapDumpFile, System.currentTimeMillis(), 0L, since(jNanoTime), new HeapAnalysisException(new IllegalArgumentException("File does not exist: " + heapDumpFile)), 4, null);
        }
        try {
            this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.PARSING_HEAP_DUMP);
            ConstantMemoryMetricsDualSourceProvider constantMemoryMetricsDualSourceProvider = new ConstantMemoryMetricsDualSourceProvider(new FileSourceProvider(heapDumpFile));
            CloseableHeapGraph closeableHeapGraphOpenHeapGraph$default = HprofHeapGraph.Companion.openHeapGraph$default(HprofHeapGraph.Companion, constantMemoryMetricsDualSourceProvider, proguardMapping, (Set) null, 2, (Object) null);
            try {
                HeapAnalysisSuccess heapAnalysisSuccessAnalyzeGraph = analyzeGraph(new FindLeakInput(closeableHeapGraphOpenHeapGraph$default, referenceMatchers, z11, objectInspectors), metadataExtractor, leakingObjectFinder, heapDumpFile, jNanoTime);
                if (closeableHeapGraphOpenHeapGraph$default == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HprofHeapGraph");
                }
                HeapAnalysisSuccess heapAnalysisSuccessCopy$default = HeapAnalysisSuccess.copy$default(heapAnalysisSuccessAnalyzeGraph, null, 0L, 0L, 0L, C35391k1.m142649o0(heapAnalysisSuccessAnalyzeGraph.getMetadata(), C35632j1.m144207a("Stats", ((HprofHeapGraph) closeableHeapGraphOpenHeapGraph$default).lruCacheStats() + C34207e.f129636e + ("RandomAccess[bytes=" + constantMemoryMetricsDualSourceProvider.getRandomAccessByteReads() + ",reads=" + constantMemoryMetricsDualSourceProvider.getRandomAccessReadCount() + ",travel=" + constantMemoryMetricsDualSourceProvider.getRandomAccessByteTravel() + ",range=" + constantMemoryMetricsDualSourceProvider.getByteTravelRange() + ",size=" + heapDumpFile.length() + "]"))), null, null, null, 239, null);
                C35493b.m143717a(closeableHeapGraphOpenHeapGraph$default, null);
                return heapAnalysisSuccessCopy$default;
            } finally {
            }
        } catch (Throwable th2) {
            return new HeapAnalysisFailure(heapDumpFile, System.currentTimeMillis(), 0L, since(jNanoTime), new HeapAnalysisException(th2), 4, null);
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[LeakTraceObject.LeakingStatus.values().length];
            $EnumSwitchMapping$0 = iArr;
            LeakTraceObject.LeakingStatus leakingStatus = LeakTraceObject.LeakingStatus.LEAKING;
            iArr[leakingStatus.ordinal()] = 1;
            LeakTraceObject.LeakingStatus leakingStatus2 = LeakTraceObject.LeakingStatus.UNKNOWN;
            iArr[leakingStatus2.ordinal()] = 2;
            LeakTraceObject.LeakingStatus leakingStatus3 = LeakTraceObject.LeakingStatus.NOT_LEAKING;
            iArr[leakingStatus3.ordinal()] = 3;
            int[] iArr2 = new int[LeakTraceObject.LeakingStatus.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[leakingStatus.ordinal()] = 1;
            iArr2[leakingStatus2.ordinal()] = 2;
            iArr2[leakingStatus3.ordinal()] = 3;
            int[] iArr3 = new int[LeakTraceObject.LeakingStatus.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[leakingStatus2.ordinal()] = 1;
            iArr3[leakingStatus3.ordinal()] = 2;
            iArr3[leakingStatus.ordinal()] = 3;
            int[] iArr4 = new int[LeakTraceObject.LeakingStatus.values().length];
            $EnumSwitchMapping$3 = iArr4;
            iArr4[leakingStatus2.ordinal()] = 1;
            iArr4[leakingStatus.ordinal()] = 2;
            iArr4[leakingStatus3.ordinal()] = 3;
        }
    }

    public HeapAnalyzer(@NotNull OnAnalysisProgressListener listener) {
        C35645f0.m144277q(listener, "listener");
        this.listener = listener;
    }

    private final HeapAnalysisSuccess analyzeGraph(FindLeakInput findLeakInput, MetadataExtractor metadataExtractor, LeakingObjectFinder leakingObjectFinder, File file, long j11) {
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.EXTRACTING_METADATA);
        Map<String, String> mapExtractMetadata = metadataExtractor.extractMetadata(findLeakInput.getGraph());
        List<KeyedWeakReferenceMirror> listFindKeyedWeakReferences$shark = KeyedWeakReferenceFinder.INSTANCE.findKeyedWeakReferences$shark(findLeakInput.getGraph());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFindKeyedWeakReferences$shark) {
            KeyedWeakReferenceMirror keyedWeakReferenceMirror = (KeyedWeakReferenceMirror) obj;
            if (keyedWeakReferenceMirror.isRetained() && !keyedWeakReferenceMirror.getHasReferent()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size > 0) {
            mapExtractMetadata = C35391k1.m142649o0(mapExtractMetadata, C35632j1.m144207a("Count of retained yet cleared", size + " KeyedWeakReference instances"));
        }
        Map<String, String> map = mapExtractMetadata;
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.FINDING_RETAINED_OBJECTS);
        LeaksAndUnreachableObjects leaksAndUnreachableObjectsFindLeaks = findLeaks(findLeakInput, leakingObjectFinder.findLeakingObjectIds(findLeakInput.getGraph()));
        return new HeapAnalysisSuccess(file, System.currentTimeMillis(), 0L, since(j11), map, leaksAndUnreachableObjectsFindLeaks.component1(), leaksAndUnreachableObjectsFindLeaks.component2(), leaksAndUnreachableObjectsFindLeaks.component3(), 4, null);
    }

    private final List<LeakTraceObject> buildLeakTraceObjects(List<InspectedObject> list, Map<Long, Pair<Integer, Integer>> map) {
        Pair<Integer, Integer> pair;
        Integer num;
        List<InspectedObject> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        for (InspectedObject inspectedObject : list2) {
            HeapObject heapObject = inspectedObject.getHeapObject();
            String strRecordClassName = recordClassName(heapObject);
            LeakTraceObject.ObjectType objectType = heapObject instanceof HeapObject.HeapClass ? LeakTraceObject.ObjectType.CLASS : ((heapObject instanceof HeapObject.HeapObjectArray) || (heapObject instanceof HeapObject.HeapPrimitiveArray)) ? LeakTraceObject.ObjectType.ARRAY : LeakTraceObject.ObjectType.INSTANCE;
            if (map != null) {
                pair = map.get(Long.valueOf(inspectedObject.getHeapObject().getObjectId()));
                num = null;
            } else {
                pair = null;
                num = null;
            }
            long objectId = heapObject.getObjectId();
            Pair<Integer, Integer> pair2 = pair;
            Integer num2 = num;
            arrayList.add(new LeakTraceObject(objectId, objectType, strRecordClassName, inspectedObject.getLabels(), inspectedObject.getLeakingStatus(), inspectedObject.getLeakingStatusReason(), pair2 != null ? pair2.getFirst() : num2, pair2 != null ? pair2.getSecond() : num2));
        }
        return arrayList;
    }

    private final Pair<List<ApplicationLeak>, List<LibraryLeak>> buildLeakTraces(FindLeakInput findLeakInput, List<ShortestPath> list, List<? extends List<InspectedObject>> list2, Map<Long, Pair<Integer, Integer>> map) {
        Object next;
        ReferencePathNode.LibraryLeakNode libraryLeakNode;
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.BUILDING_LEAK_TRACES);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            ShortestPath shortestPath = (ShortestPath) obj;
            List<LeakTraceObject> listBuildLeakTraceObjects = buildLeakTraceObjects(list2.get(i11), map);
            LeakTrace leakTrace = new LeakTrace(LeakTrace.GcRootType.Companion.fromGcRoot(shortestPath.getRoot().getGcRoot()), buildReferencePath(findLeakInput, shortestPath.getChildPath(), listBuildLeakTraceObjects), (LeakTraceObject) C35411r0.m143385u3(listBuildLeakTraceObjects));
            if (shortestPath.getRoot() instanceof ReferencePathNode.LibraryLeakNode) {
                libraryLeakNode = (ReferencePathNode.LibraryLeakNode) shortestPath.getRoot();
            } else {
                Iterator<T> it = shortestPath.getChildPath().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((ReferencePathNode.ChildNode) next) instanceof ReferencePathNode.LibraryLeakNode) {
                        break;
                    }
                }
                libraryLeakNode = (ReferencePathNode.LibraryLeakNode) next;
            }
            if (libraryLeakNode != null) {
                LibraryLeakReferenceMatcher matcher = libraryLeakNode.getMatcher();
                String strCreateSHA1Hash = StringsKt.createSHA1Hash(matcher.getPattern().toString());
                Object objM144207a = linkedHashMap2.get(strCreateSHA1Hash);
                if (objM144207a == null) {
                    objM144207a = C35632j1.m144207a(matcher, new ArrayList());
                    linkedHashMap2.put(strCreateSHA1Hash, objM144207a);
                }
                ((List) ((Pair) objM144207a).getSecond()).add(leakTrace);
            } else {
                String signature = leakTrace.getSignature();
                Object arrayList = linkedHashMap.get(signature);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(signature, arrayList);
                }
                ((List) arrayList).add(leakTrace);
            }
            i11 = i12;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new ApplicationLeak((List) ((Map.Entry) it2.next()).getValue()));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) ((Map.Entry) it3.next()).getValue();
            LibraryLeakReferenceMatcher libraryLeakReferenceMatcher = (LibraryLeakReferenceMatcher) pair.component1();
            arrayList3.add(new LibraryLeak((List) pair.component2(), libraryLeakReferenceMatcher.getPattern(), libraryLeakReferenceMatcher.getDescription()));
        }
        return C35632j1.m144207a(arrayList2, arrayList3);
    }

    private final List<LeakTraceReference> buildReferencePath(FindLeakInput findLeakInput, List<? extends ReferencePathNode.ChildNode> list, List<LeakTraceObject> list2) {
        String className;
        List<? extends ReferencePathNode.ChildNode> list3 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list3, 10));
        int i11 = 0;
        for (Object obj : list3) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            ReferencePathNode.ChildNode childNode = (ReferencePathNode.ChildNode) obj;
            LeakTraceObject leakTraceObject = list2.get(i11);
            LeakTraceReference.ReferenceType refFromParentType = childNode.getRefFromParentType();
            if (childNode.getOwningClassId() != 0) {
                HeapObject.HeapClass asClass = findLeakInput.getGraph().findObjectById(childNode.getOwningClassId()).getAsClass();
                if (asClass == null) {
                    C35645f0.m144253L();
                }
                className = asClass.getName();
            } else {
                className = list2.get(i11).getClassName();
            }
            arrayList.add(new LeakTraceReference(leakTraceObject, refFromParentType, className, childNode.getRefFromParentName()));
            i11 = i12;
        }
        return arrayList;
    }

    private final List<InspectedObject> computeLeakStatuses(List<ObjectReporter> list) {
        int i11;
        Pair pairM144207a;
        Pair pairM144207a2;
        int size = list.size();
        int i12 = size - 1;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = i12;
        ArrayList arrayList = new ArrayList();
        List<ObjectReporter> list2 = list;
        Iterator<T> it = list2.iterator();
        int i13 = 0;
        while (it.hasNext()) {
            Pair<LeakTraceObject.LeakingStatus, String> pairResolveStatus = resolveStatus((ObjectReporter) it.next(), i13 == i12);
            if (i13 == i12) {
                int i14 = WhenMappings.$EnumSwitchMapping$1[pairResolveStatus.getFirst().ordinal()];
                if (i14 != 1) {
                    if (i14 == 2) {
                        pairResolveStatus = C35632j1.m144207a(LeakTraceObject.LeakingStatus.LEAKING, "This is the leaking object");
                    } else {
                        if (i14 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairResolveStatus = C35632j1.m144207a(LeakTraceObject.LeakingStatus.LEAKING, "This is the leaking object. Conflicts with " + pairResolveStatus.getSecond());
                    }
                }
            }
            arrayList.add(pairResolveStatus);
            LeakTraceObject.LeakingStatus leakingStatusComponent1 = pairResolveStatus.component1();
            if (leakingStatusComponent1 == LeakTraceObject.LeakingStatus.NOT_LEAKING) {
                intRef.element = i13;
                intRef2.element = i12;
            } else if (leakingStatusComponent1 == LeakTraceObject.LeakingStatus.LEAKING && intRef2.element == i12) {
                intRef2.element = i13;
            }
            i13++;
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.lastSegment(recordClassName(((ObjectReporter) it2.next()).getHeapObject()), '.'));
        }
        int i15 = intRef.element;
        int i16 = 0;
        while (i16 < i15) {
            Pair pair = (Pair) arrayList.get(i16);
            LeakTraceObject.LeakingStatus leakingStatus = (LeakTraceObject.LeakingStatus) pair.component1();
            String str = (String) pair.component2();
            int i17 = i16 + 1;
            for (Number number : SequencesKt__SequencesKt.m149293t(Integer.valueOf(i17), new InterfaceC39210l<Integer, Integer>() { // from class: com.networkbench.agent.impl.kshark.HeapAnalyzer$computeLeakStatuses$nextNotLeakingIndex$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                    return invoke(num.intValue());
                }

                {
                    super(1);
                }

                @Nullable
                public final Integer invoke(int i18) {
                    if (i18 < intRef.element) {
                        return Integer.valueOf(i18 + 1);
                    }
                    return null;
                }
            })) {
                LeakTraceObject.LeakingStatus leakingStatus2 = (LeakTraceObject.LeakingStatus) ((Pair) arrayList.get(number.intValue())).getFirst();
                LeakTraceObject.LeakingStatus leakingStatus3 = LeakTraceObject.LeakingStatus.NOT_LEAKING;
                if (leakingStatus2 == leakingStatus3) {
                    String str2 = (String) arrayList2.get(number.intValue());
                    int i18 = WhenMappings.$EnumSwitchMapping$2[leakingStatus.ordinal()];
                    if (i18 == 1) {
                        pairM144207a2 = C35632j1.m144207a(leakingStatus3, str2 + "↓ is not leaking");
                    } else if (i18 == 2) {
                        pairM144207a2 = C35632j1.m144207a(leakingStatus3, str2 + "↓ is not leaking and " + str);
                    } else {
                        if (i18 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairM144207a2 = C35632j1.m144207a(leakingStatus3, str2 + "↓ is not leaking. Conflicts with " + str);
                    }
                    arrayList.set(i16, pairM144207a2);
                    i16 = i17;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        int i19 = intRef2.element;
        int i21 = size - 2;
        if (i19 < i21 && i21 >= (i11 = i19 + 1)) {
            while (true) {
                Pair pair2 = (Pair) arrayList.get(i21);
                LeakTraceObject.LeakingStatus leakingStatus4 = (LeakTraceObject.LeakingStatus) pair2.component1();
                String str3 = (String) pair2.component2();
                for (Number number2 : SequencesKt__SequencesKt.m149293t(Integer.valueOf(i21 - 1), new InterfaceC39210l<Integer, Integer>() { // from class: com.networkbench.agent.impl.kshark.HeapAnalyzer$computeLeakStatuses$previousLeakingIndex$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    {
                        super(1);
                    }

                    @Nullable
                    public final Integer invoke(int i22) {
                        if (i22 > intRef2.element) {
                            return Integer.valueOf(i22 - 1);
                        }
                        return null;
                    }
                })) {
                    LeakTraceObject.LeakingStatus leakingStatus5 = (LeakTraceObject.LeakingStatus) ((Pair) arrayList.get(number2.intValue())).getFirst();
                    LeakTraceObject.LeakingStatus leakingStatus6 = LeakTraceObject.LeakingStatus.LEAKING;
                    if (leakingStatus5 == leakingStatus6) {
                        String str4 = (String) arrayList2.get(number2.intValue());
                        int i22 = WhenMappings.$EnumSwitchMapping$3[leakingStatus4.ordinal()];
                        if (i22 == 1) {
                            pairM144207a = C35632j1.m144207a(leakingStatus6, str4 + "↑ is leaking");
                        } else {
                            if (i22 != 2) {
                                if (i22 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw new IllegalStateException("Should never happen");
                            }
                            pairM144207a = C35632j1.m144207a(leakingStatus6, str4 + "↑ is leaking and " + str3);
                        }
                        arrayList.set(i21, pairM144207a);
                        if (i21 == i11) {
                            break;
                        }
                        i21--;
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list2, 10));
        int i23 = 0;
        for (Object obj : list2) {
            int i24 = i23 + 1;
            if (i23 < 0) {
                C35381h0.m142553b0();
            }
            ObjectReporter objectReporter = (ObjectReporter) obj;
            Pair pair3 = (Pair) arrayList.get(i23);
            arrayList3.add(new InspectedObject(objectReporter.getHeapObject(), (LeakTraceObject.LeakingStatus) pair3.component1(), (String) pair3.component2(), objectReporter.getLabels()));
            i23 = i24;
        }
        return arrayList3;
    }

    private final Map<Long, Pair<Integer, Integer>> computeRetainedSizes(FindLeakInput findLeakInput, List<? extends List<InspectedObject>> list, DominatorTree dominatorTree) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                InspectedObject inspectedObject = (InspectedObject) obj;
                if (inspectedObject.getLeakingStatus() == LeakTraceObject.LeakingStatus.UNKNOWN || inspectedObject.getLeakingStatus() == LeakTraceObject.LeakingStatus.LEAKING) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((InspectedObject) it2.next()).getHeapObject().getObjectId()));
            }
            C35396m0.m142729s0(arrayList, arrayList3);
        }
        Set<Long> setM143313f6 = C35411r0.m143313f6(arrayList);
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.COMPUTING_NATIVE_RETAINED_SIZE);
        final Map<Long, Integer> mapMapNativeSizes = new AndroidNativeSizeMapper(findLeakInput.getGraph()).mapNativeSizes();
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.COMPUTING_RETAINED_SIZE);
        final ShallowSizeCalculator shallowSizeCalculator = new ShallowSizeCalculator(findLeakInput.getGraph());
        return dominatorTree.computeRetainedSizes(setM143313f6, new InterfaceC39210l<Long, Integer>() { // from class: com.networkbench.agent.impl.kshark.HeapAnalyzer.computeRetainedSizes.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Integer invoke(Long l11) {
                return Integer.valueOf(invoke(l11.longValue()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final int invoke(long j11) {
                Integer num = (Integer) mapMapNativeSizes.get(Long.valueOf(j11));
                return (num != null ? num.intValue() : 0) + shallowSizeCalculator.computeShallowSize(j11);
            }
        });
    }

    private final List<ShortestPath> deduplicateShortestPaths(List<? extends ReferencePathNode> list) {
        TrieNode.ParentNode parentNode = new TrieNode.ParentNode(0L);
        for (ReferencePathNode referencePathNode : list) {
            ArrayList arrayList = new ArrayList();
            ReferencePathNode parent = referencePathNode;
            while (parent instanceof ReferencePathNode.ChildNode) {
                arrayList.add(0, Long.valueOf(parent.getObjectId()));
                parent = ((ReferencePathNode.ChildNode) parent).getParent();
            }
            arrayList.add(0, Long.valueOf(parent.getObjectId()));
            updateTrie(referencePathNode, arrayList, 0, parentNode);
        }
        ArrayList<ReferencePathNode> arrayList2 = new ArrayList();
        findResultsInTrie(parentNode, arrayList2);
        if (arrayList2.size() != list.size()) {
            SharkLog.Logger logger = SharkLog.INSTANCE.getLogger();
            if (logger != null) {
                logger.mo118655d("Found " + list.size() + " paths to retained objects, down to " + arrayList2.size() + " after removing duplicated paths");
            }
        } else {
            SharkLog.Logger logger2 = SharkLog.INSTANCE.getLogger();
            if (logger2 != null) {
                logger2.mo118655d("Found " + arrayList2.size() + " paths to retained objects");
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        for (ReferencePathNode parent2 : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            while (parent2 instanceof ReferencePathNode.ChildNode) {
                arrayList4.add(0, parent2);
                parent2 = ((ReferencePathNode.ChildNode) parent2).getParent();
            }
            if (parent2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.internal.ReferencePathNode.RootNode");
            }
            arrayList3.add(new ShortestPath((ReferencePathNode.RootNode) parent2, arrayList4));
        }
        return arrayList3;
    }

    private final List<List<InspectedObject>> inspectObjects(FindLeakInput findLeakInput, List<ShortestPath> list) {
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.INSPECTING_OBJECTS);
        List<ShortestPath> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<ReferencePathNode> listAsList = ((ShortestPath) it.next()).asList();
            List<ReferencePathNode> list3 = listAsList;
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list3, 10));
            int i11 = 0;
            for (Object obj : list3) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C35381h0.m142553b0();
                }
                ObjectReporter objectReporter = new ObjectReporter(findLeakInput.getGraph().findObjectById(((ReferencePathNode) obj).getObjectId()));
                Object obj2 = i12 < listAsList.size() ? (ReferencePathNode) listAsList.get(i12) : null;
                if (obj2 instanceof ReferencePathNode.LibraryLeakNode) {
                    objectReporter.getLabels().add("Library leak match: " + ((ReferencePathNode.LibraryLeakNode) obj2).getMatcher().getPattern());
                }
                arrayList2.add(objectReporter);
                i11 = i12;
            }
            arrayList.add(arrayList2);
        }
        for (ObjectInspector objectInspector : findLeakInput.getObjectInspectors()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    objectInspector.inspect((ObjectReporter) it3.next());
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList3.add(computeLeakStatuses((List) it4.next()));
        }
        return arrayList3;
    }

    private final String recordClassName(HeapObject heapObject) {
        if (heapObject instanceof HeapObject.HeapClass) {
            return ((HeapObject.HeapClass) heapObject).getName();
        }
        if (heapObject instanceof HeapObject.HeapInstance) {
            return ((HeapObject.HeapInstance) heapObject).getInstanceClassName();
        }
        if (heapObject instanceof HeapObject.HeapObjectArray) {
            return ((HeapObject.HeapObjectArray) heapObject).getArrayClassName();
        }
        if (heapObject instanceof HeapObject.HeapPrimitiveArray) {
            return ((HeapObject.HeapPrimitiveArray) heapObject).getArrayClassName();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Pair<LeakTraceObject.LeakingStatus, String> resolveStatus(ObjectReporter objectReporter, boolean z11) {
        String strM143370r3;
        LeakTraceObject.LeakingStatus leakingStatus = LeakTraceObject.LeakingStatus.UNKNOWN;
        if (objectReporter.getNotLeakingReasons().isEmpty()) {
            strM143370r3 = "";
        } else {
            leakingStatus = LeakTraceObject.LeakingStatus.NOT_LEAKING;
            strM143370r3 = C35411r0.m143370r3(objectReporter.getNotLeakingReasons(), " and ", null, null, 0, null, null, 62, null);
        }
        Set<String> leakingReasons = objectReporter.getLeakingReasons();
        if (!leakingReasons.isEmpty()) {
            String strM143370r32 = C35411r0.m143370r3(leakingReasons, " and ", null, null, 0, null, null, 62, null);
            if (leakingStatus != LeakTraceObject.LeakingStatus.NOT_LEAKING) {
                leakingStatus = LeakTraceObject.LeakingStatus.LEAKING;
                strM143370r3 = strM143370r32;
            } else if (z11) {
                leakingStatus = LeakTraceObject.LeakingStatus.LEAKING;
                strM143370r3 = strM143370r32 + ". Conflicts with " + strM143370r3;
            } else {
                strM143370r3 = strM143370r3 + ". Conflicts with " + strM143370r32;
            }
        }
        return C35632j1.m144207a(leakingStatus, strM143370r3);
    }

    private final long since(long j11) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j11);
    }

    @NotNull
    public final LeaksAndUnreachableObjects findLeaks(@NotNull FindLeakInput findLeaks, @NotNull Set<Long> leakingObjectIds) {
        C35645f0.m144277q(findLeaks, "$this$findLeaks");
        C35645f0.m144277q(leakingObjectIds, "leakingObjectIds");
        PathFinder.PathFindingResults pathFindingResultsFindPathsFromGcRoots = new PathFinder(findLeaks.getGraph(), this.listener, findLeaks.getReferenceMatchers()).findPathsFromGcRoots(leakingObjectIds, findLeaks.getComputeRetainedHeapSize());
        List<LeakTraceObject> listFindUnreachableObjects = findUnreachableObjects(findLeaks, pathFindingResultsFindPathsFromGcRoots, leakingObjectIds);
        List<ShortestPath> listDeduplicateShortestPaths = deduplicateShortestPaths(pathFindingResultsFindPathsFromGcRoots.getPathsToLeakingObjects());
        List<List<InspectedObject>> listInspectObjects = inspectObjects(findLeaks, listDeduplicateShortestPaths);
        Pair<List<ApplicationLeak>, List<LibraryLeak>> pairBuildLeakTraces = buildLeakTraces(findLeaks, listDeduplicateShortestPaths, listInspectObjects, pathFindingResultsFindPathsFromGcRoots.getDominatorTree() != null ? computeRetainedSizes(findLeaks, listInspectObjects, pathFindingResultsFindPathsFromGcRoots.getDominatorTree()) : null);
        return new LeaksAndUnreachableObjects(pairBuildLeakTraces.component1(), pairBuildLeakTraces.component2(), listFindUnreachableObjects);
    }

    private final void findResultsInTrie(TrieNode.ParentNode parentNode, List<ReferencePathNode> list) {
        for (TrieNode trieNode : parentNode.getChildren().values()) {
            if (trieNode instanceof TrieNode.ParentNode) {
                findResultsInTrie((TrieNode.ParentNode) trieNode, list);
            } else if (trieNode instanceof TrieNode.LeafNode) {
                list.add(((TrieNode.LeafNode) trieNode).getPathNode());
            }
        }
    }

    private final List<LeakTraceObject> findUnreachableObjects(FindLeakInput findLeakInput, PathFinder.PathFindingResults pathFindingResults, Set<Long> set) {
        List<ReferencePathNode> pathsToLeakingObjects = pathFindingResults.getPathsToLeakingObjects();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(pathsToLeakingObjects, 10));
        Iterator<T> it = pathsToLeakingObjects.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ReferencePathNode) it.next()).getObjectId()));
        }
        Set setM143456x = C35427w1.m143456x(set, C35411r0.m143313f6(arrayList));
        ArrayList<ObjectReporter> arrayList2 = new ArrayList(C35384i0.m142570d0(setM143456x, 10));
        Iterator it2 = setM143456x.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new ObjectReporter(findLeakInput.getGraph().findObjectById(((Number) it2.next()).longValue())));
        }
        for (ObjectInspector objectInspector : findLeakInput.getObjectInspectors()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                objectInspector.inspect((ObjectReporter) it3.next());
            }
        }
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
        for (ObjectReporter objectReporter : arrayList2) {
            Pair<LeakTraceObject.LeakingStatus, String> pairResolveStatus = resolveStatus(objectReporter, true);
            LeakTraceObject.LeakingStatus leakingStatusComponent1 = pairResolveStatus.component1();
            String strComponent2 = pairResolveStatus.component2();
            int i11 = WhenMappings.$EnumSwitchMapping$0[leakingStatusComponent1.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        strComponent2 = "This is a leaking object. Conflicts with " + strComponent2;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    strComponent2 = "This is a leaking object";
                }
            }
            arrayList3.add(new InspectedObject(objectReporter.getHeapObject(), LeakTraceObject.LeakingStatus.LEAKING, strComponent2, objectReporter.getLabels()));
        }
        return buildLeakTraceObjects(arrayList3, null);
    }

    private final void updateTrie(ReferencePathNode referencePathNode, List<Long> list, int i11, final TrieNode.ParentNode parentNode) {
        final long jLongValue = list.get(i11).longValue();
        if (i11 == C35381h0.m142537L(list)) {
            parentNode.getChildren().put(Long.valueOf(jLongValue), new TrieNode.LeafNode(jLongValue, referencePathNode));
            return;
        }
        TrieNode.ParentNode parentNodeInvoke = parentNode.getChildren().get(Long.valueOf(jLongValue));
        if (parentNodeInvoke == null) {
            parentNodeInvoke = new InterfaceC39199a<TrieNode.ParentNode>() { // from class: com.networkbench.agent.impl.kshark.HeapAnalyzer$updateTrie$childNode$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final HeapAnalyzer.TrieNode.ParentNode invoke() {
                    HeapAnalyzer.TrieNode.ParentNode parentNode2 = new HeapAnalyzer.TrieNode.ParentNode(jLongValue);
                    parentNode.getChildren().put(Long.valueOf(jLongValue), parentNode2);
                    return parentNode2;
                }
            }.invoke();
        }
        if (parentNodeInvoke instanceof TrieNode.ParentNode) {
            updateTrie(referencePathNode, list, i11 + 1, (TrieNode.ParentNode) parentNodeInvoke);
        }
    }

    public static /* synthetic */ HeapAnalysis analyze$default(HeapAnalyzer heapAnalyzer, File file, HeapGraph heapGraph, LeakingObjectFinder leakingObjectFinder, List list, boolean z11, List list2, MetadataExtractor metadataExtractor, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list = C35381h0.m142535J();
        }
        List list3 = list;
        boolean z12 = (i11 & 16) != 0 ? false : z11;
        if ((i11 & 32) != 0) {
            list2 = C35381h0.m142535J();
        }
        return heapAnalyzer.analyze(file, heapGraph, leakingObjectFinder, (List<? extends ReferenceMatcher>) list3, z12, (List<? extends ObjectInspector>) list2, (i11 & 64) != 0 ? MetadataExtractor.Companion.getNO_OP() : metadataExtractor);
    }

    @NotNull
    public final HeapAnalysis analyze(@NotNull File heapDumpFile, @NotNull HeapGraph graph, @NotNull LeakingObjectFinder leakingObjectFinder, @NotNull List<? extends ReferenceMatcher> referenceMatchers, boolean z11, @NotNull List<? extends ObjectInspector> objectInspectors, @NotNull MetadataExtractor metadataExtractor) {
        C35645f0.m144277q(heapDumpFile, "heapDumpFile");
        C35645f0.m144277q(graph, "graph");
        C35645f0.m144277q(leakingObjectFinder, "leakingObjectFinder");
        C35645f0.m144277q(referenceMatchers, "referenceMatchers");
        C35645f0.m144277q(objectInspectors, "objectInspectors");
        C35645f0.m144277q(metadataExtractor, "metadataExtractor");
        long jNanoTime = System.nanoTime();
        try {
            return analyzeGraph(new FindLeakInput(graph, referenceMatchers, z11, objectInspectors), metadataExtractor, leakingObjectFinder, heapDumpFile, jNanoTime);
        } catch (Throwable th2) {
            return new HeapAnalysisFailure(heapDumpFile, System.currentTimeMillis(), 0L, since(jNanoTime), new HeapAnalysisException(th2), 4, null);
        }
    }
}
