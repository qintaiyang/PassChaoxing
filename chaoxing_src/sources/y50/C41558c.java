package y50;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41558c extends C41554a implements InterfaceC41563g<Character>, InterfaceC41574r<Character> {

    /* renamed from: e */
    @NotNull
    public static final a f150965e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C41558c f150966f = new C41558c(1, 0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41558c m168139a() {
            return C41558c.f150966f;
        }
    }

    public C41558c(char c11, char c12) {
        super(c11, c12, 1);
    }

    @Override // y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168135m(((Character) comparable).charValue());
    }

    @Override // y50.C41554a
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41558c)) {
            return false;
        }
        if (isEmpty() && ((C41558c) obj).isEmpty()) {
            return true;
        }
        C41558c c41558c = (C41558c) obj;
        return m168119d() == c41558c.m168119d() && m168120h() == c41558c.m168120h();
    }

    @Override // y50.C41554a
    @NotNull
    public String toString() {
        return m168119d() + ".." + m168120h();
    }

    @Override // y50.C41554a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m168119d() * 31) + m168120h();
    }

    @Override // y50.C41554a, y50.InterfaceC41563g
    public boolean isEmpty() {
        if (C35645f0.m144280t(m168119d(), m168120h()) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public boolean m168135m(char c11) {
        if (C35645f0.m144280t(m168119d(), c11) <= 0 && C35645f0.m144280t(c11, m168120h()) <= 0) {
            return true;
        }
        return false;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Character mo168126c() {
        if (m168120h() != 65535) {
            return Character.valueOf((char) (m168120h() + 1));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Character getEndInclusive() {
        return Character.valueOf(m168120h());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Character getStart() {
        return Character.valueOf(m168119d());
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @InterfaceC35700o(message = "Can throw an exception when it's impossible to represent the value with Char type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: o */
    public static /* synthetic */ void m168134o() {
    }
}
