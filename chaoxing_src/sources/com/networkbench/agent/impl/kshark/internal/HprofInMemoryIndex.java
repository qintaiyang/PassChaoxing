package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.HprofHeader;
import com.networkbench.agent.impl.kshark.HprofRecordReader;
import com.networkbench.agent.impl.kshark.HprofRecordTag;
import com.networkbench.agent.impl.kshark.HprofVersion;
import com.networkbench.agent.impl.kshark.OnHprofRecordTagListener;
import com.networkbench.agent.impl.kshark.PrimitiveType;
import com.networkbench.agent.impl.kshark.ProguardMapping;
import com.networkbench.agent.impl.kshark.SharkLog;
import com.networkbench.agent.impl.kshark.StreamingHprofReader;
import com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex;
import com.networkbench.agent.impl.kshark.internal.IndexedObject;
import com.networkbench.agent.impl.kshark.internal.UnsortedByteEntries;
import com.networkbench.agent.impl.kshark.internal.hppc.IntObjectPair;
import com.networkbench.agent.impl.kshark.internal.hppc.LongLongPair;
import com.networkbench.agent.impl.kshark.internal.hppc.LongLongScatterMap;
import com.networkbench.agent.impl.kshark.internal.hppc.LongObjectPair;
import com.networkbench.agent.impl.kshark.internal.hppc.LongObjectScatterMap;
import com.networkbench.agent.impl.kshark.internal.hppc.TuplesKt;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C35467d2;
import kotlin.C35487h2;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofInMemoryIndex {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int bytesForClassSize;
    private final int bytesForInstanceSize;
    private final int bytesForObjectArraySize;
    private final int bytesForPrimitiveArraySize;
    private final int classFieldsIndexSize;

    @NotNull
    private final ClassFieldsReader classFieldsReader;
    private final SortedBytesMap classIndex;
    private final LongLongScatterMap classNames;
    private final List<GcRoot> gcRoots;
    private final LongObjectScatterMap<String> hprofStringCache;
    private final SortedBytesMap instanceIndex;
    private final SortedBytesMap objectArrayIndex;
    private final int positionSize;
    private final SortedBytesMap primitiveArrayIndex;
    private final ProguardMapping proguardMapping;
    private final boolean useForwardSlashClassPackageSeparator;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder implements OnHprofRecordTagListener {
        private final int bytesForClassSize;
        private final int bytesForInstanceSize;
        private final int bytesForObjectArraySize;
        private final int bytesForPrimitiveArraySize;
        private final byte[] classFieldBytes;
        private int classFieldsIndex;
        private final int classFieldsIndexSize;
        private final int classFieldsTotalBytes;
        private final UnsortedByteEntries classIndex;
        private final LongLongScatterMap classNames;
        private final List<GcRoot> gcRoots;
        private final LongObjectScatterMap<String> hprofStringCache;
        private final int identifierSize;
        private final UnsortedByteEntries instanceIndex;
        private final UnsortedByteEntries objectArrayIndex;
        private final int positionSize;
        private final UnsortedByteEntries primitiveArrayIndex;

        private final void copyToClassFields(HprofRecordReader hprofRecordReader, int i11) {
            int i12 = 1;
            if (1 > i11) {
                return;
            }
            while (true) {
                byte[] bArr = this.classFieldBytes;
                int i13 = this.classFieldsIndex;
                this.classFieldsIndex = i13 + 1;
                bArr[i13] = hprofRecordReader.readByte();
                if (i12 == i11) {
                    return;
                } else {
                    i12++;
                }
            }
        }

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HprofRecordTag.values().length];
                $EnumSwitchMapping$0 = iArr;
                iArr[HprofRecordTag.STRING_IN_UTF8.ordinal()] = 1;
                iArr[HprofRecordTag.LOAD_CLASS.ordinal()] = 2;
                iArr[HprofRecordTag.ROOT_UNKNOWN.ordinal()] = 3;
                iArr[HprofRecordTag.ROOT_JNI_GLOBAL.ordinal()] = 4;
                iArr[HprofRecordTag.ROOT_JNI_LOCAL.ordinal()] = 5;
                iArr[HprofRecordTag.ROOT_JAVA_FRAME.ordinal()] = 6;
                iArr[HprofRecordTag.ROOT_NATIVE_STACK.ordinal()] = 7;
                iArr[HprofRecordTag.ROOT_STICKY_CLASS.ordinal()] = 8;
                iArr[HprofRecordTag.ROOT_THREAD_BLOCK.ordinal()] = 9;
                iArr[HprofRecordTag.ROOT_MONITOR_USED.ordinal()] = 10;
                iArr[HprofRecordTag.ROOT_THREAD_OBJECT.ordinal()] = 11;
                iArr[HprofRecordTag.ROOT_INTERNED_STRING.ordinal()] = 12;
                iArr[HprofRecordTag.ROOT_FINALIZING.ordinal()] = 13;
                iArr[HprofRecordTag.ROOT_DEBUGGER.ordinal()] = 14;
                iArr[HprofRecordTag.ROOT_REFERENCE_CLEANUP.ordinal()] = 15;
                iArr[HprofRecordTag.ROOT_VM_INTERNAL.ordinal()] = 16;
                iArr[HprofRecordTag.ROOT_JNI_MONITOR.ordinal()] = 17;
                iArr[HprofRecordTag.ROOT_UNREACHABLE.ordinal()] = 18;
                iArr[HprofRecordTag.CLASS_DUMP.ordinal()] = 19;
                iArr[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 20;
                iArr[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 21;
                iArr[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 22;
            }
        }

        public Builder(boolean z11, long j11, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
            this.bytesForClassSize = i15;
            this.bytesForInstanceSize = i16;
            this.bytesForObjectArraySize = i17;
            this.bytesForPrimitiveArraySize = i18;
            this.classFieldsTotalBytes = i19;
            int i21 = z11 ? 8 : 4;
            this.identifierSize = i21;
            Companion companion = HprofInMemoryIndex.Companion;
            int iByteSizeForUnsigned = companion.byteSizeForUnsigned(j11);
            this.positionSize = iByteSizeForUnsigned;
            int iByteSizeForUnsigned2 = companion.byteSizeForUnsigned(i19);
            this.classFieldsIndexSize = iByteSizeForUnsigned2;
            this.hprofStringCache = new LongObjectScatterMap<>();
            this.classNames = new LongLongScatterMap(i11);
            this.classFieldBytes = new byte[i19];
            this.classIndex = new UnsortedByteEntries(iByteSizeForUnsigned + i21 + 4 + i15 + iByteSizeForUnsigned2, z11, i11, 0.0d, 8, null);
            this.instanceIndex = new UnsortedByteEntries(iByteSizeForUnsigned + i21 + i16, z11, i12, 0.0d, 8, null);
            this.objectArrayIndex = new UnsortedByteEntries(i21 + iByteSizeForUnsigned + i17, z11, i13, 0.0d, 8, null);
            this.primitiveArrayIndex = new UnsortedByteEntries(iByteSizeForUnsigned + 1 + i18, z11, i14, 0.0d, 8, null);
            this.gcRoots = new ArrayList();
        }

        private final short lastClassFieldsShort() {
            byte[] bArr = this.classFieldBytes;
            int i11 = this.classFieldsIndex;
            return (short) ((bArr[i11 - 1] & 255) | ((bArr[i11 - 2] & 255) << 8));
        }

        @NotNull
        public final HprofInMemoryIndex buildIndex(@Nullable ProguardMapping proguardMapping, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            if (this.classFieldsIndex == this.classFieldBytes.length) {
                return new HprofInMemoryIndex(this.positionSize, this.hprofStringCache, this.classNames, this.classIndex.moveToSortedMap(), this.instanceIndex.moveToSortedMap(), this.objectArrayIndex.moveToSortedMap(), this.primitiveArrayIndex.moveToSortedMap(), this.gcRoots, proguardMapping, this.bytesForClassSize, this.bytesForInstanceSize, this.bytesForObjectArraySize, this.bytesForPrimitiveArraySize, hprofHeader.getVersion() != HprofVersion.ANDROID, new ClassFieldsReader(this.identifierSize, this.classFieldBytes), this.classFieldsIndexSize, null);
            }
            throw new IllegalArgumentException(("Read " + this.classFieldsIndex + " into fields bytes instead of expected " + this.classFieldBytes.length).toString());
        }

        public final int getBytesForClassSize() {
            return this.bytesForClassSize;
        }

        public final int getBytesForInstanceSize() {
            return this.bytesForInstanceSize;
        }

        public final int getBytesForObjectArraySize() {
            return this.bytesForObjectArraySize;
        }

        public final int getBytesForPrimitiveArraySize() {
            return this.bytesForPrimitiveArraySize;
        }

        public final int getClassFieldsTotalBytes() {
            return this.classFieldsTotalBytes;
        }

        @Override // com.networkbench.agent.impl.kshark.OnHprofRecordTagListener
        public void onHprofRecord(@NotNull HprofRecordTag tag, long j11, @NotNull HprofRecordReader reader) throws IOException {
            C35645f0.m144277q(tag, "tag");
            C35645f0.m144277q(reader, "reader");
            switch (WhenMappings.$EnumSwitchMapping$0[tag.ordinal()]) {
                case 1:
                    this.hprofStringCache.set(reader.readId(), reader.readUtf8(j11 - this.identifierSize));
                    return;
                case 2:
                    PrimitiveType primitiveType = PrimitiveType.INT;
                    reader.skip(primitiveType.getByteSize());
                    long id2 = reader.readId();
                    reader.skip(primitiveType.getByteSize());
                    this.classNames.set(id2, reader.readId());
                    return;
                case 3:
                    GcRoot.Unknown unknownGcRootRecord = reader.readUnknownGcRootRecord();
                    if (unknownGcRootRecord.getId() != 0) {
                        this.gcRoots.add(unknownGcRootRecord);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    return;
                case 4:
                    GcRoot.JniGlobal jniGlobalGcRootRecord = reader.readJniGlobalGcRootRecord();
                    if (jniGlobalGcRootRecord.getId() != 0) {
                        this.gcRoots.add(jniGlobalGcRootRecord);
                    }
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    return;
                case 5:
                    GcRoot.JniLocal jniLocalGcRootRecord = reader.readJniLocalGcRootRecord();
                    if (jniLocalGcRootRecord.getId() != 0) {
                        this.gcRoots.add(jniLocalGcRootRecord);
                    }
                    C35487h2 c35487h23 = C35487h2.f133515a;
                    return;
                case 6:
                    GcRoot.JavaFrame javaFrameGcRootRecord = reader.readJavaFrameGcRootRecord();
                    if (javaFrameGcRootRecord.getId() != 0) {
                        this.gcRoots.add(javaFrameGcRootRecord);
                    }
                    C35487h2 c35487h24 = C35487h2.f133515a;
                    return;
                case 7:
                    GcRoot.NativeStack nativeStackGcRootRecord = reader.readNativeStackGcRootRecord();
                    if (nativeStackGcRootRecord.getId() != 0) {
                        this.gcRoots.add(nativeStackGcRootRecord);
                    }
                    C35487h2 c35487h25 = C35487h2.f133515a;
                    return;
                case 8:
                    GcRoot.StickyClass stickyClassGcRootRecord = reader.readStickyClassGcRootRecord();
                    if (stickyClassGcRootRecord.getId() != 0) {
                        this.gcRoots.add(stickyClassGcRootRecord);
                    }
                    C35487h2 c35487h26 = C35487h2.f133515a;
                    return;
                case 9:
                    GcRoot.ThreadBlock threadBlockGcRootRecord = reader.readThreadBlockGcRootRecord();
                    if (threadBlockGcRootRecord.getId() != 0) {
                        this.gcRoots.add(threadBlockGcRootRecord);
                    }
                    C35487h2 c35487h27 = C35487h2.f133515a;
                    return;
                case 10:
                    GcRoot.MonitorUsed monitorUsedGcRootRecord = reader.readMonitorUsedGcRootRecord();
                    if (monitorUsedGcRootRecord.getId() != 0) {
                        this.gcRoots.add(monitorUsedGcRootRecord);
                    }
                    C35487h2 c35487h28 = C35487h2.f133515a;
                    return;
                case 11:
                    GcRoot.ThreadObject threadObjectGcRootRecord = reader.readThreadObjectGcRootRecord();
                    if (threadObjectGcRootRecord.getId() != 0) {
                        this.gcRoots.add(threadObjectGcRootRecord);
                    }
                    C35487h2 c35487h29 = C35487h2.f133515a;
                    return;
                case 12:
                    GcRoot.InternedString internedStringGcRootRecord = reader.readInternedStringGcRootRecord();
                    if (internedStringGcRootRecord.getId() != 0) {
                        this.gcRoots.add(internedStringGcRootRecord);
                    }
                    C35487h2 c35487h210 = C35487h2.f133515a;
                    return;
                case 13:
                    GcRoot.Finalizing finalizingGcRootRecord = reader.readFinalizingGcRootRecord();
                    if (finalizingGcRootRecord.getId() != 0) {
                        this.gcRoots.add(finalizingGcRootRecord);
                    }
                    C35487h2 c35487h211 = C35487h2.f133515a;
                    return;
                case 14:
                    GcRoot.Debugger debuggerGcRootRecord = reader.readDebuggerGcRootRecord();
                    if (debuggerGcRootRecord.getId() != 0) {
                        this.gcRoots.add(debuggerGcRootRecord);
                    }
                    C35487h2 c35487h212 = C35487h2.f133515a;
                    return;
                case 15:
                    GcRoot.ReferenceCleanup referenceCleanupGcRootRecord = reader.readReferenceCleanupGcRootRecord();
                    if (referenceCleanupGcRootRecord.getId() != 0) {
                        this.gcRoots.add(referenceCleanupGcRootRecord);
                    }
                    C35487h2 c35487h213 = C35487h2.f133515a;
                    return;
                case 16:
                    GcRoot.VmInternal vmInternalGcRootRecord = reader.readVmInternalGcRootRecord();
                    if (vmInternalGcRootRecord.getId() != 0) {
                        this.gcRoots.add(vmInternalGcRootRecord);
                    }
                    C35487h2 c35487h214 = C35487h2.f133515a;
                    return;
                case 17:
                    GcRoot.JniMonitor jniMonitorGcRootRecord = reader.readJniMonitorGcRootRecord();
                    if (jniMonitorGcRootRecord.getId() != 0) {
                        this.gcRoots.add(jniMonitorGcRootRecord);
                    }
                    C35487h2 c35487h215 = C35487h2.f133515a;
                    return;
                case 18:
                    GcRoot.Unreachable unreachableGcRootRecord = reader.readUnreachableGcRootRecord();
                    if (unreachableGcRootRecord.getId() != 0) {
                        this.gcRoots.add(unreachableGcRootRecord);
                    }
                    C35487h2 c35487h216 = C35487h2.f133515a;
                    return;
                case 19:
                    long bytesRead = reader.getBytesRead();
                    long id3 = reader.readId();
                    reader.skip(PrimitiveType.INT.getByteSize());
                    long id4 = reader.readId();
                    reader.skip(this.identifierSize * 5);
                    int i11 = reader.readInt();
                    reader.skipClassDumpConstantPool();
                    int i12 = this.classFieldsIndex;
                    long bytesRead2 = reader.getBytesRead();
                    copyToClassFields(reader, 2);
                    int iLastClassFieldsShort = lastClassFieldsShort() & C35467d2.f133506d;
                    for (int i13 = 0; i13 < iLastClassFieldsShort; i13++) {
                        copyToClassFields(reader, this.identifierSize);
                        copyToClassFields(reader, 1);
                        int i14 = this.classFieldBytes[this.classFieldsIndex - 1] & 255;
                        if (i14 == 2) {
                            copyToClassFields(reader, this.identifierSize);
                        } else {
                            copyToClassFields(reader, ((Number) C35391k1.m142618K(PrimitiveType.Companion.getByteSizeByHprofType(), Integer.valueOf(i14))).intValue());
                        }
                    }
                    copyToClassFields(reader, 2);
                    int iLastClassFieldsShort2 = lastClassFieldsShort() & C35467d2.f133506d;
                    for (int i15 = 0; i15 < iLastClassFieldsShort2; i15++) {
                        copyToClassFields(reader, this.identifierSize);
                        copyToClassFields(reader, 1);
                    }
                    int bytesRead3 = (int) (reader.getBytesRead() - bytesRead2);
                    long bytesRead4 = reader.getBytesRead() - bytesRead;
                    UnsortedByteEntries.MutableByteSubArray mutableByteSubArrayAppend = this.classIndex.append(id3);
                    mutableByteSubArrayAppend.writeTruncatedLong(bytesRead, this.positionSize);
                    mutableByteSubArrayAppend.writeId(id4);
                    mutableByteSubArrayAppend.writeInt(i11);
                    mutableByteSubArrayAppend.writeTruncatedLong(bytesRead4, this.bytesForClassSize);
                    mutableByteSubArrayAppend.writeTruncatedLong(i12, this.classFieldsIndexSize);
                    C35487h2 c35487h217 = C35487h2.f133515a;
                    int i16 = i12 + bytesRead3;
                    if (i16 == this.classFieldsIndex) {
                        return;
                    }
                    throw new IllegalArgumentException(("Expected " + this.classFieldsIndex + " to have moved by " + bytesRead3 + " and be equal to " + i16).toString());
                case 20:
                    long bytesRead5 = reader.getBytesRead();
                    long id5 = reader.readId();
                    reader.skip(PrimitiveType.INT.getByteSize());
                    long id6 = reader.readId();
                    reader.skip(reader.readInt());
                    long bytesRead6 = reader.getBytesRead() - bytesRead5;
                    UnsortedByteEntries.MutableByteSubArray mutableByteSubArrayAppend2 = this.instanceIndex.append(id5);
                    mutableByteSubArrayAppend2.writeTruncatedLong(bytesRead5, this.positionSize);
                    mutableByteSubArrayAppend2.writeId(id6);
                    mutableByteSubArrayAppend2.writeTruncatedLong(bytesRead6, this.bytesForInstanceSize);
                    C35487h2 c35487h218 = C35487h2.f133515a;
                    return;
                case 21:
                    long bytesRead7 = reader.getBytesRead();
                    long id7 = reader.readId();
                    reader.skip(PrimitiveType.INT.getByteSize());
                    int i17 = reader.readInt();
                    long id8 = reader.readId();
                    reader.skip(this.identifierSize * i17);
                    long bytesRead8 = reader.getBytesRead() - bytesRead7;
                    UnsortedByteEntries.MutableByteSubArray mutableByteSubArrayAppend3 = this.objectArrayIndex.append(id7);
                    mutableByteSubArrayAppend3.writeTruncatedLong(bytesRead7, this.positionSize);
                    mutableByteSubArrayAppend3.writeId(id8);
                    mutableByteSubArrayAppend3.writeTruncatedLong(bytesRead8, this.bytesForObjectArraySize);
                    C35487h2 c35487h219 = C35487h2.f133515a;
                    return;
                case 22:
                    long bytesRead9 = reader.getBytesRead();
                    long id9 = reader.readId();
                    reader.skip(PrimitiveType.INT.getByteSize());
                    int i18 = reader.readInt();
                    PrimitiveType primitiveType2 = (PrimitiveType) C35391k1.m142618K(PrimitiveType.Companion.getPrimitiveTypeByHprofType(), Integer.valueOf(reader.readUnsignedByte()));
                    reader.skip(i18 * primitiveType2.getByteSize());
                    long bytesRead10 = reader.getBytesRead() - bytesRead9;
                    UnsortedByteEntries.MutableByteSubArray mutableByteSubArrayAppend4 = this.primitiveArrayIndex.append(id9);
                    mutableByteSubArrayAppend4.writeTruncatedLong(bytesRead9, this.positionSize);
                    mutableByteSubArrayAppend4.writeByte((byte) primitiveType2.ordinal());
                    mutableByteSubArrayAppend4.writeTruncatedLong(bytesRead10, this.bytesForPrimitiveArraySize);
                    C35487h2 c35487h220 = C35487h2.f133515a;
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int byteSizeForUnsigned(long j11) {
            int i11 = 0;
            while (j11 != 0) {
                j11 >>= 8;
                i11++;
            }
            return i11;
        }

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HprofRecordTag.values().length];
                $EnumSwitchMapping$0 = iArr;
                iArr[HprofRecordTag.CLASS_DUMP.ordinal()] = 1;
                iArr[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 2;
                iArr[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 3;
                iArr[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 4;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HprofInMemoryIndex indexHprof(@NotNull StreamingHprofReader reader, @NotNull HprofHeader hprofHeader, @Nullable ProguardMapping proguardMapping, @NotNull Set<? extends HprofRecordTag> indexedGcRootTags) {
            C35645f0.m144277q(reader, "reader");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            C35645f0.m144277q(indexedGcRootTags, "indexedGcRootTags");
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = 0L;
            final Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = 0L;
            final Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = 0L;
            final Ref.LongRef longRef4 = new Ref.LongRef();
            longRef4.element = 0L;
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 0;
            final Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = 0;
            final Ref.IntRef intRef4 = new Ref.IntRef();
            intRef4.element = 0;
            final Ref.IntRef intRef5 = new Ref.IntRef();
            intRef5.element = 0;
            HprofRecordTag hprofRecordTag = HprofRecordTag.CLASS_DUMP;
            HprofRecordTag hprofRecordTag2 = HprofRecordTag.INSTANCE_DUMP;
            HprofRecordTag hprofRecordTag3 = HprofRecordTag.OBJECT_ARRAY_DUMP;
            HprofRecordTag hprofRecordTag4 = HprofRecordTag.PRIMITIVE_ARRAY_DUMP;
            Set<? extends HprofRecordTag> setOf = EnumSet.of(hprofRecordTag, hprofRecordTag2, hprofRecordTag3, hprofRecordTag4);
            C35645f0.m144268h(setOf, "EnumSet.of(CLASS_DUMP, I…MP, PRIMITIVE_ARRAY_DUMP)");
            OnHprofRecordTagListener.Companion companion = OnHprofRecordTagListener.Companion;
            Builder builder = new Builder(hprofHeader.getIdentifierByteSize() == 8, reader.readRecords(setOf, new OnHprofRecordTagListener() { // from class: com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex$Companion$indexHprof$$inlined$invoke$1
                @Override // com.networkbench.agent.impl.kshark.OnHprofRecordTagListener
                public void onHprofRecord(@NotNull HprofRecordTag tag, long j11, @NotNull HprofRecordReader reader2) throws IOException {
                    C35645f0.m144277q(tag, "tag");
                    C35645f0.m144277q(reader2, "reader");
                    long bytesRead = reader2.getBytesRead();
                    int i11 = HprofInMemoryIndex.Companion.WhenMappings.$EnumSwitchMapping$0[tag.ordinal()];
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    return;
                                }
                                intRef4.element++;
                                reader2.skipPrimitiveArrayDumpRecord();
                                Ref.LongRef longRef5 = longRef4;
                                longRef5.element = Math.max(longRef5.element, reader2.getBytesRead() - bytesRead);
                                return;
                            }
                            intRef3.element++;
                            reader2.skipObjectArrayDumpRecord();
                            Ref.LongRef longRef6 = longRef3;
                            longRef6.element = Math.max(longRef6.element, reader2.getBytesRead() - bytesRead);
                            return;
                        }
                        intRef2.element++;
                        reader2.skipInstanceDumpRecord();
                        Ref.LongRef longRef7 = longRef2;
                        longRef7.element = Math.max(longRef7.element, reader2.getBytesRead() - bytesRead);
                        return;
                    }
                    intRef.element++;
                    reader2.skipClassDumpHeader();
                    long bytesRead2 = reader2.getBytesRead();
                    reader2.skipClassDumpStaticFields();
                    reader2.skipClassDumpFields();
                    Ref.LongRef longRef8 = longRef;
                    longRef8.element = Math.max(longRef8.element, reader2.getBytesRead() - bytesRead);
                    intRef5.element += (int) (reader2.getBytesRead() - bytesRead2);
                }
            }), intRef.element, intRef2.element, intRef3.element, intRef4.element, byteSizeForUnsigned(longRef.element), byteSizeForUnsigned(longRef2.element), byteSizeForUnsigned(longRef3.element), byteSizeForUnsigned(longRef4.element), intRef5.element);
            EnumSet enumSetOf = EnumSet.of(HprofRecordTag.STRING_IN_UTF8, HprofRecordTag.LOAD_CLASS, hprofRecordTag, hprofRecordTag2, hprofRecordTag3, hprofRecordTag4);
            C35645f0.m144268h(enumSetOf, "EnumSet.of(\n        STRI…MITIVE_ARRAY_DUMP\n      )");
            reader.readRecords(C35427w1.m143451C(enumSetOf, C35411r0.m143350n3(HprofRecordTag.Companion.getRootTags(), indexedGcRootTags)), builder);
            SharkLog.Logger logger = SharkLog.INSTANCE.getLogger();
            if (logger != null) {
                logger.mo118655d("classCount:" + intRef.element + " instanceCount:" + intRef2.element + C34207e.f129636e + "objectArrayCount:" + intRef3.element + " primitiveArrayCount:" + intRef4.element);
            }
            return builder.buildIndex(proguardMapping, hprofHeader);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private HprofInMemoryIndex(int i11, LongObjectScatterMap<String> longObjectScatterMap, LongLongScatterMap longLongScatterMap, SortedBytesMap sortedBytesMap, SortedBytesMap sortedBytesMap2, SortedBytesMap sortedBytesMap3, SortedBytesMap sortedBytesMap4, List<? extends GcRoot> list, ProguardMapping proguardMapping, int i12, int i13, int i14, int i15, boolean z11, ClassFieldsReader classFieldsReader, int i16) {
        this.positionSize = i11;
        this.hprofStringCache = longObjectScatterMap;
        this.classNames = longLongScatterMap;
        this.classIndex = sortedBytesMap;
        this.instanceIndex = sortedBytesMap2;
        this.objectArrayIndex = sortedBytesMap3;
        this.primitiveArrayIndex = sortedBytesMap4;
        this.gcRoots = list;
        this.proguardMapping = proguardMapping;
        this.bytesForClassSize = i12;
        this.bytesForInstanceSize = i13;
        this.bytesForObjectArraySize = i14;
        this.bytesForPrimitiveArraySize = i15;
        this.useForwardSlashClassPackageSeparator = z11;
        this.classFieldsReader = classFieldsReader;
        this.classFieldsIndexSize = i16;
    }

    @NotNull
    public final LongObjectPair<IndexedObject> objectAtIndex(int i11) {
        if (!(i11 > 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i11 < this.classIndex.getSize()) {
            return TuplesKt.m118659to(this.classIndex.keyAt(i11), readClass(this.classIndex.getAtIndex(i11)));
        }
        int size = i11 - this.classIndex.getSize();
        if (size < this.instanceIndex.getSize()) {
            long jKeyAt = this.instanceIndex.keyAt(size);
            ByteSubArray atIndex = this.instanceIndex.getAtIndex(size);
            return TuplesKt.m118659to(jKeyAt, new IndexedObject.IndexedInstance(atIndex.readTruncatedLong(this.positionSize), atIndex.readId(), atIndex.readTruncatedLong(this.bytesForInstanceSize)));
        }
        int size2 = size - this.instanceIndex.getSize();
        if (size2 < this.objectArrayIndex.getSize()) {
            long jKeyAt2 = this.objectArrayIndex.keyAt(size2);
            ByteSubArray atIndex2 = this.objectArrayIndex.getAtIndex(size2);
            return TuplesKt.m118659to(jKeyAt2, new IndexedObject.IndexedObjectArray(atIndex2.readTruncatedLong(this.positionSize), atIndex2.readId(), atIndex2.readTruncatedLong(this.bytesForObjectArraySize)));
        }
        int size3 = size2 - this.objectArrayIndex.getSize();
        if (!(i11 < this.primitiveArrayIndex.getSize())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long jKeyAt3 = this.primitiveArrayIndex.keyAt(size3);
        ByteSubArray atIndex3 = this.primitiveArrayIndex.getAtIndex(size3);
        return TuplesKt.m118659to(jKeyAt3, new IndexedObject.IndexedPrimitiveArray(atIndex3.readTruncatedLong(this.positionSize), PrimitiveType.values()[atIndex3.readByte()], atIndex3.readTruncatedLong(this.bytesForPrimitiveArraySize)));
    }

    public /* synthetic */ HprofInMemoryIndex(int i11, LongObjectScatterMap longObjectScatterMap, LongLongScatterMap longLongScatterMap, SortedBytesMap sortedBytesMap, SortedBytesMap sortedBytesMap2, SortedBytesMap sortedBytesMap3, SortedBytesMap sortedBytesMap4, List list, ProguardMapping proguardMapping, int i12, int i13, int i14, int i15, boolean z11, ClassFieldsReader classFieldsReader, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, longObjectScatterMap, longLongScatterMap, sortedBytesMap, sortedBytesMap2, sortedBytesMap3, sortedBytesMap4, list, proguardMapping, i12, i13, i14, i15, z11, classFieldsReader, i16);
    }

    private final String hprofStringById(long j11) {
        String str = this.hprofStringCache.get(j11);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Hprof string " + j11 + " not in cache");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IndexedObject.IndexedClass readClass(ByteSubArray byteSubArray) {
        return new IndexedObject.IndexedClass(byteSubArray.readTruncatedLong(this.positionSize), byteSubArray.readId(), byteSubArray.readInt(), byteSubArray.readTruncatedLong(this.bytesForClassSize), (int) byteSubArray.readTruncatedLong(this.classFieldsIndexSize));
    }

    @Nullable
    public final Long classId(@NotNull String className) {
        LongObjectPair<String> next;
        LongLongPair next2;
        C35645f0.m144277q(className, "className");
        if (this.useForwardSlashClassPackageSeparator) {
            className = C36670g0.m149946y2(className, '.', '/', false, 4, null);
        }
        Iterator<LongObjectPair<String>> it = this.hprofStringCache.entrySequence().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C35645f0.m144267g(next.getSecond(), className)) {
                break;
            }
        }
        LongObjectPair<String> longObjectPair = next;
        Long lValueOf = longObjectPair != null ? Long.valueOf(longObjectPair.getFirst()) : null;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            Iterator<LongLongPair> it2 = this.classNames.entrySequence().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (next2.getSecond() == jLongValue) {
                    break;
                }
            }
            LongLongPair longLongPair = next2;
            if (longLongPair != null) {
                return Long.valueOf(longLongPair.getFirst());
            }
        }
        return null;
    }

    @NotNull
    public final String className(long j11) {
        String strDeobfuscateClassName;
        String strHprofStringById = hprofStringById(this.classNames.get(j11));
        ProguardMapping proguardMapping = this.proguardMapping;
        String str = (proguardMapping == null || (strDeobfuscateClassName = proguardMapping.deobfuscateClassName(strHprofStringById)) == null) ? strHprofStringById : strDeobfuscateClassName;
        return this.useForwardSlashClassPackageSeparator ? C36670g0.m149946y2(str, '/', '.', false, 4, null) : str;
    }

    @NotNull
    public final List<GcRoot> gcRoots() {
        return this.gcRoots;
    }

    public final int getClassCount() {
        return this.classIndex.getSize();
    }

    @NotNull
    public final ClassFieldsReader getClassFieldsReader() {
        return this.classFieldsReader;
    }

    public final int getInstanceCount() {
        return this.instanceIndex.getSize();
    }

    public final int getObjectArrayCount() {
        return this.objectArrayIndex.getSize();
    }

    public final int getPrimitiveArrayCount() {
        return this.primitiveArrayIndex.getSize();
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<IndexedObject.IndexedClass>> indexedClassSequence() {
        return SequencesKt___SequencesKt.m149353N1(this.classIndex.entrySequence(), new InterfaceC39210l<LongObjectPair<? extends ByteSubArray>, LongObjectPair<? extends IndexedObject.IndexedClass>>() { // from class: com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex.indexedClassSequence.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ LongObjectPair<? extends IndexedObject.IndexedClass> invoke(LongObjectPair<? extends ByteSubArray> longObjectPair) {
                return invoke2((LongObjectPair<ByteSubArray>) longObjectPair);
            }

            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final LongObjectPair<IndexedObject.IndexedClass> invoke2(@NotNull LongObjectPair<ByteSubArray> it) {
                C35645f0.m144277q(it, "it");
                return TuplesKt.m118659to(it.getFirst(), HprofInMemoryIndex.this.readClass(it.getSecond()));
            }
        });
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<IndexedObject.IndexedInstance>> indexedInstanceSequence() {
        return SequencesKt___SequencesKt.m149353N1(this.instanceIndex.entrySequence(), new InterfaceC39210l<LongObjectPair<? extends ByteSubArray>, LongObjectPair<? extends IndexedObject.IndexedInstance>>() { // from class: com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex.indexedInstanceSequence.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ LongObjectPair<? extends IndexedObject.IndexedInstance> invoke(LongObjectPair<? extends ByteSubArray> longObjectPair) {
                return invoke2((LongObjectPair<ByteSubArray>) longObjectPair);
            }

            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final LongObjectPair<IndexedObject.IndexedInstance> invoke2(@NotNull LongObjectPair<ByteSubArray> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                ByteSubArray second = it.getSecond();
                return TuplesKt.m118659to(first, new IndexedObject.IndexedInstance(second.readTruncatedLong(HprofInMemoryIndex.this.positionSize), second.readId(), second.readTruncatedLong(HprofInMemoryIndex.this.bytesForInstanceSize)));
            }
        });
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<IndexedObject.IndexedObjectArray>> indexedObjectArraySequence() {
        return SequencesKt___SequencesKt.m149353N1(this.objectArrayIndex.entrySequence(), new InterfaceC39210l<LongObjectPair<? extends ByteSubArray>, LongObjectPair<? extends IndexedObject.IndexedObjectArray>>() { // from class: com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex.indexedObjectArraySequence.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ LongObjectPair<? extends IndexedObject.IndexedObjectArray> invoke(LongObjectPair<? extends ByteSubArray> longObjectPair) {
                return invoke2((LongObjectPair<ByteSubArray>) longObjectPair);
            }

            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final LongObjectPair<IndexedObject.IndexedObjectArray> invoke2(@NotNull LongObjectPair<ByteSubArray> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                ByteSubArray second = it.getSecond();
                return TuplesKt.m118659to(first, new IndexedObject.IndexedObjectArray(second.readTruncatedLong(HprofInMemoryIndex.this.positionSize), second.readId(), second.readTruncatedLong(HprofInMemoryIndex.this.bytesForObjectArraySize)));
            }
        });
    }

    @Nullable
    public final IntObjectPair<IndexedObject> indexedObjectOrNull(long j11) {
        int iIndexOf = this.classIndex.indexOf(j11);
        if (iIndexOf >= 0) {
            return TuplesKt.m118657to(iIndexOf, readClass(this.classIndex.getAtIndex(iIndexOf)));
        }
        int iIndexOf2 = this.instanceIndex.indexOf(j11);
        if (iIndexOf2 >= 0) {
            ByteSubArray atIndex = this.instanceIndex.getAtIndex(iIndexOf2);
            return TuplesKt.m118657to(this.classIndex.getSize() + iIndexOf2, new IndexedObject.IndexedInstance(atIndex.readTruncatedLong(this.positionSize), atIndex.readId(), atIndex.readTruncatedLong(this.bytesForInstanceSize)));
        }
        int iIndexOf3 = this.objectArrayIndex.indexOf(j11);
        if (iIndexOf3 >= 0) {
            ByteSubArray atIndex2 = this.objectArrayIndex.getAtIndex(iIndexOf3);
            return TuplesKt.m118657to(this.classIndex.getSize() + this.instanceIndex.getSize() + iIndexOf3, new IndexedObject.IndexedObjectArray(atIndex2.readTruncatedLong(this.positionSize), atIndex2.readId(), atIndex2.readTruncatedLong(this.bytesForObjectArraySize)));
        }
        int iIndexOf4 = this.primitiveArrayIndex.indexOf(j11);
        if (iIndexOf4 < 0) {
            return null;
        }
        ByteSubArray atIndex3 = this.primitiveArrayIndex.getAtIndex(iIndexOf4);
        return TuplesKt.m118657to(this.classIndex.getSize() + this.instanceIndex.getSize() + iIndexOf4 + this.primitiveArrayIndex.getSize(), new IndexedObject.IndexedPrimitiveArray(atIndex3.readTruncatedLong(this.positionSize), PrimitiveType.values()[atIndex3.readByte()], atIndex3.readTruncatedLong(this.bytesForPrimitiveArraySize)));
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<IndexedObject.IndexedPrimitiveArray>> indexedPrimitiveArraySequence() {
        return SequencesKt___SequencesKt.m149353N1(this.primitiveArrayIndex.entrySequence(), new InterfaceC39210l<LongObjectPair<? extends ByteSubArray>, LongObjectPair<? extends IndexedObject.IndexedPrimitiveArray>>() { // from class: com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex.indexedPrimitiveArraySequence.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ LongObjectPair<? extends IndexedObject.IndexedPrimitiveArray> invoke(LongObjectPair<? extends ByteSubArray> longObjectPair) {
                return invoke2((LongObjectPair<ByteSubArray>) longObjectPair);
            }

            {
                super(1);
            }

            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final LongObjectPair<IndexedObject.IndexedPrimitiveArray> invoke2(@NotNull LongObjectPair<ByteSubArray> it) {
                C35645f0.m144277q(it, "it");
                long first = it.getFirst();
                ByteSubArray second = it.getSecond();
                return TuplesKt.m118659to(first, new IndexedObject.IndexedPrimitiveArray(second.readTruncatedLong(HprofInMemoryIndex.this.positionSize), PrimitiveType.values()[second.readByte()], second.readTruncatedLong(HprofInMemoryIndex.this.bytesForPrimitiveArraySize)));
            }
        });
    }

    public final boolean objectIdIsIndexed(long j11) {
        return (this.classIndex.get(j11) == null && this.instanceIndex.get(j11) == null && this.objectArrayIndex.get(j11) == null && this.primitiveArrayIndex.get(j11) == null) ? false : true;
    }

    @NotNull
    public final String fieldName(long j11, long j12) {
        String strHprofStringById = hprofStringById(j12);
        if (this.proguardMapping != null) {
            String strDeobfuscateFieldName = this.proguardMapping.deobfuscateFieldName(hprofStringById(this.classNames.get(j11)), strHprofStringById);
            if (strDeobfuscateFieldName != null) {
                return strDeobfuscateFieldName;
            }
        }
        return strHprofStringById;
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<IndexedObject>> indexedObjectSequence() {
        return SequencesKt___SequencesKt.m149378T2(SequencesKt___SequencesKt.m149378T2(SequencesKt___SequencesKt.m149378T2(indexedClassSequence(), indexedInstanceSequence()), indexedObjectArraySequence()), indexedPrimitiveArraySequence());
    }
}
