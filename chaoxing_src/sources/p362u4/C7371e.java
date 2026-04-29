package p362u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6806e;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7371e {

    /* renamed from: a */
    public final C6809f0 f22943a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u4.e$b */
    public static class b {

        /* renamed from: a */
        public C6809f0.b f22944a;

        /* renamed from: b */
        public InterfaceC6806e.a f22945b;

        /* renamed from: c */
        public InterfaceC7370d<?> f22946c;

        /* renamed from: d */
        public InterfaceC6814i.a f22947d;

        /* renamed from: e */
        public final List<InterfaceC6814i.a> f22948e = new ArrayList();

        public b(@NonNull OkHttpClient client) {
            this.f22944a = new C6809f0.b().m22314j(client);
        }

        /* renamed from: f */
        public b m24594f(@NonNull InterfaceC6806e.a factory) {
            this.f22944a.m22305a(factory);
            return this;
        }

        /* renamed from: g */
        public b m24595g(@NonNull InterfaceC6814i.a factory) {
            this.f22948e.add(factory);
            return this;
        }

        /* renamed from: h */
        public b m24596h(@NonNull String baseUrl) {
            this.f22944a.m22307c(baseUrl);
            return this;
        }

        /* renamed from: i */
        public b m24597i(@NonNull URL baseUrl) {
            this.f22944a.m22308d(baseUrl);
            return this;
        }

        /* renamed from: j */
        public b m24598j(@NonNull HttpUrl baseUrl) {
            this.f22944a.m22309e(baseUrl);
            return this;
        }

        @NonNull
        /* renamed from: k */
        public C7371e m24599k() {
            return new C7371e(this);
        }

        /* renamed from: l */
        public b m24600l(@NonNull Call.Factory factory) {
            this.f22944a.m22312h(factory);
            return this;
        }

        /* renamed from: m */
        public b m24601m(@NonNull Executor executor) {
            this.f22944a.m22313i(executor);
            return this;
        }

        /* renamed from: n */
        public b m24602n(@NonNull OkHttpClient client) {
            this.f22944a.m22314j(client);
            return this;
        }

        /* renamed from: p */
        public b m24604p(@NonNull InterfaceC7370d<?> converter) {
            this.f22946c = converter;
            return this;
        }

        /* renamed from: q */
        public b m24605q(boolean validateEagerly) {
            this.f22944a.m22316l(validateEagerly);
            return this;
        }

        @NonNull
        /* renamed from: o */
        public <T> T m24603o(Class<T> cls) {
            return (T) m24599k().f22943a.m22295g(cls);
        }

        public b(@NonNull OkHttpClient client, @Nullable InterfaceC6806e.a callAdapterFactory, @Nullable InterfaceC6814i.a converterFactory) {
            this.f22944a = new C6809f0.b().m22314j(client);
            this.f22945b = callAdapterFactory;
            this.f22947d = converterFactory;
        }
    }

    public C7371e(b builder) {
        if (builder.f22945b != null) {
            builder.f22944a.m22305a(builder.f22945b);
        }
        if (builder.f22946c != null) {
            builder.f22944a.m22306b(C7367a.m24582f(builder.f22946c, null, null));
        }
        Iterator it = builder.f22948e.iterator();
        while (it.hasNext()) {
            builder.f22944a.m22306b((InterfaceC6814i.a) it.next());
        }
        if (builder.f22947d != null) {
            builder.f22944a.m22306b(builder.f22947d);
        }
        this.f22943a = builder.f22944a.m22310f();
    }
}
