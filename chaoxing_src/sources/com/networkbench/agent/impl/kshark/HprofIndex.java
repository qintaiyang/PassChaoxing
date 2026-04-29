package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.internal.HprofInMemoryIndex;
import java.util.EnumSet;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofIndex {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final HprofHeader header;
    private final HprofInMemoryIndex index;
    private final RandomAccessSourceProvider sourceProvider;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HprofIndex indexRecordsOf$default(Companion companion, DualSourceProvider dualSourceProvider, HprofHeader hprofHeader, ProguardMapping proguardMapping, Set set, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                proguardMapping = null;
            }
            if ((i11 & 8) != 0) {
                set = companion.defaultIndexedGcRootTags();
                C35645f0.m144268h(set, "defaultIndexedGcRootTags()");
            }
            return companion.indexRecordsOf(dualSourceProvider, hprofHeader, proguardMapping, set);
        }

        public final EnumSet<HprofRecordTag> defaultIndexedGcRootTags() {
            return EnumSet.of(HprofRecordTag.ROOT_JNI_GLOBAL, HprofRecordTag.ROOT_JAVA_FRAME, HprofRecordTag.ROOT_JNI_LOCAL, HprofRecordTag.ROOT_MONITOR_USED, HprofRecordTag.ROOT_NATIVE_STACK, HprofRecordTag.ROOT_STICKY_CLASS, HprofRecordTag.ROOT_THREAD_BLOCK, HprofRecordTag.ROOT_THREAD_OBJECT, HprofRecordTag.ROOT_JNI_MONITOR);
        }

        @NotNull
        public final HprofIndex indexRecordsOf(@NotNull DualSourceProvider hprofSourceProvider, @NotNull HprofHeader hprofHeader, @Nullable ProguardMapping proguardMapping, @NotNull Set<? extends HprofRecordTag> indexedGcRootTags) {
            C35645f0.m144277q(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            C35645f0.m144277q(indexedGcRootTags, "indexedGcRootTags");
            return new HprofIndex(hprofSourceProvider, hprofHeader, HprofInMemoryIndex.Companion.indexHprof(StreamingHprofReader.Companion.readerFor(hprofSourceProvider, hprofHeader), hprofHeader, proguardMapping, indexedGcRootTags), null);
        }
    }

    private HprofIndex(RandomAccessSourceProvider randomAccessSourceProvider, HprofHeader hprofHeader, HprofInMemoryIndex hprofInMemoryIndex) {
        this.sourceProvider = randomAccessSourceProvider;
        this.header = hprofHeader;
        this.index = hprofInMemoryIndex;
    }

    public /* synthetic */ HprofIndex(RandomAccessSourceProvider randomAccessSourceProvider, HprofHeader hprofHeader, HprofInMemoryIndex hprofInMemoryIndex, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessSourceProvider, hprofHeader, hprofInMemoryIndex);
    }

    @NotNull
    public final CloseableHeapGraph openHeapGraph() {
        return new HprofHeapGraph(this.header, RandomAccessHprofReader.Companion.openReaderFor(this.sourceProvider, this.header), this.index);
    }
}
