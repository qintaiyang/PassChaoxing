package y50;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41571o extends C41569m implements InterfaceC41563g<Long>, InterfaceC41574r<Long> {

    /* renamed from: e */
    @NotNull
    public static final a f150993e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C41571o f150994f = new C41571o(1, 0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41571o m168228a() {
            return C41571o.f150994f;
        }
    }

    public C41571o(long j11, long j12) {
        super(j11, j12, 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168224m(((Number) comparable).longValue());
    }

    @Override // y50.C41569m
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41571o)) {
            return false;
        }
        if (isEmpty() && ((C41571o) obj).isEmpty()) {
            return true;
        }
        C41571o c41571o = (C41571o) obj;
        return m168216d() == c41571o.m168216d() && m168217h() == c41571o.m168217h();
    }

    @Override // y50.C41569m
    @NotNull
    public String toString() {
        return m168216d() + ".." + m168217h();
    }

    @Override // y50.C41569m
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((31 * (m168216d() ^ (m168216d() >>> 32))) + (m168217h() ^ (m168217h() >>> 32)));
    }

    @Override // y50.C41569m, y50.InterfaceC41563g
    public boolean isEmpty() {
        if (m168216d() > m168217h()) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public boolean m168224m(long j11) {
        if (m168216d() <= j11 && j11 <= m168217h()) {
            return true;
        }
        return false;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long mo168126c() {
        if (m168217h() != Long.MAX_VALUE) {
            return Long.valueOf(m168217h() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long getEndInclusive() {
        return Long.valueOf(m168217h());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Long getStart() {
        return Long.valueOf(m168216d());
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35700o(message = "Can throw an exception when it's impossible to represent the value with Long type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: o */
    public static /* synthetic */ void m168223o() {
    }
}
