package com.networkbench.agent.impl.kshark;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import okio.BufferedSource;
import okio.C38204i1;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RandomAccessSource extends Closeable {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DefaultImpls {
        @NotNull
        public static BufferedSource asStreamingSource(@NotNull final RandomAccessSource randomAccessSource) {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(new InterfaceC38198g1() { // from class: com.networkbench.agent.impl.kshark.RandomAccessSource.asStreamingSource.1
                private long position;

                @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    this.position = -1L;
                }

                public final long getPosition() {
                    return this.position;
                }

                public final void setPosition(long j11) {
                    this.position = j11;
                }

                @Override // okio.InterfaceC38198g1
                public C38204i1 timeout() {
                    return C38204i1.NONE;
                }

                @Override // okio.InterfaceC38198g1
                public long read(@NotNull C38223l sink, long j11) throws IOException {
                    C35645f0.m144277q(sink, "sink");
                    long j12 = this.position;
                    if (j12 != -1) {
                        long j13 = RandomAccessSource.this.read(sink, j12, j11);
                        if (j13 == 0) {
                            return -1L;
                        }
                        this.position += j13;
                        return j13;
                    }
                    throw new IOException("Source closed");
                }
            });
            C35645f0.m144268h(bufferedSourceM157770e, "Okio.buffer(object : Sou… bytesRead\n      }\n    })");
            return bufferedSourceM157770e;
        }
    }

    @NotNull
    BufferedSource asStreamingSource();

    long read(@NotNull C38223l c38223l, long j11, long j12) throws IOException;
}
