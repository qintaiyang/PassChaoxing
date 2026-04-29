package j50;

import kotlin.InterfaceC36762y0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j50.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35072o {
    /* renamed from: e */
    public static final int m139120e(int i11, int i12) {
        int i13 = i11 % i12;
        return i13 >= 0 ? i13 : i13 + i12;
    }

    /* renamed from: f */
    public static final long m139121f(long j11, long j12) {
        long j13 = j11 % j12;
        return j13 >= 0 ? j13 : j13 + j12;
    }

    @InterfaceC36762y0
    /* renamed from: c */
    public static final int m139118c(int i11, int i12, int i13) {
        if (i13 > 0) {
            if (i11 < i12) {
                return i12 - m139116a(i12, i11, i13);
            }
        } else {
            if (i13 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i11 > i12) {
                return i12 + m139116a(i11, i12, -i13);
            }
        }
        return i12;
    }

    @InterfaceC36762y0
    /* renamed from: d */
    public static final long m139119d(long j11, long j12, long j13) {
        if (j13 > 0) {
            return j11 >= j12 ? j12 : j12 - m139117b(j12, j11, j13);
        }
        if (j13 < 0) {
            return j11 <= j12 ? j12 : j12 + m139117b(j11, j12, -j13);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: a */
    public static final int m139116a(int i11, int i12, int i13) {
        return m139120e(m139120e(i11, i13) - m139120e(i12, i13), i13);
    }

    /* renamed from: b */
    public static final long m139117b(long j11, long j12, long j13) {
        return m139121f(m139121f(j11, j13) - m139121f(j12, j13), j13);
    }
}
