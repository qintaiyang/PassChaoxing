package b50;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.C35467d2;
import kotlin.C35471e2;
import kotlin.C35633j2;
import kotlin.C35705p1;
import kotlin.C35708q1;
import kotlin.C36649t1;
import kotlin.C36744u1;
import kotlin.C36760x1;
import kotlin.C36763y1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36755w;
import kotlin.InterfaceC36765z0;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2875b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b50.b$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class a extends AbstractC35368d<C36649t1> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ int[] f2864a;

        public a(int[] iArr) {
            this.f2864a = iArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof C36649t1) {
                return m3262d(((C36649t1) obj).m149692q0());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m3262d(int i11) {
            return C36744u1.m150843k(this.f2864a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return C36744u1.m150848s(this.f2864a);
        }

        /* renamed from: h */
        public int m3263h(int i11) {
            return C36744u1.m150847o(this.f2864a, i11);
        }

        /* renamed from: i */
        public int m3264i(int i11) {
            return C35340a0.m141266Qf(this.f2864a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof C36649t1) {
                return m3264i(((C36649t1) obj).m149692q0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return C36744u1.m150851w(this.f2864a);
        }

        /* renamed from: k */
        public int m3265k(int i11) {
            return C35340a0.m141397Uh(this.f2864a, i11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof C36649t1) {
                return m3265k(((C36649t1) obj).m149692q0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i11) {
            return C36649t1.m149654b(m3263h(i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b50.b$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class b extends AbstractC35368d<C36760x1> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ long[] f2865a;

        public b(long[] jArr) {
            this.f2865a = jArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof C36760x1) {
                return m3266d(((C36760x1) obj).m150980q0());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m3266d(long j11) {
            return C36763y1.m150984k(this.f2865a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return C36763y1.m150989s(this.f2865a);
        }

        /* renamed from: h */
        public long m3267h(int i11) {
            return C36763y1.m150988o(this.f2865a, i11);
        }

        /* renamed from: i */
        public int m3268i(long j11) {
            return C35340a0.m141298Rf(this.f2865a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof C36760x1) {
                return m3268i(((C36760x1) obj).m150980q0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return C36763y1.m150992w(this.f2865a);
        }

        /* renamed from: k */
        public int m3269k(long j11) {
            return C35340a0.m141430Vh(this.f2865a, j11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof C36760x1) {
                return m3269k(((C36760x1) obj).m150980q0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i11) {
            return C36760x1.m150942b(m3267h(i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b50.b$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class c extends AbstractC35368d<C35705p1> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ byte[] f2866a;

        public c(byte[] bArr) {
            this.f2866a = bArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof C35705p1) {
                return m3270d(((C35705p1) obj).m144727o0());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m3270d(byte b11) {
            return C35708q1.m144731k(this.f2866a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return C35708q1.m144736s(this.f2866a);
        }

        /* renamed from: h */
        public byte m3271h(int i11) {
            return C35708q1.m144735o(this.f2866a, i11);
        }

        /* renamed from: i */
        public int m3272i(byte b11) {
            return C35340a0.m141138Mf(this.f2866a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof C35705p1) {
                return m3272i(((C35705p1) obj).m144727o0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return C35708q1.m144739w(this.f2866a);
        }

        /* renamed from: k */
        public int m3273k(byte b11) {
            return C35340a0.m141268Qh(this.f2866a, b11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof C35705p1) {
                return m3273k(((C35705p1) obj).m144727o0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i11) {
            return C35705p1.m144691b(m3271h(i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b50.b$d */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class d extends AbstractC35368d<C35467d2> implements RandomAccess {

        /* renamed from: a */
        public final /* synthetic */ short[] f2867a;

        public d(short[] sArr) {
            this.f2867a = sArr;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof C35467d2) {
                return m3274d(((C35467d2) obj).m143624o0());
            }
            return false;
        }

        /* renamed from: d */
        public boolean m3274d(short s11) {
            return C35471e2.m143632k(this.f2867a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
        public int getSize() {
            return C35471e2.m143637s(this.f2867a);
        }

        /* renamed from: h */
        public short m3275h(int i11) {
            return C35471e2.m143636o(this.f2867a, i11);
        }

        /* renamed from: i */
        public int m3276i(short s11) {
            return C35340a0.m141362Tf(this.f2867a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof C35467d2) {
                return m3276i(((C35467d2) obj).m143624o0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return C35471e2.m143640w(this.f2867a);
        }

        /* renamed from: k */
        public int m3277k(short s11) {
            return C35340a0.m141496Xh(this.f2867a, s11);
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof C35467d2) {
                return m3277k(((C35467d2) obj).m143624o0());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC35368d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i11) {
            return C35467d2.m143588b(m3275h(i11));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: A */
    public static final /* synthetic */ C35467d2 m3214A(short[] maxWith, Comparator comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3336E6(maxWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: B */
    public static final /* synthetic */ C36760x1 m3215B(long[] maxWith, Comparator comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3349F6(maxWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: C */
    public static final /* synthetic */ C36649t1 m3216C(int[] min) {
        C35645f0.m144276p(min, "$this$min");
        return C2880g.m3959y7(min);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: D */
    public static final /* synthetic */ C35705p1 m3217D(byte[] min) {
        C35645f0.m144276p(min, "$this$min");
        return C2880g.m3972z7(min);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: E */
    public static final /* synthetic */ C36760x1 m3218E(long[] min) {
        C35645f0.m144276p(min, "$this$min");
        return C2880g.m3285A7(min);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: F */
    public static final /* synthetic */ C35467d2 m3219F(short[] min) {
        C35645f0.m144276p(min, "$this$min");
        return C2880g.m3298B7(min);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: G */
    public static final /* synthetic */ <R extends Comparable<? super R>> C35705p1 m3220G(byte[] minBy, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(minBy)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(minBy, 0);
        int iM142388ze = C35340a0.m142388ze(minBy);
        if (iM142388ze == 0) {
            return C35705p1.m144691b(bM144735o);
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(minBy, i11);
                R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    bM144735o = bM144735o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: H */
    public static final /* synthetic */ <R extends Comparable<? super R>> C36760x1 m3221H(long[] minBy, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(minBy)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(minBy, 0);
        int iM140881Ee = C35340a0.m140881Ee(minBy);
        if (iM140881Ee == 0) {
            return C36760x1.m150942b(jM150988o);
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(minBy, i11);
                R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    jM150988o = jM150988o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: I */
    public static final /* synthetic */ <R extends Comparable<? super R>> C36649t1 m3222I(int[] minBy, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(minBy)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(minBy, 0);
        int iM140849De = C35340a0.m140849De(minBy);
        if (iM140849De == 0) {
            return C36649t1.m149654b(iM150847o);
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(minBy, i11);
                R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    iM150847o = iM150847o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: J */
    public static final /* synthetic */ <R extends Comparable<? super R>> C35467d2 m3223J(short[] minBy, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(minBy, "$this$minBy");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(minBy)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(minBy, 0);
        int iM140945Ge = C35340a0.m140945Ge(minBy);
        if (iM140945Ge == 0) {
            return C35467d2.m143588b(sM143636o);
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(minBy, i11);
                R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    sM143636o = sM143636o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: K */
    public static final /* synthetic */ C35705p1 m3224K(byte[] minWith, Comparator comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3363G7(minWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: L */
    public static final /* synthetic */ C36649t1 m3225L(int[] minWith, Comparator comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3376H7(minWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: M */
    public static final /* synthetic */ C35467d2 m3226M(short[] minWith, Comparator comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3389I7(minWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: N */
    public static final /* synthetic */ C36760x1 m3227N(long[] minWith, Comparator comparator) {
        C35645f0.m144276p(minWith, "$this$minWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3402J7(minWith, comparator);
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: O */
    public static final BigDecimal m3228O(byte[] sumOf, InterfaceC39210l<? super C35705p1, ? extends BigDecimal> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        int iM144736s = C35708q1.m144736s(sumOf);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: P */
    public static final BigDecimal m3229P(int[] sumOf, InterfaceC39210l<? super C36649t1, ? extends BigDecimal> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        int iM150848s = C36744u1.m150848s(sumOf);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: Q */
    public static final BigDecimal m3230Q(long[] sumOf, InterfaceC39210l<? super C36760x1, ? extends BigDecimal> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        int iM150989s = C36763y1.m150989s(sumOf);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: R */
    public static final BigDecimal m3231R(short[] sumOf, InterfaceC39210l<? super C35467d2, ? extends BigDecimal> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        int iM143637s = C35471e2.m143637s(sumOf);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: S */
    public static final BigInteger m3232S(byte[] sumOf, InterfaceC39210l<? super C35705p1, ? extends BigInteger> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        int iM144736s = C35708q1.m144736s(sumOf);
        for (int i11 = 0; i11 < iM144736s; i11++) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(C35705p1.m144691b(C35708q1.m144735o(sumOf, i11))));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: T */
    public static final BigInteger m3233T(int[] sumOf, InterfaceC39210l<? super C36649t1, ? extends BigInteger> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        int iM150848s = C36744u1.m150848s(sumOf);
        for (int i11 = 0; i11 < iM150848s; i11++) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(C36649t1.m149654b(C36744u1.m150847o(sumOf, i11))));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: U */
    public static final BigInteger m3234U(long[] sumOf, InterfaceC39210l<? super C36760x1, ? extends BigInteger> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        int iM150989s = C36763y1.m150989s(sumOf);
        for (int i11 = 0; i11 < iM150989s; i11++) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(C36760x1.m150942b(C36763y1.m150988o(sumOf, i11))));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: V */
    public static final BigInteger m3235V(short[] sumOf, InterfaceC39210l<? super C35467d2, ? extends BigInteger> selector) {
        C35645f0.m144276p(sumOf, "$this$sumOf");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        int iM143637s = C35471e2.m143637s(sumOf);
        for (int i11 = 0; i11 < iM143637s; i11++) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(C35467d2.m143588b(C35471e2.m143636o(sumOf, i11))));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: a */
    public static final List<C36649t1> m3236a(@NotNull int[] asList) {
        C35645f0.m144276p(asList, "$this$asList");
        return new a(asList);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: b */
    public static final List<C35705p1> m3237b(@NotNull byte[] asList) {
        C35645f0.m144276p(asList, "$this$asList");
        return new c(asList);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: c */
    public static final List<C36760x1> m3238c(@NotNull long[] asList) {
        C35645f0.m144276p(asList, "$this$asList");
        return new b(asList);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @NotNull
    /* renamed from: d */
    public static final List<C35467d2> m3239d(@NotNull short[] asList) {
        C35645f0.m144276p(asList, "$this$asList");
        return new d(asList);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: e */
    public static final int m3240e(@NotNull int[] binarySearch, int i11, int i12, int i13) {
        C35645f0.m144276p(binarySearch, "$this$binarySearch");
        AbstractC35368d.Companion.m142478d(i12, i13, C36744u1.m150848s(binarySearch));
        int i14 = i13 - 1;
        while (i12 <= i14) {
            int i15 = (i12 + i14) >>> 1;
            int iM144214e = C35633j2.m144214e(binarySearch[i15], i11);
            if (iM144214e < 0) {
                i12 = i15 + 1;
            } else {
                if (iM144214e <= 0) {
                    return i15;
                }
                i14 = i15 - 1;
            }
        }
        return -(i12 + 1);
    }

    /* renamed from: f */
    public static /* synthetic */ int m3241f(int[] iArr, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = C36744u1.m150848s(iArr);
        }
        return m3240e(iArr, i11, i12, i13);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: g */
    public static final int m3242g(@NotNull short[] binarySearch, short s11, int i11, int i12) {
        C35645f0.m144276p(binarySearch, "$this$binarySearch");
        AbstractC35368d.Companion.m142478d(i11, i12, C35471e2.m143637s(binarySearch));
        int i13 = s11 & C35467d2.f133506d;
        int i14 = i12 - 1;
        while (i11 <= i14) {
            int i15 = (i11 + i14) >>> 1;
            int iM144214e = C35633j2.m144214e(binarySearch[i15], i13);
            if (iM144214e < 0) {
                i11 = i15 + 1;
            } else {
                if (iM144214e <= 0) {
                    return i15;
                }
                i14 = i15 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: h */
    public static /* synthetic */ int m3243h(short[] sArr, short s11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C35471e2.m143637s(sArr);
        }
        return m3242g(sArr, s11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: i */
    public static final int m3244i(@NotNull long[] binarySearch, long j11, int i11, int i12) {
        C35645f0.m144276p(binarySearch, "$this$binarySearch");
        AbstractC35368d.Companion.m142478d(i11, i12, C36763y1.m150989s(binarySearch));
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iM144223n = C35633j2.m144223n(binarySearch[i14], j11);
            if (iM144223n < 0) {
                i11 = i14 + 1;
            } else {
                if (iM144223n <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: j */
    public static /* synthetic */ int m3245j(long[] jArr, long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C36763y1.m150989s(jArr);
        }
        return m3244i(jArr, j11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    /* renamed from: k */
    public static final int m3246k(@NotNull byte[] binarySearch, byte b11, int i11, int i12) {
        C35645f0.m144276p(binarySearch, "$this$binarySearch");
        AbstractC35368d.Companion.m142478d(i11, i12, C35708q1.m144736s(binarySearch));
        int i13 = b11 & 255;
        int i14 = i12 - 1;
        while (i11 <= i14) {
            int i15 = (i11 + i14) >>> 1;
            int iM144214e = C35633j2.m144214e(binarySearch[i15], i13);
            if (iM144214e < 0) {
                i11 = i15 + 1;
            } else {
                if (iM144214e <= 0) {
                    return i15;
                }
                i14 = i15 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* renamed from: l */
    public static /* synthetic */ int m3247l(byte[] bArr, byte b11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = C35708q1.m144736s(bArr);
        }
        return m3246k(bArr, b11, i11, i12);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: m */
    public static final byte m3248m(byte[] elementAt, int i11) {
        C35645f0.m144276p(elementAt, "$this$elementAt");
        return C35708q1.m144735o(elementAt, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: n */
    public static final short m3249n(short[] elementAt, int i11) {
        C35645f0.m144276p(elementAt, "$this$elementAt");
        return C35471e2.m143636o(elementAt, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: o */
    public static final int m3250o(int[] elementAt, int i11) {
        C35645f0.m144276p(elementAt, "$this$elementAt");
        return C36744u1.m150847o(elementAt, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: p */
    public static final long m3251p(long[] elementAt, int i11) {
        C35645f0.m144276p(elementAt, "$this$elementAt");
        return C36763y1.m150988o(elementAt, i11);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: q */
    public static final /* synthetic */ C36649t1 m3252q(int[] max) {
        C35645f0.m144276p(max, "$this$max");
        return C2880g.m3906u6(max);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: r */
    public static final /* synthetic */ C35705p1 m3253r(byte[] max) {
        C35645f0.m144276p(max, "$this$max");
        return C2880g.m3919v6(max);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: s */
    public static final /* synthetic */ C36760x1 m3254s(long[] max) {
        C35645f0.m144276p(max, "$this$max");
        return C2880g.m3932w6(max);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: t */
    public static final /* synthetic */ C35467d2 m3255t(short[] max) {
        C35645f0.m144276p(max, "$this$max");
        return C2880g.m3945x6(max);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: u */
    public static final /* synthetic */ <R extends Comparable<? super R>> C35705p1 m3256u(byte[] maxBy, InterfaceC39210l<? super C35705p1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C35708q1.m144739w(maxBy)) {
            return null;
        }
        byte bM144735o = C35708q1.m144735o(maxBy, 0);
        int iM142388ze = C35340a0.m142388ze(maxBy);
        if (iM142388ze == 0) {
            return C35705p1.m144691b(bM144735o);
        }
        R rInvoke = selector.invoke(C35705p1.m144691b(bM144735o));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte bM144735o2 = C35708q1.m144735o(maxBy, i11);
                R rInvoke2 = selector.invoke(C35705p1.m144691b(bM144735o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    bM144735o = bM144735o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return C35705p1.m144691b(bM144735o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: v */
    public static final /* synthetic */ <R extends Comparable<? super R>> C36760x1 m3257v(long[] maxBy, InterfaceC39210l<? super C36760x1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C36763y1.m150992w(maxBy)) {
            return null;
        }
        long jM150988o = C36763y1.m150988o(maxBy, 0);
        int iM140881Ee = C35340a0.m140881Ee(maxBy);
        if (iM140881Ee == 0) {
            return C36760x1.m150942b(jM150988o);
        }
        R rInvoke = selector.invoke(C36760x1.m150942b(jM150988o));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long jM150988o2 = C36763y1.m150988o(maxBy, i11);
                R rInvoke2 = selector.invoke(C36760x1.m150942b(jM150988o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    jM150988o = jM150988o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return C36760x1.m150942b(jM150988o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: w */
    public static final /* synthetic */ <R extends Comparable<? super R>> C36649t1 m3258w(int[] maxBy, InterfaceC39210l<? super C36649t1, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C36744u1.m150851w(maxBy)) {
            return null;
        }
        int iM150847o = C36744u1.m150847o(maxBy, 0);
        int iM140849De = C35340a0.m140849De(maxBy);
        if (iM140849De == 0) {
            return C36649t1.m149654b(iM150847o);
        }
        R rInvoke = selector.invoke(C36649t1.m149654b(iM150847o));
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int iM150847o2 = C36744u1.m150847o(maxBy, i11);
                R rInvoke2 = selector.invoke(C36649t1.m149654b(iM150847o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    iM150847o = iM150847o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return C36649t1.m149654b(iM150847o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: x */
    public static final /* synthetic */ <R extends Comparable<? super R>> C35467d2 m3259x(short[] maxBy, InterfaceC39210l<? super C35467d2, ? extends R> selector) {
        C35645f0.m144276p(maxBy, "$this$maxBy");
        C35645f0.m144276p(selector, "selector");
        if (C35471e2.m143640w(maxBy)) {
            return null;
        }
        short sM143636o = C35471e2.m143636o(maxBy, 0);
        int iM140945Ge = C35340a0.m140945Ge(maxBy);
        if (iM140945Ge == 0) {
            return C35467d2.m143588b(sM143636o);
        }
        R rInvoke = selector.invoke(C35467d2.m143588b(sM143636o));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short sM143636o2 = C35471e2.m143636o(maxBy, i11);
                R rInvoke2 = selector.invoke(C35467d2.m143588b(sM143636o2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    sM143636o = sM143636o2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return C35467d2.m143588b(sM143636o);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: y */
    public static final /* synthetic */ C35705p1 m3260y(byte[] maxWith, Comparator comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3310C6(maxWith, comparator);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC36755w
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: z */
    public static final /* synthetic */ C36649t1 m3261z(int[] maxWith, Comparator comparator) {
        C35645f0.m144276p(maxWith, "$this$maxWith");
        C35645f0.m144276p(comparator, "comparator");
        return C2880g.m3323D6(maxWith, comparator);
    }
}
