package kotlin.reflect;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.reflect.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36580t {

    /* renamed from: c */
    @NotNull
    public static final a f136299c = new a(null);

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public static final C36580t f136300d = new C36580t(null, null);

    /* renamed from: a */
    @Nullable
    public final KVariance f136301a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC36578r f136302b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C36580t m149248a(@NotNull InterfaceC36578r type) {
            C35645f0.m144276p(type, "type");
            return new C36580t(KVariance.f133776IN, type);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final C36580t m149249b(@NotNull InterfaceC36578r type) {
            C35645f0.m144276p(type, "type");
            return new C36580t(KVariance.OUT, type);
        }

        @NotNull
        /* renamed from: c */
        public final C36580t m149250c() {
            return C36580t.f136300d;
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: e */
        public final C36580t m149251e(@NotNull InterfaceC36578r type) {
            C35645f0.m144276p(type, "type");
            return new C36580t(KVariance.INVARIANT, type);
        }

        @InterfaceC36762y0
        /* renamed from: d */
        public static /* synthetic */ void m149247d() {
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36580t)) {
            return false;
        }
        C36580t c36580t = (C36580t) obj;
        return this.f136301a == c36580t.f136301a && C35645f0.m144267g(this.f136302b, c36580t.f136302b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.t$b */
    public static final /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136303a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.f133776IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f136303a = iArr;
        }
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: c */
    public static final C36580t m149238c(@NotNull InterfaceC36578r interfaceC36578r) {
        return f136299c.m149248a(interfaceC36578r);
    }

    /* renamed from: e */
    public static /* synthetic */ C36580t m149239e(C36580t c36580t, KVariance kVariance, InterfaceC36578r interfaceC36578r, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            kVariance = c36580t.f136301a;
        }
        if ((i11 & 2) != 0) {
            interfaceC36578r = c36580t.f136302b;
        }
        return c36580t.m149244d(kVariance, interfaceC36578r);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: f */
    public static final C36580t m149240f(@NotNull InterfaceC36578r interfaceC36578r) {
        return f136299c.m149249b(interfaceC36578r);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: i */
    public static final C36580t m149241i(@NotNull InterfaceC36578r interfaceC36578r) {
        return f136299c.m149251e(interfaceC36578r);
    }

    @Nullable
    /* renamed from: a */
    public final KVariance m149242a() {
        return this.f136301a;
    }

    @Nullable
    /* renamed from: b */
    public final InterfaceC36578r m149243b() {
        return this.f136302b;
    }

    @NotNull
    /* renamed from: d */
    public final C36580t m149244d(@Nullable KVariance kVariance, @Nullable InterfaceC36578r interfaceC36578r) {
        return new C36580t(kVariance, interfaceC36578r);
    }

    @Nullable
    /* renamed from: g */
    public final InterfaceC36578r m149245g() {
        return this.f136302b;
    }

    @Nullable
    /* renamed from: h */
    public final KVariance m149246h() {
        return this.f136301a;
    }

    public int hashCode() {
        KVariance kVariance = this.f136301a;
        int iHashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        InterfaceC36578r interfaceC36578r = this.f136302b;
        return iHashCode + (interfaceC36578r != null ? interfaceC36578r.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        KVariance kVariance = this.f136301a;
        int i11 = kVariance == null ? -1 : b.f136303a[kVariance.ordinal()];
        if (i11 == -1) {
            return "*";
        }
        if (i11 == 1) {
            return String.valueOf(this.f136302b);
        }
        if (i11 == 2) {
            return "in " + this.f136302b;
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + this.f136302b;
    }

    public C36580t(@Nullable KVariance kVariance, @Nullable InterfaceC36578r interfaceC36578r) {
        boolean z11;
        String str;
        this.f136301a = kVariance;
        this.f136302b = interfaceC36578r;
        if (kVariance == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 == (interfaceC36578r == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }
}
