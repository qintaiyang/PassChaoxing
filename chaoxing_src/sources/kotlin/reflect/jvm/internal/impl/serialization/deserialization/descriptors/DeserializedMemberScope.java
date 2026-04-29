package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import f60.InterfaceC32981b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35393l0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC36223a;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36238p;
import kotlin.reflect.jvm.internal.impl.resolve.C36307f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36372j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36380r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DeserializedMemberScope extends AbstractC36324f {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f135809f = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b */
    @NotNull
    public final C36372j f135810b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36355a f135811c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h f135812d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36410i f135813e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDeserializedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n502#1:513\n508#1:517\n508#1:532\n508#1:546\n492#1:572\n493#1,5:575\n492#1:580\n493#1,5:583\n1620#2,3:514\n1603#2,9:518\n1855#2:527\n1856#2:530\n1612#2:531\n1603#2,9:533\n1855#2:542\n1856#2:544\n1612#2:545\n1603#2,9:547\n1855#2:556\n1856#2:558\n1612#2:559\n1360#2:560\n1446#2,5:561\n1360#2:566\n1446#2,5:567\n857#2,2:573\n857#2,2:581\n857#2,2:588\n857#2,2:590\n857#2,2:592\n1620#2,3:594\n1603#2,9:597\n1855#2:606\n1856#2:608\n1612#2:609\n1#3:528\n1#3:529\n1#3:543\n1#3:557\n1#3:607\n*S KotlinDebug\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$NoReorderImplementation\n*L\n429#1:513\n432#1:517\n435#1:532\n438#1:546\n447#1:572\n447#1:575,5\n450#1:580\n450#1:583,5\n429#1:514,3\n432#1:518,9\n432#1:527\n432#1:530\n432#1:531\n435#1:533,9\n435#1:542\n435#1:544\n435#1:545\n438#1:547,9\n438#1:556\n438#1:558\n438#1:559\n441#1:560\n441#1:561,5\n444#1:566\n444#1:567,5\n447#1:573,2\n450#1:581,2\n473#1:588,2\n477#1:590,2\n492#1:592,2\n502#1:594,3\n508#1:597,9\n508#1:606\n508#1:608\n508#1:609\n432#1:529\n435#1:543\n438#1:557\n508#1:607\n*E\n"})
    public final class NoReorderImplementation implements InterfaceC36355a {

        /* renamed from: o */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f135814o = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "allProperties", "getAllProperties()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(NoReorderImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* renamed from: a */
        @NotNull
        public final List<ProtoBuf.Function> f135815a;

        /* renamed from: b */
        @NotNull
        public final List<ProtoBuf.Property> f135816b;

        /* renamed from: c */
        @NotNull
        public final List<ProtoBuf.TypeAlias> f135817c;

        /* renamed from: d */
        @NotNull
        public final InterfaceC36409h f135818d;

        /* renamed from: e */
        @NotNull
        public final InterfaceC36409h f135819e;

        /* renamed from: f */
        @NotNull
        public final InterfaceC36409h f135820f;

        /* renamed from: g */
        @NotNull
        public final InterfaceC36409h f135821g;

        /* renamed from: h */
        @NotNull
        public final InterfaceC36409h f135822h;

        /* renamed from: i */
        @NotNull
        public final InterfaceC36409h f135823i;

        /* renamed from: j */
        @NotNull
        public final InterfaceC36409h f135824j;

        /* renamed from: k */
        @NotNull
        public final InterfaceC36409h f135825k;

        /* renamed from: l */
        @NotNull
        public final InterfaceC36409h f135826l;

        /* renamed from: m */
        @NotNull
        public final InterfaceC36409h f135827m;

        /* renamed from: n */
        public final /* synthetic */ DeserializedMemberScope f135828n;

        public NoReorderImplementation(@NotNull final DeserializedMemberScope deserializedMemberScope, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, List<ProtoBuf.TypeAlias> typeAliasList) {
            C35645f0.m144276p(functionList, "functionList");
            C35645f0.m144276p(propertyList, "propertyList");
            C35645f0.m144276p(typeAliasList, "typeAliasList");
            this.f135828n = deserializedMemberScope;
            this.f135815a = functionList;
            this.f135816b = propertyList;
            this.f135817c = deserializedMemberScope.m148409q().m148515c().m148490g().mo148511f() ? typeAliasList : C35381h0.m142535J();
            this.f135818d = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$declaredFunctions$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35955s0> invoke() {
                    return this.this$0.m148443v();
                }
            });
            this.f135819e = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$declaredProperties$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35920o0> invoke() {
                    return this.this$0.m148446y();
                }
            });
            this.f135820f = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35965x0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allTypeAliases$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35965x0> invoke() {
                    return this.this$0.m148447z();
                }
            });
            this.f135821g = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allFunctions$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35955s0> invoke() {
                    return C35411r0.m143197I4(this.this$0.m148429D(), this.this$0.m148441t());
                }
            });
            this.f135822h = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allProperties$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35920o0> invoke() {
                    return C35411r0.m143197I4(this.this$0.m148430E(), this.this$0.m148442u());
                }
            });
            this.f135823i = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends InterfaceC35965x0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$typeAliasesByName$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Map<C36206f, ? extends InterfaceC35965x0> invoke() {
                    List listM148428C = this.this$0.m148428C();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(listM148428C, 10)), 16));
                    for (Object obj : listM148428C) {
                        C36206f name = ((InterfaceC35965x0) obj).getName();
                        C35645f0.m144275o(name, "it.name");
                        linkedHashMap.put(name, obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f135824j = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends List<? extends InterfaceC35955s0>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$functionsByName$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Map<C36206f, ? extends List<? extends InterfaceC35955s0>> invoke() {
                    List listM148426A = this.this$0.m148426A();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : listM148426A) {
                        C36206f name = ((InterfaceC35955s0) obj).getName();
                        C35645f0.m144275o(name, "it.name");
                        Object arrayList = linkedHashMap.get(name);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(name, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f135825k = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends List<? extends InterfaceC35920o0>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$propertiesByName$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Map<C36206f, ? extends List<? extends InterfaceC35920o0>> invoke() {
                    List listM148427B = this.this$0.m148427B();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : listM148427B) {
                        C36206f name = ((InterfaceC35920o0) obj).getName();
                        C35645f0.m144275o(name, "it.name");
                        Object arrayList = linkedHashMap.get(name);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(name, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f135826l = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$functionNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Set<? extends C36206f> invoke() {
                    DeserializedMemberScope.NoReorderImplementation noReorderImplementation = this.this$0;
                    List list = noReorderImplementation.f135815a;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    DeserializedMemberScope deserializedMemberScope2 = noReorderImplementation.f135828n;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(C36380r.m148528b(deserializedMemberScope2.m148409q().m148519g(), ((ProtoBuf.Function) ((InterfaceC36236n) it.next())).getName()));
                    }
                    return C35427w1.m143451C(linkedHashSet, deserializedMemberScope.mo148395u());
                }
            });
            this.f135827m = deserializedMemberScope.m148409q().m148520h().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$variableNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Set<? extends C36206f> invoke() {
                    DeserializedMemberScope.NoReorderImplementation noReorderImplementation = this.this$0;
                    List list = noReorderImplementation.f135816b;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    DeserializedMemberScope deserializedMemberScope2 = noReorderImplementation.f135828n;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(C36380r.m148528b(deserializedMemberScope2.m148409q().m148519g(), ((ProtoBuf.Property) ((InterfaceC36236n) it.next())).getName()));
                    }
                    return C35427w1.m143451C(linkedHashSet, deserializedMemberScope.mo148396v());
                }
            });
        }

        /* renamed from: A */
        public final List<InterfaceC35955s0> m148426A() {
            return (List) C36413l.m148597a(this.f135821g, this, f135814o[3]);
        }

        /* renamed from: B */
        public final List<InterfaceC35920o0> m148427B() {
            return (List) C36413l.m148597a(this.f135822h, this, f135814o[4]);
        }

        /* renamed from: C */
        public final List<InterfaceC35965x0> m148428C() {
            return (List) C36413l.m148597a(this.f135820f, this, f135814o[2]);
        }

        /* renamed from: D */
        public final List<InterfaceC35955s0> m148429D() {
            return (List) C36413l.m148597a(this.f135818d, this, f135814o[0]);
        }

        /* renamed from: E */
        public final List<InterfaceC35920o0> m148430E() {
            return (List) C36413l.m148597a(this.f135819e, this, f135814o[1]);
        }

        /* renamed from: F */
        public final Map<C36206f, Collection<InterfaceC35955s0>> m148431F() {
            return (Map) C36413l.m148597a(this.f135824j, this, f135814o[6]);
        }

        /* renamed from: G */
        public final Map<C36206f, Collection<InterfaceC35920o0>> m148432G() {
            return (Map) C36413l.m148597a(this.f135825k, this, f135814o[7]);
        }

        /* renamed from: H */
        public final Map<C36206f, InterfaceC35965x0> m148433H() {
            return (Map) C36413l.m148597a(this.f135823i, this, f135814o[5]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: a */
        public Collection<InterfaceC35955s0> mo148434a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            if (!mo148435b().contains(name)) {
                return C35381h0.m142535J();
            }
            Collection<InterfaceC35955s0> collection = m148431F().get(name);
            return collection == null ? C35381h0.m142535J() : collection;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: b */
        public Set<C36206f> mo148435b() {
            return (Set) C36413l.m148597a(this.f135826l, this, f135814o[8]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: c */
        public Collection<InterfaceC35920o0> mo148436c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            if (!mo148437d().contains(name)) {
                return C35381h0.m142535J();
            }
            Collection<InterfaceC35920o0> collection = m148432G().get(name);
            return collection == null ? C35381h0.m142535J() : collection;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: d */
        public Set<C36206f> mo148437d() {
            return (Set) C36413l.m148597a(this.f135827m, this, f135814o[9]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @Nullable
        /* renamed from: e */
        public InterfaceC35965x0 mo148438e(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return m148433H().get(name);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        /* renamed from: f */
        public void mo148439f(@NotNull Collection<InterfaceC35911k> result, @NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(result, "result");
            C35645f0.m144276p(kindFilter, "kindFilter");
            C35645f0.m144276p(nameFilter, "nameFilter");
            C35645f0.m144276p(location, "location");
            if (kindFilter.m148275a(C36322d.f135712c.m148287i())) {
                for (Object obj : m148427B()) {
                    C36206f name = ((InterfaceC35920o0) obj).getName();
                    C35645f0.m144275o(name, "it.name");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m148275a(C36322d.f135712c.m148282d())) {
                for (Object obj2 : m148426A()) {
                    C36206f name2 = ((InterfaceC35955s0) obj2).getName();
                    C35645f0.m144275o(name2, "it.name");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: g */
        public Set<C36206f> mo148440g() {
            List<ProtoBuf.TypeAlias> list = this.f135817c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(C36380r.m148528b(deserializedMemberScope.m148409q().m148519g(), ((ProtoBuf.TypeAlias) ((InterfaceC36236n) it.next())).getName()));
            }
            return linkedHashSet;
        }

        /* renamed from: t */
        public final List<InterfaceC35955s0> m148441t() {
            Set<C36206f> setMo148395u = this.f135828n.mo148395u();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo148395u.iterator();
            while (it.hasNext()) {
                C35396m0.m142729s0(arrayList, m148444w((C36206f) it.next()));
            }
            return arrayList;
        }

        /* renamed from: u */
        public final List<InterfaceC35920o0> m148442u() {
            Set<C36206f> setMo148396v = this.f135828n.mo148396v();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo148396v.iterator();
            while (it.hasNext()) {
                C35396m0.m142729s0(arrayList, m148445x((C36206f) it.next()));
            }
            return arrayList;
        }

        /* renamed from: v */
        public final List<InterfaceC35955s0> m148443v() {
            List<ProtoBuf.Function> list = this.f135815a;
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC35955s0 interfaceC35955s0M148321j = deserializedMemberScope.m148409q().m148518f().m148321j((ProtoBuf.Function) ((InterfaceC36236n) it.next()));
                if (!deserializedMemberScope.mo148397y(interfaceC35955s0M148321j)) {
                    interfaceC35955s0M148321j = null;
                }
                if (interfaceC35955s0M148321j != null) {
                    arrayList.add(interfaceC35955s0M148321j);
                }
            }
            return arrayList;
        }

        /* renamed from: y */
        public final List<InterfaceC35920o0> m148446y() {
            List<ProtoBuf.Property> list = this.f135816b;
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC35920o0 interfaceC35920o0M148323l = deserializedMemberScope.m148409q().m148518f().m148323l((ProtoBuf.Property) ((InterfaceC36236n) it.next()));
                if (interfaceC35920o0M148323l != null) {
                    arrayList.add(interfaceC35920o0M148323l);
                }
            }
            return arrayList;
        }

        /* renamed from: z */
        public final List<InterfaceC35965x0> m148447z() {
            List<ProtoBuf.TypeAlias> list = this.f135817c;
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC35965x0 interfaceC35965x0M148324m = deserializedMemberScope.m148409q().m148518f().m148324m((ProtoBuf.TypeAlias) ((InterfaceC36236n) it.next()));
                if (interfaceC35965x0M148324m != null) {
                    arrayList.add(interfaceC35965x0M148324m);
                }
            }
            return arrayList;
        }

        /* renamed from: w */
        public final List<InterfaceC35955s0> m148444w(C36206f c36206f) {
            List<InterfaceC35955s0> listM148429D = m148429D();
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM148429D) {
                if (C35645f0.m144267g(((InterfaceC35911k) obj).getName(), c36206f)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo148391l(c36206f, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* renamed from: x */
        public final List<InterfaceC35920o0> m148445x(C36206f c36206f) {
            List<InterfaceC35920o0> listM148430E = m148430E();
            DeserializedMemberScope deserializedMemberScope = this.f135828n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM148430E) {
                if (C35645f0.m144267g(((InterfaceC35911k) obj).getName(), c36206f)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo148392m(c36206f, arrayList);
            return arrayList.subList(size, arrayList.size());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDeserializedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n269#1:513\n269#1:528\n269#1:543\n287#1,17:581\n305#1,2:604\n296#1:606\n303#1:607\n305#1,2:613\n287#1,17:620\n305#1,2:642\n296#1:644\n370#1,11:645\n370#1,11:656\n1477#2:514\n1502#2,3:515\n1505#2,3:525\n1477#2:529\n1502#2,3:530\n1505#2,3:540\n1477#2:544\n1502#2,3:545\n1505#2,3:555\n1238#2,2:560\n1549#2:562\n1620#2,3:563\n1241#2:566\n1477#2:567\n1502#2,3:568\n1505#2,3:578\n1611#2:598\n1855#2:599\n1856#2:602\n1612#2:603\n1611#2:608\n1855#2:609\n1856#2:611\n1612#2:612\n1611#2:615\n1855#2:616\n1856#2:618\n1612#2:619\n1611#2:637\n1855#2:638\n1856#2:640\n1612#2:641\n361#3,7:518\n361#3,7:533\n361#3,7:548\n442#3:558\n392#3:559\n361#3,7:571\n1#4:600\n1#4:601\n1#4:610\n1#4:617\n1#4:639\n*S KotlinDebug\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n*L\n233#1:513\n235#1:528\n239#1:543\n272#1:581,17\n272#1:604,2\n272#1:606\n287#1:607\n287#1:613,2\n310#1:620,17\n310#1:642,2\n310#1:644\n348#1:645,11\n356#1:656,11\n233#1:514\n233#1:515,3\n233#1:525,3\n235#1:529\n235#1:530,3\n235#1:540,3\n239#1:544\n239#1:545,3\n239#1:555,3\n244#1:560,2\n246#1:562\n246#1:563,3\n244#1:566\n269#1:567\n269#1:568,3\n269#1:578,3\n272#1:598\n272#1:599\n272#1:602\n272#1:603\n287#1:608\n287#1:609\n287#1:611\n287#1:612\n303#1:615\n303#1:616\n303#1:618\n303#1:619\n310#1:637\n310#1:638\n310#1:640\n310#1:641\n233#1:518,7\n235#1:533,7\n239#1:548,7\n244#1:558\n244#1:559\n269#1:571,7\n272#1:601\n287#1:610\n303#1:617\n310#1:639\n*E\n"})
    public final class OptimizedImplementation implements InterfaceC36355a {

        /* renamed from: j */
        public static final /* synthetic */ InterfaceC36574n<Object>[] f135829j = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* renamed from: a */
        @NotNull
        public final Map<C36206f, byte[]> f135830a;

        /* renamed from: b */
        @NotNull
        public final Map<C36206f, byte[]> f135831b;

        /* renamed from: c */
        @NotNull
        public final Map<C36206f, byte[]> f135832c;

        /* renamed from: d */
        @NotNull
        public final InterfaceC36407f<C36206f, Collection<InterfaceC35955s0>> f135833d;

        /* renamed from: e */
        @NotNull
        public final InterfaceC36407f<C36206f, Collection<InterfaceC35920o0>> f135834e;

        /* renamed from: f */
        @NotNull
        public final InterfaceC36408g<C36206f, InterfaceC35965x0> f135835f;

        /* renamed from: g */
        @NotNull
        public final InterfaceC36409h f135836g;

        /* renamed from: h */
        @NotNull
        public final InterfaceC36409h f135837h;

        /* renamed from: i */
        public final /* synthetic */ DeserializedMemberScope f135838i;

        public OptimizedImplementation(@NotNull DeserializedMemberScope deserializedMemberScope, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, List<ProtoBuf.TypeAlias> typeAliasList) throws IOException {
            Map<C36206f, byte[]> mapM142667z;
            C35645f0.m144276p(functionList, "functionList");
            C35645f0.m144276p(propertyList, "propertyList");
            C35645f0.m144276p(typeAliasList, "typeAliasList");
            this.f135838i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                C36206f c36206fM148528b = C36380r.m148528b(deserializedMemberScope.m148409q().m148519g(), ((ProtoBuf.Function) ((InterfaceC36236n) obj)).getName());
                Object arrayList = linkedHashMap.get(c36206fM148528b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(c36206fM148528b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f135830a = m148456p(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f135838i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                C36206f c36206fM148528b2 = C36380r.m148528b(deserializedMemberScope2.m148409q().m148519g(), ((ProtoBuf.Property) ((InterfaceC36236n) obj2)).getName());
                Object arrayList2 = linkedHashMap2.get(c36206fM148528b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(c36206fM148528b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f135831b = m148456p(linkedHashMap2);
            if (this.f135838i.m148409q().m148515c().m148490g().mo148511f()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f135838i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    C36206f c36206fM148528b3 = C36380r.m148528b(deserializedMemberScope3.m148409q().m148519g(), ((ProtoBuf.TypeAlias) ((InterfaceC36236n) obj3)).getName());
                    Object arrayList3 = linkedHashMap3.get(c36206fM148528b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(c36206fM148528b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapM142667z = m148456p(linkedHashMap3);
            } else {
                mapM142667z = C35391k1.m142667z();
            }
            this.f135832c = mapM142667z;
            this.f135833d = this.f135838i.m148409q().m148520h().mo148552a(new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35955s0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$functions$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final Collection<InterfaceC35955s0> invoke(@NotNull C36206f it) {
                    C35645f0.m144276p(it, "it");
                    return this.this$0.m148453m(it);
                }
            });
            this.f135834e = this.f135838i.m148409q().m148520h().mo148552a(new InterfaceC39210l<C36206f, Collection<? extends InterfaceC35920o0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$properties$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final Collection<InterfaceC35920o0> invoke(@NotNull C36206f it) {
                    C35645f0.m144276p(it, "it");
                    return this.this$0.m148454n(it);
                }
            });
            this.f135835f = this.f135838i.m148409q().m148520h().mo148553b(new InterfaceC39210l<C36206f, InterfaceC35965x0>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$typeAliasByName$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @Nullable
                public final InterfaceC35965x0 invoke(@NotNull C36206f it) {
                    C35645f0.m144276p(it, "it");
                    return this.this$0.m148455o(it);
                }
            });
            InterfaceC36414m interfaceC36414mM148520h = this.f135838i.m148409q().m148520h();
            final DeserializedMemberScope deserializedMemberScope4 = this.f135838i;
            this.f135836g = interfaceC36414mM148520h.mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$functionNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Set<? extends C36206f> invoke() {
                    return C35427w1.m143451C(this.this$0.f135830a.keySet(), deserializedMemberScope4.mo148395u());
                }
            });
            InterfaceC36414m interfaceC36414mM148520h2 = this.f135838i.m148409q().m148520h();
            final DeserializedMemberScope deserializedMemberScope5 = this.f135838i;
            this.f135837h = interfaceC36414mM148520h2.mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$variableNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Set<? extends C36206f> invoke() {
                    return C35427w1.m143451C(this.this$0.f135831b.keySet(), deserializedMemberScope5.mo148396v());
                }
            });
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: a */
        public Collection<InterfaceC35955s0> mo148434a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            return !mo148435b().contains(name) ? C35381h0.m142535J() : this.f135833d.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: b */
        public Set<C36206f> mo148435b() {
            return (Set) C36413l.m148597a(this.f135836g, this, f135829j[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: c */
        public Collection<InterfaceC35920o0> mo148436c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            return !mo148437d().contains(name) ? C35381h0.m142535J() : this.f135834e.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: d */
        public Set<C36206f> mo148437d() {
            return (Set) C36413l.m148597a(this.f135837h, this, f135829j[1]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @Nullable
        /* renamed from: e */
        public InterfaceC35965x0 mo148438e(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return this.f135835f.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        /* renamed from: f */
        public void mo148439f(@NotNull Collection<InterfaceC35911k> result, @NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(result, "result");
            C35645f0.m144276p(kindFilter, "kindFilter");
            C35645f0.m144276p(nameFilter, "nameFilter");
            C35645f0.m144276p(location, "location");
            if (kindFilter.m148275a(C36322d.f135712c.m148287i())) {
                Set<C36206f> setMo148437d = mo148437d();
                ArrayList arrayList = new ArrayList();
                for (C36206f c36206f : setMo148437d) {
                    if (nameFilter.invoke(c36206f).booleanValue()) {
                        arrayList.addAll(mo148436c(c36206f, location));
                    }
                }
                C36307f.b INSTANCE = C36307f.b.f135676a;
                C35645f0.m144275o(INSTANCE, "INSTANCE");
                C35393l0.m142678r0(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m148275a(C36322d.f135712c.m148282d())) {
                Set<C36206f> setMo148435b = mo148435b();
                ArrayList arrayList2 = new ArrayList();
                for (C36206f c36206f2 : setMo148435b) {
                    if (nameFilter.invoke(c36206f2).booleanValue()) {
                        arrayList2.addAll(mo148434a(c36206f2, location));
                    }
                }
                C36307f.b INSTANCE2 = C36307f.b.f135676a;
                C35645f0.m144275o(INSTANCE2, "INSTANCE");
                C35393l0.m142678r0(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC36355a
        @NotNull
        /* renamed from: g */
        public Set<C36206f> mo148440g() {
            return this.f135832c.keySet();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Collection<InterfaceC35955s0> m148453m(C36206f c36206f) {
            List<ProtoBuf.Function> listM142535J;
            Map<C36206f, byte[]> map = this.f135830a;
            InterfaceC36238p<ProtoBuf.Function> PARSER = ProtoBuf.Function.PARSER;
            C35645f0.m144275o(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f135838i;
            byte[] bArr = map.get(c36206f);
            if (bArr != null) {
                List listM149335I3 = SequencesKt___SequencesKt.m149335I3(SequencesKt__SequencesKt.m149294u(new C36353xb5e458c1(PARSER, new ByteArrayInputStream(bArr), this.f135838i)));
                listM142535J = listM149335I3 != null ? listM149335I3 : C35381h0.m142535J();
            }
            ArrayList arrayList = new ArrayList(listM142535J.size());
            for (ProtoBuf.Function it : listM142535J) {
                MemberDeserializer memberDeserializerM148518f = deserializedMemberScope.m148409q().m148518f();
                C35645f0.m144275o(it, "it");
                InterfaceC35955s0 interfaceC35955s0M148321j = memberDeserializerM148518f.m148321j(it);
                if (!deserializedMemberScope.mo148397y(interfaceC35955s0M148321j)) {
                    interfaceC35955s0M148321j = null;
                }
                if (interfaceC35955s0M148321j != null) {
                    arrayList.add(interfaceC35955s0M148321j);
                }
            }
            deserializedMemberScope.mo148391l(c36206f, arrayList);
            return C36551a.m149114c(arrayList);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Collection<InterfaceC35920o0> m148454n(C36206f c36206f) {
            List<ProtoBuf.Property> listM142535J;
            Map<C36206f, byte[]> map = this.f135831b;
            InterfaceC36238p<ProtoBuf.Property> PARSER = ProtoBuf.Property.PARSER;
            C35645f0.m144275o(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f135838i;
            byte[] bArr = map.get(c36206f);
            if (bArr != null) {
                List listM149335I3 = SequencesKt___SequencesKt.m149335I3(SequencesKt__SequencesKt.m149294u(new C36353xb5e458c1(PARSER, new ByteArrayInputStream(bArr), this.f135838i)));
                listM142535J = listM149335I3 != null ? listM149335I3 : C35381h0.m142535J();
            }
            ArrayList arrayList = new ArrayList(listM142535J.size());
            for (ProtoBuf.Property it : listM142535J) {
                MemberDeserializer memberDeserializerM148518f = deserializedMemberScope.m148409q().m148518f();
                C35645f0.m144275o(it, "it");
                InterfaceC35920o0 interfaceC35920o0M148323l = memberDeserializerM148518f.m148323l(it);
                if (interfaceC35920o0M148323l != null) {
                    arrayList.add(interfaceC35920o0M148323l);
                }
            }
            deserializedMemberScope.mo148392m(c36206f, arrayList);
            return C36551a.m149114c(arrayList);
        }

        /* renamed from: o */
        public final InterfaceC35965x0 m148455o(C36206f c36206f) {
            ProtoBuf.TypeAlias delimitedFrom;
            byte[] bArr = this.f135832c.get(c36206f);
            if (bArr == null || (delimitedFrom = ProtoBuf.TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(bArr), this.f135838i.m148409q().m148515c().m148493j())) == null) {
                return null;
            }
            return this.f135838i.m148409q().m148518f().m148324m(delimitedFrom);
        }

        /* renamed from: p */
        public final Map<C36206f, byte[]> m148456p(Map<C36206f, ? extends Collection<? extends AbstractC36223a>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(C35388j1.m142584j(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((AbstractC36223a) it2.next()).writeDelimitedTo(byteArrayOutputStream);
                    arrayList.add(C35487h2.f133515a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$a */
    public interface InterfaceC36355a {
        @NotNull
        /* renamed from: a */
        Collection<InterfaceC35955s0> mo148434a(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

        @NotNull
        /* renamed from: b */
        Set<C36206f> mo148435b();

        @NotNull
        /* renamed from: c */
        Collection<InterfaceC35920o0> mo148436c(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

        @NotNull
        /* renamed from: d */
        Set<C36206f> mo148437d();

        @Nullable
        /* renamed from: e */
        InterfaceC35965x0 mo148438e(@NotNull C36206f c36206f);

        /* renamed from: f */
        void mo148439f(@NotNull Collection<InterfaceC35911k> collection, @NotNull C36322d c36322d, @NotNull InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l, @NotNull InterfaceC32981b interfaceC32981b);

        @NotNull
        /* renamed from: g */
        Set<C36206f> mo148440g();
    }

    /* renamed from: j */
    public abstract void mo148390j(@NotNull Collection<InterfaceC35911k> collection, @NotNull InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    @NotNull
    /* renamed from: n */
    public abstract C36202b mo148393n(@NotNull C36206f c36206f);

    @Nullable
    /* renamed from: t */
    public abstract Set<C36206f> mo148394t();

    @NotNull
    /* renamed from: u */
    public abstract Set<C36206f> mo148395u();

    @NotNull
    /* renamed from: v */
    public abstract Set<C36206f> mo148396v();

    public DeserializedMemberScope(@NotNull C36372j c11, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, @NotNull List<ProtoBuf.TypeAlias> typeAliasList, @NotNull final InterfaceC39199a<? extends Collection<C36206f>> classNames) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(functionList, "functionList");
        C35645f0.m144276p(propertyList, "propertyList");
        C35645f0.m144276p(typeAliasList, "typeAliasList");
        C35645f0.m144276p(classNames, "classNames");
        this.f135810b = c11;
        this.f135811c = m148407o(functionList, propertyList, typeAliasList);
        this.f135812d = c11.m148520h().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$classNames$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Set<? extends C36206f> invoke() {
                return C35411r0.m143313f6(classNames.invoke());
            }
        });
        this.f135813e = c11.m148520h().mo148556e(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$classifierNamesLazy$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final Set<? extends C36206f> invoke() {
                Set<C36206f> setMo148394t = this.this$0.mo148394t();
                if (setMo148394t == null) {
                    return null;
                }
                return C35427w1.m143451C(C35427w1.m143451C(this.this$0.m148410r(), this.this$0.f135811c.mo148440g()), setMo148394t);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return this.f135811c.mo148434a(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        return this.f135811c.mo148435b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return this.f135811c.mo148436c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        return this.f135811c.mo148437d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        if (mo148413x(name)) {
            return m148408p(name);
        }
        if (this.f135811c.mo148440g().contains(name)) {
            return m148412w(name);
        }
        return null;
    }

    @NotNull
    /* renamed from: k */
    public final Collection<InterfaceC35911k> m148406k(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        C35645f0.m144276p(location, "location");
        ArrayList arrayList = new ArrayList(0);
        C36322d.a aVar = C36322d.f135712c;
        if (kindFilter.m148275a(aVar.m148285g())) {
            mo148390j(arrayList, nameFilter);
        }
        this.f135811c.mo148439f(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m148275a(aVar.m148281c())) {
            for (C36206f c36206f : m148410r()) {
                if (nameFilter.invoke(c36206f).booleanValue()) {
                    C36551a.m149112a(arrayList, m148408p(c36206f));
                }
            }
        }
        if (kindFilter.m148275a(C36322d.f135712c.m148286h())) {
            for (C36206f c36206f2 : this.f135811c.mo148440g()) {
                if (nameFilter.invoke(c36206f2).booleanValue()) {
                    C36551a.m149112a(arrayList, this.f135811c.mo148438e(c36206f2));
                }
            }
        }
        return C36551a.m149114c(arrayList);
    }

    /* renamed from: l */
    public void mo148391l(@NotNull C36206f name, @NotNull List<InterfaceC35955s0> functions) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(functions, "functions");
    }

    /* renamed from: m */
    public void mo148392m(@NotNull C36206f name, @NotNull List<InterfaceC35920o0> descriptors) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(descriptors, "descriptors");
    }

    /* renamed from: o */
    public final InterfaceC36355a m148407o(List<ProtoBuf.Function> list, List<ProtoBuf.Property> list2, List<ProtoBuf.TypeAlias> list3) {
        return this.f135810b.m148515c().m148490g().mo148509d() ? new NoReorderImplementation(this, list, list2, list3) : new OptimizedImplementation(this, list, list2, list3);
    }

    /* renamed from: p */
    public final InterfaceC35854d m148408p(C36206f c36206f) {
        return this.f135810b.m148515c().m148485b(mo148393n(c36206f));
    }

    @NotNull
    /* renamed from: q */
    public final C36372j m148409q() {
        return this.f135810b;
    }

    @NotNull
    /* renamed from: r */
    public final Set<C36206f> m148410r() {
        return (Set) C36413l.m148597a(this.f135812d, this, f135809f[0]);
    }

    /* renamed from: s */
    public final Set<C36206f> m148411s() {
        return (Set) C36413l.m148598b(this.f135813e, this, f135809f[1]);
    }

    /* renamed from: w */
    public final InterfaceC35965x0 m148412w(C36206f c36206f) {
        return this.f135811c.mo148438e(c36206f);
    }

    /* renamed from: x */
    public boolean mo148413x(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return m148410r().contains(name);
    }

    /* renamed from: y */
    public boolean mo148397y(@NotNull InterfaceC35955s0 function) {
        C35645f0.m144276p(function, "function");
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @Nullable
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return m148411s();
    }
}
