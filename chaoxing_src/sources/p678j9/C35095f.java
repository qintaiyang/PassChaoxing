package p678j9;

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
import p678j9.C35108s;
import p711k9.C35289c;
import p711k9.C35291e;
import r80.C39489a;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35095f {

    /* renamed from: a */
    public static final long f132615a = 15000;

    /* renamed from: b */
    public static final long f132616b = 30000;

    /* renamed from: c */
    public static final long f132617c = 30000;

    /* renamed from: d */
    public static volatile b f132618d;

    /* renamed from: e */
    public static final Set<InterfaceC35105p> f132619e = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: j9.f$b */
    public static class b {

        /* renamed from: l */
        public static final Comparator<Interceptor> f132620l = new a();

        /* renamed from: a */
        public final ConnectionPool f132621a;

        /* renamed from: b */
        public final long f132622b;

        /* renamed from: c */
        public final long f132623c;

        /* renamed from: d */
        public final long f132624d;

        /* renamed from: e */
        public final CookieJar f132625e;

        /* renamed from: f */
        public final List<InterfaceC35104o> f132626f;

        /* renamed from: g */
        public final InterfaceC39540i.a f132627g;

        /* renamed from: h */
        public final InterfaceC35102m f132628h;

        /* renamed from: i */
        public final InterfaceC35100k f132629i;

        /* renamed from: j */
        public final EventListener.Factory f132630j;

        /* renamed from: k */
        public final OkHttpClient f132631k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.f$b$a */
        public class a implements Comparator<Interceptor> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Interceptor interceptor, Interceptor interceptor2) {
                return Integer.compare(interceptor instanceof AbstractC35103n ? ((AbstractC35103n) interceptor).m139260a() : 0, interceptor2 instanceof AbstractC35103n ? ((AbstractC35103n) interceptor2).m139260a() : 0);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: j9.f$b$b, reason: collision with other inner class name */
        public static class C42248b {

            /* renamed from: a */
            public ConnectionPool f132632a;

            /* renamed from: b */
            public long f132633b = 15000;

            /* renamed from: c */
            public long f132634c = 30000;

            /* renamed from: d */
            public long f132635d = 30000;

            /* renamed from: e */
            public CookieJar f132636e = new C35106q();

            /* renamed from: f */
            public List<InterfaceC35104o> f132637f = new ArrayList();

            /* renamed from: g */
            public InterfaceC39540i.a f132638g = C39489a.m160291g(new Gson());

            /* renamed from: h */
            public InterfaceC35102m f132639h;

            /* renamed from: i */
            public InterfaceC35100k f132640i;

            /* renamed from: j */
            public EventListener.Factory f132641j;

            /* renamed from: k */
            public C42248b m139245k(@NonNull InterfaceC35104o interfaceC35104o) {
                if (!this.f132637f.contains(interfaceC35104o)) {
                    this.f132637f.add(interfaceC35104o);
                }
                return this;
            }

            /* renamed from: l */
            public C42248b m139246l(long j11) {
                this.f132633b = j11;
                return this;
            }

            /* renamed from: m */
            public C42248b m139247m(@NonNull ConnectionPool connectionPool) {
                this.f132632a = connectionPool;
                return this;
            }

            /* renamed from: n */
            public C42248b m139248n(@NonNull CookieJar cookieJar) {
                this.f132636e = cookieJar;
                return this;
            }

            /* renamed from: o */
            public C42248b m139249o(@NonNull InterfaceC39540i.a aVar) {
                this.f132638g = aVar;
                return this;
            }

            /* renamed from: p */
            public C42248b m139250p(@Nullable EventListener.Factory factory) {
                this.f132641j = factory;
                return this;
            }

            /* renamed from: q */
            public C42248b m139251q(@Nullable InterfaceC35100k interfaceC35100k) {
                this.f132640i = interfaceC35100k;
                return this;
            }

            /* renamed from: r */
            public C42248b m139252r(@Nullable InterfaceC35102m interfaceC35102m) {
                this.f132639h = interfaceC35102m;
                return this;
            }

            /* renamed from: s */
            public C42248b m139253s(long j11) {
                this.f132634c = j11;
                return this;
            }

            /* renamed from: t */
            public C42248b m139254t(long j11) {
                this.f132635d = j11;
                return this;
            }

            /* renamed from: u */
            public void m139255u() {
                boolean z11;
                if (C35095f.f132618d != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                b unused = C35095f.f132618d = new b(this);
                if (z11) {
                    Iterator it = C35095f.f132619e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC35105p) it.next()).mo133704a();
                    }
                }
            }
        }

        public b(C42248b c42248b) {
            this.f132621a = c42248b.f132632a;
            this.f132622b = c42248b.f132633b;
            this.f132623c = c42248b.f132634c;
            this.f132624d = c42248b.f132635d;
            this.f132625e = c42248b.f132636e;
            this.f132626f = new ArrayList(c42248b.f132637f);
            this.f132627g = c42248b.f132638g;
            this.f132628h = c42248b.f132639h;
            this.f132629i = c42248b.f132640i;
            this.f132630j = c42248b.f132641j;
            this.f132631k = m139233a(this);
        }

        /* renamed from: a */
        public final OkHttpClient m139233a(b bVar) {
            HostnameVerifier hostnameVerifierMo132531a;
            Pair<SSLSocketFactory, X509TrustManager> pairMo132532a;
            Object obj;
            Object obj2;
            OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
            ConnectionPool connectionPool = bVar.f132621a;
            if (connectionPool != null) {
                builderNewBuilder.connectionPool(connectionPool);
            }
            long j11 = bVar.f132622b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.connectTimeout(j11, timeUnit);
            builderNewBuilder.readTimeout(bVar.f132623c, timeUnit);
            builderNewBuilder.writeTimeout(bVar.f132624d, timeUnit);
            CookieJar cookieJar = bVar.f132625e;
            if (cookieJar != null) {
                builderNewBuilder.cookieJar(cookieJar);
            }
            Iterator<InterfaceC35104o> it = bVar.f132626f.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addInterceptor(it.next().mo133492a());
            }
            InterfaceC35102m interfaceC35102m = bVar.f132628h;
            if (interfaceC35102m != null && (pairMo132532a = interfaceC35102m.mo132532a()) != null && (obj = pairMo132532a.first) != null && (obj2 = pairMo132532a.second) != null) {
                builderNewBuilder.sslSocketFactory((SSLSocketFactory) obj, (X509TrustManager) obj2);
            }
            InterfaceC35100k interfaceC35100k = bVar.f132629i;
            if (interfaceC35100k != null && (hostnameVerifierMo132531a = interfaceC35100k.mo132531a()) != null) {
                builderNewBuilder.hostnameVerifier(hostnameVerifierMo132531a);
            }
            EventListener.Factory factory = bVar.f132630j;
            if (factory != null) {
                builderNewBuilder.eventListenerFactory(factory);
            }
            List<Interceptor> listInterceptors = builderNewBuilder.interceptors();
            Comparator<Interceptor> comparator = f132620l;
            Collections.sort(listInterceptors, comparator);
            Collections.sort(builderNewBuilder.networkInterceptors(), comparator);
            return NBSOkHttp3Instrumentation.builderInit(builderNewBuilder);
        }
    }

    /* renamed from: d */
    public static void m139222d(@NonNull InterfaceC35105p interfaceC35105p) {
        f132619e.add(interfaceC35105p);
    }

    /* renamed from: e */
    public static C35291e.b m139223e(@NonNull String str) {
        return new C35291e.b(m139227i().f132631k, C35289c.m140446d(), f132618d.f132627g).m140455h(str);
    }

    /* renamed from: f */
    public static C35291e.b m139224f(@NonNull URL url) {
        return new C35291e.b(m139227i().f132631k, C35289c.m140446d(), f132618d.f132627g).m140453f(C35289c.m140446d()).m140456i(url);
    }

    /* renamed from: g */
    public static C35291e.b m139225g(@NonNull HttpUrl httpUrl) {
        return new C35291e.b(m139227i().f132631k, C35289c.m140446d(), f132618d.f132627g).m140453f(C35289c.m140446d()).m140457j(httpUrl);
    }

    /* renamed from: i */
    public static b m139227i() {
        if (f132618d == null) {
            synchronized (C35095f.class) {
                try {
                    if (f132618d == null) {
                        m139228j().m139255u();
                    }
                } finally {
                }
            }
        }
        return f132618d;
    }

    /* renamed from: j */
    public static b.C42248b m139228j() {
        return new b.C42248b();
    }

    /* renamed from: k */
    public static void m139229k(@NonNull InterfaceC35105p interfaceC35105p) {
        f132619e.remove(interfaceC35105p);
    }

    /* renamed from: l */
    public static C35108s.b m139230l(@NonNull String str) {
        return new C35108s.b(m139227i().f132631k, str);
    }

    /* renamed from: m */
    public static C35108s.b m139231m(@NonNull URL url) {
        return new C35108s.b(m139227i().f132631k, url);
    }

    /* renamed from: n */
    public static C35108s.b m139232n(@NonNull HttpUrl httpUrl) {
        return new C35108s.b(m139227i().f132631k, httpUrl);
    }

    /* renamed from: h */
    public static OkHttpClient m139226h() {
        return m139227i().f132631k;
    }
}
