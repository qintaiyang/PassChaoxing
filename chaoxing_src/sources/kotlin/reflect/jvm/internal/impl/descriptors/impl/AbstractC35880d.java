package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35880d extends AbstractC35892j implements InterfaceC35967y0 {

    /* renamed from: e */
    public final Variance f134284e;

    /* renamed from: f */
    public final boolean f134285f;

    /* renamed from: g */
    public final int f134286g;

    /* renamed from: h */
    public final InterfaceC36409h<InterfaceC36526z0> f134287h;

    /* renamed from: i */
    public final InterfaceC36409h<AbstractC36484j0> f134288i;

    /* renamed from: j */
    public final InterfaceC36414m f134289j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d$a */
    public class a implements InterfaceC39199a<InterfaceC36526z0> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36414m f134290a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC35963w0 f134291b;

        public a(InterfaceC36414m interfaceC36414m, InterfaceC35963w0 interfaceC35963w0) {
            this.f134290a = interfaceC36414m;
            this.f134291b = interfaceC35963w0;
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC36526z0 invoke() {
            return new c(AbstractC35880d.this, this.f134290a, this.f134291b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d$b */
    public class b implements InterfaceC39199a<AbstractC36484j0> {

        /* renamed from: a */
        public final /* synthetic */ C36206f f134293a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d$b$a */
        public class a implements InterfaceC39199a<MemberScope> {
            public a() {
            }

            @Override // q50.InterfaceC39199a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberScope invoke() {
                return TypeIntersectionScope.m148258k("Scope for type parameter " + b.this.f134293a.m147338b(), AbstractC35880d.this.getUpperBounds());
            }
        }

        public b(C36206f c36206f) {
            this.f134293a = c36206f;
        }

        @Override // q50.InterfaceC39199a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC36484j0 invoke() {
            return KotlinTypeFactory.m148651m(C36520w0.f136148b.m149062h(), AbstractC35880d.this.mo477q(), Collections.EMPTY_LIST, false, new LazyScopeAdapter(new a()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.d$c */
    public class c extends AbstractTypeConstructor {

        /* renamed from: d */
        public final InterfaceC35963w0 f134296d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC35880d f134297e;

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull AbstractC35880d abstractC35880d, InterfaceC36414m interfaceC36414m, InterfaceC35963w0 interfaceC35963w0) {
            super(interfaceC36414m);
            if (interfaceC36414m == null) {
                m145524u(0);
            }
            this.f134297e = abstractC35880d;
            this.f134296d = interfaceC35963w0;
        }

        /* renamed from: u */
        private static /* synthetic */ void m145524u(int i11) {
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? 2 : 3];
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i11 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i11 == 2) {
                objArr[1] = "getParameters";
            } else if (i11 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i11 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i11 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i11 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36486k, kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: c */
        public InterfaceC35860f mo486c() {
            AbstractC35880d abstractC35880d = this.f134297e;
            if (abstractC35880d == null) {
                m145524u(3);
            }
            return abstractC35880d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36486k
        /* renamed from: g */
        public boolean mo145525g(@NotNull InterfaceC35860f interfaceC35860f) {
            if (interfaceC35860f == null) {
                m145524u(9);
            }
            return (interfaceC35860f instanceof InterfaceC35967y0) && DescriptorEquivalenceForOverrides.f135609a.m147928h(this.f134297e, (InterfaceC35967y0) interfaceC35860f, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            List<InterfaceC35967y0> list = Collections.EMPTY_LIST;
            if (list == null) {
                m145524u(2);
            }
            return list;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: k */
        public Collection<AbstractC36466d0> mo488k() {
            List<AbstractC36466d0> listMo145520H0 = this.f134297e.mo145520H0();
            if (listMo145520H0 == null) {
                m145524u(1);
            }
            return listMo145520H0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @Nullable
        /* renamed from: l */
        public AbstractC36466d0 mo145526l() {
            return C40218h.m163386d(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: o */
        public InterfaceC35963w0 mo489o() {
            InterfaceC35963w0 interfaceC35963w0 = this.f134296d;
            if (interfaceC35963w0 == null) {
                m145524u(5);
            }
            return interfaceC35963w0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: q */
        public List<AbstractC36466d0> mo145527q(@NotNull List<AbstractC36466d0> list) {
            if (list == null) {
                m145524u(7);
            }
            List<AbstractC36466d0> listMo145518F0 = this.f134297e.mo145518F0(list);
            if (listMo145518F0 == null) {
                m145524u(8);
            }
            return listMo145518F0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: s */
        public AbstractC35802g mo145453s() {
            AbstractC35802g abstractC35802gM148117j = DescriptorUtilsKt.m148117j(this.f134297e);
            if (abstractC35802gM148117j == null) {
                m145524u(4);
            }
            return abstractC35802gM148117j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* renamed from: t */
        public void mo145528t(@NotNull AbstractC36466d0 abstractC36466d0) {
            if (abstractC36466d0 == null) {
                m145524u(6);
            }
            this.f134297e.mo145519G0(abstractC36466d0);
        }

        public String toString() {
            return this.f134297e.getName().toString();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    /* renamed from: G */
    public boolean mo145402G() {
        return false;
    }

    /* renamed from: G0 */
    public abstract void mo145519G0(@NotNull AbstractC36466d0 abstractC36466d0);

    @NotNull
    /* renamed from: H0 */
    public abstract List<AbstractC36466d0> mo145520H0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35880d(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull Variance variance, boolean z11, int i11, @NotNull InterfaceC35957t0 interfaceC35957t0, @NotNull InterfaceC35963w0 interfaceC35963w0) {
        super(interfaceC35911k, interfaceC35844e, c36206f, interfaceC35957t0);
        if (interfaceC36414m == null) {
            m145517p(0);
        }
        if (interfaceC35911k == null) {
            m145517p(1);
        }
        if (interfaceC35844e == null) {
            m145517p(2);
        }
        if (c36206f == null) {
            m145517p(3);
        }
        if (variance == null) {
            m145517p(4);
        }
        if (interfaceC35957t0 == null) {
            m145517p(5);
        }
        if (interfaceC35963w0 == null) {
            m145517p(6);
        }
        this.f134284e = variance;
        this.f134285f = z11;
        this.f134286g = i11;
        this.f134287h = interfaceC36414m.mo148555d(new a(interfaceC36414m, interfaceC35963w0));
        this.f134288i = interfaceC36414m.mo148555d(new b(c36206f));
        this.f134289j = interfaceC36414m;
    }

    @NotNull
    /* renamed from: F0 */
    public List<AbstractC36466d0> mo145518F0(@NotNull List<AbstractC36466d0> list) {
        if (list == null) {
            m145517p(12);
        }
        if (list == null) {
            m145517p(13);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    /* renamed from: e0 */
    public InterfaceC36414m mo145404e0() {
        InterfaceC36414m interfaceC36414m = this.f134289j;
        if (interfaceC36414m == null) {
            m145517p(14);
        }
        return interfaceC36414m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    public int getIndex() {
        return this.f134286g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    /* renamed from: j */
    public boolean mo145405j() {
        return this.f134285f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    /* renamed from: l */
    public Variance mo145406l() {
        Variance variance = this.f134284e;
        if (variance == null) {
            m145517p(7);
        }
        return variance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public final InterfaceC36526z0 mo477q() {
        InterfaceC36526z0 interfaceC36526z0Invoke = this.f134287h.invoke();
        if (interfaceC36526z0Invoke == null) {
            m145517p(9);
        }
        return interfaceC36526z0Invoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 mo145407u() {
        AbstractC36484j0 abstractC36484j0Invoke = this.f134288i.invoke();
        if (abstractC36484j0Invoke == null) {
            m145517p(10);
        }
        return abstractC36484j0Invoke;
    }

    /* renamed from: p */
    private static /* synthetic */ void m145517p(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i12 = 2;
                break;
            case 12:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i11) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return interfaceC35915m.mo145576h(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: a */
    public InterfaceC35967y0 mo145348a() {
        InterfaceC35967y0 interfaceC35967y0 = (InterfaceC35967y0) super.mo145348a();
        if (interfaceC35967y0 == null) {
            m145517p(11);
        }
        return interfaceC35967y0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0
    @NotNull
    public List<AbstractC36466d0> getUpperBounds() {
        List<AbstractC36466d0> listMo145452i = ((c) mo477q()).mo145452i();
        if (listMo145452i == null) {
            m145517p(8);
        }
        return listMo145452i;
    }
}
