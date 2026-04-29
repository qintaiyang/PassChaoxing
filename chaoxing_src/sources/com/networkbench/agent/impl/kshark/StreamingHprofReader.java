package com.networkbench.agent.impl.kshark;

import java.io.File;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class StreamingHprofReader {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final HprofHeader header;
    private final StreamingSourceProvider sourceProvider;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ StreamingHprofReader readerFor$default(Companion companion, File file, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                hprofHeader = HprofHeader.Companion.parseHeaderOf(file);
            }
            return companion.readerFor(file, hprofHeader);
        }

        @NotNull
        public final StreamingHprofReader readerFor(@NotNull File hprofFile, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            return readerFor(new FileSourceProvider(hprofFile), hprofHeader);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StreamingHprofReader readerFor$default(Companion companion, StreamingSourceProvider streamingSourceProvider, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                BufferedSource bufferedSourceOpenStreamingSource = streamingSourceProvider.openStreamingSource();
                try {
                    HprofHeader headerOf = HprofHeader.Companion.parseHeaderOf(bufferedSourceOpenStreamingSource);
                    C35493b.m143717a(bufferedSourceOpenStreamingSource, null);
                    hprofHeader = headerOf;
                } finally {
                }
            }
            return companion.readerFor(streamingSourceProvider, hprofHeader);
        }

        @NotNull
        public final StreamingHprofReader readerFor(@NotNull StreamingSourceProvider hprofSourceProvider, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            return new StreamingHprofReader(hprofSourceProvider, hprofHeader, null);
        }
    }

    private StreamingHprofReader(StreamingSourceProvider streamingSourceProvider, HprofHeader hprofHeader) {
        this.sourceProvider = streamingSourceProvider;
        this.header = hprofHeader;
    }

    public /* synthetic */ StreamingHprofReader(StreamingSourceProvider streamingSourceProvider, HprofHeader hprofHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(streamingSourceProvider, hprofHeader);
    }

    public final long readRecords(@NotNull Set<? extends HprofRecordTag> recordTags, @NotNull OnHprofRecordTagListener listener) {
        int i11;
        C35645f0.m144277q(recordTags, "recordTags");
        C35645f0.m144277q(listener, "listener");
        BufferedSource bufferedSourceOpenStreamingSource = this.sourceProvider.openStreamingSource();
        try {
            HprofRecordReader hprofRecordReader = new HprofRecordReader(this.header, bufferedSourceOpenStreamingSource);
            hprofRecordReader.skip(this.header.getRecordsPosition());
            int byteSize = PrimitiveType.INT.getByteSize();
            int iSizeOf = hprofRecordReader.sizeOf(2);
            while (!bufferedSourceOpenStreamingSource.mo157153d0()) {
                int unsignedByte = hprofRecordReader.readUnsignedByte();
                hprofRecordReader.skip(byteSize);
                long unsignedInt = hprofRecordReader.readUnsignedInt();
                HprofRecordTag hprofRecordTag = HprofRecordTag.STRING_IN_UTF8;
                if (unsignedByte != hprofRecordTag.getTag()) {
                    HprofRecordTag hprofRecordTag2 = HprofRecordTag.LOAD_CLASS;
                    if (unsignedByte != hprofRecordTag2.getTag()) {
                        HprofRecordTag hprofRecordTag3 = HprofRecordTag.STACK_FRAME;
                        if (unsignedByte != hprofRecordTag3.getTag()) {
                            HprofRecordTag hprofRecordTag4 = HprofRecordTag.STACK_TRACE;
                            if (unsignedByte != hprofRecordTag4.getTag()) {
                                if (unsignedByte != HprofRecordTag.HEAP_DUMP.getTag() && unsignedByte != HprofRecordTag.HEAP_DUMP_SEGMENT.getTag()) {
                                    i11 = byteSize;
                                    HprofRecordTag hprofRecordTag5 = HprofRecordTag.HEAP_DUMP_END;
                                    if (unsignedByte != hprofRecordTag5.getTag()) {
                                        hprofRecordReader.skip(unsignedInt);
                                    } else if (recordTags.contains(hprofRecordTag5)) {
                                        listener.onHprofRecord(hprofRecordTag5, unsignedInt, hprofRecordReader);
                                    }
                                    byteSize = i11;
                                }
                                long bytesRead = hprofRecordReader.getBytesRead();
                                long j11 = 0;
                                int i12 = 0;
                                while (hprofRecordReader.getBytesRead() - bytesRead < unsignedInt) {
                                    long j12 = bytesRead;
                                    long bytesRead2 = hprofRecordReader.getBytesRead();
                                    int unsignedByte2 = hprofRecordReader.readUnsignedByte();
                                    HprofRecordTag hprofRecordTag6 = HprofRecordTag.ROOT_UNKNOWN;
                                    int i13 = byteSize;
                                    long j13 = j11;
                                    if (unsignedByte2 != hprofRecordTag6.getTag()) {
                                        HprofRecordTag hprofRecordTag7 = HprofRecordTag.ROOT_JNI_GLOBAL;
                                        if (unsignedByte2 != hprofRecordTag7.getTag()) {
                                            HprofRecordTag hprofRecordTag8 = HprofRecordTag.ROOT_JNI_LOCAL;
                                            if (unsignedByte2 != hprofRecordTag8.getTag()) {
                                                HprofRecordTag hprofRecordTag9 = HprofRecordTag.ROOT_JAVA_FRAME;
                                                if (unsignedByte2 != hprofRecordTag9.getTag()) {
                                                    HprofRecordTag hprofRecordTag10 = HprofRecordTag.ROOT_NATIVE_STACK;
                                                    if (unsignedByte2 != hprofRecordTag10.getTag()) {
                                                        HprofRecordTag hprofRecordTag11 = HprofRecordTag.ROOT_STICKY_CLASS;
                                                        if (unsignedByte2 != hprofRecordTag11.getTag()) {
                                                            HprofRecordTag hprofRecordTag12 = HprofRecordTag.ROOT_THREAD_BLOCK;
                                                            if (unsignedByte2 != hprofRecordTag12.getTag()) {
                                                                HprofRecordTag hprofRecordTag13 = HprofRecordTag.ROOT_MONITOR_USED;
                                                                if (unsignedByte2 != hprofRecordTag13.getTag()) {
                                                                    HprofRecordTag hprofRecordTag14 = HprofRecordTag.ROOT_THREAD_OBJECT;
                                                                    if (unsignedByte2 != hprofRecordTag14.getTag()) {
                                                                        HprofRecordTag hprofRecordTag15 = HprofRecordTag.ROOT_INTERNED_STRING;
                                                                        if (unsignedByte2 != hprofRecordTag15.getTag()) {
                                                                            HprofRecordTag hprofRecordTag16 = HprofRecordTag.ROOT_FINALIZING;
                                                                            if (unsignedByte2 != hprofRecordTag16.getTag()) {
                                                                                HprofRecordTag hprofRecordTag17 = HprofRecordTag.ROOT_DEBUGGER;
                                                                                if (unsignedByte2 != hprofRecordTag17.getTag()) {
                                                                                    HprofRecordTag hprofRecordTag18 = HprofRecordTag.ROOT_REFERENCE_CLEANUP;
                                                                                    if (unsignedByte2 != hprofRecordTag18.getTag()) {
                                                                                        HprofRecordTag hprofRecordTag19 = HprofRecordTag.ROOT_VM_INTERNAL;
                                                                                        if (unsignedByte2 != hprofRecordTag19.getTag()) {
                                                                                            HprofRecordTag hprofRecordTag20 = HprofRecordTag.ROOT_JNI_MONITOR;
                                                                                            if (unsignedByte2 != hprofRecordTag20.getTag()) {
                                                                                                HprofRecordTag hprofRecordTag21 = HprofRecordTag.ROOT_UNREACHABLE;
                                                                                                if (unsignedByte2 != hprofRecordTag21.getTag()) {
                                                                                                    HprofRecordTag hprofRecordTag22 = HprofRecordTag.CLASS_DUMP;
                                                                                                    if (unsignedByte2 != hprofRecordTag22.getTag()) {
                                                                                                        HprofRecordTag hprofRecordTag23 = HprofRecordTag.INSTANCE_DUMP;
                                                                                                        if (unsignedByte2 != hprofRecordTag23.getTag()) {
                                                                                                            HprofRecordTag hprofRecordTag24 = HprofRecordTag.OBJECT_ARRAY_DUMP;
                                                                                                            if (unsignedByte2 != hprofRecordTag24.getTag()) {
                                                                                                                HprofRecordTag hprofRecordTag25 = HprofRecordTag.PRIMITIVE_ARRAY_DUMP;
                                                                                                                if (unsignedByte2 != hprofRecordTag25.getTag()) {
                                                                                                                    HprofRecordTag hprofRecordTag26 = HprofRecordTag.PRIMITIVE_ARRAY_NODATA;
                                                                                                                    if (unsignedByte2 == hprofRecordTag26.getTag()) {
                                                                                                                        throw new UnsupportedOperationException(hprofRecordTag26 + " cannot be parsed");
                                                                                                                    }
                                                                                                                    HprofRecordTag hprofRecordTag27 = HprofRecordTag.HEAP_DUMP_INFO;
                                                                                                                    if (unsignedByte2 != hprofRecordTag27.getTag()) {
                                                                                                                        StringBuilder sb2 = new StringBuilder();
                                                                                                                        sb2.append("Unknown tag ");
                                                                                                                        String str = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(unsignedByte2)}, 1));
                                                                                                                        C35645f0.m144268h(str, "java.lang.String.format(this, *args)");
                                                                                                                        sb2.append(str);
                                                                                                                        sb2.append(" at ");
                                                                                                                        sb2.append(bytesRead2);
                                                                                                                        sb2.append(" after ");
                                                                                                                        String str2 = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1));
                                                                                                                        C35645f0.m144268h(str2, "java.lang.String.format(this, *args)");
                                                                                                                        sb2.append(str2);
                                                                                                                        sb2.append(" at ");
                                                                                                                        sb2.append(j13);
                                                                                                                        throw new IllegalStateException(sb2.toString());
                                                                                                                    }
                                                                                                                    if (recordTags.contains(hprofRecordTag27)) {
                                                                                                                        listener.onHprofRecord(hprofRecordTag27, -1L, hprofRecordReader);
                                                                                                                    } else {
                                                                                                                        hprofRecordReader.skipHeapDumpInfoRecord();
                                                                                                                    }
                                                                                                                } else if (recordTags.contains(hprofRecordTag25)) {
                                                                                                                    listener.onHprofRecord(hprofRecordTag25, -1L, hprofRecordReader);
                                                                                                                } else {
                                                                                                                    hprofRecordReader.skipPrimitiveArrayDumpRecord();
                                                                                                                }
                                                                                                            } else if (recordTags.contains(hprofRecordTag24)) {
                                                                                                                listener.onHprofRecord(hprofRecordTag24, -1L, hprofRecordReader);
                                                                                                            } else {
                                                                                                                hprofRecordReader.skipObjectArrayDumpRecord();
                                                                                                            }
                                                                                                        } else if (recordTags.contains(hprofRecordTag23)) {
                                                                                                            listener.onHprofRecord(hprofRecordTag23, -1L, hprofRecordReader);
                                                                                                        } else {
                                                                                                            hprofRecordReader.skipInstanceDumpRecord();
                                                                                                        }
                                                                                                    } else if (recordTags.contains(hprofRecordTag22)) {
                                                                                                        listener.onHprofRecord(hprofRecordTag22, -1L, hprofRecordReader);
                                                                                                    } else {
                                                                                                        hprofRecordReader.skipClassDumpRecord();
                                                                                                    }
                                                                                                } else if (recordTags.contains(hprofRecordTag21)) {
                                                                                                    listener.onHprofRecord(hprofRecordTag21, -1L, hprofRecordReader);
                                                                                                } else {
                                                                                                    hprofRecordReader.skip(iSizeOf);
                                                                                                }
                                                                                            } else if (recordTags.contains(hprofRecordTag20)) {
                                                                                                listener.onHprofRecord(hprofRecordTag20, -1L, hprofRecordReader);
                                                                                            } else {
                                                                                                hprofRecordReader.skip(iSizeOf + i13 + i13);
                                                                                            }
                                                                                        } else if (recordTags.contains(hprofRecordTag19)) {
                                                                                            listener.onHprofRecord(hprofRecordTag19, -1L, hprofRecordReader);
                                                                                        } else {
                                                                                            hprofRecordReader.skip(iSizeOf);
                                                                                        }
                                                                                    } else if (recordTags.contains(hprofRecordTag18)) {
                                                                                        listener.onHprofRecord(hprofRecordTag18, -1L, hprofRecordReader);
                                                                                    } else {
                                                                                        hprofRecordReader.skip(iSizeOf);
                                                                                    }
                                                                                } else if (recordTags.contains(hprofRecordTag17)) {
                                                                                    listener.onHprofRecord(hprofRecordTag17, -1L, hprofRecordReader);
                                                                                } else {
                                                                                    hprofRecordReader.skip(iSizeOf);
                                                                                }
                                                                            } else if (recordTags.contains(hprofRecordTag16)) {
                                                                                listener.onHprofRecord(hprofRecordTag16, -1L, hprofRecordReader);
                                                                            } else {
                                                                                hprofRecordReader.skip(iSizeOf);
                                                                            }
                                                                        } else if (recordTags.contains(hprofRecordTag15)) {
                                                                            listener.onHprofRecord(hprofRecordTag15, -1L, hprofRecordReader);
                                                                        } else {
                                                                            hprofRecordReader.skip(iSizeOf);
                                                                        }
                                                                    } else if (recordTags.contains(hprofRecordTag14)) {
                                                                        listener.onHprofRecord(hprofRecordTag14, -1L, hprofRecordReader);
                                                                    } else {
                                                                        hprofRecordReader.skip(iSizeOf + i13 + i13);
                                                                    }
                                                                } else if (recordTags.contains(hprofRecordTag13)) {
                                                                    listener.onHprofRecord(hprofRecordTag13, -1L, hprofRecordReader);
                                                                } else {
                                                                    hprofRecordReader.skip(iSizeOf);
                                                                }
                                                            } else if (recordTags.contains(hprofRecordTag12)) {
                                                                listener.onHprofRecord(hprofRecordTag12, -1L, hprofRecordReader);
                                                            } else {
                                                                hprofRecordReader.skip(iSizeOf + i13);
                                                            }
                                                        } else if (recordTags.contains(hprofRecordTag11)) {
                                                            listener.onHprofRecord(hprofRecordTag11, -1L, hprofRecordReader);
                                                        } else {
                                                            hprofRecordReader.skip(iSizeOf);
                                                        }
                                                    } else if (recordTags.contains(hprofRecordTag10)) {
                                                        listener.onHprofRecord(hprofRecordTag10, -1L, hprofRecordReader);
                                                    } else {
                                                        hprofRecordReader.skip(iSizeOf + i13);
                                                    }
                                                } else if (recordTags.contains(hprofRecordTag9)) {
                                                    listener.onHprofRecord(hprofRecordTag9, -1L, hprofRecordReader);
                                                } else {
                                                    hprofRecordReader.skip(iSizeOf + i13 + i13);
                                                }
                                            } else if (recordTags.contains(hprofRecordTag8)) {
                                                listener.onHprofRecord(hprofRecordTag8, -1L, hprofRecordReader);
                                            } else {
                                                hprofRecordReader.skip(iSizeOf + i13 + i13);
                                            }
                                        } else if (recordTags.contains(hprofRecordTag7)) {
                                            listener.onHprofRecord(hprofRecordTag7, -1L, hprofRecordReader);
                                        } else {
                                            hprofRecordReader.skip(iSizeOf + iSizeOf);
                                        }
                                    } else if (recordTags.contains(hprofRecordTag6)) {
                                        listener.onHprofRecord(hprofRecordTag6, -1L, hprofRecordReader);
                                    } else {
                                        hprofRecordReader.skip(iSizeOf);
                                    }
                                    j11 = bytesRead2;
                                    i12 = unsignedByte2;
                                    bytesRead = j12;
                                    byteSize = i13;
                                }
                            } else if (recordTags.contains(hprofRecordTag4)) {
                                listener.onHprofRecord(hprofRecordTag4, unsignedInt, hprofRecordReader);
                            } else {
                                hprofRecordReader.skip(unsignedInt);
                            }
                        } else if (recordTags.contains(hprofRecordTag3)) {
                            listener.onHprofRecord(hprofRecordTag3, unsignedInt, hprofRecordReader);
                        } else {
                            hprofRecordReader.skip(unsignedInt);
                        }
                    } else if (recordTags.contains(hprofRecordTag2)) {
                        listener.onHprofRecord(hprofRecordTag2, unsignedInt, hprofRecordReader);
                    } else {
                        hprofRecordReader.skip(unsignedInt);
                    }
                } else if (recordTags.contains(hprofRecordTag)) {
                    listener.onHprofRecord(hprofRecordTag, unsignedInt, hprofRecordReader);
                } else {
                    hprofRecordReader.skip(unsignedInt);
                }
                i11 = byteSize;
                byteSize = i11;
            }
            long bytesRead3 = hprofRecordReader.getBytesRead();
            C35493b.m143717a(bufferedSourceOpenStreamingSource, null);
            return bytesRead3;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(bufferedSourceOpenStreamingSource, th2);
                throw th3;
            }
        }
    }
}
