package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okhttp3.internal.Util;
import okio.ByteString;
import okio.C38204i1;
import okio.C38223l;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Relay {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long FILE_HEADER_SIZE = 32;

    @InterfaceC38922g
    @NotNull
    public static final ByteString PREFIX_CLEAN;

    @InterfaceC38922g
    @NotNull
    public static final ByteString PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;

    @NotNull
    private final C38223l buffer;
    private final long bufferMaxSize;
    private boolean complete;

    @Nullable
    private RandomAccessFile file;

    @NotNull
    private final ByteString metadata;
    private int sourceCount;

    @Nullable
    private InterfaceC38198g1 upstream;

    @NotNull
    private final C38223l upstreamBuffer;
    private long upstreamPos;

    @Nullable
    private Thread upstreamReader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull InterfaceC38198g1 upstream, @NotNull ByteString metadata, long j11) throws IOException {
            C35645f0.m144276p(file, "file");
            C35645f0.m144276p(upstream, "upstream");
            C35645f0.m144276p(metadata, "metadata");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, upstream, 0L, metadata, j11, null);
            randomAccessFile.setLength(0L);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return relay;
        }

        @NotNull
        public final Relay read(@NotNull File file) throws IOException {
            C35645f0.m144276p(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            C35645f0.m144275o(channel, "randomAccessFile.channel");
            FileOperator fileOperator = new FileOperator(channel);
            C38223l c38223l = new C38223l();
            fileOperator.read(0L, c38223l, 32L);
            if (!C35645f0.m144267g(c38223l.mo157167z(r11.size()), Relay.PREFIX_CLEAN)) {
                throw new IOException("unreadable cache file");
            }
            long j11 = c38223l.readLong();
            long j12 = c38223l.readLong();
            C38223l c38223l2 = new C38223l();
            fileOperator.read(32 + j11, c38223l2, j12);
            return new Relay(randomAccessFile, null, j11, c38223l2.mo157139I(), 0L, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,356:1\n563#2:357\n*S KotlinDebug\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n*L\n267#1:357\n*E\n"})
    public final class RelaySource implements InterfaceC38198g1 {

        @Nullable
        private FileOperator fileOperator;
        private long sourcePos;

        @NotNull
        private final C38204i1 timeout = new C38204i1();

        public RelaySource() {
            RandomAccessFile file = Relay.this.getFile();
            C35645f0.m144273m(file);
            FileChannel channel = file.getChannel();
            C35645f0.m144275o(channel, "file!!.channel");
            this.fileOperator = new FileOperator(channel);
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.fileOperator == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.fileOperator = null;
            Relay relay = Relay.this;
            synchronized (relay) {
                try {
                    relay.setSourceCount(relay.getSourceCount() - 1);
                    if (relay.getSourceCount() == 0) {
                        RandomAccessFile file = relay.getFile();
                        relay.setFile(null);
                        randomAccessFile = file;
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (randomAccessFile != null) {
                Util.closeQuietly(randomAccessFile);
            }
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) throws IOException {
            char c11;
            C35645f0.m144276p(sink, "sink");
            if (this.fileOperator == null) {
                throw new IllegalStateException("Check failed.");
            }
            Relay relay = Relay.this;
            synchronized (relay) {
                while (true) {
                    try {
                        if (this.sourcePos != relay.getUpstreamPos()) {
                            long upstreamPos = relay.getUpstreamPos() - relay.getBuffer().size();
                            if (this.sourcePos >= upstreamPos) {
                                long jMin = Math.min(j11, relay.getUpstreamPos() - this.sourcePos);
                                relay.getBuffer().m157679l0(sink, this.sourcePos - upstreamPos, jMin);
                                this.sourcePos += jMin;
                                return jMin;
                            }
                            c11 = 2;
                        } else if (!relay.getComplete()) {
                            if (relay.getUpstreamReader() == null) {
                                relay.setUpstreamReader(Thread.currentThread());
                                c11 = 1;
                                break;
                            }
                            this.timeout.waitUntilNotified(relay);
                        } else {
                            return -1L;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c11 == 2) {
                    long jMin2 = Math.min(j11, Relay.this.getUpstreamPos() - this.sourcePos);
                    FileOperator fileOperator = this.fileOperator;
                    C35645f0.m144273m(fileOperator);
                    fileOperator.read(this.sourcePos + 32, sink, jMin2);
                    this.sourcePos += jMin2;
                    return jMin2;
                }
                try {
                    InterfaceC38198g1 upstream = Relay.this.getUpstream();
                    C35645f0.m144273m(upstream);
                    long j12 = upstream.read(Relay.this.getUpstreamBuffer(), Relay.this.getBufferMaxSize());
                    if (j12 == -1) {
                        Relay relay2 = Relay.this;
                        relay2.commit(relay2.getUpstreamPos());
                        Relay relay3 = Relay.this;
                        synchronized (relay3) {
                            relay3.setUpstreamReader(null);
                            C35645f0.m144274n(relay3, "null cannot be cast to non-null type java.lang.Object");
                            relay3.notifyAll();
                            C35487h2 c35487h2 = C35487h2.f133515a;
                        }
                        return -1L;
                    }
                    long jMin3 = Math.min(j12, j11);
                    Relay.this.getUpstreamBuffer().m157679l0(sink, 0L, jMin3);
                    this.sourcePos += jMin3;
                    FileOperator fileOperator2 = this.fileOperator;
                    C35645f0.m144273m(fileOperator2);
                    fileOperator2.write(Relay.this.getUpstreamPos() + 32, Relay.this.getUpstreamBuffer().clone(), j12);
                    Relay relay4 = Relay.this;
                    synchronized (relay4) {
                        try {
                            relay4.getBuffer().write(relay4.getUpstreamBuffer(), j12);
                            if (relay4.getBuffer().size() > relay4.getBufferMaxSize()) {
                                relay4.getBuffer().skip(relay4.getBuffer().size() - relay4.getBufferMaxSize());
                            }
                            relay4.setUpstreamPos(relay4.getUpstreamPos() + j12);
                            C35487h2 c35487h22 = C35487h2.f133515a;
                        } finally {
                        }
                    }
                    Relay relay5 = Relay.this;
                    synchronized (relay5) {
                        relay5.setUpstreamReader(null);
                        C35645f0.m144274n(relay5, "null cannot be cast to non-null type java.lang.Object");
                        relay5.notifyAll();
                    }
                    return jMin3;
                } catch (Throwable th3) {
                    Relay relay6 = Relay.this;
                    synchronized (relay6) {
                        relay6.setUpstreamReader(null);
                        C35645f0.m144274n(relay6, "null cannot be cast to non-null type java.lang.Object");
                        relay6.notifyAll();
                        C35487h2 c35487h23 = C35487h2.f133515a;
                        throw th3;
                    }
                }
            }
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        public C38204i1 timeout() {
            return this.timeout;
        }
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, InterfaceC38198g1 interfaceC38198g1, long j11, ByteString byteString, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessFile, interfaceC38198g1, j11, byteString, j12);
    }

    @Nullable
    public final InterfaceC38198g1 newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    static {
        ByteString.C38177a c38177a = ByteString.Companion;
        PREFIX_CLEAN = c38177a.m157183l("OkHttp cache v1\n");
        PREFIX_DIRTY = c38177a.m157183l("OkHttp DIRTY :(\n");
    }

    private Relay(RandomAccessFile randomAccessFile, InterfaceC38198g1 interfaceC38198g1, long j11, ByteString byteString, long j12) {
        this.file = randomAccessFile;
        this.upstream = interfaceC38198g1;
        this.upstreamPos = j11;
        this.metadata = byteString;
        this.bufferMaxSize = j12;
        this.upstreamBuffer = new C38223l();
        this.complete = this.upstream == null;
        this.buffer = new C38223l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeHeader(ByteString byteString, long j11, long j12) throws IOException {
        C38223l c38223l = new C38223l();
        c38223l.mo157234M(byteString);
        c38223l.writeLong(j11);
        c38223l.writeLong(j12);
        if (c38223l.size() != 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        RandomAccessFile randomAccessFile = this.file;
        C35645f0.m144273m(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        C35645f0.m144275o(channel, "file!!.channel");
        new FileOperator(channel).write(0L, c38223l, 32L);
    }

    private final void writeMetadata(long j11) throws IOException {
        C38223l c38223l = new C38223l();
        c38223l.mo157234M(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        C35645f0.m144273m(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        C35645f0.m144275o(channel, "file!!.channel");
        new FileOperator(channel).write(32 + j11, c38223l, this.metadata.size());
    }

    @NotNull
    public final C38223l getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    @Nullable
    public final InterfaceC38198g1 getUpstream() {
        return this.upstream;
    }

    @NotNull
    public final C38223l getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    @NotNull
    public final ByteString metadata() {
        return this.metadata;
    }

    public final void setComplete(boolean z11) {
        this.complete = z11;
    }

    public final void setFile(@Nullable RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i11) {
        this.sourceCount = i11;
    }

    public final void setUpstream(@Nullable InterfaceC38198g1 interfaceC38198g1) {
        this.upstream = interfaceC38198g1;
    }

    public final void setUpstreamPos(long j11) {
        this.upstreamPos = j11;
    }

    public final void setUpstreamReader(@Nullable Thread thread) {
        this.upstreamReader = thread;
    }

    public final void commit(long j11) throws IOException {
        writeMetadata(j11);
        RandomAccessFile randomAccessFile = this.file;
        C35645f0.m144273m(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j11, this.metadata.size());
        RandomAccessFile randomAccessFile2 = this.file;
        C35645f0.m144273m(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
        InterfaceC38198g1 interfaceC38198g1 = this.upstream;
        if (interfaceC38198g1 != null) {
            Util.closeQuietly(interfaceC38198g1);
        }
        this.upstream = null;
    }
}
