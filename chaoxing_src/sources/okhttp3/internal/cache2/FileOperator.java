package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C35645f0;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FileOperator {

    @NotNull
    private final FileChannel fileChannel;

    public FileOperator(@NotNull FileChannel fileChannel) {
        C35645f0.m144276p(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j11, @NotNull C38223l sink, long j12) throws IOException {
        C35645f0.m144276p(sink, "sink");
        if (j12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j13 = j11;
        long j14 = j12;
        while (j14 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j13, j14, sink);
            j13 += jTransferTo;
            j14 -= jTransferTo;
        }
    }

    public final void write(long j11, @NotNull C38223l source, long j12) throws IOException {
        C35645f0.m144276p(source, "source");
        if (j12 < 0 || j12 > source.size()) {
            throw new IndexOutOfBoundsException();
        }
        long j13 = j11;
        long j14 = j12;
        while (j14 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(source, j13, j14);
            j13 += jTransferFrom;
            j14 -= jTransferFrom;
        }
    }
}
