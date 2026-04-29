package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.RandomAccessSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C35645f0;
import okio.BufferedSource;
import okio.C38223l;
import okio.C38239s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FileSourceProvider implements DualSourceProvider {
    private final File file;

    public FileSourceProvider(@NotNull File file) {
        C35645f0.m144277q(file, "file");
        this.file = file;
    }

    @Override // com.networkbench.agent.impl.kshark.RandomAccessSourceProvider
    @NotNull
    public RandomAccessSource openRandomAccessSource() {
        final FileChannel channel = new FileInputStream(this.file).getChannel();
        return new RandomAccessSource() { // from class: com.networkbench.agent.impl.kshark.FileSourceProvider.openRandomAccessSource.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                channel.close();
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            @NotNull
            public BufferedSource asStreamingSource() {
                return RandomAccessSource.DefaultImpls.asStreamingSource(this);
            }

            @Override // com.networkbench.agent.impl.kshark.RandomAccessSource
            public long read(@NotNull C38223l sink, long j11, long j12) {
                C35645f0.m144277q(sink, "sink");
                return channel.transferTo(j11, j12, sink);
            }
        };
    }

    @Override // com.networkbench.agent.impl.kshark.StreamingSourceProvider
    @NotNull
    public BufferedSource openStreamingSource() {
        BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157786u(new FileInputStream(this.file)));
        C35645f0.m144268h(bufferedSourceM157770e, "Okio.buffer(Okio.source(file.inputStream()))");
        return bufferedSourceM157770e;
    }
}
