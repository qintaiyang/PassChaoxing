package kotlin.reflect.full;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.TypeCastException;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36575o;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.InterfaceC36577q;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.C36552b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/full/KClasses\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n288#2,2:282\n288#2,2:284\n800#2,11:286\n800#2,11:297\n766#2:308\n857#2,2:309\n766#2:311\n857#2,2:312\n800#2,11:314\n766#2:325\n857#2,2:326\n766#2:328\n857#2,2:329\n766#2:331\n857#2,2:332\n766#2:334\n857#2,2:335\n766#2:337\n857#2,2:338\n766#2:340\n857#2,2:341\n766#2:343\n857#2,2:344\n1603#2,9:346\n1855#2:355\n1856#2:357\n1612#2:358\n1549#2:359\n1620#2,3:360\n661#2,4:363\n1726#2,3:367\n665#2,7:370\n1549#2:377\n1620#2,3:378\n1#3:356\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/full/KClasses\n*L\n36#1:282,2\n47#1:284,2\n89#1:286,11\n96#1:297,11\n103#1:308\n103#1:309,2\n110#1:311\n110#1:312,2\n119#1:314,11\n126#1:325\n126#1:326,2\n133#1:328\n133#1:329,2\n141#1:331\n141#1:332,2\n148#1:334\n148#1:335,2\n155#1:337\n155#1:338,2\n162#1:340\n162#1:341,2\n169#1:343\n169#1:344,2\n184#1:346,9\n184#1:355\n184#1:357\n184#1:358\n223#1:359\n223#1:360,3\n276#1:363,4\n276#1:367,3\n276#1:370,7\n200#1:377\n200#1:378,3\n184#1:356\n*E\n"})
@InterfaceC38925j(name = "KClasses")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KClasses {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.full.KClasses$a */
    public static final class C35728a extends C36552b.f<InterfaceC36578r, InterfaceC36578r> {
        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public boolean mo144876b(@NotNull InterfaceC36578r current) {
            C35645f0.m144276p(current, "current");
            ((LinkedList) this.f136260a).add(current);
            return true;
        }
    }

    @NotNull
    /* renamed from: B */
    public static final Collection<InterfaceC35738i<?>> m144826B(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<InterfaceC35724c<?>> collectionMo144320s = interfaceC35725d.mo144320s();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo144320s) {
            if (obj instanceof InterfaceC35738i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: D */
    public static final Collection<InterfaceC35738i<?>> m144828D(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144964h = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144964h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144964h) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m144844T(kCallableImpl) && (kCallableImpl instanceof InterfaceC35738i)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: F */
    public static final <T> Collection<InterfaceC36577q<T, ?, ?>> m144830F(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144964h = ((KClassImpl) interfaceC35725d).m144952Y().invoke().m144964h();
        ArrayList arrayList = new ArrayList();
        for (T t11 : collectionM144964h) {
            KCallableImpl kCallableImpl = (KCallableImpl) t11;
            if (m144844T(kCallableImpl) && (kCallableImpl instanceof InterfaceC36577q)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: H */
    public static final Collection<InterfaceC35738i<?>> m144832H(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144964h = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144964h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144964h) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m144845U(kCallableImpl) && (kCallableImpl instanceof InterfaceC35738i)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: J */
    public static final <T> Collection<InterfaceC36576p<T, ?>> m144834J(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144964h = ((KClassImpl) interfaceC35725d).m144952Y().invoke().m144964h();
        ArrayList arrayList = new ArrayList();
        for (T t11 : collectionM144964h) {
            KCallableImpl kCallableImpl = (KCallableImpl) t11;
            if (m144845U(kCallableImpl) && (kCallableImpl instanceof InterfaceC36576p)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: L */
    public static final <T> InterfaceC35738i<T> m144836L(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        T next;
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Iterator<T> it = ((KClassImpl) interfaceC35725d).mo144419f().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC35738i interfaceC35738i = (InterfaceC35738i) next;
            C35645f0.m144274n(interfaceC35738i, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            InterfaceC35962w interfaceC35962wMo144938J = ((KFunctionImpl) interfaceC35738i).mo144938J();
            C35645f0.m144274n(interfaceC35962wMo144938J, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((InterfaceC35909j) interfaceC35962wMo144938J).mo145488n0()) {
                break;
            }
        }
        return (InterfaceC35738i) next;
    }

    @NotNull
    /* renamed from: N */
    public static final Collection<InterfaceC35738i<?>> m144838N(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144965i = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144965i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144965i) {
            if (obj instanceof InterfaceC35738i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: P */
    public static final Collection<InterfaceC36575o<?>> m144840P(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144965i = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144965i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144965i) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m144845U(kCallableImpl) && (kCallableImpl instanceof InterfaceC36575o)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: R */
    public static final List<InterfaceC35725d<?>> m144842R(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        List<InterfaceC36578r> listMo144421i = interfaceC35725d.mo144421i();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo144421i.iterator();
        while (it.hasNext()) {
            InterfaceC35736g interfaceC35736gMo144524n = ((InterfaceC36578r) it.next()).mo144524n();
            InterfaceC35725d interfaceC35725d2 = interfaceC35736gMo144524n instanceof InterfaceC35725d ? (InterfaceC35725d) interfaceC35736gMo144524n : null;
            if (interfaceC35725d2 != null) {
                arrayList.add(interfaceC35725d2);
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: V */
    public static final boolean m144846V(@NotNull InterfaceC35725d<?> interfaceC35725d, @NotNull final InterfaceC35725d<?> base) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        C35645f0.m144276p(base, "base");
        if (C35645f0.m144267g(interfaceC35725d, base)) {
            return true;
        }
        Boolean boolM149123e = C36552b.m149123e(C35378g0.m142517l(interfaceC35725d), new C35732d(new PropertyReference1() { // from class: kotlin.reflect.full.KClasses$isSubclassOf$1
            @Override // kotlin.reflect.InterfaceC36576p
            @Nullable
            public Object get(@Nullable Object obj) {
                return KClasses.m144842R((InterfaceC35725d) obj);
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC35724c
            @NotNull
            public String getName() {
                return "superclasses";
            }

            @Override // kotlin.jvm.internal.CallableReference
            @NotNull
            public InterfaceC35737h getOwner() {
                return C35661n0.m144343h(KClasses.class, "kotlin-reflection");
            }

            @Override // kotlin.jvm.internal.CallableReference
            @NotNull
            public String getSignature() {
                return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
            }
        }), new InterfaceC39210l<InterfaceC35725d<?>, Boolean>() { // from class: kotlin.reflect.full.KClasses$isSubclassOf$2
            @Override // q50.InterfaceC39210l
            public final Boolean invoke(InterfaceC35725d<?> interfaceC35725d2) {
                return Boolean.valueOf(C35645f0.m144267g(interfaceC35725d2, base));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        C35645f0.m144275o(boolM149123e, "base: KClass<*>): Boolea…erclasses) { it == base }");
        return boolM149123e.booleanValue();
    }

    /* renamed from: W */
    public static final Iterable m144847W(InterfaceC36576p tmp0, InterfaceC35725d interfaceC35725d) {
        C35645f0.m144276p(tmp0, "$tmp0");
        return (Iterable) tmp0.invoke(interfaceC35725d);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: X */
    public static final boolean m144848X(@NotNull InterfaceC35725d<?> interfaceC35725d, @NotNull InterfaceC35725d<?> derived) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        C35645f0.m144276p(derived, "derived");
        return m144846V(derived, interfaceC35725d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: Y */
    public static final <T> T m144849Y(@NotNull InterfaceC35725d<T> interfaceC35725d, @Nullable Object obj) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        if (!interfaceC35725d.mo144417D(obj)) {
            return null;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.safeCast");
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: d */
    public static final <T> T m144853d(@NotNull InterfaceC35725d<T> interfaceC35725d, @Nullable Object obj) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        if (interfaceC35725d.mo144417D(obj)) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.cast");
            return obj;
        }
        throw new TypeCastException("Value cannot be cast to " + interfaceC35725d.mo144428z());
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: e */
    public static final <T> T m144854e(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Iterator<T> it = interfaceC35725d.mo144419f().iterator();
        T t11 = null;
        boolean z11 = false;
        T t12 = null;
        while (true) {
            if (it.hasNext()) {
                T next = it.next();
                List<KParameter> parameters = ((InterfaceC35738i) next).getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    Iterator<T> it2 = parameters.iterator();
                    while (it2.hasNext()) {
                        if (!((KParameter) it2.next()).mo144781o()) {
                            break;
                        }
                    }
                }
                if (z11) {
                    break;
                }
                z11 = true;
                t12 = next;
            } else if (z11) {
                t11 = t12;
            }
        }
        InterfaceC35738i interfaceC35738i = (InterfaceC35738i) t11;
        if (interfaceC35738i != null) {
            return (T) interfaceC35738i.callBy(C35391k1.m142667z());
        }
        throw new IllegalArgumentException("Class should have a single no-arg constructor: " + interfaceC35725d);
    }

    @NotNull
    /* renamed from: f */
    public static final Collection<InterfaceC35725d<?>> m144855f(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<InterfaceC36578r> collectionM144857h = m144857h(interfaceC35725d);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionM144857h, 10));
        for (InterfaceC36578r interfaceC36578r : collectionM144857h) {
            InterfaceC35736g interfaceC35736gMo144524n = interfaceC36578r.mo144524n();
            InterfaceC35725d interfaceC35725d2 = interfaceC35736gMo144524n instanceof InterfaceC35725d ? (InterfaceC35725d) interfaceC35736gMo144524n : null;
            if (interfaceC35725d2 == null) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + interfaceC36578r);
            }
            arrayList.add(interfaceC35725d2);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static final Collection<InterfaceC36578r> m144857h(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Object objM149121c = C36552b.m149121c(interfaceC35725d.mo144421i(), C35731c.f133786a, new C36552b.h(), new C35728a());
        C35645f0.m144275o(objM149121c, "dfs(\n        supertypes,…        }\n        }\n    )");
        return (Collection) objM149121c;
    }

    @Nullable
    /* renamed from: j */
    public static final InterfaceC35725d<?> m144859j(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        Object next;
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Iterator<T> it = interfaceC35725d.mo144414A().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC35725d interfaceC35725d2 = (InterfaceC35725d) next;
            C35645f0.m144274n(interfaceC35725d2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl) interfaceC35725d2).mo144957d().mo475m0()) {
                break;
            }
        }
        return (InterfaceC35725d) next;
    }

    @Nullable
    /* renamed from: l */
    public static final Object m144861l(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        InterfaceC35725d<?> interfaceC35725dM144859j = m144859j(interfaceC35725d);
        if (interfaceC35725dM144859j != null) {
            return interfaceC35725dM144859j.mo144415B();
        }
        return null;
    }

    @NotNull
    /* renamed from: n */
    public static final Collection<InterfaceC35738i<?>> m144863n(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144968l = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144968l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144968l) {
            if (obj instanceof InterfaceC35738i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: p */
    public static final Collection<InterfaceC35738i<?>> m144865p(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144969m = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144969m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144969m) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m144844T(kCallableImpl) && (kCallableImpl instanceof InterfaceC35738i)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: r */
    public static final <T> Collection<InterfaceC36577q<T, ?, ?>> m144867r(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144969m = ((KClassImpl) interfaceC35725d).m144952Y().invoke().m144969m();
        ArrayList arrayList = new ArrayList();
        for (T t11 : collectionM144969m) {
            KCallableImpl kCallableImpl = (KCallableImpl) t11;
            if (m144844T(kCallableImpl) && (kCallableImpl instanceof InterfaceC36577q)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: t */
    public static final Collection<InterfaceC35738i<?>> m144869t(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144969m = ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144969m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM144969m) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m144845U(kCallableImpl) && (kCallableImpl instanceof InterfaceC35738i)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: v */
    public static final <T> Collection<InterfaceC36576p<T, ?>> m144871v(@NotNull InterfaceC35725d<T> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        Collection<KCallableImpl<?>> collectionM144969m = ((KClassImpl) interfaceC35725d).m144952Y().invoke().m144969m();
        ArrayList arrayList = new ArrayList();
        for (T t11 : collectionM144969m) {
            KCallableImpl kCallableImpl = (KCallableImpl) t11;
            if (m144845U(kCallableImpl) && (kCallableImpl instanceof InterfaceC36576p)) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: x */
    public static final Collection<InterfaceC35724c<?>> m144873x(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        return ((KClassImpl.Data) ((KClassImpl) interfaceC35725d).m144952Y().invoke()).m144968l();
    }

    @NotNull
    /* renamed from: z */
    public static final InterfaceC36578r m144875z(@NotNull final InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        AbstractC36484j0 abstractC36484j0Mo145407u = ((KClassImpl) interfaceC35725d).mo144957d().mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "this as KClassImpl<*>).descriptor.defaultType");
        return new KTypeImpl(abstractC36484j0Mo145407u, new InterfaceC39199a<Type>() { // from class: kotlin.reflect.full.KClasses$defaultType$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Type invoke() {
                return ((KClassImpl) interfaceC35725d).mo144319c();
            }
        });
    }

    /* renamed from: T */
    public static final boolean m144844T(KCallableImpl<?> kCallableImpl) {
        if (kCallableImpl.mo144938J().mo145383g0() != null) {
            return true;
        }
        return false;
    }

    /* renamed from: U */
    public static final boolean m144845U(KCallableImpl<?> kCallableImpl) {
        return !m144844T(kCallableImpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final Iterable m144850a(InterfaceC36578r interfaceC36578r) {
        InterfaceC35725d interfaceC35725d;
        InterfaceC35736g interfaceC35736gMo144524n = interfaceC36578r.mo144524n();
        InterfaceC39199a interfaceC39199a = null;
        Object[] objArr = 0;
        if (interfaceC35736gMo144524n instanceof InterfaceC35725d) {
            interfaceC35725d = (InterfaceC35725d) interfaceC35736gMo144524n;
        } else {
            interfaceC35725d = null;
        }
        if (interfaceC35725d != null) {
            List<InterfaceC36578r> listMo144421i = interfaceC35725d.mo144421i();
            if (interfaceC36578r.getArguments().isEmpty()) {
                return listMo144421i;
            }
            C35645f0.m144274n(interfaceC36578r, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            TypeSubstitutor typeSubstitutorM148700f = TypeSubstitutor.m148700f(((KTypeImpl) interfaceC36578r).m145055g());
            List<InterfaceC36578r> list = listMo144421i;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            for (InterfaceC36578r interfaceC36578r2 : list) {
                C35645f0.m144274n(interfaceC36578r2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
                AbstractC36466d0 abstractC36466d0M148710p = typeSubstitutorM148700f.m148710p(((KTypeImpl) interfaceC36578r2).m145055g(), Variance.INVARIANT);
                if (abstractC36466d0M148710p != null) {
                    C35645f0.m144275o(abstractC36466d0M148710p, "substitutor.substitute((…: $supertype ($current)\")");
                    arrayList.add(new KTypeImpl(abstractC36466d0M148710p, interfaceC39199a, 2, objArr == true ? 1 : 0));
                } else {
                    throw new KotlinReflectionInternalError("Type substitution failed: " + interfaceC36578r2 + " (" + interfaceC36578r + ')');
                }
            }
            return arrayList;
        }
        throw new KotlinReflectionInternalError("Supertype not a class: " + interfaceC36578r);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35700o(message = "This function creates a type which rarely makes sense for generic classes. For example, such type can only be used in signatures of members of that class. Use starProjectedType or createType() for clearer semantics.")
    /* renamed from: A */
    public static /* synthetic */ void m144825A(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: C */
    public static /* synthetic */ void m144827C(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: E */
    public static /* synthetic */ void m144829E(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: G */
    public static /* synthetic */ void m144831G(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: I */
    public static /* synthetic */ void m144833I(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: K */
    public static /* synthetic */ void m144835K(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: M */
    public static /* synthetic */ void m144837M(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: O */
    public static /* synthetic */ void m144839O(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: Q */
    public static /* synthetic */ void m144841Q(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: S */
    public static /* synthetic */ void m144843S(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: g */
    public static /* synthetic */ void m144856g(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: i */
    public static /* synthetic */ void m144858i(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: k */
    public static /* synthetic */ void m144860k(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: m */
    public static /* synthetic */ void m144862m(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: o */
    public static /* synthetic */ void m144864o(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: q */
    public static /* synthetic */ void m144866q(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: s */
    public static /* synthetic */ void m144868s(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: u */
    public static /* synthetic */ void m144870u(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: w */
    public static /* synthetic */ void m144872w(InterfaceC35725d interfaceC35725d) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: y */
    public static /* synthetic */ void m144874y(InterfaceC35725d interfaceC35725d) {
    }
}
