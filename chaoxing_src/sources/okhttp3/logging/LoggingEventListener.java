package okhttp3.logging;

import com.chaoxing.aicore.request.CozeBaseRequester;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LoggingEventListener extends EventListener {

    @NotNull
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Factory implements EventListener.Factory {

        @NotNull
        private final HttpLoggingInterceptor.Logger logger;

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC38926k
        public Factory() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @InterfaceC38926k
        public Factory(@NotNull HttpLoggingInterceptor.Logger logger) {
            C35645f0.m144276p(logger, "logger");
            this.logger = logger;
        }

        @Override // okhttp3.EventListener.Factory
        @NotNull
        public EventListener create(@NotNull Call call) {
            C35645f0.m144276p(call, "call");
            return new LoggingEventListener(this.logger, null);
        }

        public /* synthetic */ Factory(HttpLoggingInterceptor.Logger logger, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? HttpLoggingInterceptor.Logger.DEFAULT : logger);
        }
    }

    public /* synthetic */ LoggingEventListener(HttpLoggingInterceptor.Logger logger, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger);
    }

    private LoggingEventListener(HttpLoggingInterceptor.Logger logger) {
        this.logger = logger;
    }

    private final void logWithTime(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        this.logger.log('[' + millis + " ms] " + str);
    }

    @Override // okhttp3.EventListener
    public void cacheConditionalHit(@NotNull Call call, @NotNull Response cachedResponse) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(cachedResponse, "cachedResponse");
        logWithTime(C35645f0.m144244C("cacheConditionalHit: ", cachedResponse));
    }

    @Override // okhttp3.EventListener
    public void cacheHit(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        logWithTime(C35645f0.m144244C("cacheHit: ", response));
    }

    @Override // okhttp3.EventListener
    public void cacheMiss(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("cacheMiss");
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("callEnd");
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
        logWithTime(C35645f0.m144244C("callFailed: ", ioe));
    }

    @Override // okhttp3.EventListener
    public void callStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        this.startNs = System.nanoTime();
        logWithTime(C35645f0.m144244C("callStart: ", call.request()));
    }

    @Override // okhttp3.EventListener
    public void canceled(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime(CozeBaseRequester.f17205p);
    }

    @Override // okhttp3.EventListener
    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
        logWithTime(C35645f0.m144244C("connectEnd: ", protocol));
    }

    @Override // okhttp3.EventListener
    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
        C35645f0.m144276p(ioe, "ioe");
        logWithTime("connectFailed: " + protocol + C34207e.f129636e + ioe);
    }

    @Override // okhttp3.EventListener
    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
        logWithTime("connectStart: " + inetSocketAddress + C34207e.f129636e + proxy);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(connection, "connection");
        logWithTime(C35645f0.m144244C("connectionAcquired: ", connection));
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(connection, "connection");
        logWithTime("connectionReleased");
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(@NotNull Call call, @NotNull String domainName, @NotNull List<? extends InetAddress> inetAddressList) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(domainName, "domainName");
        C35645f0.m144276p(inetAddressList, "inetAddressList");
        logWithTime(C35645f0.m144244C("dnsEnd: ", inetAddressList));
    }

    @Override // okhttp3.EventListener
    public void dnsStart(@NotNull Call call, @NotNull String domainName) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(domainName, "domainName");
        logWithTime(C35645f0.m144244C("dnsStart: ", domainName));
    }

    @Override // okhttp3.EventListener
    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl url, @NotNull List<? extends Proxy> proxies) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(proxies, "proxies");
        logWithTime(C35645f0.m144244C("proxySelectEnd: ", proxies));
    }

    @Override // okhttp3.EventListener
    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl url) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(url, "url");
        logWithTime(C35645f0.m144244C("proxySelectStart: ", url));
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@NotNull Call call, long j11) {
        C35645f0.m144276p(call, "call");
        logWithTime(C35645f0.m144244C("requestBodyEnd: byteCount=", Long.valueOf(j11)));
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public void requestFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
        logWithTime(C35645f0.m144244C("requestFailed: ", ioe));
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(request, "request");
        logWithTime("requestHeadersEnd");
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NotNull Call call, long j11) {
        C35645f0.m144276p(call, "call");
        logWithTime(C35645f0.m144244C("responseBodyEnd: byteCount=", Long.valueOf(j11)));
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public void responseFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
        logWithTime(C35645f0.m144244C("responseFailed: ", ioe));
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        logWithTime(C35645f0.m144244C("responseHeadersEnd: ", response));
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("responseHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        logWithTime(C35645f0.m144244C("satisfactionFailure: ", response));
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        C35645f0.m144276p(call, "call");
        logWithTime(C35645f0.m144244C("secureConnectEnd: ", handshake));
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
        logWithTime("secureConnectStart");
    }
}
