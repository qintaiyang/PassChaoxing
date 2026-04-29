package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractTypeAliasDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1603#2,9:128\n1855#2:137\n1856#2:139\n1612#2:140\n1#3:138\n*S KotlinDebug\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n*L\n67#1:128,9\n67#1:137\n67#1:139\n67#1:140\n67#1:138\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractTypeAliasDescriptor extends AbstractC35892j implements InterfaceC35965x0 {

    /* renamed from: e */
    @NotNull
    public final AbstractC35954s f134232e;

    /* renamed from: f */
    public List<? extends InterfaceC35967y0> f134233f;

    /* renamed from: g */
    @NotNull
    public final C35870a f134234g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$a */
    public static final class C35870a implements InterfaceC36526z0 {
        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return true;
        }

        public C35870a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: a */
        public InterfaceC36526z0 mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceC35965x0 mo486c() {
            return AbstractTypeAliasDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            return AbstractTypeAliasDescriptor.this.mo145446I0();
        }

        @NotNull
        public String toString() {
            return "[typealias " + mo486c().getName().m147338b() + ']';
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: i */
        public Collection<AbstractC36466d0> mo145452i() {
            Collection<AbstractC36466d0> collectionMo145452i = mo486c().mo145858z0().mo148013J0().mo145452i();
            C35645f0.m144275o(collectionMo145452i, "declarationDescriptor.un…pe.constructor.supertypes");
            return collectionMo145452i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: s */
        public AbstractC35802g mo145453s() {
            return DescriptorUtilsKt.m148117j(mo486c());
        }
    }

    @NotNull
    /* renamed from: I0 */
    public abstract List<InterfaceC35967y0> mo145446I0();

    @NotNull
    /* renamed from: e0 */
    public abstract InterfaceC36414m mo145448e0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeAliasDescriptor(@NotNull InterfaceC35911k containingDeclaration, @NotNull InterfaceC35844e annotations, @NotNull C36206f name, @NotNull InterfaceC35957t0 sourceElement, @NotNull AbstractC35954s visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(sourceElement, "sourceElement");
        C35645f0.m144276p(visibilityImpl, "visibilityImpl");
        this.f134232e = visibilityImpl;
        this.f134234g = new C35870a();
    }

    /* renamed from: J0 */
    public final void m145447J0(@NotNull List<? extends InterfaceC35967y0> declaredTypeParameters) {
        C35645f0.m144276p(declaredTypeParameters, "declaredTypeParameters");
        this.f134233f = declaredTypeParameters;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> visitor, D d11) {
        C35645f0.m144276p(visitor, "visitor");
        return visitor.mo145577i(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        return this.f134232e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        return Modality.FINAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        return this.f134234g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    @NotNull
    public String toString() {
        return "typealias " + getName().m147338b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        List list = this.f134233f;
        if (list != null) {
            return list;
        }
        C35645f0.m144260S("declaredTypeParametersImpl");
        return null;
    }

    @NotNull
    /* renamed from: F0 */
    public final AbstractC36484j0 m145443F0() {
        MemberScope memberScopeMo145417J;
        InterfaceC35854d interfaceC35854dMo145857m = mo145857m();
        if (interfaceC35854dMo145857m == null || (memberScopeMo145417J = interfaceC35854dMo145857m.mo145417J()) == null) {
            memberScopeMo145417J = MemberScope.C36317b.f135693b;
        }
        AbstractC36484j0 abstractC36484j0M148936u = C36482i1.m148936u(this, memberScopeMo145417J, new InterfaceC39210l<AbstractC36448f, AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$computeDefaultType$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            public final AbstractC36484j0 invoke(AbstractC36448f abstractC36448f) {
                InterfaceC35860f interfaceC35860fMo148844f = abstractC36448f.mo148844f(this.this$0);
                if (interfaceC35860fMo148844f != null) {
                    return interfaceC35860fMo148844f.mo145407u();
                }
                return null;
            }
        });
        C35645f0.m144275o(abstractC36484j0M148936u, "@OptIn(TypeRefinement::c…s)?.defaultType\n        }");
        return abstractC36484j0M148936u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35965x0 mo145348a() {
        InterfaceC35917n interfaceC35917nMo145348a = super.mo145348a();
        C35645f0.m144274n(interfaceC35917nMo145348a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (InterfaceC35965x0) interfaceC35917nMo145348a;
    }

    @NotNull
    /* renamed from: H0 */
    public final Collection<InterfaceC35885f0> m145445H0() {
        InterfaceC35854d interfaceC35854dMo145857m = mo145857m();
        if (interfaceC35854dMo145857m == null) {
            return C35381h0.m142535J();
        }
        Collection<InterfaceC35851c> collectionMo469f = interfaceC35854dMo145857m.mo469f();
        C35645f0.m144275o(collectionMo469f, "classDescriptor.constructors");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35851c it : collectionMo469f) {
            TypeAliasConstructorDescriptorImpl.C35872a c35872a = TypeAliasConstructorDescriptorImpl.f134253I;
            InterfaceC36414m interfaceC36414mMo145448e0 = mo145448e0();
            C35645f0.m144275o(it, "it");
            InterfaceC35885f0 interfaceC35885f0M145490b = c35872a.m145490b(interfaceC36414mMo145448e0, this, it);
            if (interfaceC35885f0M145490b != null) {
                arrayList.add(interfaceC35885f0M145490b);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
        return C36482i1.m148918c(mo145858z0(), new InterfaceC39210l<AbstractC36491l1, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$isInner$1
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
            @Override // q50.InterfaceC39210l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Boolean invoke(AbstractC36491l1 type) {
                boolean z11;
                C35645f0.m144275o(type, "type");
                if (!C36469e0.m148892a(type)) {
                    AbstractTypeAliasDescriptor abstractTypeAliasDescriptor = this.this$0;
                    InterfaceC35860f interfaceC35860fMo486c = type.mo148013J0().mo486c();
                    z11 = (interfaceC35860fMo486c instanceof InterfaceC35967y0) && !C35645f0.m144267g(((InterfaceC35967y0) interfaceC35860fMo486c).mo468b(), abstractTypeAliasDescriptor);
                }
                return Boolean.valueOf(z11);
            }
        });
    }
}
