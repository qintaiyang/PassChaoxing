package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class EventListener {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Factory {
        @NotNull
        EventListener create(@NotNull Call call);
    }

    public void cacheConditionalHit(@NotNull Call call, @NotNull Response cachedResponse) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(cachedResponse, "cachedResponse");
    }

    public void cacheHit(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
    }

    public void cacheMiss(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void callEnd(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void callFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
    }

    public void callStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void canceled(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
        C35645f0.m144276p(ioe, "ioe");
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(inetSocketAddress, "inetSocketAddress");
        C35645f0.m144276p(proxy, "proxy");
    }

    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(connection, "connection");
    }

    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(connection, "connection");
    }

    public void dnsEnd(@NotNull Call call, @NotNull String domainName, @NotNull List<InetAddress> inetAddressList) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(domainName, "domainName");
        C35645f0.m144276p(inetAddressList, "inetAddressList");
    }

    public void dnsStart(@NotNull Call call, @NotNull String domainName) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(domainName, "domainName");
    }

    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl url, @NotNull List<Proxy> proxies) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(proxies, "proxies");
    }

    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl url) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(url, "url");
    }

    public void requestBodyEnd(@NotNull Call call, long j11) {
        C35645f0.m144276p(call, "call");
    }

    public void requestBodyStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void requestFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
    }

    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(request, "request");
    }

    public void requestHeadersStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void responseBodyEnd(@NotNull Call call, long j11) {
        C35645f0.m144276p(call, "call");
    }

    public void responseBodyStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void responseFailed(@NotNull Call call, @NotNull IOException ioe) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(ioe, "ioe");
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
    }

    public void responseHeadersStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }

    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
    }

    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        C35645f0.m144276p(call, "call");
    }

    public void secureConnectStart(@NotNull Call call) {
        C35645f0.m144276p(call, "call");
    }
}
