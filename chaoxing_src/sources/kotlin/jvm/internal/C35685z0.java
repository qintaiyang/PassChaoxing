package kotlin.jvm.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.4")
/* renamed from: kotlin.jvm.internal.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35685z0 implements InterfaceC36578r {

    /* renamed from: e */
    @NotNull
    public static final a f133740e = new a(null);

    /* renamed from: f */
    public static final int f133741f = 1;

    /* renamed from: g */
    public static final int f133742g = 2;

    /* renamed from: h */
    public static final int f133743h = 4;

    /* renamed from: a */
    @NotNull
    public final InterfaceC35736g f133744a;

    /* renamed from: b */
    @NotNull
    public final List<C36580t> f133745b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC36578r f133746c;

    /* renamed from: d */
    public final int f133747d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.jvm.internal.z0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @InterfaceC35332b1(version = "1.6")
    public C35685z0(@NotNull InterfaceC35736g classifier, @NotNull List<C36580t> arguments, @Nullable InterfaceC36578r interfaceC36578r, int i11) {
        C35645f0.m144276p(classifier, "classifier");
        C35645f0.m144276p(arguments, "arguments");
        this.f133744a = classifier;
        this.f133745b = arguments;
        this.f133746c = interfaceC36578r;
        this.f133747d = i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.jvm.internal.z0$b */
    public static final /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133748a;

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
            f133748a = iArr;
        }
    }

    /* renamed from: j */
    public static final CharSequence m144517j(C35685z0 c35685z0, C36580t it) {
        C35645f0.m144276p(it, "it");
        return c35685z0.m144520d(it);
    }

    @Override // kotlin.reflect.InterfaceC36578r
    /* renamed from: e */
    public boolean mo144521e() {
        return (this.f133747d & 1) != 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C35685z0)) {
            return false;
        }
        C35685z0 c35685z0 = (C35685z0) obj;
        return C35645f0.m144267g(mo144524n(), c35685z0.mo144524n()) && C35645f0.m144267g(getArguments(), c35685z0.getArguments()) && C35645f0.m144267g(this.f133746c, c35685z0.f133746c) && this.f133747d == c35685z0.f133747d;
    }

    @Override // kotlin.reflect.InterfaceC36578r
    @NotNull
    public List<C36580t> getArguments() {
        return this.f133745b;
    }

    /* renamed from: l */
    public final String m144523l(Class<?> cls) {
        return C35645f0.m144267g(cls, boolean[].class) ? "kotlin.BooleanArray" : C35645f0.m144267g(cls, char[].class) ? "kotlin.CharArray" : C35645f0.m144267g(cls, byte[].class) ? "kotlin.ByteArray" : C35645f0.m144267g(cls, short[].class) ? "kotlin.ShortArray" : C35645f0.m144267g(cls, int[].class) ? "kotlin.IntArray" : C35645f0.m144267g(cls, float[].class) ? "kotlin.FloatArray" : C35645f0.m144267g(cls, long[].class) ? "kotlin.LongArray" : C35645f0.m144267g(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Override // kotlin.reflect.InterfaceC36578r
    @NotNull
    /* renamed from: n */
    public InterfaceC35736g mo144524n() {
        return this.f133744a;
    }

    /* renamed from: p */
    public final int m144525p() {
        return this.f133747d;
    }

    @Nullable
    /* renamed from: t */
    public final InterfaceC36578r m144526t() {
        return this.f133746c;
    }

    @NotNull
    public String toString() {
        return m144522g(false) + C35661n0.f133679b;
    }

    /* renamed from: d */
    public final String m144520d(C36580t c36580t) {
        C35685z0 c35685z0;
        String strValueOf;
        int i11;
        if (c36580t.m149246h() == null) {
            return "*";
        }
        InterfaceC36578r interfaceC36578rM149245g = c36580t.m149245g();
        if (interfaceC36578rM149245g instanceof C35685z0) {
            c35685z0 = (C35685z0) interfaceC36578rM149245g;
        } else {
            c35685z0 = null;
        }
        if (c35685z0 == null || (strValueOf = c35685z0.m144522g(true)) == null) {
            strValueOf = String.valueOf(c36580t.m149245g());
        }
        KVariance kVarianceM149246h = c36580t.m149246h();
        if (kVarianceM149246h == null) {
            i11 = -1;
        } else {
            i11 = b.f133748a[kVarianceM149246h.ordinal()];
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    return "out " + strValueOf;
                }
                throw new NoWhenBranchMatchedException();
            }
            return "in " + strValueOf;
        }
        return strValueOf;
    }

    /* renamed from: g */
    public final String m144522g(boolean z11) {
        InterfaceC35725d interfaceC35725d;
        String name;
        String strM143370r3;
        InterfaceC35736g interfaceC35736gMo144524n = mo144524n();
        Class<?> clsM158879e = null;
        if (interfaceC35736gMo144524n instanceof InterfaceC35725d) {
            interfaceC35725d = (InterfaceC35725d) interfaceC35736gMo144524n;
        } else {
            interfaceC35725d = null;
        }
        if (interfaceC35725d != null) {
            clsM158879e = C38917b.m158879e(interfaceC35725d);
        }
        if (clsM158879e == null) {
            name = mo144524n().toString();
        } else if ((this.f133747d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM158879e.isArray()) {
            name = m144523l(clsM158879e);
        } else if (z11 && clsM158879e.isPrimitive()) {
            InterfaceC35736g interfaceC35736gMo144524n2 = mo144524n();
            C35645f0.m144274n(interfaceC35736gMo144524n2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = C38917b.m158881g((InterfaceC35725d) interfaceC35736gMo144524n2).getName();
        } else {
            name = clsM158879e.getName();
        }
        String str = "";
        if (getArguments().isEmpty()) {
            strM143370r3 = "";
        } else {
            strM143370r3 = C35411r0.m143370r3(getArguments(), ", ", "<", ">", 0, null, new InterfaceC39210l() { // from class: kotlin.jvm.internal.y0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return C35685z0.m144517j(this.f133738a, (C36580t) obj);
                }
            }, 24, null);
        }
        if (mo144521e()) {
            str = "?";
        }
        String str2 = name + strM143370r3 + str;
        InterfaceC36578r interfaceC36578r = this.f133746c;
        if (interfaceC36578r instanceof C35685z0) {
            String strM144522g = ((C35685z0) interfaceC36578r).m144522g(true);
            if (!C35645f0.m144267g(strM144522g, str2)) {
                if (C35645f0.m144267g(strM144522g, str2 + '?')) {
                    return str2 + '!';
                }
                return '(' + str2 + ".." + strM144522g + ')';
            }
            return str2;
        }
        return str2;
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        return C35381h0.m142535J();
    }

    public int hashCode() {
        return (((mo144524n().hashCode() * 31) + getArguments().hashCode()) * 31) + this.f133747d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C35685z0(@NotNull InterfaceC35736g classifier, @NotNull List<C36580t> arguments, boolean z11) {
        this(classifier, arguments, null, z11 ? 1 : 0);
        C35645f0.m144276p(classifier, "classifier");
        C35645f0.m144276p(arguments, "arguments");
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: q */
    public static /* synthetic */ void m144518q() {
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: u */
    public static /* synthetic */ void m144519u() {
    }
}
