package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.Hprof;
import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.ValueHolder;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36665e;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofWriter implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final HprofHeader hprofHeader;
    private final InterfaceC38226m sink;
    private final C38223l workBuffer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ HprofWriter openWriterFor$default(Companion companion, File file, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                hprofHeader = new HprofHeader(0L, null, 0, 7, null);
            }
            return companion.openWriterFor(file, hprofHeader);
        }

        @NotNull
        public final HprofWriter openWriterFor(@NotNull File hprofFile, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157781p(new FileOutputStream(hprofFile)));
            C35645f0.m144268h(interfaceC38226mM157769d, "Okio.buffer(Okio.sink(hprofFile.outputStream()))");
            return openWriterFor(interfaceC38226mM157769d, hprofHeader);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ HprofWriter open$default(Companion companion, File file, int i11, Hprof.HprofVersion hprofVersion, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i11 = 4;
            }
            if ((i12 & 4) != 0) {
                hprofVersion = Hprof.HprofVersion.ANDROID;
            }
            return companion.open(file, i11, hprofVersion);
        }

        public static /* synthetic */ HprofWriter openWriterFor$default(Companion companion, InterfaceC38226m interfaceC38226m, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                hprofHeader = new HprofHeader(0L, null, 0, 7, null);
            }
            return companion.openWriterFor(interfaceC38226m, hprofHeader);
        }

        @InterfaceC35700o(message = "Replaced by HprofWriter.openWriterFor()", replaceWith = @InterfaceC36765z0(expression = "kshark.HprofWriter.openWriterFor(hprofFile)", imports = {}))
        @NotNull
        public final HprofWriter open(@NotNull File hprofFile, int i11, @NotNull Hprof.HprofVersion hprofVersion) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            C35645f0.m144277q(hprofVersion, "hprofVersion");
            return openWriterFor(hprofFile, new HprofHeader(0L, HprofVersion.valueOf(hprofVersion.name()), i11, 1, null));
        }

        @NotNull
        public final HprofWriter openWriterFor(@NotNull InterfaceC38226m hprofSink, @NotNull HprofHeader hprofHeader) throws IOException {
            C35645f0.m144277q(hprofSink, "hprofSink");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            hprofSink.mo157238V(hprofHeader.getVersion().getVersionString());
            hprofSink.writeByte(0);
            hprofSink.writeInt(hprofHeader.getIdentifierByteSize());
            hprofSink.writeLong(hprofHeader.getHeapDumpTimestamp());
            return new HprofWriter(hprofSink, hprofHeader, null);
        }
    }

    private HprofWriter(InterfaceC38226m interfaceC38226m, HprofHeader hprofHeader) {
        this.sink = interfaceC38226m;
        this.hprofHeader = hprofHeader;
        this.workBuffer = new C38223l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeIdArray(InterfaceC38226m interfaceC38226m, long[] jArr) throws IOException {
        for (long j11 : jArr) {
            writeId(interfaceC38226m, j11);
        }
    }

    public final void write(@NotNull HprofRecord record) throws IOException {
        C35645f0.m144277q(record, "record");
        write(this.sink, record);
    }

    private final void flushHeapBuffer(InterfaceC38226m interfaceC38226m) throws IOException {
        if (this.workBuffer.size() > 0) {
            writeTagHeader(interfaceC38226m, HprofRecordTag.HEAP_DUMP.getTag(), this.workBuffer.size());
            interfaceC38226m.mo157239X(this.workBuffer);
            writeTagHeader(interfaceC38226m, HprofRecordTag.HEAP_DUMP_END.getTag(), 0L);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, final HprofRecord hprofRecord) throws IOException {
        if (hprofRecord instanceof HprofRecord.StringRecord) {
            writeNonHeapRecord(interfaceC38226m, HprofRecordTag.STRING_IN_UTF8.getTag(), new InterfaceC39210l<InterfaceC38226m, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.HprofWriter.write.1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC38226m interfaceC38226m2) throws IOException {
                    invoke2(interfaceC38226m2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC38226m receiver) throws IOException {
                    C35645f0.m144277q(receiver, "$receiver");
                    HprofWriter.this.writeId(receiver, ((HprofRecord.StringRecord) hprofRecord).getId());
                    receiver.mo157238V(((HprofRecord.StringRecord) hprofRecord).getString());
                }
            });
            return;
        }
        if (hprofRecord instanceof HprofRecord.LoadClassRecord) {
            writeNonHeapRecord(interfaceC38226m, HprofRecordTag.LOAD_CLASS.getTag(), new InterfaceC39210l<InterfaceC38226m, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.HprofWriter.write.2
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC38226m interfaceC38226m2) throws IOException {
                    invoke2(interfaceC38226m2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC38226m receiver) throws IOException {
                    C35645f0.m144277q(receiver, "$receiver");
                    receiver.writeInt(((HprofRecord.LoadClassRecord) hprofRecord).getClassSerialNumber());
                    HprofWriter.this.writeId(receiver, ((HprofRecord.LoadClassRecord) hprofRecord).getId());
                    receiver.writeInt(((HprofRecord.LoadClassRecord) hprofRecord).getStackTraceSerialNumber());
                    HprofWriter.this.writeId(receiver, ((HprofRecord.LoadClassRecord) hprofRecord).getClassNameStringId());
                }
            });
            return;
        }
        if (hprofRecord instanceof HprofRecord.StackTraceRecord) {
            writeNonHeapRecord(interfaceC38226m, HprofRecordTag.STACK_TRACE.getTag(), new InterfaceC39210l<InterfaceC38226m, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.HprofWriter.write.3
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC38226m interfaceC38226m2) throws IOException {
                    invoke2(interfaceC38226m2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC38226m receiver) throws IOException {
                    C35645f0.m144277q(receiver, "$receiver");
                    receiver.writeInt(((HprofRecord.StackTraceRecord) hprofRecord).getStackTraceSerialNumber());
                    receiver.writeInt(((HprofRecord.StackTraceRecord) hprofRecord).getThreadSerialNumber());
                    receiver.writeInt(((HprofRecord.StackTraceRecord) hprofRecord).getStackFrameIds().length);
                    HprofWriter.this.writeIdArray(receiver, ((HprofRecord.StackTraceRecord) hprofRecord).getStackFrameIds());
                }
            });
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.GcRootRecord) {
            C38223l c38223l = this.workBuffer;
            GcRoot gcRoot = ((HprofRecord.HeapDumpRecord.GcRootRecord) hprofRecord).getGcRoot();
            if (gcRoot instanceof GcRoot.Unknown) {
                c38223l.writeByte(HprofRecordTag.ROOT_UNKNOWN.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.JniGlobal) {
                c38223l.writeByte(HprofRecordTag.ROOT_JNI_GLOBAL.getTag());
                writeId(c38223l, gcRoot.getId());
                writeId(c38223l, ((GcRoot.JniGlobal) gcRoot).getJniGlobalRefId());
                return;
            }
            if (gcRoot instanceof GcRoot.JniLocal) {
                c38223l.writeByte(HprofRecordTag.ROOT_JNI_LOCAL.getTag());
                writeId(c38223l, gcRoot.getId());
                GcRoot.JniLocal jniLocal = (GcRoot.JniLocal) gcRoot;
                c38223l.writeInt(jniLocal.getThreadSerialNumber());
                c38223l.writeInt(jniLocal.getFrameNumber());
                return;
            }
            if (gcRoot instanceof GcRoot.JavaFrame) {
                c38223l.writeByte(HprofRecordTag.ROOT_JAVA_FRAME.getTag());
                writeId(c38223l, gcRoot.getId());
                GcRoot.JavaFrame javaFrame = (GcRoot.JavaFrame) gcRoot;
                c38223l.writeInt(javaFrame.getThreadSerialNumber());
                c38223l.writeInt(javaFrame.getFrameNumber());
                return;
            }
            if (gcRoot instanceof GcRoot.NativeStack) {
                c38223l.writeByte(HprofRecordTag.ROOT_NATIVE_STACK.getTag());
                writeId(c38223l, gcRoot.getId());
                c38223l.writeInt(((GcRoot.NativeStack) gcRoot).getThreadSerialNumber());
                return;
            }
            if (gcRoot instanceof GcRoot.StickyClass) {
                c38223l.writeByte(HprofRecordTag.ROOT_STICKY_CLASS.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.ThreadBlock) {
                c38223l.writeByte(HprofRecordTag.ROOT_THREAD_BLOCK.getTag());
                writeId(c38223l, gcRoot.getId());
                c38223l.writeInt(((GcRoot.ThreadBlock) gcRoot).getThreadSerialNumber());
                return;
            }
            if (gcRoot instanceof GcRoot.MonitorUsed) {
                c38223l.writeByte(HprofRecordTag.ROOT_MONITOR_USED.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.ThreadObject) {
                c38223l.writeByte(HprofRecordTag.ROOT_THREAD_OBJECT.getTag());
                writeId(c38223l, gcRoot.getId());
                GcRoot.ThreadObject threadObject = (GcRoot.ThreadObject) gcRoot;
                c38223l.writeInt(threadObject.getThreadSerialNumber());
                c38223l.writeInt(threadObject.getStackTraceSerialNumber());
                return;
            }
            if (gcRoot instanceof GcRoot.ReferenceCleanup) {
                c38223l.writeByte(HprofRecordTag.ROOT_REFERENCE_CLEANUP.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.VmInternal) {
                c38223l.writeByte(HprofRecordTag.ROOT_VM_INTERNAL.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.JniMonitor) {
                c38223l.writeByte(HprofRecordTag.ROOT_JNI_MONITOR.getTag());
                writeId(c38223l, gcRoot.getId());
                GcRoot.JniMonitor jniMonitor = (GcRoot.JniMonitor) gcRoot;
                c38223l.writeInt(jniMonitor.getStackTraceSerialNumber());
                c38223l.writeInt(jniMonitor.getStackDepth());
                return;
            }
            if (gcRoot instanceof GcRoot.InternedString) {
                c38223l.writeByte(HprofRecordTag.ROOT_INTERNED_STRING.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
            if (gcRoot instanceof GcRoot.Finalizing) {
                c38223l.writeByte(HprofRecordTag.ROOT_FINALIZING.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            } else if (gcRoot instanceof GcRoot.Debugger) {
                c38223l.writeByte(HprofRecordTag.ROOT_DEBUGGER.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            } else {
                if (!(gcRoot instanceof GcRoot.Unreachable)) {
                    throw new NoWhenBranchMatchedException();
                }
                c38223l.writeByte(HprofRecordTag.ROOT_UNREACHABLE.getTag());
                writeId(c38223l, gcRoot.getId());
                return;
            }
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) {
            C38223l c38223l2 = this.workBuffer;
            c38223l2.writeByte(HprofRecordTag.CLASS_DUMP.getTag());
            HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord classDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) hprofRecord;
            writeId(c38223l2, classDumpRecord.getId());
            c38223l2.writeInt(classDumpRecord.getStackTraceSerialNumber());
            writeId(c38223l2, classDumpRecord.getSuperclassId());
            writeId(c38223l2, classDumpRecord.getClassLoaderId());
            writeId(c38223l2, classDumpRecord.getSignersId());
            writeId(c38223l2, classDumpRecord.getProtectionDomainId());
            writeId(c38223l2, 0L);
            writeId(c38223l2, 0L);
            c38223l2.writeInt(classDumpRecord.getInstanceSize());
            c38223l2.writeShort(0);
            c38223l2.writeShort(classDumpRecord.getStaticFields().size());
            for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord staticFieldRecord : classDumpRecord.getStaticFields()) {
                writeId(c38223l2, staticFieldRecord.getNameStringId());
                c38223l2.writeByte(staticFieldRecord.getType());
                writeValue(c38223l2, staticFieldRecord.getValue());
            }
            c38223l2.writeShort(classDumpRecord.getFields().size());
            for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord : classDumpRecord.getFields()) {
                writeId(c38223l2, fieldRecord.getNameStringId());
                c38223l2.writeByte(fieldRecord.getType());
            }
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord) {
            C38223l c38223l3 = this.workBuffer;
            c38223l3.writeByte(HprofRecordTag.INSTANCE_DUMP.getTag());
            HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord instanceDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord) hprofRecord;
            writeId(c38223l3, instanceDumpRecord.getId());
            c38223l3.writeInt(instanceDumpRecord.getStackTraceSerialNumber());
            writeId(c38223l3, instanceDumpRecord.getClassId());
            c38223l3.writeInt(instanceDumpRecord.getFieldValues().length);
            c38223l3.write(instanceDumpRecord.getFieldValues());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) {
            C38223l c38223l4 = this.workBuffer;
            c38223l4.writeByte(HprofRecordTag.OBJECT_ARRAY_DUMP.getTag());
            HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord objectArrayDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) hprofRecord;
            writeId(c38223l4, objectArrayDumpRecord.getId());
            c38223l4.writeInt(objectArrayDumpRecord.getStackTraceSerialNumber());
            c38223l4.writeInt(objectArrayDumpRecord.getElementIds().length);
            writeId(c38223l4, objectArrayDumpRecord.getArrayClassId());
            writeIdArray(c38223l4, objectArrayDumpRecord.getElementIds());
            return;
        }
        if (!(hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord)) {
            if (!(hprofRecord instanceof HprofRecord.HeapDumpRecord.HeapDumpInfoRecord)) {
                if (hprofRecord instanceof HprofRecord.HeapDumpEndRecord) {
                    throw new IllegalArgumentException("HprofWriter automatically emits HeapDumpEndRecord");
                }
                return;
            }
            C38223l c38223l5 = this.workBuffer;
            c38223l5.writeByte(HprofRecordTag.HEAP_DUMP_INFO.getTag());
            HprofRecord.HeapDumpRecord.HeapDumpInfoRecord heapDumpInfoRecord = (HprofRecord.HeapDumpRecord.HeapDumpInfoRecord) hprofRecord;
            c38223l5.writeInt(heapDumpInfoRecord.getHeapId());
            writeId(c38223l5, heapDumpInfoRecord.getHeapNameStringId());
            return;
        }
        C38223l c38223l6 = this.workBuffer;
        c38223l6.writeByte(HprofRecordTag.PRIMITIVE_ARRAY_DUMP.getTag());
        HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord primitiveArrayDumpRecord = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord) hprofRecord;
        writeId(c38223l6, primitiveArrayDumpRecord.getId());
        c38223l6.writeInt(primitiveArrayDumpRecord.getStackTraceSerialNumber());
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump booleanArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.BooleanArrayDump) hprofRecord;
            c38223l6.writeInt(booleanArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.BOOLEAN.getHprofType());
            write(c38223l6, booleanArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump charArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.CharArrayDump) hprofRecord;
            c38223l6.writeInt(charArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.CHAR.getHprofType());
            write((InterfaceC38226m) c38223l6, charArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump floatArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.FloatArrayDump) hprofRecord;
            c38223l6.writeInt(floatArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.FLOAT.getHprofType());
            write((InterfaceC38226m) c38223l6, floatArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump doubleArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.DoubleArrayDump) hprofRecord;
            c38223l6.writeInt(doubleArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.DOUBLE.getHprofType());
            write(c38223l6, doubleArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump byteArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ByteArrayDump) hprofRecord;
            c38223l6.writeInt(byteArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.BYTE.getHprofType());
            c38223l6.write(byteArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump shortArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.ShortArrayDump) hprofRecord;
            c38223l6.writeInt(shortArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.SHORT.getHprofType());
            write((InterfaceC38226m) c38223l6, shortArrayDump.getArray());
            return;
        }
        if (hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump) {
            HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump intArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.IntArrayDump) hprofRecord;
            c38223l6.writeInt(intArrayDump.getArray().length);
            c38223l6.writeByte(PrimitiveType.INT.getHprofType());
            write((InterfaceC38226m) c38223l6, intArrayDump.getArray());
            return;
        }
        if (!(hprofRecord instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump)) {
            throw new NoWhenBranchMatchedException();
        }
        HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump longArrayDump = (HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.LongArrayDump) hprofRecord;
        c38223l6.writeInt(longArrayDump.getArray().length);
        c38223l6.writeByte(PrimitiveType.LONG.getHprofType());
        write((InterfaceC38226m) c38223l6, longArrayDump.getArray());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeId(InterfaceC38226m interfaceC38226m, long j11) throws IOException {
        int identifierByteSize = this.hprofHeader.getIdentifierByteSize();
        if (identifierByteSize == 1) {
            interfaceC38226m.writeByte((int) j11);
            return;
        }
        if (identifierByteSize == 2) {
            interfaceC38226m.writeShort((int) j11);
        } else if (identifierByteSize == 4) {
            interfaceC38226m.writeInt((int) j11);
        } else {
            if (identifierByteSize != 8) {
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            interfaceC38226m.writeLong(j11);
        }
    }

    private final void writeValue(InterfaceC38226m interfaceC38226m, ValueHolder valueHolder) throws IOException {
        if (valueHolder instanceof ValueHolder.ReferenceHolder) {
            writeId(interfaceC38226m, ((ValueHolder.ReferenceHolder) valueHolder).getValue());
            return;
        }
        if (valueHolder instanceof ValueHolder.BooleanHolder) {
            writeBoolean(interfaceC38226m, ((ValueHolder.BooleanHolder) valueHolder).getValue());
            return;
        }
        if (valueHolder instanceof ValueHolder.CharHolder) {
            write(interfaceC38226m, new char[]{((ValueHolder.CharHolder) valueHolder).getValue()});
            return;
        }
        if (valueHolder instanceof ValueHolder.FloatHolder) {
            writeFloat(interfaceC38226m, ((ValueHolder.FloatHolder) valueHolder).getValue());
            return;
        }
        if (valueHolder instanceof ValueHolder.DoubleHolder) {
            writeDouble(interfaceC38226m, ((ValueHolder.DoubleHolder) valueHolder).getValue());
            return;
        }
        if (valueHolder instanceof ValueHolder.ByteHolder) {
            interfaceC38226m.writeByte(((ValueHolder.ByteHolder) valueHolder).getValue());
            return;
        }
        if (valueHolder instanceof ValueHolder.ShortHolder) {
            interfaceC38226m.writeShort(((ValueHolder.ShortHolder) valueHolder).getValue());
        } else if (valueHolder instanceof ValueHolder.IntHolder) {
            interfaceC38226m.writeInt(((ValueHolder.IntHolder) valueHolder).getValue());
        } else if (valueHolder instanceof ValueHolder.LongHolder) {
            interfaceC38226m.writeLong(((ValueHolder.LongHolder) valueHolder).getValue());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flushHeapBuffer(this.sink);
        this.sink.close();
    }

    @NotNull
    public final HprofHeader getHprofHeader() {
        return this.hprofHeader;
    }

    @NotNull
    public final Hprof.HprofVersion getHprofVersion() {
        return Hprof.HprofVersion.valueOf(this.hprofHeader.getVersion().name());
    }

    public final int getIdentifierByteSize() {
        return this.hprofHeader.getIdentifierByteSize();
    }

    public /* synthetic */ HprofWriter(InterfaceC38226m interfaceC38226m, HprofHeader hprofHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC38226m, hprofHeader);
    }

    private final void writeBoolean(InterfaceC38226m interfaceC38226m, boolean z11) throws IOException {
        interfaceC38226m.writeByte(z11 ? 1 : 0);
    }

    private final void writeDouble(InterfaceC38226m interfaceC38226m, double d11) throws IOException {
        interfaceC38226m.writeLong(Double.doubleToLongBits(d11));
    }

    private final void writeFloat(InterfaceC38226m interfaceC38226m, float f11) throws IOException {
        interfaceC38226m.writeInt(Float.floatToIntBits(f11));
    }

    private final void writeNonHeapRecord(InterfaceC38226m interfaceC38226m, int i11, InterfaceC39210l<? super InterfaceC38226m, C35487h2> interfaceC39210l) throws IOException {
        flushHeapBuffer(interfaceC38226m);
        interfaceC39210l.invoke(this.workBuffer);
        writeTagHeader(interfaceC38226m, i11, this.workBuffer.size());
        interfaceC38226m.mo157239X(this.workBuffer);
    }

    private final void writeTagHeader(InterfaceC38226m interfaceC38226m, int i11, long j11) throws IOException {
        interfaceC38226m.writeByte(i11);
        interfaceC38226m.writeInt(0);
        interfaceC38226m.writeInt((int) j11);
    }

    @NotNull
    public final byte[] valuesToBytes(@NotNull List<? extends ValueHolder> values) throws IOException {
        C35645f0.m144277q(values, "values");
        C38223l c38223l = new C38223l();
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            writeValue(c38223l, (ValueHolder) it.next());
        }
        byte[] bArrMo157136B = c38223l.mo157136B();
        C35645f0.m144268h(bArrMo157136B, "valuesBuffer.readByteArray()");
        return bArrMo157136B;
    }

    @InterfaceC35700o(message = "Replaced by HprofWriter.hprofHeader.version", replaceWith = @InterfaceC36765z0(expression = "hprofHeader.version", imports = {}))
    public static /* synthetic */ void getHprofVersion$annotations() {
    }

    @InterfaceC35700o(message = "Replaced by HprofWriter.hprofHeader.identifierByteSize", replaceWith = @InterfaceC36765z0(expression = "hprofHeader.identifierByteSize", imports = {}))
    public static /* synthetic */ void getIdentifierByteSize$annotations() {
    }

    private final void write(InterfaceC38226m interfaceC38226m, char[] cArr) throws IOException {
        interfaceC38226m.mo157240g0(new String(cArr), C36665e.f136437d);
    }

    private final void write(InterfaceC38226m interfaceC38226m, boolean[] zArr) throws IOException {
        for (boolean z11 : zArr) {
            interfaceC38226m.writeByte(z11 ? 1 : 0);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, float[] fArr) throws IOException {
        for (float f11 : fArr) {
            writeFloat(interfaceC38226m, f11);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, double[] dArr) throws IOException {
        for (double d11 : dArr) {
            writeDouble(interfaceC38226m, d11);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, short[] sArr) throws IOException {
        for (short s11 : sArr) {
            interfaceC38226m.writeShort(s11);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, int[] iArr) throws IOException {
        for (int i11 : iArr) {
            interfaceC38226m.writeInt(i11);
        }
    }

    private final void write(InterfaceC38226m interfaceC38226m, long[] jArr) throws IOException {
        for (long j11 : jArr) {
            interfaceC38226m.writeLong(j11);
        }
    }
}
