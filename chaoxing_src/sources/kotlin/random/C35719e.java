package kotlin.random;

import kotlin.C35708q1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36755w;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import y50.C41555a0;
import y50.C41580x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nURandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URandom.kt\nkotlin/random/URandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* renamed from: kotlin.random.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35719e {
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: c */
    public static final byte[] m144767c(@NotNull Random random, int i11) {
        C35645f0.m144276p(random, "<this>");
        return C35708q1.m144730h(random.nextBytes(i11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: d */
    public static final byte[] m144768d(@NotNull Random nextUBytes, @NotNull byte[] array) {
        C35645f0.m144276p(nextUBytes, "$this$nextUBytes");
        C35645f0.m144276p(array, "array");
        nextUBytes.nextBytes(array);
        return array;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: e */
    public static final byte[] m144769e(@NotNull Random nextUBytes, @NotNull byte[] array, int i11, int i12) {
        C35645f0.m144276p(nextUBytes, "$this$nextUBytes");
        C35645f0.m144276p(array, "array");
        nextUBytes.nextBytes(array, i11, i12);
        return array;
    }

    /* renamed from: f */
    public static /* synthetic */ byte[] m144770f(Random random, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C35708q1.m144736s(bArr);
        }
        return m144769e(random, bArr, i11, i12);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: g */
    public static final int m144771g(@NotNull Random random) {
        C35645f0.m144276p(random, "<this>");
        return C36649t1.m149667j(random.nextInt());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: h */
    public static final int m144772h(@NotNull Random random, @NotNull C41580x range) {
        C35645f0.m144276p(random, "<this>");
        C35645f0.m144276p(range, "range");
        if (!range.isEmpty()) {
            return Integer.compare(range.m168404h() ^ Integer.MIN_VALUE, (-1) ^ Integer.MIN_VALUE) < 0 ? m144773i(random, range.m168403d(), C36649t1.m149667j(range.m168404h() + 1)) : Integer.compare(range.m168403d() ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) > 0 ? C36649t1.m149667j(m144773i(random, C36649t1.m149667j(range.m168403d() - 1), range.m168404h()) + 1) : m144771g(random);
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: i */
    public static final int m144773i(@NotNull Random nextUInt, int i11, int i12) {
        C35645f0.m144276p(nextUInt, "$this$nextUInt");
        m144765a(i11, i12);
        return C36649t1.m149667j(nextUInt.nextInt(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: j */
    public static final int m144774j(@NotNull Random nextUInt, int i11) {
        C35645f0.m144276p(nextUInt, "$this$nextUInt");
        return m144773i(nextUInt, 0, i11);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: k */
    public static final long m144775k(@NotNull Random random) {
        C35645f0.m144276p(random, "<this>");
        return C36760x1.m150955j(random.nextLong());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: l */
    public static final long m144776l(@NotNull Random random, @NotNull C41555a0 range) {
        C35645f0.m144276p(random, "<this>");
        C35645f0.m144276p(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        if (Long.compare(range.m168416h() ^ Long.MIN_VALUE, (-1) ^ Long.MIN_VALUE) < 0) {
            return m144778n(random, range.m168415d(), C36760x1.m150955j(range.m168416h() + C36760x1.m150955j(4294967295L & 1)));
        }
        if (Long.compare(range.m168415d() ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0) {
            return m144775k(random);
        }
        long j11 = 4294967295L & 1;
        return C36760x1.m150955j(m144778n(random, C36760x1.m150955j(range.m168415d() - C36760x1.m150955j(j11)), range.m168416h()) + C36760x1.m150955j(j11));
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: m */
    public static final long m144777m(@NotNull Random nextULong, long j11) {
        C35645f0.m144276p(nextULong, "$this$nextULong");
        return m144778n(nextULong, 0L, j11);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: n */
    public static final long m144778n(@NotNull Random nextULong, long j11, long j12) {
        C35645f0.m144276p(nextULong, "$this$nextULong");
        m144766b(j11, j12);
        return C36760x1.m150955j(nextULong.nextLong(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE);
    }

    /* renamed from: a */
    public static final void m144765a(int i11, int i12) {
        if (Integer.compare(i12 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) > 0) {
        } else {
            throw new IllegalArgumentException(C35718d.m144757c(C36649t1.m149654b(i11), C36649t1.m149654b(i12)).toString());
        }
    }

    /* renamed from: b */
    public static final void m144766b(long j11, long j12) {
        if (Long.compare(j12 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) > 0) {
        } else {
            throw new IllegalArgumentException(C35718d.m144757c(C36760x1.m150942b(j11), C36760x1.m150942b(j12)).toString());
        }
    }
}
