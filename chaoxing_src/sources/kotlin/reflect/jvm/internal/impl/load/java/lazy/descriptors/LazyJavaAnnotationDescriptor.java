package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import g60.InterfaceC33260a;
import h60.InterfaceC33558a;
import h60.InterfaceC33560b;
import h60.InterfaceC33562c;
import h60.InterfaceC33566e;
import h60.InterfaceC33568g;
import h60.InterfaceC33569h;
import h60.InterfaceC33574m;
import h60.InterfaceC33576o;
import h60.InterfaceC33585x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35819d;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.java.components.C35984a;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35997f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.C36032b;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36277a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36285i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36291o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36293q;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1549#2:125\n1620#2,3:126\n*S KotlinDebug\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n*L\n94#1:125\n94#1:126,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaAnnotationDescriptor implements InterfaceC35842c, InterfaceC35997f {

    /* renamed from: i */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134711i = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: a */
    @NotNull
    public final C36010d f134712a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC33558a f134713b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36410i f134714c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h f134715d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC33260a f134716e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC36409h f134717f;

    /* renamed from: g */
    public final boolean f134718g;

    /* renamed from: h */
    public final boolean f134719h;

    public LazyJavaAnnotationDescriptor(@NotNull C36010d c11, @NotNull InterfaceC33558a javaAnnotation, boolean z11) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(javaAnnotation, "javaAnnotation");
        this.f134712a = c11;
        this.f134713b = javaAnnotation;
        this.f134714c = c11.m146080e().mo148556e(new InterfaceC39199a<C36203c>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$fqName$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final C36203c invoke() {
                C36202b c36202bMo135838c = this.this$0.f134713b.mo135838c();
                if (c36202bMo135838c != null) {
                    return c36202bMo135838c.m147292b();
                }
                return null;
            }
        });
        this.f134715d = c11.m146080e().mo148555d(new InterfaceC39199a<AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$type$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36484j0 invoke() {
                C36203c c36203cMo145389d = this.this$0.mo145389d();
                if (c36203cMo145389d == null) {
                    return C40218h.m163386d(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, this.this$0.f134713b.toString());
                }
                InterfaceC35854d interfaceC35854dM145328f = C35819d.m145328f(C35819d.f134163a, c36203cMo145389d, this.this$0.f134712a.m146079d().mo145426s(), null, 4, null);
                if (interfaceC35854dM145328f == null) {
                    InterfaceC33568g interfaceC33568gMo135837H = this.this$0.f134713b.mo135837H();
                    interfaceC35854dM145328f = interfaceC33568gMo135837H != null ? this.this$0.f134712a.m146076a().m146060n().mo146241a(interfaceC33568gMo135837H) : null;
                    if (interfaceC35854dM145328f == null) {
                        interfaceC35854dM145328f = this.this$0.m146100h(c36203cMo145389d);
                    }
                }
                return interfaceC35854dM145328f.mo145407u();
            }
        });
        this.f134716e = c11.m146076a().m146066t().mo132051a(javaAnnotation);
        this.f134717f = c11.m146080e().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends AbstractC36283g<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$allValueArguments$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Map<C36206f, ? extends AbstractC36283g<?>> invoke() {
                Collection<InterfaceC33560b> arguments = this.this$0.f134713b.getArguments();
                LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor = this.this$0;
                ArrayList arrayList = new ArrayList();
                for (InterfaceC33560b interfaceC33560b : arguments) {
                    C36206f name = interfaceC33560b.getName();
                    if (name == null) {
                        name = C36042t.f134846c;
                    }
                    AbstractC36283g abstractC36283gM146104l = lazyJavaAnnotationDescriptor.m146104l(interfaceC33560b);
                    Pair pairM144207a = abstractC36283gM146104l != null ? C35632j1.m144207a(name, abstractC36283gM146104l) : null;
                    if (pairM144207a != null) {
                        arrayList.add(pairM144207a);
                    }
                }
                return C35391k1.m142601B0(arrayList);
            }
        });
        this.f134718g = javaAnnotation.mo135839e();
        this.f134719h = javaAnnotation.mo135840x() || z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<?>> mo145388a() {
        return (Map) C36413l.m148597a(this.f134717f, this, f134711i[2]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @Nullable
    /* renamed from: d */
    public C36203c mo145389d() {
        return (C36203c) C36413l.m148598b(this.f134714c, this, f134711i[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35997f
    /* renamed from: e */
    public boolean mo145956e() {
        return this.f134718g;
    }

    /* renamed from: h */
    public final InterfaceC35854d m146100h(C36203c c36203c) {
        InterfaceC35855d0 interfaceC35855d0M146079d = this.f134712a.m146079d();
        C36202b c36202bM147291m = C36202b.m147291m(c36203c);
        C35645f0.m144275o(c36202bM147291m, "topLevel(fqName)");
        return FindClassInModuleKt.m145354c(interfaceC35855d0M146079d, c36202bM147291m, this.f134712a.m146076a().m146048b().m146515d().m148500q());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public InterfaceC33260a getSource() {
        return this.f134716e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC36484j0 getType() {
        return (AbstractC36484j0) C36413l.m148597a(this.f134715d, this, f134711i[1]);
    }

    /* renamed from: k */
    public final boolean m146103k() {
        return this.f134719h;
    }

    /* renamed from: l */
    public final AbstractC36283g<?> m146104l(InterfaceC33560b interfaceC33560b) {
        if (interfaceC33560b instanceof InterfaceC33576o) {
            return ConstantValueFactory.m148021d(ConstantValueFactory.f135641a, ((InterfaceC33576o) interfaceC33560b).getValue(), null, 2, null);
        }
        if (interfaceC33560b instanceof InterfaceC33574m) {
            InterfaceC33574m interfaceC33574m = (InterfaceC33574m) interfaceC33560b;
            return m146107o(interfaceC33574m.mo135872c(), interfaceC33574m.mo135873d());
        }
        if (!(interfaceC33560b instanceof InterfaceC33566e)) {
            if (interfaceC33560b instanceof InterfaceC33562c) {
                return m146105m(((InterfaceC33562c) interfaceC33560b).mo135843a());
            }
            if (interfaceC33560b instanceof InterfaceC33569h) {
                return m146108p(((InterfaceC33569h) interfaceC33560b).mo135865b());
            }
            return null;
        }
        InterfaceC33566e interfaceC33566e = (InterfaceC33566e) interfaceC33560b;
        C36206f name = interfaceC33566e.getName();
        if (name == null) {
            name = C36042t.f134846c;
        }
        C35645f0.m144275o(name, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
        return m146106n(name, interfaceC33566e.getElements());
    }

    /* renamed from: m */
    public final AbstractC36283g<?> m146105m(InterfaceC33558a interfaceC33558a) {
        return new C36277a(new LazyJavaAnnotationDescriptor(this.f134712a, interfaceC33558a, false, 4, null));
    }

    /* renamed from: o */
    public final AbstractC36283g<?> m146107o(C36202b c36202b, C36206f c36206f) {
        if (c36202b == null || c36206f == null) {
            return null;
        }
        return new C36285i(c36202b, c36206f);
    }

    /* renamed from: p */
    public final AbstractC36283g<?> m146108p(InterfaceC33585x interfaceC33585x) {
        return C36291o.f135661b.m148059a(this.f134712a.m146082g().m146258o(interfaceC33585x, C36032b.m146294b(TypeUsage.COMMON, false, false, null, 7, null)));
    }

    @NotNull
    public String toString() {
        return DescriptorRenderer.m147681u(DescriptorRenderer.f135539g, this, null, 2, null);
    }

    /* renamed from: n */
    public final AbstractC36283g<?> m146106n(C36206f c36206f, List<? extends InterfaceC33560b> list) {
        AbstractC36466d0 abstractC36466d0M145227l;
        AbstractC36484j0 type = getType();
        C35645f0.m144275o(type, "type");
        if (C36469e0.m148892a(type)) {
            return null;
        }
        InterfaceC35854d interfaceC35854dM148116i = DescriptorUtilsKt.m148116i(this);
        C35645f0.m144273m(interfaceC35854dM148116i);
        InterfaceC35850b1 interfaceC35850b1M145961b = C35984a.m145961b(c36206f, interfaceC35854dM148116i);
        if (interfaceC35850b1M145961b == null || (abstractC36466d0M145227l = interfaceC35850b1M145961b.getType()) == null) {
            abstractC36466d0M145227l = this.f134712a.m146076a().m146059m().mo145426s().m145227l(Variance.INVARIANT, C40218h.m163386d(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
        }
        C35645f0.m144275o(abstractC36466d0M145227l, "DescriptorResolverUtils.…GUMENT)\n                )");
        List<? extends InterfaceC33560b> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            AbstractC36283g<?> abstractC36283gM146104l = m146104l((InterfaceC33560b) it.next());
            if (abstractC36283gM146104l == null) {
                abstractC36283gM146104l = new C36293q();
            }
            arrayList.add(abstractC36283gM146104l);
        }
        return ConstantValueFactory.f135641a.m148023b(arrayList, abstractC36466d0M145227l);
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(C36010d c36010d, InterfaceC33558a interfaceC33558a, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36010d, interfaceC33558a, (i11 & 4) != 0 ? false : z11);
    }
}
