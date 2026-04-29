package okhttp3.internal.p819ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C35645f0;
import okio.C38182b0;
import okio.C38223l;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MessageInflater implements Closeable {

    @NotNull
    private final C38223l deflatedBytes;

    @NotNull
    private final Inflater inflater;

    @NotNull
    private final C38182b0 inflaterSource;
    private final boolean noContextTakeover;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(@NotNull C38223l buffer) throws DataFormatException, IOException {
        C35645f0.m144276p(buffer, "buffer");
        if (this.deflatedBytes.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.inflater.reset();
        }
        this.deflatedBytes.mo157239X(buffer);
        this.deflatedBytes.writeInt(65535);
        long bytesRead = this.inflater.getBytesRead() + this.deflatedBytes.size();
        do {
            this.inflaterSource.m157249a(buffer, Long.MAX_VALUE);
        } while (this.inflater.getBytesRead() < bytesRead);
    }

    public MessageInflater(boolean z11) {
        this.noContextTakeover = z11;
        C38223l c38223l = new C38223l();
        this.deflatedBytes = c38223l;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new C38182b0((InterfaceC38198g1) c38223l, inflater);
    }
}
