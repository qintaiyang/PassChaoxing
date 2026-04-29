package kotlin.collections;

import kotlin.C35467d2;
import kotlin.C35471e2;
import kotlin.C35708q1;
import kotlin.C36744u1;
import kotlin.C36763y1;
import kotlin.InterfaceC36755w;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35342a2 {
    @InterfaceC36755w
    /* renamed from: a */
    public static final int m142412a(long[] jArr, int i11, int i12) {
        long jM150988o = C36763y1.m150988o(jArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (Long.compare(C36763y1.m150988o(jArr, i11) ^ Long.MIN_VALUE, jM150988o ^ Long.MIN_VALUE) < 0) {
                i11++;
            }
            while (Long.compare(C36763y1.m150988o(jArr, i12) ^ Long.MIN_VALUE, jM150988o ^ Long.MIN_VALUE) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                long jM150988o2 = C36763y1.m150988o(jArr, i11);
                C36763y1.m150994y(jArr, i11, C36763y1.m150988o(jArr, i12));
                C36763y1.m150994y(jArr, i12, jM150988o2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @InterfaceC36755w
    /* renamed from: b */
    public static final int m142413b(byte[] bArr, int i11, int i12) {
        int i13;
        byte bM144735o = C35708q1.m144735o(bArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (true) {
                i13 = bM144735o & 255;
                if (C35645f0.m144280t(C35708q1.m144735o(bArr, i11) & 255, i13) >= 0) {
                    break;
                }
                i11++;
            }
            while (C35645f0.m144280t(C35708q1.m144735o(bArr, i12) & 255, i13) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                byte bM144735o2 = C35708q1.m144735o(bArr, i11);
                C35708q1.m144741y(bArr, i11, C35708q1.m144735o(bArr, i12));
                C35708q1.m144741y(bArr, i12, bM144735o2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @InterfaceC36755w
    /* renamed from: c */
    public static final int m142414c(short[] sArr, int i11, int i12) {
        int i13;
        short sM143636o = C35471e2.m143636o(sArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (true) {
                int iM143636o = C35471e2.m143636o(sArr, i11) & C35467d2.f133506d;
                i13 = sM143636o & C35467d2.f133506d;
                if (C35645f0.m144280t(iM143636o, i13) >= 0) {
                    break;
                }
                i11++;
            }
            while (C35645f0.m144280t(C35471e2.m143636o(sArr, i12) & C35467d2.f133506d, i13) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                short sM143636o2 = C35471e2.m143636o(sArr, i11);
                C35471e2.m143642y(sArr, i11, C35471e2.m143636o(sArr, i12));
                C35471e2.m143642y(sArr, i12, sM143636o2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @InterfaceC36755w
    /* renamed from: d */
    public static final int m142415d(int[] iArr, int i11, int i12) {
        int iM150847o = C36744u1.m150847o(iArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (Integer.compare(C36744u1.m150847o(iArr, i11) ^ Integer.MIN_VALUE, iM150847o ^ Integer.MIN_VALUE) < 0) {
                i11++;
            }
            while (Integer.compare(C36744u1.m150847o(iArr, i12) ^ Integer.MIN_VALUE, iM150847o ^ Integer.MIN_VALUE) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                int iM150847o2 = C36744u1.m150847o(iArr, i11);
                C36744u1.m150853y(iArr, i11, C36744u1.m150847o(iArr, i12));
                C36744u1.m150853y(iArr, i12, iM150847o2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @InterfaceC36755w
    /* renamed from: i */
    public static final void m142420i(@NotNull long[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        m142416e(array, i11, i12 - 1);
    }

    @InterfaceC36755w
    /* renamed from: j */
    public static final void m142421j(@NotNull byte[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        m142417f(array, i11, i12 - 1);
    }

    @InterfaceC36755w
    /* renamed from: k */
    public static final void m142422k(@NotNull short[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        m142418g(array, i11, i12 - 1);
    }

    @InterfaceC36755w
    /* renamed from: l */
    public static final void m142423l(@NotNull int[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        m142419h(array, i11, i12 - 1);
    }

    @InterfaceC36755w
    /* renamed from: e */
    public static final void m142416e(long[] jArr, int i11, int i12) {
        int iM142412a = m142412a(jArr, i11, i12);
        int i13 = iM142412a - 1;
        if (i11 < i13) {
            m142416e(jArr, i11, i13);
        }
        if (iM142412a < i12) {
            m142416e(jArr, iM142412a, i12);
        }
    }

    @InterfaceC36755w
    /* renamed from: f */
    public static final void m142417f(byte[] bArr, int i11, int i12) {
        int iM142413b = m142413b(bArr, i11, i12);
        int i13 = iM142413b - 1;
        if (i11 < i13) {
            m142417f(bArr, i11, i13);
        }
        if (iM142413b < i12) {
            m142417f(bArr, iM142413b, i12);
        }
    }

    @InterfaceC36755w
    /* renamed from: g */
    public static final void m142418g(short[] sArr, int i11, int i12) {
        int iM142414c = m142414c(sArr, i11, i12);
        int i13 = iM142414c - 1;
        if (i11 < i13) {
            m142418g(sArr, i11, i13);
        }
        if (iM142414c < i12) {
            m142418g(sArr, iM142414c, i12);
        }
    }

    @InterfaceC36755w
    /* renamed from: h */
    public static final void m142419h(int[] iArr, int i11, int i12) {
        int iM142415d = m142415d(iArr, i11, i12);
        int i13 = iM142415d - 1;
        if (i11 < i13) {
            m142419h(iArr, i11, i13);
        }
        if (iM142415d < i12) {
            m142419h(iArr, iM142415d, i12);
        }
    }
}
