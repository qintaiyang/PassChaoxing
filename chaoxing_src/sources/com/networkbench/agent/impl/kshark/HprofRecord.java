package com.networkbench.agent.impl.kshark;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class HprofRecord {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HeapDumpEndRecord extends HprofRecord {

        @NotNull
        public static final HeapDumpEndRecord INSTANCE = new HeapDumpEndRecord();

        private HeapDumpEndRecord() {
            super(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class HeapDumpRecord extends HprofRecord {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class GcRootRecord extends HeapDumpRecord {

            @NotNull
            private final GcRoot gcRoot;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GcRootRecord(@NotNull GcRoot gcRoot) {
                super(null);
                C35645f0.m144277q(gcRoot, "gcRoot");
                this.gcRoot = gcRoot;
            }

            @NotNull
            public final GcRoot getGcRoot() {
                return this.gcRoot;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class HeapDumpInfoRecord extends HeapDumpRecord {
            private final int heapId;
            private final long heapNameStringId;

            public HeapDumpInfoRecord(int i11, long j11) {
                super(null);
                this.heapId = i11;
                this.heapNameStringId = j11;
            }

            public final int getHeapId() {
                return this.heapId;
            }

            public final long getHeapNameStringId() {
                return this.heapNameStringId;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static abstract class ObjectRecord extends HeapDumpRecord {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static final class ClassDumpRecord extends ObjectRecord {
                private final long classLoaderId;

                @NotNull
                private final List<FieldRecord> fields;

                /* renamed from: id */
                private final long f111303id;
                private final int instanceSize;
                private final long protectionDomainId;
                private final long signersId;
                private final int stackTraceSerialNumber;

                @NotNull
                private final List<StaticFieldRecord> staticFields;
                private final long superclassId;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class FieldRecord {
                    private final long nameStringId;
                    private final int type;

                    public static /* synthetic */ FieldRecord copy$default(FieldRecord fieldRecord, long j11, int i11, int i12, Object obj) {
                        if ((i12 & 1) != 0) {
                            j11 = fieldRecord.nameStringId;
                        }
                        if ((i12 & 2) != 0) {
                            i11 = fieldRecord.type;
                        }
                        return fieldRecord.copy(j11, i11);
                    }

                    public final long component1() {
                        return this.nameStringId;
                    }

                    public final int component2() {
                        return this.type;
                    }

                    @NotNull
                    public final FieldRecord copy(long j11, int i11) {
                        return new FieldRecord(j11, i11);
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof FieldRecord)) {
                            return false;
                        }
                        FieldRecord fieldRecord = (FieldRecord) obj;
                        return this.nameStringId == fieldRecord.nameStringId && this.type == fieldRecord.type;
                    }

                    public final long getNameStringId() {
                        return this.nameStringId;
                    }

                    public final int getType() {
                        return this.type;
                    }

                    public int hashCode() {
                        long j11 = this.nameStringId;
                        return (((int) (j11 ^ (j11 >>> 32))) * 31) + this.type;
                    }

                    @NotNull
                    public String toString() {
                        return "FieldRecord(nameStringId=" + this.nameStringId + ", type=" + this.type + ")";
                    }

                    public FieldRecord(long j11, int i11) {
                        this.nameStringId = j11;
                        this.type = i11;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class StaticFieldRecord {
                    private final long nameStringId;
                    private final int type;

                    @NotNull
                    private final ValueHolder value;

                    public static /* synthetic */ StaticFieldRecord copy$default(StaticFieldRecord staticFieldRecord, long j11, int i11, ValueHolder valueHolder, int i12, Object obj) {
                        if ((i12 & 1) != 0) {
                            j11 = staticFieldRecord.nameStringId;
                        }
                        if ((i12 & 2) != 0) {
                            i11 = staticFieldRecord.type;
                        }
                        if ((i12 & 4) != 0) {
                            valueHolder = staticFieldRecord.value;
                        }
                        return staticFieldRecord.copy(j11, i11, valueHolder);
                    }

                    public final long component1() {
                        return this.nameStringId;
                    }

                    public final int component2() {
                        return this.type;
                    }

                    @NotNull
                    public final ValueHolder component3() {
                        return this.value;
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof StaticFieldRecord)) {
                            return false;
                        }
                        StaticFieldRecord staticFieldRecord = (StaticFieldRecord) obj;
                        return this.nameStringId == staticFieldRecord.nameStringId && this.type == staticFieldRecord.type && C35645f0.m144267g(this.value, staticFieldRecord.value);
                    }

                    public final long getNameStringId() {
                        return this.nameStringId;
                    }

                    public final int getType() {
                        return this.type;
                    }

                    @NotNull
                    public final ValueHolder getValue() {
                        return this.value;
                    }

                    public int hashCode() {
                        long j11 = this.nameStringId;
                        int i11 = ((((int) (j11 ^ (j11 >>> 32))) * 31) + this.type) * 31;
                        ValueHolder valueHolder = this.value;
                        return i11 + (valueHolder != null ? valueHolder.hashCode() : 0);
                    }

                    @NotNull
                    public String toString() {
                        return "StaticFieldRecord(nameStringId=" + this.nameStringId + ", type=" + this.type + ", value=" + this.value + ")";
                    }

                    public StaticFieldRecord(long j11, int i11, @NotNull ValueHolder value) {
                        C35645f0.m144277q(value, "value");
                        this.nameStringId = j11;
                        this.type = i11;
                        this.value = value;
                    }

                    @NotNull
                    public final StaticFieldRecord copy(long j11, int i11, @NotNull ValueHolder value) {
                        C35645f0.m144277q(value, "value");
                        return new StaticFieldRecord(j11, i11, value);
                    }
                }

                public final long getClassLoaderId() {
                    return this.classLoaderId;
                }

                @NotNull
                public final List<FieldRecord> getFields() {
                    return this.fields;
                }

                public final long getId() {
                    return this.f111303id;
                }

                public final int getInstanceSize() {
                    return this.instanceSize;
                }

                public final long getProtectionDomainId() {
                    return this.protectionDomainId;
                }

                public final long getSignersId() {
                    return this.signersId;
                }

                public final int getStackTraceSerialNumber() {
                    return this.stackTraceSerialNumber;
                }

                @NotNull
                public final List<StaticFieldRecord> getStaticFields() {
                    return this.staticFields;
                }

                public final long getSuperclassId() {
                    return this.superclassId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ClassDumpRecord(long j11, int i11, long j12, long j13, long j14, long j15, int i12, @NotNull List<StaticFieldRecord> staticFields, @NotNull List<FieldRecord> fields) {
                    super(null);
                    C35645f0.m144277q(staticFields, "staticFields");
                    C35645f0.m144277q(fields, "fields");
                    this.f111303id = j11;
                    this.stackTraceSerialNumber = i11;
                    this.superclassId = j12;
                    this.classLoaderId = j13;
                    this.signersId = j14;
                    this.protectionDomainId = j15;
                    this.instanceSize = i12;
                    this.staticFields = staticFields;
                    this.fields = fields;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static final class InstanceDumpRecord extends ObjectRecord {
                private final long classId;

                @NotNull
                private final byte[] fieldValues;

                /* renamed from: id */
                private final long f111304id;
                private final int stackTraceSerialNumber;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public InstanceDumpRecord(long j11, int i11, long j12, @NotNull byte[] fieldValues) {
                    super(null);
                    C35645f0.m144277q(fieldValues, "fieldValues");
                    this.f111304id = j11;
                    this.stackTraceSerialNumber = i11;
                    this.classId = j12;
                    this.fieldValues = fieldValues;
                }

                public final long getClassId() {
                    return this.classId;
                }

                @NotNull
                public final byte[] getFieldValues() {
                    return this.fieldValues;
                }

                public final long getId() {
                    return this.f111304id;
                }

                public final int getStackTraceSerialNumber() {
                    return this.stackTraceSerialNumber;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static final class ObjectArrayDumpRecord extends ObjectRecord {
                private final long arrayClassId;

                @NotNull
                private final long[] elementIds;

                /* renamed from: id */
                private final long f111305id;
                private final int stackTraceSerialNumber;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ObjectArrayDumpRecord(long j11, int i11, long j12, @NotNull long[] elementIds) {
                    super(null);
                    C35645f0.m144277q(elementIds, "elementIds");
                    this.f111305id = j11;
                    this.stackTraceSerialNumber = i11;
                    this.arrayClassId = j12;
                    this.elementIds = elementIds;
                }

                public final long getArrayClassId() {
                    return this.arrayClassId;
                }

                @NotNull
                public final long[] getElementIds() {
                    return this.elementIds;
                }

                public final long getId() {
                    return this.f111305id;
                }

                public final int getStackTraceSerialNumber() {
                    return this.stackTraceSerialNumber;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static abstract class PrimitiveArrayDumpRecord extends ObjectRecord {

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class BooleanArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final boolean[] array;

                    /* renamed from: id */
                    private final long f111306id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public BooleanArrayDump(long j11, int i11, @NotNull boolean[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111306id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final boolean[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111306id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class ByteArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final byte[] array;

                    /* renamed from: id */
                    private final long f111307id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public ByteArrayDump(long j11, int i11, @NotNull byte[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111307id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final byte[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111307id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class CharArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final char[] array;

                    /* renamed from: id */
                    private final long f111308id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public CharArrayDump(long j11, int i11, @NotNull char[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111308id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final char[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111308id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class DoubleArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final double[] array;

                    /* renamed from: id */
                    private final long f111309id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public DoubleArrayDump(long j11, int i11, @NotNull double[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111309id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final double[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111309id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class FloatArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final float[] array;

                    /* renamed from: id */
                    private final long f111310id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public FloatArrayDump(long j11, int i11, @NotNull float[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111310id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final float[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111310id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class IntArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final int[] array;

                    /* renamed from: id */
                    private final long f111311id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public IntArrayDump(long j11, int i11, @NotNull int[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111311id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final int[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111311id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class LongArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final long[] array;

                    /* renamed from: id */
                    private final long f111312id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public LongArrayDump(long j11, int i11, @NotNull long[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111312id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final long[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111312id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                public static final class ShortArrayDump extends PrimitiveArrayDumpRecord {

                    @NotNull
                    private final short[] array;

                    /* renamed from: id */
                    private final long f111313id;
                    private final int stackTraceSerialNumber;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public ShortArrayDump(long j11, int i11, @NotNull short[] array) {
                        super(null);
                        C35645f0.m144277q(array, "array");
                        this.f111313id = j11;
                        this.stackTraceSerialNumber = i11;
                        this.array = array;
                    }

                    @NotNull
                    public final short[] getArray() {
                        return this.array;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public long getId() {
                        return this.f111313id;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getSize() {
                        return this.array.length;
                    }

                    @Override // com.networkbench.agent.impl.kshark.HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord
                    public int getStackTraceSerialNumber() {
                        return this.stackTraceSerialNumber;
                    }
                }

                private PrimitiveArrayDumpRecord() {
                    super(null);
                }

                public abstract long getId();

                public abstract int getSize();

                public abstract int getStackTraceSerialNumber();

                public /* synthetic */ PrimitiveArrayDumpRecord(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            private ObjectRecord() {
                super(null);
            }

            public /* synthetic */ ObjectRecord(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private HeapDumpRecord() {
            super(null);
        }

        public /* synthetic */ HeapDumpRecord(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LoadClassRecord extends HprofRecord {
        private final long classNameStringId;
        private final int classSerialNumber;

        /* renamed from: id */
        private final long f111314id;
        private final int stackTraceSerialNumber;

        public LoadClassRecord(int i11, long j11, int i12, long j12) {
            super(null);
            this.classSerialNumber = i11;
            this.f111314id = j11;
            this.stackTraceSerialNumber = i12;
            this.classNameStringId = j12;
        }

        public final long getClassNameStringId() {
            return this.classNameStringId;
        }

        public final int getClassSerialNumber() {
            return this.classSerialNumber;
        }

        public final long getId() {
            return this.f111314id;
        }

        public final int getStackTraceSerialNumber() {
            return this.stackTraceSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StackFrameRecord extends HprofRecord {
        private final int classSerialNumber;

        /* renamed from: id */
        private final long f111315id;
        private final int lineNumber;
        private final long methodNameStringId;
        private final long methodSignatureStringId;
        private final long sourceFileNameStringId;

        public StackFrameRecord(long j11, long j12, long j13, long j14, int i11, int i12) {
            super(null);
            this.f111315id = j11;
            this.methodNameStringId = j12;
            this.methodSignatureStringId = j13;
            this.sourceFileNameStringId = j14;
            this.classSerialNumber = i11;
            this.lineNumber = i12;
        }

        public final int getClassSerialNumber() {
            return this.classSerialNumber;
        }

        public final long getId() {
            return this.f111315id;
        }

        public final int getLineNumber() {
            return this.lineNumber;
        }

        public final long getMethodNameStringId() {
            return this.methodNameStringId;
        }

        public final long getMethodSignatureStringId() {
            return this.methodSignatureStringId;
        }

        public final long getSourceFileNameStringId() {
            return this.sourceFileNameStringId;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StackTraceRecord extends HprofRecord {

        @NotNull
        private final long[] stackFrameIds;
        private final int stackTraceSerialNumber;
        private final int threadSerialNumber;

        @NotNull
        public final long[] getStackFrameIds() {
            return this.stackFrameIds;
        }

        public final int getStackTraceSerialNumber() {
            return this.stackTraceSerialNumber;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StackTraceRecord(int i11, int i12, @NotNull long[] stackFrameIds) {
            super(null);
            C35645f0.m144277q(stackFrameIds, "stackFrameIds");
            this.stackTraceSerialNumber = i11;
            this.threadSerialNumber = i12;
            this.stackFrameIds = stackFrameIds;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StringRecord extends HprofRecord {

        /* renamed from: id */
        private final long f111316id;

        @NotNull
        private final String string;

        public final long getId() {
            return this.f111316id;
        }

        @NotNull
        public final String getString() {
            return this.string;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringRecord(long j11, @NotNull String string) {
            super(null);
            C35645f0.m144277q(string, "string");
            this.f111316id = j11;
            this.string = string;
        }
    }

    private HprofRecord() {
    }

    public /* synthetic */ HprofRecord(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
