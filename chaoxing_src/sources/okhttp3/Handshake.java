package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.C35485h0;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35477f0;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;
import uz.C40592d;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1549#2:201\n1620#2,3:202\n1549#2:205\n1620#2,3:206\n*S KotlinDebug\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n*L\n129#1:201\n129#1:202,3\n134#1:205\n134#1:206,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Handshake {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final CipherSuite cipherSuite;

    @NotNull
    private final List<Certificate> localCertificates;

    @NotNull
    private final InterfaceC35477f0 peerCertificates$delegate;

    @NotNull
    private final TlsVersion tlsVersion;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @NotNull
        public final Handshake get(@NotNull SSLSession sSLSession) throws IOException {
            final List<Certificate> listM142535J;
            C35645f0.m144276p(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (C35645f0.m144267g(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : C35645f0.m144267g(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            CipherSuite cipherSuiteForJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (C35645f0.m144267g(C41767e.f151484g, protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionForJavaName = TlsVersion.Companion.forJavaName(protocol);
            try {
                listM142535J = toImmutableList(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listM142535J = C35381h0.m142535J();
            }
            return new Handshake(tlsVersionForJavaName, cipherSuiteForJavaName, toImmutableList(sSLSession.getLocalCertificates()), new InterfaceC39199a<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$handshake$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends Certificate> invoke() {
                    return listM142535J;
                }
            });
        }

        private Companion() {
        }

        private final List<Certificate> toImmutableList(Certificate[] certificateArr) {
            return certificateArr != null ? Util.immutableListOf(Arrays.copyOf(certificateArr, certificateArr.length)) : C35381h0.m142535J();
        }

        @InterfaceC38925j(name = "-deprecated_get")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @InterfaceC36765z0(expression = "sslSession.handshake()", imports = {}))
        @NotNull
        /* renamed from: -deprecated_get, reason: not valid java name */
        public final Handshake m170571deprecated_get(@NotNull SSLSession sslSession) throws IOException {
            C35645f0.m144276p(sslSession, "sslSession");
            return get(sslSession);
        }

        @InterfaceC38930o
        @NotNull
        public final Handshake get(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List<? extends Certificate> peerCertificates, @NotNull List<? extends Certificate> localCertificates) {
            C35645f0.m144276p(tlsVersion, "tlsVersion");
            C35645f0.m144276p(cipherSuite, "cipherSuite");
            C35645f0.m144276p(peerCertificates, "peerCertificates");
            C35645f0.m144276p(localCertificates, "localCertificates");
            final List immutableList = Util.toImmutableList(peerCertificates);
            return new Handshake(tlsVersion, cipherSuite, Util.toImmutableList(localCertificates), new InterfaceC39199a<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$get$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends Certificate> invoke() {
                    return immutableList;
                }
            });
        }
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @NotNull
    public static final Handshake get(@NotNull SSLSession sSLSession) throws IOException {
        return Companion.get(sSLSession);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Handshake(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List<? extends Certificate> localCertificates, @NotNull final InterfaceC39199a<? extends List<? extends Certificate>> peerCertificatesFn) {
        C35645f0.m144276p(tlsVersion, "tlsVersion");
        C35645f0.m144276p(cipherSuite, "cipherSuite");
        C35645f0.m144276p(localCertificates, "localCertificates");
        C35645f0.m144276p(peerCertificatesFn, "peerCertificatesFn");
        this.tlsVersion = tlsVersion;
        this.cipherSuite = cipherSuite;
        this.localCertificates = localCertificates;
        this.peerCertificates$delegate = C35485h0.m143661c(new InterfaceC39199a<List<? extends Certificate>>() { // from class: okhttp3.Handshake.peerCertificates.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends Certificate> invoke() {
                try {
                    return peerCertificatesFn.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return C35381h0.m142535J();
                }
            }
        });
    }

    @InterfaceC38930o
    @NotNull
    public static final Handshake get(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List<? extends Certificate> list, @NotNull List<? extends Certificate> list2) {
        return Companion.get(tlsVersion, cipherSuite, list, list2);
    }

    private final String getName(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C35645f0.m144275o(type, "type");
        return type;
    }

    @InterfaceC38925j(name = "-deprecated_cipherSuite")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "cipherSuite", imports = {}))
    @NotNull
    /* renamed from: -deprecated_cipherSuite, reason: not valid java name */
    public final CipherSuite m170565deprecated_cipherSuite() {
        return this.cipherSuite;
    }

    @InterfaceC38925j(name = "-deprecated_localCertificates")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "localCertificates", imports = {}))
    @NotNull
    /* renamed from: -deprecated_localCertificates, reason: not valid java name */
    public final List<Certificate> m170566deprecated_localCertificates() {
        return this.localCertificates;
    }

    @InterfaceC38925j(name = "-deprecated_tlsVersion")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "tlsVersion", imports = {}))
    @NotNull
    /* renamed from: -deprecated_tlsVersion, reason: not valid java name */
    public final TlsVersion m170570deprecated_tlsVersion() {
        return this.tlsVersion;
    }

    @InterfaceC38925j(name = "cipherSuite")
    @NotNull
    public final CipherSuite cipherSuite() {
        return this.cipherSuite;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) obj;
        return handshake.tlsVersion == this.tlsVersion && C35645f0.m144267g(handshake.cipherSuite, this.cipherSuite) && C35645f0.m144267g(handshake.peerCertificates(), peerCertificates()) && C35645f0.m144267g(handshake.localCertificates, this.localCertificates);
    }

    public int hashCode() {
        return ((((((527 + this.tlsVersion.hashCode()) * 31) + this.cipherSuite.hashCode()) * 31) + peerCertificates().hashCode()) * 31) + this.localCertificates.hashCode();
    }

    @InterfaceC38925j(name = "localCertificates")
    @NotNull
    public final List<Certificate> localCertificates() {
        return this.localCertificates;
    }

    @InterfaceC38925j(name = "localPrincipal")
    @Nullable
    public final Principal localPrincipal() {
        Object objM143210L2 = C35411r0.m143210L2(this.localCertificates);
        X509Certificate x509Certificate = objM143210L2 instanceof X509Certificate ? (X509Certificate) objM143210L2 : null;
        if (x509Certificate != null) {
            return x509Certificate.getSubjectX500Principal();
        }
        return null;
    }

    @InterfaceC38925j(name = "peerCertificates")
    @NotNull
    public final List<Certificate> peerCertificates() {
        return (List) this.peerCertificates$delegate.getValue();
    }

    @InterfaceC38925j(name = "tlsVersion")
    @NotNull
    public final TlsVersion tlsVersion() {
        return this.tlsVersion;
    }

    @InterfaceC38925j(name = "-deprecated_localPrincipal")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "localPrincipal", imports = {}))
    @Nullable
    /* renamed from: -deprecated_localPrincipal, reason: not valid java name */
    public final Principal m170567deprecated_localPrincipal() {
        return localPrincipal();
    }

    @InterfaceC38925j(name = "-deprecated_peerCertificates")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "peerCertificates", imports = {}))
    @NotNull
    /* renamed from: -deprecated_peerCertificates, reason: not valid java name */
    public final List<Certificate> m170568deprecated_peerCertificates() {
        return peerCertificates();
    }

    @InterfaceC38925j(name = "-deprecated_peerPrincipal")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "peerPrincipal", imports = {}))
    @Nullable
    /* renamed from: -deprecated_peerPrincipal, reason: not valid java name */
    public final Principal m170569deprecated_peerPrincipal() {
        return peerPrincipal();
    }

    @InterfaceC38925j(name = "peerPrincipal")
    @Nullable
    public final Principal peerPrincipal() {
        X509Certificate x509Certificate;
        Object objM143210L2 = C35411r0.m143210L2(peerCertificates());
        if (objM143210L2 instanceof X509Certificate) {
            x509Certificate = (X509Certificate) objM143210L2;
        } else {
            x509Certificate = null;
        }
        if (x509Certificate == null) {
            return null;
        }
        return x509Certificate.getSubjectX500Principal();
    }

    @NotNull
    public String toString() {
        List<Certificate> listPeerCertificates = peerCertificates();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listPeerCertificates, 10));
        Iterator<T> it = listPeerCertificates.iterator();
        while (it.hasNext()) {
            arrayList.add(getName((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Handshake{tlsVersion=");
        sb2.append(this.tlsVersion);
        sb2.append(" cipherSuite=");
        sb2.append(this.cipherSuite);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.localCertificates;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(getName((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
