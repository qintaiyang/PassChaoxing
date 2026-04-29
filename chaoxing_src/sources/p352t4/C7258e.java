package p352t4;

import androidx.activity.C0069s;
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
public class C7258e {

    /* renamed from: c */
    public static final Comparator<Interceptor> f22757c = new a();

    /* renamed from: a */
    public final OkHttpClient f22758a;

    /* renamed from: b */
    public final C7270q f22759b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.e$a */
    public class a implements Comparator<Interceptor> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Interceptor o12, Interceptor o22) {
            return Integer.compare(o12 instanceof AbstractC7266m ? ((AbstractC7266m) o12).m24377a() : 0, o22 instanceof AbstractC7266m ? ((AbstractC7266m) o22).m24377a() : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t4.e$b */
    public static final class b {

        /* renamed from: a */
        public C7270q f22760a;

        /* renamed from: b */
        public OkHttpClient.Builder f22761b;

        /* renamed from: A */
        public b m24340A(@NonNull ProxySelector proxySelector) {
            this.f22761b.proxySelector(proxySelector);
            return this;
        }

        /* renamed from: B */
        public b m24341B(long timeout, @NonNull TimeUnit unit) {
            this.f22761b.readTimeout(timeout, unit);
            return this;
        }

        /* renamed from: C */
        public b m24342C(boolean retryOnConnectionFailure) {
            this.f22761b.retryOnConnectionFailure(retryOnConnectionFailure);
            return this;
        }

        /* renamed from: D */
        public b m24343D(@NonNull SocketFactory socketFactory) {
            this.f22761b.socketFactory(socketFactory);
            return this;
        }

        /* renamed from: E */
        public b m24344E(@NonNull SSLSocketFactory sslSocketFactory, @NonNull X509TrustManager trustManager) {
            this.f22761b.sslSocketFactory(sslSocketFactory, trustManager);
            return this;
        }

        /* renamed from: F */
        public b m24345F(long timeout, @NonNull TimeUnit unit) {
            this.f22761b.writeTimeout(timeout, unit);
            return this;
        }

        /* renamed from: c */
        public b m24346c(@NonNull Interceptor interceptor) {
            this.f22761b.addInterceptor(interceptor);
            return this;
        }

        /* renamed from: d */
        public b m24347d(@NonNull Interceptor interceptor) {
            this.f22761b.addNetworkInterceptor(interceptor);
            return this;
        }

        /* renamed from: e */
        public b m24348e(@NonNull Authenticator authenticator) {
            this.f22761b.authenticator(authenticator);
            return this;
        }

        /* renamed from: f */
        public C7258e m24349f() {
            return new C7258e(this, null);
        }

        /* renamed from: g */
        public b m24350g(@Nullable Cache cache) {
            this.f22761b.cache(cache);
            return this;
        }

        /* renamed from: h */
        public b m24351h(@NonNull CertificatePinner certificatePinner) {
            this.f22761b.certificatePinner(certificatePinner);
            return this;
        }

        /* renamed from: i */
        public b m24352i(long timeout, @NonNull TimeUnit unit) {
            this.f22761b.connectTimeout(timeout, unit);
            return this;
        }

        /* renamed from: j */
        public b m24353j(@NonNull ConnectionPool connectionPool) {
            this.f22761b.connectionPool(connectionPool);
            return this;
        }

        /* renamed from: k */
        public b m24354k(@NonNull List<ConnectionSpec> connectionSpecs) {
            this.f22761b.connectionSpecs(connectionSpecs);
            return this;
        }

        /* renamed from: l */
        public b m24355l(@NonNull CookieJar cookieJar) {
            this.f22761b.cookieJar(cookieJar);
            return this;
        }

        /* renamed from: m */
        public b m24356m(@NonNull Dispatcher dispatcher) {
            this.f22761b.dispatcher(dispatcher);
            return this;
        }

        /* renamed from: n */
        public b m24357n(@NonNull Dns dns) {
            this.f22761b.dns(dns);
            return this;
        }

        /* renamed from: o */
        public b m24358o(@NonNull EventListener eventListener) {
            this.f22761b.eventListener(eventListener);
            return this;
        }

        /* renamed from: p */
        public b m24359p(@NonNull EventListener.Factory eventListenerFactory) {
            this.f22761b.eventListenerFactory(eventListenerFactory);
            return this;
        }

        /* renamed from: q */
        public b m24360q(boolean followRedirects) {
            this.f22761b.followRedirects(followRedirects);
            return this;
        }

        /* renamed from: r */
        public b m24361r(boolean followProtocolRedirects) {
            this.f22761b.followSslRedirects(followProtocolRedirects);
            return this;
        }

        /* renamed from: s */
        public b m24362s(@NonNull HostnameVerifier hostnameVerifier) {
            this.f22761b.hostnameVerifier(hostnameVerifier);
            return this;
        }

        /* renamed from: t */
        public List<Interceptor> m24363t() {
            return this.f22761b.interceptors();
        }

        /* renamed from: u */
        public List<Interceptor> m24364u() {
            return this.f22761b.networkInterceptors();
        }

        /* renamed from: w */
        public b m24366w(long interval, @NonNull TimeUnit unit) {
            this.f22761b.pingInterval(interval, unit);
            return this;
        }

        /* renamed from: x */
        public b m24367x(@NonNull List<Protocol> protocols) {
            this.f22761b.protocols(protocols);
            return this;
        }

        /* renamed from: y */
        public b m24368y(@Nullable Proxy proxy) {
            this.f22761b.proxy(proxy);
            return this;
        }

        /* renamed from: z */
        public b m24369z(@NonNull Authenticator proxyAuthenticator) {
            this.f22761b.proxyAuthenticator(proxyAuthenticator);
            return this;
        }

        public b(@NonNull C7270q request) {
            this.f22760a = request;
            this.f22761b = request.f22771b.newBuilder();
        }

        /* renamed from: v */
        public C7257d m24365v() {
            return m24349f().m24336a();
        }
    }

    public /* synthetic */ C7258e(b bVar, a aVar) {
        this(bVar);
    }

    public C7258e(b builder) {
        List listInterceptors = builder.f22761b.interceptors();
        Comparator<Interceptor> comparator = f22757c;
        Collections.sort(listInterceptors, comparator);
        Collections.sort(builder.f22761b.networkInterceptors(), comparator);
        OkHttpClient.Builder builder2 = builder.f22761b;
        this.f22758a = !C0069s.m32a(builder2) ? builder2.build() : NBSOkHttp3Instrumentation.builderInit(builder2);
        this.f22759b = builder.f22760a;
    }

    /* renamed from: a */
    public C7257d m24336a() {
        return new C7257d(this);
    }

    public C7258e(@NonNull C7270q request) {
        this.f22759b = request;
        this.f22758a = request.f22771b;
    }
}
