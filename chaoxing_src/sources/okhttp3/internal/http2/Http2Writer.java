package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.C38223l;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHttp2Writer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Writer.kt\nokhttp3/internal/http2/Http2Writer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1#2:318\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Http2Writer implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;

    @NotNull
    private final C38223l hpackBuffer;

    @NotNull
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize;

    @NotNull
    private final InterfaceC38226m sink;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final synchronized void applyAndAckSettings(@NotNull Settings peerSettings) throws IOException {
        try {
            C35645f0.m144276p(peerSettings, "peerSettings");
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = peerSettings.getMaxFrameSize(this.maxFrameSize);
            if (peerSettings.getHeaderTableSize() != -1) {
                this.hpackWriter.resizeHeaderTable(peerSettings.getHeaderTableSize());
            }
            frameHeader(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(Util.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.hex(), new Object[0]));
                }
                this.sink.mo157234M(Http2.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void data(boolean z11, int i11, @Nullable C38223l c38223l, int i12) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        dataFrame(i11, z11 ? 1 : 0, c38223l, i12);
    }

    public final void dataFrame(int i11, int i12, @Nullable C38223l c38223l, int i13) throws IOException {
        frameHeader(i11, i13, 0, i12);
        if (i13 > 0) {
            InterfaceC38226m interfaceC38226m = this.sink;
            C35645f0.m144273m(c38223l);
            interfaceC38226m.write(c38223l, i13);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final synchronized void goAway(int i11, @NotNull ErrorCode errorCode, @NotNull byte[] debugData) throws IOException {
        try {
            C35645f0.m144276p(errorCode, "errorCode");
            C35645f0.m144276p(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            frameHeader(0, debugData.length + 8, 7, 0);
            this.sink.writeInt(i11);
            this.sink.writeInt(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.write(debugData);
            }
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void headers(boolean z11, int i11, @NotNull List<Header> headerBlock) throws IOException {
        C35645f0.m144276p(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(headerBlock);
        long size = this.hpackBuffer.size();
        long jMin = Math.min(this.maxFrameSize, size);
        int i12 = size == jMin ? 4 : 0;
        if (z11) {
            i12 |= 1;
        }
        frameHeader(i11, (int) jMin, 1, i12);
        this.sink.write(this.hpackBuffer, jMin);
        if (size > jMin) {
            writeContinuationFrames(i11, size - jMin);
        }
    }

    public final synchronized void ping(boolean z11, int i11, int i12) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, 6, z11 ? 1 : 0);
        this.sink.writeInt(i11);
        this.sink.writeInt(i12);
        this.sink.flush();
    }

    public final synchronized void pushPromise(int i11, int i12, @NotNull List<Header> requestHeaders) throws IOException {
        C35645f0.m144276p(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(requestHeaders);
        long size = this.hpackBuffer.size();
        int iMin = (int) Math.min(this.maxFrameSize - 4, size);
        long j11 = iMin;
        frameHeader(i11, iMin + 4, 5, size == j11 ? 4 : 0);
        this.sink.writeInt(i12 & Integer.MAX_VALUE);
        this.sink.write(this.hpackBuffer, j11);
        if (size > j11) {
            writeContinuationFrames(i11, size - j11);
        }
    }

    public final synchronized void rstStream(int i11, @NotNull ErrorCode errorCode) throws IOException {
        C35645f0.m144276p(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        frameHeader(i11, 4, 3, 0);
        this.sink.writeInt(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void settings(@NotNull Settings settings) throws IOException {
        try {
            C35645f0.m144276p(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i11 = 0;
            frameHeader(0, settings.size() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.isSet(i11)) {
                    this.sink.writeShort(i11 != 4 ? i11 != 7 ? i11 : 4 : 3);
                    this.sink.writeInt(settings.get(i11));
                }
                i11++;
            }
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void windowUpdate(int i11, long j11) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (j11 == 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j11).toString());
        }
        frameHeader(i11, 4, 8, 0);
        this.sink.writeInt((int) j11);
        this.sink.flush();
    }

    public Http2Writer(@NotNull InterfaceC38226m sink, boolean z11) {
        C35645f0.m144276p(sink, "sink");
        this.sink = sink;
        this.client = z11;
        C38223l c38223l = new C38223l();
        this.hpackBuffer = c38223l;
        this.maxFrameSize = 16384;
        this.hpackWriter = new Hpack.Writer(0, false, c38223l, 3, null);
    }

    private final void writeContinuationFrames(int i11, long j11) throws IOException {
        while (j11 > 0) {
            long jMin = Math.min(this.maxFrameSize, j11);
            j11 -= jMin;
            frameHeader(i11, (int) jMin, 9, j11 == 0 ? 4 : 0);
            this.sink.write(this.hpackBuffer, jMin);
        }
    }

    public final void frameHeader(int i11, int i12, int i13, int i14) throws IOException {
        int i15;
        int i16;
        int i17;
        int i18;
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
            logger2.fine(Http2.INSTANCE.frameLog(false, i15, i16, i17, i18));
        } else {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
        }
        if (i16 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i16).toString());
        }
        if ((Integer.MIN_VALUE & i15) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i15).toString());
        }
        Util.writeMedium(this.sink, i16);
        this.sink.writeByte(i17 & 255);
        this.sink.writeByte(i18 & 255);
        this.sink.writeInt(Integer.MAX_VALUE & i15);
    }

    @NotNull
    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }
}
