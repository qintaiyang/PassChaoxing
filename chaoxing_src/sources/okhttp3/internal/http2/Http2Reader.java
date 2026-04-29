package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38204i1;
import okio.C38223l;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;
import y50.C41566j;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Http2Reader implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Logger logger;
    private final boolean client;

    @NotNull
    private final ContinuationSource continuation;

    @NotNull
    private final Hpack.Reader hpackReader;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int lengthWithoutPadding(int i11, int i12, int i13) throws IOException {
            if ((i12 & 8) != 0) {
                i11--;
            }
            if (i13 <= i11) {
                return i11 - i13;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i13 + " > remaining length " + i11);
        }

        @NotNull
        public final Logger getLogger() {
            return Http2Reader.logger;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ContinuationSource implements InterfaceC38198g1 {
        private int flags;
        private int left;
        private int length;
        private int padding;

        @NotNull
        private final BufferedSource source;
        private int streamId;

        public ContinuationSource(@NotNull BufferedSource source) {
            C35645f0.m144276p(source, "source");
            this.source = source;
        }

        private final void readContinuationHeader() throws IOException {
            int i11 = this.streamId;
            int medium = Util.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            int iAnd = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
            }
            int i12 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i12;
            if (iAnd == 9) {
                if (i12 != i11) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) throws IOException {
            C35645f0.m144276p(sink, "sink");
            while (true) {
                int i11 = this.left;
                if (i11 != 0) {
                    long j12 = this.source.read(sink, Math.min(j11, i11));
                    if (j12 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j12;
                    return j12;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        public final void setFlags(int i11) {
            this.flags = i11;
        }

        public final void setLeft(int i11) {
            this.left = i11;
        }

        public final void setLength(int i11) {
            this.length = i11;
        }

        public final void setPadding(int i11) {
            this.padding = i11;
        }

        public final void setStreamId(int i11) {
            this.streamId = i11;
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        public C38204i1 timeout() {
            return this.source.timeout();
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Handler {
        void ackSettings();

        void alternateService(int i11, @NotNull String str, @NotNull ByteString byteString, @NotNull String str2, int i12, long j11);

        void data(boolean z11, int i11, @NotNull BufferedSource bufferedSource, int i12) throws IOException;

        void goAway(int i11, @NotNull ErrorCode errorCode, @NotNull ByteString byteString);

        void headers(boolean z11, int i11, int i12, @NotNull List<Header> list);

        void ping(boolean z11, int i11, int i12);

        void priority(int i11, int i12, int i13, boolean z11);

        void pushPromise(int i11, int i12, @NotNull List<Header> list) throws IOException;

        void rstStream(int i11, @NotNull ErrorCode errorCode);

        void settings(boolean z11, @NotNull Settings settings);

        void windowUpdate(int i11, long j11);
    }

    private final void readPriority(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i11 == 5) {
            if (i13 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            readPriority(handler, i13);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i11 + " != 5");
        }
    }

    private final void readRstStream(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i11 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i11 + " != 4");
        }
        if (i13 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i14 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i14);
        if (errorCodeFromHttp2 != null) {
            handler.rstStream(i13, errorCodeFromHttp2);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i14);
    }

    private final void readWindowUpdate(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i11 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i11);
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.windowUpdate(i13, jAnd);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        C35645f0.m144275o(logger2, "getLogger(Http2::class.java.name)");
        logger = logger2;
    }

    public Http2Reader(@NotNull BufferedSource source, boolean z11) {
        C35645f0.m144276p(source, "source");
        this.source = source;
        this.client = z11;
        ContinuationSource continuationSource = new ContinuationSource(source);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, 4096, 0, 4, null);
    }

    private final void readData(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z11 = (i12 & 1) != 0;
        if ((i12 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAnd = (i12 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.data(z11, i13, this.source, Companion.lengthWithoutPadding(i11, i12, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i11 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i11);
        }
        if (i13 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i14 = this.source.readInt();
        int i15 = this.source.readInt();
        int i16 = i11 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i15);
        if (errorCodeFromHttp2 == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i15);
        }
        ByteString byteStringMo157167z = ByteString.EMPTY;
        if (i16 > 0) {
            byteStringMo157167z = this.source.mo157167z(i16);
        }
        handler.goAway(i14, errorCodeFromHttp2, byteStringMo157167z);
    }

    private final List<Header> readHeaderBlock(int i11, int i12, int i13, int i14) throws IOException {
        this.continuation.setLeft(i11);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i12);
        this.continuation.setFlags(i13);
        this.continuation.setStreamId(i14);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z11 = (i12 & 1) != 0;
        int iAnd = (i12 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        if ((i12 & 32) != 0) {
            readPriority(handler, i13);
            i11 -= 5;
        }
        handler.headers(z11, i13, -1, readHeaderBlock(Companion.lengthWithoutPadding(i11, i12, iAnd), iAnd, i12, i13));
    }

    private final void readPing(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i11 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i11);
        }
        if (i13 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.ping((i12 & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void readPushPromise(Handler handler, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAnd = (i12 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.pushPromise(i13, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i11 - 4, i12, iAnd), iAnd, i12, i13));
    }

    private final void readSettings(Handler handler, int i11, int i12, int i13) throws IOException {
        int i14;
        if (i13 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i12 & 1) != 0) {
            if (i11 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.ackSettings();
            return;
        }
        if (i11 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i11);
        }
        Settings settings = new Settings();
        C41566j c41566jM168253B1 = C41577u.m168253B1(C41577u.m168316W1(0, i11), 6);
        int iM168203d = c41566jM168253B1.m168203d();
        int iM168204h = c41566jM168253B1.m168204h();
        int iM168205i = c41566jM168253B1.m168205i();
        if ((iM168205i > 0 && iM168203d <= iM168204h) || (iM168205i < 0 && iM168204h <= iM168203d)) {
            while (true) {
                int iAnd = Util.and(this.source.readShort(), 65535);
                i14 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i14 < 16384 || i14 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i14 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iAnd = 7;
                    }
                } else if (i14 != 0 && i14 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                settings.set(iAnd, i14);
                if (iM168203d == iM168204h) {
                    break;
                } else {
                    iM168203d += iM168205i;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i14);
        }
        handler.settings(false, settings);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean nextFrame(boolean z11, @NotNull Handler handler) throws IOException {
        C35645f0.m144276p(handler, "handler");
        try {
            this.source.mo157150b0(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + medium);
            }
            int iAnd = Util.and(this.source.readByte(), 255);
            int iAnd2 = Util.and(this.source.readByte(), 255);
            int i11 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i11, medium, iAnd, iAnd2));
            }
            if (z11 && iAnd != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + Http2.INSTANCE.formattedType$okhttp(iAnd));
            }
            switch (iAnd) {
                case 0:
                    readData(handler, medium, iAnd2, i11);
                    return true;
                case 1:
                    readHeaders(handler, medium, iAnd2, i11);
                    return true;
                case 2:
                    readPriority(handler, medium, iAnd2, i11);
                    return true;
                case 3:
                    readRstStream(handler, medium, iAnd2, i11);
                    return true;
                case 4:
                    readSettings(handler, medium, iAnd2, i11);
                    return true;
                case 5:
                    readPushPromise(handler, medium, iAnd2, i11);
                    return true;
                case 6:
                    readPing(handler, medium, iAnd2, i11);
                    return true;
                case 7:
                    readGoAway(handler, medium, iAnd2, i11);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, iAnd2, i11);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(@NotNull Handler handler) throws IOException {
        C35645f0.m144276p(handler, "handler");
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        BufferedSource bufferedSource = this.source;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteStringMo157167z = bufferedSource.mo157167z(byteString.size());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION " + byteStringMo157167z.hex(), new Object[0]));
        }
        if (C35645f0.m144267g(byteString, byteStringMo157167z)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + byteStringMo157167z.utf8());
    }

    private final void readPriority(Handler handler, int i11) throws IOException {
        int i12 = this.source.readInt();
        handler.priority(i11, i12 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i12) != 0);
    }
}
