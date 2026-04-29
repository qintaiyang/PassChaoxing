package p678j9;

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
/* renamed from: j9.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35093d {

    /* renamed from: c */
    public static final Comparator<Interceptor> f132610c = new a();

    /* renamed from: a */
    public final OkHttpClient f132611a;

    /* renamed from: b */
    public final C35108s f132612b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.d$a */
    public class a implements Comparator<Interceptor> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Interceptor interceptor, Interceptor interceptor2) {
            return Integer.compare(interceptor instanceof AbstractC35103n ? ((AbstractC35103n) interceptor).m139260a() : 0, interceptor2 instanceof AbstractC35103n ? ((AbstractC35103n) interceptor2).m139260a() : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j9.d$b */
    public static final class b {

        /* renamed from: a */
        public C35108s f132613a;

        /* renamed from: b */
        public OkHttpClient.Builder f132614b;

        /* renamed from: A */
        public b m139184A(@NonNull ProxySelector proxySelector) {
            this.f132614b.proxySelector(proxySelector);
            return this;
        }

        /* renamed from: B */
        public b m139185B(long j11, @NonNull TimeUnit timeUnit) {
            this.f132614b.readTimeout(j11, timeUnit);
            return this;
        }

        /* renamed from: C */
        public b m139186C(boolean z11) {
            this.f132614b.retryOnConnectionFailure(z11);
            return this;
        }

        /* renamed from: D */
        public b m139187D(@NonNull SocketFactory socketFactory) {
            this.f132614b.socketFactory(socketFactory);
            return this;
        }

        /* renamed from: E */
        public b m139188E(@NonNull SSLSocketFactory sSLSocketFactory, @NonNull X509TrustManager x509TrustManager) {
            this.f132614b.sslSocketFactory(sSLSocketFactory, x509TrustManager);
            return this;
        }

        /* renamed from: F */
        public b m139189F(long j11, @NonNull TimeUnit timeUnit) {
            this.f132614b.writeTimeout(j11, timeUnit);
            return this;
        }

        /* renamed from: c */
        public b m139190c(@NonNull Interceptor interceptor) {
            this.f132614b.addInterceptor(interceptor);
            return this;
        }

        /* renamed from: d */
        public b m139191d(@NonNull Interceptor interceptor) {
            this.f132614b.addNetworkInterceptor(interceptor);
            return this;
        }

        /* renamed from: e */
        public b m139192e(@NonNull Authenticator authenticator) {
            this.f132614b.authenticator(authenticator);
            return this;
        }

        /* renamed from: f */
        public C35093d m139193f() {
            return new C35093d(this, null);
        }

        /* renamed from: g */
        public b m139194g(@Nullable Cache cache) {
            this.f132614b.cache(cache);
            return this;
        }

        /* renamed from: h */
        public b m139195h(@NonNull CertificatePinner certificatePinner) {
            this.f132614b.certificatePinner(certificatePinner);
            return this;
        }

        /* renamed from: i */
        public b m139196i(long j11, @NonNull TimeUnit timeUnit) {
            this.f132614b.connectTimeout(j11, timeUnit);
            return this;
        }

        /* renamed from: j */
        public b m139197j(@NonNull ConnectionPool connectionPool) {
            this.f132614b.connectionPool(connectionPool);
            return this;
        }

        /* renamed from: k */
        public b m139198k(@NonNull List<ConnectionSpec> list) {
            this.f132614b.connectionSpecs(list);
            return this;
        }

        /* renamed from: l */
        public b m139199l(@NonNull CookieJar cookieJar) {
            this.f132614b.cookieJar(cookieJar);
            return this;
        }

        /* renamed from: m */
        public b m139200m(@NonNull Dispatcher dispatcher) {
            this.f132614b.dispatcher(dispatcher);
            return this;
        }

        /* renamed from: n */
        public b m139201n(@NonNull Dns dns) {
            this.f132614b.dns(dns);
            return this;
        }

        /* renamed from: o */
        public b m139202o(@NonNull EventListener eventListener) {
            this.f132614b.eventListener(eventListener);
            return this;
        }

        /* renamed from: p */
        public b m139203p(@NonNull EventListener.Factory factory) {
            this.f132614b.eventListenerFactory(factory);
            return this;
        }

        /* renamed from: q */
        public b m139204q(boolean z11) {
            this.f132614b.followRedirects(z11);
            return this;
        }

        /* renamed from: r */
        public b m139205r(boolean z11) {
            this.f132614b.followSslRedirects(z11);
            return this;
        }

        /* renamed from: s */
        public b m139206s(@NonNull HostnameVerifier hostnameVerifier) {
            this.f132614b.hostnameVerifier(hostnameVerifier);
            return this;
        }

        /* renamed from: t */
        public List<Interceptor> m139207t() {
            return this.f132614b.interceptors();
        }

        /* renamed from: u */
        public List<Interceptor> m139208u() {
            return this.f132614b.networkInterceptors();
        }

        /* renamed from: w */
        public b m139210w(long j11, @NonNull TimeUnit timeUnit) {
            this.f132614b.pingInterval(j11, timeUnit);
            return this;
        }

        /* renamed from: x */
        public b m139211x(@NonNull List<Protocol> list) {
            this.f132614b.protocols(list);
            return this;
        }

        /* renamed from: y */
        public b m139212y(@Nullable Proxy proxy) {
            this.f132614b.proxy(proxy);
            return this;
        }

        /* renamed from: z */
        public b m139213z(@NonNull Authenticator authenticator) {
            this.f132614b.proxyAuthenticator(authenticator);
            return this;
        }

        public b(@NonNull C35108s c35108s) {
            this.f132613a = c35108s;
            this.f132614b = c35108s.f132652b.newBuilder();
        }

        /* renamed from: v */
        public C35092c m139209v() {
            return m139193f().m139180a();
        }
    }

    public /* synthetic */ C35093d(b bVar, a aVar) {
        this(bVar);
    }

    public C35093d(b bVar) {
        List<Interceptor> listInterceptors = bVar.f132614b.interceptors();
        Comparator<Interceptor> comparator = f132610c;
        Collections.sort(listInterceptors, comparator);
        Collections.sort(bVar.f132614b.networkInterceptors(), comparator);
        OkHttpClient.Builder builder = bVar.f132614b;
        this.f132611a = !C0264s.m968a(builder) ? builder.build() : NBSOkHttp3Instrumentation.builderInit(builder);
        this.f132612b = bVar.f132613a;
    }

    /* renamed from: a */
    public C35092c m139180a() {
        return new C35092c(this);
    }

    public C35093d(@NonNull C35108s c35108s) {
        this.f132612b = c35108s;
        this.f132611a = c35108s.f132652b;
    }
}
