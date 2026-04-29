package p956t4;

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
import p956t4.C40174q;
import p977u4.C40437c;
import p977u4.C40439e;
import r80.C39489a;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40159b {

    /* renamed from: a */
    public static final long f146372a = 15000;

    /* renamed from: b */
    public static final long f146373b = 30000;

    /* renamed from: c */
    public static final long f146374c = 30000;

    /* renamed from: d */
    public static volatile b f146375d;

    /* renamed from: e */
    public static final Set<InterfaceC40172o> f146376e = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: t4.b$b */
    public static class b {

        /* renamed from: m */
        public static final Comparator<Interceptor> f146377m = new a();

        /* renamed from: a */
        public final ConnectionPool f146378a;

        /* renamed from: b */
        public final long f146379b;

        /* renamed from: c */
        public final long f146380c;

        /* renamed from: d */
        public final long f146381d;

        /* renamed from: e */
        public final CookieJar f146382e;

        /* renamed from: f */
        public final List<InterfaceC40171n> f146383f;

        /* renamed from: g */
        public final InterfaceC39540i.a f146384g;

        /* renamed from: h */
        public final InterfaceC40169l f146385h;

        /* renamed from: i */
        public final InterfaceC40167j f146386i;

        /* renamed from: j */
        public final EventListener.Factory f146387j;

        /* renamed from: k */
        public final Interceptor f146388k;

        /* renamed from: l */
        public final OkHttpClient f146389l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.b$b$a */
        public class a implements Comparator<Interceptor> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Interceptor o12, Interceptor o22) {
                return Integer.compare(o12 instanceof AbstractC40170m ? ((AbstractC40170m) o12).m163277a() : 0, o22 instanceof AbstractC40170m ? ((AbstractC40170m) o22).m163277a() : 0);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: t4.b$b$b, reason: collision with other inner class name */
        public static class C42317b {

            /* renamed from: a */
            public ConnectionPool f146390a;

            /* renamed from: b */
            public long f146391b = 15000;

            /* renamed from: c */
            public long f146392c = 30000;

            /* renamed from: d */
            public long f146393d = 30000;

            /* renamed from: e */
            public CookieJar f146394e = new C40173p();

            /* renamed from: f */
            public List<InterfaceC40171n> f146395f = new ArrayList();

            /* renamed from: g */
            public InterfaceC39540i.a f146396g = C39489a.m160291g(new Gson());

            /* renamed from: h */
            public InterfaceC40169l f146397h;

            /* renamed from: i */
            public InterfaceC40167j f146398i;

            /* renamed from: j */
            public EventListener.Factory f146399j;

            /* renamed from: k */
            public Interceptor f146400k;

            /* renamed from: l */
            public C42317b m163196l(@NonNull InterfaceC40171n factory) {
                if (!this.f146395f.contains(factory)) {
                    this.f146395f.add(factory);
                }
                return this;
            }

            /* renamed from: m */
            public C42317b m163197m(long connectTimeout) {
                this.f146391b = connectTimeout;
                return this;
            }

            /* renamed from: n */
            public C42317b m163198n(@NonNull ConnectionPool connectionPool) {
                this.f146390a = connectionPool;
                return this;
            }

            /* renamed from: o */
            public C42317b m163199o(@NonNull CookieJar cookieJar) {
                this.f146394e = cookieJar;
                return this;
            }

            /* renamed from: p */
            public C42317b m163200p(@Nullable Interceptor cxSignInterceptor) {
                this.f146400k = cxSignInterceptor;
                return this;
            }

            /* renamed from: q */
            public C42317b m163201q(@NonNull InterfaceC39540i.a factory) {
                this.f146396g = factory;
                return this;
            }

            /* renamed from: r */
            public C42317b m163202r(@Nullable EventListener.Factory eventListenerFactory) {
                this.f146399j = eventListenerFactory;
                return this;
            }

            /* renamed from: s */
            public C42317b m163203s(@Nullable InterfaceC40167j hostnameVerifierFactory) {
                this.f146398i = hostnameVerifierFactory;
                return this;
            }

            /* renamed from: t */
            public C42317b m163204t(@Nullable InterfaceC40169l httpSSLSocketFactory) {
                this.f146397h = httpSSLSocketFactory;
                return this;
            }

            /* renamed from: u */
            public C42317b m163205u(long readTimeout) {
                this.f146392c = readTimeout;
                return this;
            }

            /* renamed from: v */
            public C42317b m163206v(long writeTimeout) {
                this.f146393d = writeTimeout;
                return this;
            }

            /* renamed from: w */
            public void m163207w() {
                boolean z11;
                if (C40159b.f146375d != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                b unused = C40159b.f146375d = new b(this);
                if (z11) {
                    Iterator it = C40159b.f146376e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC40172o) it.next()).m163279a();
                    }
                }
            }
        }

        public b(C42317b builder) {
            this.f146378a = builder.f146390a;
            this.f146379b = builder.f146391b;
            this.f146380c = builder.f146392c;
            this.f146381d = builder.f146393d;
            this.f146382e = builder.f146394e;
            this.f146383f = new ArrayList(builder.f146395f);
            this.f146384g = builder.f146396g;
            this.f146385h = builder.f146397h;
            this.f146386i = builder.f146398i;
            this.f146387j = builder.f146399j;
            this.f146388k = builder.f146400k;
            this.f146389l = m163183a(this);
        }

        /* renamed from: a */
        public final OkHttpClient m163183a(b config) {
            HostnameVerifier hostnameVerifierMo163167a;
            Pair<SSLSocketFactory, X509TrustManager> pairMo163208a;
            Object obj;
            Object obj2;
            OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
            ConnectionPool connectionPool = config.f146378a;
            if (connectionPool != null) {
                builderNewBuilder.connectionPool(connectionPool);
            }
            long j11 = config.f146379b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.connectTimeout(j11, timeUnit);
            builderNewBuilder.readTimeout(config.f146380c, timeUnit);
            builderNewBuilder.writeTimeout(config.f146381d, timeUnit);
            CookieJar cookieJar = config.f146382e;
            if (cookieJar != null) {
                builderNewBuilder.cookieJar(cookieJar);
            }
            Iterator<InterfaceC40171n> it = config.f146383f.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addInterceptor(it.next().mo163276a());
            }
            InterfaceC40169l interfaceC40169l = config.f146385h;
            if (interfaceC40169l != null && (pairMo163208a = interfaceC40169l.mo163208a()) != null && (obj = pairMo163208a.first) != null && (obj2 = pairMo163208a.second) != null) {
                builderNewBuilder.sslSocketFactory((SSLSocketFactory) obj, (X509TrustManager) obj2);
            }
            InterfaceC40167j interfaceC40167j = config.f146386i;
            if (interfaceC40167j != null && (hostnameVerifierMo163167a = interfaceC40167j.mo163167a()) != null) {
                builderNewBuilder.hostnameVerifier(hostnameVerifierMo163167a);
            }
            EventListener.Factory factory = config.f146387j;
            if (factory != null) {
                builderNewBuilder.eventListenerFactory(factory);
            }
            List<Interceptor> listInterceptors = builderNewBuilder.interceptors();
            Comparator<Interceptor> comparator = f146377m;
            Collections.sort(listInterceptors, comparator);
            Collections.sort(builderNewBuilder.networkInterceptors(), comparator);
            return NBSOkHttp3Instrumentation.builderInit(builderNewBuilder);
        }
    }

    /* renamed from: d */
    public static void m163171d(@NonNull InterfaceC40172o listener) {
        f146376e.add(listener);
    }

    /* renamed from: e */
    public static C40439e.b m163172e(@NonNull String baseUrl) {
        return new C40439e.b(m163176i().f146389l, C40437c.m164353d(), f146375d.f146384g).m164362h(baseUrl);
    }

    /* renamed from: f */
    public static C40439e.b m163173f(@NonNull URL baseUrl) {
        return new C40439e.b(m163176i().f146389l, C40437c.m164353d(), f146375d.f146384g).m164360f(C40437c.m164353d()).m164363i(baseUrl);
    }

    /* renamed from: g */
    public static C40439e.b m163174g(@NonNull HttpUrl baseUrl) {
        return new C40439e.b(m163176i().f146389l, C40437c.m164353d(), f146375d.f146384g).m164360f(C40437c.m164353d()).m164364j(baseUrl);
    }

    /* renamed from: i */
    public static b m163176i() {
        if (f146375d == null) {
            synchronized (C40159b.class) {
                try {
                    if (f146375d == null) {
                        m163178k().m163207w();
                    }
                } finally {
                }
            }
        }
        return f146375d;
    }

    /* renamed from: k */
    public static b.C42317b m163178k() {
        return new b.C42317b();
    }

    /* renamed from: l */
    public static void m163179l(@NonNull InterfaceC40172o listener) {
        f146376e.remove(listener);
    }

    /* renamed from: m */
    public static C40174q.b m163180m(@NonNull String url) {
        return new C40174q.b(m163176i().f146389l, url);
    }

    /* renamed from: n */
    public static C40174q.b m163181n(@NonNull URL url) {
        return new C40174q.b(m163176i().f146389l, url);
    }

    /* renamed from: o */
    public static C40174q.b m163182o(@NonNull HttpUrl url) {
        return new C40174q.b(m163176i().f146389l, url);
    }

    /* renamed from: h */
    public static OkHttpClient m163175h() {
        return m163176i().f146389l;
    }

    /* renamed from: j */
    public static Interceptor m163177j() {
        return m163176i().f146388k;
    }
}
