package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collection;
import java.util.List;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35885f0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36476g1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36365j extends AbstractTypeAliasDescriptor implements InterfaceC36361f {

    /* renamed from: h */
    @NotNull
    public final InterfaceC36414m f135862h;

    /* renamed from: i */
    @NotNull
    public final ProtoBuf.TypeAlias f135863i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC35272c f135864j;

    /* renamed from: k */
    @NotNull
    public final C35276g f135865k;

    /* renamed from: l */
    @NotNull
    public final C35277h f135866l;

    /* renamed from: m */
    @Nullable
    public final InterfaceC36360e f135867m;

    /* renamed from: n */
    public Collection<? extends InterfaceC35885f0> f135868n;

    /* renamed from: o */
    public AbstractC36484j0 f135869o;

    /* renamed from: p */
    public AbstractC36484j0 f135870p;

    /* renamed from: q */
    public List<? extends InterfaceC35967y0> f135871q;

    /* renamed from: r */
    public AbstractC36484j0 f135872r;

    /* JADX WARN: Illegal instructions before constructor call */
    public C36365j(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35911k containingDeclaration, @NotNull InterfaceC35844e annotations, @NotNull C36206f name, @NotNull AbstractC35954s visibility, @NotNull ProtoBuf.TypeAlias proto, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull C35277h versionRequirementTable, @Nullable InterfaceC36360e interfaceC36360e) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(visibility, "visibility");
        C35645f0.m144276p(proto, "proto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(versionRequirementTable, "versionRequirementTable");
        InterfaceC35957t0 NO_SOURCE = InterfaceC35957t0.f134543a;
        C35645f0.m144275o(NO_SOURCE, "NO_SOURCE");
        super(containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f135862h = storageManager;
        this.f135863i = proto;
        this.f135864j = nameResolver;
        this.f135865k = typeTable;
        this.f135866l = versionRequirementTable;
        this.f135867m = interfaceC36360e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: C */
    public C35276g mo148462C() {
        return this.f135865k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    @NotNull
    /* renamed from: I0 */
    public List<InterfaceC35967y0> mo145446I0() {
        List list = this.f135871q;
        if (list != null) {
            return list;
        }
        C35645f0.m144260S("typeConstructorParameters");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.TypeAlias mo148463M() {
        return this.f135863i;
    }

    @NotNull
    /* renamed from: L0 */
    public C35277h m148475L0() {
        return this.f135866l;
    }

    /* renamed from: M0 */
    public final void m148476M0(@NotNull List<? extends InterfaceC35967y0> declaredTypeParameters, @NotNull AbstractC36484j0 underlyingType, @NotNull AbstractC36484j0 expandedType) {
        C35645f0.m144276p(declaredTypeParameters, "declaredTypeParameters");
        C35645f0.m144276p(underlyingType, "underlyingType");
        C35645f0.m144276p(expandedType, "expandedType");
        m145447J0(declaredTypeParameters);
        this.f135869o = underlyingType;
        this.f135870p = expandedType;
        this.f135871q = TypeParameterUtilsKt.m145378d(this);
        this.f135872r = m145443F0();
        this.f135868n = m145445H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35965x0 mo145415c(@NotNull TypeSubstitutor substitutor) {
        C35645f0.m144276p(substitutor, "substitutor");
        if (substitutor.m148707k()) {
            return this;
        }
        InterfaceC36414m interfaceC36414mMo145448e0 = mo145448e0();
        InterfaceC35911k containingDeclaration = mo468b();
        C35645f0.m144275o(containingDeclaration, "containingDeclaration");
        InterfaceC35844e annotations = getAnnotations();
        C35645f0.m144275o(annotations, "annotations");
        C36206f name = getName();
        C35645f0.m144275o(name, "name");
        C36365j c36365j = new C36365j(interfaceC36414mMo145448e0, containingDeclaration, annotations, name, getVisibility(), mo148463M(), mo148464b0(), mo148462C(), m148475L0(), mo148465c0());
        List<InterfaceC35967y0> listMo482v = mo482v();
        AbstractC36484j0 abstractC36484j0Mo145858z0 = mo145858z0();
        Variance variance = Variance.INVARIANT;
        AbstractC36466d0 abstractC36466d0M148709n = substitutor.m148709n(abstractC36484j0Mo145858z0, variance);
        C35645f0.m144275o(abstractC36466d0M148709n, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        AbstractC36484j0 abstractC36484j0M148901a = C36476g1.m148901a(abstractC36466d0M148709n);
        AbstractC36466d0 abstractC36466d0M148709n2 = substitutor.m148709n(mo145856a0(), variance);
        C35645f0.m144275o(abstractC36466d0M148709n2, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        c36365j.m148476M0(listMo482v, abstractC36484j0M148901a, C36476g1.m148901a(abstractC36466d0M148709n2));
        return c36365j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0
    @NotNull
    /* renamed from: a0 */
    public AbstractC36484j0 mo145856a0() {
        AbstractC36484j0 abstractC36484j0 = this.f135870p;
        if (abstractC36484j0 != null) {
            return abstractC36484j0;
        }
        C35645f0.m144260S("expandedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: b0 */
    public InterfaceC35272c mo148464b0() {
        return this.f135864j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @Nullable
    /* renamed from: c0 */
    public InterfaceC36360e mo148465c0() {
        return this.f135867m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    @NotNull
    /* renamed from: e0 */
    public InterfaceC36414m mo145448e0() {
        return this.f135862h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: u */
    public AbstractC36484j0 mo145407u() {
        AbstractC36484j0 abstractC36484j0 = this.f135872r;
        if (abstractC36484j0 != null) {
            return abstractC36484j0;
        }
        C35645f0.m144260S("defaultTypeImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0
    @NotNull
    /* renamed from: z0 */
    public AbstractC36484j0 mo145858z0() {
        AbstractC36484j0 abstractC36484j0 = this.f135869o;
        if (abstractC36484j0 != null) {
            return abstractC36484j0;
        }
        C35645f0.m144260S("underlyingType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0
    @Nullable
    /* renamed from: m */
    public InterfaceC35854d mo145857m() {
        if (C36469e0.m148892a(mo145856a0())) {
            return null;
        }
        InterfaceC35860f interfaceC35860fMo486c = mo145856a0().mo148013J0().mo486c();
        if (!(interfaceC35860fMo486c instanceof InterfaceC35854d)) {
            return null;
        }
        return (InterfaceC35854d) interfaceC35860fMo486c;
    }
}
