package p678j9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35109t<T> implements AutoCloseable {

    /* renamed from: a */
    public final Response f132655a;

    /* renamed from: b */
    public final int f132656b;

    /* renamed from: c */
    public final T f132657c;

    /* renamed from: d */
    public final Throwable f132658d;

    /* renamed from: i */
    public static <T> C35109t<T> m139284i(@Nullable Response response, @Nullable Throwable th2) {
        return new C35109t<>(response, response != null ? response.code() : 0, null, th2);
    }

    /* renamed from: p */
    public static <T> C35109t<T> m139285p(Response response, @Nullable T t11) {
        return new C35109t<>(response, response != null ? response.code() : 200, t11, null);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        Response response = this.f132655a;
        if (response != null) {
            response.close();
        }
    }

    /* renamed from: g */
    public T m139286g() {
        return this.f132657c;
    }

    /* renamed from: h */
    public int m139287h() {
        return this.f132656b;
    }

    public boolean isSuccessful() {
        int i11 = this.f132656b;
        return i11 >= 200 && i11 <= 299;
    }

    /* renamed from: j */
    public Response m139288j() {
        return this.f132655a;
    }

    @Nullable
    /* renamed from: q */
    public Throwable m139289q() {
        return this.f132658d;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("code=");
        sb3.append(this.f132656b);
        if (isSuccessful()) {
            sb2 = new StringBuilder();
            sb2.append(", body=");
            sb2.append(this.f132657c);
        } else {
            sb2 = new StringBuilder();
            sb2.append(", throwable=");
            Throwable th2 = this.f132658d;
            sb2.append(th2 != null ? th2.getMessage() : null);
        }
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    public C35109t(Response response, int i11, T t11, Throwable th2) {
        this.f132655a = response;
        this.f132656b = i11;
        this.f132657c = t11;
        this.f132658d = th2;
    }
}
