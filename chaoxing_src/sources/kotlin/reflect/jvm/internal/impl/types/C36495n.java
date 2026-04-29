package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35887g0;
import kotlin.reflect.jvm.internal.impl.types.checker.C36450h;
import kotlin.reflect.jvm.internal.impl.types.checker.C36455m;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36454l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import v60.InterfaceC40665c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36495n extends AbstractC36499p implements InterfaceC36489l, InterfaceC40665c {

    /* renamed from: d */
    @NotNull
    public static final a f136116d = new a(null);

    /* renamed from: b */
    @NotNull
    public final AbstractC36484j0 f136117b;

    /* renamed from: c */
    public final boolean f136118c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: c */
        public static /* synthetic */ C36495n m148956c(a aVar, AbstractC36491l1 abstractC36491l1, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            if ((i11 & 4) != 0) {
                z12 = false;
            }
            return aVar.m148958b(abstractC36491l1, z11, z12);
        }

        @InterfaceC38926k
        @Nullable
        /* renamed from: b */
        public final C36495n m148958b(@NotNull AbstractC36491l1 type, boolean z11, boolean z12) {
            C35645f0.m144276p(type, "type");
            if (type instanceof C36495n) {
                return (C36495n) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z12 && !m148959d(type, z11)) {
                return null;
            }
            if (type instanceof AbstractC36523y) {
                AbstractC36523y abstractC36523y = (AbstractC36523y) type;
                C35645f0.m144267g(abstractC36523y.m149067R0().mo148013J0(), abstractC36523y.m149068S0().mo148013J0());
            }
            return new C36495n(C36433b0.m148740c(type).mo146400Q0(false), z11, defaultConstructorMarker);
        }

        /* renamed from: a */
        public final boolean m148957a(AbstractC36491l1 abstractC36491l1) {
            if (!(abstractC36491l1.mo148013J0() instanceof InterfaceC36454l) && !(abstractC36491l1.mo148013J0().mo486c() instanceof InterfaceC35967y0) && !(abstractC36491l1 instanceof C36450h) && !(abstractC36491l1 instanceof C36502q0)) {
                return false;
            }
            return true;
        }

        /* renamed from: d */
        public final boolean m148959d(AbstractC36491l1 abstractC36491l1, boolean z11) {
            C35887g0 c35887g0;
            if (!m148957a(abstractC36491l1)) {
                return false;
            }
            if (abstractC36491l1 instanceof C36502q0) {
                return C36482i1.m148927l(abstractC36491l1);
            }
            InterfaceC35860f interfaceC35860fMo486c = abstractC36491l1.mo148013J0().mo486c();
            if (interfaceC35860fMo486c instanceof C35887g0) {
                c35887g0 = (C35887g0) interfaceC35860fMo486c;
            } else {
                c35887g0 = null;
            }
            if (c35887g0 != null && !c35887g0.m145560P0()) {
                return true;
            }
            if (z11 && (abstractC36491l1.mo148013J0().mo486c() instanceof InterfaceC35967y0)) {
                return C36482i1.m148927l(abstractC36491l1);
            }
            return !C36455m.f136073a.m148867a(abstractC36491l1);
        }
    }

    public /* synthetic */ C36495n(AbstractC36484j0 abstractC36484j0, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC36484j0, z11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p, kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return false;
    }

    public C36495n(AbstractC36484j0 abstractC36484j0, boolean z11) {
        this.f136117b = abstractC36484j0;
        this.f136118c = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        return z11 ? mo146402S0().mo146400Q0(z11) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36495n(mo146402S0().mo146273P0(newAttributes), this.f136118c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: S0 */
    public AbstractC36484j0 mo146402S0() {
        return this.f136117b;
    }

    @NotNull
    /* renamed from: V0 */
    public final AbstractC36484j0 m148954V0() {
        return this.f136117b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36499p
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C36495n mo146403U0(@NotNull AbstractC36484j0 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        return new C36495n(delegate, this.f136118c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    @NotNull
    /* renamed from: q0 */
    public AbstractC36466d0 mo146407q0(@NotNull AbstractC36466d0 replacement) {
        C35645f0.m144276p(replacement, "replacement");
        return C36496n0.m148964e(replacement.mo148888M0(), this.f136118c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    public String toString() {
        return mo146402S0() + " & Any";
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36489l
    /* renamed from: F0 */
    public boolean mo146398F0() {
        if (!(mo146402S0().mo148013J0() instanceof InterfaceC36454l) && !(mo146402S0().mo148013J0().mo486c() instanceof InterfaceC35967y0)) {
            return false;
        }
        return true;
    }
}
