package okhttp3.internal.p819ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import java.util.zip.DataFormatException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nWebSocketReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketReader.kt\nokhttp3/internal/ws/WebSocketReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class WebSocketReader implements Closeable {
    private boolean closed;

    @NotNull
    private final C38223l controlFrameBuffer;

    @NotNull
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;

    @Nullable
    private final C38223l.a maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final C38223l messageFrameBuffer;

    @Nullable
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface FrameCallback {
        void onReadClose(int i11, @NotNull String str);

        void onReadMessage(@NotNull String str) throws IOException;

        void onReadMessage(@NotNull ByteString byteString) throws IOException;

        void onReadPing(@NotNull ByteString byteString);

        void onReadPong(@NotNull ByteString byteString);
    }

    public WebSocketReader(boolean z11, @NotNull BufferedSource source, @NotNull FrameCallback frameCallback, boolean z12, boolean z13) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(frameCallback, "frameCallback");
        this.isClient = z11;
        this.source = source;
        this.frameCallback = frameCallback;
        this.perMessageDeflate = z12;
        this.noContextTakeover = z13;
        this.controlFrameBuffer = new C38223l();
        this.messageFrameBuffer = new C38223l();
        this.maskKey = z11 ? null : new byte[4];
        this.maskCursor = z11 ? null : new C38223l.a();
    }

    private final void readControlFrame() throws IOException {
        short s11;
        String strMo157140K;
        long j11 = this.frameLength;
        if (j11 > 0) {
            this.source.mo157144R(this.controlFrameBuffer, j11);
            if (!this.isClient) {
                C38223l c38223l = this.controlFrameBuffer;
                C38223l.a aVar = this.maskCursor;
                C35645f0.m144273m(aVar);
                c38223l.m157693z0(aVar);
                this.maskCursor.m157698j(0L);
                WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                C38223l.a aVar2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                C35645f0.m144273m(bArr);
                webSocketProtocol.toggleMask(aVar2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                long size = this.controlFrameBuffer.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s11 = this.controlFrameBuffer.readShort();
                    strMo157140K = this.controlFrameBuffer.mo157140K();
                    String strCloseCodeExceptionMessage = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(s11);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s11 = 1005;
                    strMo157140K = "";
                }
                this.frameCallback.onReadClose(s11, strMo157140K);
                this.closed = true;
                return;
            case 9:
                this.frameCallback.onReadPing(this.controlFrameBuffer.mo157139I());
                return;
            case 10:
                this.frameCallback.onReadPong(this.controlFrameBuffer.mo157139I());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Util.toHexString(this.opcode));
        }
    }

    private final void readHeader() throws IOException {
        boolean z11;
        if (this.closed) {
            throw new IOException("closed");
        }
        long jTimeoutNanos = this.source.timeout().timeoutNanos();
        this.source.timeout().clearTimeout();
        try {
            int iAnd = Util.and(this.source.readByte(), 255);
            this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            int i11 = iAnd & 15;
            this.opcode = i11;
            boolean z12 = (iAnd & 128) != 0;
            this.isFinalFrame = z12;
            boolean z13 = (iAnd & 8) != 0;
            this.isControlFrame = z13;
            if (z13 && !z12) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z14 = (iAnd & 64) != 0;
            if (i11 == 1 || i11 == 2) {
                if (!z14) {
                    z11 = false;
                } else {
                    if (!this.perMessageDeflate) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z11 = true;
                }
                this.readingCompressedMessage = z11;
            } else if (z14) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iAnd & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iAnd & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iAnd2 = Util.and(this.source.readByte(), 255);
            boolean z15 = (iAnd2 & 128) != 0;
            if (z15 == this.isClient) {
                throw new ProtocolException(this.isClient ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j11 = iAnd2 & 127;
            this.frameLength = j11;
            if (j11 == 126) {
                this.frameLength = Util.and(this.source.readShort(), 65535);
            } else if (j11 == 127) {
                long j12 = this.source.readLong();
                this.frameLength = j12;
                if (j12 < 0) {
                    throw new ProtocolException("Frame length 0x" + Util.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z15) {
                BufferedSource bufferedSource = this.source;
                byte[] bArr = this.maskKey;
                C35645f0.m144273m(bArr);
                bufferedSource.readFully(bArr);
            }
        } catch (Throwable th2) {
            this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            throw th2;
        }
    }

    private final void readMessage() throws IOException {
        while (!this.closed) {
            long j11 = this.frameLength;
            if (j11 > 0) {
                this.source.mo157144R(this.messageFrameBuffer, j11);
                if (!this.isClient) {
                    C38223l c38223l = this.messageFrameBuffer;
                    C38223l.a aVar = this.maskCursor;
                    C35645f0.m144273m(aVar);
                    c38223l.m157693z0(aVar);
                    this.maskCursor.m157698j(this.messageFrameBuffer.size() - this.frameLength);
                    WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                    C38223l.a aVar2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    C35645f0.m144273m(bArr);
                    webSocketProtocol.toggleMask(aVar2, bArr);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            readUntilNonControlFrame();
            if (this.opcode != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Util.toHexString(this.opcode));
            }
        }
        throw new IOException("closed");
    }

    private final void readMessageFrame() throws DataFormatException, IOException {
        int i11 = this.opcode;
        if (i11 != 1 && i11 != 2) {
            throw new ProtocolException("Unknown opcode: " + Util.toHexString(i11));
        }
        readMessage();
        if (this.readingCompressedMessage) {
            MessageInflater messageInflater = this.messageInflater;
            if (messageInflater == null) {
                messageInflater = new MessageInflater(this.noContextTakeover);
                this.messageInflater = messageInflater;
            }
            messageInflater.inflate(this.messageFrameBuffer);
        }
        if (i11 == 1) {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.mo157140K());
        } else {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.mo157139I());
        }
    }

    private final void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (!this.isControlFrame) {
                return;
            } else {
                readControlFrame();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        MessageInflater messageInflater = this.messageInflater;
        if (messageInflater != null) {
            messageInflater.close();
        }
    }

    @NotNull
    public final BufferedSource getSource() {
        return this.source;
    }

    public final void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }
}
