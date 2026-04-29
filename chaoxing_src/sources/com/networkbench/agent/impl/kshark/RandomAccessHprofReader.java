package com.networkbench.agent.impl.kshark;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RandomAccessHprofReader implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final C38223l buffer;
    private final HprofRecordReader reader;
    private final RandomAccessSource source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ RandomAccessHprofReader openReaderFor$default(Companion companion, File file, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                hprofHeader = HprofHeader.Companion.parseHeaderOf(file);
            }
            return companion.openReaderFor(file, hprofHeader);
        }

        @NotNull
        public final RandomAccessHprofReader openReaderFor(@NotNull File hprofFile, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofFile, "hprofFile");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            return openReaderFor(new FileSourceProvider(hprofFile), hprofHeader);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RandomAccessHprofReader openReaderFor$default(Companion companion, RandomAccessSourceProvider randomAccessSourceProvider, HprofHeader hprofHeader, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                RandomAccessSource randomAccessSourceOpenRandomAccessSource = randomAccessSourceProvider.openRandomAccessSource();
                try {
                    HprofHeader headerOf = HprofHeader.Companion.parseHeaderOf(randomAccessSourceOpenRandomAccessSource.asStreamingSource());
                    C35493b.m143717a(randomAccessSourceOpenRandomAccessSource, null);
                    hprofHeader = headerOf;
                } finally {
                }
            }
            return companion.openReaderFor(randomAccessSourceProvider, hprofHeader);
        }

        @NotNull
        public final RandomAccessHprofReader openReaderFor(@NotNull RandomAccessSourceProvider hprofSourceProvider, @NotNull HprofHeader hprofHeader) {
            C35645f0.m144277q(hprofSourceProvider, "hprofSourceProvider");
            C35645f0.m144277q(hprofHeader, "hprofHeader");
            return new RandomAccessHprofReader(hprofSourceProvider.openRandomAccessSource(), hprofHeader, null);
        }
    }

    private RandomAccessHprofReader(RandomAccessSource randomAccessSource, HprofHeader hprofHeader) {
        this.source = randomAccessSource;
        C38223l c38223l = new C38223l();
        this.buffer = c38223l;
        this.reader = new HprofRecordReader(hprofHeader, c38223l);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    public final <T> T readRecord(long j11, long j12, @NotNull InterfaceC39210l<? super HprofRecordReader, ? extends T> withRecordReader) throws IOException {
        C35645f0.m144277q(withRecordReader, "withRecordReader");
        if (!(j12 > 0)) {
            throw new IllegalArgumentException(("recordSize " + j12 + " must be > 0").toString());
        }
        long j13 = j11;
        long j14 = j12;
        while (j14 > 0) {
            long j15 = this.source.read(this.buffer, j13, j14);
            if (!(j15 > 0)) {
                throw new IllegalStateException(("Requested " + j14 + " bytes after reading " + (j13 - j11) + ", got 0 bytes instead.").toString());
            }
            j13 += j15;
            j14 -= j15;
        }
        T tInvoke = withRecordReader.invoke(this.reader);
        if (this.buffer.size() == 0) {
            return tInvoke;
        }
        throw new IllegalStateException(("Buffer not fully consumed: " + this.buffer.size() + " bytes left").toString());
    }

    public /* synthetic */ RandomAccessHprofReader(RandomAccessSource randomAccessSource, HprofHeader hprofHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessSource, hprofHeader);
    }
}
