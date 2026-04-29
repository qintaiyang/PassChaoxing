package kotlin.random;

import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import y50.C41568l;
import y50.C41571o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/RandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
/* renamed from: kotlin.random.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35718d {
    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: a */
    public static final Random m144755a(int i11) {
        return new XorWowRandom(i11, i11 >> 31);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: b */
    public static final Random m144756b(long j11) {
        return new XorWowRandom((int) j11, (int) (j11 >> 32));
    }

    @NotNull
    /* renamed from: c */
    public static final String m144757c(@NotNull Object from, @NotNull Object until) {
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* renamed from: d */
    public static final void m144758d(double d11, double d12) {
        if (d12 <= d11) {
            throw new IllegalArgumentException(m144757c(Double.valueOf(d11), Double.valueOf(d12)).toString());
        }
    }

    /* renamed from: e */
    public static final void m144759e(int i11, int i12) {
        if (i12 <= i11) {
            throw new IllegalArgumentException(m144757c(Integer.valueOf(i11), Integer.valueOf(i12)).toString());
        }
    }

    /* renamed from: f */
    public static final void m144760f(long j11, long j12) {
        if (j12 <= j11) {
            throw new IllegalArgumentException(m144757c(Long.valueOf(j11), Long.valueOf(j12)).toString());
        }
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: h */
    public static final int m144762h(@NotNull Random random, @NotNull C41568l range) {
        C35645f0.m144276p(random, "<this>");
        C35645f0.m144276p(range, "range");
        if (!range.isEmpty()) {
            return range.m168204h() < Integer.MAX_VALUE ? random.nextInt(range.m168203d(), range.m168204h() + 1) : range.m168203d() > Integer.MIN_VALUE ? random.nextInt(range.m168203d() - 1, range.m168204h()) + 1 : random.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: i */
    public static final long m144763i(@NotNull Random random, @NotNull C41571o range) {
        C35645f0.m144276p(random, "<this>");
        C35645f0.m144276p(range, "range");
        if (!range.isEmpty()) {
            return range.m168217h() < Long.MAX_VALUE ? random.nextLong(range.m168216d(), range.m168217h() + 1) : range.m168216d() > Long.MIN_VALUE ? random.nextLong(range.m168216d() - 1, range.m168217h()) + 1 : random.nextLong();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    /* renamed from: j */
    public static final int m144764j(int i11, int i12) {
        return (i11 >>> (32 - i12)) & ((-i12) >> 31);
    }

    /* renamed from: g */
    public static final int m144761g(int i11) {
        return 31 - Integer.numberOfLeadingZeros(i11);
    }
}
