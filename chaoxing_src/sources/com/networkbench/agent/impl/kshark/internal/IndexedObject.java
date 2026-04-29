package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.PrimitiveType;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class IndexedObject {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IndexedClass extends IndexedObject {
        private final int fieldsIndex;
        private final int instanceSize;
        private final long position;
        private final long recordSize;
        private final long superclassId;

        public IndexedClass(long j11, long j12, int i11, long j13, int i12) {
            super(null);
            this.position = j11;
            this.superclassId = j12;
            this.instanceSize = i11;
            this.recordSize = j13;
            this.fieldsIndex = i12;
        }

        public final int getFieldsIndex() {
            return this.fieldsIndex;
        }

        public final int getInstanceSize() {
            return this.instanceSize;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getPosition() {
            return this.position;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getRecordSize() {
            return this.recordSize;
        }

        public final long getSuperclassId() {
            return this.superclassId;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IndexedInstance extends IndexedObject {
        private final long classId;
        private final long position;
        private final long recordSize;

        public IndexedInstance(long j11, long j12, long j13) {
            super(null);
            this.position = j11;
            this.classId = j12;
            this.recordSize = j13;
        }

        public final long getClassId() {
            return this.classId;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getPosition() {
            return this.position;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getRecordSize() {
            return this.recordSize;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IndexedObjectArray extends IndexedObject {
        private final long arrayClassId;
        private final long position;
        private final long recordSize;

        public IndexedObjectArray(long j11, long j12, long j13) {
            super(null);
            this.position = j11;
            this.arrayClassId = j12;
            this.recordSize = j13;
        }

        public final long getArrayClassId() {
            return this.arrayClassId;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getPosition() {
            return this.position;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getRecordSize() {
            return this.recordSize;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IndexedPrimitiveArray extends IndexedObject {
        private final long position;
        private final byte primitiveTypeOrdinal;
        private final long recordSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IndexedPrimitiveArray(long j11, @NotNull PrimitiveType primitiveType, long j12) {
            super(null);
            C35645f0.m144277q(primitiveType, "primitiveType");
            this.position = j11;
            this.recordSize = j12;
            this.primitiveTypeOrdinal = (byte) primitiveType.ordinal();
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getPosition() {
            return this.position;
        }

        @Override // com.networkbench.agent.impl.kshark.internal.IndexedObject
        public long getRecordSize() {
            return this.recordSize;
        }

        @NotNull
        public final PrimitiveType getPrimitiveType() {
            return PrimitiveType.values()[this.primitiveTypeOrdinal];
        }
    }

    private IndexedObject() {
    }

    public abstract long getPosition();

    public abstract long getRecordSize();

    public /* synthetic */ IndexedObject(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
