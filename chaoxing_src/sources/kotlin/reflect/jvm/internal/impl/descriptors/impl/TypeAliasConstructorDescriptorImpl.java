package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36496n0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import r60.InterfaceC39472f;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeAliasConstructorDescriptorImpl extends AbstractC35897o implements InterfaceC35885f0 {

    /* renamed from: E */
    @NotNull
    public final InterfaceC36414m f134255E;

    /* renamed from: F */
    @NotNull
    public final InterfaceC35965x0 f134256F;

    /* renamed from: G */
    @NotNull
    public final InterfaceC36410i f134257G;

    /* renamed from: H */
    @NotNull
    public InterfaceC35851c f134258H;

    /* renamed from: J */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134254J = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* renamed from: I */
    @NotNull
    public static final C35872a f134253I = new C35872a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1559#2:239\n1590#2,4:240\n*S KotlinDebug\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n*L\n209#1:239\n209#1:240,4\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl$a */
    public static final class C35872a {
        public /* synthetic */ C35872a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35872a() {
        }

        @Nullable
        /* renamed from: b */
        public final InterfaceC35885f0 m145490b(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35965x0 typeAliasDescriptor, @NotNull InterfaceC35851c constructor) {
            InterfaceC35851c interfaceC35851cMo145415c;
            List<InterfaceC35926r0> listM142535J;
            C35645f0.m144276p(storageManager, "storageManager");
            C35645f0.m144276p(typeAliasDescriptor, "typeAliasDescriptor");
            C35645f0.m144276p(constructor, "constructor");
            TypeSubstitutor typeSubstitutorM145491c = m145491c(typeAliasDescriptor);
            if (typeSubstitutorM145491c == null || (interfaceC35851cMo145415c = constructor.mo145415c(typeSubstitutorM145491c)) == null) {
                return null;
            }
            InterfaceC35844e annotations = constructor.getAnnotations();
            CallableMemberDescriptor.Kind kindMo145351h = constructor.mo145351h();
            C35645f0.m144275o(kindMo145351h, "constructor.kind");
            InterfaceC35957t0 source = typeAliasDescriptor.getSource();
            C35645f0.m144275o(source, "typeAliasDescriptor.source");
            TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = new TypeAliasConstructorDescriptorImpl(storageManager, typeAliasDescriptor, interfaceC35851cMo145415c, null, annotations, kindMo145351h, source, null);
            List<InterfaceC35850b1> listM145607K0 = AbstractC35897o.m145607K0(typeAliasConstructorDescriptorImpl, constructor.mo145382g(), typeSubstitutorM145491c);
            if (listM145607K0 == null) {
                return null;
            }
            AbstractC36484j0 abstractC36484j0M148740c = C36433b0.m148740c(interfaceC35851cMo145415c.getReturnType().mo148888M0());
            AbstractC36484j0 abstractC36484j0Mo145407u = typeAliasDescriptor.mo145407u();
            C35645f0.m144275o(abstractC36484j0Mo145407u, "typeAliasDescriptor.defaultType");
            AbstractC36484j0 abstractC36484j0M148969j = C36496n0.m148969j(abstractC36484j0M148740c, abstractC36484j0Mo145407u);
            InterfaceC35926r0 interfaceC35926r0Mo145381d0 = constructor.mo145381d0();
            InterfaceC35926r0 interfaceC35926r0M147994i = interfaceC35926r0Mo145381d0 != null ? C36270c.m147994i(typeAliasConstructorDescriptorImpl, typeSubstitutorM145491c.m148709n(interfaceC35926r0Mo145381d0.getType(), Variance.INVARIANT), InterfaceC35844e.f134204w0.m145396b()) : null;
            InterfaceC35854d interfaceC35854dMo145857m = typeAliasDescriptor.mo145857m();
            if (interfaceC35854dMo145857m != null) {
                List<InterfaceC35926r0> listMo145379B0 = constructor.mo145379B0();
                C35645f0.m144275o(listMo145379B0, "constructor.contextReceiverParameters");
                List<InterfaceC35926r0> list = listMo145379B0;
                listM142535J = new ArrayList<>(C35384i0.m142570d0(list, 10));
                int i11 = 0;
                for (Object obj : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        C35381h0.m142553b0();
                    }
                    InterfaceC35926r0 interfaceC35926r0 = (InterfaceC35926r0) obj;
                    AbstractC36466d0 abstractC36466d0M148709n = typeSubstitutorM145491c.m148709n(interfaceC35926r0.getType(), Variance.INVARIANT);
                    InterfaceC39474h value = interfaceC35926r0.getValue();
                    C35645f0.m144274n(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listM142535J.add(C36270c.m147988c(interfaceC35854dMo145857m, abstractC36466d0M148709n, ((InterfaceC39472f) value).mo160260a(), InterfaceC35844e.f134204w0.m145396b(), i11));
                    i11 = i12;
                }
            } else {
                listM142535J = C35381h0.m142535J();
            }
            typeAliasConstructorDescriptorImpl.mo145531N0(interfaceC35926r0M147994i, null, listM142535J, typeAliasDescriptor.mo482v(), listM145607K0, abstractC36484j0M148969j, Modality.FINAL, typeAliasDescriptor.getVisibility());
            return typeAliasConstructorDescriptorImpl;
        }

        /* renamed from: c */
        public final TypeSubstitutor m145491c(InterfaceC35965x0 interfaceC35965x0) {
            if (interfaceC35965x0.mo145857m() == null) {
                return null;
            }
            return TypeSubstitutor.m148700f(interfaceC35965x0.mo145856a0());
        }
    }

    public /* synthetic */ TypeAliasConstructorDescriptorImpl(InterfaceC36414m interfaceC36414m, InterfaceC35965x0 interfaceC35965x0, InterfaceC35851c interfaceC35851c, InterfaceC35885f0 interfaceC35885f0, InterfaceC35844e interfaceC35844e, CallableMemberDescriptor.Kind kind, InterfaceC35957t0 interfaceC35957t0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36414m, interfaceC35965x0, interfaceC35851c, interfaceC35885f0, interfaceC35844e, kind, interfaceC35957t0);
    }

    public TypeAliasConstructorDescriptorImpl(InterfaceC36414m interfaceC36414m, InterfaceC35965x0 interfaceC35965x0, final InterfaceC35851c interfaceC35851c, InterfaceC35885f0 interfaceC35885f0, InterfaceC35844e interfaceC35844e, CallableMemberDescriptor.Kind kind, InterfaceC35957t0 interfaceC35957t0) {
        super(interfaceC35965x0, interfaceC35885f0, interfaceC35844e, C36208h.f135315j, kind, interfaceC35957t0);
        this.f134255E = interfaceC36414m;
        this.f134256F = interfaceC35965x0;
        m145617R0(m145486k1().mo473j0());
        this.f134257G = interfaceC36414m.mo148556e(new InterfaceC39199a<TypeAliasConstructorDescriptorImpl>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final TypeAliasConstructorDescriptorImpl invoke() {
                InterfaceC36414m interfaceC36414mM145481e0 = this.this$0.m145481e0();
                InterfaceC35965x0 interfaceC35965x0M145486k1 = this.this$0.m145486k1();
                InterfaceC35851c interfaceC35851c2 = interfaceC35851c;
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = this.this$0;
                InterfaceC35844e annotations = interfaceC35851c2.getAnnotations();
                CallableMemberDescriptor.Kind kindMo145351h = interfaceC35851c.mo145351h();
                C35645f0.m144275o(kindMo145351h, "underlyingConstructorDescriptor.kind");
                InterfaceC35957t0 source = this.this$0.m145486k1().getSource();
                C35645f0.m144275o(source, "typeAliasDescriptor.source");
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl2 = new TypeAliasConstructorDescriptorImpl(interfaceC36414mM145481e0, interfaceC35965x0M145486k1, interfaceC35851c2, typeAliasConstructorDescriptorImpl, annotations, kindMo145351h, source, null);
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl3 = this.this$0;
                InterfaceC35851c interfaceC35851c3 = interfaceC35851c;
                TypeSubstitutor typeSubstitutorM145491c = TypeAliasConstructorDescriptorImpl.f134253I.m145491c(typeAliasConstructorDescriptorImpl3.m145486k1());
                if (typeSubstitutorM145491c == null) {
                    return null;
                }
                InterfaceC35926r0 interfaceC35926r0Mo145381d0 = interfaceC35851c3.mo145381d0();
                InterfaceC35926r0 interfaceC35926r0Mo145415c = interfaceC35926r0Mo145381d0 != null ? interfaceC35926r0Mo145381d0.mo145415c(typeSubstitutorM145491c) : null;
                List<InterfaceC35926r0> listMo145379B0 = interfaceC35851c3.mo145379B0();
                C35645f0.m144275o(listMo145379B0, "underlyingConstructorDes…contextReceiverParameters");
                List<InterfaceC35926r0> list = listMo145379B0;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC35926r0) it.next()).mo145415c(typeSubstitutorM145491c));
                }
                typeAliasConstructorDescriptorImpl2.mo145531N0(null, interfaceC35926r0Mo145415c, arrayList, typeAliasConstructorDescriptorImpl3.m145486k1().mo482v(), typeAliasConstructorDescriptorImpl3.mo145382g(), typeAliasConstructorDescriptorImpl3.getReturnType(), Modality.FINAL, typeAliasConstructorDescriptorImpl3.m145486k1().getVisibility());
                return typeAliasConstructorDescriptorImpl2;
            }
        });
        this.f134258H = interfaceC35851c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35885f0
    @NotNull
    /* renamed from: H */
    public InterfaceC35851c mo145479H() {
        return this.f134258H;
    }

    @NotNull
    /* renamed from: e0 */
    public final InterfaceC36414m m145481e0() {
        return this.f134255E;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35885f0 mo145350f0(@NotNull InterfaceC35911k newOwner, @NotNull Modality modality, @NotNull AbstractC35954s visibility, @NotNull CallableMemberDescriptor.Kind kind, boolean z11) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(modality, "modality");
        C35645f0.m144276p(visibility, "visibility");
        C35645f0.m144276p(kind, "kind");
        InterfaceC35962w interfaceC35962wBuild = mo145536o().mo145680r(newOwner).mo145679q(modality).mo145678p(visibility).mo145681s(kind).mo145672j(z11).build();
        C35645f0.m144274n(interfaceC35962wBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC35885f0) interfaceC35962wBuild;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptorImpl mo494H0(@NotNull InterfaceC35911k newOwner, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e annotations, @NotNull InterfaceC35957t0 source) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(source, "source");
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind != kind2) {
            CallableMemberDescriptor.Kind kind3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
        }
        return new TypeAliasConstructorDescriptorImpl(this.f134255E, m145486k1(), mo145479H(), this, annotations, kind2, source);
    }

    @NotNull
    /* renamed from: k1 */
    public InterfaceC35965x0 m145486k1() {
        return this.f134256F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @Nullable
    /* renamed from: l1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35885f0 mo145415c(@NotNull TypeSubstitutor substitutor) {
        C35645f0.m144276p(substitutor, "substitutor");
        InterfaceC35962w interfaceC35962wMo145415c = super.mo145415c(substitutor);
        C35645f0.m144274n(interfaceC35962wMo145415c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = (TypeAliasConstructorDescriptorImpl) interfaceC35962wMo145415c;
        TypeSubstitutor typeSubstitutorM148700f = TypeSubstitutor.m148700f(typeAliasConstructorDescriptorImpl.getReturnType());
        C35645f0.m144275o(typeSubstitutorM148700f, "create(substitutedTypeAliasConstructor.returnType)");
        InterfaceC35851c interfaceC35851cMo145415c = mo145479H().mo145348a().mo145415c(typeSubstitutorM148700f);
        if (interfaceC35851cMo145415c == null) {
            return null;
        }
        typeAliasConstructorDescriptorImpl.f134258H = interfaceC35851cMo145415c;
        return typeAliasConstructorDescriptorImpl;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    /* renamed from: L */
    public InterfaceC35854d mo145480L() {
        InterfaceC35854d interfaceC35854dMo145480L = mo145479H().mo145480L();
        C35645f0.m144275o(interfaceC35854dMo145480L, "underlyingConstructorDescriptor.constructedClass");
        return interfaceC35854dMo145480L;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    @NotNull
    public AbstractC36466d0 getReturnType() {
        AbstractC36466d0 returnType = super.getReturnType();
        C35645f0.m144273m(returnType);
        return returnType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35965x0 mo468b() {
        return m145486k1();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35892j
    @NotNull
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public InterfaceC35885f0 mo145348a() {
        InterfaceC35962w interfaceC35962wMo145348a = super.mo145348a();
        C35645f0.m144274n(interfaceC35962wMo145348a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC35885f0) interfaceC35962wMo145348a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j
    /* renamed from: n0 */
    public boolean mo145488n0() {
        return mo145479H().mo145488n0();
    }
}
