package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.C39555u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39533e0<T> {

    /* renamed from: a */
    public final Response f143430a;

    /* renamed from: b */
    @Nullable
    public final T f143431b;

    /* renamed from: c */
    @Nullable
    public final ResponseBody f143432c;

    /* renamed from: c */
    public static <T> C39533e0<T> m160407c(int i11, ResponseBody responseBody) {
        Objects.requireNonNull(responseBody, "body == null");
        if (i11 >= 400) {
            return m160408d(responseBody, new Response.Builder().body(new C39555u.c(responseBody.contentType(), responseBody.contentLength())).code(i11).message("Response.error()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 400: " + i11);
    }

    /* renamed from: d */
    public static <T> C39533e0<T> m160408d(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new C39533e0<>(response, null, responseBody);
    }

    /* renamed from: j */
    public static <T> C39533e0<T> m160409j(int i11, @Nullable T t11) {
        if (i11 >= 200 && i11 < 300) {
            return m160412m(t11, new Response.Builder().code(i11).message("Response.success()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i11);
    }

    /* renamed from: k */
    public static <T> C39533e0<T> m160410k(@Nullable T t11) {
        return m160412m(t11, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    /* renamed from: l */
    public static <T> C39533e0<T> m160411l(@Nullable T t11, Headers headers) {
        Objects.requireNonNull(headers, "headers == null");
        return m160412m(t11, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(headers).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    /* renamed from: m */
    public static <T> C39533e0<T> m160412m(@Nullable T t11, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new C39533e0<>(response, t11, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    /* renamed from: a */
    public T m160413a() {
        return this.f143431b;
    }

    /* renamed from: b */
    public int m160414b() {
        return this.f143430a.code();
    }

    @Nullable
    /* renamed from: e */
    public ResponseBody m160415e() {
        return this.f143432c;
    }

    /* renamed from: f */
    public Headers m160416f() {
        return this.f143430a.headers();
    }

    /* renamed from: g */
    public boolean m160417g() {
        return this.f143430a.isSuccessful();
    }

    /* renamed from: h */
    public String m160418h() {
        return this.f143430a.message();
    }

    /* renamed from: i */
    public Response m160419i() {
        return this.f143430a;
    }

    public String toString() {
        return this.f143430a.toString();
    }

    public C39533e0(Response response, @Nullable T t11, @Nullable ResponseBody responseBody) {
        this.f143430a = response;
        this.f143431b = t11;
        this.f143432c = responseBody;
    }
}
