package y50;

import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
/* renamed from: y50.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41555a0 extends C41581y implements InterfaceC41563g<C36760x1>, InterfaceC41574r<C36760x1> {

    /* renamed from: e */
    @NotNull
    public static final a f150959e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C41555a0 f150960f = new C41555a0(-1, 0, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.a0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41555a0 m168131a() {
            return C41555a0.f150960f;
        }
    }

    public /* synthetic */ C41555a0(long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12);
    }

    public C41555a0(long j11, long j12) {
        super(j11, j12, 1L, null);
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168127l(((C36760x1) comparable).m150980q0());
    }

    @Override // y50.C41581y
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41555a0)) {
            return false;
        }
        if (isEmpty() && ((C41555a0) obj).isEmpty()) {
            return true;
        }
        C41555a0 c41555a0 = (C41555a0) obj;
        return m168415d() == c41555a0.m168415d() && m168416h() == c41555a0.m168416h();
    }

    @Override // y50.C41581y
    @NotNull
    public String toString() {
        return ((Object) C36760x1.m150959l0(m168415d())) + ".." + ((Object) C36760x1.m150959l0(m168416h()));
    }

    @Override // y50.InterfaceC41574r
    /* renamed from: c */
    public /* bridge */ /* synthetic */ Comparable mo168126c() {
        return C36760x1.m150942b(m168128m());
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return C36760x1.m150942b(m168129o());
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return C36760x1.m150942b(m168130r());
    }

    @Override // y50.C41581y
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((int) C36760x1.m150955j(m168415d() ^ C36760x1.m150955j(m168415d() >>> 32))) * 31) + ((int) C36760x1.m150955j(m168416h() ^ C36760x1.m150955j(m168416h() >>> 32)));
    }

    @Override // y50.C41581y, y50.InterfaceC41563g
    public boolean isEmpty() {
        if (Long.compare(m168415d() ^ Long.MIN_VALUE, m168416h() ^ Long.MIN_VALUE) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean m168127l(long j11) {
        if (Long.compare(m168415d() ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0 && Long.compare(j11 ^ Long.MIN_VALUE, m168416h() ^ Long.MIN_VALUE) <= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public long m168128m() {
        if (m168416h() != -1) {
            return C36760x1.m150955j(m168416h() + C36760x1.m150955j(1 & 4294967295L));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    /* renamed from: o */
    public long m168129o() {
        return m168416h();
    }

    /* renamed from: r */
    public long m168130r() {
        return m168415d();
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35700o(message = "Can throw an exception when it's impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: n */
    public static /* synthetic */ void m168125n() {
    }
}
