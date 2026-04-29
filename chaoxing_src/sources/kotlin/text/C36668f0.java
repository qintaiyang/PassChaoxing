package kotlin.text;

import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.easydarwin.util.C38398C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36668f0 extends C36666e0 {
    @NotNull
    /* renamed from: m1 */
    public static final Void m149840m1(@NotNull String input) {
        C35645f0.m144276p(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: n1 */
    public static final Byte m149841n1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m149842o1(str, 10);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: o1 */
    public static final Byte m149842o1(@NotNull String str, int i11) {
        int iIntValue;
        C35645f0.m144276p(str, "<this>");
        Integer numM149844q1 = m149844q1(str, i11);
        if (numM149844q1 == null || (iIntValue = numM149844q1.intValue()) < -128 || iIntValue > 127) {
            return null;
        }
        return Byte.valueOf((byte) iIntValue);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: p1 */
    public static Integer m149843p1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m149844q1(str, 10);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: q1 */
    public static final Integer m149844q1(@NotNull String str, int i11) {
        boolean z11;
        int i12;
        int i13;
        C35645f0.m144276p(str, "<this>");
        C36661c.m149711a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i14 = 0;
        char cCharAt = str.charAt(0);
        int i15 = -2147483647;
        if (C35645f0.m144280t(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z11 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i15 = Integer.MIN_VALUE;
                z11 = true;
            }
        } else {
            z11 = false;
            i12 = 0;
        }
        int i16 = -59652323;
        while (i12 < length) {
            int iM149712b = C36661c.m149712b(str.charAt(i12), i11);
            if (iM149712b < 0) {
                return null;
            }
            if ((i14 < i16 && (i16 != -59652323 || i14 < (i16 = i15 / i11))) || (i13 = i14 * i11) < i15 + iM149712b) {
                return null;
            }
            i14 = i13 - iM149712b;
            i12++;
        }
        return z11 ? Integer.valueOf(i14) : Integer.valueOf(-i14);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: r1 */
    public static Long m149845r1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m149846s1(str, 10);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: s1 */
    public static final Long m149846s1(@NotNull String str, int i11) {
        boolean z11;
        C35645f0.m144276p(str, "<this>");
        C36661c.m149711a(i11);
        int length = str.length();
        Long l11 = null;
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        int iM144280t = C35645f0.m144280t(cCharAt, 48);
        long j11 = C38398C.TIME_UNSET;
        if (iM144280t < 0) {
            z11 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                i12 = 1;
                z11 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j11 = Long.MIN_VALUE;
                i12 = 1;
            }
        } else {
            z11 = false;
        }
        long j12 = 0;
        long j13 = -256204778801521550L;
        while (i12 < length) {
            int iM149712b = C36661c.m149712b(str.charAt(i12), i11);
            if (iM149712b < 0) {
                return l11;
            }
            if (j12 < j13) {
                if (j13 != -256204778801521550L) {
                    return l11;
                }
                j13 = j11 / i11;
                if (j12 < j13) {
                    return l11;
                }
            }
            Long l12 = l11;
            int i13 = i12;
            long j14 = j12 * i11;
            long j15 = iM149712b;
            if (j14 < j11 + j15) {
                return l12;
            }
            j12 = j14 - j15;
            i12 = i13 + 1;
            l11 = l12;
        }
        return z11 ? Long.valueOf(j12) : Long.valueOf(-j12);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: t1 */
    public static final Short m149847t1(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m149848u1(str, 10);
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: u1 */
    public static final Short m149848u1(@NotNull String str, int i11) {
        int iIntValue;
        C35645f0.m144276p(str, "<this>");
        Integer numM149844q1 = m149844q1(str, i11);
        if (numM149844q1 == null || (iIntValue = numM149844q1.intValue()) < -32768 || iIntValue > 32767) {
            return null;
        }
        return Short.valueOf((short) iIntValue);
    }
}
