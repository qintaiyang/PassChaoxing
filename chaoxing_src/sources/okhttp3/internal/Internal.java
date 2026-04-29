package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C35645f0;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "Internal")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Internal {
    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String line) {
        C35645f0.m144276p(builder, "builder");
        C35645f0.m144276p(line, "line");
        return builder.addLenient$okhttp(line);
    }

    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String name, @NotNull String value) {
        C35645f0.m144276p(builder, "builder");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(value, "value");
        return builder.addLenient$okhttp(name, value);
    }

    public static final void applyConnectionSpec(@NotNull ConnectionSpec connectionSpec, @NotNull SSLSocket sslSocket, boolean z11) {
        C35645f0.m144276p(connectionSpec, "connectionSpec");
        C35645f0.m144276p(sslSocket, "sslSocket");
        connectionSpec.apply$okhttp(sslSocket, z11);
    }

    @Nullable
    public static final Response cacheGet(@NotNull Cache cache, @NotNull Request request) {
        C35645f0.m144276p(cache, "cache");
        C35645f0.m144276p(request, "request");
        return cache.get$okhttp(request);
    }

    @NotNull
    public static final String cookieToString(@NotNull Cookie cookie, boolean z11) {
        C35645f0.m144276p(cookie, "cookie");
        return cookie.toString$okhttp(z11);
    }

    @Nullable
    public static final Cookie parseCookie(long j11, @NotNull HttpUrl url, @NotNull String setCookie) {
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(setCookie, "setCookie");
        return Cookie.Companion.parse$okhttp(j11, url, setCookie);
    }
}
