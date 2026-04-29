package kotlin.reflect.jvm.internal;

import d60.C32406f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.C35681x0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36110j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KTypeParameterImpl implements InterfaceC36579s, InterfaceC36559l {

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f133896d = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* renamed from: a */
    @NotNull
    public final InterfaceC35967y0 f133897a;

    /* renamed from: b */
    @NotNull
    public final C36564q.a f133898b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36562o f133899c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KTypeParameterImpl$a */
    public /* synthetic */ class C35768a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133900a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133900a = iArr;
        }
    }

    public KTypeParameterImpl(@Nullable InterfaceC36562o interfaceC36562o, @NotNull InterfaceC35967y0 descriptor) {
        KClassImpl<?> kClassImplM145059c;
        Object objMo145403X;
        C35645f0.m144276p(descriptor, "descriptor");
        this.f133897a = descriptor;
        this.f133898b = C36564q.m149194d(new InterfaceC39199a<List<? extends KTypeImpl>>() { // from class: kotlin.reflect.jvm.internal.KTypeParameterImpl$upperBounds$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            public final List<? extends KTypeImpl> invoke() {
                List<AbstractC36466d0> upperBounds = this.this$0.mo144957d().getUpperBounds();
                C35645f0.m144275o(upperBounds, "descriptor.upperBounds");
                List<AbstractC36466d0> list = upperBounds;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new KTypeImpl((AbstractC36466d0) it.next(), null, 2, null));
                }
                return arrayList;
            }
        });
        if (interfaceC36562o == null) {
            InterfaceC35911k interfaceC35911kMo468b = mo144957d().mo468b();
            C35645f0.m144275o(interfaceC35911kMo468b, "descriptor.containingDeclaration");
            if (interfaceC35911kMo468b instanceof InterfaceC35854d) {
                objMo145403X = m145059c((InterfaceC35854d) interfaceC35911kMo468b);
            } else {
                if (!(interfaceC35911kMo468b instanceof CallableMemberDescriptor)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + interfaceC35911kMo468b);
                }
                InterfaceC35911k interfaceC35911kMo468b2 = ((CallableMemberDescriptor) interfaceC35911kMo468b).mo468b();
                C35645f0.m144275o(interfaceC35911kMo468b2, "declaration.containingDeclaration");
                if (interfaceC35911kMo468b2 instanceof InterfaceC35854d) {
                    kClassImplM145059c = m145059c((InterfaceC35854d) interfaceC35911kMo468b2);
                } else {
                    InterfaceC36361f interfaceC36361f = interfaceC35911kMo468b instanceof InterfaceC36361f ? (InterfaceC36361f) interfaceC35911kMo468b : null;
                    if (interfaceC36361f == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + interfaceC35911kMo468b);
                    }
                    InterfaceC35725d interfaceC35725dM158883i = C38917b.m158883i(m145057a(interfaceC36361f));
                    C35645f0.m144274n(interfaceC35725dM158883i, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    kClassImplM145059c = (KClassImpl) interfaceC35725dM158883i;
                }
                objMo145403X = interfaceC35911kMo468b.mo145403X(new C35789h(kClassImplM145059c), C35487h2.f133515a);
            }
            C35645f0.m144275o(objMo145403X, "when (val declaration = … $declaration\")\n        }");
            interfaceC36562o = (InterfaceC36562o) objMo145403X;
        }
        this.f133899c = interfaceC36562o;
    }

    @Override // kotlin.reflect.jvm.internal.InterfaceC36559l
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC35967y0 mo144957d() {
        return this.f133897a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof KTypeParameterImpl)) {
            return false;
        }
        KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) obj;
        return C35645f0.m144267g(this.f133899c, kTypeParameterImpl.f133899c) && C35645f0.m144267g(getName(), kTypeParameterImpl.getName());
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    public List<InterfaceC36578r> getUpperBounds() {
        T tM149198b = this.f133898b.m149198b(this, f133896d[0]);
        C35645f0.m144275o(tM149198b, "<get-upperBounds>(...)");
        return (List) tM149198b;
    }

    public int hashCode() {
        return (this.f133899c.hashCode() * 31) + getName().hashCode();
    }

    @NotNull
    public String toString() {
        return C35681x0.f133723f.m144500a(this);
    }

    /* renamed from: a */
    public final Class<?> m145057a(InterfaceC36361f interfaceC36361f) {
        C36110j c36110j;
        Object objM146624g;
        Class<?> clsM132036e;
        InterfaceC36360e interfaceC36360eMo148465c0 = interfaceC36361f.mo148465c0();
        C32406f c32406f = null;
        if (interfaceC36360eMo148465c0 instanceof C36110j) {
            c36110j = (C36110j) interfaceC36360eMo148465c0;
        } else {
            c36110j = null;
        }
        if (c36110j != null) {
            objM146624g = c36110j.m146624g();
        } else {
            objM146624g = null;
        }
        if (objM146624g instanceof C32406f) {
            c32406f = (C32406f) objM146624g;
        }
        if (c32406f != null && (clsM132036e = c32406f.m132036e()) != null) {
            return clsM132036e;
        }
        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + interfaceC36361f);
    }

    /* renamed from: c */
    public final KClassImpl<?> m145059c(InterfaceC35854d interfaceC35854d) {
        InterfaceC35725d interfaceC35725dM158883i;
        Class<?> clsM149229p = C36569v.m149229p(interfaceC35854d);
        if (clsM149229p != null) {
            interfaceC35725dM158883i = C38917b.m158883i(clsM149229p);
        } else {
            interfaceC35725dM158883i = null;
        }
        KClassImpl<?> kClassImpl = (KClassImpl) interfaceC35725dM158883i;
        if (kClassImpl != null) {
            return kClassImpl;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + interfaceC35854d.mo468b());
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    public String getName() {
        String strM147338b = mo144957d().getName().m147338b();
        C35645f0.m144275o(strM147338b, "descriptor.name.asString()");
        return strM147338b;
    }

    @Override // kotlin.reflect.InterfaceC36579s
    /* renamed from: j */
    public boolean mo144498j() {
        return mo144957d().mo145405j();
    }

    @Override // kotlin.reflect.InterfaceC36579s
    @NotNull
    /* renamed from: l */
    public KVariance mo144499l() {
        int i11 = C35768a.f133900a[mo144957d().mo145406l().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    return KVariance.OUT;
                }
                throw new NoWhenBranchMatchedException();
            }
            return KVariance.f133776IN;
        }
        return KVariance.INVARIANT;
    }
}
