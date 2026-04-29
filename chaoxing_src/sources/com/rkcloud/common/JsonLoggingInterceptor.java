package com.rkcloud.common;

import com.networkbench.agent.impl.NBSSpanMetricUnit;
import io.noties.markwon.ext.latex.C34207e;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.C35424v1;
import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;
import kotlin.jvm.internal.C35645f0;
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
import okio.BufferedSource;
import okio.C38223l;
import okio.C38250y;
import org.apache.http.protocol.HTTP;
import y50.C41577u;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class JsonLoggingInterceptor implements Interceptor {

    /* renamed from: a */
    public final InterfaceC29931a f113462a;

    /* renamed from: b */
    public final MediaType f113463b;

    /* renamed from: c */
    public volatile Set f113464c;

    /* renamed from: d */
    public volatile Level f113465d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Level {
        private static final /* synthetic */ InterfaceC35473a $ENTRIES;
        private static final /* synthetic */ Level[] $VALUES;
        public static final Level NONE = new Level(C41767e.f151484g, 0);
        public static final Level BASIC = new Level("BASIC", 1);
        public static final Level HEADERS = new Level("HEADERS", 2);
        public static final Level BODY = new Level("BODY", 3);

        private static final /* synthetic */ Level[] $values() {
            return new Level[]{NONE, BASIC, HEADERS, BODY};
        }

        static {
            Level[] levelArr$values = $values();
            $VALUES = levelArr$values;
            $ENTRIES = C35475c.m143652c(levelArr$values);
        }

        public static InterfaceC35473a<Level> getEntries() {
            return $ENTRIES;
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }

        private Level(String str, int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.common.JsonLoggingInterceptor$a */
    public interface InterfaceC29931a {
        /* renamed from: a */
        void mo121107a(String str);
    }

    /* renamed from: d */
    public final boolean m121106d(C38223l c38223l) {
        try {
            C38223l c38223l2 = new C38223l();
            c38223l.m157679l0(c38223l2, 0L, C41577u.m168254C(c38223l.size(), 64L));
            for (int i11 = 0; i11 < 16; i11++) {
                if (c38223l2.mo157153d0()) {
                    return true;
                }
                int iMo157138G = c38223l2.mo157138G();
                if (Character.isISOControl(iMo157138G) && !Character.isWhitespace(iMo157138G)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012a A[LOOP:0: B:50:0x0128->B:51:0x012a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022d  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws Exception {
        boolean z11;
        boolean z12;
        long j11;
        ResponseBody responseBody;
        long j12;
        String string;
        Long l11;
        Charset UTF_8;
        int size;
        int i11;
        Charset UTF_82;
        C35645f0.m144276p(chain, "chain");
        Request request = chain.request();
        Level level = this.f113465d;
        Level level2 = Level.NONE;
        if (level == level2) {
            return chain.proceed(request);
        }
        RequestBody requestBodyBody = request.body();
        MediaType mediaTypeContentType = requestBodyBody != null ? requestBodyBody.contentType() : null;
        Level level3 = this.f113465d;
        if (C35645f0.m144267g(mediaTypeContentType, this.f113463b)) {
            level2 = level3;
        }
        boolean z13 = level2 == Level.BODY;
        boolean z14 = z13 || level2 == Level.HEADERS;
        RequestBody requestBodyBody2 = request.body();
        Connection connection = chain.connection();
        String str = "--> " + request.method() + " " + request.url() + (connection != null ? " " + connection.protocol() : "");
        if (!z14 && requestBodyBody2 != null) {
            str = str + " (" + requestBodyBody2.contentLength() + "-byte body)";
        }
        this.f113462a.mo121107a(str);
        if (z14) {
            j11 = -1;
            Headers headers = request.headers();
            if (requestBodyBody2 != null) {
                MediaType mediaTypeContentType2 = requestBodyBody2.contentType();
                if (mediaTypeContentType2 == null || headers.get("Content-Type") != null) {
                    z11 = z13;
                } else {
                    InterfaceC29931a interfaceC29931a = this.f113462a;
                    StringBuilder sb2 = new StringBuilder();
                    z11 = z13;
                    sb2.append("Content-Type: ");
                    sb2.append(mediaTypeContentType2);
                    interfaceC29931a.mo121107a(sb2.toString());
                }
                if (requestBodyBody2.contentLength() != -1 && headers.get("Content-Length") == null) {
                    InterfaceC29931a interfaceC29931a2 = this.f113462a;
                    boolean z15 = z14;
                    long jContentLength = requestBodyBody2.contentLength();
                    StringBuilder sb3 = new StringBuilder();
                    z12 = z15;
                    sb3.append("Content-Length: ");
                    sb3.append(jContentLength);
                    interfaceC29931a2.mo121107a(sb3.toString());
                }
                size = headers.size();
                for (i11 = 0; i11 < size; i11++) {
                    m121104b(headers, i11);
                }
                if (z11 || requestBodyBody2 == null) {
                    this.f113462a.mo121107a("--> END " + request.method());
                } else if (m121105c(request.headers())) {
                    this.f113462a.mo121107a("--> END " + request.method() + " (encoded body omitted)");
                } else if (requestBodyBody2.isDuplex()) {
                    this.f113462a.mo121107a("--> END " + request.method() + " (duplex request body omitted)");
                } else if (requestBodyBody2.isOneShot()) {
                    this.f113462a.mo121107a("--> END " + request.method() + " (one-shot body omitted)");
                } else {
                    C38223l c38223l = new C38223l();
                    requestBodyBody2.writeTo(c38223l);
                    MediaType mediaTypeContentType3 = requestBodyBody2.contentType();
                    if (mediaTypeContentType3 == null || (UTF_82 = mediaTypeContentType3.charset(StandardCharsets.UTF_8)) == null) {
                        UTF_82 = StandardCharsets.UTF_8;
                        C35645f0.m144275o(UTF_82, "UTF_8");
                    }
                    this.f113462a.mo121107a("");
                    if (m121106d(c38223l)) {
                        this.f113462a.mo121107a(c38223l.mo157137F(UTF_82));
                        this.f113462a.mo121107a("--> END " + request.method() + " (" + requestBodyBody2.contentLength() + "-byte body)");
                    } else {
                        this.f113462a.mo121107a("--> END " + request.method() + " (binary " + requestBodyBody2.contentLength() + "-byte body omitted)");
                    }
                }
            } else {
                z11 = z13;
            }
            z12 = z14;
            size = headers.size();
            while (i11 < size) {
            }
            if (z11) {
                this.f113462a.mo121107a("--> END " + request.method());
            }
        } else {
            z11 = z13;
            z12 = z14;
            j11 = -1;
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            C35645f0.m144273m(responseBodyBody);
            long jContentLength2 = responseBodyBody.contentLength();
            String str2 = jContentLength2 != j11 ? jContentLength2 + "-byte" : "unknown-length";
            InterfaceC29931a interfaceC29931a3 = this.f113462a;
            int iCode = responseProceed.code();
            if (responseProceed.message().length() == 0) {
                responseBody = responseBodyBody;
                j12 = jContentLength2;
                string = "";
            } else {
                String strMessage = responseProceed.message();
                responseBody = responseBodyBody;
                StringBuilder sb4 = new StringBuilder();
                j12 = jContentLength2;
                sb4.append(C34207e.f129636e);
                sb4.append(strMessage);
                string = sb4.toString();
            }
            interfaceC29931a3.mo121107a("<-- " + iCode + string + " " + responseProceed.request().url() + " (" + millis + NBSSpanMetricUnit.Millisecond + (z12 ? "" : ", " + str2 + " body") + ")");
            if (z12) {
                Headers headers2 = responseProceed.headers();
                int size2 = headers2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    m121104b(headers2, i12);
                }
                if (z11 && HttpHeaders.promisesBody(responseProceed)) {
                    if (m121105c(responseProceed.headers())) {
                        this.f113462a.mo121107a("<-- END HTTP (encoded body omitted)");
                        return responseProceed;
                    }
                    BufferedSource bufferedSourceSource = responseBody.source();
                    bufferedSourceSource.request(Long.MAX_VALUE);
                    C38223l buffer = bufferedSourceSource.getBuffer();
                    if (C36670g0.m149920c2("gzip", headers2.get("Content-Encoding"), true)) {
                        Long lValueOf = Long.valueOf(buffer.size());
                        C38250y c38250y = new C38250y(buffer.clone());
                        try {
                            buffer = new C38223l();
                            buffer.mo157239X(c38250y);
                            C35493b.m143717a(c38250y, null);
                            l11 = lValueOf;
                        } finally {
                        }
                    } else {
                        l11 = null;
                    }
                    MediaType mediaTypeContentType4 = responseBody.contentType();
                    if (mediaTypeContentType4 == null || (UTF_8 = mediaTypeContentType4.charset(StandardCharsets.UTF_8)) == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        C35645f0.m144275o(UTF_8, "UTF_8");
                    }
                    if (!m121106d(buffer)) {
                        this.f113462a.mo121107a("");
                        this.f113462a.mo121107a("<-- END HTTP (binary " + buffer.size() + "-byte body omitted)");
                        return responseProceed;
                    }
                    if (j12 != 0) {
                        this.f113462a.mo121107a("");
                        this.f113462a.mo121107a(buffer.clone().mo157137F(UTF_8));
                    }
                    if (l11 == null) {
                        this.f113462a.mo121107a("<-- END HTTP (" + buffer.size() + "-byte body)");
                        return responseProceed;
                    }
                    this.f113462a.mo121107a("<-- END HTTP (" + buffer.size() + "-byte, " + l11 + "-gzipped-byte body)");
                    return responseProceed;
                }
                this.f113462a.mo121107a("<-- END HTTP");
            }
            return responseProceed;
        } catch (Exception e11) {
            this.f113462a.mo121107a("<-- HTTP FAILED: " + e11);
            throw e11;
        }
    }

    public JsonLoggingInterceptor(InterfaceC29931a logger) {
        C35645f0.m144276p(logger, "logger");
        this.f113462a = logger;
        this.f113463b = MediaType.Companion.get("application/json;charset=UTF-8");
        this.f113464c = C35424v1.m143436k();
        this.f113465d = Level.NONE;
    }

    /* renamed from: a */
    public final void m121103a(Level level) {
        C35645f0.m144276p(level, "<set-?>");
        this.f113465d = level;
    }

    /* renamed from: b */
    public final void m121104b(Headers headers, int i11) {
        String strValue = this.f113464c.contains(headers.name(i11)) ? "██" : headers.value(i11);
        this.f113462a.mo121107a(headers.name(i11) + ": " + strValue);
    }

    /* renamed from: c */
    public final boolean m121105c(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || C36670g0.m149920c2(str, HTTP.IDENTITY_CODING, true) || C36670g0.m149920c2(str, "gzip", true)) ? false : true;
    }
}
