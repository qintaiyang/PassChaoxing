package kotlin.uuid;

import androidx.collection.C0990a;
import c50.C3132g;
import j50.InterfaceC35063f;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import kotlin.C35708q1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36755w;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "2.0")
@InterfaceC36747a
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Uuid implements Comparable<Uuid>, Serializable {

    @NotNull
    public static final C36745a Companion = new C36745a(null);

    @NotNull
    private static final Uuid NIL = new Uuid(0, 0);
    public static final int SIZE_BITS = 128;
    public static final int SIZE_BYTES = 16;
    private final long leastSignificantBits;
    private final long mostSignificantBits;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.uuid.Uuid$a */
    public static final class C36745a {
        public /* synthetic */ C36745a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36745a() {
        }

        @NotNull
        /* renamed from: a */
        public final Uuid m150861a(@NotNull byte[] byteArray) {
            C35645f0.m144276p(byteArray, "byteArray");
            if (byteArray.length == 16) {
                return m150862b(C36750d.m150873b(byteArray, 0), C36750d.m150873b(byteArray, 8));
            }
            throw new IllegalArgumentException(("Expected exactly 16 bytes, but was " + C36751e.m150893v(byteArray, 32) + " of size " + byteArray.length).toString());
        }

        @NotNull
        /* renamed from: b */
        public final Uuid m150862b(long j11, long j12) {
            return (j11 == 0 && j12 == 0) ? m150866g() : new Uuid(j11, j12, null);
        }

        @InterfaceC35332b1(version = "2.1")
        @InterfaceC36755w
        @NotNull
        /* renamed from: c */
        public final Uuid m150863c(@NotNull byte[] ubyteArray) {
            C35645f0.m144276p(ubyteArray, "ubyteArray");
            return m150861a(ubyteArray);
        }

        @NotNull
        /* renamed from: h */
        public final Uuid m150867h(@NotNull String uuidString) {
            C35645f0.m144276p(uuidString, "uuidString");
            int length = uuidString.length();
            if (length == 32) {
                return C36750d.m150884m(uuidString);
            }
            if (length == 36) {
                return C36750d.m150885n(uuidString);
            }
            throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + C36751e.m150892u(uuidString, 64) + "\" of length " + uuidString.length());
        }

        @NotNull
        /* renamed from: i */
        public final Uuid m150868i(@NotNull String hexString) {
            C35645f0.m144276p(hexString, "hexString");
            if (hexString.length() == 32) {
                return C36750d.m150884m(hexString);
            }
            throw new IllegalArgumentException(("Expected a 32-char hexadecimal string, but was \"" + C36751e.m150892u(hexString, 64) + "\" of length " + hexString.length()).toString());
        }

        @InterfaceC35332b1(version = "2.1")
        @NotNull
        /* renamed from: j */
        public final Uuid m150869j(@NotNull String hexDashString) {
            C35645f0.m144276p(hexDashString, "hexDashString");
            if (hexDashString.length() == 36) {
                return C36750d.m150885n(hexDashString);
            }
            throw new IllegalArgumentException(("Expected a 36-char string in the standard hex-and-dash UUID format, but was \"" + C36751e.m150892u(hexDashString, 64) + "\" of length " + hexDashString.length()).toString());
        }

        @NotNull
        /* renamed from: d */
        public final Uuid m150864d(long j11, long j12) {
            return m150862b(j11, j12);
        }

        @NotNull
        /* renamed from: e */
        public final Comparator<Uuid> m150865e() {
            return C3132g.m5189q();
        }

        @NotNull
        /* renamed from: g */
        public final Uuid m150866g() {
            return Uuid.NIL;
        }

        @NotNull
        /* renamed from: k */
        public final Uuid m150870k() {
            return C36750d.m150879h();
        }

        @InterfaceC35700o(message = "Use naturalOrder<Uuid>() instead", replaceWith = @InterfaceC36765z0(expression = "naturalOrder<Uuid>()", imports = {"kotlin.comparisons.naturalOrder"}))
        @InterfaceC35703p(warningSince = "2.1")
        /* renamed from: f */
        public static /* synthetic */ void m150860f() {
        }
    }

    public /* synthetic */ Uuid(long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.mostSignificantBits == uuid.mostSignificantBits && this.leastSignificantBits == uuid.leastSignificantBits;
    }

    private Uuid(long j11, long j12) {
        this.mostSignificantBits = j11;
        this.leastSignificantBits = j12;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    @InterfaceC35063f
    private final <T> T toLongs(InterfaceC39214p<? super Long, ? super Long, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(Long.valueOf(getMostSignificantBits()), Long.valueOf(getLeastSignificantBits()));
    }

    @InterfaceC35063f
    private final <T> T toULongs(InterfaceC39214p<? super C36760x1, ? super C36760x1, ? extends T> action) {
        C35645f0.m144276p(action, "action");
        return action.invoke(C36760x1.m150942b(C36760x1.m150955j(getMostSignificantBits())), C36760x1.m150942b(C36760x1.m150955j(getLeastSignificantBits())));
    }

    @Override // java.lang.Comparable
    @InterfaceC35332b1(version = "2.1")
    public int compareTo(@NotNull Uuid other) {
        C35645f0.m144276p(other, "other");
        long j11 = this.mostSignificantBits;
        return j11 != other.mostSignificantBits ? Long.compare(C36760x1.m150955j(j11) ^ Long.MIN_VALUE, C36760x1.m150955j(other.mostSignificantBits) ^ Long.MIN_VALUE) : Long.compare(C36760x1.m150955j(this.leastSignificantBits) ^ Long.MIN_VALUE, C36760x1.m150955j(other.leastSignificantBits) ^ Long.MIN_VALUE);
    }

    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }

    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }

    public int hashCode() {
        return C0990a.m1535a(this.mostSignificantBits ^ this.leastSignificantBits);
    }

    @NotNull
    public final byte[] toByteArray() {
        byte[] bArr = new byte[16];
        C36750d.m150881j(bArr, 0, this.mostSignificantBits);
        C36750d.m150881j(bArr, 8, this.leastSignificantBits);
        return bArr;
    }

    @InterfaceC35332b1(version = "2.1")
    @NotNull
    public final String toHexDashString() {
        byte[] bArr = new byte[36];
        C36750d.m150872a(this.mostSignificantBits, bArr, 0, 0, 4);
        bArr[8] = 45;
        C36750d.m150872a(this.mostSignificantBits, bArr, 9, 4, 6);
        bArr[13] = 45;
        C36750d.m150872a(this.mostSignificantBits, bArr, 14, 6, 8);
        bArr[18] = 45;
        C36750d.m150872a(this.leastSignificantBits, bArr, 19, 0, 2);
        bArr[23] = 45;
        C36750d.m150872a(this.leastSignificantBits, bArr, 24, 2, 8);
        return C36670g0.m149905U1(bArr);
    }

    @NotNull
    public final String toHexString() {
        byte[] bArr = new byte[32];
        C36750d.m150872a(this.mostSignificantBits, bArr, 0, 0, 8);
        C36750d.m150872a(this.leastSignificantBits, bArr, 16, 0, 8);
        return C36670g0.m149905U1(bArr);
    }

    private final Object writeReplace() {
        return C36750d.m150880i(this);
    }

    @NotNull
    public String toString() {
        return toHexDashString();
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36755w
    @NotNull
    /* renamed from: toUByteArray-TcUX1vc, reason: not valid java name */
    public final byte[] m170520toUByteArrayTcUX1vc() {
        return C35708q1.m144730h(toByteArray());
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getLeastSignificantBits$annotations() {
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getMostSignificantBits$annotations() {
    }
}
