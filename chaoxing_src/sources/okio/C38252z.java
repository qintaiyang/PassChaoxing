package okio;

import e80.C32752f0;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHashingSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n86#2:149\n*S KotlinDebug\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n*L\n75#1:149\n*E\n"})
/* renamed from: okio.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38252z extends AbstractC38242u implements InterfaceC38192e1 {

    /* renamed from: c */
    @NotNull
    public static final a f141147c = new a(null);

    /* renamed from: a */
    @Nullable
    public final MessageDigest f141148a;

    /* renamed from: b */
    @Nullable
    public final Mac f141149b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.z$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C38252z m157910a(@NotNull InterfaceC38192e1 sink, @NotNull ByteString key) {
            C35645f0.m144276p(sink, "sink");
            C35645f0.m144276p(key, "key");
            return new C38252z(sink, key, C32752f0.f126343g);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final C38252z m157911b(@NotNull InterfaceC38192e1 sink, @NotNull ByteString key) {
            C35645f0.m144276p(sink, "sink");
            C35645f0.m144276p(key, "key");
            return new C38252z(sink, key, "HmacSHA256");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: c */
        public final C38252z m157912c(@NotNull InterfaceC38192e1 sink, @NotNull ByteString key) {
            C35645f0.m144276p(sink, "sink");
            C35645f0.m144276p(key, "key");
            return new C38252z(sink, key, "HmacSHA512");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: d */
        public final C38252z m157913d(@NotNull InterfaceC38192e1 sink) {
            C35645f0.m144276p(sink, "sink");
            return new C38252z(sink, "MD5");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: e */
        public final C38252z m157914e(@NotNull InterfaceC38192e1 sink) {
            C35645f0.m144276p(sink, "sink");
            return new C38252z(sink, "SHA-1");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: f */
        public final C38252z m157915f(@NotNull InterfaceC38192e1 sink) {
            C35645f0.m144276p(sink, "sink");
            return new C38252z(sink, "SHA-256");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: g */
        public final C38252z m157916g(@NotNull InterfaceC38192e1 sink) {
            C35645f0.m144276p(sink, "sink");
            return new C38252z(sink, "SHA-512");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38252z(@NotNull InterfaceC38192e1 sink, @NotNull MessageDigest digest) {
        super(sink);
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(digest, "digest");
        this.f141148a = digest;
        this.f141149b = null;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: D */
    public static final C38252z m157901D(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        return f141147c.m157915f(interfaceC38192e1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: c0 */
    public static final C38252z m157902c0(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        return f141147c.m157916g(interfaceC38192e1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final C38252z m157903i(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull ByteString byteString) {
        return f141147c.m157910a(interfaceC38192e1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: j */
    public static final C38252z m157904j(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull ByteString byteString) {
        return f141147c.m157911b(interfaceC38192e1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: p */
    public static final C38252z m157905p(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull ByteString byteString) {
        return f141147c.m157912c(interfaceC38192e1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: q */
    public static final C38252z m157906q(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        return f141147c.m157913d(interfaceC38192e1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: v */
    public static final C38252z m157907v(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        return f141147c.m157914e(interfaceC38192e1);
    }

    @InterfaceC38925j(name = "hash")
    @NotNull
    /* renamed from: h */
    public final ByteString m157909h() throws IllegalStateException {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.f141148a;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f141149b;
            C35645f0.m144273m(mac);
            bArrDoFinal = mac.doFinal();
        }
        C35645f0.m144273m(bArrDoFinal);
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.AbstractC38242u, okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws IllegalStateException, IOException {
        C35645f0.m144276p(source, "source");
        C38202i.m157313e(source.size(), 0L, j11);
        C38186c1 c38186c1 = source.f141074a;
        C35645f0.m144273m(c38186c1);
        long j12 = 0;
        while (j12 < j11) {
            int iMin = (int) Math.min(j11 - j12, c38186c1.f140979c - c38186c1.f140978b);
            MessageDigest messageDigest = this.f141148a;
            if (messageDigest != null) {
                messageDigest.update(c38186c1.f140977a, c38186c1.f140978b, iMin);
            } else {
                Mac mac = this.f141149b;
                C35645f0.m144273m(mac);
                mac.update(c38186c1.f140977a, c38186c1.f140978b, iMin);
            }
            j12 += iMin;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
        }
        super.write(source, j11);
    }

    @InterfaceC38925j(name = "-deprecated_hash")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "hash", imports = {}))
    @NotNull
    /* renamed from: g */
    public final ByteString m157908g() {
        return m157909h();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38252z(@NotNull InterfaceC38192e1 sink, @NotNull String algorithm) throws NoSuchAlgorithmException {
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        C35645f0.m144275o(messageDigest, "getInstance(...)");
        this(sink, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38252z(@NotNull InterfaceC38192e1 sink, @NotNull Mac mac) {
        super(sink);
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(mac, "mac");
        this.f141149b = mac;
        this.f141148a = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38252z(@NotNull InterfaceC38192e1 sink, @NotNull ByteString key, @NotNull String algorithm) throws NoSuchAlgorithmException, InvalidKeyException {
        C35645f0.m144276p(sink, "sink");
        C35645f0.m144276p(key, "key");
        C35645f0.m144276p(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35645f0.m144273m(mac);
            this(sink, mac);
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}
