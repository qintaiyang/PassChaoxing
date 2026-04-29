package c50;

import j50.InterfaceC35063f;
import kotlin.C35467d2;
import kotlin.C35471e2;
import kotlin.C35708q1;
import kotlin.C36744u1;
import kotlin.C36763y1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36755w;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3139n {
    @InterfaceC35332b1(version = "1.5")
    /* renamed from: c */
    public static final byte m5252c(byte b11, byte b12) {
        return C35645f0.m144280t(b11 & 255, b12 & 255) >= 0 ? b11 : b12;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: d */
    public static final int m5253d(int i11, @NotNull int... other) {
        C35645f0.m144276p(other, "other");
        int iM150848s = C36744u1.m150848s(other);
        for (int i12 = 0; i12 < iM150848s; i12++) {
            i11 = m5251b(i11, C36744u1.m150847o(other, i12));
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: e */
    public static final long m5254e(long j11, @NotNull long... other) {
        C35645f0.m144276p(other, "other");
        int iM150989s = C36763y1.m150989s(other);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            j11 = m5259j(j11, C36763y1.m150988o(other, i11));
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: h */
    public static final byte m5257h(byte b11, @NotNull byte... other) {
        C35645f0.m144276p(other, "other");
        int iM144736s = C35708q1.m144736s(other);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            b11 = m5252c(b11, C35708q1.m144735o(other, i11));
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: l */
    public static final short m5261l(short s11, @NotNull short... other) {
        C35645f0.m144276p(other, "other");
        int iM143637s = C35471e2.m143637s(other);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            s11 = m5250a(s11, C35471e2.m143636o(other, i11));
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: o */
    public static final byte m5264o(byte b11, byte b12) {
        return C35645f0.m144280t(b11 & 255, b12 & 255) <= 0 ? b11 : b12;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: p */
    public static final int m5265p(int i11, @NotNull int... other) {
        C35645f0.m144276p(other, "other");
        int iM150848s = C36744u1.m150848s(other);
        for (int i12 = 0; i12 < iM150848s; i12++) {
            i11 = m5263n(i11, C36744u1.m150847o(other, i12));
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: q */
    public static final long m5266q(long j11, @NotNull long... other) {
        C35645f0.m144276p(other, "other");
        int iM150989s = C36763y1.m150989s(other);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            j11 = m5271v(j11, C36763y1.m150988o(other, i11));
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: t */
    public static final byte m5269t(byte b11, @NotNull byte... other) {
        C35645f0.m144276p(other, "other");
        int iM144736s = C35708q1.m144736s(other);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            b11 = m5264o(b11, C35708q1.m144735o(other, i11));
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    /* renamed from: x */
    public static final short m5273x(short s11, @NotNull short... other) {
        C35645f0.m144276p(other, "other");
        int iM143637s = C35471e2.m143637s(other);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            s11 = m5262m(s11, C35471e2.m143636o(other, i11));
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: a */
    public static final short m5250a(short s11, short s12) {
        if (C35645f0.m144280t(s11 & C35467d2.f133506d, 65535 & s12) >= 0) {
            return s11;
        }
        return s12;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: b */
    public static int m5251b(int i11, int i12) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) >= 0) {
            return i11;
        }
        return i12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: f */
    public static final short m5255f(short s11, short s12, short s13) {
        return m5250a(s11, m5250a(s12, s13));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: g */
    public static final int m5256g(int i11, int i12, int i13) {
        return m5251b(i11, m5251b(i12, i13));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: i */
    public static final byte m5258i(byte b11, byte b12, byte b13) {
        return m5252c(b11, m5252c(b12, b13));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: j */
    public static long m5259j(long j11, long j12) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) >= 0) {
            return j11;
        }
        return j12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: k */
    public static final long m5260k(long j11, long j12, long j13) {
        return m5259j(j11, m5259j(j12, j13));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: m */
    public static final short m5262m(short s11, short s12) {
        if (C35645f0.m144280t(s11 & C35467d2.f133506d, 65535 & s12) <= 0) {
            return s11;
        }
        return s12;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: n */
    public static int m5263n(int i11, int i12) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) <= 0) {
            return i11;
        }
        return i12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: r */
    public static final short m5267r(short s11, short s12, short s13) {
        return m5262m(s11, m5262m(s12, s13));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: s */
    public static final int m5268s(int i11, int i12, int i13) {
        return m5263n(i11, m5263n(i12, i13));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: u */
    public static final byte m5270u(byte b11, byte b12, byte b13) {
        return m5264o(b11, m5264o(b12, b13));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: v */
    public static long m5271v(long j11, long j12) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) <= 0) {
            return j11;
        }
        return j12;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w */
    public static final long m5272w(long j11, long j12, long j13) {
        return m5271v(j11, m5271v(j12, j13));
    }
}
