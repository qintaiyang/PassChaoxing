package kotlin.jvm.internal;

import java.util.List;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35378g0;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.4")
@InterfaceC35673t0({"SMAP\nTypeParameterReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterReference.kt\nkotlin/jvm/internal/TypeParameterReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* renamed from: kotlin.jvm.internal.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35681x0 implements InterfaceC36579s {

    /* renamed from: f */
    @NotNull
    public static final a f133723f = new a(null);

    /* renamed from: a */
    @Nullable
    public final Object f133724a;

    /* renamed from: b */
    @NotNull
    public final String f133725b;

    /* renamed from: c */
    @NotNull
    public final KVariance f133726c;

    /* renamed from: d */
    public final boolean f133727d;

    /* renamed from: e */
    @Nullable
    public volatile List<? extends InterfaceC36578r> f133728e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.jvm.internal.x0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.jvm.internal.x0$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C42252a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f133729a;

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
                f133729a = iArr;
            }
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final String m144500a(@NotNull InterfaceC36579s typeParameter) {
            C35645f0.m144276p(typeParameter, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i11 = C42252a.f133729a[typeParameter.mo144499l().ordinal()];
            if (i11 == 1) {
                C35487h2 c35487h2 = C35487h2.f133515a;
            } else if (i11 == 2) {
                sb2.append("in ");
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                sb2.append("out ");
            }
            sb2.append(typeParameter.getName());
            return sb2.toString();
        }
    }

    public C35681x0(@Nullable Object obj, @NotNull String name, @NotNull KVariance variance, boolean z11) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(variance, "variance");
        this.f133724a = obj;
        this.f133725b = name;
        this.f133726c = variance;
        this.f133727d = z11;
    }

    /* renamed from: b */
    public final void m144497b(@NotNull List<? extends InterfaceC36578r> upperBounds) {
        C35645f0.m144276p(upperBounds, "upperBounds");
        if (this.f133728e == null) {
            this.f133728e = upperBounds;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C35681x0)) {
            return false;
        }
        C35681x0 c35681x0 = (C35681x0) obj;
        return C35645f0.m144267g(this.f133724a, c35681x0.f133724a) && C35645f0.m144267g(getName(), c35681x0.getName());
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    public String getName() {
        return this.f133725b;
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    public List<InterfaceC36578r> getUpperBounds() {
        List list = this.f133728e;
        if (list != null) {
            return list;
        }
        List<InterfaceC36578r> listM142517l = C35378g0.m142517l(C35661n0.m144349n(Object.class));
        this.f133728e = listM142517l;
        return listM142517l;
    }

    public int hashCode() {
        Object obj = this.f133724a;
        return ((obj != null ? obj.hashCode() : 0) * 31) + getName().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC36579s
    /* renamed from: j */
    public boolean mo144498j() {
        return this.f133727d;
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    /* renamed from: l */
    public KVariance mo144499l() {
        return this.f133726c;
    }

    @NotNull
    public String toString() {
        return f133723f.m144500a(this);
    }

    /* renamed from: a */
    public static /* synthetic */ void m144496a() {
    }
}
