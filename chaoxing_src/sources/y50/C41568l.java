package y50;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41568l extends C41566j implements InterfaceC41563g<Integer>, InterfaceC41574r<Integer> {

    /* renamed from: e */
    @NotNull
    public static final a f150983e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C41568l f150984f = new C41568l(1, 0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41568l m168215a() {
            return C41568l.f150984f;
        }
    }

    public C41568l(int i11, int i12) {
        super(i11, i12, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168211m(((Number) comparable).intValue());
    }

    @Override // y50.C41566j
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41568l)) {
            return false;
        }
        if (isEmpty() && ((C41568l) obj).isEmpty()) {
            return true;
        }
        C41568l c41568l = (C41568l) obj;
        return m168203d() == c41568l.m168203d() && m168204h() == c41568l.m168204h();
    }

    @Override // y50.C41566j
    @NotNull
    public String toString() {
        return m168203d() + ".." + m168204h();
    }

    @Override // y50.C41566j
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m168203d() * 31) + m168204h();
    }

    @Override // y50.C41566j, y50.InterfaceC41563g
    public boolean isEmpty() {
        if (m168203d() > m168204h()) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public boolean m168211m(int i11) {
        if (m168203d() <= i11 && i11 <= m168204h()) {
            return true;
        }
        return false;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer mo168126c() {
        if (m168204h() != Integer.MAX_VALUE) {
            return Integer.valueOf(m168204h() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer getEndInclusive() {
        return Integer.valueOf(m168204h());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer getStart() {
        return Integer.valueOf(m168203d());
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35700o(message = "Can throw an exception when it's impossible to represent the value with Int type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: o */
    public static /* synthetic */ void m168210o() {
    }
}
