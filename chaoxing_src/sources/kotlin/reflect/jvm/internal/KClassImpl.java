package kotlin.reflect.jvm.internal;

import d60.C32406f;
import d60.C32411k;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.C35274e;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.C36564q;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KClassImpl.Data;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35795b;
import kotlin.reflect.jvm.internal.impl.builtins.C35796c;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KClassImpl<T> extends KDeclarationContainerImpl implements InterfaceC35725d<T>, InterfaceC36559l, InterfaceC36562o {

    /* renamed from: d */
    @NotNull
    public final Class<T> f133809d;

    /* renamed from: e */
    @NotNull
    public final C36564q.b<KClassImpl<T>.Data> f133810e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Data extends KDeclarationContainerImpl.Data {

        /* renamed from: w */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f133811w = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "objectInstance", "getObjectInstance()Ljava/lang/Object;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* renamed from: d */
        @NotNull
        public final C36564q.a f133812d;

        /* renamed from: e */
        @NotNull
        public final C36564q.a f133813e;

        /* renamed from: f */
        @NotNull
        public final C36564q.a f133814f;

        /* renamed from: g */
        @NotNull
        public final C36564q.a f133815g;

        /* renamed from: h */
        @NotNull
        public final C36564q.a f133816h;

        /* renamed from: i */
        @NotNull
        public final C36564q.a f133817i;

        /* renamed from: j */
        @NotNull
        public final C36564q.b f133818j;

        /* renamed from: k */
        @NotNull
        public final C36564q.a f133819k;

        /* renamed from: l */
        @NotNull
        public final C36564q.a f133820l;

        /* renamed from: m */
        @NotNull
        public final C36564q.a f133821m;

        /* renamed from: n */
        @NotNull
        public final C36564q.a f133822n;

        /* renamed from: o */
        @NotNull
        public final C36564q.a f133823o;

        /* renamed from: p */
        @NotNull
        public final C36564q.a f133824p;

        /* renamed from: q */
        @NotNull
        public final C36564q.a f133825q;

        /* renamed from: r */
        @NotNull
        public final C36564q.a f133826r;

        /* renamed from: s */
        @NotNull
        public final C36564q.a f133827s;

        /* renamed from: t */
        @NotNull
        public final C36564q.a f133828t;

        /* renamed from: u */
        @NotNull
        public final C36564q.a f133829u;

        public Data() {
            super();
            this.f133812d = C36564q.m149194d(new InterfaceC39199a<InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$descriptor$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final InterfaceC35854d invoke() {
                    C36202b c36202bM144951X = kClassImpl.m144951X();
                    C32411k c32411kM144999a = ((KClassImpl.Data) kClassImpl.m144952Y().invoke()).m144999a();
                    InterfaceC35854d interfaceC35854dM148485b = c36202bM144951X.m147299k() ? c32411kM144999a.m132047a().m148485b(c36202bM144951X) : FindClassInModuleKt.m145352a(c32411kM144999a.m132048b(), c36202bM144951X);
                    if (interfaceC35854dM148485b != null) {
                        return interfaceC35854dM148485b;
                    }
                    kClassImpl.m144956c0();
                    throw null;
                }
            });
            this.f133813e = C36564q.m149194d(new InterfaceC39199a<List<? extends Annotation>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$annotations$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends Annotation> invoke() {
                    return C36569v.m149218e(this.this$0.m144971o());
                }
            });
            this.f133814f = C36564q.m149194d(new InterfaceC39199a<String>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$simpleName$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @Nullable
                public final String invoke() {
                    if (kClassImpl.mo144319c().isAnonymousClass()) {
                        return null;
                    }
                    C36202b c36202bM144951X = kClassImpl.m144951X();
                    if (c36202bM144951X.m147299k()) {
                        return this.m144962f(kClassImpl.mo144319c());
                    }
                    String strM147338b = c36202bM144951X.m147298j().m147338b();
                    C35645f0.m144275o(strM147338b, "classId.shortClassName.asString()");
                    return strM147338b;
                }
            });
            this.f133815g = C36564q.m149194d(new InterfaceC39199a<String>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$qualifiedName$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @Nullable
                public final String invoke() {
                    if (kClassImpl.mo144319c().isAnonymousClass()) {
                        return null;
                    }
                    C36202b c36202bM144951X = kClassImpl.m144951X();
                    if (c36202bM144951X.m147299k()) {
                        return null;
                    }
                    return c36202bM144951X.m147292b().m147303b();
                }
            });
            this.f133816h = C36564q.m149194d(new InterfaceC39199a<List<? extends InterfaceC35738i<? extends T>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$constructors$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final List<InterfaceC35738i<T>> invoke() {
                    Collection<InterfaceC35909j> collectionMo144947J = kClassImpl.mo144947J();
                    KClassImpl<T> kClassImpl = kClassImpl;
                    ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionMo144947J, 10));
                    Iterator<T> it = collectionMo144947J.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new KFunctionImpl(kClassImpl, (InterfaceC35909j) it.next()));
                    }
                    return arrayList;
                }
            });
            this.f133817i = C36564q.m149194d(new InterfaceC39199a<List<? extends KClassImpl<? extends Object>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$nestedClasses$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KClassImpl<? extends Object>> invoke() {
                    MemberScope memberScopeMo145416I = this.this$0.m144971o().mo145416I();
                    C35645f0.m144275o(memberScopeMo145416I, "descriptor.unsubstitutedInnerClassesScope");
                    Collection collectionM148293a = InterfaceC36326h.a.m148293a(memberScopeMo145416I, null, null, 3, null);
                    ArrayList<InterfaceC35911k> arrayList = new ArrayList();
                    for (Object obj : collectionM148293a) {
                        if (!C36302d.m148070B((InterfaceC35911k) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (InterfaceC35911k interfaceC35911k : arrayList) {
                        InterfaceC35854d interfaceC35854d = interfaceC35911k instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911k : null;
                        Class<?> clsM149229p = interfaceC35854d != null ? C36569v.m149229p(interfaceC35854d) : null;
                        KClassImpl kClassImpl = clsM149229p != null ? new KClassImpl(clsM149229p) : null;
                        if (kClassImpl != null) {
                            arrayList2.add(kClassImpl);
                        }
                    }
                    return arrayList2;
                }
            });
            this.f133818j = C36564q.m149192b(new InterfaceC39199a<T>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$objectInstance$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                @Nullable
                public final T invoke() {
                    InterfaceC35854d interfaceC35854dM144971o = this.this$0.m144971o();
                    if (interfaceC35854dM144971o.mo470h() != ClassKind.OBJECT) {
                        return null;
                    }
                    T t11 = (T) ((!interfaceC35854dM144971o.mo475m0() || C35796c.m145129a(C35795b.f133963a, interfaceC35854dM144971o)) ? kClassImpl.mo144319c().getDeclaredField("INSTANCE") : kClassImpl.mo144319c().getEnclosingClass().getDeclaredField(interfaceC35854dM144971o.getName().m147338b())).get(null);
                    C35645f0.m144274n(t11, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                    return t11;
                }
            });
            this.f133819k = C36564q.m149194d(new InterfaceC39199a<List<? extends KTypeParameterImpl>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$typeParameters$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KTypeParameterImpl> invoke() {
                    List<InterfaceC35967y0> listMo482v = this.this$0.m144971o().mo482v();
                    C35645f0.m144275o(listMo482v, "descriptor.declaredTypeParameters");
                    List<InterfaceC35967y0> list = listMo482v;
                    InterfaceC36562o interfaceC36562o = kClassImpl;
                    ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                    for (InterfaceC35967y0 descriptor : list) {
                        C35645f0.m144275o(descriptor, "descriptor");
                        arrayList.add(new KTypeParameterImpl(interfaceC36562o, descriptor));
                    }
                    return arrayList;
                }
            });
            this.f133820l = C36564q.m149194d(new InterfaceC39199a<List<? extends KTypeImpl>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KTypeImpl> invoke() {
                    Collection<AbstractC36466d0> collectionMo145452i = this.this$0.m144971o().mo477q().mo145452i();
                    C35645f0.m144275o(collectionMo145452i, "descriptor.typeConstructor.supertypes");
                    ArrayList arrayList = new ArrayList(collectionMo145452i.size());
                    final KClassImpl<T>.Data data = this.this$0;
                    final KClassImpl<T> kClassImpl = kClassImpl;
                    for (final AbstractC36466d0 kotlinType : collectionMo145452i) {
                        C35645f0.m144275o(kotlinType, "kotlinType");
                        arrayList.add(new KTypeImpl(kotlinType, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // q50.InterfaceC39199a
                            @NotNull
                            public final Type invoke() {
                                InterfaceC35860f interfaceC35860fMo486c = kotlinType.mo148013J0().mo486c();
                                if (!(interfaceC35860fMo486c instanceof InterfaceC35854d)) {
                                    throw new KotlinReflectionInternalError("Supertype not a class: " + interfaceC35860fMo486c);
                                }
                                Class<?> clsM149229p = C36569v.m149229p((InterfaceC35854d) interfaceC35860fMo486c);
                                if (clsM149229p == null) {
                                    throw new KotlinReflectionInternalError("Unsupported superclass of " + data + ": " + interfaceC35860fMo486c);
                                }
                                if (C35645f0.m144267g(kClassImpl.mo144319c().getSuperclass(), clsM149229p)) {
                                    Type genericSuperclass = kClassImpl.mo144319c().getGenericSuperclass();
                                    C35645f0.m144275o(genericSuperclass, "{\n                      …ass\n                    }");
                                    return genericSuperclass;
                                }
                                Class<?>[] interfaces = kClassImpl.mo144319c().getInterfaces();
                                C35645f0.m144275o(interfaces, "jClass.interfaces");
                                int iM141330Sf = C35340a0.m141330Sf(interfaces, clsM149229p);
                                if (iM141330Sf >= 0) {
                                    Type type = kClassImpl.mo144319c().getGenericInterfaces()[iM141330Sf];
                                    C35645f0.m144275o(type, "{\n                      …ex]\n                    }");
                                    return type;
                                }
                                throw new KotlinReflectionInternalError("No superclass of " + data + " in Java reflection for " + interfaceC35860fMo486c);
                            }
                        }));
                    }
                    if (!AbstractC35802g.m145192u0(this.this$0.m144971o())) {
                        if (arrayList.isEmpty()) {
                            AbstractC36484j0 abstractC36484j0M145224i = DescriptorUtilsKt.m148117j(this.this$0.m144971o()).m145224i();
                            C35645f0.m144275o(abstractC36484j0M145224i, "descriptor.builtIns.anyType");
                            arrayList.add(new KTypeImpl(abstractC36484j0M145224i, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2.3
                                @Override // q50.InterfaceC39199a
                                @NotNull
                                public final Type invoke() {
                                    return Object.class;
                                }
                            }));
                        } else {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ClassKind classKindMo470h = C36302d.m148086e(((KTypeImpl) it.next()).m145055g()).mo470h();
                                C35645f0.m144275o(classKindMo470h, "getClassDescriptorForType(it.type).kind");
                                if (classKindMo470h != ClassKind.INTERFACE && classKindMo470h != ClassKind.ANNOTATION_CLASS) {
                                    break;
                                }
                            }
                            AbstractC36484j0 abstractC36484j0M145224i2 = DescriptorUtilsKt.m148117j(this.this$0.m144971o()).m145224i();
                            C35645f0.m144275o(abstractC36484j0M145224i2, "descriptor.builtIns.anyType");
                            arrayList.add(new KTypeImpl(abstractC36484j0M145224i2, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2.3
                                @Override // q50.InterfaceC39199a
                                @NotNull
                                public final Type invoke() {
                                    return Object.class;
                                }
                            }));
                        }
                    }
                    return C36551a.m149114c(arrayList);
                }
            });
            this.f133821m = C36564q.m149194d(new InterfaceC39199a<List<? extends KClassImpl<? extends T>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$sealedSubclasses$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<KClassImpl<? extends T>> invoke() {
                    Collection<InterfaceC35854d> collectionMo478r = this.this$0.m144971o().mo478r();
                    C35645f0.m144275o(collectionMo478r, "descriptor.sealedSubclasses");
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC35854d interfaceC35854d : collectionMo478r) {
                        C35645f0.m144274n(interfaceC35854d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        Class<?> clsM149229p = C36569v.m149229p(interfaceC35854d);
                        KClassImpl kClassImpl = clsM149229p != null ? new KClassImpl(clsM149229p) : null;
                        if (kClassImpl != null) {
                            arrayList.add(kClassImpl);
                        }
                    }
                    return arrayList;
                }
            });
            this.f133822n = C36564q.m149194d(new InterfaceC39199a<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredNonStaticMembers$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final Collection<? extends KCallableImpl<?>> invoke() {
                    KClassImpl<T> kClassImpl = kClassImpl;
                    return kClassImpl.m144987M(kClassImpl.m144954a0(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
            this.f133823o = C36564q.m149194d(new InterfaceC39199a<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredStaticMembers$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final Collection<? extends KCallableImpl<?>> invoke() {
                    KClassImpl<T> kClassImpl = kClassImpl;
                    return kClassImpl.m144987M(kClassImpl.m144955b0(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
            this.f133824p = C36564q.m149194d(new InterfaceC39199a<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$inheritedNonStaticMembers$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final Collection<? extends KCallableImpl<?>> invoke() {
                    KClassImpl<T> kClassImpl = kClassImpl;
                    return kClassImpl.m144987M(kClassImpl.m144954a0(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
                }
            });
            this.f133825q = C36564q.m149194d(new InterfaceC39199a<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$inheritedStaticMembers$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                public final Collection<? extends KCallableImpl<?>> invoke() {
                    KClassImpl<T> kClassImpl = kClassImpl;
                    return kClassImpl.m144987M(kClassImpl.m144955b0(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
                }
            });
            this.f133826r = C36564q.m149194d(new InterfaceC39199a<List<? extends KCallableImpl<?>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allNonStaticMembers$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KCallableImpl<?>> invoke() {
                    return C35411r0.m143197I4(this.this$0.m144969m(), this.this$0.m144972p());
                }
            });
            this.f133827s = C36564q.m149194d(new InterfaceC39199a<List<? extends KCallableImpl<?>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allStaticMembers$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KCallableImpl<?>> invoke() {
                    return C35411r0.m143197I4(this.this$0.m144970n(), this.this$0.m144973q());
                }
            });
            this.f133828t = C36564q.m149194d(new InterfaceC39199a<List<? extends KCallableImpl<?>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredMembers$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KCallableImpl<?>> invoke() {
                    return C35411r0.m143197I4(this.this$0.m144969m(), this.this$0.m144970n());
                }
            });
            this.f133829u = C36564q.m149194d(new InterfaceC39199a<List<? extends KCallableImpl<?>>>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allMembers$2
                final /* synthetic */ KClassImpl<T>.Data this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // q50.InterfaceC39199a
                public final List<? extends KCallableImpl<?>> invoke() {
                    return C35411r0.m143197I4(this.this$0.m144964h(), this.this$0.m144965i());
                }
            });
        }

        @NotNull
        /* renamed from: g */
        public final Collection<KCallableImpl<?>> m144963g() {
            T tM149198b = this.f133829u.m149198b(this, f133811w[17]);
            C35645f0.m144275o(tM149198b, "<get-allMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: h */
        public final Collection<KCallableImpl<?>> m144964h() {
            T tM149198b = this.f133826r.m149198b(this, f133811w[14]);
            C35645f0.m144275o(tM149198b, "<get-allNonStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: i */
        public final Collection<KCallableImpl<?>> m144965i() {
            T tM149198b = this.f133827s.m149198b(this, f133811w[15]);
            C35645f0.m144275o(tM149198b, "<get-allStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: j */
        public final List<Annotation> m144966j() {
            T tM149198b = this.f133813e.m149198b(this, f133811w[1]);
            C35645f0.m144275o(tM149198b, "<get-annotations>(...)");
            return (List) tM149198b;
        }

        @NotNull
        /* renamed from: k */
        public final Collection<InterfaceC35738i<T>> m144967k() {
            T tM149198b = this.f133816h.m149198b(this, f133811w[4]);
            C35645f0.m144275o(tM149198b, "<get-constructors>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: l */
        public final Collection<KCallableImpl<?>> m144968l() {
            T tM149198b = this.f133828t.m149198b(this, f133811w[16]);
            C35645f0.m144275o(tM149198b, "<get-declaredMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: m */
        public final Collection<KCallableImpl<?>> m144969m() {
            T tM149198b = this.f133822n.m149198b(this, f133811w[10]);
            C35645f0.m144275o(tM149198b, "<get-declaredNonStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        /* renamed from: n */
        public final Collection<KCallableImpl<?>> m144970n() {
            T tM149198b = this.f133823o.m149198b(this, f133811w[11]);
            C35645f0.m144275o(tM149198b, "<get-declaredStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: o */
        public final InterfaceC35854d m144971o() {
            T tM149198b = this.f133812d.m149198b(this, f133811w[0]);
            C35645f0.m144275o(tM149198b, "<get-descriptor>(...)");
            return (InterfaceC35854d) tM149198b;
        }

        /* renamed from: p */
        public final Collection<KCallableImpl<?>> m144972p() {
            T tM149198b = this.f133824p.m149198b(this, f133811w[12]);
            C35645f0.m144275o(tM149198b, "<get-inheritedNonStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        /* renamed from: q */
        public final Collection<KCallableImpl<?>> m144973q() {
            T tM149198b = this.f133825q.m149198b(this, f133811w[13]);
            C35645f0.m144275o(tM149198b, "<get-inheritedStaticMembers>(...)");
            return (Collection) tM149198b;
        }

        @NotNull
        /* renamed from: r */
        public final Collection<InterfaceC35725d<?>> m144974r() {
            T tM149198b = this.f133817i.m149198b(this, f133811w[5]);
            C35645f0.m144275o(tM149198b, "<get-nestedClasses>(...)");
            return (Collection) tM149198b;
        }

        @Nullable
        /* renamed from: s */
        public final T m144975s() {
            return this.f133818j.m149198b(this, f133811w[6]);
        }

        @Nullable
        /* renamed from: t */
        public final String m144976t() {
            return (String) this.f133815g.m149198b(this, f133811w[3]);
        }

        @NotNull
        /* renamed from: u */
        public final List<InterfaceC35725d<? extends T>> m144977u() {
            T tM149198b = this.f133821m.m149198b(this, f133811w[9]);
            C35645f0.m144275o(tM149198b, "<get-sealedSubclasses>(...)");
            return (List) tM149198b;
        }

        @Nullable
        /* renamed from: v */
        public final String m144978v() {
            return (String) this.f133814f.m149198b(this, f133811w[2]);
        }

        @NotNull
        /* renamed from: w */
        public final List<InterfaceC36578r> m144979w() {
            T tM149198b = this.f133820l.m149198b(this, f133811w[8]);
            C35645f0.m144275o(tM149198b, "<get-supertypes>(...)");
            return (List) tM149198b;
        }

        @NotNull
        /* renamed from: x */
        public final List<InterfaceC36579s> m144980x() {
            T tM149198b = this.f133819k.m149198b(this, f133811w[7]);
            C35645f0.m144275o(tM149198b, "<get-typeParameters>(...)");
            return (List) tM149198b;
        }

        /* renamed from: f */
        public final String m144962f(Class<?> cls) {
            String name = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                C35645f0.m144275o(name, "name");
                return C36680l0.m150118M5(name, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                C35645f0.m144275o(name, "name");
                return C36680l0.m150118M5(name, enclosingConstructor.getName() + '$', null, 2, null);
            }
            C35645f0.m144275o(name, "name");
            return C36680l0.m150115L5(name, '$', null, 2, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KClassImpl$a */
    public /* synthetic */ class C35755a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133831a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f133831a = iArr;
        }
    }

    public KClassImpl(@NotNull Class<T> jClass) {
        C35645f0.m144276p(jClass, "jClass");
        this.f133809d = jClass;
        C36564q.b<KClassImpl<T>.Data> bVarM149192b = C36564q.m149192b(new InterfaceC39199a<KClassImpl<T>.Data>(this) { // from class: kotlin.reflect.jvm.internal.KClassImpl$data$1
            final /* synthetic */ KClassImpl<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39199a
            public final KClassImpl<T>.Data invoke() {
                return this.this$0.new Data();
            }
        });
        C35645f0.m144275o(bVarM149192b, "lazy { Data() }");
        this.f133810e = bVarM149192b;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: A */
    public Collection<InterfaceC35725d<?>> mo144414A() {
        return this.f133810e.invoke().m144974r();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: B */
    public T mo144415B() {
        return this.f133810e.invoke().m144975s();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: E */
    public String mo144418E() {
        return this.f133810e.invoke().m144978v();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: K */
    public Collection<InterfaceC35962w> mo144948K(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        MemberScope memberScopeM144954a0 = m144954a0();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return C35411r0.m143197I4(memberScopeM144954a0.mo145591a(name, noLookupLocation), m144955b0().mo145591a(name, noLookupLocation));
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: O */
    public Collection<InterfaceC35920o0> mo144950O(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        MemberScope memberScopeM144954a0 = m144954a0();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return C35411r0.m143197I4(memberScopeM144954a0.mo145593c(name, noLookupLocation), m144955b0().mo145593c(name, noLookupLocation));
    }

    /* renamed from: X */
    public final C36202b m144951X() {
        return C36566s.f136292a.m149204c(mo144319c());
    }

    @NotNull
    /* renamed from: Y */
    public final C36564q.b<KClassImpl<T>.Data> m144952Y() {
        return this.f133810e;
    }

    @Override // kotlin.reflect.jvm.internal.InterfaceC36559l
    @NotNull
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public InterfaceC35854d mo144957d() {
        return this.f133810e.invoke().m144971o();
    }

    @Override // kotlin.jvm.internal.InterfaceC35670s
    @NotNull
    /* renamed from: c */
    public Class<T> mo144319c() {
        return this.f133809d;
    }

    /* renamed from: c0 */
    public final Void m144956c0() {
        KotlinClassHeader kotlinClassHeaderMo132033b;
        C32406f c32406fM132037a = C32406f.f125409c.m132037a(mo144319c());
        KotlinClassHeader.Kind kindM146578c = (c32406fM132037a == null || (kotlinClassHeaderMo132033b = c32406fM132037a.mo132033b()) == null) ? null : kotlinClassHeaderMo132033b.m146578c();
        switch (kindM146578c == null ? -1 : C35755a.f133831a[kindM146578c.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + mo144319c());
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
                throw new UnsupportedOperationException("Packages and file facades are not yet supported in Kotlin reflection. Meanwhile please use Java reflection to inspect this class: " + mo144319c());
            case 4:
                throw new UnsupportedOperationException("This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection library has no idea what declarations it has. Please use Java reflection to inspect this class: " + mo144319c());
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + mo144319c() + " (kind = " + kindM146578c + ')');
        }
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean equals(@Nullable Object obj) {
        return (obj instanceof KClassImpl) && C35645f0.m144267g(C38917b.m158881g(this), C38917b.m158881g((InterfaceC35725d) obj));
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: f */
    public Collection<InterfaceC35738i<T>> mo144419f() {
        return this.f133810e.invoke().m144967k();
    }

    @Override // kotlin.reflect.InterfaceC35723b
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f133810e.invoke().m144966j();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    public List<InterfaceC36579s> getTypeParameters() {
        return this.f133810e.invoke().m144980x();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: i */
    public List<InterfaceC36578r> mo144421i() {
        return this.f133810e.invoke().m144979w();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @NotNull
    /* renamed from: r */
    public List<InterfaceC35725d<? extends T>> mo144424r() {
        return this.f133810e.invoke().m144977u();
    }

    @Override // kotlin.reflect.InterfaceC35737h
    @NotNull
    /* renamed from: s */
    public Collection<InterfaceC35724c<?>> mo144320s() {
        return this.f133810e.invoke().m144963g();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        C36202b c36202bM144951X = m144951X();
        C36203c c36203cM147296h = c36202bM144951X.m147296h();
        C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
        if (c36203cM147296h.m147305d()) {
            str = "";
        } else {
            str = c36203cM147296h.m147303b() + '.';
        }
        String strM147303b = c36202bM144951X.m147297i().m147303b();
        C35645f0.m144275o(strM147303b, "classId.relativeClassName.asString()");
        sb2.append(str + C36670g0.m149946y2(strM147303b, '.', '$', false, 4, null));
        return sb2.toString();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    /* renamed from: z */
    public String mo144428z() {
        return this.f133810e.invoke().m144976t();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: C */
    public boolean mo144416C() {
        return mo144957d().mo475m0();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: D */
    public boolean mo144417D(@Nullable Object obj) {
        Integer numM145794c = ReflectClassUtilKt.m145794c(mo144319c());
        if (numM145794c != null) {
            return C35679w0.m144457B(obj, numM145794c.intValue());
        }
        Class clsM145798g = ReflectClassUtilKt.m145798g(mo144319c());
        if (clsM145798g == null) {
            clsM145798g = mo144319c();
        }
        return clsM145798g.isInstance(obj);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: J */
    public Collection<InterfaceC35909j> mo144947J() {
        InterfaceC35854d interfaceC35854dMo144957d = mo144957d();
        if (interfaceC35854dMo144957d.mo470h() != ClassKind.INTERFACE && interfaceC35854dMo144957d.mo470h() != ClassKind.OBJECT) {
            Collection<InterfaceC35851c> collectionMo469f = interfaceC35854dMo144957d.mo469f();
            C35645f0.m144275o(collectionMo469f, "descriptor.constructors");
            return collectionMo469f;
        }
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    /* renamed from: L */
    public InterfaceC35920o0 mo144949L(int i11) {
        DeserializedClassDescriptor deserializedClassDescriptor;
        Class<?> declaringClass;
        if (C35645f0.m144267g(mo144319c().getSimpleName(), "DefaultImpls") && (declaringClass = mo144319c().getDeclaringClass()) != null && declaringClass.isInterface()) {
            InterfaceC35725d interfaceC35725dM158883i = C38917b.m158883i(declaringClass);
            C35645f0.m144274n(interfaceC35725dM158883i, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) interfaceC35725dM158883i).mo144949L(i11);
        }
        InterfaceC35854d interfaceC35854dMo144957d = mo144957d();
        if (interfaceC35854dMo144957d instanceof DeserializedClassDescriptor) {
            deserializedClassDescriptor = (DeserializedClassDescriptor) interfaceC35854dMo144957d;
        } else {
            deserializedClassDescriptor = null;
        }
        if (deserializedClassDescriptor != null) {
            ProtoBuf.Class classM148379W0 = deserializedClassDescriptor.m148379W0();
            GeneratedMessageLite.C36217f<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable = JvmProtoBuf.f135253j;
            C35645f0.m144275o(classLocalVariable, "classLocalVariable");
            ProtoBuf.Property property = (ProtoBuf.Property) C35274e.m140398b(classM148379W0, classLocalVariable, i11);
            if (property != null) {
                return (InterfaceC35920o0) C36569v.m149221h(mo144319c(), property, deserializedClassDescriptor.m148378V0().m148519g(), deserializedClassDescriptor.m148378V0().m148522j(), deserializedClassDescriptor.m148381Y0(), KClassImpl$getLocalProperty$2$1$1.INSTANCE);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: a0 */
    public final MemberScope m144954a0() {
        return mo144957d().mo145407u().mo146279t();
    }

    @NotNull
    /* renamed from: b0 */
    public final MemberScope m144955b0() {
        MemberScope memberScopeMo480s0 = mo144957d().mo480s0();
        C35645f0.m144275o(memberScopeMo480s0, "descriptor.staticScope");
        return memberScopeMo480s0;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    @Nullable
    public KVisibility getVisibility() {
        AbstractC35954s visibility = mo144957d().getVisibility();
        C35645f0.m144275o(visibility, "descriptor.visibility");
        return C36569v.m149230q(visibility);
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public int hashCode() {
        return C38917b.m158881g(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isAbstract() {
        if (mo144957d().mo472i() == Modality.ABSTRACT) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isFinal() {
        if (mo144957d().mo472i() == Modality.FINAL) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    public boolean isOpen() {
        if (mo144957d().mo472i() == Modality.OPEN) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: k */
    public boolean mo144422k() {
        return mo144957d().mo474k();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: m */
    public boolean mo144423m() {
        if (mo144957d().mo472i() == Modality.SEALED) {
            return true;
        }
        return false;
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: w */
    public boolean mo144425w() {
        return mo144957d().mo483w();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: x */
    public boolean mo144426x() {
        return mo144957d().mo484x();
    }

    @Override // kotlin.reflect.InterfaceC35725d
    /* renamed from: y */
    public boolean mo144427y() {
        return mo144957d().mo485y();
    }
}
