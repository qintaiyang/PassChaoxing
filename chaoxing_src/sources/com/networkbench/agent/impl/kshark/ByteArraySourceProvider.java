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
public final class ByteArraySourceProvider implements DualSourceProvider {
    private final byte[] byteArray;

    public ByteArraySourceProvider(@NotNull byte[] byteArray) {
        C35645f0.m144277q(byteArray, "byteArray");
        this.byteArray = byteArray;
    }

    @Override // com.networkbench.agent.impl.kshark.RandomAccessSourceProvider
    @NotNull
    public RandomAccessSource openRandomAccessSource() {
        return new RandomAccessSource() { // from class: com.networkbench.agent.impl.kshark.ByteArraySourceProvider.openRandomAccessSource.1
            private boolean closed;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.closed = true;
            }

            public final boolean getClosed() {
                return this.closed;
            }

            public final void setClosed(boolean z11) {
                this.closed = z11;
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            @NotNull
            public BufferedSource asStreamingSource() {
                return RandomAccessSource.DefaultImpls.asStreamingSource(this);
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            public long read(@NotNull C38223l sink, long j11, long j12) throws IOException {
                C35645f0.m144277q(sink, "sink");
                if (!this.closed) {
                    long jM168254C = C41577u.m168254C(j12, ByteArraySourceProvider.this.byteArray.length - j11);
                    sink.write(ByteArraySourceProvider.this.byteArray, (int) j11, (int) jM168254C);
                    return jM168254C;
                }
                throw new IOException("Source closed");
            }
        };
    }

    @Override // com.networkbench.agent.impl.kshark.StreamingSourceProvider
    @NotNull
    public BufferedSource openStreamingSource() {
        C38223l c38223l = new C38223l();
        c38223l.write(this.byteArray);
        return c38223l;
    }
}
