package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.PrimitiveType;
import com.networkbench.agent.impl.kshark.ValueHolder;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FieldValuesReader {
    private final int identifierByteSize;
    private int position;
    private final HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord record;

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

    public FieldValuesReader(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord record, int i11) {
        C35645f0.m144277q(record, "record");
        this.record = record;
        this.identifierByteSize = i11;
    }

    private final boolean readBoolean() {
        byte[] fieldValues = this.record.getFieldValues();
        int i11 = this.position;
        byte b11 = fieldValues[i11];
        this.position = i11 + 1;
        return b11 != ((byte) 0);
    }

    private final byte readByte() {
        byte[] fieldValues = this.record.getFieldValues();
        int i11 = this.position;
        byte b11 = fieldValues[i11];
        this.position = i11 + 1;
        return b11;
    }

    private final char readChar() {
        String str = new String(this.record.getFieldValues(), this.position, 2, C36665e.f136437d);
        this.position += 2;
        return str.charAt(0);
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
        int i11 = ByteSubArrayKt.readInt(this.record.getFieldValues(), this.position);
        this.position += 4;
        return i11;
    }

    private final long readLong() {
        long j11 = ByteSubArrayKt.readLong(this.record.getFieldValues(), this.position);
        this.position += 8;
        return j11;
    }

    private final short readShort() {
        short s11 = ByteSubArrayKt.readShort(this.record.getFieldValues(), this.position);
        this.position += 2;
        return s11;
    }

    @NotNull
    public final ValueHolder readValue(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord field) {
        C35645f0.m144277q(field, "field");
        int type = field.getType();
        if (type == 2) {
            return new ValueHolder.ReferenceHolder(readId());
        }
        if (type == BOOLEAN_TYPE) {
            return new ValueHolder.BooleanHolder(readBoolean());
        }
        if (type == CHAR_TYPE) {
            return new ValueHolder.CharHolder(readChar());
        }
        if (type == FLOAT_TYPE) {
            return new ValueHolder.FloatHolder(readFloat());
        }
        if (type == DOUBLE_TYPE) {
            return new ValueHolder.DoubleHolder(readDouble());
        }
        if (type == BYTE_TYPE) {
            return new ValueHolder.ByteHolder(readByte());
        }
        if (type == SHORT_TYPE) {
            return new ValueHolder.ShortHolder(readShort());
        }
        if (type == INT_TYPE) {
            return new ValueHolder.IntHolder(readInt());
        }
        if (type == LONG_TYPE) {
            return new ValueHolder.LongHolder(readLong());
        }
        throw new IllegalStateException("Unknown type " + field.getType());
    }
}
