package okhttp3.internal.p819ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35493b;
import okio.ByteString;
import okio.C38223l;
import okio.C38232p;
import okio.InterfaceC38192e1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MessageDeflater implements Closeable {

    @NotNull
    private final C38223l deflatedBytes;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final C38232p deflaterSink;
    private final boolean noContextTakeover;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.deflaterSink.close();
    }

    public final void deflate(@NotNull C38223l buffer) throws IOException {
        C35645f0.m144276p(buffer, "buffer");
        if (this.deflatedBytes.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.write(buffer, buffer.size());
        this.deflaterSink.flush();
        if (endsWith(this.deflatedBytes, MessageDeflaterKt.EMPTY_DEFLATE_BLOCK)) {
            long size = this.deflatedBytes.size() - 4;
            C38223l.a aVarM157634A0 = C38223l.m157634A0(this.deflatedBytes, null, 1, null);
            try {
                aVarM157634A0.m157697i(size);
                C35493b.m143717a(aVarM157634A0, null);
            } finally {
            }
        } else {
            this.deflatedBytes.writeByte(0);
        }
        C38223l c38223l = this.deflatedBytes;
        buffer.write(c38223l, c38223l.size());
    }

    public MessageDeflater(boolean z11) {
        this.noContextTakeover = z11;
        C38223l c38223l = new C38223l();
        this.deflatedBytes = c38223l;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new C38232p((InterfaceC38192e1) c38223l, deflater);
    }

    private final boolean endsWith(C38223l c38223l, ByteString byteString) {
        return c38223l.mo157161n(c38223l.size() - byteString.size(), byteString);
    }
}
