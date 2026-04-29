package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import b60.C2888d;
import b60.InterfaceC2885a;
import b60.InterfaceC2887c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.C35849b0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35923q;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35905w;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35886g;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36120t;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36380r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36402a;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.C36552b;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmBuiltInsCustomizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1747#2,3:346\n1603#2,9:349\n1855#2:358\n1856#2:360\n1612#2:361\n1549#2:362\n1620#2,3:363\n766#2:366\n857#2:367\n1747#2,3:368\n858#2:371\n766#2:372\n857#2:373\n2624#2,3:374\n858#2:377\n1549#2:378\n1620#2,3:379\n1747#2,3:382\n1603#2,9:385\n1855#2:394\n1856#2:396\n1612#2:397\n1#3:359\n1#3:395\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n*L\n108#1:346,3\n124#1:349,9\n124#1:358\n124#1:360\n124#1:361\n173#1:362\n173#1:363,3\n187#1:366\n187#1:367\n192#1:368,3\n187#1:371\n288#1:372\n288#1:373\n290#1:374,3\n288#1:377\n297#1:378\n297#1:379,3\n324#1:382,3\n235#1:385,9\n235#1:394\n235#1:396\n235#1:397\n124#1:359\n235#1:395\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JvmBuiltInsCustomizer implements InterfaceC2885a, InterfaceC2887c {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134128h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* renamed from: a */
    @NotNull
    public final InterfaceC35855d0 f134129a;

    /* renamed from: b */
    @NotNull
    public final C35819d f134130b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36409h f134131c;

    /* renamed from: d */
    @NotNull
    public final AbstractC36466d0 f134132d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36409h f134133e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC36402a<C36203c, InterfaceC35854d> f134134f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC36409h f134135g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum JDKMemberStatus {
        HIDDEN,
        VISIBLE,
        NOT_CONSIDERED,
        DROP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$b */
    public static final class C35812b extends AbstractC35905w {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0
        @NotNull
        /* renamed from: F0, reason: merged with bridge method [inline-methods] */
        public MemberScope.C36317b mo145299t() {
            return MemberScope.C36317b.f135693b;
        }

        public C35812b(InterfaceC35855d0 interfaceC35855d0, C36203c c36203c) {
            super(interfaceC35855d0, c36203c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$c */
    public static final class C35813c extends C36552b.b<InterfaceC35854d, JDKMemberStatus> {

        /* renamed from: a */
        public final /* synthetic */ String f134137a;

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef<JDKMemberStatus> f134138b;

        public C35813c(String str, Ref.ObjectRef<JDKMemberStatus> objectRef) {
            this.f134137a = str;
            this.f134138b = objectRef;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo144876b(@NotNull InterfaceC35854d javaClassDescriptor) {
            C35645f0.m144276p(javaClassDescriptor, "javaClassDescriptor");
            String strM146669a = C36120t.m146669a(SignatureBuildingComponents.f134955a, javaClassDescriptor, this.f134137a);
            C35823h c35823h = C35823h.f134167a;
            if (c35823h.m145340e().contains(strM146669a)) {
                this.f134138b.element = JDKMemberStatus.HIDDEN;
            } else if (c35823h.m145343h().contains(strM146669a)) {
                this.f134138b.element = JDKMemberStatus.VISIBLE;
            } else if (c35823h.m145338c().contains(strM146669a)) {
                this.f134138b.element = JDKMemberStatus.DROP;
            }
            return this.f134138b.element == null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public JDKMemberStatus mo145300a() {
            JDKMemberStatus jDKMemberStatus = this.f134138b.element;
            return jDKMemberStatus == null ? JDKMemberStatus.NOT_CONSIDERED : jDKMemberStatus;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a */
    public /* synthetic */ class C35811a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134136a;

        static {
            int[] iArr = new int[JDKMemberStatus.values().length];
            try {
                iArr[JDKMemberStatus.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JDKMemberStatus.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JDKMemberStatus.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f134136a = iArr;
        }
    }

    public JvmBuiltInsCustomizer(@NotNull InterfaceC35855d0 moduleDescriptor, @NotNull final InterfaceC36414m storageManager, @NotNull InterfaceC39199a<JvmBuiltIns.C35808a> settingsComputation) {
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(settingsComputation, "settingsComputation");
        this.f134129a = moduleDescriptor;
        this.f134130b = C35819d.f134163a;
        this.f134131c = storageManager.mo148555d(settingsComputation);
        this.f134132d = m145288l(storageManager);
        this.f134133e = storageManager.mo148555d(new InterfaceC39199a<AbstractC36484j0>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$cloneableType$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36484j0 invoke() {
                return FindClassInModuleKt.m145354c(this.this$0.m145295u().m145277a(), JvmBuiltInClassDescriptorFactory.f134113d.m145270a(), new NotFoundClasses(storageManager, this.this$0.m145295u().m145277a())).mo145407u();
            }
        });
        this.f134134f = storageManager.mo148558g();
        this.f134135g = storageManager.mo148555d(new InterfaceC39199a<InterfaceC35844e>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$notConsideredDeprecation$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC35844e invoke() {
                return InterfaceC35844e.f134204w0.m145395a(C35378g0.m142517l(AnnotationUtilKt.m145386b(this.this$0.f134129a.mo145426s(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, 6, null)));
            }
        });
    }

    /* renamed from: s */
    public static final Iterable m145285s(JvmBuiltInsCustomizer this$0, InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(this$0, "this$0");
        Collection<AbstractC36466d0> collectionMo145452i = interfaceC35854d.mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "it.typeConstructor.supertypes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo145452i.iterator();
        while (it.hasNext()) {
            InterfaceC35860f interfaceC35860fMo486c = ((AbstractC36466d0) it.next()).mo148013J0().mo486c();
            InterfaceC35860f interfaceC35860fMo145348a = interfaceC35860fMo486c != null ? interfaceC35860fMo486c.mo145348a() : null;
            InterfaceC35854d interfaceC35854d2 = interfaceC35860fMo145348a instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo145348a : null;
            LazyJavaClassDescriptor lazyJavaClassDescriptorM145292q = interfaceC35854d2 != null ? this$0.m145292q(interfaceC35854d2) : null;
            if (lazyJavaClassDescriptorM145292q != null) {
                arrayList.add(lazyJavaClassDescriptorM145292q);
            }
        }
        return arrayList;
    }

    @Override // b60.InterfaceC2887c
    /* renamed from: a */
    public boolean mo4004a(@NotNull InterfaceC35854d classDescriptor, @NotNull InterfaceC35955s0 functionDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorM145292q = m145292q(classDescriptor);
        if (lazyJavaClassDescriptorM145292q == null || !functionDescriptor.getAnnotations().mo145391f0(C2888d.m4005a())) {
            return true;
        }
        if (!m145295u().m145278b()) {
            return false;
        }
        String strM146672c = C36121u.m146672c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo145417J = lazyJavaClassDescriptorM145292q.mo145417J();
        C36206f name = functionDescriptor.getName();
        C35645f0.m144275o(name, "functionDescriptor.name");
        Collection<InterfaceC35955s0> collectionMo145591a = lazyJavaClassMemberScopeMo145417J.mo145591a(name, NoLookupLocation.FROM_BUILTINS);
        if ((collectionMo145591a instanceof Collection) && collectionMo145591a.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionMo145591a.iterator();
        while (it.hasNext()) {
            if (C35645f0.m144267g(C36121u.m146672c((InterfaceC35955s0) it.next(), false, false, 3, null), strM146672c)) {
                return true;
            }
        }
        return false;
    }

    @Override // b60.InterfaceC2885a
    @NotNull
    /* renamed from: b */
    public Collection<InterfaceC35851c> mo3997b(@NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        if (classDescriptor.mo470h() != ClassKind.CLASS || !m145295u().m145278b()) {
            return C35381h0.m142535J();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM145292q = m145292q(classDescriptor);
        if (lazyJavaClassDescriptorM145292q == null) {
            return C35381h0.m142535J();
        }
        InterfaceC35854d interfaceC35854dM145328f = C35819d.m145328f(this.f134130b, DescriptorUtilsKt.m148119l(lazyJavaClassDescriptorM145292q), C35817b.f134141i.m145307a(), null, 4, null);
        if (interfaceC35854dM145328f == null) {
            return C35381h0.m142535J();
        }
        TypeSubstitutor typeSubstitutorM148896c = C35824i.m145346a(interfaceC35854dM145328f, lazyJavaClassDescriptorM145292q).m148896c();
        List<InterfaceC35851c> listMo469f = lazyJavaClassDescriptorM145292q.mo469f();
        ArrayList<InterfaceC35851c> arrayList = new ArrayList();
        for (Object obj : listMo469f) {
            InterfaceC35851c interfaceC35851c = (InterfaceC35851c) obj;
            if (interfaceC35851c.getVisibility().m145851d()) {
                Collection<InterfaceC35851c> collectionMo469f = interfaceC35854dM145328f.mo469f();
                C35645f0.m144275o(collectionMo469f, "defaultKotlinVersion.constructors");
                Collection<InterfaceC35851c> collection = collectionMo469f;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (InterfaceC35851c it : collection) {
                        C35645f0.m144275o(it, "it");
                        if (m145284o(it, typeSubstitutorM148896c, interfaceC35851c)) {
                            break;
                        }
                    }
                }
                if (!m145297x(interfaceC35851c, classDescriptor) && !AbstractC35802g.m145182k0(interfaceC35851c) && !C35823h.f134167a.m145339d().contains(C36120t.m146669a(SignatureBuildingComponents.f134955a, lazyJavaClassDescriptorM145292q, C36121u.m146672c(interfaceC35851c, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        for (InterfaceC35851c interfaceC35851c2 : arrayList) {
            InterfaceC35962w.a<? extends InterfaceC35962w> aVarMo145536o = interfaceC35851c2.mo145536o();
            aVarMo145536o.mo145680r(classDescriptor);
            aVarMo145536o.mo145670h(classDescriptor.mo145407u());
            aVarMo145536o.mo145669g();
            aVarMo145536o.mo145665c(typeSubstitutorM148896c.m148706j());
            if (!C35823h.f134167a.m145342g().contains(C36120t.m146669a(SignatureBuildingComponents.f134955a, lazyJavaClassDescriptorM145292q, C36121u.m146672c(interfaceC35851c2, false, false, 3, null)))) {
                aVarMo145536o.mo145674l(m145294t());
            }
            InterfaceC35962w interfaceC35962wBuild = aVarMo145536o.build();
            C35645f0.m144274n(interfaceC35962wBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((InterfaceC35851c) interfaceC35962wBuild);
        }
        return arrayList2;
    }

    @Override // b60.InterfaceC2885a
    @NotNull
    /* renamed from: c */
    public Collection<AbstractC36466d0> mo3998c(@NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        C36204d c36204dM148120m = DescriptorUtilsKt.m148120m(classDescriptor);
        C35823h c35823h = C35823h.f134167a;
        if (!c35823h.m145344i(c36204dM148120m)) {
            return c35823h.m145345j(c36204dM148120m) ? C35378g0.m142517l(this.f134132d) : C35381h0.m142535J();
        }
        AbstractC36484j0 cloneableType = m145290n();
        C35645f0.m144275o(cloneableType, "cloneableType");
        return C35381h0.m142542Q(cloneableType, this.f134132d);
    }

    @Override // b60.InterfaceC2885a
    @NotNull
    /* renamed from: d */
    public Collection<InterfaceC35955s0> mo3999d(@NotNull final C36206f name, @NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        if (C35645f0.m144267g(name, C35816a.f134139e.m145304a()) && (classDescriptor instanceof DeserializedClassDescriptor) && AbstractC35802g.m145174d0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List<ProtoBuf.Function> functionList = deserializedClassDescriptor.m148379W0().getFunctionList();
            C35645f0.m144275o(functionList, "classDescriptor.classProto.functionList");
            List<ProtoBuf.Function> list = functionList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (C35645f0.m144267g(C36380r.m148528b(deserializedClassDescriptor.m148378V0().m148519g(), ((ProtoBuf.Function) it.next()).getName()), C35816a.f134139e.m145304a())) {
                        return C35381h0.m142535J();
                    }
                }
            }
            return C35378g0.m142517l(m145287k(deserializedClassDescriptor, (InterfaceC35955s0) C35411r0.m143337k5(m145290n().mo146279t().mo145591a(name, NoLookupLocation.FROM_BUILTINS))));
        }
        if (!m145295u().m145278b()) {
            return C35381h0.m142535J();
        }
        Collection<InterfaceC35955s0> collectionM145289m = m145289m(classDescriptor, new InterfaceC39210l<MemberScope, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getFunctions$2
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<InterfaceC35955s0> invoke(@NotNull MemberScope it2) {
                C35645f0.m144276p(it2, "it");
                return it2.mo145591a(name, NoLookupLocation.FROM_BUILTINS);
            }
        });
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35955s0 interfaceC35955s0 : collectionM145289m) {
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35955s0.mo468b();
            C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC35962w interfaceC35962wMo145415c = interfaceC35955s0.mo145415c(C35824i.m145346a((InterfaceC35854d) interfaceC35911kMo468b, classDescriptor).m148896c());
            C35645f0.m144274n(interfaceC35962wMo145415c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC35962w.a<? extends InterfaceC35955s0> aVarMo145536o = ((InterfaceC35955s0) interfaceC35962wMo145415c).mo145536o();
            aVarMo145536o.mo145680r(classDescriptor);
            aVarMo145536o.mo145663a(classDescriptor.mo145418W());
            aVarMo145536o.mo145669g();
            int i11 = C35811a.f134136a[m145293r(interfaceC35955s0).ordinal()];
            InterfaceC35955s0 interfaceC35955s02 = null;
            if (i11 != 1) {
                if (i11 == 2) {
                    aVarMo145536o.mo145674l(m145294t());
                } else if (i11 != 3) {
                }
                InterfaceC35962w interfaceC35962wBuild = aVarMo145536o.build();
                C35645f0.m144273m(interfaceC35962wBuild);
                interfaceC35955s02 = (InterfaceC35955s0) interfaceC35962wBuild;
            } else if (!C35849b0.m145408a(classDescriptor)) {
                aVarMo145536o.mo145677o();
                InterfaceC35962w interfaceC35962wBuild2 = aVarMo145536o.build();
                C35645f0.m144273m(interfaceC35962wBuild2);
                interfaceC35955s02 = (InterfaceC35955s0) interfaceC35962wBuild2;
            }
            if (interfaceC35955s02 != null) {
                arrayList.add(interfaceC35955s02);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public final AbstractC36466d0 m145288l(InterfaceC36414m interfaceC36414m) {
        C35886g c35886g = new C35886g(new C35812b(this.f134129a, new C36203c("java.io")), C36206f.m147335h("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, C35378g0.m142517l(new LazyWrappedType(interfaceC36414m, new InterfaceC39199a<AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$superTypes$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36466d0 invoke() {
                AbstractC36484j0 abstractC36484j0M145224i = this.this$0.f134129a.mo145426s().m145224i();
                C35645f0.m144275o(abstractC36484j0M145224i, "moduleDescriptor.builtIns.anyType");
                return abstractC36484j0M145224i;
            }
        })), InterfaceC35957t0.f134543a, false, interfaceC36414m);
        c35886g.m145551G0(MemberScope.C36317b.f135693b, C35424v1.m143436k(), null);
        AbstractC36484j0 abstractC36484j0Mo145407u = c35886g.mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "mockSerializableClass.defaultType");
        return abstractC36484j0Mo145407u;
    }

    /* renamed from: n */
    public final AbstractC36484j0 m145290n() {
        return (AbstractC36484j0) C36413l.m148597a(this.f134133e, this, f134128h[1]);
    }

    @Override // b60.InterfaceC2885a
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Set<C36206f> mo4000e(@NotNull InterfaceC35854d classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo145417J;
        Set<C36206f> setMo145592b;
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        if (!m145295u().m145278b()) {
            return C35424v1.m143436k();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM145292q = m145292q(classDescriptor);
        return (lazyJavaClassDescriptorM145292q == null || (lazyJavaClassMemberScopeMo145417J = lazyJavaClassDescriptorM145292q.mo145417J()) == null || (setMo145592b = lazyJavaClassMemberScopeMo145417J.mo145592b()) == null) ? C35424v1.m143436k() : setMo145592b;
    }

    /* renamed from: t */
    public final InterfaceC35844e m145294t() {
        return (InterfaceC35844e) C36413l.m148597a(this.f134135g, this, f134128h[2]);
    }

    /* renamed from: u */
    public final JvmBuiltIns.C35808a m145295u() {
        return (JvmBuiltIns.C35808a) C36413l.m148597a(this.f134131c, this, f134128h[0]);
    }

    /* renamed from: o */
    public static final boolean m145284o(InterfaceC35909j interfaceC35909j, TypeSubstitutor typeSubstitutor, InterfaceC35909j interfaceC35909j2) {
        if (OverridingUtil.m147961x(interfaceC35909j, interfaceC35909j2.mo145415c(typeSubstitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public static final Iterable m145286w(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.mo145348a().mo145349e();
    }

    /* renamed from: k */
    public final InterfaceC35955s0 m145287k(DeserializedClassDescriptor deserializedClassDescriptor, InterfaceC35955s0 interfaceC35955s0) {
        InterfaceC35962w.a<? extends InterfaceC35955s0> aVarMo145536o = interfaceC35955s0.mo145536o();
        aVarMo145536o.mo145680r(deserializedClassDescriptor);
        aVarMo145536o.mo145678p(C35925r.f134479e);
        aVarMo145536o.mo145670h(deserializedClassDescriptor.mo145407u());
        aVarMo145536o.mo145663a(deserializedClassDescriptor.mo145418W());
        InterfaceC35962w interfaceC35962wBuild = aVarMo145536o.build();
        C35645f0.m144273m(interfaceC35962wBuild);
        return (InterfaceC35955s0) interfaceC35962wBuild;
    }

    /* renamed from: m */
    public final Collection<InterfaceC35955s0> m145289m(InterfaceC35854d interfaceC35854d, InterfaceC39210l<? super MemberScope, ? extends Collection<? extends InterfaceC35955s0>> interfaceC39210l) {
        final LazyJavaClassDescriptor lazyJavaClassDescriptorM145292q = m145292q(interfaceC35854d);
        if (lazyJavaClassDescriptorM145292q == null) {
            return C35381h0.m142535J();
        }
        Collection<InterfaceC35854d> collectionM145334g = this.f134130b.m145334g(DescriptorUtilsKt.m148119l(lazyJavaClassDescriptorM145292q), C35817b.f134141i.m145307a());
        final InterfaceC35854d interfaceC35854d2 = (InterfaceC35854d) C35411r0.m143402y3(collectionM145334g);
        if (interfaceC35854d2 == null) {
            return C35381h0.m142535J();
        }
        C36556f.b bVar = C36556f.f136268c;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionM145334g, 10));
        Iterator<T> it = collectionM145334g.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtilsKt.m148119l((InterfaceC35854d) it.next()));
        }
        C36556f c36556fM149145b = bVar.m149145b(arrayList);
        boolean zM145331c = this.f134130b.m145331c(interfaceC35854d);
        MemberScope memberScopeMo145417J = this.f134134f.mo148570a(DescriptorUtilsKt.m148119l(lazyJavaClassDescriptorM145292q), new InterfaceC39199a<InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getAdditionalFunctions$fakeJavaClassDescriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final InterfaceC35854d invoke() {
                LazyJavaClassDescriptor lazyJavaClassDescriptor = lazyJavaClassDescriptorM145292q;
                InterfaceC35987d EMPTY = InterfaceC35987d.f134624a;
                C35645f0.m144275o(EMPTY, "EMPTY");
                return lazyJavaClassDescriptor.m146112J0(EMPTY, interfaceC35854d2);
            }
        }).mo145417J();
        C35645f0.m144275o(memberScopeMo145417J, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
        Collection<? extends InterfaceC35955s0> collectionInvoke = interfaceC39210l.invoke(memberScopeMo145417J);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) obj;
            if (interfaceC35955s0.mo145351h() == CallableMemberDescriptor.Kind.DECLARATION && interfaceC35955s0.getVisibility().m145851d() && !AbstractC35802g.m145182k0(interfaceC35955s0)) {
                Collection<? extends InterfaceC35962w> collectionMo145349e = interfaceC35955s0.mo145349e();
                C35645f0.m144275o(collectionMo145349e, "analogueMember.overriddenDescriptors");
                Collection<? extends InterfaceC35962w> collection = collectionMo145349e;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it2 = collection.iterator();
                    while (it2.hasNext()) {
                        InterfaceC35911k interfaceC35911kMo468b = ((InterfaceC35962w) it2.next()).mo468b();
                        C35645f0.m144275o(interfaceC35911kMo468b, "it.containingDeclaration");
                        if (c36556fM149145b.contains(DescriptorUtilsKt.m148119l(interfaceC35911kMo468b))) {
                            break;
                        }
                    }
                }
                if (!m145296v(interfaceC35955s0, zM145331c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: q */
    public final LazyJavaClassDescriptor m145292q(InterfaceC35854d interfaceC35854d) {
        C36202b c36202bM145321n;
        C36203c c36203cM147292b;
        if (AbstractC35802g.m145168a0(interfaceC35854d) || !AbstractC35802g.m145161B0(interfaceC35854d)) {
            return null;
        }
        C36204d c36204dM148120m = DescriptorUtilsKt.m148120m(interfaceC35854d);
        if (c36204dM148120m.m147318f() && (c36202bM145321n = C35818c.f134143a.m145321n(c36204dM148120m)) != null && (c36203cM147292b = c36202bM145321n.m147292b()) != null) {
            InterfaceC35854d interfaceC35854dM145769d = C35923q.m145769d(m145295u().m145277a(), c36203cM147292b, NoLookupLocation.FROM_BUILTINS);
            if (interfaceC35854dM145769d instanceof LazyJavaClassDescriptor) {
                return (LazyJavaClassDescriptor) interfaceC35854dM145769d;
            }
        }
        return null;
    }

    /* renamed from: r */
    public final JDKMemberStatus m145293r(InterfaceC35962w interfaceC35962w) {
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35962w.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objM149120b = C36552b.m149120b(C35378g0.m142517l((InterfaceC35854d) interfaceC35911kMo468b), new C35821f(this), new C35813c(C36121u.m146672c(interfaceC35962w, false, false, 3, null), new Ref.ObjectRef()));
        C35645f0.m144275o(objM149120b, "jvmDescriptor = computeJ…CONSIDERED\n            })");
        return (JDKMemberStatus) objM149120b;
    }

    /* renamed from: v */
    public final boolean m145296v(InterfaceC35955s0 interfaceC35955s0, boolean z11) {
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35955s0.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM146672c = C36121u.m146672c(interfaceC35955s0, false, false, 3, null);
        if (z11 ^ C35823h.f134167a.m145341f().contains(C36120t.m146669a(SignatureBuildingComponents.f134955a, (InterfaceC35854d) interfaceC35911kMo468b, strM146672c))) {
            return true;
        }
        Boolean boolM149123e = C36552b.m149123e(C35378g0.m142517l(interfaceC35955s0), C35820e.f134164a, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$isMutabilityViolation$2
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
            @Override // q50.InterfaceC39210l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                boolean z12;
                if (callableMemberDescriptor.mo145351h() == CallableMemberDescriptor.Kind.DECLARATION) {
                    C35819d c35819d = this.this$0.f134130b;
                    InterfaceC35911k interfaceC35911kMo468b2 = callableMemberDescriptor.mo468b();
                    C35645f0.m144274n(interfaceC35911kMo468b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    z12 = c35819d.m145331c((InterfaceC35854d) interfaceC35911kMo468b2);
                }
                return Boolean.valueOf(z12);
            }
        });
        C35645f0.m144275o(boolM149123e, "private fun SimpleFuncti…scriptor)\n        }\n    }");
        return boolM149123e.booleanValue();
    }

    /* renamed from: x */
    public final boolean m145297x(InterfaceC35909j interfaceC35909j, InterfaceC35854d interfaceC35854d) {
        C36204d c36204dM148120m;
        if (interfaceC35909j.mo145382g().size() == 1) {
            List<InterfaceC35850b1> valueParameters = interfaceC35909j.mo145382g();
            C35645f0.m144275o(valueParameters, "valueParameters");
            InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC35850b1) C35411r0.m143347m5(valueParameters)).getType().mo148013J0().mo486c();
            if (interfaceC35860fMo486c != null) {
                c36204dM148120m = DescriptorUtilsKt.m148120m(interfaceC35860fMo486c);
            } else {
                c36204dM148120m = null;
            }
            if (C35645f0.m144267g(c36204dM148120m, DescriptorUtilsKt.m148120m(interfaceC35854d))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
