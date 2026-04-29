package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.RandomAccessSource;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import okio.BufferedSource;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ConstantMemoryMetricsDualSourceProvider implements DualSourceProvider {
    private long lastRandomAccessPosition;
    private long maxPosition;
    private long minPosition;
    private long randomAccessByteReads;
    private long randomAccessByteTravel;
    private long randomAccessReadCount;
    private final DualSourceProvider realSourceProvider;

    public ConstantMemoryMetricsDualSourceProvider(@NotNull DualSourceProvider realSourceProvider) {
        C35645f0.m144277q(realSourceProvider, "realSourceProvider");
        this.realSourceProvider = realSourceProvider;
        this.lastRandomAccessPosition = -1L;
        this.minPosition = -1L;
        this.maxPosition = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRandomAccessStatsOnRead(long j11, long j12) {
        this.randomAccessByteReads += j12;
        this.randomAccessReadCount++;
        long j13 = this.lastRandomAccessPosition;
        if (j13 != -1) {
            this.randomAccessByteTravel += Math.abs(j11 - j13);
            this.minPosition = C41577u.m168254C(this.minPosition, j11);
            this.maxPosition = C41577u.m168388v(this.maxPosition, j11);
        } else {
            this.minPosition = j11;
            this.maxPosition = j11;
        }
        this.lastRandomAccessPosition = j11;
    }

    public final long getByteTravelRange() {
        return this.maxPosition - this.minPosition;
    }

    public final long getRandomAccessByteReads() {
        return this.randomAccessByteReads;
    }

    public final long getRandomAccessByteTravel() {
        return this.randomAccessByteTravel;
    }

    public final long getRandomAccessReadCount() {
        return this.randomAccessReadCount;
    }

    @Override // com.networkbench.agent.impl.kshark.RandomAccessSourceProvider
    @NotNull
    public RandomAccessSource openRandomAccessSource() {
        final RandomAccessSource randomAccessSourceOpenRandomAccessSource = this.realSourceProvider.openRandomAccessSource();
        return new RandomAccessSource() { // from class: com.networkbench.agent.impl.kshark.ConstantMemoryMetricsDualSourceProvider.openRandomAccessSource.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                randomAccessSourceOpenRandomAccessSource.close();
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            @NotNull
            public BufferedSource asStreamingSource() {
                return RandomAccessSource.DefaultImpls.asStreamingSource(this);
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            public long read(@NotNull C38223l sink, long j11, long j12) throws IOException {
                C35645f0.m144277q(sink, "sink");
                long j13 = randomAccessSourceOpenRandomAccessSource.read(sink, j11, j12);
                ConstantMemoryMetricsDualSourceProvider.this.updateRandomAccessStatsOnRead(j11, j13);
                return j13;
            }
        };
    }

    @Override // com.networkbench.agent.impl.kshark.StreamingSourceProvider
    @NotNull
    public BufferedSource openStreamingSource() {
        return this.realSourceProvider.openStreamingSource();
    }

    public final void setRandomAccessByteReads$shark(long j11) {
        this.randomAccessByteReads = j11;
    }

    public final void setRandomAccessByteTravel$shark(long j11) {
        this.randomAccessByteTravel = j11;
    }

    public final void setRandomAccessReadCount$shark(long j11) {
        this.randomAccessReadCount = j11;
    }
}
