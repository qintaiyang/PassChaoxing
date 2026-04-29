package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.C6829u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6807e0<T> {

    /* renamed from: a */
    public final Response f20444a;

    /* renamed from: b */
    @Nullable
    public final T f20445b;

    /* renamed from: c */
    @Nullable
    public final ResponseBody f20446c;

    /* renamed from: c */
    public static <T> C6807e0<T> m22276c(int i9, ResponseBody responseBody) {
        Objects.requireNonNull(responseBody, "body == null");
        if (i9 >= 400) {
            return m22277d(responseBody, new Response.Builder().body(new C6829u.c(responseBody.contentType(), responseBody.contentLength())).code(i9).message("Response.error()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 400: " + i9);
    }

    /* renamed from: d */
    public static <T> C6807e0<T> m22277d(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new C6807e0<>(response, null, responseBody);
    }

    /* renamed from: j */
    public static <T> C6807e0<T> m22278j(int i9, @Nullable T t9) {
        if (i9 >= 200 && i9 < 300) {
            return m22281m(t9, new Response.Builder().code(i9).message("Response.success()").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i9);
    }

    /* renamed from: k */
    public static <T> C6807e0<T> m22279k(@Nullable T t9) {
        return m22281m(t9, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    /* renamed from: l */
    public static <T> C6807e0<T> m22280l(@Nullable T t9, Headers headers) {
        Objects.requireNonNull(headers, "headers == null");
        return m22281m(t9, new Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(headers).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    /* renamed from: m */
    public static <T> C6807e0<T> m22281m(@Nullable T t9, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new C6807e0<>(response, t9, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    /* renamed from: a */
    public T m22282a() {
        return this.f20445b;
    }

    /* renamed from: b */
    public int m22283b() {
        return this.f20444a.code();
    }

    @Nullable
    /* renamed from: e */
    public ResponseBody m22284e() {
        return this.f20446c;
    }

    /* renamed from: f */
    public Headers m22285f() {
        return this.f20444a.headers();
    }

    /* renamed from: g */
    public boolean m22286g() {
        return this.f20444a.isSuccessful();
    }

    /* renamed from: h */
    public String m22287h() {
        return this.f20444a.message();
    }

    /* renamed from: i */
    public Response m22288i() {
        return this.f20444a;
    }

    public String toString() {
        return this.f20444a.toString();
    }

    public C6807e0(Response response, @Nullable T t9, @Nullable ResponseBody responseBody) {
        this.f20444a = response;
        this.f20445b = t9;
        this.f20446c = responseBody;
    }
}
