package kotlin.time;

import androidx.collection.C0990a;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.C35645f0;
import kotlin.time.InterfaceC36722g;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38923h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36717d0 {

    /* renamed from: a */
    @NotNull
    public static final a f136600a = a.f136601a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.d0$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f136601a = new a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.d0$b */
    public static final class b implements c {

        /* renamed from: b */
        @NotNull
        public static final b f136602b = new b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC38923h
        @InterfaceC35332b1(version = "1.9")
        @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
        /* renamed from: kotlin.time.d0$b$a */
        public static final class a implements InterfaceC36722g {

            /* renamed from: a */
            public final long f136603a;

            @Override // kotlin.time.InterfaceC36722g, kotlin.time.InterfaceC36715c0
            /* renamed from: f */
            public /* bridge */ /* synthetic */ InterfaceC36722g mo150581f(long j11) {
                return m150605d(m150621u(j11));
            }

            @Override // kotlin.time.InterfaceC36722g, kotlin.time.InterfaceC36715c0
            /* renamed from: g */
            public /* bridge */ /* synthetic */ InterfaceC36722g mo150582g(long j11) {
                return m150605d(m150620r(j11));
            }

            /* renamed from: d */
            public static final /* synthetic */ a m150605d(long j11) {
                return new a(j11);
            }

            /* renamed from: h */
            public static int m150607h(long j11, @NotNull InterfaceC36722g other) {
                C35645f0.m144276p(other, "other");
                return m150605d(j11).compareTo(other);
            }

            /* renamed from: j */
            public static long m150609j(long j11) {
                return C36711a0.f136589b.m150587d(j11);
            }

            /* renamed from: k */
            public static boolean m150610k(long j11, Object obj) {
                return (obj instanceof a) && j11 == ((a) obj).m150622x();
            }

            /* renamed from: m */
            public static final boolean m150611m(long j11, long j12) {
                return j11 == j12;
            }

            /* renamed from: q */
            public static final long m150615q(long j11, long j12) {
                return C36711a0.f136589b.m150586c(j11, j12);
            }

            /* renamed from: s */
            public static long m150616s(long j11, long j12) {
                return C36711a0.f136589b.m150585b(j11, C36723h.m150687n0(j12));
            }

            /* renamed from: t */
            public static long m150617t(long j11, @NotNull InterfaceC36722g other) {
                C35645f0.m144276p(other, "other");
                if (other instanceof a) {
                    return m150615q(j11, ((a) other).m150622x());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m150619w(j11)) + " and " + other);
            }

            /* renamed from: v */
            public static long m150618v(long j11, long j12) {
                return C36711a0.f136589b.m150585b(j11, j12);
            }

            /* renamed from: w */
            public static String m150619w(long j11) {
                return "ValueTimeMark(reading=" + j11 + ')';
            }

            @Override // kotlin.time.InterfaceC36715c0
            /* renamed from: a */
            public long mo150578a() {
                return m150609j(this.f136603a);
            }

            @Override // kotlin.time.InterfaceC36715c0
            /* renamed from: b */
            public boolean mo150579b() {
                return m150612n(this.f136603a);
            }

            @Override // kotlin.time.InterfaceC36715c0
            /* renamed from: c */
            public boolean mo150580c() {
                return m150613o(this.f136603a);
            }

            @Override // kotlin.time.InterfaceC36722g
            public boolean equals(Object obj) {
                return m150610k(this.f136603a, obj);
            }

            @Override // kotlin.time.InterfaceC36715c0
            /* renamed from: f */
            public /* bridge */ /* synthetic */ InterfaceC36715c0 mo150581f(long j11) {
                return m150605d(m150621u(j11));
            }

            @Override // kotlin.time.InterfaceC36715c0
            /* renamed from: g */
            public /* bridge */ /* synthetic */ InterfaceC36715c0 mo150582g(long j11) {
                return m150605d(m150620r(j11));
            }

            @Override // kotlin.time.InterfaceC36722g
            public int hashCode() {
                return m150614p(this.f136603a);
            }

            @Override // kotlin.time.InterfaceC36722g
            /* renamed from: l */
            public long mo150583l(@NotNull InterfaceC36722g other) {
                C35645f0.m144276p(other, "other");
                return m150617t(this.f136603a, other);
            }

            /* renamed from: r */
            public long m150620r(long j11) {
                return m150616s(this.f136603a, j11);
            }

            public String toString() {
                return m150619w(this.f136603a);
            }

            /* renamed from: u */
            public long m150621u(long j11) {
                return m150618v(this.f136603a, j11);
            }

            /* renamed from: x */
            public final /* synthetic */ long m150622x() {
                return this.f136603a;
            }

            public /* synthetic */ a(long j11) {
                this.f136603a = j11;
            }

            /* renamed from: e */
            public static final int m150606e(long j11, long j12) {
                return C36723h.m150679j(m150615q(j11, j12), C36723h.f136619b.m150733T());
            }

            /* renamed from: n */
            public static boolean m150612n(long j11) {
                return C36723h.m150659V(m150609j(j11));
            }

            /* renamed from: o */
            public static boolean m150613o(long j11) {
                return !C36723h.m150659V(m150609j(j11));
            }

            /* renamed from: p */
            public static int m150614p(long j11) {
                return C0990a.m1535a(j11);
            }

            @Override // java.lang.Comparable
            /* renamed from: Q, reason: merged with bridge method [inline-methods] */
            public int compareTo(@NotNull InterfaceC36722g interfaceC36722g) {
                return InterfaceC36722g.a.m150640a(this, interfaceC36722g);
            }

            /* renamed from: i */
            public static long m150608i(long j11) {
                return j11;
            }
        }

        @Override // kotlin.time.InterfaceC36717d0.c, kotlin.time.InterfaceC36717d0
        /* renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC36722g mo150574a() {
            return a.m150605d(m150604b());
        }

        @Override // kotlin.time.InterfaceC36717d0
        /* renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC36715c0 mo150574a() {
            return a.m150605d(m150604b());
        }

        /* renamed from: b */
        public long m150604b() {
            return C36711a0.f136589b.m150588e();
        }

        @NotNull
        public String toString() {
            return C36711a0.f136589b.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    /* renamed from: kotlin.time.d0$c */
    public interface c extends InterfaceC36717d0 {
        @Override // kotlin.time.InterfaceC36717d0
        @NotNull
        /* renamed from: a */
        InterfaceC36722g mo150574a();
    }

    @NotNull
    /* renamed from: a */
    InterfaceC36715c0 mo150574a();
}
