package y50;

import kotlin.C36649t1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
/* renamed from: y50.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41580x extends C41578v implements InterfaceC41563g<C36649t1>, InterfaceC41574r<C36649t1> {

    /* renamed from: e */
    @NotNull
    public static final a f151007e;

    /* renamed from: f */
    @NotNull
    public static final C41580x f151008f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41580x m168414a() {
            return C41580x.f151008f;
        }
    }

    public /* synthetic */ C41580x(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f151007e = new a(defaultConstructorMarker);
        f151008f = new C41580x(-1, 0, defaultConstructorMarker);
    }

    public C41580x(int i11, int i12) {
        super(i11, i12, 1, null);
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168410l(((C36649t1) comparable).m149692q0());
    }

    @Override // y50.C41578v
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41580x)) {
            return false;
        }
        if (isEmpty() && ((C41580x) obj).isEmpty()) {
            return true;
        }
        C41580x c41580x = (C41580x) obj;
        return m168403d() == c41580x.m168403d() && m168404h() == c41580x.m168404h();
    }

    @Override // y50.C41578v
    @NotNull
    public String toString() {
        return ((Object) C36649t1.m149671l0(m168403d())) + ".." + ((Object) C36649t1.m149671l0(m168404h()));
    }

    @Override // y50.InterfaceC41574r
    /* renamed from: c */
    public /* bridge */ /* synthetic */ Comparable mo168126c() {
        return C36649t1.m149654b(m168411m());
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return C36649t1.m149654b(m168412o());
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return C36649t1.m149654b(m168413r());
    }

    @Override // y50.C41578v
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m168403d() * 31) + m168404h();
    }

    @Override // y50.C41578v, y50.InterfaceC41563g
    public boolean isEmpty() {
        if (Integer.compare(m168403d() ^ Integer.MIN_VALUE, m168404h() ^ Integer.MIN_VALUE) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean m168410l(int i11) {
        if (Integer.compare(m168403d() ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) <= 0 && Integer.compare(i11 ^ Integer.MIN_VALUE, m168404h() ^ Integer.MIN_VALUE) <= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public int m168411m() {
        if (m168404h() != -1) {
            return C36649t1.m149667j(m168404h() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    /* renamed from: o */
    public int m168412o() {
        return m168404h();
    }

    /* renamed from: r */
    public int m168413r() {
        return m168403d();
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35700o(message = "Can throw an exception when it's impossible to represent the value with UInt type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: n */
    public static /* synthetic */ void m168409n() {
    }
}
