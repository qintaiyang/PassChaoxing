package com.networkbench.agent.impl.kshark;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.TypeCastException;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import kotlin.text.C36665e;
import okio.BufferedSource;
import okio.C38239s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofHeader {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final Map<String, HprofVersion> supportedVersions;
    private final long heapDumpTimestamp;
    private final int identifierByteSize;
    private final int recordsPosition;

    @NotNull
    private final HprofVersion version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final HprofHeader parseHeaderOf(@NotNull File hprofFile) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            if (hprofFile.length() == 0) {
                throw new IllegalArgumentException("Hprof file is 0 byte length");
            }
            BufferedSource it = C38239s0.m157770e(C38239s0.m157786u(new FileInputStream(hprofFile)));
            try {
                Companion companion = HprofHeader.Companion;
                C35645f0.m144268h(it, "it");
                HprofHeader headerOf = companion.parseHeaderOf(it);
                C35493b.m143717a(it, null);
                return headerOf;
            } finally {
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HprofHeader parseHeaderOf(@NotNull BufferedSource source) throws IOException {
            C35645f0.m144277q(source, "source");
            if (!source.mo157153d0()) {
                String strMo157166y = source.mo157166y(source.mo157165x((byte) 0));
                HprofVersion hprofVersion = (HprofVersion) HprofHeader.supportedVersions.get(strMo157166y);
                if (hprofVersion != null) {
                    source.skip(1L);
                    return new HprofHeader(source.readLong(), hprofVersion, source.readInt());
                }
                throw new IllegalStateException(("Unsupported Hprof version [" + strMo157166y + "] not in supported list " + HprofHeader.supportedVersions.keySet()).toString());
            }
            throw new IllegalArgumentException("Source has no available bytes");
        }
    }

    public HprofHeader() {
        this(0L, null, 0, 7, null);
    }

    static {
        HprofVersion[] hprofVersionArrValues = HprofVersion.values();
        ArrayList arrayList = new ArrayList(hprofVersionArrValues.length);
        for (HprofVersion hprofVersion : hprofVersionArrValues) {
            arrayList.add(C35632j1.m144207a(hprofVersion.getVersionString(), hprofVersion));
        }
        supportedVersions = C35391k1.m142601B0(arrayList);
    }

    public HprofHeader(long j11, @NotNull HprofVersion version, int i11) {
        C35645f0.m144277q(version, "version");
        this.heapDumpTimestamp = j11;
        this.version = version;
        this.identifierByteSize = i11;
        String versionString = version.getVersionString();
        Charset charset = C36665e.f136435b;
        if (versionString == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = versionString.getBytes(charset);
        C35645f0.m144268h(bytes, "(this as java.lang.String).getBytes(charset)");
        this.recordsPosition = bytes.length + 13;
    }

    public static /* synthetic */ HprofHeader copy$default(HprofHeader hprofHeader, long j11, HprofVersion hprofVersion, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = hprofHeader.heapDumpTimestamp;
        }
        if ((i12 & 2) != 0) {
            hprofVersion = hprofHeader.version;
        }
        if ((i12 & 4) != 0) {
            i11 = hprofHeader.identifierByteSize;
        }
        return hprofHeader.copy(j11, hprofVersion, i11);
    }

    public final long component1() {
        return this.heapDumpTimestamp;
    }

    @NotNull
    public final HprofVersion component2() {
        return this.version;
    }

    public final int component3() {
        return this.identifierByteSize;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HprofHeader)) {
            return false;
        }
        HprofHeader hprofHeader = (HprofHeader) obj;
        return this.heapDumpTimestamp == hprofHeader.heapDumpTimestamp && C35645f0.m144267g(this.version, hprofHeader.version) && this.identifierByteSize == hprofHeader.identifierByteSize;
    }

    public final long getHeapDumpTimestamp() {
        return this.heapDumpTimestamp;
    }

    public final int getIdentifierByteSize() {
        return this.identifierByteSize;
    }

    public final int getRecordsPosition() {
        return this.recordsPosition;
    }

    @NotNull
    public final HprofVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        long j11 = this.heapDumpTimestamp;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        HprofVersion hprofVersion = this.version;
        return ((i11 + (hprofVersion != null ? hprofVersion.hashCode() : 0)) * 31) + this.identifierByteSize;
    }

    @NotNull
    public String toString() {
        return "HprofHeader(heapDumpTimestamp=" + this.heapDumpTimestamp + ", version=" + this.version + ", identifierByteSize=" + this.identifierByteSize + ")";
    }

    @NotNull
    public final HprofHeader copy(long j11, @NotNull HprofVersion version, int i11) {
        C35645f0.m144277q(version, "version");
        return new HprofHeader(j11, version, i11);
    }

    public /* synthetic */ HprofHeader(long j11, HprofVersion hprofVersion, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? System.currentTimeMillis() : j11, (i12 & 2) != 0 ? HprofVersion.ANDROID : hprofVersion, (i12 & 4) != 0 ? 4 : i11);
    }
}
