package p678j9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import p678j9.C35093d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35108s {

    /* renamed from: a */
    public final Request f132651a;

    /* renamed from: b */
    public final OkHttpClient f132652b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.s$b */
    public static class b {

        /* renamed from: a */
        public OkHttpClient f132653a;

        /* renamed from: b */
        public Request.Builder f132654b;

        public b(@NonNull OkHttpClient okHttpClient, @NonNull String str) {
            this.f132653a = okHttpClient;
            Request.Builder builder = new Request.Builder();
            this.f132654b = builder;
            builder.url(str);
        }

        /* renamed from: c */
        public b m139266c(@NonNull String str, @NonNull String str2) {
            this.f132654b.addHeader(str, str2);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C35108s m139267d() {
            return new C35108s(this);
        }

        /* renamed from: e */
        public b m139268e(@NonNull CacheControl cacheControl) {
            this.f132654b.cacheControl(cacheControl);
            return this;
        }

        /* renamed from: f */
        public b m139269f(@NonNull OkHttpClient okHttpClient) {
            this.f132653a = okHttpClient;
            return this;
        }

        /* renamed from: g */
        public b m139270g() {
            this.f132654b.delete();
            return this;
        }

        /* renamed from: h */
        public b m139271h(@Nullable RequestBody requestBody) {
            this.f132654b.delete(requestBody);
            return this;
        }

        /* renamed from: i */
        public b m139272i() {
            this.f132654b.get();
            return this;
        }

        /* renamed from: j */
        public b m139273j() {
            this.f132654b.head();
            return this;
        }

        /* renamed from: k */
        public b m139274k(@NonNull String str, @NonNull String str2) {
            this.f132654b.header(str, str2);
            return this;
        }

        /* renamed from: l */
        public b m139275l(@NonNull Headers headers) {
            this.f132654b.headers(headers);
            return this;
        }

        /* renamed from: m */
        public b m139276m(@NonNull String str, @Nullable RequestBody requestBody) {
            this.f132654b.method(str, requestBody);
            return this;
        }

        /* renamed from: p */
        public b m139279p(@NonNull RequestBody requestBody) {
            this.f132654b.patch(requestBody);
            return this;
        }

        /* renamed from: q */
        public b m139280q(@NonNull RequestBody requestBody) {
            this.f132654b.post(requestBody);
            return this;
        }

        /* renamed from: r */
        public b m139281r(@NonNull RequestBody requestBody) {
            this.f132654b.put(requestBody);
            return this;
        }

        /* renamed from: s */
        public b m139282s(@NonNull String str) {
            this.f132654b.removeHeader(str);
            return this;
        }

        /* renamed from: t */
        public b m139283t(@Nullable Object obj) {
            this.f132654b.tag(obj);
            return this;
        }

        @NonNull
        /* renamed from: n */
        public C35092c m139277n() {
            return m139267d().m139262a();
        }

        @NonNull
        /* renamed from: o */
        public C35093d.b m139278o() {
            return m139267d().m139263b();
        }

        public b(@NonNull OkHttpClient okHttpClient, @NonNull URL url) {
            this.f132653a = okHttpClient;
            Request.Builder builder = new Request.Builder();
            this.f132654b = builder;
            builder.url(url);
        }

        public b(@NonNull OkHttpClient okHttpClient, @NonNull HttpUrl httpUrl) {
            this.f132653a = okHttpClient;
            Request.Builder builder = new Request.Builder();
            this.f132654b = builder;
            builder.url(httpUrl);
        }
    }

    public C35108s(b bVar) {
        this.f132651a = bVar.f132654b.build();
        this.f132652b = bVar.f132653a;
    }

    @NonNull
    /* renamed from: a */
    public C35092c m139262a() {
        return new C35092c(new C35093d(this));
    }

    @NonNull
    /* renamed from: b */
    public C35093d.b m139263b() {
        return new C35093d.b(this);
    }
}
