package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import c50.C3132g;
import h60.InterfaceC33558a;
import h60.InterfaceC33568g;
import h60.InterfaceC33571j;
import h60.InterfaceC33585x;
import h60.InterfaceC33586y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35824i;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35884f;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.C36001g;
import kotlin.reflect.jvm.internal.impl.load.java.C36035m;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.java.C36090x;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35994c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36009c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36031a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36032b;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36205e;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36296t;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36323e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36432b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n1747#2,3:323\n1747#2,3:326\n1603#2,9:329\n1855#2:338\n1856#2:340\n1612#2:341\n1045#2:342\n1#3:339\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n185#1:323,3\n188#1:326,3\n200#1:329,9\n200#1:338\n200#1:340\n200#1:341\n202#1:342\n200#1:339\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaClassDescriptor extends AbstractC35884f implements InterfaceC35994c {

    /* renamed from: j */
    @NotNull
    public final C36010d f134722j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC33568g f134723k;

    /* renamed from: l */
    @Nullable
    public final InterfaceC35854d f134724l;

    /* renamed from: m */
    @NotNull
    public final C36010d f134725m;

    /* renamed from: n */
    @NotNull
    public final InterfaceC35477f0 f134726n;

    /* renamed from: o */
    @NotNull
    public final ClassKind f134727o;

    /* renamed from: p */
    @NotNull
    public final Modality f134728p;

    /* renamed from: q */
    @NotNull
    public final AbstractC35865g1 f134729q;

    /* renamed from: r */
    public final boolean f134730r;

    /* renamed from: s */
    @NotNull
    public final LazyJavaClassTypeConstructor f134731s;

    /* renamed from: t */
    @NotNull
    public final LazyJavaClassMemberScope f134732t;

    /* renamed from: u */
    @NotNull
    public final ScopesHolderForClass<LazyJavaClassMemberScope> f134733u;

    /* renamed from: v */
    @NotNull
    public final C36323e f134734v;

    /* renamed from: w */
    @NotNull
    public final LazyJavaStaticClassScope f134735w;

    /* renamed from: x */
    @NotNull
    public final InterfaceC35844e f134736x;

    /* renamed from: y */
    @NotNull
    public final InterfaceC36409h<List<InterfaceC35967y0>> f134737y;

    /* renamed from: z */
    @NotNull
    public static final C36012a f134721z = new C36012a(null);

    /* renamed from: A */
    @NotNull
    public static final Set<String> f134720A = C35424v1.m143446u("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1549#2:323\n1620#2,3:324\n1549#2:327\n1620#2,3:328\n1549#2:331\n1620#2,3:332\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n*L\n254#1:323\n254#1:324,3\n280#1:327\n280#1:328,3\n285#1:331\n285#1:332,3\n*E\n"})
    public final class LazyJavaClassTypeConstructor extends AbstractC36432b {

        /* renamed from: d */
        @NotNull
        public final InterfaceC36409h<List<InterfaceC35967y0>> f134738d;

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return true;
        }

        public LazyJavaClassTypeConstructor() {
            super(LazyJavaClassDescriptor.this.f134725m.m146080e());
            this.f134738d = LazyJavaClassDescriptor.this.f134725m.m146080e().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35967y0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$parameters$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35967y0> invoke() {
                    return TypeParameterUtilsKt.m145378d(lazyJavaClassDescriptor);
                }
            });
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            return this.f134738d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: k */
        public Collection<AbstractC36466d0> mo488k() {
            Collection<InterfaceC33571j> collectionMo135858i = LazyJavaClassDescriptor.this.m146114L0().mo135858i();
            ArrayList arrayList = new ArrayList(collectionMo135858i.size());
            ArrayList<InterfaceC33585x> arrayList2 = new ArrayList(0);
            AbstractC36466d0 abstractC36466d0M146119w = m146119w();
            Iterator<InterfaceC33571j> it = collectionMo135858i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC33571j next = it.next();
                AbstractC36466d0 abstractC36466d0M146376h = LazyJavaClassDescriptor.this.f134725m.m146076a().m146064r().m146376h(LazyJavaClassDescriptor.this.f134725m.m146082g().m146258o(next, C36032b.m146294b(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f134725m);
                if (abstractC36466d0M146376h.mo148013J0().mo486c() instanceof NotFoundClasses.C35829b) {
                    arrayList2.add(next);
                }
                if (!C35645f0.m144267g(abstractC36466d0M146376h.mo148013J0(), abstractC36466d0M146119w != null ? abstractC36466d0M146119w.mo148013J0() : null) && !AbstractC35802g.m145170b0(abstractC36466d0M146376h)) {
                    arrayList.add(abstractC36466d0M146376h);
                }
            }
            InterfaceC35854d interfaceC35854d = LazyJavaClassDescriptor.this.f134724l;
            C36551a.m149112a(arrayList, interfaceC35854d != null ? C35824i.m145346a(interfaceC35854d, LazyJavaClassDescriptor.this).m148896c().m148710p(interfaceC35854d.mo145407u(), Variance.INVARIANT) : null);
            C36551a.m149112a(arrayList, abstractC36466d0M146119w);
            if (!arrayList2.isEmpty()) {
                InterfaceC36375m interfaceC36375mM146049c = LazyJavaClassDescriptor.this.f134725m.m146076a().m146049c();
                InterfaceC35854d interfaceC35854dMo486c = mo486c();
                ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
                for (InterfaceC33585x interfaceC33585x : arrayList2) {
                    C35645f0.m144274n(interfaceC33585x, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((InterfaceC33571j) interfaceC33585x).mo135869w());
                }
                interfaceC36375mM146049c.mo132046b(interfaceC35854dMo486c, arrayList3);
            }
            return !arrayList.isEmpty() ? C35411r0.m143288a6(arrayList) : C35378g0.m142517l(LazyJavaClassDescriptor.this.f134725m.m146079d().mo145426s().m145224i());
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: o */
        public InterfaceC35963w0 mo489o() {
            return LazyJavaClassDescriptor.this.f134725m.m146076a().m146068v();
        }

        @NotNull
        public String toString() {
            String strM147338b = LazyJavaClassDescriptor.this.getName().m147338b();
            C35645f0.m144275o(strM147338b, "name.asString()");
            return strM147338b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36432b, kotlin.reflect.jvm.internal.impl.types.AbstractC36486k, kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public InterfaceC35854d mo486c() {
            return LazyJavaClassDescriptor.this;
        }

        /* renamed from: x */
        public final C36203c m146120x() {
            String strMo148049b;
            InterfaceC35844e annotations = LazyJavaClassDescriptor.this.getAnnotations();
            C36203c PURELY_IMPLEMENTS_ANNOTATION = C36042t.f134860q;
            C35645f0.m144275o(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            InterfaceC35842c interfaceC35842cMo145390b = annotations.mo145390b(PURELY_IMPLEMENTS_ANNOTATION);
            if (interfaceC35842cMo145390b == null) {
                return null;
            }
            Object objM143352n5 = C35411r0.m143352n5(interfaceC35842cMo145390b.mo145388a().values());
            C36296t c36296t = objM143352n5 instanceof C36296t ? (C36296t) objM143352n5 : null;
            if (c36296t == null || (strMo148049b = c36296t.mo148049b()) == null || !C36205e.m147330e(strMo148049b)) {
                return null;
            }
            return new C36203c(strMo148049b);
        }

        /* renamed from: w */
        public final AbstractC36466d0 m146119w() {
            C36203c c36203cM146018b;
            ArrayList arrayList;
            C36203c c36203cM146120x = m146120x();
            if (c36203cM146120x == null || c36203cM146120x.m147305d() || !c36203cM146120x.m147310i(C35803h.f134010u)) {
                c36203cM146120x = null;
            }
            if (c36203cM146120x == null) {
                c36203cM146018b = C36001g.f134647a.m146018b(DescriptorUtilsKt.m148119l(LazyJavaClassDescriptor.this));
                if (c36203cM146018b == null) {
                    return null;
                }
            } else {
                c36203cM146018b = c36203cM146120x;
            }
            InterfaceC35854d interfaceC35854dM148129v = DescriptorUtilsKt.m148129v(LazyJavaClassDescriptor.this.f134725m.m146079d(), c36203cM146018b, NoLookupLocation.FROM_JAVA_LOADER);
            if (interfaceC35854dM148129v == null) {
                return null;
            }
            int size = interfaceC35854dM148129v.mo477q().getParameters().size();
            List<InterfaceC35967y0> parameters = LazyJavaClassDescriptor.this.mo477q().getParameters();
            C35645f0.m144275o(parameters, "getTypeConstructor().parameters");
            int size2 = parameters.size();
            if (size2 == size) {
                List<InterfaceC35967y0> list = parameters;
                arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C36470e1(Variance.INVARIANT, ((InterfaceC35967y0) it.next()).mo145407u()));
                }
            } else {
                if (size2 != 1 || size <= 1 || c36203cM146120x != null) {
                    return null;
                }
                C36470e1 c36470e1 = new C36470e1(Variance.INVARIANT, ((InterfaceC35967y0) C35411r0.m143347m5(parameters)).mo145407u());
                C41568l c41568l = new C41568l(1, size);
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(c41568l, 10));
                Iterator<Integer> it2 = c41568l.iterator();
                while (it2.hasNext()) {
                    ((AbstractC35366c1) it2).nextInt();
                    arrayList2.add(c36470e1);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.m148645g(C36520w0.f136148b.m149062h(), interfaceC35854dM148129v, arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$a */
    public static final class C36012a {
        public /* synthetic */ C36012a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36012a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n1#1,328:1\n202#2:329\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$b */
    public static final class C36013b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(DescriptorUtilsKt.m148119l((InterfaceC35854d) t11).m147303b(), DescriptorUtilsKt.m148119l((InterfaceC35854d) t12).m147303b());
        }
    }

    public /* synthetic */ LazyJavaClassDescriptor(C36010d c36010d, InterfaceC35911k interfaceC35911k, InterfaceC33568g interfaceC33568g, InterfaceC35854d interfaceC35854d, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36010d, interfaceC35911k, interfaceC33568g, (i11 & 8) != 0 ? null : interfaceC35854d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: B */
    public InterfaceC35851c mo458B() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: h0 */
    public AbstractC35969z0<AbstractC36484j0> mo471h0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: m0 */
    public boolean mo475m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: t0 */
    public InterfaceC35854d mo481t0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: w */
    public boolean mo483w() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: x */
    public boolean mo484x() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: y */
    public boolean mo485y() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(@NotNull C36010d outerContext, @NotNull InterfaceC35911k containingDeclaration, @NotNull InterfaceC33568g jClass, @Nullable InterfaceC35854d interfaceC35854d) {
        Modality modalityM145356a;
        super(outerContext.m146080e(), containingDeclaration, jClass.getName(), outerContext.m146076a().m146066t().mo132051a(jClass), false);
        C35645f0.m144276p(outerContext, "outerContext");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(jClass, "jClass");
        this.f134722j = outerContext;
        this.f134723k = jClass;
        this.f134724l = interfaceC35854d;
        C36010d c36010dM146031d = ContextKt.m146031d(outerContext, this, jClass, 0, 4, null);
        this.f134725m = c36010dM146031d;
        c36010dM146031d.m146076a().m146054h().mo145977b(jClass, this);
        jClass.mo135849A();
        this.f134726n = C35485h0.m143661c(new InterfaceC39199a<List<? extends InterfaceC33558a>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$moduleAnnotations$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final List<? extends InterfaceC33558a> invoke() {
                C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(this.this$0);
                if (c36202bM148118k != null) {
                    return this.this$0.m146116N0().m146076a().m146052f().mo146311a(c36202bM148118k);
                }
                return null;
            }
        });
        this.f134727o = jClass.mo135861p() ? ClassKind.ANNOTATION_CLASS : jClass.mo135855L() ? ClassKind.INTERFACE : jClass.mo135853I() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.mo135861p() || jClass.mo135853I()) {
            modalityM145356a = Modality.FINAL;
        } else {
            modalityM145356a = Modality.Companion.m145356a(jClass.mo135859m(), jClass.mo135859m() || jClass.isAbstract() || jClass.mo135855L(), !jClass.isFinal());
        }
        this.f134728p = modalityM145356a;
        this.f134729q = jClass.getVisibility();
        this.f134730r = (jClass.mo135860o() == null || jClass.isStatic()) ? false : true;
        this.f134731s = new LazyJavaClassTypeConstructor();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(c36010dM146031d, this, jClass, interfaceC35854d != null, null, 16, null);
        this.f134732t = lazyJavaClassMemberScope;
        this.f134733u = ScopesHolderForClass.f134184e.m145374a(this, c36010dM146031d.m146080e(), c36010dM146031d.m146076a().m146057k().mo148861c(), new InterfaceC39210l<AbstractC36448f, LazyJavaClassMemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$scopeHolder$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final LazyJavaClassMemberScope invoke(@NotNull AbstractC36448f it) {
                C35645f0.m144276p(it, "it");
                C36010d c36010d = this.this$0.f134725m;
                LazyJavaClassDescriptor lazyJavaClassDescriptor = this.this$0;
                return new LazyJavaClassMemberScope(c36010d, lazyJavaClassDescriptor, lazyJavaClassDescriptor.m146114L0(), this.this$0.f134724l != null, this.this$0.f134732t);
            }
        });
        this.f134734v = new C36323e(lazyJavaClassMemberScope);
        this.f134735w = new LazyJavaStaticClassScope(c36010dM146031d, jClass, this);
        this.f134736x = C36009c.m146075a(c36010dM146031d, jClass);
        this.f134737y = c36010dM146031d.m146080e().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35967y0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$declaredParameters$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35967y0> invoke() {
                List<InterfaceC33586y> typeParameters = this.this$0.m146114L0().getTypeParameters();
                LazyJavaClassDescriptor lazyJavaClassDescriptor = this.this$0;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(typeParameters, 10));
                for (InterfaceC33586y interfaceC33586y : typeParameters) {
                    InterfaceC35967y0 interfaceC35967y0Mo146046a = lazyJavaClassDescriptor.f134725m.m146081f().mo146046a(interfaceC33586y);
                    if (interfaceC35967y0Mo146046a == null) {
                        throw new AssertionError("Parameter " + interfaceC33586y + " surely belongs to class " + lazyJavaClassDescriptor.m146114L0() + ", so it must be resolved");
                    }
                    arrayList.add(interfaceC35967y0Mo146046a);
                }
                return arrayList;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: I */
    public MemberScope mo145416I() {
        return this.f134734v;
    }

    @NotNull
    /* renamed from: J0 */
    public final LazyJavaClassDescriptor m146112J0(@NotNull InterfaceC35987d javaResolverCache, @Nullable InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(javaResolverCache, "javaResolverCache");
        C36010d c36010d = this.f134725m;
        C36010d c36010dM146036i = ContextKt.m146036i(c36010d, c36010d.m146076a().m146070x(javaResolverCache));
        InterfaceC35911k containingDeclaration = mo468b();
        C35645f0.m144275o(containingDeclaration, "containingDeclaration");
        return new LazyJavaClassDescriptor(c36010dM146036i, containingDeclaration, this.f134723k, interfaceC35854d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC35851c> mo469f() {
        return this.f134732t.m146181y0().invoke();
    }

    @NotNull
    /* renamed from: L0 */
    public final InterfaceC33568g m146114L0() {
        return this.f134723k;
    }

    @Nullable
    /* renamed from: M0 */
    public final List<InterfaceC33558a> m146115M0() {
        return (List) this.f134726n.getValue();
    }

    @NotNull
    /* renamed from: N0 */
    public final C36010d m146116N0() {
        return this.f134722j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo476p0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f134733u.m145372c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return this.f134736x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        if (!C35645f0.m144267g(this.f134729q, C35925r.f134475a) || this.f134723k.mo135860o() != null) {
            return C36090x.m146468d(this.f134729q);
        }
        AbstractC35954s abstractC35954s = C36035m.f134820a;
        C35645f0.m144275o(abstractC35954s, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
        return abstractC35954s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: h */
    public ClassKind mo470h() {
        return this.f134727o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        return this.f134728p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
        return this.f134730r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        return this.f134731s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: r */
    public Collection<InterfaceC35854d> mo478r() {
        if (this.f134728p != Modality.SEALED) {
            return C35381h0.m142535J();
        }
        C36031a c36031aM146294b = C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null);
        Collection<InterfaceC33571j> collectionMo135864u = this.f134723k.mo135864u();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo135864u.iterator();
        while (it.hasNext()) {
            InterfaceC35860f interfaceC35860fMo486c = this.f134725m.m146082g().m146258o((InterfaceC33571j) it.next(), c36031aM146294b).mo148013J0().mo486c();
            InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
            if (interfaceC35854d != null) {
                arrayList.add(interfaceC35854d);
            }
        }
        return C35411r0.m143409z5(arrayList, new C36013b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo480s0() {
        return this.f134735w;
    }

    @NotNull
    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.m148120m(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        return this.f134737y.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo145417J() {
        MemberScope memberScopeMo145417J = super.mo145417J();
        C35645f0.m144274n(memberScopeMo145417J, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScopeMo145417J;
    }
}
