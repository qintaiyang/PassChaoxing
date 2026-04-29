package kotlin.text;

import kotlin.C35467d2;
import kotlin.C35633j2;
import kotlin.C35692l1;
import kotlin.C35702o1;
import kotlin.C35705p1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "UStringsKt")
/* renamed from: kotlin.text.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36704x0 {
    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: b */
    public static final String m150525b(byte b11, int i11) {
        String string = Integer.toString(b11 & 255, C36661c.m149711a(i11));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: e */
    public static final byte m150528e(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        C35705p1 c35705p1M150530g = m150530g(str);
        if (c35705p1M150530g != null) {
            return c35705p1M150530g.m144727o0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: f */
    public static final byte m150529f(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C35705p1 c35705p1M150531h = m150531h(str, i11);
        if (c35705p1M150531h != null) {
            return c35705p1M150531h.m144727o0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: g */
    public static final C35705p1 m150530g(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m150531h(str, 10);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: h */
    public static final C35705p1 m150531h(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36649t1 c36649t1M150535l = m150535l(str, i11);
        if (c36649t1M150535l == null) {
            return null;
        }
        int iM149692q0 = c36649t1M150535l.m149692q0();
        if (Integer.compare(iM149692q0 ^ Integer.MIN_VALUE, C36649t1.m149667j(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return C35705p1.m144691b(C35705p1.m144704j((byte) iM149692q0));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: i */
    public static final int m150532i(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        C36649t1 c36649t1M150534k = m150534k(str);
        if (c36649t1M150534k != null) {
            return c36649t1M150534k.m149692q0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: j */
    public static final int m150533j(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36649t1 c36649t1M150535l = m150535l(str, i11);
        if (c36649t1M150535l != null) {
            return c36649t1M150535l.m149692q0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: k */
    public static final C36649t1 m150534k(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m150535l(str, 10);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: l */
    public static final C36649t1 m150535l(@NotNull String str, int i11) {
        int i12;
        C35645f0.m144276p(str, "<this>");
        C36661c.m149711a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        if (C35645f0.m144280t(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i12 = 0;
        }
        int iM149667j = C36649t1.m149667j(i11);
        int iM144561a = 119304647;
        while (i12 < length) {
            int iM149712b = C36661c.m149712b(str.charAt(i12), i11);
            if (iM149712b < 0) {
                return null;
            }
            if (Integer.compare(i13 ^ Integer.MIN_VALUE, iM144561a ^ Integer.MIN_VALUE) > 0) {
                if (iM144561a == 119304647) {
                    iM144561a = C35692l1.m144561a(-1, iM149667j);
                    if (Integer.compare(i13 ^ Integer.MIN_VALUE, iM144561a ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iM149667j2 = C36649t1.m149667j(i13 * iM149667j);
            int iM149667j3 = C36649t1.m149667j(C36649t1.m149667j(iM149712b) + iM149667j2);
            if (Integer.compare(iM149667j3 ^ Integer.MIN_VALUE, iM149667j2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            i13 = iM149667j3;
        }
        return C36649t1.m149654b(i13);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: m */
    public static final long m150536m(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        C36760x1 c36760x1M150538o = m150538o(str);
        if (c36760x1M150538o != null) {
            return c36760x1M150538o.m150980q0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: n */
    public static final long m150537n(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36760x1 c36760x1M150539p = m150539p(str, i11);
        if (c36760x1M150539p != null) {
            return c36760x1M150539p.m150980q0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: o */
    public static final C36760x1 m150538o(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m150539p(str, 10);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: p */
    public static final C36760x1 m150539p(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36661c.m149711a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (C35645f0.m144280t(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM150955j = C36760x1.m150955j(i11);
        long j11 = 0;
        long jM144654a = 512409557603043100L;
        while (i12 < length) {
            if (C36661c.m149712b(str.charAt(i12), i11) < 0) {
                return null;
            }
            if (Long.compare(j11 ^ Long.MIN_VALUE, jM144654a ^ Long.MIN_VALUE) > 0) {
                if (jM144654a == 512409557603043100L) {
                    jM144654a = C35702o1.m144654a(-1L, jM150955j);
                    if (Long.compare(j11 ^ Long.MIN_VALUE, jM144654a ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jM150955j2 = C36760x1.m150955j(j11 * jM150955j);
            long jM150955j3 = C36760x1.m150955j(C36760x1.m150955j(C36649t1.m149667j(r13) & 4294967295L) + jM150955j2);
            if (Long.compare(jM150955j3 ^ Long.MIN_VALUE, jM150955j2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            j11 = jM150955j3;
        }
        return C36760x1.m150942b(j11);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: q */
    public static final short m150540q(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        C35467d2 c35467d2M150542s = m150542s(str);
        if (c35467d2M150542s != null) {
            return c35467d2M150542s.m143624o0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: r */
    public static final short m150541r(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C35467d2 c35467d2M150543t = m150543t(str, i11);
        if (c35467d2M150543t != null) {
            return c35467d2M150543t.m143624o0();
        }
        C36668f0.m149840m1(str);
        throw new KotlinNothingValueException();
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: s */
    public static final C35467d2 m150542s(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m150543t(str, 10);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: t */
    public static final C35467d2 m150543t(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        C36649t1 c36649t1M150535l = m150535l(str, i11);
        if (c36649t1M150535l == null) {
            return null;
        }
        int iM149692q0 = c36649t1M150535l.m149692q0();
        if (Integer.compare(iM149692q0 ^ Integer.MIN_VALUE, C36649t1.m149667j(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return C35467d2.m143588b(C35467d2.m143601j((short) iM149692q0));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: a */
    public static final String m150524a(long j11, int i11) {
        return C35633j2.m144229t(j11, C36661c.m149711a(i11));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: c */
    public static final String m150526c(int i11, int i12) {
        return C35633j2.m144229t(i11 & 4294967295L, C36661c.m149711a(i12));
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: d */
    public static final String m150527d(short s11, int i11) {
        String string = Integer.toString(s11 & C35467d2.f133506d, C36661c.m149711a(i11));
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }
}
