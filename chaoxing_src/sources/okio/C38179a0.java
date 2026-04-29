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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38179a0 extends AbstractC38244v implements InterfaceC38198g1 {

    /* renamed from: j */
    @NotNull
    public static final a f140956j = new a(null);

    /* renamed from: h */
    @Nullable
    public final MessageDigest f140957h;

    /* renamed from: i */
    @Nullable
    public final Mac f140958i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.a0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C38179a0 m157221a(@NotNull InterfaceC38198g1 source, @NotNull ByteString key) {
            C35645f0.m144276p(source, "source");
            C35645f0.m144276p(key, "key");
            return new C38179a0(source, key, C32752f0.f126343g);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final C38179a0 m157222b(@NotNull InterfaceC38198g1 source, @NotNull ByteString key) {
            C35645f0.m144276p(source, "source");
            C35645f0.m144276p(key, "key");
            return new C38179a0(source, key, "HmacSHA256");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: c */
        public final C38179a0 m157223c(@NotNull InterfaceC38198g1 source, @NotNull ByteString key) {
            C35645f0.m144276p(source, "source");
            C35645f0.m144276p(key, "key");
            return new C38179a0(source, key, "HmacSHA512");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: d */
        public final C38179a0 m157224d(@NotNull InterfaceC38198g1 source) {
            C35645f0.m144276p(source, "source");
            return new C38179a0(source, "MD5");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: e */
        public final C38179a0 m157225e(@NotNull InterfaceC38198g1 source) {
            C35645f0.m144276p(source, "source");
            return new C38179a0(source, "SHA-1");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: f */
        public final C38179a0 m157226f(@NotNull InterfaceC38198g1 source) {
            C35645f0.m144276p(source, "source");
            return new C38179a0(source, "SHA-256");
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: g */
        public final C38179a0 m157227g(@NotNull InterfaceC38198g1 source) {
            C35645f0.m144276p(source, "source");
            return new C38179a0(source, "SHA-512");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38179a0(@NotNull InterfaceC38198g1 source, @NotNull MessageDigest digest) {
        super(source);
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(digest, "digest");
        this.f140957h = digest;
        this.f140958i = null;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: D */
    public static final C38179a0 m157212D(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        return f140956j.m157226f(interfaceC38198g1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: c0 */
    public static final C38179a0 m157213c0(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        return f140956j.m157227g(interfaceC38198g1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final C38179a0 m157214i(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull ByteString byteString) {
        return f140956j.m157221a(interfaceC38198g1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: j */
    public static final C38179a0 m157215j(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull ByteString byteString) {
        return f140956j.m157222b(interfaceC38198g1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: p */
    public static final C38179a0 m157216p(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull ByteString byteString) {
        return f140956j.m157223c(interfaceC38198g1, byteString);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: q */
    public static final C38179a0 m157217q(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        return f140956j.m157224d(interfaceC38198g1);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: v */
    public static final C38179a0 m157218v(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        return f140956j.m157225e(interfaceC38198g1);
    }

    @InterfaceC38925j(name = "hash")
    @NotNull
    /* renamed from: h */
    public final ByteString m157220h() throws IllegalStateException {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.f140957h;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f140958i;
            C35645f0.m144273m(mac);
            bArrDoFinal = mac.doFinal();
        }
        C35645f0.m144273m(bArrDoFinal);
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.AbstractC38244v, okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws IllegalStateException, IOException {
        C35645f0.m144276p(sink, "sink");
        long j12 = super.read(sink, j11);
        if (j12 != -1) {
            long size = sink.size() - j12;
            long size2 = sink.size();
            C38186c1 c38186c1 = sink.f141074a;
            C35645f0.m144273m(c38186c1);
            while (size2 > size) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size2 -= c38186c1.f140979c - c38186c1.f140978b;
            }
            while (size2 < sink.size()) {
                int i11 = (int) ((c38186c1.f140978b + size) - size2);
                MessageDigest messageDigest = this.f140957h;
                if (messageDigest != null) {
                    messageDigest.update(c38186c1.f140977a, i11, c38186c1.f140979c - i11);
                } else {
                    Mac mac = this.f140958i;
                    C35645f0.m144273m(mac);
                    mac.update(c38186c1.f140977a, i11, c38186c1.f140979c - i11);
                }
                size2 += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                size = size2;
            }
        }
        return j12;
    }

    @InterfaceC38925j(name = "-deprecated_hash")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "hash", imports = {}))
    @NotNull
    /* renamed from: g */
    public final ByteString m157219g() {
        return m157220h();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38179a0(@NotNull InterfaceC38198g1 source, @NotNull String algorithm) throws NoSuchAlgorithmException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        C35645f0.m144275o(messageDigest, "getInstance(...)");
        this(source, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38179a0(@NotNull InterfaceC38198g1 source, @NotNull Mac mac) {
        super(source);
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(mac, "mac");
        this.f140958i = mac;
        this.f140957h = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38179a0(@NotNull InterfaceC38198g1 source, @NotNull ByteString key, @NotNull String algorithm) throws NoSuchAlgorithmException, InvalidKeyException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(key, "key");
        C35645f0.m144276p(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35645f0.m144273m(mac);
            this(source, mac);
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}
