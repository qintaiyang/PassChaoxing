package p956t4;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Authenticator;
import okhttp3.Cache;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: t4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40162e {

    /* renamed from: c */
    public static final Comparator<Interceptor> f146416c = new a();

    /* renamed from: a */
    public final OkHttpClient f146417a;

    /* renamed from: b */
    public final C40174q f146418b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.e$a */
    public class a implements Comparator<Interceptor> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Interceptor o12, Interceptor o22) {
            return Integer.compare(o12 instanceof AbstractC40170m ? ((AbstractC40170m) o12).m163277a() : 0, o22 instanceof AbstractC40170m ? ((AbstractC40170m) o22).m163277a() : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.e$b */
    public static final class b {

        /* renamed from: a */
        public C40174q f146419a;

        /* renamed from: b */
        public OkHttpClient.Builder f146420b;

        /* renamed from: A */
        public b m163240A(@NonNull ProxySelector proxySelector) {
            this.f146420b.proxySelector(proxySelector);
            return this;
        }

        /* renamed from: B */
        public b m163241B(long timeout, @NonNull TimeUnit unit) {
            this.f146420b.readTimeout(timeout, unit);
            return this;
        }

        /* renamed from: C */
        public b m163242C(boolean retryOnConnectionFailure) {
            this.f146420b.retryOnConnectionFailure(retryOnConnectionFailure);
            return this;
        }

        /* renamed from: D */
        public b m163243D(@NonNull SocketFactory socketFactory) {
            this.f146420b.socketFactory(socketFactory);
            return this;
        }

        /* renamed from: E */
        public b m163244E(@NonNull SSLSocketFactory sslSocketFactory, @NonNull X509TrustManager trustManager) {
            this.f146420b.sslSocketFactory(sslSocketFactory, trustManager);
            return this;
        }

        /* renamed from: F */
        public b m163245F(long timeout, @NonNull TimeUnit unit) {
            this.f146420b.writeTimeout(timeout, unit);
            return this;
        }

        /* renamed from: c */
        public b m163246c(@NonNull Interceptor interceptor) {
            this.f146420b.addInterceptor(interceptor);
            return this;
        }

        /* renamed from: d */
        public b m163247d(@NonNull Interceptor interceptor) {
            this.f146420b.addNetworkInterceptor(interceptor);
            return this;
        }

        /* renamed from: e */
        public b m163248e(@NonNull Authenticator authenticator) {
            this.f146420b.authenticator(authenticator);
            return this;
        }

        /* renamed from: f */
        public C40162e m163249f() {
            return new C40162e(this, null);
        }

        /* renamed from: g */
        public b m163250g(@Nullable Cache cache) {
            this.f146420b.cache(cache);
            return this;
        }

        /* renamed from: h */
        public b m163251h(@NonNull CertificatePinner certificatePinner) {
            this.f146420b.certificatePinner(certificatePinner);
            return this;
        }

        /* renamed from: i */
        public b m163252i(long timeout, @NonNull TimeUnit unit) {
            this.f146420b.connectTimeout(timeout, unit);
            return this;
        }

        /* renamed from: j */
        public b m163253j(@NonNull ConnectionPool connectionPool) {
            this.f146420b.connectionPool(connectionPool);
            return this;
        }

        /* renamed from: k */
        public b m163254k(@NonNull List<ConnectionSpec> connectionSpecs) {
            this.f146420b.connectionSpecs(connectionSpecs);
            return this;
        }

        /* renamed from: l */
        public b m163255l(@NonNull CookieJar cookieJar) {
            this.f146420b.cookieJar(cookieJar);
            return this;
        }

        /* renamed from: m */
        public b m163256m(@NonNull Dispatcher dispatcher) {
            this.f146420b.dispatcher(dispatcher);
            return this;
        }

        /* renamed from: n */
        public b m163257n(@NonNull Dns dns) {
            this.f146420b.dns(dns);
            return this;
        }

        /* renamed from: o */
        public b m163258o(@NonNull EventListener eventListener) {
            this.f146420b.eventListener(eventListener);
            return this;
        }

        /* renamed from: p */
        public b m163259p(@NonNull EventListener.Factory eventListenerFactory) {
            this.f146420b.eventListenerFactory(eventListenerFactory);
            return this;
        }

        /* renamed from: q */
        public b m163260q(boolean followRedirects) {
            this.f146420b.followRedirects(followRedirects);
            return this;
        }

        /* renamed from: r */
        public b m163261r(boolean followProtocolRedirects) {
            this.f146420b.followSslRedirects(followProtocolRedirects);
            return this;
        }

        /* renamed from: s */
        public b m163262s(@NonNull HostnameVerifier hostnameVerifier) {
            this.f146420b.hostnameVerifier(hostnameVerifier);
            return this;
        }

        /* renamed from: t */
        public List<Interceptor> m163263t() {
            return this.f146420b.interceptors();
        }

        /* renamed from: u */
        public List<Interceptor> m163264u() {
            return this.f146420b.networkInterceptors();
        }

        /* renamed from: w */
        public b m163266w(long interval, @NonNull TimeUnit unit) {
            this.f146420b.pingInterval(interval, unit);
            return this;
        }

        /* renamed from: x */
        public b m163267x(@NonNull List<Protocol> protocols) {
            this.f146420b.protocols(protocols);
            return this;
        }

        /* renamed from: y */
        public b m163268y(@Nullable Proxy proxy) {
            this.f146420b.proxy(proxy);
            return this;
        }

        /* renamed from: z */
        public b m163269z(@NonNull Authenticator proxyAuthenticator) {
            this.f146420b.proxyAuthenticator(proxyAuthenticator);
            return this;
        }

        public b(@NonNull C40174q request) {
            this.f146419a = request;
            this.f146420b = request.f146430b.newBuilder();
        }

        /* renamed from: v */
        public C40161d m163265v() {
            return m163249f().m163236a();
        }
    }

    public /* synthetic */ C40162e(b bVar, a aVar) {
        this(bVar);
    }

    public C40162e(b builder) {
        List<Interceptor> listInterceptors = builder.f146420b.interceptors();
        Comparator<Interceptor> comparator = f146416c;
        Collections.sort(listInterceptors, comparator);
        Collections.sort(builder.f146420b.networkInterceptors(), comparator);
        OkHttpClient.Builder builder2 = builder.f146420b;
        this.f146417a = !C0264s.m968a(builder2) ? builder2.build() : NBSOkHttp3Instrumentation.builderInit(builder2);
        this.f146418b = builder.f146419a;
    }

    /* renamed from: a */
    public C40161d m163236a() {
        return new C40161d(this);
    }

    public C40162e(@NonNull C40174q request) {
        this.f146418b = request;
        this.f146417a = request.f146430b;
    }
}
