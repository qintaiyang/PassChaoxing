package okhttp3.internal.p819ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.ByteString;
import okio.C38223l;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nWebSocketWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketWriter.kt\nokhttp3/internal/ws/WebSocketWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;

    @Nullable
    private final C38223l.a maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final C38223l messageBuffer;

    @Nullable
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;

    @NotNull
    private final Random random;

    @NotNull
    private final InterfaceC38226m sink;

    @NotNull
    private final C38223l sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z11, @NotNull InterfaceC38226m sink, @NotNull Random random, boolean z12, boolean z13, long j11) {
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(random, "random");
        this.isClient = z11;
        this.sink = sink;
        this.random = random;
        this.perMessageDeflate = z12;
        this.noContextTakeover = z13;
        this.minimumDeflateSize = j11;
        this.messageBuffer = new C38223l();
        this.sinkBuffer = sink.getBuffer();
        this.maskKey = z11 ? new byte[4] : null;
        this.maskCursor = z11 ? new C38223l.a() : null;
    }

    private final void writeControlFrame(int i11, ByteString byteString) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int size = byteString.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.sinkBuffer.writeByte(i11 | 128);
        if (this.isClient) {
            this.sinkBuffer.writeByte(size | 128);
            Random random = this.random;
            byte[] bArr = this.maskKey;
            C35645f0.m144273m(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.write(this.maskKey);
            if (size > 0) {
                long size2 = this.sinkBuffer.size();
                this.sinkBuffer.mo157234M(byteString);
                C38223l c38223l = this.sinkBuffer;
                C38223l.a aVar = this.maskCursor;
                C35645f0.m144273m(aVar);
                c38223l.m157693z0(aVar);
                this.maskCursor.m157698j(size2);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.writeByte(size);
            this.sinkBuffer.mo157234M(byteString);
        }
        this.sink.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        MessageDeflater messageDeflater = this.messageDeflater;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    @NotNull
    public final Random getRandom() {
        return this.random;
    }

    @NotNull
    public final InterfaceC38226m getSink() {
        return this.sink;
    }

    public final void writeClose(int i11, @Nullable ByteString byteString) throws IOException {
        ByteString byteStringMo157139I = ByteString.EMPTY;
        if (i11 != 0 || byteString != null) {
            if (i11 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i11);
            }
            C38223l c38223l = new C38223l();
            c38223l.writeShort(i11);
            if (byteString != null) {
                c38223l.mo157234M(byteString);
            }
            byteStringMo157139I = c38223l.mo157139I();
        }
        try {
            writeControlFrame(8, byteStringMo157139I);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i11, @NotNull ByteString data) throws IOException {
        C35645f0.m144276p(data, "data");
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        this.messageBuffer.mo157234M(data);
        int i12 = i11 | 128;
        if (this.perMessageDeflate && data.size() >= this.minimumDeflateSize) {
            MessageDeflater messageDeflater = this.messageDeflater;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.noContextTakeover);
                this.messageDeflater = messageDeflater;
            }
            messageDeflater.deflate(this.messageBuffer);
            i12 = i11 | 192;
        }
        long size = this.messageBuffer.size();
        this.sinkBuffer.writeByte(i12);
        int i13 = this.isClient ? 128 : 0;
        if (size <= 125) {
            this.sinkBuffer.writeByte(i13 | ((int) size));
        } else if (size <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            this.sinkBuffer.writeByte(i13 | 126);
            this.sinkBuffer.writeShort((int) size);
        } else {
            this.sinkBuffer.writeByte(i13 | 127);
            this.sinkBuffer.writeLong(size);
        }
        if (this.isClient) {
            Random random = this.random;
            byte[] bArr = this.maskKey;
            C35645f0.m144273m(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.write(this.maskKey);
            if (size > 0) {
                C38223l c38223l = this.messageBuffer;
                C38223l.a aVar = this.maskCursor;
                C35645f0.m144273m(aVar);
                c38223l.m157693z0(aVar);
                this.maskCursor.m157698j(0L);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        this.sinkBuffer.write(this.messageBuffer, size);
        this.sink.mo157235P();
    }

    public final void writePing(@NotNull ByteString payload) throws IOException {
        C35645f0.m144276p(payload, "payload");
        writeControlFrame(9, payload);
    }

    public final void writePong(@NotNull ByteString payload) throws IOException {
        C35645f0.m144276p(payload, "payload");
        writeControlFrame(10, payload);
    }
}
