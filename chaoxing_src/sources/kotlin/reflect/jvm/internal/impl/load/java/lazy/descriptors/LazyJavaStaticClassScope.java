package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import f60.InterfaceC32981b;
import h60.InterfaceC33568g;
import h60.InterfaceC33578q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.C35984a;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C35998g;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35994c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.reflect.jvm.internal.impl.utils.C36552b;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLazyJavaStaticClassScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,171:1\n1#2:172\n1477#3:173\n1502#3,3:174\n1505#3,3:184\n1549#3:193\n1620#3,3:194\n361#4,7:177\n76#5:187\n96#5,5:188\n*S KotlinDebug\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n*L\n112#1:173\n112#1:174,3\n112#1:184,3\n168#1:193\n168#1:194,3\n112#1:177,7\n114#1:187\n114#1:188,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaStaticClassScope extends AbstractC36025d {

    /* renamed from: n */
    @NotNull
    public final InterfaceC33568g f134792n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35994c f134793o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$a */
    public static final class C36020a extends C36552b.b<InterfaceC35854d, C35487h2> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35854d f134794a;

        /* renamed from: b */
        public final /* synthetic */ Set<R> f134795b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39210l<MemberScope, Collection<R>> f134796c;

        /* JADX WARN: Multi-variable type inference failed */
        public C36020a(InterfaceC35854d interfaceC35854d, Set<R> set, InterfaceC39210l<? super MemberScope, ? extends Collection<? extends R>> interfaceC39210l) {
            this.f134794a = interfaceC35854d;
            this.f134795b = set;
            this.f134796c = interfaceC39210l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.b, kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo144876b(@NotNull InterfaceC35854d current) {
            C35645f0.m144276p(current, "current");
            if (current == this.f134794a) {
                return true;
            }
            MemberScope memberScopeMo480s0 = current.mo480s0();
            C35645f0.m144275o(memberScopeMo480s0, "current.staticScope");
            if (!(memberScopeMo480s0 instanceof AbstractC36025d)) {
                return true;
            }
            this.f134795b.addAll((Collection) this.f134796c.invoke(memberScopeMo480s0));
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.e
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo145300a() {
            m146237e();
            return C35487h2.f133515a;
        }

        /* renamed from: e */
        public void m146237e() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(@NotNull C36010d c11, @NotNull InterfaceC33568g jClass, @NotNull InterfaceC35994c ownerDescriptor) {
        super(c11);
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(jClass, "jClass");
        C35645f0.m144276p(ownerDescriptor, "ownerDescriptor");
        this.f134792n = jClass;
        this.f134793o = ownerDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo146169q() {
        return new ClassDeclaredMemberIndex(this.f134792n, new InterfaceC39210l<InterfaceC33578q, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computeMemberIndex$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull InterfaceC33578q it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(it.isStatic());
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public InterfaceC35994c mo146135D() {
        return this.f134793o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: m */
    public Set<C36206f> mo146162m(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        return C35424v1.m143436k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: o */
    public Set<C36206f> mo146165o(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        Set<C36206f> setM143308e6 = C35411r0.m143308e6(m146220z().invoke().mo146084a());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM146010b = C35998g.m146010b(mo146135D());
        Set<C36206f> setMo145592b = lazyJavaStaticClassScopeM146010b != null ? lazyJavaStaticClassScopeM146010b.mo145592b() : null;
        if (setMo145592b == null) {
            setMo145592b = C35424v1.m143436k();
        }
        setM143308e6.addAll(setMo145592b);
        if (this.f134792n.mo135853I()) {
            setM143308e6.addAll(C35381h0.m142542Q(C35803h.f133995f, C35803h.f133993d));
        }
        setM143308e6.addAll(m146218x().m146076a().m146069w().mo158892d(m146218x(), mo146135D()));
        return setM143308e6;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: p */
    public void mo146167p(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
        m146218x().m146076a().m146069w().mo158893e(m146218x(), mo146135D(), name, result);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: s */
    public void mo146172s(@NotNull Collection<InterfaceC35955s0> result, @NotNull C36206f name) {
        C35645f0.m144276p(result, "result");
        C35645f0.m144276p(name, "name");
        Collection<? extends InterfaceC35955s0> collectionM145964e = C35984a.m145964e(name, m146235T(name, mo146135D()), result, mo146135D(), m146218x().m146076a().m146049c(), m146218x().m146076a().m146057k().mo148860b());
        C35645f0.m144275o(collectionM145964e, "resolveOverridesForStati…rridingUtil\n            )");
        result.addAll(collectionM145964e);
        if (this.f134792n.mo135853I()) {
            if (C35645f0.m144267g(name, C35803h.f133995f)) {
                InterfaceC35955s0 interfaceC35955s0M147992g = C36270c.m147992g(mo146135D());
                C35645f0.m144275o(interfaceC35955s0M147992g, "createEnumValueOfMethod(ownerDescriptor)");
                result.add(interfaceC35955s0M147992g);
            } else if (C35645f0.m144267g(name, C35803h.f133993d)) {
                InterfaceC35955s0 interfaceC35955s0M147993h = C36270c.m147993h(mo146135D());
                C35645f0.m144275o(interfaceC35955s0M147993h, "createEnumValuesMethod(ownerDescriptor)");
                result.add(interfaceC35955s0M147993h);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.AbstractC36025d, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: t */
    public void mo146174t(@NotNull final C36206f name, @NotNull Collection<InterfaceC35920o0> result) {
        C36206f c36206f;
        Collection<InterfaceC35920o0> collection;
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
        Set setM146232P = m146232P(mo146135D(), new LinkedHashSet(), new InterfaceC39210l<MemberScope, Collection<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<? extends InterfaceC35920o0> invoke(@NotNull MemberScope it) {
                C35645f0.m144276p(it, "it");
                return it.mo145593c(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            }
        });
        if (result.isEmpty()) {
            c36206f = name;
            collection = result;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM146232P) {
                InterfaceC35920o0 interfaceC35920o0M146234S = m146234S((InterfaceC35920o0) obj);
                Object arrayList = linkedHashMap.get(interfaceC35920o0M146234S);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(interfaceC35920o0M146234S, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM145964e = C35984a.m145964e(c36206f, (Collection) ((Map.Entry) it.next()).getValue(), collection, mo146135D(), m146218x().m146076a().m146049c(), m146218x().m146076a().m146057k().mo148860b());
                C35645f0.m144275o(collectionM145964e, "resolveOverridesForStati…ingUtil\n                )");
                C35396m0.m142729s0(arrayList2, collectionM145964e);
            }
            collection.addAll(arrayList2);
        } else {
            Collection<? extends InterfaceC35920o0> collectionM145964e2 = C35984a.m145964e(name, setM146232P, result, mo146135D(), m146218x().m146076a().m146049c(), m146218x().m146076a().m146057k().mo148860b());
            c36206f = name;
            collection = result;
            C35645f0.m144275o(collectionM145964e2, "resolveOverridesForStati…ingUtil\n                )");
            collection.addAll(collectionM145964e2);
        }
        if (this.f134792n.mo135853I() && C35645f0.m144267g(c36206f, C35803h.f133994e)) {
            C36551a.m149112a(collection, C36270c.m147991f(mo146135D()));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: u */
    public Set<C36206f> mo146176u(@NotNull C36322d kindFilter, @Nullable InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        Set<C36206f> setM143308e6 = C35411r0.m143308e6(m146220z().invoke().mo146087d());
        m146232P(mo146135D(), setM143308e6, new InterfaceC39210l<MemberScope, Collection<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computePropertyNames$1$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Collection<C36206f> invoke(@NotNull MemberScope it) {
                C35645f0.m144276p(it, "it");
                return it.mo145594d();
            }
        });
        if (this.f134792n.mo135853I()) {
            setM143308e6.add(C35803h.f133994e);
        }
        return setM143308e6;
    }

    /* renamed from: Q */
    public static final Iterable m146230Q(InterfaceC35854d interfaceC35854d) {
        Collection<AbstractC36466d0> collectionMo145452i = interfaceC35854d.mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "it.typeConstructor.supertypes");
        return SequencesKt___SequencesKt.m149447l0(SequencesKt___SequencesKt.m149373S1(C35411r0.m143174E1(collectionMo145452i), new InterfaceC39210l<AbstractC36466d0, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35854d invoke(AbstractC36466d0 abstractC36466d0) {
                InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
                if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
                    return (InterfaceC35854d) interfaceC35860fMo486c;
                }
                return null;
            }
        }));
    }

    /* renamed from: P */
    public final <R> Set<R> m146232P(InterfaceC35854d interfaceC35854d, Set<R> set, InterfaceC39210l<? super MemberScope, ? extends Collection<? extends R>> interfaceC39210l) {
        C36552b.m149120b(C35378g0.m142517l(interfaceC35854d), C36024c.f134798a, new C36020a(interfaceC35854d, set, interfaceC39210l));
        return set;
    }

    /* renamed from: S */
    public final InterfaceC35920o0 m146234S(InterfaceC35920o0 interfaceC35920o0) {
        if (interfaceC35920o0.mo145351h().isReal()) {
            return interfaceC35920o0;
        }
        Collection<? extends InterfaceC35920o0> collectionMo145349e = interfaceC35920o0.mo145349e();
        C35645f0.m144275o(collectionMo145349e, "this.overriddenDescriptors");
        Collection<? extends InterfaceC35920o0> collection = collectionMo145349e;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
        for (InterfaceC35920o0 it : collection) {
            C35645f0.m144275o(it, "it");
            arrayList.add(m146234S(it));
        }
        return (InterfaceC35920o0) C35411r0.m143347m5(C35411r0.m143304e2(arrayList));
    }

    /* renamed from: T */
    public final Set<InterfaceC35955s0> m146235T(C36206f c36206f, InterfaceC35854d interfaceC35854d) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM146010b = C35998g.m146010b(interfaceC35854d);
        if (lazyJavaStaticClassScopeM146010b == null) {
            return C35424v1.m143436k();
        }
        return C35411r0.m143313f6(lazyJavaStaticClassScopeM146010b.mo145591a(c36206f, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
    }
}
