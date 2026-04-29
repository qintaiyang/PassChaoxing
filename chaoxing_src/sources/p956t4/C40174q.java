package p956t4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import p956t4.C40162e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40174q {

    /* renamed from: a */
    public final Request f146429a;

    /* renamed from: b */
    public final OkHttpClient f146430b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.q$b */
    public static class b {

        /* renamed from: a */
        public OkHttpClient f146431a;

        /* renamed from: b */
        public Request.Builder f146432b;

        public b(@NonNull OkHttpClient client, @NonNull String url) {
            this.f146431a = client;
            Request.Builder builder = new Request.Builder();
            this.f146432b = builder;
            builder.url(url);
        }

        /* renamed from: c */
        public b m163284c(@NonNull String name, @NonNull String value) {
            this.f146432b.addHeader(name, value);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C40174q m163285d() {
            return new C40174q(this);
        }

        /* renamed from: e */
        public b m163286e(@NonNull CacheControl cacheControl) {
            this.f146432b.cacheControl(cacheControl);
            return this;
        }

        /* renamed from: f */
        public b m163287f(@NonNull OkHttpClient client) {
            this.f146431a = client;
            return this;
        }

        /* renamed from: g */
        public b m163288g() {
            this.f146432b.delete();
            return this;
        }

        /* renamed from: h */
        public b m163289h(@Nullable RequestBody body) {
            this.f146432b.delete(body);
            return this;
        }

        /* renamed from: i */
        public b m163290i() {
            this.f146432b.get();
            return this;
        }

        /* renamed from: j */
        public b m163291j() {
            this.f146432b.head();
            return this;
        }

        /* renamed from: k */
        public b m163292k(@NonNull String name, @NonNull String value) {
            this.f146432b.header(name, value);
            return this;
        }

        /* renamed from: l */
        public b m163293l(@NonNull Headers headers) {
            this.f146432b.headers(headers);
            return this;
        }

        /* renamed from: m */
        public b m163294m(@NonNull String method, @Nullable RequestBody body) {
            this.f146432b.method(method, body);
            return this;
        }

        /* renamed from: p */
        public b m163297p(@NonNull RequestBody body) {
            this.f146432b.patch(body);
            return this;
        }

        /* renamed from: q */
        public b m163298q(@NonNull RequestBody body) {
            this.f146432b.post(body);
            return this;
        }

        /* renamed from: r */
        public b m163299r(@NonNull RequestBody body) {
            this.f146432b.put(body);
            return this;
        }

        /* renamed from: s */
        public b m163300s(@NonNull String name) {
            this.f146432b.removeHeader(name);
            return this;
        }

        /* renamed from: t */
        public b m163301t(@Nullable Object tag) {
            this.f146432b.tag(tag);
            return this;
        }

        @NonNull
        /* renamed from: n */
        public C40161d m163295n() {
            return m163285d().m163280a();
        }

        @NonNull
        /* renamed from: o */
        public C40162e.b m163296o() {
            return m163285d().m163281b();
        }

        public b(@NonNull OkHttpClient client, @NonNull URL url) {
            this.f146431a = client;
            Request.Builder builder = new Request.Builder();
            this.f146432b = builder;
            builder.url(url);
        }

        public b(@NonNull OkHttpClient client, @NonNull HttpUrl url) {
            this.f146431a = client;
            Request.Builder builder = new Request.Builder();
            this.f146432b = builder;
            builder.url(url);
        }
    }

    public C40174q(b builder) {
        this.f146429a = builder.f146432b.build();
        this.f146430b = builder.f146431a;
    }

    @NonNull
    /* renamed from: a */
    public C40161d m163280a() {
        return new C40161d(new C40162e(this));
    }

    @NonNull
    /* renamed from: b */
    public C40162e.b m163281b() {
        return new C40162e.b(this);
    }
}
