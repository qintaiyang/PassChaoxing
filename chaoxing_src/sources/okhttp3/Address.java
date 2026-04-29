package okhttp3;

import com.taobao.accs.utl.BaseMonitor;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Address {

    @Nullable
    private final CertificatePinner certificatePinner;

    @NotNull
    private final List<ConnectionSpec> connectionSpecs;

    @NotNull
    private final Dns dns;

    @Nullable
    private final HostnameVerifier hostnameVerifier;

    @NotNull
    private final List<Protocol> protocols;

    @Nullable
    private final Proxy proxy;

    @NotNull
    private final Authenticator proxyAuthenticator;

    @NotNull
    private final ProxySelector proxySelector;

    @NotNull
    private final SocketFactory socketFactory;

    @Nullable
    private final SSLSocketFactory sslSocketFactory;

    @NotNull
    private final HttpUrl url;

    public Address(@NotNull String uriHost, int i11, @NotNull Dns dns, @NotNull SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner certificatePinner, @NotNull Authenticator proxyAuthenticator, @Nullable Proxy proxy, @NotNull List<? extends Protocol> protocols, @NotNull List<ConnectionSpec> connectionSpecs, @NotNull ProxySelector proxySelector) {
        C35645f0.m144276p(uriHost, "uriHost");
        C35645f0.m144276p(dns, "dns");
        C35645f0.m144276p(socketFactory, "socketFactory");
        C35645f0.m144276p(proxyAuthenticator, "proxyAuthenticator");
        C35645f0.m144276p(protocols, "protocols");
        C35645f0.m144276p(connectionSpecs, "connectionSpecs");
        C35645f0.m144276p(proxySelector, "proxySelector");
        this.dns = dns;
        this.socketFactory = socketFactory;
        this.sslSocketFactory = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier;
        this.certificatePinner = certificatePinner;
        this.proxyAuthenticator = proxyAuthenticator;
        this.proxy = proxy;
        this.proxySelector = proxySelector;
        this.url = new HttpUrl.Builder().scheme(sSLSocketFactory != null ? "https" : "http").host(uriHost).port(i11).build();
        this.protocols = Util.toImmutableList(protocols);
        this.connectionSpecs = Util.toImmutableList(connectionSpecs);
    }

    @InterfaceC38925j(name = "-deprecated_certificatePinner")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "certificatePinner", imports = {}))
    @Nullable
    /* renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m170524deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @InterfaceC38925j(name = "-deprecated_connectionSpecs")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "connectionSpecs", imports = {}))
    @NotNull
    /* renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m170525deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @InterfaceC38925j(name = "-deprecated_dns")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = BaseMonitor.COUNT_POINT_DNS, imports = {}))
    @NotNull
    /* renamed from: -deprecated_dns, reason: not valid java name */
    public final Dns m170526deprecated_dns() {
        return this.dns;
    }

    @InterfaceC38925j(name = "-deprecated_hostnameVerifier")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "hostnameVerifier", imports = {}))
    @Nullable
    /* renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m170527deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @InterfaceC38925j(name = "-deprecated_protocols")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "protocols", imports = {}))
    @NotNull
    /* renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m170528deprecated_protocols() {
        return this.protocols;
    }

    @InterfaceC38925j(name = "-deprecated_proxy")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "proxy", imports = {}))
    @Nullable
    /* renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m170529deprecated_proxy() {
        return this.proxy;
    }

    @InterfaceC38925j(name = "-deprecated_proxyAuthenticator")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "proxyAuthenticator", imports = {}))
    @NotNull
    /* renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final Authenticator m170530deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @InterfaceC38925j(name = "-deprecated_proxySelector")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "proxySelector", imports = {}))
    @NotNull
    /* renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m170531deprecated_proxySelector() {
        return this.proxySelector;
    }

    @InterfaceC38925j(name = "-deprecated_socketFactory")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "socketFactory", imports = {}))
    @NotNull
    /* renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m170532deprecated_socketFactory() {
        return this.socketFactory;
    }

    @InterfaceC38925j(name = "-deprecated_sslSocketFactory")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "sslSocketFactory", imports = {}))
    @Nullable
    /* renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m170533deprecated_sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @InterfaceC38925j(name = "-deprecated_url")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "url", imports = {}))
    @NotNull
    /* renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m170534deprecated_url() {
        return this.url;
    }

    @InterfaceC38925j(name = "certificatePinner")
    @Nullable
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @InterfaceC38925j(name = "connectionSpecs")
    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @InterfaceC38925j(name = BaseMonitor.COUNT_POINT_DNS)
    @NotNull
    public final Dns dns() {
        return this.dns;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return C35645f0.m144267g(this.url, address.url) && equalsNonHost$okhttp(address);
    }

    public final boolean equalsNonHost$okhttp(@NotNull Address that) {
        C35645f0.m144276p(that, "that");
        return C35645f0.m144267g(this.dns, that.dns) && C35645f0.m144267g(this.proxyAuthenticator, that.proxyAuthenticator) && C35645f0.m144267g(this.protocols, that.protocols) && C35645f0.m144267g(this.connectionSpecs, that.connectionSpecs) && C35645f0.m144267g(this.proxySelector, that.proxySelector) && C35645f0.m144267g(this.proxy, that.proxy) && C35645f0.m144267g(this.sslSocketFactory, that.sslSocketFactory) && C35645f0.m144267g(this.hostnameVerifier, that.hostnameVerifier) && C35645f0.m144267g(this.certificatePinner, that.certificatePinner) && this.url.port() == that.url.port();
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.url.hashCode()) * 31) + this.dns.hashCode()) * 31) + this.proxyAuthenticator.hashCode()) * 31) + this.protocols.hashCode()) * 31) + this.connectionSpecs.hashCode()) * 31) + this.proxySelector.hashCode()) * 31) + Objects.hashCode(this.proxy)) * 31) + Objects.hashCode(this.sslSocketFactory)) * 31) + Objects.hashCode(this.hostnameVerifier)) * 31) + Objects.hashCode(this.certificatePinner);
    }

    @InterfaceC38925j(name = "hostnameVerifier")
    @Nullable
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @InterfaceC38925j(name = "protocols")
    @NotNull
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @InterfaceC38925j(name = "proxy")
    @Nullable
    public final Proxy proxy() {
        return this.proxy;
    }

    @InterfaceC38925j(name = "proxyAuthenticator")
    @NotNull
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @InterfaceC38925j(name = "proxySelector")
    @NotNull
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    @InterfaceC38925j(name = "socketFactory")
    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @InterfaceC38925j(name = "sslSocketFactory")
    @Nullable
    public final SSLSocketFactory sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Address{");
        sb3.append(this.url.host());
        sb3.append(':');
        sb3.append(this.url.port());
        sb3.append(", ");
        if (this.proxy != null) {
            sb2 = new StringBuilder();
            sb2.append("proxy=");
            obj = this.proxy;
        } else {
            sb2 = new StringBuilder();
            sb2.append("proxySelector=");
            obj = this.proxySelector;
        }
        sb2.append(obj);
        sb3.append(sb2.toString());
        sb3.append('}');
        return sb3.toString();
    }

    @InterfaceC38925j(name = "url")
    @NotNull
    public final HttpUrl url() {
        return this.url;
    }
}
