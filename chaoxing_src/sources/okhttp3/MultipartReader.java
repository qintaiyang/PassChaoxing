package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okhttp3.internal.http1.HeadersReader;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38204i1;
import okio.C38223l;
import okio.C38239s0;
import okio.C38245v0;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MultipartReader implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final C38245v0 afterBoundaryOptions;

    @NotNull
    private final String boundary;
    private boolean closed;

    @NotNull
    private final ByteString crlfDashDashBoundary;

    @Nullable
    private PartSource currentPart;

    @NotNull
    private final ByteString dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final C38245v0 getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Part implements Closeable {

        @NotNull
        private final BufferedSource body;

        @NotNull
        private final Headers headers;

        public Part(@NotNull Headers headers, @NotNull BufferedSource body) {
            C35645f0.m144276p(headers, "headers");
            C35645f0.m144276p(body, "body");
            this.headers = headers;
            this.body = body;
        }

        @InterfaceC38925j(name = "body")
        @NotNull
        public final BufferedSource body() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.body.close();
        }

        @InterfaceC38925j(name = "headers")
        @NotNull
        public final Headers headers() {
            return this.headers;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,210:1\n1#2:211\n268#3,26:212\n*S KotlinDebug\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n*L\n159#1:212,26\n*E\n"})
    public final class PartSource implements InterfaceC38198g1 {

        @NotNull
        private final C38204i1 timeout = new C38204i1();

        public PartSource() {
        }

        @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (C35645f0.m144267g(MultipartReader.this.currentPart, this)) {
                MultipartReader.this.currentPart = null;
            }
        }

        @Override // okio.InterfaceC38198g1
        public long read(@NotNull C38223l sink, long j11) {
            long j12;
            C35645f0.m144276p(sink, "sink");
            if (j11 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
            }
            if (!C35645f0.m144267g(MultipartReader.this.currentPart, this)) {
                throw new IllegalStateException("closed");
            }
            C38204i1 c38204i1Timeout = MultipartReader.this.source.timeout();
            C38204i1 c38204i1 = this.timeout;
            MultipartReader multipartReader = MultipartReader.this;
            long jTimeoutNanos = c38204i1Timeout.timeoutNanos();
            long jM157334a = C38204i1.Companion.m157334a(c38204i1.timeoutNanos(), c38204i1Timeout.timeoutNanos());
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            c38204i1Timeout.timeout(jM157334a, timeUnit);
            if (!c38204i1Timeout.hasDeadline()) {
                if (c38204i1.hasDeadline()) {
                    c38204i1Timeout.deadlineNanoTime(c38204i1.deadlineNanoTime());
                }
                try {
                    long jCurrentPartBytesRemaining = multipartReader.currentPartBytesRemaining(j11);
                    long j13 = jCurrentPartBytesRemaining == 0 ? -1L : multipartReader.source.read(sink, jCurrentPartBytesRemaining);
                    c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                    if (c38204i1.hasDeadline()) {
                        c38204i1Timeout.clearDeadline();
                    }
                    return j13;
                } catch (Throwable th2) {
                    c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                    if (c38204i1.hasDeadline()) {
                        c38204i1Timeout.clearDeadline();
                    }
                    throw th2;
                }
            }
            long jDeadlineNanoTime = c38204i1Timeout.deadlineNanoTime();
            if (c38204i1.hasDeadline()) {
                j12 = 0;
                c38204i1Timeout.deadlineNanoTime(Math.min(c38204i1Timeout.deadlineNanoTime(), c38204i1.deadlineNanoTime()));
            } else {
                j12 = 0;
            }
            try {
                long jCurrentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(j11);
                long j14 = jCurrentPartBytesRemaining2 == j12 ? -1L : multipartReader.source.read(sink, jCurrentPartBytesRemaining2);
                c38204i1Timeout.timeout(jTimeoutNanos, timeUnit);
                if (c38204i1.hasDeadline()) {
                    c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                return j14;
            } catch (Throwable th3) {
                c38204i1Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (c38204i1.hasDeadline()) {
                    c38204i1Timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                throw th3;
            }
        }

        @Override // okio.InterfaceC38198g1
        @NotNull
        public C38204i1 timeout() {
            return this.timeout;
        }
    }

    public MultipartReader(@NotNull BufferedSource source, @NotNull String boundary) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
        this.dashDashBoundary = new C38223l().mo157238V(C33144d.f127409i).mo157238V(boundary).mo157139I();
        this.crlfDashDashBoundary = new C38223l().mo157238V("\r\n--").mo157238V(boundary).mo157139I();
    }

    static {
        C38245v0.a aVar = C38245v0.f141122c;
        ByteString.C38177a c38177a = ByteString.Companion;
        afterBoundaryOptions = aVar.m157851d(c38177a.m157183l("\r\n"), c38177a.m157183l(C33144d.f127409i), c38177a.m157183l(" "), c38177a.m157183l("\t"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentPartBytesRemaining(long j11) throws IOException {
        this.source.mo157150b0(this.crlfDashDashBoundary.size());
        long jMo157152d = this.source.getBuffer().mo157152d(this.crlfDashDashBoundary);
        return jMo157152d == -1 ? Math.min(j11, (this.source.getBuffer().size() - this.crlfDashDashBoundary.size()) + 1) : Math.min(j11, jMo157152d);
    }

    @InterfaceC38925j(name = "boundary")
    @NotNull
    public final String boundary() {
        return this.boundary;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    @Nullable
    public final Part nextPart() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.mo157161n(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.size());
        } else {
            while (true) {
                long jCurrentPartBytesRemaining = currentPartBytesRemaining(8192L);
                if (jCurrentPartBytesRemaining == 0) {
                    break;
                }
                this.source.skip(jCurrentPartBytesRemaining);
            }
            this.source.skip(this.crlfDashDashBoundary.size());
        }
        boolean z11 = false;
        while (true) {
            int iMo157159k0 = this.source.mo157159k0(afterBoundaryOptions);
            if (iMo157159k0 == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iMo157159k0 == 0) {
                this.partCount++;
                Headers headers = new HeadersReader(this.source).readHeaders();
                PartSource partSource = new PartSource();
                this.currentPart = partSource;
                return new Part(headers, C38239s0.m157770e(partSource));
            }
            if (iMo157159k0 == 1) {
                if (z11) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.partCount == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.noMoreParts = true;
                return null;
            }
            if (iMo157159k0 == 2 || iMo157159k0 == 3) {
                z11 = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipartReader(@NotNull ResponseBody response) throws IOException {
        String strParameter;
        C35645f0.m144276p(response, "response");
        BufferedSource bufferedSourceSource = response.source();
        MediaType mediaTypeContentType = response.contentType();
        if (mediaTypeContentType != null && (strParameter = mediaTypeContentType.parameter("boundary")) != null) {
            this(bufferedSourceSource, strParameter);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
