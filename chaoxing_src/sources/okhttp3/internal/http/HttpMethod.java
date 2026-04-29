package okhttp3.internal.http;

import anet.channel.request.Request;
import com.android.volley.toolbox.HttpClientStack;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpMethod {

    @NotNull
    public static final HttpMethod INSTANCE = new HttpMethod();

    @InterfaceC38930o
    public static final boolean permitsRequestBody(@NotNull String method) {
        C35645f0.m144276p(method, "method");
        return (C35645f0.m144267g(method, "GET") || C35645f0.m144267g(method, "HEAD")) ? false : true;
    }

    @InterfaceC38930o
    public static final boolean requiresRequestBody(@NotNull String method) {
        C35645f0.m144276p(method, "method");
        return C35645f0.m144267g(method, "POST") || C35645f0.m144267g(method, Request.Method.PUT) || C35645f0.m144267g(method, HttpClientStack.HttpPatch.METHOD_NAME) || C35645f0.m144267g(method, "PROPPATCH") || C35645f0.m144267g(method, "REPORT");
    }

    public final boolean invalidatesCache(@NotNull String method) {
        C35645f0.m144276p(method, "method");
        return C35645f0.m144267g(method, "POST") || C35645f0.m144267g(method, HttpClientStack.HttpPatch.METHOD_NAME) || C35645f0.m144267g(method, Request.Method.PUT) || C35645f0.m144267g(method, Request.Method.DELETE) || C35645f0.m144267g(method, "MOVE");
    }

    public final boolean redirectsToGet(@NotNull String method) {
        C35645f0.m144276p(method, "method");
        return !C35645f0.m144267g(method, "PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String method) {
        C35645f0.m144276p(method, "method");
        return C35645f0.m144267g(method, "PROPFIND");
    }

    private HttpMethod() {
    }
}
