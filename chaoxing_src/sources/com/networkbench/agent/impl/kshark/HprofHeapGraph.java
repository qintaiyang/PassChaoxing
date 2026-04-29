package com.networkbench.agent.impl.kshark;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.internal.FieldValuesReader;
import com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex;
import com.networkbench.agent.impl.kshark.internal.IndexedObject;
import com.networkbench.agent.impl.kshark.internal.LruCache;
import com.networkbench.agent.impl.kshark.internal.hppc.IntObjectPair;
import com.networkbench.agent.impl.kshark.internal.hppc.LongObjectPair;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.p721io.C35493b;
import kotlin.reflect.InterfaceC35725d;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.HttpUrl;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofHeapGraph implements CloseableHeapGraph {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static int INTERNAL_LRU_CACHE_SIZE = 3000;

    @NotNull
    private Map<Long, HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord> classMap;

    @NotNull
    private final GraphContext context;
    private final HprofHeader header;
    private final HprofInMemoryIndex index;
    private final HeapObject.HeapClass javaLangObjectClass;
    private final LruCache<Long, HprofRecord.HeapDumpRecord.ObjectRecord> objectCache;
    private final RandomAccessHprofReader reader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CloseableHeapGraph openHeapGraph$default(Companion companion, File file, ProguardMapping proguardMapping, Set set, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                proguardMapping = null;
            }
            if ((i11 & 2) != 0) {
                set = HprofIndex.Companion.defaultIndexedGcRootTags();
                C35645f0.m144268h(set, "HprofIndex.defaultIndexedGcRootTags()");
            }
            return companion.openHeapGraph(file, proguardMapping, (Set<? extends HprofRecordTag>) set);
        }

        @NotNull
        public final CloseableHeapGraph openHeapGraph(@NotNull File openHeapGraph, @Nullable ProguardMapping proguardMapping, @NotNull Set<? extends HprofRecordTag> indexedGcRootTypes) {
            C35645f0.m144277q(openHeapGraph, "$this$openHeapGraph");
            C35645f0.m144277q(indexedGcRootTypes, "indexedGcRootTypes");
            return openHeapGraph(new FileSourceProvider(openHeapGraph), proguardMapping, indexedGcRootTypes);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set<InterfaceC35725d<? extends GcRoot>> deprecatedDefaultIndexedGcRootTypes() {
            return C35424v1.m143446u(C35661n0.m144339d(GcRoot.JniGlobal.class), C35661n0.m144339d(GcRoot.JavaFrame.class), C35661n0.m144339d(GcRoot.JniLocal.class), C35661n0.m144339d(GcRoot.MonitorUsed.class), C35661n0.m144339d(GcRoot.NativeStack.class), C35661n0.m144339d(GcRoot.StickyClass.class), C35661n0.m144339d(GcRoot.ThreadBlock.class), C35661n0.m144339d(GcRoot.ThreadObject.class), C35661n0.m144339d(GcRoot.JniMonitor.class));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HeapGraph indexHprof$default(Companion companion, Hprof hprof, ProguardMapping proguardMapping, Set set, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                proguardMapping = null;
            }
            if ((i11 & 4) != 0) {
                set = companion.deprecatedDefaultIndexedGcRootTypes();
            }
            return companion.indexHprof(hprof, proguardMapping, set);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CloseableHeapGraph openHeapGraph$default(Companion companion, DualSourceProvider dualSourceProvider, ProguardMapping proguardMapping, Set set, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                proguardMapping = null;
            }
            if ((i11 & 2) != 0) {
                set = HprofIndex.Companion.defaultIndexedGcRootTags();
                C35645f0.m144268h(set, "HprofIndex.defaultIndexedGcRootTags()");
            }
            return companion.openHeapGraph(dualSourceProvider, proguardMapping, (Set<? extends HprofRecordTag>) set);
        }

        @InterfaceC35700o(message = "Replaced by HprofIndex.indexRecordsOf().openHeapGraph() or File.openHeapGraph()", replaceWith = @InterfaceC36765z0(expression = "HprofIndex.indexRecordsOf(hprof, proguardMapping, indexedGcRootTypes).openHeapGraph()", imports = {}))
        @NotNull
        public final HeapGraph indexHprof(@NotNull Hprof hprof, @Nullable ProguardMapping proguardMapping, @NotNull Set<? extends InterfaceC35725d<? extends GcRoot>> indexedGcRootTypes) {
            HprofRecordTag hprofRecordTag;
            C35645f0.m144277q(hprof, "hprof");
            C35645f0.m144277q(indexedGcRootTypes, "indexedGcRootTypes");
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(indexedGcRootTypes, 10));
            Iterator<T> it = indexedGcRootTypes.iterator();
            while (it.hasNext()) {
                InterfaceC35725d interfaceC35725d = (InterfaceC35725d) it.next();
                if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.Unknown.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_UNKNOWN;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.JniGlobal.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_JNI_GLOBAL;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.JniLocal.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_JNI_LOCAL;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.JavaFrame.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_JAVA_FRAME;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.NativeStack.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_NATIVE_STACK;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.StickyClass.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_STICKY_CLASS;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.ThreadBlock.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_THREAD_BLOCK;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.MonitorUsed.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_MONITOR_USED;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.ThreadObject.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_THREAD_OBJECT;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.InternedString.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_INTERNED_STRING;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.Finalizing.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_FINALIZING;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.Debugger.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_DEBUGGER;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.ReferenceCleanup.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_REFERENCE_CLEANUP;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.VmInternal.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_VM_INTERNAL;
                } else if (C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.JniMonitor.class))) {
                    hprofRecordTag = HprofRecordTag.ROOT_JNI_MONITOR;
                } else {
                    if (!C35645f0.m144267g(interfaceC35725d, C35661n0.m144339d(GcRoot.Unreachable.class))) {
                        throw new IllegalStateException(("Unknown root " + interfaceC35725d).toString());
                    }
                    hprofRecordTag = HprofRecordTag.ROOT_UNREACHABLE;
                }
                arrayList.add(hprofRecordTag);
            }
            CloseableHeapGraph closeableHeapGraphOpenHeapGraph = HprofIndex.Companion.indexRecordsOf(new FileSourceProvider(hprof.getFile()), hprof.getHeader(), proguardMapping, C35411r0.m143313f6(arrayList)).openHeapGraph();
            hprof.attachClosable(closeableHeapGraphOpenHeapGraph);
            return closeableHeapGraphOpenHeapGraph;
        }

        @NotNull
        public final CloseableHeapGraph openHeapGraph(@NotNull DualSourceProvider openHeapGraph, @Nullable ProguardMapping proguardMapping, @NotNull Set<? extends HprofRecordTag> indexedGcRootTypes) {
            C35645f0.m144277q(openHeapGraph, "$this$openHeapGraph");
            C35645f0.m144277q(indexedGcRootTypes, "indexedGcRootTypes");
            BufferedSource bufferedSourceOpenStreamingSource = openHeapGraph.openStreamingSource();
            try {
                HprofHeader headerOf = HprofHeader.Companion.parseHeaderOf(bufferedSourceOpenStreamingSource);
                C35493b.m143717a(bufferedSourceOpenStreamingSource, null);
                return HprofIndex.Companion.indexRecordsOf(openHeapGraph, headerOf, proguardMapping, indexedGcRootTypes).openHeapGraph();
            } finally {
            }
        }

        public final int getINTERNAL_LRU_CACHE_SIZE() {
            return HprofHeapGraph.INTERNAL_LRU_CACHE_SIZE;
        }

        public final void setINTERNAL_LRU_CACHE_SIZE(int i11) {
            HprofHeapGraph.INTERNAL_LRU_CACHE_SIZE = i11;
        }
    }

    public HprofHeapGraph(@NotNull HprofHeader header, @NotNull RandomAccessHprofReader reader, @NotNull HprofInMemoryIndex index) {
        C35645f0.m144277q(header, "header");
        C35645f0.m144277q(reader, "reader");
        C35645f0.m144277q(index, "index");
        this.header = header;
        this.reader = reader;
        this.index = index;
        this.context = new GraphContext();
        this.objectCache = new LruCache<>(INTERNAL_LRU_CACHE_SIZE);
        this.javaLangObjectClass = findClassByName("java.lang.Object");
        this.classMap = new LinkedHashMap();
    }

    private final <T extends HprofRecord.HeapDumpRecord.ObjectRecord> T readObjectRecord(long j11, IndexedObject indexedObject, final InterfaceC39210l<? super HprofRecordReader, ? extends T> interfaceC39210l) {
        T t11 = (T) this.objectCache.get(Long.valueOf(j11));
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) this.reader.readRecord(indexedObject.getPosition(), indexedObject.getRecordSize(), new InterfaceC39210l<HprofRecordReader, T>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph.readObjectRecord.1
            {
                super(1);
            }

            /* JADX WARN: Incorrect return type in method signature: (Lcom/networkbench/agent/impl/kshark/HprofRecordReader;)TT; */
            @Override // q50.InterfaceC39210l
            @NotNull
            public final HprofRecord.HeapDumpRecord.ObjectRecord invoke(@NotNull HprofRecordReader receiver) {
                C35645f0.m144277q(receiver, "$receiver");
                return (HprofRecord.HeapDumpRecord.ObjectRecord) interfaceC39210l.invoke(receiver);
            }
        });
        this.objectCache.put(Long.valueOf(j11), t12);
        return t12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeapObject wrapIndexedObject(int i11, IndexedObject indexedObject, long j11) {
        if (indexedObject instanceof IndexedObject.IndexedClass) {
            return new HeapObject.HeapClass(this, (IndexedObject.IndexedClass) indexedObject, j11, i11);
        }
        if (indexedObject instanceof IndexedObject.IndexedInstance) {
            return new HeapObject.HeapInstance(this, (IndexedObject.IndexedInstance) indexedObject, j11, i11);
        }
        if (indexedObject instanceof IndexedObject.IndexedObjectArray) {
            return new HeapObject.HeapObjectArray(this, (IndexedObject.IndexedObjectArray) indexedObject, j11, i11);
        }
        if (indexedObject instanceof IndexedObject.IndexedPrimitiveArray) {
            return new HeapObject.HeapPrimitiveArray(this, (IndexedObject.IndexedPrimitiveArray) indexedObject, j11, i11);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord> classDumpFields$shark(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        return this.index.getClassFieldsReader().classDumpFields(indexedClass);
    }

    public final boolean classDumpHasReferenceFields$shark(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        return this.index.getClassFieldsReader().classDumpHasReferenceFields(indexedClass);
    }

    @NotNull
    public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord> classDumpStaticFields$shark(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        return this.index.getClassFieldsReader().classDumpStaticFields(indexedClass);
    }

    @NotNull
    public final String className$shark(long j11) {
        String strClassName = this.index.className(j11);
        if (this.header.getVersion() == HprofVersion.ANDROID || !C36680l0.m150082A5(strClassName, '[', false, 2, null)) {
            return strClassName;
        }
        int iM150149X3 = C36680l0.m150149X3(strClassName, '[', 0, false, 6, null);
        int i11 = iM150149X3 + 1;
        String strM149940v2 = C36670g0.m149940v2(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, i11);
        char cCharAt = strClassName.charAt(i11);
        if (cCharAt == 'F') {
            return TypedValues.Custom.S_FLOAT + strM149940v2;
        }
        if (cCharAt == 'L') {
            StringBuilder sb2 = new StringBuilder();
            String strSubstring = strClassName.substring(iM150149X3 + 2, strClassName.length() - 1);
            C35645f0.m144268h(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb2.append(strSubstring);
            sb2.append(strM149940v2);
            return sb2.toString();
        }
        if (cCharAt == 'S') {
            return "short" + strM149940v2;
        }
        if (cCharAt == 'Z') {
            return TypedValues.Custom.S_BOOLEAN + strM149940v2;
        }
        if (cCharAt == 'I') {
            return "int" + strM149940v2;
        }
        if (cCharAt == 'J') {
            return "long" + strM149940v2;
        }
        switch (cCharAt) {
            case 'B':
                return "byte" + strM149940v2;
            case 'C':
                return "char" + strM149940v2;
            case 'D':
                return "double" + strM149940v2;
            default:
                throw new IllegalStateException(("Unexpected type char " + cCharAt).toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.reader.close();
    }

    @NotNull
    public final FieldValuesReader createFieldValuesReader$shark(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord record) {
        C35645f0.m144277q(record, "record");
        return new FieldValuesReader(record, getIdentifierByteSize());
    }

    @NotNull
    public final String fieldName$shark(long j11, @NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord) {
        C35645f0.m144277q(fieldRecord, "fieldRecord");
        return this.index.fieldName(j11, fieldRecord.getNameStringId());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HeapObject.HeapClass findClassByName(@NotNull String className) {
        String str;
        String string;
        Long lClassId;
        Object obj;
        C35645f0.m144277q(className, "className");
        if (this.header.getVersion() != HprofVersion.ANDROID) {
            str = className;
            int iM150104I3 = C36680l0.m150104I3(str, '[', 0, false, 6, null);
            if (iM150104I3 != -1) {
                int length = (str.length() - iM150104I3) / 2;
                String strSubstring = str.substring(0, iM150104I3);
                C35645f0.m144268h(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C36670g0.m149940v2("[", length));
                switch (strSubstring.hashCode()) {
                    case -1325958191:
                        if (!strSubstring.equals("double")) {
                            obj = 'L' + strSubstring + ';';
                            break;
                        } else {
                            obj = 'D';
                            break;
                        }
                    case 104431:
                        if (strSubstring.equals("int")) {
                            obj = 'I';
                            break;
                        }
                        break;
                    case 3039496:
                        if (strSubstring.equals("byte")) {
                            obj = 'B';
                            break;
                        }
                        break;
                    case 3052374:
                        if (strSubstring.equals("char")) {
                            obj = 'C';
                            break;
                        }
                        break;
                    case 3327612:
                        if (strSubstring.equals("long")) {
                            obj = 'J';
                            break;
                        }
                        break;
                    case 97526364:
                        if (strSubstring.equals(TypedValues.Custom.S_FLOAT)) {
                            obj = 'F';
                            break;
                        }
                        break;
                    case 109413500:
                        if (strSubstring.equals("short")) {
                            obj = 'S';
                            break;
                        }
                        break;
                }
                sb2.append(obj);
                string = sb2.toString();
            }
            lClassId = this.index.classId(string);
            if (lClassId != null) {
                return null;
            }
            HeapObject heapObjectFindObjectById = findObjectById(lClassId.longValue());
            if (heapObjectFindObjectById != null) {
                return (HeapObject.HeapClass) heapObjectFindObjectById;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HeapObject.HeapClass");
        }
        str = className;
        string = str;
        lClassId = this.index.classId(string);
        if (lClassId != null) {
        }
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @Nullable
    public HeapObject findObjectByIdOrNull(long j11) {
        HeapObject.HeapClass heapClass = this.javaLangObjectClass;
        if (heapClass != null && j11 == heapClass.getObjectId()) {
            return this.javaLangObjectClass;
        }
        IntObjectPair<IndexedObject> intObjectPairIndexedObjectOrNull = this.index.indexedObjectOrNull(j11);
        if (intObjectPairIndexedObjectOrNull != null) {
            return wrapIndexedObject(intObjectPairIndexedObjectOrNull.component1(), intObjectPairIndexedObjectOrNull.component2(), j11);
        }
        return null;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getClassCount() {
        return this.index.getClassCount();
    }

    @NotNull
    public final Map<Long, HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord> getClassMap() {
        return this.classMap;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public InterfaceC36625m<HeapObject.HeapClass> getClasses() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        return SequencesKt___SequencesKt.m149353N1(this.index.indexedClassSequence(), new InterfaceC39210l<LongObjectPair<? extends IndexedObject.IndexedClass>, HeapObject.HeapClass>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$classes$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ HeapObject.HeapClass invoke(LongObjectPair<? extends IndexedObject.IndexedClass> longObjectPair) {
                return invoke2((LongObjectPair<IndexedObject.IndexedClass>) longObjectPair);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final HeapObject.HeapClass invoke2(@NotNull LongObjectPair<IndexedObject.IndexedClass> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                IndexedObject.IndexedClass second = it.getSecond();
                HprofHeapGraph hprofHeapGraph = this.this$0;
                Ref.IntRef intRef2 = intRef;
                int i11 = intRef2.element;
                intRef2.element = i11 + 1;
                return new HeapObject.HeapClass(hprofHeapGraph, second, first, i11);
            }
        });
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public GraphContext getContext() {
        return this.context;
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public List<GcRoot> getGcRoots() {
        return this.index.gcRoots();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getIdentifierByteSize() {
        return this.header.getIdentifierByteSize();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getInstanceCount() {
        return this.index.getInstanceCount();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public InterfaceC36625m<HeapObject.HeapInstance> getInstances() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = getClassCount();
        return SequencesKt___SequencesKt.m149353N1(this.index.indexedInstanceSequence(), new InterfaceC39210l<LongObjectPair<? extends IndexedObject.IndexedInstance>, HeapObject.HeapInstance>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$instances$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ HeapObject.HeapInstance invoke(LongObjectPair<? extends IndexedObject.IndexedInstance> longObjectPair) {
                return invoke2((LongObjectPair<IndexedObject.IndexedInstance>) longObjectPair);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final HeapObject.HeapInstance invoke2(@NotNull LongObjectPair<IndexedObject.IndexedInstance> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                IndexedObject.IndexedInstance second = it.getSecond();
                HprofHeapGraph hprofHeapGraph = this.this$0;
                Ref.IntRef intRef2 = intRef;
                int i11 = intRef2.element;
                intRef2.element = i11 + 1;
                return new HeapObject.HeapInstance(hprofHeapGraph, second, first, i11);
            }
        });
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getObjectArrayCount() {
        return this.index.getObjectArrayCount();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public InterfaceC36625m<HeapObject.HeapObjectArray> getObjectArrays() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = getClassCount() + getInstanceCount();
        return SequencesKt___SequencesKt.m149353N1(this.index.indexedObjectArraySequence(), new InterfaceC39210l<LongObjectPair<? extends IndexedObject.IndexedObjectArray>, HeapObject.HeapObjectArray>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$objectArrays$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ HeapObject.HeapObjectArray invoke(LongObjectPair<? extends IndexedObject.IndexedObjectArray> longObjectPair) {
                return invoke2((LongObjectPair<IndexedObject.IndexedObjectArray>) longObjectPair);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final HeapObject.HeapObjectArray invoke2(@NotNull LongObjectPair<IndexedObject.IndexedObjectArray> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                IndexedObject.IndexedObjectArray second = it.getSecond();
                HprofHeapGraph hprofHeapGraph = this.this$0;
                Ref.IntRef intRef2 = intRef;
                int i11 = intRef2.element;
                intRef2.element = i11 + 1;
                return new HeapObject.HeapObjectArray(hprofHeapGraph, second, first, i11);
            }
        });
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public InterfaceC36625m<HeapObject> getObjects() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        return SequencesKt___SequencesKt.m149353N1(this.index.indexedObjectSequence(), new InterfaceC39210l<LongObjectPair<? extends IndexedObject>, HeapObject>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$objects$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final HeapObject invoke(@NotNull LongObjectPair<? extends IndexedObject> it) {
                C35645f0.m144277q(it, "it");
                HprofHeapGraph hprofHeapGraph = this.this$0;
                Ref.IntRef intRef2 = intRef;
                int i11 = intRef2.element;
                intRef2.element = i11 + 1;
                return hprofHeapGraph.wrapIndexedObject(i11, it.getSecond(), it.getFirst());
            }
        });
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getPrimitiveArrayCount() {
        return this.index.getPrimitiveArrayCount();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public InterfaceC36625m<HeapObject.HeapPrimitiveArray> getPrimitiveArrays() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = getClassCount() + getInstanceCount() + getObjectArrayCount();
        return SequencesKt___SequencesKt.m149353N1(this.index.indexedPrimitiveArraySequence(), new InterfaceC39210l<LongObjectPair<? extends IndexedObject.IndexedPrimitiveArray>, HeapObject.HeapPrimitiveArray>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$primitiveArrays$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ HeapObject.HeapPrimitiveArray invoke(LongObjectPair<? extends IndexedObject.IndexedPrimitiveArray> longObjectPair) {
                return invoke2((LongObjectPair<IndexedObject.IndexedPrimitiveArray>) longObjectPair);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final HeapObject.HeapPrimitiveArray invoke2(@NotNull LongObjectPair<IndexedObject.IndexedPrimitiveArray> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                IndexedObject.IndexedPrimitiveArray second = it.getSecond();
                HprofHeapGraph hprofHeapGraph = this.this$0;
                Ref.IntRef intRef2 = intRef;
                int i11 = intRef2.element;
                intRef2.element = i11 + 1;
                return new HeapObject.HeapPrimitiveArray(hprofHeapGraph, second, first, i11);
            }
        });
    }

    @NotNull
    public final String lruCacheStats() {
        return this.objectCache.toString();
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public boolean objectExists(long j11) {
        return this.index.objectIdIsIndexed(j11);
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord readClassDumpRecord$shark(long j11, @NotNull IndexedObject.IndexedClass indexedObject) {
        C35645f0.m144277q(indexedObject, "indexedObject");
        HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord classDumpRecord = this.classMap.get(Long.valueOf(j11));
        if (classDumpRecord != null) {
            return classDumpRecord;
        }
        HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord classDumpRecord2 = (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) readObjectRecord(j11, indexedObject, new InterfaceC39210l<HprofRecordReader, HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readClassDumpRecord$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord invoke(@NotNull HprofRecordReader receiver) {
                C35645f0.m144277q(receiver, "$receiver");
                return receiver.readClassDumpRecord();
            }
        });
        this.classMap.put(Long.valueOf(j11), classDumpRecord2);
        return classDumpRecord2;
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord readInstanceDumpRecord$shark(long j11, @NotNull IndexedObject.IndexedInstance indexedObject) {
        C35645f0.m144277q(indexedObject, "indexedObject");
        return (HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord) readObjectRecord(j11, indexedObject, new InterfaceC39210l<HprofRecordReader, HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readInstanceDumpRecord$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord invoke(@NotNull HprofRecordReader receiver) {
                C35645f0.m144277q(receiver, "$receiver");
                return receiver.readInstanceDumpRecord();
            }
        });
    }

    public final int readObjectArrayByteSize$shark(long j11, @NotNull IndexedObject.IndexedObjectArray indexedObject) {
        int iIntValue;
        int identifierByteSize;
        C35645f0.m144277q(indexedObject, "indexedObject");
        HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord objectArrayDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) this.objectCache.get(Long.valueOf(j11));
        if (objectArrayDumpRecord != null) {
            iIntValue = objectArrayDumpRecord.getElementIds().length;
            identifierByteSize = getIdentifierByteSize();
        } else {
            long position = indexedObject.getPosition() + getIdentifierByteSize();
            PrimitiveType primitiveType = PrimitiveType.INT;
            iIntValue = ((Number) this.reader.readRecord(position + primitiveType.getByteSize(), primitiveType.getByteSize(), new InterfaceC39210l<HprofRecordReader, Integer>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readObjectArrayByteSize$thinRecordSize$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Integer invoke(HprofRecordReader hprofRecordReader) {
                    return Integer.valueOf(invoke2(hprofRecordReader));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(@NotNull HprofRecordReader receiver) {
                    C35645f0.m144277q(receiver, "$receiver");
                    return receiver.readInt();
                }
            })).intValue();
            identifierByteSize = getIdentifierByteSize();
        }
        return iIntValue * identifierByteSize;
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord readObjectArrayDumpRecord$shark(long j11, @NotNull IndexedObject.IndexedObjectArray indexedObject) {
        C35645f0.m144277q(indexedObject, "indexedObject");
        return (HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) readObjectRecord(j11, indexedObject, new InterfaceC39210l<HprofRecordReader, HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readObjectArrayDumpRecord$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord invoke(@NotNull HprofRecordReader receiver) {
                C35645f0.m144277q(receiver, "$receiver");
                return receiver.readObjectArrayDumpRecord();
            }
        });
    }

    public final int readPrimitiveArrayByteSize$shark(long j11, @NotNull IndexedObject.IndexedPrimitiveArray indexedObject) {
        int iIntValue;
        int byteSize;
        C35645f0.m144277q(indexedObject, "indexedObject");
        HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord primitiveArrayDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord) this.objectCache.get(Long.valueOf(j11));
        if (primitiveArrayDumpRecord == null) {
            long position = indexedObject.getPosition() + getIdentifierByteSize();
            PrimitiveType primitiveType = PrimitiveType.INT;
            iIntValue = ((Number) this.reader.readRecord(position + primitiveType.getByteSize(), primitiveType.getByteSize(), new InterfaceC39210l<HprofRecordReader, Integer>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readPrimitiveArrayByteSize$size$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Integer invoke(HprofRecordReader hprofRecordReader) {
                    return Integer.valueOf(invoke2(hprofRecordReader));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(@NotNull HprofRecordReader receiver) {
                    C35645f0.m144277q(receiver, "$receiver");
                    return receiver.readInt();
                }
            })).intValue();
            byteSize = indexedObject.getPrimitiveType().getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.BOOLEAN.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.CHAR.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.FLOAT.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.DOUBLE.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.BYTE.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.SHORT.getByteSize();
        } else if (primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump) {
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.INT.getByteSize();
        } else {
            if (!(primitiveArrayDumpRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump)) {
                throw new NoWhenBranchMatchedException();
            }
            iIntValue = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump) primitiveArrayDumpRecord).getArray().length;
            byteSize = PrimitiveType.LONG.getByteSize();
        }
        return iIntValue * byteSize;
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord readPrimitiveArrayDumpRecord$shark(long j11, @NotNull IndexedObject.IndexedPrimitiveArray indexedObject) {
        C35645f0.m144277q(indexedObject, "indexedObject");
        return (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord) readObjectRecord(j11, indexedObject, new InterfaceC39210l<HprofRecordReader, HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord>() { // from class: com.networkbench.agent.impl.kshark.HprofHeapGraph$readPrimitiveArrayDumpRecord$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord invoke(@NotNull HprofRecordReader receiver) {
                C35645f0.m144277q(receiver, "$receiver");
                return receiver.readPrimitiveArrayDumpRecord();
            }
        });
    }

    public final void setClassMap(@NotNull Map<Long, HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord> map) {
        C35645f0.m144277q(map, "<set-?>");
        this.classMap = map;
    }

    @NotNull
    public final String staticFieldName$shark(long j11, @NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord fieldRecord) {
        C35645f0.m144277q(fieldRecord, "fieldRecord");
        return this.index.fieldName(j11, fieldRecord.getNameStringId());
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public HeapObject findObjectById(long j11) {
        HeapObject heapObjectFindObjectByIdOrNull = findObjectByIdOrNull(j11);
        if (heapObjectFindObjectByIdOrNull != null) {
            return heapObjectFindObjectByIdOrNull;
        }
        throw new IllegalArgumentException("Object id " + j11 + " not found in heap dump.");
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    @NotNull
    public HeapObject findObjectByIndex(int i11) {
        boolean z11;
        int objectCount = getObjectCount();
        if (i11 >= 0 && objectCount > i11) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            LongObjectPair<IndexedObject> longObjectPairObjectAtIndex = this.index.objectAtIndex(i11);
            return wrapIndexedObject(i11, longObjectPairObjectAtIndex.component2(), longObjectPairObjectAtIndex.component1());
        }
        throw new IllegalArgumentException((i11 + " should be in range [0, " + getObjectCount() + '[').toString());
    }

    @Override // com.networkbench.agent.impl.kshark.HeapGraph
    public int getObjectCount() {
        return getClassCount() + getInstanceCount() + getObjectArrayCount() + getPrimitiveArrayCount();
    }
}
