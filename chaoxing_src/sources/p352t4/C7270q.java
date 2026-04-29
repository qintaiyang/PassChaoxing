package p352t4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import p352t4.C7258e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7270q {

    /* renamed from: a */
    public final Request f22770a;

    /* renamed from: b */
    public final OkHttpClient f22771b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.q$b */
    public static class b {

        /* renamed from: a */
        public OkHttpClient f22772a;

        /* renamed from: b */
        public Request.Builder f22773b;

        public b(@NonNull OkHttpClient client, @NonNull String url) {
            this.f22772a = client;
            Request.Builder builder = new Request.Builder();
            this.f22773b = builder;
            builder.url(url);
        }

        /* renamed from: c */
        public b m24384c(@NonNull String name, @NonNull String value) {
            this.f22773b.addHeader(name, value);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C7270q m24385d() {
            return new C7270q(this);
        }

        /* renamed from: e */
        public b m24386e(@NonNull CacheControl cacheControl) {
            this.f22773b.cacheControl(cacheControl);
            return this;
        }

        /* renamed from: f */
        public b m24387f(@NonNull OkHttpClient client) {
            this.f22772a = client;
            return this;
        }

        /* renamed from: g */
        public b m24388g() {
            this.f22773b.delete();
            return this;
        }

        /* renamed from: h */
        public b m24389h(@Nullable RequestBody body) {
            this.f22773b.delete(body);
            return this;
        }

        /* renamed from: i */
        public b m24390i() {
            this.f22773b.get();
            return this;
        }

        /* renamed from: j */
        public b m24391j() {
            this.f22773b.head();
            return this;
        }

        /* renamed from: k */
        public b m24392k(@NonNull String name, @NonNull String value) {
            this.f22773b.header(name, value);
            return this;
        }

        /* renamed from: l */
        public b m24393l(@NonNull Headers headers) {
            this.f22773b.headers(headers);
            return this;
        }

        /* renamed from: m */
        public b m24394m(@NonNull String method, @Nullable RequestBody body) {
            this.f22773b.method(method, body);
            return this;
        }

        /* renamed from: p */
        public b m24397p(@NonNull RequestBody body) {
            this.f22773b.patch(body);
            return this;
        }

        /* renamed from: q */
        public b m24398q(@NonNull RequestBody body) {
            this.f22773b.post(body);
            return this;
        }

        /* renamed from: r */
        public b m24399r(@NonNull RequestBody body) {
            this.f22773b.put(body);
            return this;
        }

        /* renamed from: s */
        public b m24400s(@NonNull String name) {
            this.f22773b.removeHeader(name);
            return this;
        }

        /* renamed from: t */
        public b m24401t(@Nullable Object tag) {
            this.f22773b.tag(tag);
            return this;
        }

        @NonNull
        /* renamed from: n */
        public C7257d m24395n() {
            return m24385d().m24380a();
        }

        @NonNull
        /* renamed from: o */
        public C7258e.b m24396o() {
            return m24385d().m24381b();
        }

        public b(@NonNull OkHttpClient client, @NonNull URL url) {
            this.f22772a = client;
            Request.Builder builder = new Request.Builder();
            this.f22773b = builder;
            builder.url(url);
        }

        public b(@NonNull OkHttpClient client, @NonNull HttpUrl url) {
            this.f22772a = client;
            Request.Builder builder = new Request.Builder();
            this.f22773b = builder;
            builder.url(url);
        }
    }

    public C7270q(b builder) {
        this.f22770a = builder.f22773b.build();
        this.f22771b = builder.f22772a;
    }

    @NonNull
    /* renamed from: a */
    public C7257d m24380a() {
        return new C7257d(new C7258e(this));
    }

    @NonNull
    /* renamed from: b */
    public C7258e.b m24381b() {
        return new C7258e.b(this);
    }
}
