package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.ValueHolder;
import com.networkbench.agent.impl.kshark.internal.FieldValuesReader;
import com.networkbench.agent.impl.kshark.internal.IndexedObject;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.C35632j1;
import kotlin.InterfaceC35477f0;
import kotlin.TypeCastException;
import kotlin.collections.C35340a0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36574n;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class HeapObject {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Map<String, PrimitiveType> primitiveTypesByPrimitiveArrayClassName;
    private static final Set<String> primitiveWrapperClassNames;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String classSimpleName(String str) {
            int iM150149X3 = C36680l0.m150149X3(str, '.', 0, false, 6, null);
            if (iM150149X3 == -1) {
                return str;
            }
            int i11 = iM150149X3 + 1;
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = str.substring(i11);
            C35645f0.m144268h(strSubstring, "(this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, PrimitiveType> getPrimitiveTypesByPrimitiveArrayClassName$shark() {
            return HeapObject.primitiveTypesByPrimitiveArrayClassName;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HeapClass extends HeapObject {
        private InterfaceC36625m<HeapClass> _classHierarchy;
        private final HprofHeapGraph hprofGraph;
        private final IndexedObject.IndexedClass indexedObject;
        private final long objectId;
        private final int objectIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeapClass(@NotNull HprofHeapGraph hprofGraph, @NotNull IndexedObject.IndexedClass indexedObject, long j11, int i11) {
            super(null);
            C35645f0.m144277q(hprofGraph, "hprofGraph");
            C35645f0.m144277q(indexedObject, "indexedObject");
            this.hprofGraph = hprofGraph;
            this.indexedObject = indexedObject;
            this.objectId = j11;
            this.objectIndex = i11;
        }

        @Nullable
        public final HeapField get(@NotNull String fieldName) {
            C35645f0.m144277q(fieldName, "fieldName");
            return readStaticField(fieldName);
        }

        @NotNull
        public final InterfaceC36625m<HeapClass> getClassHierarchy() {
            if (this._classHierarchy == null) {
                this._classHierarchy = SequencesKt__SequencesKt.m149293t(this, new InterfaceC39210l<HeapClass, HeapClass>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$classHierarchy$1
                    @Override // q50.InterfaceC39210l
                    @Nullable
                    public final HeapObject.HeapClass invoke(@NotNull HeapObject.HeapClass it) {
                        C35645f0.m144277q(it, "it");
                        return it.getSuperclass();
                    }
                });
            }
            InterfaceC36625m<HeapClass> interfaceC36625m = this._classHierarchy;
            if (interfaceC36625m == null) {
                C35645f0.m144253L();
            }
            return interfaceC36625m;
        }

        @NotNull
        public final InterfaceC36625m<HeapInstance> getDirectInstances() {
            return SequencesKt___SequencesKt.m149360P0(this.hprofGraph.getInstances(), new InterfaceC39210l<HeapInstance, Boolean>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$directInstances$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapInstance heapInstance) {
                    return Boolean.valueOf(invoke2(heapInstance));
                }

                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject.HeapInstance it) {
                    C35645f0.m144277q(it, "it");
                    return it.getIndexedObject$shark().getClassId() == this.this$0.getObjectId();
                }
            });
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HeapGraph getGraph() {
            return this.hprofGraph;
        }

        public final boolean getHasReferenceInstanceFields() {
            return this.hprofGraph.classDumpHasReferenceFields$shark(this.indexedObject);
        }

        public final int getInstanceByteSize() {
            return this.indexedObject.getInstanceSize();
        }

        @NotNull
        public final String getName() {
            return this.hprofGraph.className$shark(getObjectId());
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public long getObjectId() {
            return this.objectId;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getObjectIndex() {
            return this.objectIndex;
        }

        @NotNull
        public final InterfaceC36625m<HeapPrimitiveArray> getPrimitiveArrayInstances() {
            final PrimitiveType primitiveType = HeapObject.Companion.getPrimitiveTypesByPrimitiveArrayClassName$shark().get(getName());
            return primitiveType != null ? SequencesKt___SequencesKt.m149360P0(this.hprofGraph.getPrimitiveArrays(), new InterfaceC39210l<HeapPrimitiveArray, Boolean>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$primitiveArrayInstances$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapPrimitiveArray heapPrimitiveArray) {
                    return Boolean.valueOf(invoke2(heapPrimitiveArray));
                }

                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject.HeapPrimitiveArray it) {
                    C35645f0.m144277q(it, "it");
                    return it.getPrimitiveType() == primitiveType;
                }
            }) : SequencesKt__SequencesKt.m149285l();
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getRecordSize() {
            return (int) this.indexedObject.getRecordSize();
        }

        @NotNull
        public final String getSimpleName() {
            return HeapObject.Companion.classSimpleName(getName());
        }

        @NotNull
        public final InterfaceC36625m<HeapClass> getSubclasses() {
            return SequencesKt___SequencesKt.m149360P0(this.hprofGraph.getClasses(), new InterfaceC39210l<HeapClass, Boolean>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$subclasses$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapClass heapClass) {
                    return Boolean.valueOf(invoke2(heapClass));
                }

                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject.HeapClass it) {
                    C35645f0.m144277q(it, "it");
                    return it.subclassOf(this.this$0);
                }
            });
        }

        @Nullable
        public final HeapClass getSuperclass() {
            if (this.indexedObject.getSuperclassId() == 0) {
                return null;
            }
            HeapObject heapObjectFindObjectById = this.hprofGraph.findObjectById(this.indexedObject.getSuperclassId());
            if (heapObjectFindObjectById != null) {
                return (HeapClass) heapObjectFindObjectById;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HeapObject.HeapClass");
        }

        @NotNull
        public final String instanceFieldName(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord) {
            C35645f0.m144277q(fieldRecord, "fieldRecord");
            return this.hprofGraph.fieldName$shark(getObjectId(), fieldRecord);
        }

        public final boolean isPrimitiveArrayClass() {
            return HeapObject.Companion.getPrimitiveTypesByPrimitiveArrayClassName$shark().containsKey(getName());
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord readRecord() {
            return this.hprofGraph.readClassDumpRecord$shark(getObjectId(), this.indexedObject);
        }

        @NotNull
        public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord> readRecordFields() {
            return this.hprofGraph.classDumpFields$shark(this.indexedObject);
        }

        @NotNull
        public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord> readRecordStaticFields() {
            return this.hprofGraph.classDumpStaticFields$shark(this.indexedObject);
        }

        @Nullable
        public final HeapField readStaticField(@NotNull String fieldName) {
            C35645f0.m144277q(fieldName, "fieldName");
            for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord staticFieldRecord : readRecordStaticFields()) {
                if (C35645f0.m144267g(this.hprofGraph.staticFieldName$shark(getObjectId(), staticFieldRecord), fieldName)) {
                    return new HeapField(this, fieldName, new HeapValue(this.hprofGraph, staticFieldRecord.getValue()));
                }
            }
            return null;
        }

        @NotNull
        public String toString() {
            return "class " + getName();
        }

        @NotNull
        public final InterfaceC36625m<HeapInstance> getInstances() {
            if (!isArrayClass()) {
                return SequencesKt___SequencesKt.m149360P0(this.hprofGraph.getInstances(), new InterfaceC39210l<HeapInstance, Boolean>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$instances$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapInstance heapInstance) {
                        return Boolean.valueOf(invoke2(heapInstance));
                    }

                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final boolean invoke2(@NotNull HeapObject.HeapInstance it) {
                        C35645f0.m144277q(it, "it");
                        return it.instanceOf(this.this$0);
                    }
                });
            }
            return SequencesKt__SequencesKt.m149285l();
        }

        @NotNull
        public final InterfaceC36625m<HeapObjectArray> getObjectArrayInstances() {
            if (isObjectArrayClass()) {
                return SequencesKt___SequencesKt.m149360P0(this.hprofGraph.getObjectArrays(), new InterfaceC39210l<HeapObjectArray, Boolean>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$objectArrayInstances$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ Boolean invoke(HeapObject.HeapObjectArray heapObjectArray) {
                        return Boolean.valueOf(invoke2(heapObjectArray));
                    }

                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final boolean invoke2(@NotNull HeapObject.HeapObjectArray it) {
                        C35645f0.m144277q(it, "it");
                        return it.getIndexedObject$shark().getArrayClassId() == this.this$0.getObjectId();
                    }
                });
            }
            return SequencesKt__SequencesKt.m149285l();
        }

        public final boolean isArrayClass() {
            return C36670g0.m149919b2(getName(), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, false, 2, null);
        }

        public final boolean isObjectArrayClass() {
            if (isArrayClass() && !isPrimitiveArrayClass()) {
                return true;
            }
            return false;
        }

        public final boolean isPrimitiveWrapperClass() {
            return HeapObject.primitiveWrapperClassNames.contains(getName());
        }

        public final int readFieldsByteSize() {
            int iIntValue;
            int i11 = 0;
            for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord : readRecordFields()) {
                if (fieldRecord.getType() == 2) {
                    iIntValue = this.hprofGraph.getIdentifierByteSize();
                } else {
                    iIntValue = ((Number) C35391k1.m142618K(PrimitiveType.Companion.getByteSizeByHprofType(), Integer.valueOf(fieldRecord.getType()))).intValue();
                }
                i11 += iIntValue;
            }
            return i11;
        }

        @NotNull
        public final InterfaceC36625m<HeapField> readStaticFields() {
            return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(readRecordStaticFields()), new InterfaceC39210l<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord, HeapField>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapClass$readStaticFields$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final HeapField invoke(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord fieldRecord) {
                    C35645f0.m144277q(fieldRecord, "fieldRecord");
                    HeapObject.HeapClass heapClass = this.this$0;
                    return new HeapField(heapClass, heapClass.hprofGraph.staticFieldName$shark(this.this$0.getObjectId(), fieldRecord), new HeapValue(this.this$0.hprofGraph, fieldRecord.getValue()));
                }
            });
        }

        public final boolean subclassOf(@NotNull HeapClass superclass) {
            C35645f0.m144277q(superclass, "superclass");
            if (superclass.getObjectId() != getObjectId()) {
                Iterator<HeapClass> it = getClassHierarchy().iterator();
                while (it.hasNext()) {
                    if (it.next().getObjectId() == superclass.getObjectId()) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        public final boolean superclassOf(@NotNull HeapClass subclass) {
            C35645f0.m144277q(subclass, "subclass");
            Iterator<HeapClass> it = subclass.getClassHierarchy().iterator();
            while (it.hasNext()) {
                if (it.next().getObjectId() == getObjectId()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HeapInstance extends HeapObject {
        private final HprofHeapGraph hprofGraph;

        @NotNull
        private final IndexedObject.IndexedInstance indexedObject;
        private final long objectId;
        private final int objectIndex;

        @Nullable
        public final HeapField get(@NotNull InterfaceC35725d<? extends Object> declaringClass, @NotNull String fieldName) {
            C35645f0.m144277q(declaringClass, "declaringClass");
            C35645f0.m144277q(fieldName, "fieldName");
            return readField(declaringClass, fieldName);
        }

        public final boolean instanceOf(@NotNull String className) {
            C35645f0.m144277q(className, "className");
            Iterator<HeapClass> it = getInstanceClass().getClassHierarchy().iterator();
            while (it.hasNext()) {
                if (C35645f0.m144267g(it.next().getName(), className)) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public final HeapField readField(@NotNull InterfaceC35725d<? extends Object> declaringClass, @NotNull String fieldName) {
            C35645f0.m144277q(declaringClass, "declaringClass");
            C35645f0.m144277q(fieldName, "fieldName");
            String name = C38917b.m158879e(declaringClass).getName();
            C35645f0.m144268h(name, "declaringClass.java.name");
            return readField(name, fieldName);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeapInstance(@NotNull HprofHeapGraph hprofGraph, @NotNull IndexedObject.IndexedInstance indexedObject, long j11, int i11) {
            super(null);
            C35645f0.m144277q(hprofGraph, "hprofGraph");
            C35645f0.m144277q(indexedObject, "indexedObject");
            this.hprofGraph = hprofGraph;
            this.indexedObject = indexedObject;
            this.objectId = j11;
            this.objectIndex = i11;
        }

        @Nullable
        public final HeapField get(@NotNull String declaringClassName, @NotNull String fieldName) {
            C35645f0.m144277q(declaringClassName, "declaringClassName");
            C35645f0.m144277q(fieldName, "fieldName");
            return readField(declaringClassName, fieldName);
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HeapGraph getGraph() {
            return this.hprofGraph;
        }

        @NotNull
        public final IndexedObject.IndexedInstance getIndexedObject$shark() {
            return this.indexedObject;
        }

        @NotNull
        public final HeapClass getInstanceClass() {
            HeapObject heapObjectFindObjectById = this.hprofGraph.findObjectById(this.indexedObject.getClassId());
            if (heapObjectFindObjectById != null) {
                return (HeapClass) heapObjectFindObjectById;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HeapObject.HeapClass");
        }

        public final long getInstanceClassId() {
            return this.indexedObject.getClassId();
        }

        @NotNull
        public final String getInstanceClassName() {
            return this.hprofGraph.className$shark(this.indexedObject.getClassId());
        }

        @NotNull
        public final String getInstanceClassSimpleName() {
            return HeapObject.Companion.classSimpleName(getInstanceClassName());
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public long getObjectId() {
            return this.objectId;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getObjectIndex() {
            return this.objectIndex;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getRecordSize() {
            return (int) this.indexedObject.getRecordSize();
        }

        @Nullable
        public final HeapField readField(@NotNull String declaringClassName, @NotNull String fieldName) {
            HeapField next;
            C35645f0.m144277q(declaringClassName, "declaringClassName");
            C35645f0.m144277q(fieldName, "fieldName");
            Iterator<HeapField> it = readFields().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                HeapField heapField = next;
                if (C35645f0.m144267g(heapField.getDeclaringClass().getName(), declaringClassName) && C35645f0.m144267g(heapField.getName(), fieldName)) {
                    break;
                }
            }
            return next;
        }

        @NotNull
        public final InterfaceC36625m<HeapField> readFields() {
            final InterfaceC35477f0 interfaceC35477f0M143661c = C35485h0.m143661c(new InterfaceC39199a<FieldValuesReader>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapInstance$readFields$fieldReader$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final FieldValuesReader invoke() {
                    return this.this$0.hprofGraph.createFieldValuesReader$shark(this.this$0.readRecord());
                }
            });
            final InterfaceC36574n interfaceC36574n = null;
            return SequencesKt__SequencesKt.m149287n(SequencesKt___SequencesKt.m149353N1(getInstanceClass().getClassHierarchy(), new InterfaceC39210l<HeapClass, InterfaceC36625m<? extends HeapField>>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapInstance$readFields$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final InterfaceC36625m<HeapField> invoke(@NotNull final HeapObject.HeapClass heapClass) {
                    C35645f0.m144277q(heapClass, "heapClass");
                    return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(heapClass.readRecordFields()), new InterfaceC39210l<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord, HeapField>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapInstance$readFields$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final HeapField invoke(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord) {
                            C35645f0.m144277q(fieldRecord, "fieldRecord");
                            String strFieldName$shark = HeapObject$HeapInstance$readFields$1.this.this$0.hprofGraph.fieldName$shark(heapClass.getObjectId(), fieldRecord);
                            HeapObject$HeapInstance$readFields$1 heapObject$HeapInstance$readFields$1 = HeapObject$HeapInstance$readFields$1.this;
                            InterfaceC35477f0 interfaceC35477f0 = interfaceC35477f0M143661c;
                            InterfaceC36574n interfaceC36574n2 = interfaceC36574n;
                            return new HeapField(heapClass, strFieldName$shark, new HeapValue(HeapObject$HeapInstance$readFields$1.this.this$0.hprofGraph, ((FieldValuesReader) interfaceC35477f0.getValue()).readValue(fieldRecord)));
                        }
                    });
                }
            }));
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord readRecord() {
            return this.hprofGraph.readInstanceDumpRecord$shark(getObjectId(), this.indexedObject);
        }

        @NotNull
        public String toString() {
            return "instance @" + getObjectId() + " of " + getInstanceClassName();
        }

        public final int getByteSize() {
            return getInstanceClass().getInstanceByteSize();
        }

        public final boolean isPrimitiveWrapper() {
            return HeapObject.primitiveWrapperClassNames.contains(getInstanceClassName());
        }

        @Nullable
        public final String readAsJavaString() {
            Integer asInt;
            char[] array;
            int iIntValue;
            HeapValue value;
            HeapValue value2;
            Integer asInt2 = null;
            if (!C35645f0.m144267g(getInstanceClassName(), "java.lang.String")) {
                return null;
            }
            HeapField heapField = get("java.lang.String", "count");
            if (heapField != null && (value2 = heapField.getValue()) != null) {
                asInt = value2.getAsInt();
            } else {
                asInt = null;
            }
            if (asInt != null && asInt.intValue() == 0) {
                return "";
            }
            HeapField heapField2 = get("java.lang.String", "value");
            if (heapField2 == null) {
                C35645f0.m144253L();
            }
            HeapObject asObject = heapField2.getValue().getAsObject();
            if (asObject == null) {
                C35645f0.m144253L();
            }
            HprofRecord.HeapDumpRecord.ObjectRecord record = asObject.readRecord();
            if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) {
                HeapField heapField3 = get("java.lang.String", "offset");
                if (heapField3 != null && (value = heapField3.getValue()) != null) {
                    asInt2 = value.getAsInt();
                }
                if (asInt != null && asInt2 != null) {
                    HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump charArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) record;
                    if (asInt2.intValue() + asInt.intValue() > charArrayDump.getArray().length) {
                        iIntValue = charArrayDump.getArray().length;
                    } else {
                        iIntValue = asInt.intValue() + asInt2.intValue();
                    }
                    array = C35407q.m143008g1(charArrayDump.getArray(), asInt2.intValue(), iIntValue);
                } else {
                    array = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) record).getArray();
                }
                return new String(array);
            }
            if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) {
                byte[] array2 = ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) record).getArray();
                Charset charsetForName = Charset.forName("UTF-8");
                C35645f0.m144268h(charsetForName, "Charset.forName(\"UTF-8\")");
                return new String(array2, charsetForName);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("'value' field ");
            HeapField heapField4 = get("java.lang.String", "value");
            if (heapField4 == null) {
                C35645f0.m144253L();
            }
            sb2.append(heapField4.getValue());
            sb2.append(" was expected to be either");
            sb2.append(" a char or byte array in string instance with id ");
            sb2.append(getObjectId());
            throw new UnsupportedOperationException(sb2.toString());
        }

        public final boolean instanceOf(@NotNull InterfaceC35725d<?> expectedClass) {
            C35645f0.m144277q(expectedClass, "expectedClass");
            String name = C38917b.m158879e(expectedClass).getName();
            C35645f0.m144268h(name, "expectedClass.java.name");
            return instanceOf(name);
        }

        public final boolean instanceOf(@NotNull HeapClass expectedClass) {
            C35645f0.m144277q(expectedClass, "expectedClass");
            Iterator<HeapClass> it = getInstanceClass().getClassHierarchy().iterator();
            while (it.hasNext()) {
                if (it.next().getObjectId() == expectedClass.getObjectId()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HeapObjectArray extends HeapObject {
        private final HprofHeapGraph hprofGraph;

        @NotNull
        private final IndexedObject.IndexedObjectArray indexedObject;
        private final long objectId;
        private final int objectIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeapObjectArray(@NotNull HprofHeapGraph hprofGraph, @NotNull IndexedObject.IndexedObjectArray indexedObject, long j11, int i11) {
            super(null);
            C35645f0.m144277q(hprofGraph, "hprofGraph");
            C35645f0.m144277q(indexedObject, "indexedObject");
            this.hprofGraph = hprofGraph;
            this.indexedObject = indexedObject;
            this.objectId = j11;
            this.objectIndex = i11;
        }

        @NotNull
        public final HeapClass getArrayClass() {
            HeapObject heapObjectFindObjectById = this.hprofGraph.findObjectById(this.indexedObject.getArrayClassId());
            if (heapObjectFindObjectById != null) {
                return (HeapClass) heapObjectFindObjectById;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.networkbench.agent.impl.kshark.HeapObject.HeapClass");
        }

        @NotNull
        public final String getArrayClassName() {
            return this.hprofGraph.className$shark(this.indexedObject.getArrayClassId());
        }

        @NotNull
        public final String getArrayClassSimpleName() {
            return HeapObject.Companion.classSimpleName(getArrayClassName());
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HeapGraph getGraph() {
            return this.hprofGraph;
        }

        @NotNull
        public final IndexedObject.IndexedObjectArray getIndexedObject$shark() {
            return this.indexedObject;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public long getObjectId() {
            return this.objectId;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getObjectIndex() {
            return this.objectIndex;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getRecordSize() {
            return (int) this.indexedObject.getRecordSize();
        }

        public final int readByteSize() {
            return this.hprofGraph.readObjectArrayByteSize$shark(getObjectId(), this.indexedObject);
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord readRecord() {
            return this.hprofGraph.readObjectArrayDumpRecord$shark(getObjectId(), this.indexedObject);
        }

        @NotNull
        public String toString() {
            return "object array @" + getObjectId() + " of " + getArrayClassName();
        }

        @NotNull
        public final InterfaceC36625m<HeapValue> readElements() {
            return SequencesKt___SequencesKt.m149353N1(C35340a0.m141319S5(readRecord().getElementIds()), new InterfaceC39210l<Long, HeapValue>() { // from class: com.networkbench.agent.impl.kshark.HeapObject$HeapObjectArray$readElements$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ HeapValue invoke(Long l11) {
                    return invoke(l11.longValue());
                }

                {
                    super(1);
                }

                @NotNull
                public final HeapValue invoke(long j11) {
                    return new HeapValue(this.this$0.hprofGraph, new ValueHolder.ReferenceHolder(j11));
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HeapPrimitiveArray extends HeapObject {
        private final HprofHeapGraph hprofGraph;
        private final IndexedObject.IndexedPrimitiveArray indexedObject;
        private final long objectId;
        private final int objectIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeapPrimitiveArray(@NotNull HprofHeapGraph hprofGraph, @NotNull IndexedObject.IndexedPrimitiveArray indexedObject, long j11, int i11) {
            super(null);
            C35645f0.m144277q(hprofGraph, "hprofGraph");
            C35645f0.m144277q(indexedObject, "indexedObject");
            this.hprofGraph = hprofGraph;
            this.indexedObject = indexedObject;
            this.objectId = j11;
            this.objectIndex = i11;
        }

        @NotNull
        public final String getArrayClassName() {
            StringBuilder sb2 = new StringBuilder();
            String strName = getPrimitiveType().name();
            Locale locale = Locale.US;
            C35645f0.m144268h(locale, "Locale.US");
            if (strName == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            C35645f0.m144268h(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return sb2.toString();
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HeapGraph getGraph() {
            return this.hprofGraph;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public long getObjectId() {
            return this.objectId;
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getObjectIndex() {
            return this.objectIndex;
        }

        @NotNull
        public final PrimitiveType getPrimitiveType() {
            return this.indexedObject.getPrimitiveType();
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        public int getRecordSize() {
            return (int) this.indexedObject.getRecordSize();
        }

        public final int readByteSize() {
            return this.hprofGraph.readPrimitiveArrayByteSize$shark(getObjectId(), this.indexedObject);
        }

        @Override // com.networkbench.agent.impl.kshark.HeapObject
        @NotNull
        public HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord readRecord() {
            return this.hprofGraph.readPrimitiveArrayDumpRecord$shark(getObjectId(), this.indexedObject);
        }

        @NotNull
        public String toString() {
            return "primitive array @" + getObjectId() + " of " + getArrayClassName();
        }

        @NotNull
        public final HeapClass getArrayClass() {
            HeapClass heapClassFindClassByName = getGraph().findClassByName(getArrayClassName());
            if (heapClassFindClassByName == null) {
                C35645f0.m144253L();
            }
            return heapClassFindClassByName;
        }
    }

    private HeapObject() {
    }

    @NotNull
    public abstract HeapGraph getGraph();

    public abstract long getObjectId();

    public abstract int getObjectIndex();

    public abstract int getRecordSize();

    @NotNull
    public abstract HprofRecord.HeapDumpRecord.ObjectRecord readRecord();

    static {
        PrimitiveType[] primitiveTypeArrValues = PrimitiveType.values();
        ArrayList arrayList = new ArrayList(primitiveTypeArrValues.length);
        for (PrimitiveType primitiveType : primitiveTypeArrValues) {
            StringBuilder sb2 = new StringBuilder();
            String strName = primitiveType.name();
            Locale locale = Locale.US;
            C35645f0.m144268h(locale, "Locale.US");
            if (strName == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            C35645f0.m144268h(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            arrayList.add(C35632j1.m144207a(sb2.toString(), primitiveType));
        }
        primitiveTypesByPrimitiveArrayClassName = C35391k1.m142601B0(arrayList);
        String name = Boolean.class.getName();
        C35645f0.m144268h(name, "Boolean::class.javaObjectType.name");
        String name2 = Character.class.getName();
        C35645f0.m144268h(name2, "Char::class.javaObjectType.name");
        String name3 = Float.class.getName();
        C35645f0.m144268h(name3, "Float::class.javaObjectType.name");
        String name4 = Double.class.getName();
        C35645f0.m144268h(name4, "Double::class.javaObjectType.name");
        String name5 = Byte.class.getName();
        C35645f0.m144268h(name5, "Byte::class.javaObjectType.name");
        String name6 = Short.class.getName();
        C35645f0.m144268h(name6, "Short::class.javaObjectType.name");
        String name7 = Integer.class.getName();
        C35645f0.m144268h(name7, "Int::class.javaObjectType.name");
        String name8 = Long.class.getName();
        C35645f0.m144268h(name8, "Long::class.javaObjectType.name");
        primitiveWrapperClassNames = C35424v1.m143446u(name, name2, name3, name4, name5, name6, name7, name8);
    }

    public /* synthetic */ HeapObject(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final HeapClass getAsClass() {
        if (this instanceof HeapClass) {
            return (HeapClass) this;
        }
        return null;
    }

    @Nullable
    public final HeapInstance getAsInstance() {
        if (this instanceof HeapInstance) {
            return (HeapInstance) this;
        }
        return null;
    }

    @Nullable
    public final HeapObjectArray getAsObjectArray() {
        if (this instanceof HeapObjectArray) {
            return (HeapObjectArray) this;
        }
        return null;
    }

    @Nullable
    public final HeapPrimitiveArray getAsPrimitiveArray() {
        if (this instanceof HeapPrimitiveArray) {
            return (HeapPrimitiveArray) this;
        }
        return null;
    }
}
