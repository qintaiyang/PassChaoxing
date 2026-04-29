package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.C36443a;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import v60.InterfaceC40663a;
import v60.InterfaceC40664b;
import v60.InterfaceC40665c;
import v60.InterfaceC40666d;
import v60.InterfaceC40667e;
import v60.InterfaceC40669g;
import v60.InterfaceC40670h;
import v60.InterfaceC40671i;
import v60.InterfaceC40673k;
import v60.InterfaceC40674l;
import v60.InterfaceC40675m;
import v60.InterfaceC40676n;
import v60.InterfaceC40682t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36310i implements InterfaceC36444b {

    /* renamed from: a */
    @Nullable
    public final Map<InterfaceC36526z0, InterfaceC36526z0> f135677a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36447e.a f135678b;

    /* renamed from: c */
    @NotNull
    public final AbstractC36448f f135679c;

    /* renamed from: d */
    @NotNull
    public final KotlinTypePreparator f135680d;

    /* renamed from: e */
    @Nullable
    public final InterfaceC39214p<AbstractC36466d0, AbstractC36466d0, Boolean> f135681e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.i$a */
    public static final class a extends TypeCheckerState {

        /* renamed from: k */
        public final /* synthetic */ C36310i f135682k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z11, boolean z12, C36310i c36310i, KotlinTypePreparator kotlinTypePreparator, AbstractC36448f abstractC36448f) {
            super(z11, z12, true, c36310i, kotlinTypePreparator, abstractC36448f);
            this.f135682k = c36310i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState
        /* renamed from: f */
        public boolean mo148236f(@NotNull InterfaceC40669g subType, @NotNull InterfaceC40669g superType) {
            C35645f0.m144276p(subType, "subType");
            C35645f0.m144276p(superType, "superType");
            if (!(subType instanceof AbstractC36466d0)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (superType instanceof AbstractC36466d0) {
                return ((Boolean) this.f135682k.f135681e.invoke(subType, superType)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36310i(@Nullable Map<InterfaceC36526z0, ? extends InterfaceC36526z0> map, @NotNull InterfaceC36447e.a equalityAxioms, @NotNull AbstractC36448f kotlinTypeRefiner, @NotNull KotlinTypePreparator kotlinTypePreparator, @Nullable InterfaceC39214p<? super AbstractC36466d0, ? super AbstractC36466d0, Boolean> interfaceC39214p) {
        C35645f0.m144276p(equalityAxioms, "equalityAxioms");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        C35645f0.m144276p(kotlinTypePreparator, "kotlinTypePreparator");
        this.f135677a = map;
        this.f135678b = equalityAxioms;
        this.f135679c = kotlinTypeRefiner;
        this.f135680d = kotlinTypePreparator;
        this.f135681e = interfaceC39214p;
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: D0 */
    public boolean mo148157D0(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        return (interfaceC40671iMo148192e != null ? mo148188c(interfaceC40671iMo148192e) : null) != null;
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: F0 */
    public boolean mo148161F0(InterfaceC40671i interfaceC40671i) {
        C35645f0.m144276p(interfaceC40671i, "<this>");
        return mo148162G(mo148194f(interfaceC40671i));
    }

    /* renamed from: H0 */
    public final boolean m148164H0(InterfaceC36526z0 interfaceC36526z0, InterfaceC36526z0 interfaceC36526z02) {
        if (this.f135678b.mo147976a(interfaceC36526z0, interfaceC36526z02)) {
            return true;
        }
        Map<InterfaceC36526z0, InterfaceC36526z0> map = this.f135677a;
        if (map == null) {
            return false;
        }
        InterfaceC36526z0 interfaceC36526z03 = map.get(interfaceC36526z0);
        InterfaceC36526z0 interfaceC36526z04 = this.f135677a.get(interfaceC36526z02);
        return (interfaceC36526z03 != null && C35645f0.m144267g(interfaceC36526z03, interfaceC36526z02)) || (interfaceC36526z04 != null && C35645f0.m144267g(interfaceC36526z04, interfaceC36526z0));
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: I */
    public boolean mo148165I(InterfaceC40671i interfaceC40671i) {
        C35645f0.m144276p(interfaceC40671i, "<this>");
        return mo148213o0(mo148194f(interfaceC40671i));
    }

    @NotNull
    /* renamed from: I0 */
    public TypeCheckerState m148166I0(boolean z11, boolean z12) {
        if (this.f135681e != null) {
            return new a(z11, z12, this, this.f135680d, this.f135679c);
        }
        return C36443a.m148764a(z11, z12, this, this.f135680d, this.f135679c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @NotNull
    /* renamed from: J */
    public InterfaceC40669g mo148167J(InterfaceC40669g interfaceC40669g) {
        InterfaceC40671i interfaceC40671iMo148184a;
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        return (interfaceC40671iMo148192e == null || (interfaceC40671iMo148184a = mo148184a(interfaceC40671iMo148192e, true)) == null) ? interfaceC40669g : interfaceC40671iMo148184a;
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: M */
    public InterfaceC40675m mo148170M(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        if (interfaceC40671iMo148192e == null) {
            interfaceC40671iMo148192e = mo148230x(interfaceC40669g);
        }
        return mo148194f(interfaceC40671iMo148192e);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: O */
    public boolean mo148172O(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        return (interfaceC40671iMo148192e != null ? mo148223t0(interfaceC40671iMo148192e) : null) != null;
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: S */
    public int mo148176S(InterfaceC40673k interfaceC40673k) {
        C35645f0.m144276p(interfaceC40673k, "<this>");
        if (interfaceC40673k instanceof InterfaceC40671i) {
            return mo148152B((InterfaceC40669g) interfaceC40673k);
        }
        if (interfaceC40673k instanceof ArgumentList) {
            return ((ArgumentList) interfaceC40673k).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC40673k + ", " + C35661n0.m144339d(interfaceC40673k.getClass())).toString());
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: Y */
    public List<InterfaceC40671i> mo148182Y(InterfaceC40671i interfaceC40671i, InterfaceC40675m constructor) {
        C35645f0.m144276p(interfaceC40671i, "<this>");
        C35645f0.m144276p(constructor, "constructor");
        return null;
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: a0 */
    public boolean mo148185a0(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40667e interfaceC40667eMo148174Q = mo148174Q(interfaceC40669g);
        return (interfaceC40667eMo148174Q != null ? mo148205k0(interfaceC40667eMo148174Q) : null) != null;
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: b0 */
    public InterfaceC40674l mo148187b0(InterfaceC40671i interfaceC40671i, int i11) {
        C35645f0.m144276p(interfaceC40671i, "<this>");
        if (i11 < 0 || i11 >= mo148152B(interfaceC40671i)) {
            return null;
        }
        return mo148177T(interfaceC40671i, i11);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: g0 */
    public InterfaceC40671i mo148197g0(InterfaceC40669g interfaceC40669g) {
        InterfaceC40671i interfaceC40671iMo148186b;
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40667e interfaceC40667eMo148174Q = mo148174Q(interfaceC40669g);
        if (interfaceC40667eMo148174Q != null && (interfaceC40671iMo148186b = mo148186b(interfaceC40667eMo148174Q)) != null) {
            return interfaceC40671iMo148186b;
        }
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        C35645f0.m144273m(interfaceC40671iMo148192e);
        return interfaceC40671iMo148192e;
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: i */
    public InterfaceC40671i mo148200i(InterfaceC40671i interfaceC40671i) {
        InterfaceC40671i interfaceC40671iMo148171N;
        C35645f0.m144276p(interfaceC40671i, "<this>");
        InterfaceC40665c interfaceC40665cMo148223t0 = mo148223t0(interfaceC40671i);
        return (interfaceC40665cMo148223t0 == null || (interfaceC40671iMo148171N = mo148171N(interfaceC40665cMo148223t0)) == null) ? interfaceC40671i : interfaceC40671iMo148171N;
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: j0 */
    public boolean mo148203j0(@NotNull InterfaceC40675m c12, @NotNull InterfaceC40675m c22) {
        C35645f0.m144276p(c12, "c1");
        C35645f0.m144276p(c22, "c2");
        if (!(c12 instanceof InterfaceC36526z0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c22 instanceof InterfaceC36526z0) {
            return InterfaceC36444b.a.m148792a(this, c12, c22) || m148164H0((InterfaceC36526z0) c12, (InterfaceC36526z0) c22);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: o */
    public boolean mo148212o(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return (interfaceC40669g instanceof InterfaceC40671i) && mo148211n0((InterfaceC40671i) interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: w */
    public boolean mo148228w(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return mo148195f0(mo148170M(interfaceC40669g)) && !mo148208m(interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: x */
    public InterfaceC40671i mo148230x(InterfaceC40669g interfaceC40669g) {
        InterfaceC40671i interfaceC40671iMo148196g;
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC40667e interfaceC40667eMo148174Q = mo148174Q(interfaceC40669g);
        if (interfaceC40667eMo148174Q != null && (interfaceC40671iMo148196g = mo148196g(interfaceC40667eMo148174Q)) != null) {
            return interfaceC40671iMo148196g;
        }
        InterfaceC40671i interfaceC40671iMo148192e = mo148192e(interfaceC40669g);
        C35645f0.m144273m(interfaceC40671iMo148192e);
        return interfaceC40671iMo148192e;
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: y0 */
    public InterfaceC40674l mo148233y0(InterfaceC40673k interfaceC40673k, int i11) {
        C35645f0.m144276p(interfaceC40673k, "<this>");
        if (interfaceC40673k instanceof InterfaceC40671i) {
            return mo148177T((InterfaceC40669g) interfaceC40673k, i11);
        }
        if (interfaceC40673k instanceof ArgumentList) {
            InterfaceC40674l interfaceC40674l = ((ArgumentList) interfaceC40673k).get(i11);
            C35645f0.m144275o(interfaceC40674l, "get(index)");
            return interfaceC40674l;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC40673k + ", " + C35661n0.m144339d(interfaceC40673k.getClass())).toString());
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: z */
    public boolean mo148234z(InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return mo148211n0(mo148230x(interfaceC40669g)) != mo148211n0(mo148197g0(interfaceC40669g));
    }

    @Override // v60.InterfaceC40681s
    /* renamed from: A */
    public boolean mo148150A(@NotNull InterfaceC40671i interfaceC40671i, @NotNull InterfaceC40671i interfaceC40671i2) {
        return InterfaceC36444b.a.m148770E(this, interfaceC40671i, interfaceC40671i2);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: A0 */
    public InterfaceC40674l mo148151A0(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148810j(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: B */
    public int mo148152B(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148794b(this, interfaceC40669g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @Nullable
    /* renamed from: B0 */
    public InterfaceC40669g mo148153B0(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148833y(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: C */
    public TypeVariance mo148154C(@NotNull InterfaceC40676n interfaceC40676n) {
        return InterfaceC36444b.a.m148767B(this, interfaceC40676n);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @Nullable
    /* renamed from: C0 */
    public PrimitiveType mo148155C0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148828t(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: D */
    public boolean mo148156D(@NotNull InterfaceC40676n interfaceC40676n, @Nullable InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148769D(this, interfaceC40676n, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: E */
    public InterfaceC40676n mo148158E(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148832x(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: E0 */
    public TypeCheckerState.AbstractC36424b mo148159E0(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148813k0(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: F */
    public InterfaceC40673k mo148160F(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148796c(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: G */
    public boolean mo148162G(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148778M(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: H */
    public InterfaceC40669g mo148163H(@NotNull List<? extends InterfaceC40669g> list) {
        return InterfaceC36444b.a.m148771F(this, list);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: K */
    public List<InterfaceC40674l> mo148168K(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148820o(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: L */
    public boolean mo148169L(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148790Y(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: N */
    public InterfaceC40671i mo148171N(@NotNull InterfaceC40665c interfaceC40665c) {
        return InterfaceC36444b.a.m148805g0(this, interfaceC40665c);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: P */
    public InterfaceC40663a mo148173P(@NotNull InterfaceC40664b interfaceC40664b) {
        return InterfaceC36444b.a.m148817m0(this, interfaceC40664b);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: Q */
    public InterfaceC40667e mo148174Q(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148804g(this, interfaceC40669g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    /* renamed from: R */
    public boolean mo148175R(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148777L(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: T */
    public InterfaceC40674l mo148177T(@NotNull InterfaceC40669g interfaceC40669g, int i11) {
        return InterfaceC36444b.a.m148818n(this, interfaceC40669g, i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b
    @NotNull
    /* renamed from: U */
    public InterfaceC40669g mo148178U(@NotNull InterfaceC40671i interfaceC40671i, @NotNull InterfaceC40671i interfaceC40671i2) {
        return InterfaceC36444b.a.m148816m(this, interfaceC40671i, interfaceC40671i2);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: V */
    public boolean mo148179V(@NotNull InterfaceC40664b interfaceC40664b) {
        return InterfaceC36444b.a.m148784S(this, interfaceC40664b);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: W */
    public boolean mo148180W(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148772G(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: X */
    public InterfaceC40670h mo148181X(@NotNull InterfaceC40667e interfaceC40667e) {
        return InterfaceC36444b.a.m148806h(this, interfaceC40667e);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: Z */
    public boolean mo148183Z(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148775J(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @NotNull
    /* renamed from: a */
    public InterfaceC40671i mo148184a(@NotNull InterfaceC40671i interfaceC40671i, boolean z11) {
        return InterfaceC36444b.a.m148825q0(this, interfaceC40671i, z11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @NotNull
    /* renamed from: b */
    public InterfaceC40671i mo148186b(@NotNull InterfaceC40667e interfaceC40667e) {
        return InterfaceC36444b.a.m148821o0(this, interfaceC40667e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @Nullable
    /* renamed from: c */
    public InterfaceC40664b mo148188c(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148798d(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: c0 */
    public boolean mo148189c0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148774I(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    /* renamed from: d */
    public boolean mo148190d(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148787V(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: d0 */
    public List<InterfaceC40676n> mo148191d0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148826r(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @Nullable
    /* renamed from: e */
    public InterfaceC40671i mo148192e(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148808i(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: e0 */
    public int mo148193e0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148807h0(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @NotNull
    /* renamed from: f */
    public InterfaceC40675m mo148194f(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148819n0(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: f0 */
    public boolean mo148195f0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148782Q(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36444b, v60.InterfaceC40678p
    @NotNull
    /* renamed from: g */
    public InterfaceC40671i mo148196g(@NotNull InterfaceC40667e interfaceC40667e) {
        return InterfaceC36444b.a.m148797c0(this, interfaceC40667e);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: h */
    public InterfaceC40669g mo148198h(@NotNull InterfaceC40674l interfaceC40674l) {
        return InterfaceC36444b.a.m148830v(this, interfaceC40674l);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: h0 */
    public Collection<InterfaceC40669g> mo148199h0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148815l0(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @NotNull
    /* renamed from: i0 */
    public C36204d mo148201i0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148822p(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: j */
    public Collection<InterfaceC40669g> mo148202j(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148809i0(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: k */
    public InterfaceC40671i mo148204k(@NotNull InterfaceC40671i interfaceC40671i, @NotNull CaptureStatus captureStatus) {
        return InterfaceC36444b.a.m148812k(this, interfaceC40671i, captureStatus);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: k0 */
    public InterfaceC40666d mo148205k0(@NotNull InterfaceC40667e interfaceC40667e) {
        return InterfaceC36444b.a.m148802f(this, interfaceC40667e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    /* renamed from: l */
    public boolean mo148206l(@NotNull InterfaceC40669g interfaceC40669g, @NotNull C36203c c36203c) {
        return InterfaceC36444b.a.m148768C(this, interfaceC40669g, c36203c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    /* renamed from: l0 */
    public boolean mo148207l0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148795b0(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: m */
    public boolean mo148208m(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148783R(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: m0 */
    public TypeVariance mo148209m0(@NotNull InterfaceC40674l interfaceC40674l) {
        return InterfaceC36444b.a.m148766A(this, interfaceC40674l);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: n */
    public InterfaceC40674l mo148210n(@NotNull InterfaceC40663a interfaceC40663a) {
        return InterfaceC36444b.a.m148811j0(this, interfaceC40663a);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: n0 */
    public boolean mo148211n0(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148780O(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: o0 */
    public boolean mo148213o0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148773H(this, interfaceC40675m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @Nullable
    /* renamed from: p */
    public PrimitiveType mo148214p(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148827s(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: p0 */
    public boolean mo148215p0(@NotNull InterfaceC40674l interfaceC40674l) {
        return InterfaceC36444b.a.m148789X(this, interfaceC40674l);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: q */
    public boolean mo148216q(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148793a0(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: q0 */
    public boolean mo148217q0(@NotNull InterfaceC40664b interfaceC40664b) {
        return InterfaceC36444b.a.m148786U(this, interfaceC40664b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1
    @NotNull
    /* renamed from: r */
    public InterfaceC40669g mo148218r(@NotNull InterfaceC40676n interfaceC40676n) {
        return InterfaceC36444b.a.m148829u(this, interfaceC40676n);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: r0 */
    public boolean mo148219r0(@NotNull InterfaceC40675m interfaceC40675m) {
        return InterfaceC36444b.a.m148779N(this, interfaceC40675m);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: s */
    public InterfaceC40669g mo148220s(@NotNull InterfaceC40664b interfaceC40664b) {
        return InterfaceC36444b.a.m148799d0(this, interfaceC40664b);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: s0 */
    public List<InterfaceC40669g> mo148221s0(@NotNull InterfaceC40676n interfaceC40676n) {
        return InterfaceC36444b.a.m148834z(this, interfaceC40676n);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: t */
    public boolean mo148222t(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148776K(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: t0 */
    public InterfaceC40665c mo148223t0(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148800e(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: u */
    public InterfaceC40676n mo148224u(@NotNull InterfaceC40675m interfaceC40675m, int i11) {
        return InterfaceC36444b.a.m148824q(this, interfaceC40675m, i11);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: u0 */
    public boolean mo148225u0(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148791Z(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: v */
    public InterfaceC40676n mo148226v(@NotNull InterfaceC40682t interfaceC40682t) {
        return InterfaceC36444b.a.m148831w(this, interfaceC40682t);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: v0 */
    public boolean mo148227v0(@NotNull InterfaceC40671i interfaceC40671i) {
        return InterfaceC36444b.a.m148785T(this, interfaceC40671i);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: w0 */
    public InterfaceC40669g mo148229w0(@NotNull InterfaceC40669g interfaceC40669g, boolean z11) {
        return InterfaceC36444b.a.m148823p0(this, interfaceC40669g, z11);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: x0 */
    public InterfaceC40669g mo148231x0(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148801e0(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    /* renamed from: y */
    public boolean mo148232y(@NotNull InterfaceC40669g interfaceC40669g) {
        return InterfaceC36444b.a.m148781P(this, interfaceC40669g);
    }

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: z0 */
    public CaptureStatus mo148235z0(@NotNull InterfaceC40664b interfaceC40664b) {
        return InterfaceC36444b.a.m148814l(this, interfaceC40664b);
    }
}
