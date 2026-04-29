package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.ValueHolder;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.C35467d2;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35402o0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35676v;
import kotlin.jvm.internal.C35682y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36665e;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofRecordReader {
    private static final int BOOLEAN_SIZE;
    private static final int BOOLEAN_TYPE;
    private static final int BYTE_MASK = 255;
    private static final int BYTE_SIZE;
    private static final int BYTE_TYPE;
    private static final int CHAR_SIZE;
    private static final int CHAR_TYPE;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int DOUBLE_TYPE;
    private static final int FLOAT_TYPE;
    private static final long INT_MASK = 4294967295L;
    private static final int INT_SIZE;
    private static final int INT_TYPE;
    private static final int LONG_SIZE;
    private static final int LONG_TYPE;
    private static final int SHORT_SIZE;
    private static final int SHORT_TYPE;
    private long bytesRead;
    private final int identifierByteSize;
    private final BufferedSource source;
    private final int[] typeSizes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final ValueHolder readValue(int i11) {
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

    public final void skip(int i11) throws IOException {
        long j11 = i11;
        this.bytesRead += j11;
        this.source.skip(j11);
    }

    static {
        PrimitiveType primitiveType = PrimitiveType.BOOLEAN;
        BOOLEAN_SIZE = primitiveType.getByteSize();
        PrimitiveType primitiveType2 = PrimitiveType.CHAR;
        CHAR_SIZE = primitiveType2.getByteSize();
        PrimitiveType primitiveType3 = PrimitiveType.BYTE;
        BYTE_SIZE = primitiveType3.getByteSize();
        PrimitiveType primitiveType4 = PrimitiveType.SHORT;
        SHORT_SIZE = primitiveType4.getByteSize();
        PrimitiveType primitiveType5 = PrimitiveType.INT;
        INT_SIZE = primitiveType5.getByteSize();
        PrimitiveType primitiveType6 = PrimitiveType.LONG;
        LONG_SIZE = primitiveType6.getByteSize();
        BOOLEAN_TYPE = primitiveType.getHprofType();
        CHAR_TYPE = primitiveType2.getHprofType();
        FLOAT_TYPE = PrimitiveType.FLOAT.getHprofType();
        DOUBLE_TYPE = PrimitiveType.DOUBLE.getHprofType();
        BYTE_TYPE = primitiveType3.getHprofType();
        SHORT_TYPE = primitiveType4.getHprofType();
        INT_TYPE = primitiveType5.getHprofType();
        LONG_TYPE = primitiveType6.getHprofType();
    }

    public HprofRecordReader(@NotNull HprofHeader header, @NotNull BufferedSource source) {
        C35645f0.m144277q(header, "header");
        C35645f0.m144277q(source, "source");
        this.source = source;
        int identifierByteSize = header.getIdentifierByteSize();
        this.identifierByteSize = identifierByteSize;
        Map mapM142649o0 = C35391k1.m142649o0(PrimitiveType.Companion.getByteSizeByHprofType(), C35632j1.m144207a(2, Integer.valueOf(identifierByteSize)));
        Object objM142801j1 = C35402o0.m142801j1(mapM142649o0.keySet());
        if (objM142801j1 == null) {
            C35645f0.m144253L();
        }
        int iIntValue = ((Number) objM142801j1).intValue() + 1;
        int[] iArr = new int[iIntValue];
        for (int i11 = 0; i11 < iIntValue; i11++) {
            Integer num = (Integer) mapM142649o0.get(Integer.valueOf(i11));
            iArr[i11] = num != null ? num.intValue() : 0;
        }
        this.typeSizes = iArr;
    }

    public final long getBytesRead() {
        return this.bytesRead;
    }

    public final boolean readBoolean() {
        this.bytesRead += BOOLEAN_SIZE;
        return this.source.readByte() != 0;
    }

    @NotNull
    public final boolean[] readBooleanArray(int i11) {
        boolean[] zArr = new boolean[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            zArr[i12] = readByte() != 0;
        }
        return zArr;
    }

    public final byte readByte() {
        this.bytesRead += BYTE_SIZE;
        return this.source.readByte();
    }

    @NotNull
    public final byte[] readByteArray(int i11) throws IOException {
        long j11 = i11;
        this.bytesRead += j11;
        byte[] bArrMo157149a0 = this.source.mo157149a0(j11);
        C35645f0.m144268h(bArrMo157149a0, "source.readByteArray(byteCount.toLong())");
        return bArrMo157149a0;
    }

    public final char readChar() {
        return readString(CHAR_SIZE, C36665e.f136437d).charAt(0);
    }

    @NotNull
    public final char[] readCharArray(int i11) {
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = readChar();
        }
        return cArr;
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord readClassDumpRecord() throws IOException {
        HprofRecordReader hprofRecordReader = this;
        long id2 = hprofRecordReader.readId();
        int i11 = hprofRecordReader.readInt();
        long id3 = hprofRecordReader.readId();
        long id4 = hprofRecordReader.readId();
        long id5 = hprofRecordReader.readId();
        long id6 = hprofRecordReader.readId();
        hprofRecordReader.readId();
        hprofRecordReader.readId();
        int i12 = hprofRecordReader.readInt();
        int unsignedShort = hprofRecordReader.readUnsignedShort();
        for (int i13 = 0; i13 < unsignedShort; i13++) {
            hprofRecordReader.skip(SHORT_SIZE);
            hprofRecordReader.skip(hprofRecordReader.typeSizes[hprofRecordReader.readUnsignedByte()]);
        }
        int unsignedShort2 = hprofRecordReader.readUnsignedShort();
        ArrayList arrayList = new ArrayList(unsignedShort2);
        int i14 = 0;
        while (i14 < unsignedShort2) {
            int i15 = unsignedShort2;
            long id7 = hprofRecordReader.readId();
            int unsignedByte = hprofRecordReader.readUnsignedByte();
            arrayList.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord(id7, unsignedByte, hprofRecordReader.readValue(unsignedByte)));
            i14++;
            hprofRecordReader = this;
            id2 = id2;
            unsignedShort2 = i15;
            i11 = i11;
        }
        long j11 = id2;
        int i16 = i11;
        int unsignedShort3 = readUnsignedShort();
        ArrayList arrayList2 = new ArrayList(unsignedShort3);
        int i17 = 0;
        while (i17 < unsignedShort3) {
            arrayList2.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord(readId(), readUnsignedByte()));
            i17++;
            unsignedShort3 = unsignedShort3;
        }
        return new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord(j11, i16, id3, id4, id5, id6, i12, arrayList, arrayList2);
    }

    @NotNull
    public final GcRoot.Debugger readDebuggerGcRootRecord() {
        return new GcRoot.Debugger(readId());
    }

    public final double readDouble() {
        C35676v c35676v = C35676v.f133712a;
        return Double.longBitsToDouble(readLong());
    }

    @NotNull
    public final double[] readDoubleArray(int i11) {
        double[] dArr = new double[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i12] = readDouble();
        }
        return dArr;
    }

    @NotNull
    public final GcRoot.Finalizing readFinalizingGcRootRecord() {
        return new GcRoot.Finalizing(readId());
    }

    public final float readFloat() {
        C35682y c35682y = C35682y.f133730a;
        return Float.intBitsToFloat(readInt());
    }

    @NotNull
    public final float[] readFloatArray(int i11) {
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[i12] = readFloat();
        }
        return fArr;
    }

    public final long readId() {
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

    @NotNull
    public final long[] readIdArray(int i11) {
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = readId();
        }
        return jArr;
    }

    public final int readInt() {
        this.bytesRead += INT_SIZE;
        return this.source.readInt();
    }

    @NotNull
    public final int[] readIntArray(int i11) {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = readInt();
        }
        return iArr;
    }

    @NotNull
    public final GcRoot.InternedString readInternedStringGcRootRecord() {
        return new GcRoot.InternedString(readId());
    }

    @NotNull
    public final GcRoot.JavaFrame readJavaFrameGcRootRecord() {
        return new GcRoot.JavaFrame(readId(), readInt(), readInt());
    }

    @NotNull
    public final GcRoot.JniGlobal readJniGlobalGcRootRecord() {
        return new GcRoot.JniGlobal(readId(), readId());
    }

    @NotNull
    public final GcRoot.JniLocal readJniLocalGcRootRecord() {
        return new GcRoot.JniLocal(readId(), readInt(), readInt());
    }

    @NotNull
    public final GcRoot.JniMonitor readJniMonitorGcRootRecord() {
        return new GcRoot.JniMonitor(readId(), readInt(), readInt());
    }

    @NotNull
    public final HprofRecord.LoadClassRecord readLoadClassRecord() {
        return new HprofRecord.LoadClassRecord(readInt(), readId(), readInt(), readId());
    }

    public final long readLong() {
        this.bytesRead += LONG_SIZE;
        return this.source.readLong();
    }

    @NotNull
    public final long[] readLongArray(int i11) {
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = readLong();
        }
        return jArr;
    }

    @NotNull
    public final GcRoot.MonitorUsed readMonitorUsedGcRootRecord() {
        return new GcRoot.MonitorUsed(readId());
    }

    @NotNull
    public final GcRoot.NativeStack readNativeStackGcRootRecord() {
        return new GcRoot.NativeStack(readId(), readInt());
    }

    @NotNull
    public final GcRoot.ReferenceCleanup readReferenceCleanupGcRootRecord() {
        return new GcRoot.ReferenceCleanup(readId());
    }

    public final short readShort() {
        this.bytesRead += SHORT_SIZE;
        return this.source.readShort();
    }

    @NotNull
    public final short[] readShortArray(int i11) {
        short[] sArr = new short[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            sArr[i12] = readShort();
        }
        return sArr;
    }

    @NotNull
    public final HprofRecord.StackFrameRecord readStackFrameRecord() {
        return new HprofRecord.StackFrameRecord(readId(), readId(), readId(), readId(), readInt(), readInt());
    }

    @NotNull
    public final HprofRecord.StackTraceRecord readStackTraceRecord() {
        return new HprofRecord.StackTraceRecord(readInt(), readInt(), readIdArray(readInt()));
    }

    @NotNull
    public final GcRoot.StickyClass readStickyClassGcRootRecord() {
        return new GcRoot.StickyClass(readId());
    }

    @NotNull
    public final String readString(int i11, @NotNull Charset charset) throws IOException {
        C35645f0.m144277q(charset, "charset");
        long j11 = i11;
        this.bytesRead += j11;
        String strMo157141L = this.source.mo157141L(j11, charset);
        C35645f0.m144268h(strMo157141L, "source.readString(byteCount.toLong(), charset)");
        return strMo157141L;
    }

    @NotNull
    public final HprofRecord.StringRecord readStringRecord(long j11) {
        return new HprofRecord.StringRecord(readId(), readUtf8(j11 - this.identifierByteSize));
    }

    @NotNull
    public final GcRoot.ThreadBlock readThreadBlockGcRootRecord() {
        return new GcRoot.ThreadBlock(readId(), readInt());
    }

    @NotNull
    public final GcRoot.ThreadObject readThreadObjectGcRootRecord() {
        return new GcRoot.ThreadObject(readId(), readInt(), readInt());
    }

    @NotNull
    public final GcRoot.Unknown readUnknownGcRootRecord() {
        return new GcRoot.Unknown(readId());
    }

    @NotNull
    public final GcRoot.Unreachable readUnreachableGcRootRecord() {
        return new GcRoot.Unreachable(readId());
    }

    @NotNull
    public final String readUtf8(long j11) throws IOException {
        this.bytesRead += j11;
        String strMo157166y = this.source.mo157166y(j11);
        C35645f0.m144268h(strMo157166y, "source.readUtf8(byteCount)");
        return strMo157166y;
    }

    @NotNull
    public final GcRoot.VmInternal readVmInternalGcRootRecord() {
        return new GcRoot.VmInternal(readId());
    }

    public final int sizeOf(int i11) {
        return this.typeSizes[i11];
    }

    public final void skipClassDumpHeader() throws IOException {
        skip((INT_SIZE * 2) + (this.identifierByteSize * 7));
        skipClassDumpConstantPool();
    }

    public final void skipClassDumpRecord() throws IOException {
        int i11 = this.identifierByteSize;
        int i12 = INT_SIZE;
        skip(i11 + i12 + i11 + i11 + i11 + i11 + i11 + i11 + i12);
        int unsignedShort = readUnsignedShort();
        for (int i13 = 0; i13 < unsignedShort; i13++) {
            skip(SHORT_SIZE);
            skip(this.typeSizes[readUnsignedByte()]);
        }
        int unsignedShort2 = readUnsignedShort();
        for (int i14 = 0; i14 < unsignedShort2; i14++) {
            skip(this.identifierByteSize);
            skip(this.typeSizes[readUnsignedByte()]);
        }
        skip(readUnsignedShort() * (this.identifierByteSize + BYTE_SIZE));
    }

    public final void skipHeapDumpInfoRecord() throws IOException {
        int i11 = this.identifierByteSize;
        skip(i11 + i11);
    }

    public final void skipInstanceDumpRecord() throws IOException {
        int i11 = this.identifierByteSize;
        skip(INT_SIZE + i11 + i11);
        skip(readInt());
    }

    public final void skipObjectArrayDumpRecord() throws IOException {
        skip(this.identifierByteSize + INT_SIZE);
        int i11 = readInt();
        int i12 = this.identifierByteSize;
        skip(i12 + (i11 * i12));
    }

    public final void skipPrimitiveArrayDumpRecord() throws IOException {
        skip(this.identifierByteSize + INT_SIZE);
        skip(readInt() * this.typeSizes[readUnsignedByte()]);
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.HeapDumpInfoRecord readHeapDumpInfoRecord() {
        return new HprofRecord.HeapDumpRecord.HeapDumpInfoRecord(readInt(), readId());
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord readInstanceDumpRecord() {
        return new HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord(readId(), readInt(), readId(), readByteArray(readInt()));
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord readObjectArrayDumpRecord() {
        return new HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord(readId(), readInt(), readId(), readIdArray(readInt()));
    }

    @NotNull
    public final HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord readPrimitiveArrayDumpRecord() {
        long id2 = readId();
        int i11 = readInt();
        int i12 = readInt();
        int unsignedByte = readUnsignedByte();
        if (unsignedByte == BOOLEAN_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump(id2, i11, readBooleanArray(i12));
        }
        if (unsignedByte == CHAR_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump(id2, i11, readCharArray(i12));
        }
        if (unsignedByte == FLOAT_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump(id2, i11, readFloatArray(i12));
        }
        if (unsignedByte == DOUBLE_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump(id2, i11, readDoubleArray(i12));
        }
        if (unsignedByte == BYTE_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump(id2, i11, readByteArray(i12));
        }
        if (unsignedByte == SHORT_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump(id2, i11, readShortArray(i12));
        }
        if (unsignedByte == INT_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump(id2, i11, readIntArray(i12));
        }
        if (unsignedByte == LONG_TYPE) {
            return new HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump(id2, i11, readLongArray(i12));
        }
        throw new IllegalStateException("Unexpected type " + unsignedByte);
    }

    public final int readUnsignedByte() {
        return readByte() & 255;
    }

    public final long readUnsignedInt() {
        return readInt() & 4294967295L;
    }

    public final int readUnsignedShort() {
        return readShort() & C35467d2.f133506d;
    }

    public final void skip(long j11) throws IOException {
        this.bytesRead += j11;
        this.source.skip(j11);
    }

    public final void skipClassDumpConstantPool() throws IOException {
        int unsignedShort = readUnsignedShort();
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            skip(PrimitiveType.SHORT.getByteSize());
            skip(sizeOf(readUnsignedByte()));
        }
    }

    public final void skipClassDumpFields() throws IOException {
        skip((this.identifierByteSize + 1) * readUnsignedShort());
    }

    public final void skipClassDumpStaticFields() throws IOException {
        int iIntValue;
        int unsignedShort = readUnsignedShort();
        for (int i11 = 0; i11 < unsignedShort; i11++) {
            skip(this.identifierByteSize);
            int unsignedByte = readUnsignedByte();
            if (unsignedByte == 2) {
                iIntValue = this.identifierByteSize;
            } else {
                iIntValue = ((Number) C35391k1.m142618K(PrimitiveType.Companion.getByteSizeByHprofType(), Integer.valueOf(unsignedByte))).intValue();
            }
            skip(iIntValue);
        }
    }
}
