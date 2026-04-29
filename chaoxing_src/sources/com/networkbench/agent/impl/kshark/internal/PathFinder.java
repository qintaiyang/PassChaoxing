package com.networkbench.agent.impl.kshark.internal;

import c50.C3132g;
import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.HeapField;
import com.networkbench.agent.impl.kshark.HeapGraph;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HeapValue;
import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.IgnoredReferenceMatcher;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import com.networkbench.agent.impl.kshark.LibraryLeakReferenceMatcher;
import com.networkbench.agent.impl.kshark.OnAnalysisProgressListener;
import com.networkbench.agent.impl.kshark.PrimitiveType;
import com.networkbench.agent.impl.kshark.ReferenceMatcher;
import com.networkbench.agent.impl.kshark.ReferencePattern;
import com.networkbench.agent.impl.kshark.ValueHolder;
import com.networkbench.agent.impl.kshark.internal.PathFinder;
import com.networkbench.agent.impl.kshark.internal.ReferencePathNode;
import com.networkbench.agent.impl.kshark.internal.hppc.LongScatterSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35393l0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class PathFinder {
    private final int SAME_INSTANCE_THRESHOLD;
    private final Map<String, Map<String, ReferenceMatcher>> fieldNameByClassName;
    private final HeapGraph graph;
    private Map<Long, Short> instanceCountMap;
    private final Map<String, ReferenceMatcher> jniGlobalReferenceMatchers;
    private final OnAnalysisProgressListener listener;
    private final Map<String, Map<String, ReferenceMatcher>> staticFieldNameByClassName;
    private final Map<String, ReferenceMatcher> threadNameReferenceMatchers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InstanceRefField {
        private final long declaringClassId;

        @NotNull
        private final String fieldName;
        private final long refObjectId;

        public InstanceRefField(long j11, long j12, @NotNull String fieldName) {
            C35645f0.m144277q(fieldName, "fieldName");
            this.declaringClassId = j11;
            this.refObjectId = j12;
            this.fieldName = fieldName;
        }

        public final long getDeclaringClassId() {
            return this.declaringClassId;
        }

        @NotNull
        public final String getFieldName() {
            return this.fieldName;
        }

        public final long getRefObjectId() {
            return this.refObjectId;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PathFindingResults {

        @Nullable
        private final DominatorTree dominatorTree;

        @NotNull
        private final List<ReferencePathNode> pathsToLeakingObjects;

        /* JADX WARN: Multi-variable type inference failed */
        public PathFindingResults(@NotNull List<? extends ReferencePathNode> pathsToLeakingObjects, @Nullable DominatorTree dominatorTree) {
            C35645f0.m144277q(pathsToLeakingObjects, "pathsToLeakingObjects");
            this.pathsToLeakingObjects = pathsToLeakingObjects;
            this.dominatorTree = dominatorTree;
        }

        @Nullable
        public final DominatorTree getDominatorTree() {
            return this.dominatorTree;
        }

        @NotNull
        public final List<ReferencePathNode> getPathsToLeakingObjects() {
            return this.pathsToLeakingObjects;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class State {
        private final boolean computeRetainedHeapSize;
        private final long javaLangObjectId;

        @NotNull
        private final LongScatterSet leakingObjectIds;
        private final int sizeOfObjectInstances;

        @NotNull
        private final Deque<ReferencePathNode> toVisitLastQueue;

        @NotNull
        private final LongScatterSet toVisitLastSet;

        @NotNull
        private final Deque<ReferencePathNode> toVisitQueue;

        @NotNull
        private final LongScatterSet toVisitSet;

        @NotNull
        private final VisitTracker visitTracker;
        private boolean visitingLast;

        public State(@NotNull LongScatterSet leakingObjectIds, int i11, boolean z11, long j11, int i12) {
            C35645f0.m144277q(leakingObjectIds, "leakingObjectIds");
            this.leakingObjectIds = leakingObjectIds;
            this.sizeOfObjectInstances = i11;
            this.computeRetainedHeapSize = z11;
            this.javaLangObjectId = j11;
            this.toVisitQueue = new ArrayDeque();
            this.toVisitLastQueue = new ArrayDeque();
            this.toVisitSet = new LongScatterSet(0, 1, null);
            this.toVisitLastSet = new LongScatterSet(0, 1, null);
            this.visitTracker = z11 ? new VisitTracker.Dominated(i12) : new VisitTracker.Visited(i12);
        }

        public final boolean getComputeRetainedHeapSize() {
            return this.computeRetainedHeapSize;
        }

        public final long getJavaLangObjectId() {
            return this.javaLangObjectId;
        }

        @NotNull
        public final LongScatterSet getLeakingObjectIds() {
            return this.leakingObjectIds;
        }

        public final boolean getQueuesNotEmpty() {
            return (this.toVisitQueue.isEmpty() && this.toVisitLastQueue.isEmpty()) ? false : true;
        }

        public final int getSizeOfObjectInstances() {
            return this.sizeOfObjectInstances;
        }

        @NotNull
        public final Deque<ReferencePathNode> getToVisitLastQueue() {
            return this.toVisitLastQueue;
        }

        @NotNull
        public final LongScatterSet getToVisitLastSet() {
            return this.toVisitLastSet;
        }

        @NotNull
        public final Deque<ReferencePathNode> getToVisitQueue() {
            return this.toVisitQueue;
        }

        @NotNull
        public final LongScatterSet getToVisitSet() {
            return this.toVisitSet;
        }

        @NotNull
        public final VisitTracker getVisitTracker() {
            return this.visitTracker;
        }

        public final boolean getVisitingLast() {
            return this.visitingLast;
        }

        public final void setVisitingLast(boolean z11) {
            this.visitingLast = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class VisitTracker {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Dominated extends VisitTracker {

            @NotNull
            private final DominatorTree dominatorTree;

            public Dominated(int i11) {
                super(null);
                this.dominatorTree = new DominatorTree(i11);
            }

            @NotNull
            public final DominatorTree getDominatorTree() {
                return this.dominatorTree;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.PathFinder.VisitTracker
            public boolean visited(long j11, long j12) {
                return this.dominatorTree.updateDominated(j11, j12);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Visited extends VisitTracker {
            private final LongScatterSet visitedSet;

            public Visited(int i11) {
                super(null);
                this.visitedSet = new LongScatterSet(i11);
            }

            @Override // com.networkbench.agent.impl.kshark.internal.PathFinder.VisitTracker
            public boolean visited(long j11, long j12) {
                return !this.visitedSet.add(j11);
            }
        }

        private VisitTracker() {
        }

        public abstract boolean visited(long j11, long j12);

        public /* synthetic */ VisitTracker(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final int determineSizeOfObjectInstances(HeapObject.HeapClass heapClass, HeapGraph heapGraph) {
        if (heapClass != null) {
            int fieldsByteSize = heapClass.readFieldsByteSize();
            int identifierByteSize = heapGraph.getIdentifierByteSize() + PrimitiveType.INT.getByteSize();
            if (fieldsByteSize == identifierByteSize) {
                return identifierByteSize;
            }
        }
        return 0;
    }

    @NotNull
    public final PathFindingResults findPathsFromGcRoots(@NotNull Set<Long> leakingObjectIds, boolean z11) {
        C35645f0.m144277q(leakingObjectIds, "leakingObjectIds");
        this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.FINDING_PATHS_TO_RETAINED_OBJECTS);
        HeapObject.HeapClass heapClassFindClassByName = this.graph.findClassByName("java.lang.Object");
        return findPathsFromGcRoots(new State(toLongScatterSet(leakingObjectIds), determineSizeOfObjectInstances(heapClassFindClassByName, this.graph), z11, heapClassFindClassByName != null ? heapClassFindClassByName.getObjectId() : -1L, C41577u.m168385u(this.graph.getInstanceCount() / 2, 4)));
    }

    public PathFinder(@NotNull HeapGraph graph, @NotNull OnAnalysisProgressListener listener, @NotNull List<? extends ReferenceMatcher> referenceMatchers) {
        C35645f0.m144277q(graph, "graph");
        C35645f0.m144277q(listener, "listener");
        C35645f0.m144277q(referenceMatchers, "referenceMatchers");
        this.graph = graph;
        this.listener = listener;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList<ReferenceMatcher> arrayList = new ArrayList();
        for (Object obj : referenceMatchers) {
            ReferenceMatcher referenceMatcher = (ReferenceMatcher) obj;
            if ((referenceMatcher instanceof IgnoredReferenceMatcher) || ((referenceMatcher instanceof LibraryLeakReferenceMatcher) && ((LibraryLeakReferenceMatcher) referenceMatcher).getPatternApplies().invoke(this.graph).booleanValue())) {
                arrayList.add(obj);
            }
        }
        for (ReferenceMatcher referenceMatcher2 : arrayList) {
            ReferencePattern pattern = referenceMatcher2.getPattern();
            if (pattern instanceof ReferencePattern.JavaLocalPattern) {
                linkedHashMap3.put(((ReferencePattern.JavaLocalPattern) pattern).getThreadName(), referenceMatcher2);
            } else if (pattern instanceof ReferencePattern.StaticFieldPattern) {
                ReferencePattern.StaticFieldPattern staticFieldPattern = (ReferencePattern.StaticFieldPattern) pattern;
                Map linkedHashMap5 = (Map) linkedHashMap2.get(staticFieldPattern.getClassName());
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap2.put(staticFieldPattern.getClassName(), linkedHashMap5);
                }
                linkedHashMap5.put(staticFieldPattern.getFieldName(), referenceMatcher2);
            } else if (pattern instanceof ReferencePattern.InstanceFieldPattern) {
                ReferencePattern.InstanceFieldPattern instanceFieldPattern = (ReferencePattern.InstanceFieldPattern) pattern;
                Map linkedHashMap6 = (Map) linkedHashMap.get(instanceFieldPattern.getClassName());
                if (linkedHashMap6 == null) {
                    linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap.put(instanceFieldPattern.getClassName(), linkedHashMap6);
                }
                linkedHashMap6.put(instanceFieldPattern.getFieldName(), referenceMatcher2);
            } else if (pattern instanceof ReferencePattern.NativeGlobalVariablePattern) {
                linkedHashMap4.put(((ReferencePattern.NativeGlobalVariablePattern) pattern).getClassName(), referenceMatcher2);
            }
        }
        this.fieldNameByClassName = linkedHashMap;
        this.staticFieldNameByClassName = linkedHashMap2;
        this.threadNameReferenceMatchers = linkedHashMap3;
        this.jniGlobalReferenceMatchers = linkedHashMap4;
        this.SAME_INSTANCE_THRESHOLD = 1024;
        this.instanceCountMap = new LinkedHashMap();
    }

    private final List<HeapObject.HeapClass> classHierarchyWithoutJavaLangObject(HeapObject.HeapClass heapClass, long j11) {
        ArrayList arrayList = new ArrayList();
        while (heapClass != null && heapClass.getObjectId() != j11) {
            arrayList.add(heapClass);
            heapClass = heapClass.getSuperclass();
        }
        return arrayList;
    }

    private final void enqueueGcRoots(final State state) throws IllegalArgumentException {
        ReferenceMatcher referenceMatcher;
        List<Pair<HeapObject, GcRoot>> listSortedGcRoots = sortedGcRoots();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it = listSortedGcRoots.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            HeapObject heapObject = (HeapObject) pair.component1();
            GcRoot gcRoot = (GcRoot) pair.component2();
            if (gcRoot instanceof GcRoot.ThreadObject) {
                Integer numValueOf = Integer.valueOf(((GcRoot.ThreadObject) gcRoot).getThreadSerialNumber());
                HeapObject.HeapInstance asInstance = heapObject.getAsInstance();
                if (asInstance == null) {
                    C35645f0.m144253L();
                }
                linkedHashMap2.put(numValueOf, C35632j1.m144207a(asInstance, gcRoot));
                enqueue(state, new ReferencePathNode.RootNode.NormalRootNode(gcRoot.getId(), gcRoot));
            } else if (gcRoot instanceof GcRoot.JavaFrame) {
                Pair pair2 = (Pair) linkedHashMap2.get(Integer.valueOf(((GcRoot.JavaFrame) gcRoot).getThreadSerialNumber()));
                if (pair2 == null) {
                    enqueue(state, new ReferencePathNode.RootNode.NormalRootNode(gcRoot.getId(), gcRoot));
                } else {
                    final HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) pair2.component1();
                    GcRoot.ThreadObject threadObject = (GcRoot.ThreadObject) pair2.component2();
                    String strInvoke = (String) linkedHashMap.get(heapInstance);
                    if (strInvoke == null) {
                        strInvoke = new InterfaceC39199a<String>() { // from class: com.networkbench.agent.impl.kshark.internal.PathFinder$enqueueGcRoots$$inlined$forEach$lambda$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // q50.InterfaceC39199a
                            @NotNull
                            public final String invoke() {
                                String asJavaString;
                                HeapValue value;
                                HeapField heapField = heapInstance.get(C35661n0.m144339d(Thread.class), "name");
                                if (heapField == null || (value = heapField.getValue()) == null || (asJavaString = value.readAsJavaString()) == null) {
                                    asJavaString = "";
                                }
                                linkedHashMap.put(heapInstance, asJavaString);
                                return asJavaString;
                            }
                        }.invoke();
                    }
                    ReferenceMatcher referenceMatcher2 = this.threadNameReferenceMatchers.get(strInvoke);
                    if (!(referenceMatcher2 instanceof IgnoredReferenceMatcher)) {
                        ReferencePathNode.RootNode.NormalRootNode normalRootNode = new ReferencePathNode.RootNode.NormalRootNode(threadObject.getId(), gcRoot);
                        LeakTraceReference.ReferenceType referenceType = LeakTraceReference.ReferenceType.LOCAL;
                        enqueue(state, referenceMatcher2 instanceof LibraryLeakReferenceMatcher ? new ReferencePathNode.ChildNode.LibraryLeakChildNode(gcRoot.getId(), normalRootNode, referenceType, "", (LibraryLeakReferenceMatcher) referenceMatcher2, 0L, 32, null) : new ReferencePathNode.ChildNode.NormalNode(gcRoot.getId(), normalRootNode, referenceType, "", 0L, 16, null));
                    }
                }
            } else if (gcRoot instanceof GcRoot.JniGlobal) {
                if (heapObject instanceof HeapObject.HeapClass) {
                    referenceMatcher = this.jniGlobalReferenceMatchers.get(((HeapObject.HeapClass) heapObject).getName());
                } else if (heapObject instanceof HeapObject.HeapInstance) {
                    referenceMatcher = this.jniGlobalReferenceMatchers.get(((HeapObject.HeapInstance) heapObject).getInstanceClassName());
                } else if (heapObject instanceof HeapObject.HeapObjectArray) {
                    referenceMatcher = this.jniGlobalReferenceMatchers.get(((HeapObject.HeapObjectArray) heapObject).getArrayClassName());
                } else {
                    if (!(heapObject instanceof HeapObject.HeapPrimitiveArray)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    referenceMatcher = this.jniGlobalReferenceMatchers.get(((HeapObject.HeapPrimitiveArray) heapObject).getArrayClassName());
                }
                if (!(referenceMatcher instanceof IgnoredReferenceMatcher)) {
                    if (referenceMatcher instanceof LibraryLeakReferenceMatcher) {
                        enqueue(state, new ReferencePathNode.RootNode.LibraryLeakRootNode(gcRoot.getId(), gcRoot, (LibraryLeakReferenceMatcher) referenceMatcher));
                    } else {
                        enqueue(state, new ReferencePathNode.RootNode.NormalRootNode(gcRoot.getId(), gcRoot));
                    }
                }
            } else {
                enqueue(state, new ReferencePathNode.RootNode.NormalRootNode(gcRoot.getId(), gcRoot));
            }
        }
    }

    private final List<Pair<HeapObject, GcRoot>> sortedGcRoots() {
        final PathFinder$sortedGcRoots$rootClassName$1 pathFinder$sortedGcRoots$rootClassName$1 = new InterfaceC39210l<HeapObject, String>() { // from class: com.networkbench.agent.impl.kshark.internal.PathFinder$sortedGcRoots$rootClassName$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final String invoke(@NotNull HeapObject graphObject) {
                C35645f0.m144277q(graphObject, "graphObject");
                if (graphObject instanceof HeapObject.HeapClass) {
                    return ((HeapObject.HeapClass) graphObject).getName();
                }
                if (graphObject instanceof HeapObject.HeapInstance) {
                    return ((HeapObject.HeapInstance) graphObject).getInstanceClassName();
                }
                if (graphObject instanceof HeapObject.HeapObjectArray) {
                    return ((HeapObject.HeapObjectArray) graphObject).getArrayClassName();
                }
                if (graphObject instanceof HeapObject.HeapPrimitiveArray) {
                    return ((HeapObject.HeapPrimitiveArray) graphObject).getArrayClassName();
                }
                throw new NoWhenBranchMatchedException();
            }
        };
        List<GcRoot> gcRoots = this.graph.getGcRoots();
        ArrayList<GcRoot> arrayList = new ArrayList();
        for (Object obj : gcRoots) {
            if (this.graph.objectExists(((GcRoot) obj).getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        for (GcRoot gcRoot : arrayList) {
            arrayList2.add(C35632j1.m144207a(this.graph.findObjectById(gcRoot.getId()), gcRoot));
        }
        return C35411r0.m143409z5(arrayList2, new Comparator<Pair<? extends HeapObject, ? extends GcRoot>>() { // from class: com.networkbench.agent.impl.kshark.internal.PathFinder.sortedGcRoots.3
            @Override // java.util.Comparator
            public final int compare(Pair<? extends HeapObject, ? extends GcRoot> pair, Pair<? extends HeapObject, ? extends GcRoot> pair2) {
                HeapObject heapObjectComponent1 = pair.component1();
                GcRoot gcRootComponent2 = pair.component2();
                HeapObject heapObjectComponent12 = pair2.component1();
                String name = pair2.component2().getClass().getName();
                String name2 = gcRootComponent2.getClass().getName();
                C35645f0.m144268h(name2, "root1::class.java.name");
                int iCompareTo = name.compareTo(name2);
                return iCompareTo != 0 ? iCompareTo : ((String) pathFinder$sortedGcRoots$rootClassName$1.invoke(heapObjectComponent1)).compareTo((String) pathFinder$sortedGcRoots$rootClassName$1.invoke(heapObjectComponent12));
            }
        });
    }

    private final LongScatterSet toLongScatterSet(Set<Long> set) {
        LongScatterSet longScatterSet = new LongScatterSet(0, 1, null);
        longScatterSet.ensureCapacity(set.size());
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            longScatterSet.add(((Number) it.next()).longValue());
        }
        return longScatterSet;
    }

    private final void visitClassRecord(State state, HeapObject.HeapClass heapClass, ReferencePathNode referencePathNode) throws IllegalArgumentException {
        ReferencePathNode libraryLeakChildNode;
        Map<String, ReferenceMatcher> mapM142667z = this.staticFieldNameByClassName.get(heapClass.getName());
        if (mapM142667z == null) {
            mapM142667z = C35391k1.m142667z();
        }
        for (HeapField heapField : heapClass.readStaticFields()) {
            if (heapField.getValue().isNonNullReference()) {
                String name = heapField.getName();
                if (!C35645f0.m144267g(name, "$staticOverhead") && !C35645f0.m144267g(name, "$classOverhead")) {
                    ValueHolder holder = heapField.getValue().getHolder();
                    if (holder == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.ValueHolder.ReferenceHolder");
                    }
                    long value = ((ValueHolder.ReferenceHolder) holder).getValue();
                    ReferenceMatcher referenceMatcher = mapM142667z.get(name);
                    if (referenceMatcher == null) {
                        libraryLeakChildNode = new ReferencePathNode.ChildNode.NormalNode(value, referencePathNode, LeakTraceReference.ReferenceType.STATIC_FIELD, name, 0L, 16, null);
                    } else if (referenceMatcher instanceof LibraryLeakReferenceMatcher) {
                        libraryLeakChildNode = new ReferencePathNode.ChildNode.LibraryLeakChildNode(value, referencePathNode, LeakTraceReference.ReferenceType.STATIC_FIELD, name, (LibraryLeakReferenceMatcher) referenceMatcher, 0L, 32, null);
                    } else {
                        if (!(referenceMatcher instanceof IgnoredReferenceMatcher)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        libraryLeakChildNode = null;
                    }
                    if (libraryLeakChildNode != null) {
                        enqueue(state, libraryLeakChildNode);
                    }
                }
            }
        }
    }

    private final void visitInstance(State state, HeapObject.HeapInstance heapInstance, ReferencePathNode referencePathNode) throws IllegalArgumentException {
        ReferencePathNode libraryLeakChildNode;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<HeapObject.HeapClass> it = heapInstance.getInstanceClass().getClassHierarchy().iterator();
        while (it.hasNext()) {
            Map<String, ReferenceMatcher> map = this.fieldNameByClassName.get(it.next().getName());
            if (map != null) {
                for (Map.Entry<String, ReferenceMatcher> entry : map.entrySet()) {
                    String key = entry.getKey();
                    ReferenceMatcher value = entry.getValue();
                    if (!linkedHashMap.containsKey(key)) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        List<InstanceRefField> allNonNullFieldsOfReferenceType = readAllNonNullFieldsOfReferenceType(heapInstance, classHierarchyWithoutJavaLangObject(heapInstance.getInstanceClass(), state.getJavaLangObjectId()));
        if (allNonNullFieldsOfReferenceType.size() > 1) {
            C35393l0.m142678r0(allNonNullFieldsOfReferenceType, new Comparator<T>() { // from class: com.networkbench.agent.impl.kshark.internal.PathFinder$visitInstance$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    return C3132g.m5184l(((PathFinder.InstanceRefField) t11).getFieldName(), ((PathFinder.InstanceRefField) t12).getFieldName());
                }
            });
        }
        for (InstanceRefField instanceRefField : allNonNullFieldsOfReferenceType) {
            ReferenceMatcher referenceMatcher = (ReferenceMatcher) linkedHashMap.get(instanceRefField.getFieldName());
            if (referenceMatcher == null) {
                libraryLeakChildNode = new ReferencePathNode.ChildNode.NormalNode(instanceRefField.getRefObjectId(), referencePathNode, LeakTraceReference.ReferenceType.INSTANCE_FIELD, instanceRefField.getFieldName(), instanceRefField.getDeclaringClassId());
            } else if (referenceMatcher instanceof LibraryLeakReferenceMatcher) {
                libraryLeakChildNode = new ReferencePathNode.ChildNode.LibraryLeakChildNode(instanceRefField.getRefObjectId(), referencePathNode, LeakTraceReference.ReferenceType.INSTANCE_FIELD, instanceRefField.getFieldName(), (LibraryLeakReferenceMatcher) referenceMatcher, instanceRefField.getDeclaringClassId());
            } else {
                if (!(referenceMatcher instanceof IgnoredReferenceMatcher)) {
                    throw new NoWhenBranchMatchedException();
                }
                libraryLeakChildNode = null;
            }
            if (libraryLeakChildNode != null) {
                enqueue(state, libraryLeakChildNode);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void enqueue(State state, ReferencePathNode referencePathNode) throws IllegalArgumentException {
        boolean z11;
        long objectId = 0;
        if (referencePathNode.getObjectId() != 0) {
            if (!state.getVisitingLast() && !(referencePathNode instanceof ReferencePathNode.LibraryLeakNode) && (!(referencePathNode instanceof ReferencePathNode.RootNode) || !(((ReferencePathNode.RootNode) referencePathNode).getGcRoot() instanceof GcRoot.ThreadObject))) {
                if (referencePathNode instanceof ReferencePathNode.ChildNode.NormalNode) {
                    ReferencePathNode.ChildNode.NormalNode normalNode = (ReferencePathNode.ChildNode.NormalNode) referencePathNode;
                    if (!(normalNode.getParent() instanceof ReferencePathNode.RootNode) || !(((ReferencePathNode.RootNode) normalNode.getParent()).getGcRoot() instanceof GcRoot.JavaFrame)) {
                    }
                }
                z11 = false;
            } else {
                z11 = true;
            }
            if (!(referencePathNode instanceof ReferencePathNode.RootNode)) {
                objectId = ((ReferencePathNode.ChildNode) referencePathNode).getParent().getObjectId();
            }
            boolean zVisited = state.getVisitTracker().visited(referencePathNode.getObjectId(), objectId);
            if (zVisited && (z11 || state.getToVisitSet().contains(referencePathNode.getObjectId()) || !state.getToVisitLastSet().contains(referencePathNode.getObjectId()))) {
                return;
            }
            if (zVisited) {
                state.getToVisitQueue().add(referencePathNode);
                state.getToVisitSet().add(referencePathNode.getObjectId());
                for (ReferencePathNode referencePathNode2 : state.getToVisitLastQueue()) {
                    if (referencePathNode2.getObjectId() == referencePathNode.getObjectId()) {
                        state.getToVisitLastQueue().remove(referencePathNode2);
                        state.getToVisitLastSet().remove(referencePathNode.getObjectId());
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            if (!state.getLeakingObjectIds().contains(referencePathNode.getObjectId())) {
                HeapObject heapObjectFindObjectById = this.graph.findObjectById(referencePathNode.getObjectId());
                if (!(heapObjectFindObjectById instanceof HeapObject.HeapClass)) {
                    if (heapObjectFindObjectById instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObjectFindObjectById;
                        if (heapInstance.isPrimitiveWrapper() || C35645f0.m144267g(heapInstance.getInstanceClassName(), "java.lang.String") || heapInstance.getInstanceClass().getInstanceByteSize() <= state.getSizeOfObjectInstances()) {
                            return;
                        }
                        for (HeapObject.HeapClass heapClass : heapInstance.getInstanceClass().getClassHierarchy()) {
                            if (heapClass.getObjectId() != state.getJavaLangObjectId() && heapClass.getHasReferenceInstanceFields()) {
                                if (isOverThresholdInstance(heapInstance)) {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    if (heapObjectFindObjectById instanceof HeapObject.HeapObjectArray) {
                        if (PathFinderKt.isSkippablePrimitiveWrapperArray((HeapObject.HeapObjectArray) heapObjectFindObjectById)) {
                            return;
                        }
                    } else if (heapObjectFindObjectById instanceof HeapObject.HeapPrimitiveArray) {
                        return;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (z11) {
                state.getToVisitLastQueue().add(referencePathNode);
                state.getToVisitLastSet().add(referencePathNode.getObjectId());
            } else {
                state.getToVisitQueue().add(referencePathNode);
                state.getToVisitSet().add(referencePathNode.getObjectId());
            }
        }
    }

    private final int getRecordSize(HeapGraph heapGraph, HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord) {
        int type = fieldRecord.getType();
        if (type == 2) {
            return heapGraph.getIdentifierByteSize();
        }
        if (type == PrimitiveType.BOOLEAN.getHprofType()) {
            return 1;
        }
        if (type == PrimitiveType.CHAR.getHprofType()) {
            return 2;
        }
        if (type == PrimitiveType.FLOAT.getHprofType()) {
            return 4;
        }
        if (type == PrimitiveType.DOUBLE.getHprofType()) {
            return 8;
        }
        if (type == PrimitiveType.BYTE.getHprofType()) {
            return 1;
        }
        if (type == PrimitiveType.SHORT.getHprofType()) {
            return 2;
        }
        if (type == PrimitiveType.INT.getHprofType()) {
            return 4;
        }
        if (type == PrimitiveType.LONG.getHprofType()) {
            return 8;
        }
        throw new IllegalStateException("Unknown type " + fieldRecord.getType());
    }

    private final boolean isOverThresholdInstance(HeapObject.HeapInstance heapInstance) {
        if (!C36670g0.m149884J2(heapInstance.getInstanceClassName(), "java.util", false, 2, null) && !C36670g0.m149884J2(heapInstance.getInstanceClassName(), "android.util", false, 2, null) && !C36670g0.m149884J2(heapInstance.getInstanceClassName(), "java.lang.String", false, 2, null)) {
            Short sh2 = this.instanceCountMap.get(Long.valueOf(heapInstance.getInstanceClassId()));
            if (sh2 == null) {
                sh2 = (short) 0;
            }
            if (sh2.shortValue() < this.SAME_INSTANCE_THRESHOLD) {
                this.instanceCountMap.put(Long.valueOf(heapInstance.getInstanceClassId()), Short.valueOf((short) (sh2.shortValue() + 1)));
            }
            if (sh2.shortValue() >= this.SAME_INSTANCE_THRESHOLD) {
                return true;
            }
        }
        return false;
    }

    private final ReferencePathNode poll(State state) {
        if (!state.getVisitingLast() && !state.getToVisitQueue().isEmpty()) {
            ReferencePathNode removedNode = state.getToVisitQueue().poll();
            state.getToVisitSet().remove(removedNode.getObjectId());
            C35645f0.m144268h(removedNode, "removedNode");
            return removedNode;
        }
        state.setVisitingLast(true);
        ReferencePathNode removedNode2 = state.getToVisitLastQueue().poll();
        state.getToVisitLastSet().remove(removedNode2.getObjectId());
        C35645f0.m144268h(removedNode2, "removedNode");
        return removedNode2;
    }

    private final List<InstanceRefField> readAllNonNullFieldsOfReferenceType(HeapObject.HeapInstance heapInstance, List<HeapObject.HeapClass> list) {
        HeapGraph graph = heapInstance.getGraph();
        ArrayList arrayList = new ArrayList();
        FieldIdReader fieldIdReader = null;
        int recordSize = 0;
        for (HeapObject.HeapClass heapClass : list) {
            for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord : heapClass.readRecordFields()) {
                if (fieldRecord.getType() != 2) {
                    recordSize += getRecordSize(graph, fieldRecord);
                } else {
                    if (fieldIdReader == null) {
                        fieldIdReader = new FieldIdReader(heapInstance.readRecord(), graph.getIdentifierByteSize());
                    }
                    fieldIdReader.skipBytes(recordSize);
                    long id2 = fieldIdReader.readId();
                    if (id2 != 0) {
                        arrayList.add(new InstanceRefField(heapClass.getObjectId(), id2, heapClass.instanceFieldName(fieldRecord)));
                    }
                    recordSize = 0;
                }
            }
        }
        return arrayList;
    }

    private final void visitObjectArray(State state, HeapObject.HeapObjectArray heapObjectArray, ReferencePathNode referencePathNode) throws IllegalArgumentException {
        long[] elementIds = heapObjectArray.readRecord().getElementIds();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (long j11 : elementIds) {
            if (j11 != 0 && this.graph.objectExists(j11)) {
                arrayList.add(Long.valueOf(j11));
            }
        }
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            enqueue(state, new ReferencePathNode.ChildNode.NormalNode(((Number) obj).longValue(), referencePathNode, LeakTraceReference.ReferenceType.ARRAY_ENTRY, String.valueOf(i11), 0L, 16, null));
            i11 = i12;
        }
    }

    private final PathFindingResults findPathsFromGcRoots(State state) throws IllegalArgumentException {
        enqueueGcRoots(state);
        ArrayList arrayList = new ArrayList();
        while (state.getQueuesNotEmpty()) {
            ReferencePathNode referencePathNodePoll = poll(state);
            if (state.getLeakingObjectIds().contains(referencePathNodePoll.getObjectId())) {
                arrayList.add(referencePathNodePoll);
                if (arrayList.size() == state.getLeakingObjectIds().size()) {
                    if (!state.getComputeRetainedHeapSize()) {
                        break;
                    }
                    this.listener.onAnalysisProgress(OnAnalysisProgressListener.Step.FINDING_DOMINATORS);
                }
            }
            HeapObject heapObjectFindObjectById = this.graph.findObjectById(referencePathNodePoll.getObjectId());
            if (heapObjectFindObjectById instanceof HeapObject.HeapClass) {
                visitClassRecord(state, (HeapObject.HeapClass) heapObjectFindObjectById, referencePathNodePoll);
            } else if (heapObjectFindObjectById instanceof HeapObject.HeapInstance) {
                visitInstance(state, (HeapObject.HeapInstance) heapObjectFindObjectById, referencePathNodePoll);
            } else if (heapObjectFindObjectById instanceof HeapObject.HeapObjectArray) {
                visitObjectArray(state, (HeapObject.HeapObjectArray) heapObjectFindObjectById, referencePathNodePoll);
            }
        }
        return new PathFindingResults(arrayList, state.getVisitTracker() instanceof VisitTracker.Dominated ? ((VisitTracker.Dominated) state.getVisitTracker()).getDominatorTree() : null);
    }
}
