package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.OnHprofRecordTagListener;
import com.networkbench.agent.impl.kshark.StreamingRecordReaderAdapter;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class StreamingRecordReaderAdapter {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final StreamingHprofReader streamingHprofReader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EnumSet<HprofRecordTag> asHprofTags(@NotNull Set<? extends InterfaceC35725d<? extends HprofRecord>> asHprofTags) {
            C35645f0.m144277q(asHprofTags, "$this$asHprofTags");
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.class))) {
                EnumSet<HprofRecordTag> enumSetAllOf = EnumSet.allOf(HprofRecordTag.class);
                C35645f0.m144268h(enumSetAllOf, "EnumSet.allOf(HprofRecordTag::class.java)");
                return enumSetAllOf;
            }
            EnumSet<HprofRecordTag> enumSetNoneOf = EnumSet.noneOf(HprofRecordTag.class);
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.StringRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.STRING_IN_UTF8);
            }
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.LoadClassRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.LOAD_CLASS);
            }
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpEndRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.HEAP_DUMP_END);
            }
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.StackFrameRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.STACK_FRAME);
            }
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.StackTraceRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.STACK_TRACE);
            }
            if (asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.HeapDumpInfoRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.HEAP_DUMP_INFO);
            }
            boolean zContains = asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.class));
            if (zContains || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.GcRootRecord.class))) {
                enumSetNoneOf.addAll(HprofRecordTag.Companion.getRootTags());
            }
            boolean z11 = zContains || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.ObjectRecord.class));
            if (z11 || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.CLASS_DUMP);
            }
            if (z11 || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.INSTANCE_DUMP);
            }
            if (z11 || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.OBJECT_ARRAY_DUMP);
            }
            if (z11 || asHprofTags.contains(C35661n0.m144339d(HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord.class))) {
                enumSetNoneOf.add(HprofRecordTag.PRIMITIVE_ARRAY_DUMP);
            }
            C35645f0.m144268h(enumSetNoneOf, "EnumSet.noneOf(HprofReco…MP)\n          }\n        }");
            return enumSetNoneOf;
        }

        @NotNull
        public final StreamingRecordReaderAdapter asStreamingRecordReader(@NotNull StreamingHprofReader asStreamingRecordReader) {
            C35645f0.m144277q(asStreamingRecordReader, "$this$asStreamingRecordReader");
            return new StreamingRecordReaderAdapter(asStreamingRecordReader);
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HprofRecordTag.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[HprofRecordTag.STRING_IN_UTF8.ordinal()] = 1;
            iArr[HprofRecordTag.LOAD_CLASS.ordinal()] = 2;
            iArr[HprofRecordTag.STACK_FRAME.ordinal()] = 3;
            iArr[HprofRecordTag.STACK_TRACE.ordinal()] = 4;
            iArr[HprofRecordTag.ROOT_UNKNOWN.ordinal()] = 5;
            iArr[HprofRecordTag.ROOT_JNI_GLOBAL.ordinal()] = 6;
            iArr[HprofRecordTag.ROOT_JNI_LOCAL.ordinal()] = 7;
            iArr[HprofRecordTag.ROOT_JAVA_FRAME.ordinal()] = 8;
            iArr[HprofRecordTag.ROOT_NATIVE_STACK.ordinal()] = 9;
            iArr[HprofRecordTag.ROOT_STICKY_CLASS.ordinal()] = 10;
            iArr[HprofRecordTag.ROOT_THREAD_BLOCK.ordinal()] = 11;
            iArr[HprofRecordTag.ROOT_MONITOR_USED.ordinal()] = 12;
            iArr[HprofRecordTag.ROOT_THREAD_OBJECT.ordinal()] = 13;
            iArr[HprofRecordTag.ROOT_INTERNED_STRING.ordinal()] = 14;
            iArr[HprofRecordTag.ROOT_FINALIZING.ordinal()] = 15;
            iArr[HprofRecordTag.ROOT_DEBUGGER.ordinal()] = 16;
            iArr[HprofRecordTag.ROOT_REFERENCE_CLEANUP.ordinal()] = 17;
            iArr[HprofRecordTag.ROOT_VM_INTERNAL.ordinal()] = 18;
            iArr[HprofRecordTag.ROOT_JNI_MONITOR.ordinal()] = 19;
            iArr[HprofRecordTag.ROOT_UNREACHABLE.ordinal()] = 20;
            iArr[HprofRecordTag.CLASS_DUMP.ordinal()] = 21;
            iArr[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 22;
            iArr[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 23;
            iArr[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 24;
            iArr[HprofRecordTag.HEAP_DUMP_INFO.ordinal()] = 25;
            iArr[HprofRecordTag.HEAP_DUMP_END.ordinal()] = 26;
        }
    }

    public final long readRecords(@NotNull Set<? extends InterfaceC35725d<? extends HprofRecord>> recordTypes, @NotNull final OnHprofRecordListener listener) {
        C35645f0.m144277q(recordTypes, "recordTypes");
        C35645f0.m144277q(listener, "listener");
        EnumSet<HprofRecordTag> enumSetAsHprofTags = Companion.asHprofTags(recordTypes);
        StreamingHprofReader streamingHprofReader = this.streamingHprofReader;
        OnHprofRecordTagListener.Companion companion = OnHprofRecordTagListener.Companion;
        return streamingHprofReader.readRecords(enumSetAsHprofTags, new OnHprofRecordTagListener() { // from class: com.networkbench.agent.impl.kshark.StreamingRecordReaderAdapter$readRecords$$inlined$invoke$1
            @Override // com.networkbench.agent.impl.kshark.OnHprofRecordTagListener
            public void onHprofRecord(@NotNull HprofRecordTag tag, long j11, @NotNull HprofRecordReader reader) throws IOException {
                C35645f0.m144277q(tag, "tag");
                C35645f0.m144277q(reader, "reader");
                switch (StreamingRecordReaderAdapter.WhenMappings.$EnumSwitchMapping$0[tag.ordinal()]) {
                    case 1:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readStringRecord(j11));
                        return;
                    case 2:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readLoadClassRecord());
                        return;
                    case 3:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readStackFrameRecord());
                        return;
                    case 4:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readStackTraceRecord());
                        return;
                    case 5:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readUnknownGcRootRecord()));
                        return;
                    case 6:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readJniGlobalGcRootRecord()));
                        return;
                    case 7:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readJniLocalGcRootRecord()));
                        return;
                    case 8:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readJavaFrameGcRootRecord()));
                        return;
                    case 9:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readNativeStackGcRootRecord()));
                        return;
                    case 10:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readStickyClassGcRootRecord()));
                        return;
                    case 11:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readThreadBlockGcRootRecord()));
                        return;
                    case 12:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readMonitorUsedGcRootRecord()));
                        return;
                    case 13:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readThreadObjectGcRootRecord()));
                        return;
                    case 14:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readInternedStringGcRootRecord()));
                        return;
                    case 15:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readFinalizingGcRootRecord()));
                        return;
                    case 16:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readDebuggerGcRootRecord()));
                        return;
                    case 17:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readReferenceCleanupGcRootRecord()));
                        return;
                    case 18:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readVmInternalGcRootRecord()));
                        return;
                    case 19:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readJniMonitorGcRootRecord()));
                        return;
                    case 20:
                        listener.onHprofRecord(reader.getBytesRead(), new HprofRecord.HeapDumpRecord.GcRootRecord(reader.readUnreachableGcRootRecord()));
                        return;
                    case 21:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readClassDumpRecord());
                        return;
                    case 22:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readInstanceDumpRecord());
                        return;
                    case 23:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readObjectArrayDumpRecord());
                        return;
                    case 24:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readPrimitiveArrayDumpRecord());
                        return;
                    case 25:
                        listener.onHprofRecord(reader.getBytesRead(), reader.readHeapDumpInfoRecord());
                        return;
                    case 26:
                        listener.onHprofRecord(reader.getBytesRead(), HprofRecord.HeapDumpEndRecord.INSTANCE);
                        return;
                    default:
                        throw new IllegalStateException(("Unexpected heap dump tag " + tag + " at position " + reader.getBytesRead()).toString());
                }
            }
        });
    }

    public StreamingRecordReaderAdapter(@NotNull StreamingHprofReader streamingHprofReader) {
        C35645f0.m144277q(streamingHprofReader, "streamingHprofReader");
        this.streamingHprofReader = streamingHprofReader;
    }
}
