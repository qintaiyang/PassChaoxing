package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.C36585s;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.C38239s0;
import okio.InterfaceC38226m;
import org.apache.http.protocol.HTTP;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    private final boolean shouldIgnoreAndWaitForRealResponse(int i11) {
        if (i11 == 100) {
            return true;
        }
        return 102 <= i11 && i11 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9 A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133 A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167 A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017a A[Catch: IOException -> 0x00bc, TryCatch #3 {IOException -> 0x00bc, blocks: (B:39:0x00ae, B:41:0x00b7, B:44:0x00bf, B:46:0x00e9, B:48:0x00f2, B:49:0x00f5, B:50:0x0119, B:54:0x0124, B:56:0x0143, B:58:0x0151, B:65:0x0167, B:67:0x016d, B:71:0x017a, B:73:0x0196, B:74:0x019e, B:75:0x01a8, B:60:0x015c, B:55:0x0133), top: B:88:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Response.Builder responseHeaders;
        boolean z11;
        Response.Builder builder;
        Response.Builder responseHeaders2;
        int iCode;
        Response responseBuild;
        ResponseBody responseBodyBody;
        ?? PermitsRequestBody;
        Response.Builder builder2;
        C35645f0.m144276p(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange$okhttp = realInterceptorChain.getExchange$okhttp();
        C35645f0.m144273m(exchange$okhttp);
        Request request$okhttp = realInterceptorChain.getRequest$okhttp();
        RequestBody requestBodyBody = request$okhttp.body();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            exchange$okhttp.writeRequestHeaders(request$okhttp);
            PermitsRequestBody = HttpMethod.permitsRequestBody(request$okhttp.method());
        } catch (IOException e11) {
            e = e11;
            responseHeaders = null;
        }
        try {
            if (PermitsRequestBody == 0 || requestBodyBody == null) {
                exchange$okhttp.noRequestBody();
                PermitsRequestBody = 0;
                z11 = true;
            } else {
                if (C36670g0.m149920c2(HTTP.EXPECT_CONTINUE, request$okhttp.header("Expect"), true)) {
                    exchange$okhttp.flushRequest();
                    responseHeaders = exchange$okhttp.readResponseHeaders(true);
                    try {
                        exchange$okhttp.responseHeadersStart();
                        z11 = false;
                        builder2 = responseHeaders;
                    } catch (IOException e12) {
                        e = e12;
                        z11 = true;
                        builder = responseHeaders;
                        if (!(e instanceof ConnectionShutdownException)) {
                            throw e;
                        }
                        responseHeaders2 = builder;
                        if (!exchange$okhttp.getHasFailure$okhttp()) {
                            throw e;
                        }
                        if (responseHeaders2 == null) {
                        }
                        Response responseBuild2 = responseHeaders2.request(request$okhttp).handshake(exchange$okhttp.getConnection$okhttp().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
                        iCode = responseBuild2.code();
                        if (shouldIgnoreAndWaitForRealResponse(iCode)) {
                        }
                        exchange$okhttp.responseHeadersEnd(responseBuild2);
                        if (this.forWebSocket) {
                        }
                        if (!C36670g0.m149920c2("close", responseBuild.request().header("Connection"), true)) {
                            exchange$okhttp.noNewExchangesOnConnection();
                        }
                        if (iCode != 204) {
                            responseBodyBody = responseBuild.body();
                            if ((responseBodyBody == null ? responseBodyBody.contentLength() : -1L) > 0) {
                            }
                        }
                        return responseBuild;
                    }
                } else {
                    builder2 = null;
                    z11 = true;
                }
                if (builder2 != null) {
                    exchange$okhttp.noRequestBody();
                    PermitsRequestBody = builder2;
                    if (!exchange$okhttp.getConnection$okhttp().isMultiplexed$okhttp()) {
                        exchange$okhttp.noNewExchangesOnConnection();
                        PermitsRequestBody = builder2;
                    }
                } else if (requestBodyBody.isDuplex()) {
                    exchange$okhttp.flushRequest();
                    requestBodyBody.writeTo(C38239s0.m157769d(exchange$okhttp.createRequestBody(request$okhttp, true)));
                    PermitsRequestBody = builder2;
                } else {
                    InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(exchange$okhttp.createRequestBody(request$okhttp, false));
                    requestBodyBody.writeTo(interfaceC38226mM157769d);
                    interfaceC38226mM157769d.close();
                    PermitsRequestBody = builder2;
                }
            }
            if (requestBodyBody == null || !requestBodyBody.isDuplex()) {
                exchange$okhttp.finishRequest();
            }
            e = null;
            responseHeaders2 = PermitsRequestBody;
        } catch (IOException e13) {
            e = e13;
            builder = PermitsRequestBody;
            if (!(e instanceof ConnectionShutdownException)) {
            }
        }
        if (responseHeaders2 == null) {
            try {
                responseHeaders2 = exchange$okhttp.readResponseHeaders(false);
                C35645f0.m144273m(responseHeaders2);
                if (z11) {
                    exchange$okhttp.responseHeadersStart();
                    z11 = false;
                }
            } catch (IOException e14) {
                if (e == null) {
                    throw e14;
                }
                C36585s.m149258a(e, e14);
                throw e;
            }
        }
        Response responseBuild22 = responseHeaders2.request(request$okhttp).handshake(exchange$okhttp.getConnection$okhttp().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        iCode = responseBuild22.code();
        if (shouldIgnoreAndWaitForRealResponse(iCode)) {
            Response.Builder responseHeaders3 = exchange$okhttp.readResponseHeaders(false);
            C35645f0.m144273m(responseHeaders3);
            if (z11) {
                exchange$okhttp.responseHeadersStart();
            }
            responseBuild22 = responseHeaders3.request(request$okhttp).handshake(exchange$okhttp.getConnection$okhttp().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            iCode = responseBuild22.code();
        }
        exchange$okhttp.responseHeadersEnd(responseBuild22);
        responseBuild = (this.forWebSocket || iCode != 101) ? responseBuild22.newBuilder().body(exchange$okhttp.openResponseBody(responseBuild22)).build() : responseBuild22.newBuilder().body(Util.EMPTY_RESPONSE).build();
        if (!C36670g0.m149920c2("close", responseBuild.request().header("Connection"), true) || C36670g0.m149920c2("close", Response.header$default(responseBuild, "Connection", null, 2, null), true)) {
            exchange$okhttp.noNewExchangesOnConnection();
        }
        if (iCode != 204 || iCode == 205) {
            responseBodyBody = responseBuild.body();
            if ((responseBodyBody == null ? responseBodyBody.contentLength() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(iCode);
                sb2.append(" had non-zero Content-Length: ");
                ResponseBody responseBodyBody2 = responseBuild.body();
                sb2.append(responseBodyBody2 != null ? Long.valueOf(responseBodyBody2.contentLength()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return responseBuild;
    }

    public CallServerInterceptor(boolean z11) {
        this.forWebSocket = z11;
    }
}
