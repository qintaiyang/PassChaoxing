package okhttp3.logging;

import com.networkbench.agent.impl.NBSSpanMetricUnit;
import io.noties.markwon.ext.latex.C34207e;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.C38223l;
import okio.C38250y;
import org.apache.http.protocol.HTTP;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    @NotNull
    private volatile Set<String> headersToRedact;

    @NotNull
    private volatile Level level;

    @NotNull
    private final Logger logger;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Logger {

        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;

        @InterfaceC38922g
        @NotNull
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        void log(@NotNull String str);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static final class DefaultLogger implements Logger {
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public void log(@NotNull String message) {
                    C35645f0.m144276p(message, "message");
                    Platform.log$default(Platform.Companion.get(), message, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38926k
    public HttpLoggingInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @InterfaceC38926k
    public HttpLoggingInterceptor(@NotNull Logger logger) {
        C35645f0.m144276p(logger, "logger");
        this.logger = logger;
        this.headersToRedact = C35424v1.m143436k();
        this.level = Level.NONE;
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || C36670g0.m149920c2(str, HTTP.IDENTITY_CODING, true) || C36670g0.m149920c2(str, "gzip", true)) ? false : true;
    }

    private final void logHeader(Headers headers, int i11) {
        String strValue = this.headersToRedact.contains(headers.name(i11)) ? "██" : headers.value(i11);
        this.logger.log(headers.name(i11) + ": " + strValue);
    }

    @InterfaceC38925j(name = "-deprecated_level")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to var", replaceWith = @InterfaceC36765z0(expression = "level", imports = {}))
    @NotNull
    /* renamed from: -deprecated_level, reason: not valid java name */
    public final Level m170658deprecated_level() {
        return this.level;
    }

    @NotNull
    public final Level getLevel() {
        return this.level;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d2  */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        String str;
        long j11;
        boolean z11;
        Response responseProceed;
        boolean z12;
        ResponseBody responseBody;
        char c11;
        String string;
        Charset charset;
        Long lValueOf;
        C35645f0.m144276p(chain, "chain");
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        boolean z13 = level == Level.BODY;
        boolean z14 = z13 || level == Level.HEADERS;
        RequestBody requestBodyBody = request.body();
        Connection connection = chain.connection();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request.method());
        sb2.append(C34207e.f129636e);
        sb2.append(request.url());
        sb2.append(connection != null ? C35645f0.m144244C(" ", connection.protocol()) : "");
        String string2 = sb2.toString();
        if (!z14 && requestBodyBody != null) {
            string2 = string2 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        this.logger.log(string2);
        try {
            if (z14) {
                j11 = -1;
                Headers headers = request.headers();
                if (requestBodyBody != null) {
                    MediaType mediaTypeContentType = requestBodyBody.contentType();
                    if (mediaTypeContentType != null && headers.get("Content-Type") == null) {
                        this.logger.log(C35645f0.m144244C("Content-Type: ", mediaTypeContentType));
                    }
                    if (requestBodyBody.contentLength() != -1 && headers.get("Content-Length") == null) {
                        this.logger.log(C35645f0.m144244C("Content-Length: ", Long.valueOf(requestBodyBody.contentLength())));
                    }
                }
                int size = headers.size();
                for (int i11 = 0; i11 < size; i11++) {
                    logHeader(headers, i11);
                }
                if (!z13 || requestBodyBody == null) {
                    str = "";
                    z11 = z13;
                    this.logger.log(C35645f0.m144244C("--> END ", request.method()));
                } else {
                    if (bodyHasUnknownEncoding(request.headers())) {
                        this.logger.log("--> END " + request.method() + " (encoded body omitted)");
                    } else if (requestBodyBody.isDuplex()) {
                        this.logger.log("--> END " + request.method() + " (duplex request body omitted)");
                    } else if (requestBodyBody.isOneShot()) {
                        this.logger.log("--> END " + request.method() + " (one-shot body omitted)");
                    } else {
                        C38223l c38223l = new C38223l();
                        requestBodyBody.writeTo(c38223l);
                        MediaType mediaTypeContentType2 = requestBodyBody.contentType();
                        Charset UTF_8 = mediaTypeContentType2 == null ? null : mediaTypeContentType2.charset(StandardCharsets.UTF_8);
                        if (UTF_8 == null) {
                            UTF_8 = StandardCharsets.UTF_8;
                            C35645f0.m144275o(UTF_8, "UTF_8");
                        }
                        this.logger.log("");
                        if (Utf8Kt.isProbablyUtf8(c38223l)) {
                            this.logger.log(c38223l.mo157137F(UTF_8));
                            Logger logger = this.logger;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("--> END ");
                            sb3.append(request.method());
                            sb3.append(" (");
                            str = "";
                            sb3.append(requestBodyBody.contentLength());
                            sb3.append("-byte body)");
                            logger.log(sb3.toString());
                        } else {
                            str = "";
                            Logger logger2 = this.logger;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("--> END ");
                            sb4.append(request.method());
                            sb4.append(" (binary ");
                            z11 = z13;
                            sb4.append(requestBodyBody.contentLength());
                            sb4.append("-byte body omitted)");
                            logger2.log(sb4.toString());
                        }
                    }
                    str = "";
                }
                long jNanoTime = System.nanoTime();
                responseProceed = chain.proceed(request);
                long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                ResponseBody responseBodyBody = responseProceed.body();
                C35645f0.m144273m(responseBodyBody);
                long jContentLength = responseBodyBody.contentLength();
                String str2 = jContentLength == j11 ? jContentLength + "-byte" : "unknown-length";
                Logger logger3 = this.logger;
                StringBuilder sb5 = new StringBuilder();
                sb5.append("<-- ");
                sb5.append(responseProceed.code());
                if (responseProceed.message().length() != 0) {
                    z12 = z14;
                    responseBody = responseBodyBody;
                    string = str;
                    c11 = C34207e.f129636e;
                } else {
                    String strMessage = responseProceed.message();
                    z12 = z14;
                    StringBuilder sb6 = new StringBuilder();
                    responseBody = responseBodyBody;
                    c11 = C34207e.f129636e;
                    sb6.append(C34207e.f129636e);
                    sb6.append(strMessage);
                    string = sb6.toString();
                }
                sb5.append(string);
                sb5.append(c11);
                sb5.append(responseProceed.request().url());
                sb5.append(" (");
                sb5.append(millis);
                sb5.append(NBSSpanMetricUnit.Millisecond);
                sb5.append(z12 ? ", " + str2 + " body" : str);
                sb5.append(')');
                logger3.log(sb5.toString());
                if (z12) {
                    Headers headers2 = responseProceed.headers();
                    int size2 = headers2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        logHeader(headers2, i12);
                    }
                    if (z11 && HttpHeaders.promisesBody(responseProceed)) {
                        if (bodyHasUnknownEncoding(responseProceed.headers())) {
                            this.logger.log("<-- END HTTP (encoded body omitted)");
                            return responseProceed;
                        }
                        BufferedSource bufferedSourceSource = responseBody.source();
                        bufferedSourceSource.request(Long.MAX_VALUE);
                        C38223l buffer = bufferedSourceSource.getBuffer();
                        if (C36670g0.m149920c2("gzip", headers2.get("Content-Encoding"), true)) {
                            lValueOf = Long.valueOf(buffer.size());
                            C38250y c38250y = new C38250y(buffer.clone());
                            try {
                                buffer = new C38223l();
                                buffer.mo157239X(c38250y);
                                charset = null;
                                C35493b.m143717a(c38250y, null);
                            } finally {
                            }
                        } else {
                            charset = null;
                            lValueOf = null;
                        }
                        MediaType mediaTypeContentType3 = responseBody.contentType();
                        Charset UTF_82 = mediaTypeContentType3 == null ? charset : mediaTypeContentType3.charset(StandardCharsets.UTF_8);
                        if (UTF_82 == null) {
                            UTF_82 = StandardCharsets.UTF_8;
                            C35645f0.m144275o(UTF_82, "UTF_8");
                        }
                        if (!Utf8Kt.isProbablyUtf8(buffer)) {
                            this.logger.log(str);
                            this.logger.log("<-- END HTTP (binary " + buffer.size() + "-byte body omitted)");
                            return responseProceed;
                        }
                        String str3 = str;
                        if (jContentLength != 0) {
                            this.logger.log(str3);
                            this.logger.log(buffer.clone().mo157137F(UTF_82));
                        }
                        if (lValueOf == null) {
                            this.logger.log("<-- END HTTP (" + buffer.size() + "-byte body)");
                            return responseProceed;
                        }
                        this.logger.log("<-- END HTTP (" + buffer.size() + "-byte, " + lValueOf + "-gzipped-byte body)");
                        return responseProceed;
                    }
                    this.logger.log("<-- END HTTP");
                }
                return responseProceed;
            }
            str = "";
            j11 = -1;
            responseProceed = chain.proceed(request);
            long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody2 = responseProceed.body();
            C35645f0.m144273m(responseBodyBody2);
            long jContentLength2 = responseBodyBody2.contentLength();
            if (jContentLength2 == j11) {
            }
            Logger logger32 = this.logger;
            StringBuilder sb52 = new StringBuilder();
            sb52.append("<-- ");
            sb52.append(responseProceed.code());
            if (responseProceed.message().length() != 0) {
            }
            sb52.append(string);
            sb52.append(c11);
            sb52.append(responseProceed.request().url());
            sb52.append(" (");
            sb52.append(millis2);
            sb52.append(NBSSpanMetricUnit.Millisecond);
            if (z12) {
            }
            sb52.append(z12 ? ", " + str2 + " body" : str);
            sb52.append(')');
            logger32.log(sb52.toString());
            if (z12) {
            }
            return responseProceed;
        } catch (Exception e11) {
            this.logger.log(C35645f0.m144244C("<-- HTTP FAILED: ", e11));
            throw e11;
        }
        z11 = z13;
        long jNanoTime2 = System.nanoTime();
    }

    @InterfaceC38925j(name = "level")
    public final void level(@NotNull Level level) {
        C35645f0.m144276p(level, "<set-?>");
        this.level = level;
    }

    public final void redactHeader(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        TreeSet treeSet = new TreeSet(C36670g0.m149926i2(C35677v0.f133720a));
        C35396m0.m142729s0(treeSet, this.headersToRedact);
        treeSet.add(name);
        this.headersToRedact = treeSet;
    }

    @NotNull
    public final HttpLoggingInterceptor setLevel(@NotNull Level level) {
        C35645f0.m144276p(level, "level");
        level(level);
        return this;
    }

    public /* synthetic */ HttpLoggingInterceptor(Logger logger, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Logger.DEFAULT : logger);
    }
}
