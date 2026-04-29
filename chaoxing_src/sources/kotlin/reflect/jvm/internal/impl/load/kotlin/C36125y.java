package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.core.view.PointerIconCompat;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36125y {

    /* renamed from: k */
    @NotNull
    public static final a f135053k = new a(null);

    /* renamed from: l */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135054l;

    /* renamed from: m */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135055m;

    /* renamed from: n */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135056n;

    /* renamed from: o */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135057o;

    /* renamed from: p */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135058p;

    /* renamed from: q */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135059q;

    /* renamed from: r */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135060r;

    /* renamed from: s */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135061s;

    /* renamed from: t */
    @InterfaceC38922g
    @NotNull
    public static final C36125y f135062t;

    /* renamed from: a */
    public final boolean f135063a;

    /* renamed from: b */
    public final boolean f135064b;

    /* renamed from: c */
    public final boolean f135065c;

    /* renamed from: d */
    public final boolean f135066d;

    /* renamed from: e */
    public final boolean f135067e;

    /* renamed from: f */
    @Nullable
    public final C36125y f135068f;

    /* renamed from: g */
    public final boolean f135069g;

    /* renamed from: h */
    @Nullable
    public final C36125y f135070h;

    /* renamed from: i */
    @Nullable
    public final C36125y f135071i;

    /* renamed from: j */
    public final boolean f135072j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C36125y() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.y$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135073a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f135073a = iArr;
        }
    }

    static {
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        C36125y c36125y = new C36125y(z11, z12, z13, z14, z15, null, false, null, null, z16, 1023, null);
        f135054l = c36125y;
        C36125y c36125y2 = new C36125y(false, false, z16, false, false, null, false, null, null, true, 511, null);
        f135055m = c36125y2;
        f135056n = new C36125y(false, true, false, false, false, null, false, null, null, false, PointerIconCompat.TYPE_GRABBING, null);
        f135057o = new C36125y(z11, z12, z13, z14, z15, c36125y, false, null, null, z16, 988, null);
        f135058p = new C36125y(false, false, z16, false, false, c36125y2, false, null, null, true, 476, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z17 = false;
        C36125y c36125y3 = null;
        C36125y c36125y4 = null;
        f135059q = new C36125y(z11, true, z13, z14, z15, c36125y, z17, c36125y3, c36125y4, z16, 988, defaultConstructorMarker);
        boolean z18 = false;
        boolean z19 = true;
        f135060r = new C36125y(z11, z18, z13, z19, z15, c36125y, z17, c36125y3, c36125y4, z16, 983, defaultConstructorMarker);
        f135061s = new C36125y(z11, z18, z13, z19, z15, c36125y, z17, c36125y3, c36125y4, z16, 919, defaultConstructorMarker);
        f135062t = new C36125y(z11, z18, true, false, z15, c36125y, z17, c36125y3, c36125y4, z16, 984, defaultConstructorMarker);
    }

    public C36125y(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @Nullable C36125y c36125y, boolean z16, @Nullable C36125y c36125y2, @Nullable C36125y c36125y3, boolean z17) {
        this.f135063a = z11;
        this.f135064b = z12;
        this.f135065c = z13;
        this.f135066d = z14;
        this.f135067e = z15;
        this.f135068f = c36125y;
        this.f135069g = z16;
        this.f135070h = c36125y2;
        this.f135071i = c36125y3;
        this.f135072j = z17;
    }

    /* renamed from: a */
    public final boolean m146685a() {
        return this.f135069g;
    }

    /* renamed from: b */
    public final boolean m146686b() {
        return this.f135072j;
    }

    /* renamed from: c */
    public final boolean m146687c() {
        return this.f135064b;
    }

    /* renamed from: d */
    public final boolean m146688d() {
        return this.f135063a;
    }

    /* renamed from: e */
    public final boolean m146689e() {
        return this.f135065c;
    }

    @NotNull
    /* renamed from: f */
    public final C36125y m146690f(@NotNull Variance effectiveVariance, boolean z11) {
        C35645f0.m144276p(effectiveVariance, "effectiveVariance");
        if (!z11 || !this.f135065c) {
            int i11 = b.f135073a[effectiveVariance.ordinal()];
            if (i11 == 1) {
                C36125y c36125y = this.f135070h;
                if (c36125y != null) {
                    return c36125y;
                }
            } else if (i11 != 2) {
                C36125y c36125y2 = this.f135068f;
                if (c36125y2 != null) {
                    return c36125y2;
                }
            } else {
                C36125y c36125y3 = this.f135071i;
                if (c36125y3 != null) {
                    return c36125y3;
                }
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: g */
    public final C36125y m146691g() {
        return new C36125y(this.f135063a, true, this.f135065c, this.f135066d, this.f135067e, this.f135068f, this.f135069g, this.f135070h, this.f135071i, false, 512, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C36125y(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, C36125y c36125y, boolean z16, C36125y c36125y2, C36125y c36125y3, boolean z17, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        z11 = (i11 & 1) != 0 ? true : z11;
        z12 = (i11 & 2) != 0 ? true : z12;
        z13 = (i11 & 4) != 0 ? false : z13;
        z14 = (i11 & 8) != 0 ? false : z14;
        z15 = (i11 & 16) != 0 ? false : z15;
        c36125y = (i11 & 32) != 0 ? null : c36125y;
        this(z11, z12, z13, z14, z15, c36125y, (i11 & 64) != 0 ? true : z16, (i11 & 128) != 0 ? c36125y : c36125y2, (i11 & 256) != 0 ? c36125y : c36125y3, (i11 & 512) != 0 ? false : z17);
    }
}
