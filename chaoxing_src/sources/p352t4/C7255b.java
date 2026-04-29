package p352t4;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.ConnectionPool;
import okhttp3.CookieJar;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import p352t4.C7270q;
import p362u4.C7369c;
import p362u4.C7371e;
import r80.C6782a;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7255b {

    /* renamed from: a */
    public static final long f22713a = 15000;

    /* renamed from: b */
    public static final long f22714b = 30000;

    /* renamed from: c */
    public static final long f22715c = 30000;

    /* renamed from: d */
    public static volatile b f22716d;

    /* renamed from: e */
    public static final Set<InterfaceC7268o> f22717e = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: t4.b$b */
    public static class b {

        /* renamed from: m */
        public static final Comparator<Interceptor> f22718m = new a();

        /* renamed from: a */
        public final ConnectionPool f22719a;

        /* renamed from: b */
        public final long f22720b;

        /* renamed from: c */
        public final long f22721c;

        /* renamed from: d */
        public final long f22722d;

        /* renamed from: e */
        public final CookieJar f22723e;

        /* renamed from: f */
        public final List<InterfaceC7267n> f22724f;

        /* renamed from: g */
        public final InterfaceC6814i.a f22725g;

        /* renamed from: h */
        public final InterfaceC7265l f22726h;

        /* renamed from: i */
        public final InterfaceC7263j f22727i;

        /* renamed from: j */
        public final EventListener.Factory f22728j;

        /* renamed from: k */
        public final Interceptor f22729k;

        /* renamed from: l */
        public final OkHttpClient f22730l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.b$b$a */
        public class a implements Comparator<Interceptor> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Interceptor o12, Interceptor o22) {
                return Integer.compare(o12 instanceof AbstractC7266m ? ((AbstractC7266m) o12).m24377a() : 0, o22 instanceof AbstractC7266m ? ((AbstractC7266m) o22).m24377a() : 0);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.b$b$b, reason: collision with other inner class name */
        public static class C8029b {

            /* renamed from: a */
            public ConnectionPool f22731a;

            /* renamed from: b */
            public long f22732b = C7255b.f22713a;

            /* renamed from: c */
            public long f22733c = 30000;

            /* renamed from: d */
            public long f22734d = 30000;

            /* renamed from: e */
            public CookieJar f22735e = new C7269p();

            /* renamed from: f */
            public List<InterfaceC7267n> f22736f = new ArrayList();

            /* renamed from: g */
            public InterfaceC6814i.a f22737g = C6782a.m22210g(new Gson());

            /* renamed from: h */
            public InterfaceC7265l f22738h;

            /* renamed from: i */
            public InterfaceC7263j f22739i;

            /* renamed from: j */
            public EventListener.Factory f22740j;

            /* renamed from: k */
            public Interceptor f22741k;

            /* renamed from: l */
            public C8029b m24296l(@NonNull InterfaceC7267n factory) {
                if (!this.f22736f.contains(factory)) {
                    this.f22736f.add(factory);
                }
                return this;
            }

            /* renamed from: m */
            public C8029b m24297m(long connectTimeout) {
                this.f22732b = connectTimeout;
                return this;
            }

            /* renamed from: n */
            public C8029b m24298n(@NonNull ConnectionPool connectionPool) {
                this.f22731a = connectionPool;
                return this;
            }

            /* renamed from: o */
            public C8029b m24299o(@NonNull CookieJar cookieJar) {
                this.f22735e = cookieJar;
                return this;
            }

            /* renamed from: p */
            public C8029b m24300p(@Nullable Interceptor cxSignInterceptor) {
                this.f22741k = cxSignInterceptor;
                return this;
            }

            /* renamed from: q */
            public C8029b m24301q(@NonNull InterfaceC6814i.a factory) {
                this.f22737g = factory;
                return this;
            }

            /* renamed from: r */
            public C8029b m24302r(@Nullable EventListener.Factory eventListenerFactory) {
                this.f22740j = eventListenerFactory;
                return this;
            }

            /* renamed from: s */
            public C8029b m24303s(@Nullable InterfaceC7263j hostnameVerifierFactory) {
                this.f22739i = hostnameVerifierFactory;
                return this;
            }

            /* renamed from: t */
            public C8029b m24304t(@Nullable InterfaceC7265l httpSSLSocketFactory) {
                this.f22738h = httpSSLSocketFactory;
                return this;
            }

            /* renamed from: u */
            public C8029b m24305u(long readTimeout) {
                this.f22733c = readTimeout;
                return this;
            }

            /* renamed from: v */
            public C8029b m24306v(long writeTimeout) {
                this.f22734d = writeTimeout;
                return this;
            }

            /* renamed from: w */
            public void m24307w() {
                boolean z9;
                if (C7255b.f22716d != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                b unused = C7255b.f22716d = new b(this);
                if (z9) {
                    Iterator it = C7255b.f22717e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC7268o) it.next()).m24379a();
                    }
                }
            }
        }

        public b(C8029b builder) {
            this.f22719a = builder.f22731a;
            this.f22720b = builder.f22732b;
            this.f22721c = builder.f22733c;
            this.f22722d = builder.f22734d;
            this.f22723e = builder.f22735e;
            this.f22724f = new ArrayList(builder.f22736f);
            this.f22725g = builder.f22737g;
            this.f22726h = builder.f22738h;
            this.f22727i = builder.f22739i;
            this.f22728j = builder.f22740j;
            this.f22729k = builder.f22741k;
            this.f22730l = m24283a(this);
        }

        /* renamed from: a */
        public final OkHttpClient m24283a(b config) {
            HostnameVerifier hostnameVerifierMo24267a;
            Pair<SSLSocketFactory, X509TrustManager> pairMo24308a;
            Object obj;
            Object obj2;
            OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
            ConnectionPool connectionPool = config.f22719a;
            if (connectionPool != null) {
                builderNewBuilder.connectionPool(connectionPool);
            }
            long j9 = config.f22720b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.connectTimeout(j9, timeUnit);
            builderNewBuilder.readTimeout(config.f22721c, timeUnit);
            builderNewBuilder.writeTimeout(config.f22722d, timeUnit);
            CookieJar cookieJar = config.f22723e;
            if (cookieJar != null) {
                builderNewBuilder.cookieJar(cookieJar);
            }
            Iterator<InterfaceC7267n> it = config.f22724f.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addInterceptor(it.next().mo24376a());
            }
            InterfaceC7265l interfaceC7265l = config.f22726h;
            if (interfaceC7265l != null && (pairMo24308a = interfaceC7265l.mo24308a()) != null && (obj = pairMo24308a.first) != null && (obj2 = pairMo24308a.second) != null) {
                builderNewBuilder.sslSocketFactory((SSLSocketFactory) obj, (X509TrustManager) obj2);
            }
            InterfaceC7263j interfaceC7263j = config.f22727i;
            if (interfaceC7263j != null && (hostnameVerifierMo24267a = interfaceC7263j.mo24267a()) != null) {
                builderNewBuilder.hostnameVerifier(hostnameVerifierMo24267a);
            }
            EventListener.Factory factory = config.f22728j;
            if (factory != null) {
                builderNewBuilder.eventListenerFactory(factory);
            }
            List listInterceptors = builderNewBuilder.interceptors();
            Comparator<Interceptor> comparator = f22718m;
            Collections.sort(listInterceptors, comparator);
            Collections.sort(builderNewBuilder.networkInterceptors(), comparator);
            return NBSOkHttp3Instrumentation.builderInit(builderNewBuilder);
        }
    }

    /* renamed from: d */
    public static void m24271d(@NonNull InterfaceC7268o listener) {
        f22717e.add(listener);
    }

    /* renamed from: e */
    public static C7371e.b m24272e(@NonNull String baseUrl) {
        return new C7371e.b(m24276i().f22730l, C7369c.m24587d(), f22716d.f22725g).m24596h(baseUrl);
    }

    /* renamed from: f */
    public static C7371e.b m24273f(@NonNull URL baseUrl) {
        return new C7371e.b(m24276i().f22730l, C7369c.m24587d(), f22716d.f22725g).m24594f(C7369c.m24587d()).m24597i(baseUrl);
    }

    /* renamed from: g */
    public static C7371e.b m24274g(@NonNull HttpUrl baseUrl) {
        return new C7371e.b(m24276i().f22730l, C7369c.m24587d(), f22716d.f22725g).m24594f(C7369c.m24587d()).m24598j(baseUrl);
    }

    /* renamed from: i */
    public static b m24276i() {
        if (f22716d == null) {
            synchronized (C7255b.class) {
                try {
                    if (f22716d == null) {
                        m24278k().m24307w();
                    }
                } finally {
                }
            }
        }
        return f22716d;
    }

    /* renamed from: k */
    public static b.C8029b m24278k() {
        return new b.C8029b();
    }

    /* renamed from: l */
    public static void m24279l(@NonNull InterfaceC7268o listener) {
        f22717e.remove(listener);
    }

    /* renamed from: m */
    public static C7270q.b m24280m(@NonNull String url) {
        return new C7270q.b(m24276i().f22730l, url);
    }

    /* renamed from: n */
    public static C7270q.b m24281n(@NonNull URL url) {
        return new C7270q.b(m24276i().f22730l, url);
    }

    /* renamed from: o */
    public static C7270q.b m24282o(@NonNull HttpUrl url) {
        return new C7270q.b(m24276i().f22730l, url);
    }

    /* renamed from: h */
    public static OkHttpClient m24275h() {
        return m24276i().f22730l;
    }

    /* renamed from: j */
    public static Interceptor m24277j() {
        return m24276i().f22729k;
    }
}
