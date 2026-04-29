package j50;

import kotlin.C35696m1;
import kotlin.C35699n1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j50.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35077t {
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: c */
    public static final long m139125c(long j11, long j12, long j13) {
        if (j13 > 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) >= 0 ? j12 : C36760x1.m150955j(j12 - m139124b(j12, j11, C36760x1.m150955j(j13)));
        }
        if (j13 < 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) <= 0 ? j12 : C36760x1.m150955j(j12 + m139124b(j11, j12, C36760x1.m150955j(-j13)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: d */
    public static final int m139126d(int i11, int i12, int i13) {
        if (i13 > 0) {
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) < 0) {
                return C36649t1.m149667j(i12 - m139123a(i12, i11, C36649t1.m149667j(i13)));
            }
        } else {
            if (i13 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) > 0) {
                return C36649t1.m149667j(i12 + m139123a(i11, i12, C36649t1.m149667j(-i13)));
            }
        }
        return i12;
    }

    /* renamed from: a */
    public static final int m139123a(int i11, int i12, int i13) {
        int iM144585a = C35696m1.m144585a(i11, i13);
        int iM144585a2 = C35696m1.m144585a(i12, i13);
        int iCompare = Integer.compare(iM144585a ^ Integer.MIN_VALUE, iM144585a2 ^ Integer.MIN_VALUE);
        int iM149667j = C36649t1.m149667j(iM144585a - iM144585a2);
        if (iCompare >= 0) {
            return iM149667j;
        }
        return C36649t1.m149667j(iM149667j + i13);
    }

    /* renamed from: b */
    public static final long m139124b(long j11, long j12, long j13) {
        long jM144627a = C35699n1.m144627a(j11, j13);
        long jM144627a2 = C35699n1.m144627a(j12, j13);
        int iCompare = Long.compare(jM144627a ^ Long.MIN_VALUE, jM144627a2 ^ Long.MIN_VALUE);
        long jM150955j = C36760x1.m150955j(jM144627a - jM144627a2);
        if (iCompare >= 0) {
            return jM150955j;
        }
        return C36760x1.m150955j(jM150955j + j13);
    }
}
