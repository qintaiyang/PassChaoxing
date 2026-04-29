package p352t4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7271r<T> {

    /* renamed from: a */
    public final Response f22774a;

    /* renamed from: b */
    public final T f22775b;

    /* renamed from: c */
    public final Throwable f22776c;

    /* renamed from: c */
    public static <T> C7271r<T> m24402c(@NonNull Response rawResponse, @Nullable Throwable tr) {
        return new C7271r<>(rawResponse, null, tr);
    }

    /* renamed from: d */
    public static <T> C7271r<T> m24403d(@Nullable Throwable tr) {
        return new C7271r<>(null, null, tr);
    }

    /* renamed from: g */
    public static <T> C7271r<T> m24404g(@NonNull Response rawResponse, @Nullable T body) {
        return new C7271r<>(rawResponse, body, null);
    }

    /* renamed from: a */
    public T m24405a() {
        return this.f22775b;
    }

    /* renamed from: b */
    public int m24406b() {
        Response response = this.f22774a;
        if (response != null) {
            return response.code();
        }
        return 0;
    }

    /* renamed from: e */
    public boolean m24407e() {
        Response response = this.f22774a;
        return response != null && response.isSuccessful();
    }

    @Nullable
    /* renamed from: f */
    public Response m24408f() {
        return this.f22774a;
    }

    @Nullable
    /* renamed from: h */
    public Throwable m24409h() {
        return this.f22776c;
    }

    @NonNull
    public String toString() {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("code=");
        Response response = this.f22774a;
        sb2.append(response != null ? response.code() : 0);
        if (m24407e()) {
            sb = new StringBuilder();
            sb.append(", body=");
            sb.append(this.f22775b);
        } else {
            sb = new StringBuilder();
            sb.append(", throwable=");
            sb.append(m24409h() != null ? m24409h().getMessage() : null);
        }
        sb2.append(sb.toString());
        return sb2.toString();
    }

    public C7271r(Response rawResponse, T body, Throwable tr) {
        this.f22774a = rawResponse;
        this.f22775b = body;
        this.f22776c = tr;
    }
}
