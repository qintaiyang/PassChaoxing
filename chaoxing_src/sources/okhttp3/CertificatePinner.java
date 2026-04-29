package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,370:1\n625#2,8:371\n*S KotlinDebug\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n*L\n216#1:371,8\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CertificatePinner {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final CertificatePinner DEFAULT = new Builder().build();

    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;

    @NotNull
    private final Set<Pin> pins;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        @NotNull
        private final List<Pin> pins = new ArrayList();

        @NotNull
        public final Builder add(@NotNull String pattern, @NotNull String... pins) {
            C35645f0.m144276p(pattern, "pattern");
            C35645f0.m144276p(pins, "pins");
            for (String str : pins) {
                this.pins.add(new Pin(pattern, str));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(C35411r0.m143313f6(this.pins), null, 2, 0 == true ? 1 : 0);
        }

        @NotNull
        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @InterfaceC38930o
        @NotNull
        public final String pin(@NotNull Certificate certificate) {
            C35645f0.m144276p(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + sha256Hash((X509Certificate) certificate).base64();
        }

        @InterfaceC38930o
        @NotNull
        public final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
            C35645f0.m144276p(x509Certificate, "<this>");
            ByteString.C38177a c38177a = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C35645f0.m144275o(encoded, "publicKey.encoded");
            return ByteString.C38177a.m157172p(c38177a, encoded, 0, 0, 3, null).sha1();
        }

        @InterfaceC38930o
        @NotNull
        public final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
            C35645f0.m144276p(x509Certificate, "<this>");
            ByteString.C38177a c38177a = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C35645f0.m144275o(encoded, "publicKey.encoded");
            return ByteString.C38177a.m157172p(c38177a, encoded, 0, 0, 3, null).sha256();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Pin {

        @NotNull
        private final ByteString hash;

        @NotNull
        private final String hashAlgorithm;

        @NotNull
        private final String pattern;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return C35645f0.m144267g(this.pattern, pin.pattern) && C35645f0.m144267g(this.hashAlgorithm, pin.hashAlgorithm) && C35645f0.m144267g(this.hash, pin.hash);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Pin(@NotNull String pattern, @NotNull String pin) {
            String str;
            String canonicalHost;
            C35645f0.m144276p(pattern, "pattern");
            C35645f0.m144276p(pin, "pin");
            if (C36670g0.m149884J2(pattern, "*.", false, 2, null)) {
                str = pattern;
                if (C36680l0.m150107J3(str, "*", 1, false, 4, null) != -1) {
                }
                canonicalHost = HostnamesKt.toCanonicalHost(str);
                if (canonicalHost != null) {
                    throw new IllegalArgumentException("Invalid pattern: " + str);
                }
                this.pattern = canonicalHost;
                if (C36670g0.m149884J2(pin, "sha1/", false, 2, null)) {
                    this.hashAlgorithm = "sha1";
                    ByteString.C38177a c38177a = ByteString.Companion;
                    String strSubstring = pin.substring(5);
                    C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
                    ByteString byteStringM157180h = c38177a.m157180h(strSubstring);
                    if (byteStringM157180h != null) {
                        this.hash = byteStringM157180h;
                        return;
                    }
                    throw new IllegalArgumentException("Invalid pin hash: " + pin);
                }
                if (!C36670g0.m149884J2(pin, "sha256/", false, 2, null)) {
                    throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + pin);
                }
                this.hashAlgorithm = "sha256";
                ByteString.C38177a c38177a2 = ByteString.Companion;
                String strSubstring2 = pin.substring(7);
                C35645f0.m144275o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                ByteString byteStringM157180h2 = c38177a2.m157180h(strSubstring2);
                if (byteStringM157180h2 != null) {
                    this.hash = byteStringM157180h2;
                    return;
                }
                throw new IllegalArgumentException("Invalid pin hash: " + pin);
            }
            str = pattern;
            if ((!C36670g0.m149884J2(str, "**.", false, 2, null) || C36680l0.m150107J3(str, "*", 2, false, 4, null) != -1) && C36680l0.m150107J3(str, "*", 0, false, 6, null) != -1) {
                throw new IllegalArgumentException(("Unexpected pattern: " + str).toString());
            }
            canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost != null) {
            }
        }

        @NotNull
        public final ByteString getHash() {
            return this.hash;
        }

        @NotNull
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(@NotNull X509Certificate certificate) {
            C35645f0.m144276p(certificate, "certificate");
            String str = this.hashAlgorithm;
            if (C35645f0.m144267g(str, "sha256")) {
                return C35645f0.m144267g(this.hash, CertificatePinner.Companion.sha256Hash(certificate));
            }
            if (C35645f0.m144267g(str, "sha1")) {
                return C35645f0.m144267g(this.hash, CertificatePinner.Companion.sha1Hash(certificate));
            }
            return false;
        }

        public final boolean matchesHostname(@NotNull String hostname) {
            C35645f0.m144276p(hostname, "hostname");
            if (C36670g0.m149884J2(this.pattern, "**.", false, 2, null)) {
                int length = this.pattern.length() - 3;
                int length2 = hostname.length() - length;
                return C36670g0.m149936s2(hostname, hostname.length() - length, this.pattern, 3, length, (16 & 16) != 0 ? false : false) && (length2 == 0 || hostname.charAt(length2 - 1) == '.');
            }
            if (!C36670g0.m149884J2(this.pattern, "*.", false, 2, null)) {
                return C35645f0.m144267g(hostname, this.pattern);
            }
            int length3 = this.pattern.length() - 1;
            return C36670g0.m149936s2(hostname, hostname.length() - length3, this.pattern, 1, length3, (16 & 16) != 0 ? false : false) && C36680l0.m150149X3(hostname, '.', (hostname.length() - length3) + (-1), false, 4, null) == -1;
        }

        @NotNull
        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.base64();
        }
    }

    public CertificatePinner(@NotNull Set<Pin> pins, @Nullable CertificateChainCleaner certificateChainCleaner) {
        C35645f0.m144276p(pins, "pins");
        this.pins = pins;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public final void check(@NotNull final String hostname, @NotNull final List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        C35645f0.m144276p(hostname, "hostname");
        C35645f0.m144276p(peerCertificates, "peerCertificates");
        check$okhttp(hostname, new InterfaceC39199a<List<? extends X509Certificate>>() { // from class: okhttp3.CertificatePinner.check.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends X509Certificate> invoke() {
                List<Certificate> listClean;
                CertificateChainCleaner certificateChainCleaner$okhttp = CertificatePinner.this.getCertificateChainCleaner$okhttp();
                if (certificateChainCleaner$okhttp == null || (listClean = certificateChainCleaner$okhttp.clean(peerCertificates, hostname)) == null) {
                    listClean = peerCertificates;
                }
                List<Certificate> list = listClean;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                for (Certificate certificate : list) {
                    C35645f0.m144274n(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    @InterfaceC38930o
    @NotNull
    public static final String pin(@NotNull Certificate certificate) {
        return Companion.pin(certificate);
    }

    @InterfaceC38930o
    @NotNull
    public static final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    @InterfaceC38930o
    @NotNull
    public static final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    @InterfaceC35700o(message = "replaced with {@link #check(String, List)}.", replaceWith = @InterfaceC36765z0(expression = "check(hostname, peerCertificates.toList())", imports = {}))
    public final void check(@NotNull String hostname, @NotNull Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        C35645f0.m144276p(hostname, "hostname");
        C35645f0.m144276p(peerCertificates, "peerCertificates");
        check(hostname, C35340a0.m141414Uy(peerCertificates));
    }

    public final void check$okhttp(@NotNull String hostname, @NotNull InterfaceC39199a<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        C35645f0.m144276p(hostname, "hostname");
        C35645f0.m144276p(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<Pin> listFindMatchingPins = findMatchingPins(hostname);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listInvoke = cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : listInvoke) {
            ByteString byteStringSha256Hash = null;
            ByteString byteStringSha1Hash = null;
            for (Pin pin : listFindMatchingPins) {
                String hashAlgorithm = pin.getHashAlgorithm();
                if (C35645f0.m144267g(hashAlgorithm, "sha256")) {
                    if (byteStringSha256Hash == null) {
                        byteStringSha256Hash = Companion.sha256Hash(x509Certificate);
                    }
                    if (C35645f0.m144267g(pin.getHash(), byteStringSha256Hash)) {
                        return;
                    }
                } else {
                    if (!C35645f0.m144267g(hashAlgorithm, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + pin.getHashAlgorithm());
                    }
                    if (byteStringSha1Hash == null) {
                        byteStringSha1Hash = Companion.sha1Hash(x509Certificate);
                    }
                    if (C35645f0.m144267g(pin.getHash(), byteStringSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listInvoke) {
            sb2.append("\n    ");
            sb2.append(Companion.pin(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(Constants.COLON_SEPARATOR);
        for (Pin pin2 : listFindMatchingPins) {
            sb2.append("\n    ");
            sb2.append(pin2);
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return C35645f0.m144267g(certificatePinner.pins, this.pins) && C35645f0.m144267g(certificatePinner.certificateChainCleaner, this.certificateChainCleaner);
    }

    @NotNull
    public final List<Pin> findMatchingPins(@NotNull String hostname) {
        C35645f0.m144276p(hostname, "hostname");
        Set<Pin> set = this.pins;
        List<Pin> listM142535J = C35381h0.m142535J();
        for (Object obj : set) {
            if (((Pin) obj).matchesHostname(hostname)) {
                if (listM142535J.isEmpty()) {
                    listM142535J = new ArrayList<>();
                }
                C35645f0.m144274n(listM142535J, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                C35679w0.m144476g(listM142535J).add(obj);
            }
        }
        return listM142535J;
    }

    @Nullable
    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    @NotNull
    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull CertificateChainCleaner certificateChainCleaner) {
        C35645f0.m144276p(certificateChainCleaner, "certificateChainCleaner");
        return C35645f0.m144267g(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i11 & 2) != 0 ? null : certificateChainCleaner);
    }
}
