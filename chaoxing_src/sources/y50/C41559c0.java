package y50;

import j50.InterfaceC35063f;
import java.util.NoSuchElementException;
import kotlin.C35467d2;
import kotlin.C35705p1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.random.C35719e;
import kotlin.random.Random;
import okhttp3.internal.p819ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41578v;
import y50.C41581y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41559c0 {
    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: V */
    public static C41580x m168161V(int i11, int i12) {
        return Integer.compare(i12 ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0 ? C41580x.f151007e.m168414a() : new C41580x(i11, C36649t1.m149667j(i12 - 1), null);
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: A */
    public static final int m168140A(@NotNull C41578v c41578v) {
        C35645f0.m144276p(c41578v, "<this>");
        if (!c41578v.isEmpty()) {
            return c41578v.m168403d();
        }
        throw new NoSuchElementException("Progression " + c41578v + " is empty.");
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: B */
    public static final long m168141B(@NotNull C41581y c41581y) {
        C35645f0.m144276p(c41581y, "<this>");
        if (!c41581y.isEmpty()) {
            return c41581y.m168415d();
        }
        throw new NoSuchElementException("Progression " + c41581y + " is empty.");
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: C */
    public static final C36649t1 m168142C(@NotNull C41578v c41578v) {
        C35645f0.m144276p(c41578v, "<this>");
        if (c41578v.isEmpty()) {
            return null;
        }
        return C36649t1.m149654b(c41578v.m168403d());
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: D */
    public static final C36760x1 m168143D(@NotNull C41581y c41581y) {
        C35645f0.m144276p(c41581y, "<this>");
        if (c41581y.isEmpty()) {
            return null;
        }
        return C36760x1.m150942b(c41581y.m168415d());
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: E */
    public static final int m168144E(@NotNull C41578v c41578v) {
        C35645f0.m144276p(c41578v, "<this>");
        if (!c41578v.isEmpty()) {
            return c41578v.m168404h();
        }
        throw new NoSuchElementException("Progression " + c41578v + " is empty.");
    }

    @InterfaceC35332b1(version = "1.7")
    /* renamed from: F */
    public static final long m168145F(@NotNull C41581y c41581y) {
        C35645f0.m144276p(c41581y, "<this>");
        if (!c41581y.isEmpty()) {
            return c41581y.m168416h();
        }
        throw new NoSuchElementException("Progression " + c41581y + " is empty.");
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: G */
    public static final C36649t1 m168146G(@NotNull C41578v c41578v) {
        C35645f0.m144276p(c41578v, "<this>");
        if (c41578v.isEmpty()) {
            return null;
        }
        return C36649t1.m149654b(c41578v.m168404h());
    }

    @InterfaceC35332b1(version = "1.7")
    @Nullable
    /* renamed from: H */
    public static final C36760x1 m168147H(@NotNull C41581y c41581y) {
        C35645f0.m144276p(c41581y, "<this>");
        if (c41581y.isEmpty()) {
            return null;
        }
        return C36760x1.m150942b(c41581y.m168416h());
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: I */
    public static final int m168148I(C41580x c41580x) {
        C35645f0.m144276p(c41580x, "<this>");
        return m168149J(c41580x, Random.Default);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: J */
    public static final int m168149J(@NotNull C41580x c41580x, @NotNull Random random) {
        C35645f0.m144276p(c41580x, "<this>");
        C35645f0.m144276p(random, "random");
        try {
            return C35719e.m144772h(random, c41580x);
        } catch (IllegalArgumentException e11) {
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: K */
    public static final long m168150K(C41555a0 c41555a0) {
        C35645f0.m144276p(c41555a0, "<this>");
        return m168151L(c41555a0, Random.Default);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: L */
    public static final long m168151L(@NotNull C41555a0 c41555a0, @NotNull Random random) {
        C35645f0.m144276p(c41555a0, "<this>");
        C35645f0.m144276p(random, "random");
        try {
            return C35719e.m144776l(random, c41555a0);
        } catch (IllegalArgumentException e11) {
            throw new NoSuchElementException(e11.getMessage());
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: M */
    public static final C36649t1 m168152M(C41580x c41580x) {
        C35645f0.m144276p(c41580x, "<this>");
        return m168153N(c41580x, Random.Default);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: N */
    public static final C36649t1 m168153N(@NotNull C41580x c41580x, @NotNull Random random) {
        C35645f0.m144276p(c41580x, "<this>");
        C35645f0.m144276p(random, "random");
        if (c41580x.isEmpty()) {
            return null;
        }
        return C36649t1.m149654b(C35719e.m144772h(random, c41580x));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: O */
    public static final C36760x1 m168154O(C41555a0 c41555a0) {
        C35645f0.m144276p(c41555a0, "<this>");
        return m168155P(c41555a0, Random.Default);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: P */
    public static final C36760x1 m168155P(@NotNull C41555a0 c41555a0, @NotNull Random random) {
        C35645f0.m144276p(c41555a0, "<this>");
        C35645f0.m144276p(random, "random");
        if (c41555a0.isEmpty()) {
            return null;
        }
        return C36760x1.m150942b(C35719e.m144776l(random, c41555a0));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: Q */
    public static final C41578v m168156Q(@NotNull C41578v c41578v) {
        C35645f0.m144276p(c41578v, "<this>");
        return C41578v.f150999d.m168406a(c41578v.m168404h(), c41578v.m168403d(), -c41578v.m168405i());
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: R */
    public static final C41581y m168157R(@NotNull C41581y c41581y) {
        C35645f0.m144276p(c41581y, "<this>");
        return C41581y.f151009d.m168418a(c41581y.m168416h(), c41581y.m168415d(), -c41581y.m168417i());
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: S */
    public static final C41578v m168158S(@NotNull C41578v c41578v, int i11) {
        C35645f0.m144276p(c41578v, "<this>");
        C41576t.m168239a(i11 > 0, Integer.valueOf(i11));
        C41578v.a aVar = C41578v.f150999d;
        int iM168403d = c41578v.m168403d();
        int iM168404h = c41578v.m168404h();
        if (c41578v.m168405i() <= 0) {
            i11 = -i11;
        }
        return aVar.m168406a(iM168403d, iM168404h, i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: T */
    public static final C41581y m168159T(@NotNull C41581y c41581y, long j11) {
        C35645f0.m144276p(c41581y, "<this>");
        C41576t.m168239a(j11 > 0, Long.valueOf(j11));
        C41581y.a aVar = C41581y.f151009d;
        long jM168415d = c41581y.m168415d();
        long jM168416h = c41581y.m168416h();
        if (c41581y.m168417i() <= 0) {
            j11 = -j11;
        }
        return aVar.m168418a(jM168415d, jM168416h, j11);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: W */
    public static final C41580x m168162W(byte b11, byte b12) {
        return C35645f0.m144280t(b12 & 255, 0) <= 0 ? C41580x.f151007e.m168414a() : new C41580x(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(C36649t1.m149667j(r3) - 1), null);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: X */
    public static C41555a0 m168163X(long j11, long j12) {
        return Long.compare(j12 ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0 ? C41555a0.f150959e.m168131a() : new C41555a0(j11, C36760x1.m150955j(j12 - C36760x1.m150955j(1 & 4294967295L)), null);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: c */
    public static final byte m168166c(byte b11, byte b12) {
        return C35645f0.m144280t(b11 & 255, b12 & 255) < 0 ? b12 : b11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: g */
    public static final byte m168170g(byte b11, byte b12) {
        return C35645f0.m144280t(b11 & 255, b12 & 255) > 0 ? b12 : b11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: i */
    public static final long m168172i(long j11, @NotNull InterfaceC41563g<C36760x1> range) {
        C35645f0.m144276p(range, "range");
        if (range instanceof InterfaceC41562f) {
            return ((C36760x1) C41577u.m168287N(C36760x1.m150942b(j11), (InterfaceC41562f) range)).m150980q0();
        }
        if (!range.isEmpty()) {
            return Long.compare(j11 ^ Long.MIN_VALUE, ((C36760x1) range.getStart()).m150980q0() ^ Long.MIN_VALUE) < 0 ? ((C36760x1) range.getStart()).m150980q0() : Long.compare(j11 ^ Long.MIN_VALUE, ((C36760x1) range.getEndInclusive()).m150980q0() ^ Long.MIN_VALUE) > 0 ? ((C36760x1) range.getEndInclusive()).m150980q0() : j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: l */
    public static final byte m168175l(byte b11, byte b12, byte b13) {
        int i11 = b12 & 255;
        int i12 = b13 & 255;
        if (C35645f0.m144280t(i11, i12) <= 0) {
            int i13 = b11 & 255;
            return C35645f0.m144280t(i13, i11) < 0 ? b12 : C35645f0.m144280t(i13, i12) > 0 ? b13 : b11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C35705p1.m144705j0(b13)) + " is less than minimum " + ((Object) C35705p1.m144705j0(b12)) + '.');
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: n */
    public static final int m168177n(int i11, @NotNull InterfaceC41563g<C36649t1> range) {
        C35645f0.m144276p(range, "range");
        if (range instanceof InterfaceC41562f) {
            return ((C36649t1) C41577u.m168287N(C36649t1.m149654b(i11), (InterfaceC41562f) range)).m149692q0();
        }
        if (!range.isEmpty()) {
            return Integer.compare(i11 ^ Integer.MIN_VALUE, ((C36649t1) range.getStart()).m149692q0() ^ Integer.MIN_VALUE) < 0 ? ((C36649t1) range.getStart()).m149692q0() : Integer.compare(i11 ^ Integer.MIN_VALUE, ((C36649t1) range.getEndInclusive()).m149692q0() ^ Integer.MIN_VALUE) > 0 ? ((C36649t1) range.getEndInclusive()).m149692q0() : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: o */
    public static final boolean m168178o(@NotNull C41580x contains, byte b11) {
        C35645f0.m144276p(contains, "$this$contains");
        return contains.m168410l(C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: p */
    public static final boolean m168179p(C41555a0 contains, C36760x1 c36760x1) {
        C35645f0.m144276p(contains, "$this$contains");
        return c36760x1 != null && contains.m168127l(c36760x1.m150980q0());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: q */
    public static final boolean m168180q(@NotNull C41555a0 contains, int i11) {
        C35645f0.m144276p(contains, "$this$contains");
        return contains.m168127l(C36760x1.m150955j(i11 & 4294967295L));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: r */
    public static final boolean m168181r(@NotNull C41555a0 contains, byte b11) {
        C35645f0.m144276p(contains, "$this$contains");
        return contains.m168127l(C36760x1.m150955j(b11 & 255));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: s */
    public static final boolean m168182s(@NotNull C41580x contains, short s11) {
        C35645f0.m144276p(contains, "$this$contains");
        return contains.m168410l(C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: t */
    public static final boolean m168183t(C41580x contains, C36649t1 c36649t1) {
        C35645f0.m144276p(contains, "$this$contains");
        return c36649t1 != null && contains.m168410l(c36649t1.m149692q0());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: u */
    public static final boolean m168184u(@NotNull C41580x contains, long j11) {
        C35645f0.m144276p(contains, "$this$contains");
        return C36760x1.m150955j(j11 >>> 32) == 0 && contains.m168410l(C36649t1.m149667j((int) j11));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: v */
    public static final boolean m168185v(@NotNull C41555a0 contains, short s11) {
        C35645f0.m144276p(contains, "$this$contains");
        return contains.m168127l(C36760x1.m150955j(s11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: w */
    public static final C41578v m168186w(short s11, short s12) {
        return C41578v.f150999d.m168406a(C36649t1.m149667j(s11 & C35467d2.f133506d), C36649t1.m149667j(s12 & C35467d2.f133506d), -1);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: x */
    public static final C41578v m168187x(int i11, int i12) {
        return C41578v.f150999d.m168406a(i11, i12, -1);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: y */
    public static final C41578v m168188y(byte b11, byte b12) {
        return C41578v.f150999d.m168406a(C36649t1.m149667j(b11 & 255), C36649t1.m149667j(b12 & 255), -1);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: z */
    public static final C41581y m168189z(long j11, long j12) {
        return C41581y.f151009d.m168418a(j11, j12, -1L);
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: U */
    public static final C41580x m168160U(short s11, short s12) {
        if (C35645f0.m144280t(s12 & C35467d2.f133506d, 0) <= 0) {
            return C41580x.f151007e.m168414a();
        }
        return new C41580x(C36649t1.m149667j(s11 & C35467d2.f133506d), C36649t1.m149667j(C36649t1.m149667j(r3) - 1), null);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: a */
    public static final short m168164a(short s11, short s12) {
        if (C35645f0.m144280t(s11 & C35467d2.f133506d, 65535 & s12) < 0) {
            return s12;
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: b */
    public static final int m168165b(int i11, int i12) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) < 0) {
            return i12;
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: d */
    public static final long m168167d(long j11, long j12) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) < 0) {
            return j12;
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: e */
    public static final short m168168e(short s11, short s12) {
        if (C35645f0.m144280t(s11 & C35467d2.f133506d, 65535 & s12) > 0) {
            return s12;
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: f */
    public static final int m168169f(int i11, int i12) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) > 0) {
            return i12;
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: h */
    public static final long m168171h(long j11, long j12) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) > 0) {
            return j12;
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: j */
    public static final short m168173j(short s11, short s12, short s13) {
        int i11 = s12 & C35467d2.f133506d;
        int i12 = s13 & C35467d2.f133506d;
        if (C35645f0.m144280t(i11, i12) <= 0) {
            int i13 = 65535 & s11;
            if (C35645f0.m144280t(i13, i11) < 0) {
                return s12;
            }
            if (C35645f0.m144280t(i13, i12) > 0) {
                return s13;
            }
            return s11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C35467d2.m143602j0(s13)) + " is less than minimum " + ((Object) C35467d2.m143602j0(s12)) + '.');
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: k */
    public static final int m168174k(int i11, int i12, int i13) {
        if (Integer.compare(i12 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE) <= 0) {
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) < 0) {
                return i12;
            }
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE) > 0) {
                return i13;
            }
            return i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C36649t1.m149671l0(i13)) + " is less than minimum " + ((Object) C36649t1.m149671l0(i12)) + '.');
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: m */
    public static final long m168176m(long j11, long j12, long j13) {
        if (Long.compare(j12 ^ Long.MIN_VALUE, j13 ^ Long.MIN_VALUE) <= 0) {
            if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) < 0) {
                return j12;
            }
            if (Long.compare(j11 ^ Long.MIN_VALUE, j13 ^ Long.MIN_VALUE) > 0) {
                return j13;
            }
            return j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) C36760x1.m150959l0(j13)) + " is less than minimum " + ((Object) C36760x1.m150959l0(j12)) + '.');
    }
}
