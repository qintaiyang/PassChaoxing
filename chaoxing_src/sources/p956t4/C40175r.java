package p956t4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40175r<T> {

    /* renamed from: a */
    public final Response f146433a;

    /* renamed from: b */
    public final T f146434b;

    /* renamed from: c */
    public final Throwable f146435c;

    /* renamed from: c */
    public static <T> C40175r<T> m163302c(@NonNull Response rawResponse, @Nullable Throwable tr2) {
        return new C40175r<>(rawResponse, null, tr2);
    }

    /* renamed from: d */
    public static <T> C40175r<T> m163303d(@Nullable Throwable tr2) {
        return new C40175r<>(null, null, tr2);
    }

    /* renamed from: g */
    public static <T> C40175r<T> m163304g(@NonNull Response rawResponse, @Nullable T body) {
        return new C40175r<>(rawResponse, body, null);
    }

    /* renamed from: a */
    public T m163305a() {
        return this.f146434b;
    }

    /* renamed from: b */
    public int m163306b() {
        Response response = this.f146433a;
        if (response != null) {
            return response.code();
        }
        return 0;
    }

    /* renamed from: e */
    public boolean m163307e() {
        Response response = this.f146433a;
        return response != null && response.isSuccessful();
    }

    @Nullable
    /* renamed from: f */
    public Response m163308f() {
        return this.f146433a;
    }

    @Nullable
    /* renamed from: h */
    public Throwable m163309h() {
        return this.f146435c;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("code=");
        Response response = this.f146433a;
        sb3.append(response != null ? response.code() : 0);
        if (m163307e()) {
            sb2 = new StringBuilder();
            sb2.append(", body=");
            sb2.append(this.f146434b);
        } else {
            sb2 = new StringBuilder();
            sb2.append(", throwable=");
            sb2.append(m163309h() != null ? m163309h().getMessage() : null);
        }
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    public C40175r(Response rawResponse, T body, Throwable tr2) {
        this.f146433a = rawResponse;
        this.f146434b = body;
        this.f146435c = tr2;
    }
}
