package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.PrimitiveType;
import com.networkbench.agent.impl.kshark.ValueHolder;
import com.networkbench.agent.impl.kshark.internal.IndexedObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35467d2;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ClassFieldsReader {
    private final byte[] classFieldBytes;
    private final int identifierByteSize;
    private int position;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int BOOLEAN_TYPE = PrimitiveType.BOOLEAN.getHprofType();
    private static final int CHAR_TYPE = PrimitiveType.CHAR.getHprofType();
    private static final int FLOAT_TYPE = PrimitiveType.FLOAT.getHprofType();
    private static final int DOUBLE_TYPE = PrimitiveType.DOUBLE.getHprofType();
    private static final int BYTE_TYPE = PrimitiveType.BYTE.getHprofType();
    private static final int SHORT_TYPE = PrimitiveType.SHORT.getHprofType();
    private static final int INT_TYPE = PrimitiveType.INT.getHprofType();
    private static final int LONG_TYPE = PrimitiveType.LONG.getHprofType();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final ValueHolder readValue(int i11) {
        if (i11 == 2) {
            return new ValueHolder.ReferenceHolder(readId());
        }
        if (i11 == BOOLEAN_TYPE) {
            return new ValueHolder.BooleanHolder(readBoolean());
        }
        if (i11 == CHAR_TYPE) {
            return new ValueHolder.CharHolder(readChar());
        }
        if (i11 == FLOAT_TYPE) {
            return new ValueHolder.FloatHolder(readFloat());
        }
        if (i11 == DOUBLE_TYPE) {
            return new ValueHolder.DoubleHolder(readDouble());
        }
        if (i11 == BYTE_TYPE) {
            return new ValueHolder.ByteHolder(readByte());
        }
        if (i11 == SHORT_TYPE) {
            return new ValueHolder.ShortHolder(readShort());
        }
        if (i11 == INT_TYPE) {
            return new ValueHolder.IntHolder(readInt());
        }
        if (i11 == LONG_TYPE) {
            return new ValueHolder.LongHolder(readLong());
        }
        throw new IllegalStateException("Unknown type " + i11);
    }

    public ClassFieldsReader(int i11, @NotNull byte[] classFieldBytes) {
        C35645f0.m144277q(classFieldBytes, "classFieldBytes");
        this.identifierByteSize = i11;
        this.classFieldBytes = classFieldBytes;
    }

    private final byte readByte() {
        byte[] bArr = this.classFieldBytes;
        int i11 = this.position;
        this.position = i11 + 1;
        return bArr[i11];
    }

    private final double readDouble() {
        C35676v c35676v = C35676v.f133712a;
        return Double.longBitsToDouble(readLong());
    }

    private final float readFloat() {
        C35682y c35682y = C35682y.f133730a;
        return Float.intBitsToFloat(readInt());
    }

    private final long readId() {
        int i11;
        int i12 = this.identifierByteSize;
        if (i12 == 1) {
            i11 = readByte();
        } else if (i12 == 2) {
            i11 = readShort();
        } else {
            if (i12 != 4) {
                if (i12 == 8) {
                    return readLong();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            i11 = readInt();
        }
        return i11;
    }

    private final int readInt() {
        byte[] bArr = this.classFieldBytes;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 24;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 16) | i13;
        int i16 = i11 + 3;
        this.position = i16;
        int i17 = i15 | ((bArr[i14] & 255) << 8);
        this.position = i11 + 4;
        return (bArr[i16] & 255) | i17;
    }

    private final long readLong() {
        byte[] bArr = this.classFieldBytes;
        int i11 = this.position;
        this.position = i11 + 1;
        this.position = i11 + 2;
        long j11 = ((bArr[i11] & 255) << 56) | ((bArr[r2] & 255) << 48);
        this.position = i11 + 3;
        long j12 = j11 | ((bArr[r7] & 255) << 40);
        this.position = i11 + 4;
        long j13 = j12 | ((bArr[r2] & 255) << 32);
        this.position = i11 + 5;
        long j14 = j13 | ((bArr[r7] & 255) << 24);
        this.position = i11 + 6;
        long j15 = j14 | ((bArr[r2] & 255) << 16);
        this.position = i11 + 7;
        long j16 = j15 | ((bArr[r7] & 255) << 8);
        this.position = i11 + 8;
        return (bArr[r2] & 255) | j16;
    }

    private final short readShort() {
        byte[] bArr = this.classFieldBytes;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 8;
        this.position = i11 + 2;
        return (short) ((bArr[i12] & 255) | i13);
    }

    @NotNull
    public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord> classDumpFields(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        this.position = indexedClass.getFieldsIndex();
        skipStaticFields();
        int unsignedShort = readUnsignedShort();
        ArrayList arrayList = new ArrayList(unsignedShort);
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            arrayList.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord(readId(), readUnsignedByte()));
        }
        return arrayList;
    }

    public final boolean classDumpHasReferenceFields(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        this.position = indexedClass.getFieldsIndex();
        skipStaticFields();
        int unsignedShort = readUnsignedShort();
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            this.position += this.identifierByteSize;
            if (readUnsignedByte() == 2) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord> classDumpStaticFields(@NotNull IndexedObject.IndexedClass indexedClass) {
        C35645f0.m144277q(indexedClass, "indexedClass");
        this.position = indexedClass.getFieldsIndex();
        int unsignedShort = readUnsignedShort();
        ArrayList arrayList = new ArrayList(unsignedShort);
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            long id2 = readId();
            int unsignedByte = readUnsignedByte();
            arrayList.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord(id2, unsignedByte, readValue(unsignedByte)));
        }
        return arrayList;
    }

    private final boolean readBoolean() {
        if (readByte() != 0) {
            return true;
        }
        return false;
    }

    private final char readChar() {
        return (char) readShort();
    }

    private final int readUnsignedByte() {
        return readByte() & 255;
    }

    private final int readUnsignedShort() {
        return readShort() & C35467d2.f133506d;
    }

    private final void skipStaticFields() {
        int iIntValue;
        int unsignedShort = readUnsignedShort();
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            this.position += this.identifierByteSize;
            int unsignedByte = readUnsignedByte();
            int i12 = this.position;
            if (unsignedByte == 2) {
                iIntValue = this.identifierByteSize;
            } else {
                iIntValue = ((Number) C35391k1.m142618K(PrimitiveType.Companion.getByteSizeByHprofType(), Integer.valueOf(unsignedByte))).intValue();
            }
            this.position = i12 + iIntValue;
        }
    }
}
