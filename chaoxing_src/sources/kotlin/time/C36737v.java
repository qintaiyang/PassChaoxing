package kotlin.time;

import anet.channel.util.ErrorConstant;
import com.huawei.hms.framework.common.ExceptionCode;
import io.noties.markwon.ext.latex.C34207e;
import j50.InterfaceC35063f;
import java.io.IOException;
import junit.framework.C35212b;
import kotlin.InterfaceC35332b1;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36700v0;
import kotlin.time.InterfaceC36738w;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/InstantKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/UnboundLocalDateTime\n*L\n1#1,864:1\n1#2:865\n479#3,28:866\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/InstantKt\n*L\n689#1:866,28\n*E\n"})
/* renamed from: kotlin.time.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36737v {

    /* renamed from: a */
    public static final long f136633a = -3217862419201L;

    /* renamed from: b */
    public static final long f136634b = 3093527980800L;

    /* renamed from: c */
    public static final long f136635c = -31557014167219200L;

    /* renamed from: d */
    public static final long f136636d = 31556889864403199L;

    /* renamed from: e */
    public static final int f136637e = 146097;

    /* renamed from: f */
    public static final int f136638f = 719528;

    /* renamed from: g */
    public static final int f136639g = 3600;

    /* renamed from: h */
    public static final int f136640h = 60;

    /* renamed from: i */
    public static final int f136641i = 24;

    /* renamed from: j */
    public static final int f136642j = 86400;

    /* renamed from: k */
    public static final int f136643k = 1000000000;

    /* renamed from: l */
    public static final int f136644l = 1000000;

    /* renamed from: m */
    public static final int f136645m = 1000;

    /* renamed from: n */
    @NotNull
    public static final int[] f136646n = {1, 10, 100, 1000, 10000, 100000, 1000000, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};

    /* renamed from: o */
    @NotNull
    public static final int[] f136647o = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* renamed from: p */
    @NotNull
    public static final int[] f136648p = {3, 6};

    /* renamed from: q */
    @NotNull
    public static final int[] f136649q = {1, 2, 4, 5, 7, 8};

    /* renamed from: q */
    public static final int m150810q(int i11, boolean z11) {
        return i11 != 2 ? (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) ? 30 : 31 : z11 ? 29 : 28;
    }

    @InterfaceC36729n
    /* renamed from: r */
    public static final InterfaceC36738w m150811r(CharSequence charSequence) {
        int i11;
        int i12;
        int i13;
        int i14;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new InterfaceC36738w.a("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i11 = 1;
        } else {
            cCharAt3 = C34207e.f129636e;
            i11 = 0;
        }
        int i15 = i11;
        int iCharAt = 0;
        while (i15 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i15)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i15) - '0');
            i15++;
        }
        int i16 = i15 - i11;
        if (i16 > 10) {
            return m150819z(charSequence, "Expected at most 10 digits for the year number, got " + i16 + " digits");
        }
        if (i16 == 10 && C35645f0.m144280t(charSequence.charAt(i11), 50) >= 0) {
            return m150819z(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i16 + " digits");
        }
        if (i16 < 4) {
            return m150819z(charSequence, "The year number must be padded to 4 digits, got " + i16 + " digits");
        }
        if (cCharAt3 == '+' && i16 == 4) {
            return m150819z(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i16 != 4) {
            return m150819z(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i17 = iCharAt;
        int i18 = i15 + 16;
        if (charSequence.length() < i18) {
            return m150819z(charSequence, "The input string is too short");
        }
        InterfaceC36738w.a aVarM150812s = m150812s(charSequence, "'-'", i15, new InterfaceC39210l() { // from class: kotlin.time.p
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36737v.m150813t(((Character) obj).charValue()));
            }
        });
        if (aVarM150812s != null) {
            return aVarM150812s;
        }
        InterfaceC36738w.a aVarM150812s2 = m150812s(charSequence, "'-'", i15 + 3, new InterfaceC39210l() { // from class: kotlin.time.q
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36737v.m150815v(((Character) obj).charValue()));
            }
        });
        if (aVarM150812s2 != null) {
            return aVarM150812s2;
        }
        InterfaceC36738w.a aVarM150812s3 = m150812s(charSequence, "'T' or 't'", i15 + 6, new InterfaceC39210l() { // from class: kotlin.time.r
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36737v.m150816w(((Character) obj).charValue()));
            }
        });
        if (aVarM150812s3 != null) {
            return aVarM150812s3;
        }
        InterfaceC36738w.a aVarM150812s4 = m150812s(charSequence, "':'", i15 + 9, new InterfaceC39210l() { // from class: kotlin.time.s
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36737v.m150817x(((Character) obj).charValue()));
            }
        });
        if (aVarM150812s4 != null) {
            return aVarM150812s4;
        }
        InterfaceC36738w.a aVarM150812s5 = m150812s(charSequence, "':'", i15 + 12, new InterfaceC39210l() { // from class: kotlin.time.t
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C36737v.m150818y(((Character) obj).charValue()));
            }
        });
        if (aVarM150812s5 != null) {
            return aVarM150812s5;
        }
        for (int i19 : f136647o) {
            InterfaceC36738w.a aVarM150812s6 = m150812s(charSequence, "an ASCII digit", i19 + i15, new InterfaceC39210l() { // from class: kotlin.time.u
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C36737v.m150814u(((Character) obj).charValue()));
                }
            });
            if (aVarM150812s6 != null) {
                return aVarM150812s6;
            }
        }
        int iM150790A = m150790A(charSequence, i15 + 1);
        int iM150790A2 = m150790A(charSequence, i15 + 4);
        int iM150790A3 = m150790A(charSequence, i15 + 7);
        int iM150790A4 = m150790A(charSequence, i15 + 10);
        int iM150790A5 = m150790A(charSequence, i15 + 13);
        int i21 = i15 + 15;
        if (charSequence.charAt(i21) == '.') {
            i21 = i18;
            int iCharAt2 = 0;
            while (i21 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i21)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i21) - '0');
                i21++;
            }
            int i22 = i21 - i18;
            if (1 > i22 || i22 >= 10) {
                return m150819z(charSequence, "1..9 digits are supported for the fraction of the second, got " + i22 + " digits");
            }
            i12 = iCharAt2 * f136646n[9 - i22];
        } else {
            i12 = 0;
        }
        if (i21 >= charSequence.length()) {
            return m150819z(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i21);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i21;
            if (length > 9) {
                return m150819z(charSequence, "The UTC offset string \"" + m150793D(charSequence.subSequence(i21, charSequence.length()).toString(), 16) + "\" is too long");
            }
            if (length % 3 != 0) {
                return m150819z(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i21, charSequence.length()).toString() + C36700v0.f136558b);
            }
            for (int i23 : f136648p) {
                int i24 = i21 + i23;
                if (i24 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i24) != ':') {
                    return m150819z(charSequence, "Expected ':' at index " + i24 + ", got '" + charSequence.charAt(i24) + '\'');
                }
            }
            int[] iArr = f136649q;
            int length2 = iArr.length;
            int i25 = 0;
            while (i25 < length2) {
                int i26 = iArr[i25] + i21;
                if (i26 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i26);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    return m150819z(charSequence, "Expected an ASCII digit at index " + i26 + ", got '" + charSequence.charAt(i26) + '\'');
                }
                i25++;
                iArr = iArr2;
            }
            int iM150790A6 = m150790A(charSequence, i21 + 1);
            i13 = 3;
            int iM150790A7 = length > 3 ? m150790A(charSequence, i21 + 4) : 0;
            int iM150790A8 = length > 6 ? m150790A(charSequence, i21 + 7) : 0;
            if (iM150790A7 > 59) {
                return m150819z(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iM150790A7);
            }
            if (iM150790A8 > 59) {
                return m150819z(charSequence, "Expected offset-second-of-minute in 0..59, got " + iM150790A8);
            }
            if (iM150790A6 > 17 && (iM150790A6 != 18 || iM150790A7 != 0 || iM150790A8 != 0)) {
                return m150819z(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i21, charSequence.length()).toString());
            }
            i14 = (cCharAt4 == '-' ? -1 : 1) * ((iM150790A6 * 3600) + (iM150790A7 * 60) + iM150790A8);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return m150819z(charSequence, "Expected the UTC offset at position " + i21 + ", got '" + cCharAt4 + '\'');
            }
            int i27 = i21 + 1;
            if (charSequence.length() != i27) {
                return m150819z(charSequence, "Extra text after the instant at position " + i27);
            }
            i14 = 0;
            i13 = 3;
        }
        if (1 > iM150790A || iM150790A >= 13) {
            return m150819z(charSequence, "Expected a month number in 1..12, got " + iM150790A);
        }
        if (1 > iM150790A2 || iM150790A2 > m150810q(iM150790A, m150809p(i17))) {
            return m150819z(charSequence, "Expected a valid day-of-month for month " + iM150790A + " of year " + i17 + ", got " + iM150790A2);
        }
        if (iM150790A3 > 23) {
            return m150819z(charSequence, "Expected hour in 0..23, got " + iM150790A3);
        }
        if (iM150790A4 > 59) {
            return m150819z(charSequence, "Expected minute-of-hour in 0..59, got " + iM150790A4);
        }
        if (iM150790A5 > 59) {
            return m150819z(charSequence, "Expected second-of-minute in 0..59, got " + iM150790A5);
        }
        C36721f0 c36721f0 = new C36721f0(i17, iM150790A, iM150790A2, iM150790A3, iM150790A4, iM150790A5, i12);
        long jM150637g = c36721f0.m150637g();
        long j11 = 365 * jM150637g;
        long jM150634d = (jM150637g >= 0 ? j11 + (((i13 + jM150637g) / 4) - ((99 + jM150637g) / 100)) + ((jM150637g + 399) / 400) : j11 - (((jM150637g / (-4)) - (jM150637g / (-100))) + (jM150637g / ErrorConstant.ERROR_CONN_TIME_OUT))) + (((c36721f0.m150634d() * 367) - 362) / 12) + (c36721f0.m150631a() - 1);
        if (c36721f0.m150634d() > 2) {
            jM150634d = !m150809p(c36721f0.m150637g()) ? jM150634d - 2 : (-1) + jM150634d;
        }
        return new InterfaceC36738w.b((((jM150634d - f136638f) * 86400) + (((c36721f0.m150632b() * 3600) + (c36721f0.m150633c() * 60)) + c36721f0.m150636f())) - i14, c36721f0.m150635e());
    }

    /* renamed from: B */
    public static final long m150791B(long j11, long j12, InterfaceC39199a interfaceC39199a) {
        long j13 = j11 + j12;
        if ((j11 ^ j13) >= 0 || (j11 ^ j12) < 0) {
            return j13;
        }
        interfaceC39199a.invoke();
        throw new KotlinNothingValueException();
    }

    /* renamed from: C */
    public static final long m150792C(long j11, long j12, InterfaceC39199a interfaceC39199a) {
        if (j12 == 1) {
            return j11;
        }
        if (j11 == 1) {
            return j12;
        }
        if (j11 == 0 || j12 == 0) {
            return 0L;
        }
        long j13 = j11 * j12;
        if (j13 / j12 == j11 && ((j11 != Long.MIN_VALUE || j12 != -1) && (j12 != Long.MIN_VALUE || j11 != -1))) {
            return j13;
        }
        interfaceC39199a.invoke();
        throw new KotlinNothingValueException();
    }

    @InterfaceC36729n
    /* renamed from: j */
    public static final String m150803j(Instant instant) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        C36721f0 c36721f0M150639a = C36721f0.f136611h.m150639a(instant);
        int iM150637g = c36721f0M150639a.m150637g();
        int i11 = 0;
        if (Math.abs(iM150637g) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (iM150637g >= 0) {
                sb3.append(iM150637g + 10000);
                C35645f0.m144275o(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(iM150637g - 10000);
                C35645f0.m144275o(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (iM150637g >= 10000) {
                sb2.append('+');
            }
            sb2.append(iM150637g);
        }
        sb2.append('-');
        m150804k(sb2, sb2, c36721f0M150639a.m150634d());
        sb2.append('-');
        m150804k(sb2, sb2, c36721f0M150639a.m150631a());
        sb2.append('T');
        m150804k(sb2, sb2, c36721f0M150639a.m150632b());
        sb2.append(':');
        m150804k(sb2, sb2, c36721f0M150639a.m150633c());
        sb2.append(':');
        m150804k(sb2, sb2, c36721f0M150639a.m150636f());
        if (c36721f0M150639a.m150635e() != 0) {
            sb2.append('.');
            while (true) {
                int iM150635e = c36721f0M150639a.m150635e();
                iArr = f136646n;
                int i12 = i11 + 1;
                if (iM150635e % iArr[i12] != 0) {
                    break;
                }
                i11 = i12;
            }
            int i13 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((c36721f0M150639a.m150635e() / iArr[i13]) + iArr[9 - i13]);
            C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            C35645f0.m144275o(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    /* renamed from: k */
    public static final void m150804k(Appendable appendable, StringBuilder sb2, int i11) throws IOException {
        if (i11 < 10) {
            appendable.append('0');
        }
        sb2.append(i11);
    }

    /* renamed from: l */
    public static final boolean m150805l(Instant instant) {
        C35645f0.m144276p(instant, "<this>");
        return instant.compareTo(Instant.Companion.m150567e()) >= 0;
    }

    /* renamed from: n */
    public static final boolean m150807n(Instant instant) {
        C35645f0.m144276p(instant, "<this>");
        return instant.compareTo(Instant.Companion.m150568f()) <= 0;
    }

    /* renamed from: p */
    public static final boolean m150809p(int i11) {
        if ((i11 & 3) == 0) {
            return i11 % 100 != 0 || i11 % 400 == 0;
        }
        return false;
    }

    /* renamed from: t */
    public static final boolean m150813t(char c11) {
        return c11 == '-';
    }

    /* renamed from: u */
    public static final boolean m150814u(char c11) {
        return '0' <= c11 && c11 < ':';
    }

    /* renamed from: v */
    public static final boolean m150815v(char c11) {
        return c11 == '-';
    }

    /* renamed from: w */
    public static final boolean m150816w(char c11) {
        return c11 == 'T' || c11 == 't';
    }

    /* renamed from: x */
    public static final boolean m150817x(char c11) {
        return c11 == ':';
    }

    /* renamed from: y */
    public static final boolean m150818y(char c11) {
        return c11 == ':';
    }

    /* renamed from: z */
    public static final InterfaceC36738w.a m150819z(CharSequence charSequence, String str) {
        return new InterfaceC36738w.a(str + " when parsing an Instant from \"" + m150793D(charSequence, 64) + C36700v0.f136558b, charSequence);
    }

    /* renamed from: A */
    public static final int m150790A(CharSequence charSequence, int i11) {
        return ((charSequence.charAt(i11) - '0') * 10) + (charSequence.charAt(i11 + 1) - '0');
    }

    /* renamed from: D */
    public static final String m150793D(CharSequence charSequence, int i11) {
        if (charSequence.length() <= i11) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i11).toString() + C35212b.f133044f;
    }

    /* renamed from: s */
    public static final InterfaceC36738w.a m150812s(CharSequence charSequence, String str, int i11, InterfaceC39210l<? super Character, Boolean> interfaceC39210l) {
        char cCharAt = charSequence.charAt(i11);
        if (interfaceC39210l.invoke(Character.valueOf(cCharAt)).booleanValue()) {
            return null;
        }
        return m150819z(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i11);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36729n
    @InterfaceC35063f
    /* renamed from: m */
    public static /* synthetic */ void m150806m(Instant instant) {
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36729n
    @InterfaceC35063f
    /* renamed from: o */
    public static /* synthetic */ void m150808o(Instant instant) {
    }
}
