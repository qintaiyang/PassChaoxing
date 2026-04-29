package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import e60.C32734a;
import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.AbstractC35270a;
import k60.C35271b;
import k60.C35275f;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35956t;
import kotlin.reflect.jvm.internal.impl.descriptors.C35964x;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35958u;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35879c0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35895m;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g;
import kotlin.reflect.jvm.internal.impl.resolve.C36268a;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractC36382t;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36372j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36380r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36383u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36384v;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36387y;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36410i;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36432b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import r60.C39468b;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,424:1\n288#2,2:425\n766#2:427\n857#2,2:428\n1549#2:430\n1620#2,3:431\n1549#2:434\n1620#2,3:435\n1603#2,9:438\n1855#2:447\n1856#2:449\n1612#2:450\n661#2,11:452\n1#3:448\n1#3:451\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n*L\n136#1:425,2\n148#1:427\n148#1:428,2\n148#1:430\n148#1:431,3\n154#1:434\n154#1:435,3\n185#1:438,9\n185#1:447\n185#1:449\n185#1:450\n215#1:452,11\n185#1:448\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DeserializedClassDescriptor extends AbstractC35874a implements InterfaceC35958u {

    /* renamed from: g */
    @NotNull
    public final ProtoBuf.Class f135778g;

    /* renamed from: h */
    @NotNull
    public final AbstractC35270a f135779h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC35957t0 f135780i;

    /* renamed from: j */
    @NotNull
    public final C36202b f135781j;

    /* renamed from: k */
    @NotNull
    public final Modality f135782k;

    /* renamed from: l */
    @NotNull
    public final AbstractC35954s f135783l;

    /* renamed from: m */
    @NotNull
    public final ClassKind f135784m;

    /* renamed from: n */
    @NotNull
    public final C36372j f135785n;

    /* renamed from: o */
    @NotNull
    public final AbstractC36324f f135786o;

    /* renamed from: p */
    @NotNull
    public final DeserializedClassTypeConstructor f135787p;

    /* renamed from: q */
    @NotNull
    public final ScopesHolderForClass<DeserializedClassMemberScope> f135788q;

    /* renamed from: r */
    @Nullable
    public final EnumEntryClassDescriptors f135789r;

    /* renamed from: s */
    @NotNull
    public final InterfaceC35911k f135790s;

    /* renamed from: t */
    @NotNull
    public final InterfaceC36410i<InterfaceC35851c> f135791t;

    /* renamed from: u */
    @NotNull
    public final InterfaceC36409h<Collection<InterfaceC35851c>> f135792u;

    /* renamed from: v */
    @NotNull
    public final InterfaceC36410i<InterfaceC35854d> f135793v;

    /* renamed from: w */
    @NotNull
    public final InterfaceC36409h<Collection<InterfaceC35854d>> f135794w;

    /* renamed from: x */
    @NotNull
    public final InterfaceC36410i<AbstractC35969z0<AbstractC36484j0>> f135795x;

    /* renamed from: y */
    @NotNull
    public final AbstractC36382t.a f135796y;

    /* renamed from: z */
    @NotNull
    public final InterfaceC35844e f135797z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,424:1\n1549#2:425\n1620#2,3:426\n1446#2,5:430\n1446#2,5:435\n1#3:429\n196#4,5:440\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n*L\n269#1:425\n269#1:426,3\n349#1:430,5\n355#1:435,5\n361#1:440,5\n*E\n"})
    public final class DeserializedClassMemberScope extends DeserializedMemberScope {

        /* renamed from: g */
        @NotNull
        public final AbstractC36448f f135798g;

        /* renamed from: h */
        @NotNull
        public final InterfaceC36409h<Collection<InterfaceC35911k>> f135799h;

        /* renamed from: i */
        @NotNull
        public final InterfaceC36409h<Collection<AbstractC36466d0>> f135800i;

        /* renamed from: j */
        public final /* synthetic */ DeserializedClassDescriptor f135801j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$a */
        public static final class C36341a extends AbstractC36308g {

            /* renamed from: a */
            public final /* synthetic */ List<D> f135802a;

            public C36341a(List<D> list) {
                this.f135802a = list;
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
            /* renamed from: a */
            public void mo145604a(@NotNull CallableMemberDescriptor fakeOverride) {
                C35645f0.m144276p(fakeOverride, "fakeOverride");
                OverridingUtil.m147939K(fakeOverride, null);
                this.f135802a.add(fakeOverride);
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g
            /* renamed from: e */
            public void mo145605e(@NotNull CallableMemberDescriptor fromSuper, @NotNull CallableMemberDescriptor fromCurrent) {
                C35645f0.m144276p(fromSuper, "fromSuper");
                C35645f0.m144276p(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC35897o) {
                    ((AbstractC35897o) fromCurrent).m145616Q0(C35956t.f134542a, fromSuper);
                }
            }
        }

        public DeserializedClassMemberScope(@NotNull DeserializedClassDescriptor deserializedClassDescriptor, AbstractC36448f kotlinTypeRefiner) {
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f135801j = deserializedClassDescriptor;
            C36372j c36372jM148378V0 = deserializedClassDescriptor.m148378V0();
            List<ProtoBuf.Function> functionList = deserializedClassDescriptor.m148379W0().getFunctionList();
            C35645f0.m144275o(functionList, "classProto.functionList");
            List<ProtoBuf.Property> propertyList = deserializedClassDescriptor.m148379W0().getPropertyList();
            C35645f0.m144275o(propertyList, "classProto.propertyList");
            List<ProtoBuf.TypeAlias> typeAliasList = deserializedClassDescriptor.m148379W0().getTypeAliasList();
            C35645f0.m144275o(typeAliasList, "classProto.typeAliasList");
            List<Integer> nestedClassNameList = deserializedClassDescriptor.m148379W0().getNestedClassNameList();
            C35645f0.m144275o(nestedClassNameList, "classProto.nestedClassNameList");
            List<Integer> list = nestedClassNameList;
            InterfaceC35272c interfaceC35272cM148519g = deserializedClassDescriptor.m148378V0().m148519g();
            final ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C36380r.m148528b(interfaceC35272cM148519g, ((Number) it.next()).intValue()));
            }
            super(c36372jM148378V0, functionList, propertyList, typeAliasList, new InterfaceC39199a<List<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends C36206f> invoke() {
                    return arrayList;
                }
            });
            this.f135798g = kotlinTypeRefiner;
            this.f135799h = m148409q().m148520h().mo148555d(new InterfaceC39199a<Collection<? extends InterfaceC35911k>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$allDescriptors$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Collection<? extends InterfaceC35911k> invoke() {
                    return this.this$0.m148406k(C36322d.f135724o, MemberScope.f135690a.m148245a(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                }
            });
            this.f135800i = m148409q().m148520h().mo148555d(new InterfaceC39199a<Collection<? extends AbstractC36466d0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$refinedSupertypes$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Collection<? extends AbstractC36466d0> invoke() {
                    return this.this$0.f135798g.mo148845g(this.this$0.m148389C());
                }
            });
        }

        /* renamed from: B */
        public final <D extends CallableMemberDescriptor> void m148388B(C36206f c36206f, Collection<? extends D> collection, List<D> list) {
            m148409q().m148515c().m148496m().mo148860b().m147969v(c36206f, collection, new ArrayList(list), m148389C(), new C36341a(list));
        }

        /* renamed from: C */
        public final DeserializedClassDescriptor m148389C() {
            return this.f135801j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        @NotNull
        /* renamed from: a */
        public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            mo146092e(name, location);
            return super.mo145591a(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: c */
        public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            mo146092e(name, location);
            return super.mo145593c(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        /* renamed from: e */
        public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            C32734a.m133119a(m148409q().m148515c().m148498o(), location, m148389C(), name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        @NotNull
        /* renamed from: g */
        public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
            C35645f0.m144276p(kindFilter, "kindFilter");
            C35645f0.m144276p(nameFilter, "nameFilter");
            return this.f135799h.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
        @Nullable
        /* renamed from: h */
        public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
            InterfaceC35854d interfaceC35854dM148404f;
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            mo146092e(name, location);
            EnumEntryClassDescriptors enumEntryClassDescriptors = m148389C().f135789r;
            return (enumEntryClassDescriptors == null || (interfaceC35854dM148404f = enumEntryClassDescriptors.m148404f(name)) == null) ? super.mo146093h(name, location) : interfaceC35854dM148404f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: j */
        public void mo148390j(@NotNull Collection<InterfaceC35911k> result, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
            C35645f0.m144276p(result, "result");
            C35645f0.m144276p(nameFilter, "nameFilter");
            EnumEntryClassDescriptors enumEntryClassDescriptors = m148389C().f135789r;
            List listM148402d = enumEntryClassDescriptors != null ? enumEntryClassDescriptors.m148402d() : null;
            if (listM148402d == null) {
                listM148402d = C35381h0.m142535J();
            }
            result.addAll(listM148402d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: l */
        public void mo148391l(@NotNull C36206f name, @NotNull List<InterfaceC35955s0> functions) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<AbstractC36466d0> it = this.f135800i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo146279t().mo145591a(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            functions.addAll(m148409q().m148515c().m148486c().mo3999d(name, this.f135801j));
            m148388B(name, arrayList, functions);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: m */
        public void mo148392m(@NotNull C36206f name, @NotNull List<InterfaceC35920o0> descriptors) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<AbstractC36466d0> it = this.f135800i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo146279t().mo145593c(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            m148388B(name, arrayList, descriptors);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: n */
        public C36202b mo148393n(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            C36202b c36202bM147294d = this.f135801j.f135781j.m147294d(name);
            C35645f0.m144275o(c36202bM147294d, "classId.createNestedClassId(name)");
            return c36202bM147294d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: y */
        public boolean mo148397y(@NotNull InterfaceC35955s0 function) {
            C35645f0.m144276p(function, "function");
            return m148409q().m148515c().m148502s().mo4004a(this.f135801j, function);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @Nullable
        /* renamed from: t */
        public Set<C36206f> mo148394t() {
            List<AbstractC36466d0> listMo145452i = m148389C().f135787p.mo145452i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo145452i.iterator();
            while (it.hasNext()) {
                Set<C36206f> setMo145546f = ((AbstractC36466d0) it.next()).mo146279t().mo145546f();
                if (setMo145546f == null) {
                    return null;
                }
                C35396m0.m142729s0(linkedHashSet, setMo145546f);
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: u */
        public Set<C36206f> mo148395u() {
            List<AbstractC36466d0> listMo145452i = m148389C().f135787p.mo145452i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo145452i.iterator();
            while (it.hasNext()) {
                C35396m0.m142729s0(linkedHashSet, ((AbstractC36466d0) it.next()).mo146279t().mo145592b());
            }
            linkedHashSet.addAll(m148409q().m148515c().m148486c().mo4000e(this.f135801j));
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: v */
        public Set<C36206f> mo148396v() {
            List<AbstractC36466d0> listMo145452i = m148389C().f135787p.mo145452i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo145452i.iterator();
            while (it.hasNext()) {
                C35396m0.m142729s0(linkedHashSet, ((AbstractC36466d0) it.next()).mo146279t().mo145594d());
            }
            return linkedHashSet;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,424:1\n1549#2:425\n1620#2,3:426\n1603#2,9:429\n1855#2:438\n1856#2:440\n1612#2:441\n1549#2:442\n1620#2,3:443\n1#3:439\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n*L\n236#1:425\n236#1:426,3\n240#1:429,9\n240#1:438\n240#1:440\n240#1:441\n247#1:442\n247#1:443,3\n240#1:439\n*E\n"})
    public final class DeserializedClassTypeConstructor extends AbstractC36432b {

        /* renamed from: d */
        @NotNull
        public final InterfaceC36409h<List<InterfaceC35967y0>> f135803d;

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        /* renamed from: d */
        public boolean mo487d() {
            return true;
        }

        public DeserializedClassTypeConstructor() {
            super(DeserializedClassDescriptor.this.m148378V0().m148520h());
            this.f135803d = DeserializedClassDescriptor.this.m148378V0().m148520h().mo148555d(new InterfaceC39199a<List<? extends InterfaceC35967y0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassTypeConstructor$parameters$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final List<? extends InterfaceC35967y0> invoke() {
                    return TypeParameterUtilsKt.m145378d(deserializedClassDescriptor);
                }
            });
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
        @NotNull
        public List<InterfaceC35967y0> getParameters() {
            return this.f135803d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: k */
        public Collection<AbstractC36466d0> mo488k() {
            String strM147338b;
            C36203c c36203cM147292b;
            List<ProtoBuf.Type> listM140413o = C35275f.m140413o(DeserializedClassDescriptor.this.m148379W0(), DeserializedClassDescriptor.this.m148378V0().m148522j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM140413o, 10));
            Iterator<T> it = listM140413o.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.m148378V0().m148521i().m148344q((ProtoBuf.Type) it.next()));
            }
            List listM143197I4 = C35411r0.m143197I4(arrayList, DeserializedClassDescriptor.this.m148378V0().m148515c().m148486c().mo3998c(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.C35829b> arrayList2 = new ArrayList();
            Iterator it2 = listM143197I4.iterator();
            while (it2.hasNext()) {
                InterfaceC35860f interfaceC35860fMo486c = ((AbstractC36466d0) it2.next()).mo148013J0().mo486c();
                NotFoundClasses.C35829b c35829b = interfaceC35860fMo486c instanceof NotFoundClasses.C35829b ? (NotFoundClasses.C35829b) interfaceC35860fMo486c : null;
                if (c35829b != null) {
                    arrayList2.add(c35829b);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC36375m interfaceC36375mM148492i = DeserializedClassDescriptor.this.m148378V0().m148515c().m148492i();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
                for (NotFoundClasses.C35829b c35829b2 : arrayList2) {
                    C36202b c36202bM148118k = DescriptorUtilsKt.m148118k(c35829b2);
                    if (c36202bM148118k == null || (c36203cM147292b = c36202bM148118k.m147292b()) == null || (strM147338b = c36203cM147292b.m147303b()) == null) {
                        strM147338b = c35829b2.getName().m147338b();
                    }
                    arrayList3.add(strM147338b);
                }
                interfaceC36375mM148492i.mo132046b(deserializedClassDescriptor2, arrayList3);
            }
            return C35411r0.m143288a6(listM143197I4);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: o */
        public InterfaceC35963w0 mo489o() {
            return InterfaceC35963w0.a.f134545a;
        }

        @NotNull
        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            C35645f0.m144275o(string, "name.toString()");
            return string;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36432b
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor mo486c() {
            return DeserializedClassDescriptor.this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,424:1\n1194#2,2:425\n1222#2,4:427\n1620#2,3:431\n1620#2,3:434\n1603#2,9:437\n1855#2:446\n1856#2:448\n1612#2:449\n1#3:447\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n*L\n384#1:425,2\n384#1:427,4\n416#1:431,3\n417#1:434,3\n421#1:437,9\n421#1:446\n421#1:448\n421#1:449\n421#1:447\n*E\n"})
    public final class EnumEntryClassDescriptors {

        /* renamed from: a */
        @NotNull
        public final Map<C36206f, ProtoBuf.EnumEntry> f135805a;

        /* renamed from: b */
        @NotNull
        public final InterfaceC36408g<C36206f, InterfaceC35854d> f135806b;

        /* renamed from: c */
        @NotNull
        public final InterfaceC36409h<Set<C36206f>> f135807c;

        public EnumEntryClassDescriptors() {
            List<ProtoBuf.EnumEntry> enumEntryList = DeserializedClassDescriptor.this.m148379W0().getEnumEntryList();
            C35645f0.m144275o(enumEntryList, "classProto.enumEntryList");
            List<ProtoBuf.EnumEntry> list = enumEntryList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(C36380r.m148528b(DeserializedClassDescriptor.this.m148378V0().m148519g(), ((ProtoBuf.EnumEntry) obj).getName()), obj);
            }
            this.f135805a = linkedHashMap;
            InterfaceC36414m interfaceC36414mM148520h = DeserializedClassDescriptor.this.m148378V0().m148520h();
            final DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            this.f135806b = interfaceC36414mM148520h.mo148553b(new InterfaceC39210l<C36206f, InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @Nullable
                public final InterfaceC35854d invoke(@NotNull C36206f name) {
                    C35645f0.m144276p(name, "name");
                    final ProtoBuf.EnumEntry enumEntry = (ProtoBuf.EnumEntry) this.this$0.f135805a.get(name);
                    if (enumEntry == null) {
                        return null;
                    }
                    final DeserializedClassDescriptor deserializedClassDescriptor2 = deserializedClassDescriptor;
                    return C35895m.m145585H0(deserializedClassDescriptor2.m148378V0().m148520h(), deserializedClassDescriptor2, name, this.this$0.f135807c, new C36357b(deserializedClassDescriptor2.m148378V0().m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // q50.InterfaceC39199a
                        @NotNull
                        public final List<? extends InterfaceC35842c> invoke() {
                            return C35411r0.m143288a6(deserializedClassDescriptor2.m148378V0().m148515c().m148487d().mo146493c(deserializedClassDescriptor2.m148383a1(), enumEntry));
                        }
                    }), InterfaceC35957t0.f134543a);
                }
            });
            this.f135807c = DeserializedClassDescriptor.this.m148378V0().m148520h().mo148555d(new InterfaceC39199a<Set<? extends C36206f>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final Set<? extends C36206f> invoke() {
                    return this.this$0.m148403e();
                }
            });
        }

        @NotNull
        /* renamed from: d */
        public final Collection<InterfaceC35854d> m148402d() {
            Set<C36206f> setKeySet = this.f135805a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                InterfaceC35854d interfaceC35854dM148404f = m148404f((C36206f) it.next());
                if (interfaceC35854dM148404f != null) {
                    arrayList.add(interfaceC35854dM148404f);
                }
            }
            return arrayList;
        }

        /* renamed from: e */
        public final Set<C36206f> m148403e() {
            HashSet hashSet = new HashSet();
            Iterator<AbstractC36466d0> it = DeserializedClassDescriptor.this.mo477q().mo145452i().iterator();
            while (it.hasNext()) {
                for (InterfaceC35911k interfaceC35911k : InterfaceC36326h.a.m148293a(it.next().mo146279t(), null, null, 3, null)) {
                    if ((interfaceC35911k instanceof InterfaceC35955s0) || (interfaceC35911k instanceof InterfaceC35920o0)) {
                        hashSet.add(interfaceC35911k.getName());
                    }
                }
            }
            List<ProtoBuf.Function> functionList = DeserializedClassDescriptor.this.m148379W0().getFunctionList();
            C35645f0.m144275o(functionList, "classProto.functionList");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator<T> it2 = functionList.iterator();
            while (it2.hasNext()) {
                hashSet.add(C36380r.m148528b(deserializedClassDescriptor.m148378V0().m148519g(), ((ProtoBuf.Function) it2.next()).getName()));
            }
            List<ProtoBuf.Property> propertyList = DeserializedClassDescriptor.this.m148379W0().getPropertyList();
            C35645f0.m144275o(propertyList, "classProto.propertyList");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator<T> it3 = propertyList.iterator();
            while (it3.hasNext()) {
                hashSet.add(C36380r.m148528b(deserializedClassDescriptor2.m148378V0().m148519g(), ((ProtoBuf.Property) it3.next()).getName()));
            }
            return C35427w1.m143451C(hashSet, hashSet);
        }

        @Nullable
        /* renamed from: f */
        public final InterfaceC35854d m148404f(@NotNull C36206f name) {
            C35645f0.m144276p(name, "name");
            return this.f135806b.invoke(name);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(@NotNull C36372j outerContext, @NotNull ProtoBuf.Class classProto, @NotNull InterfaceC35272c nameResolver, @NotNull AbstractC35270a metadataVersion, @NotNull InterfaceC35957t0 sourceElement) {
        super(outerContext.m148520h(), C36380r.m148527a(nameResolver, classProto.getFqName()).m147298j());
        C35645f0.m144276p(outerContext, "outerContext");
        C35645f0.m144276p(classProto, "classProto");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        C35645f0.m144276p(sourceElement, "sourceElement");
        this.f135778g = classProto;
        this.f135779h = metadataVersion;
        this.f135780i = sourceElement;
        this.f135781j = C36380r.m148527a(nameResolver, classProto.getFqName());
        C36383u c36383u = C36383u.f135935a;
        this.f135782k = c36383u.m148540b(C35271b.f133223e.mo140383d(classProto.getFlags()));
        this.f135783l = C36384v.m148543a(c36383u, C35271b.f133222d.mo140383d(classProto.getFlags()));
        ClassKind classKindM148539a = c36383u.m148539a(C35271b.f133224f.mo140383d(classProto.getFlags()));
        this.f135784m = classKindM148539a;
        List<ProtoBuf.TypeParameter> typeParameterList = classProto.getTypeParameterList();
        C35645f0.m144275o(typeParameterList, "classProto.typeParameterList");
        ProtoBuf.TypeTable typeTable = classProto.getTypeTable();
        C35645f0.m144275o(typeTable, "classProto.typeTable");
        C35276g c35276g = new C35276g(typeTable);
        C35277h.a aVar = C35277h.f133252b;
        ProtoBuf.VersionRequirementTable versionRequirementTable = classProto.getVersionRequirementTable();
        C35645f0.m144275o(versionRequirementTable, "classProto.versionRequirementTable");
        C36372j c36372jM148514a = outerContext.m148514a(this, typeParameterList, nameResolver, c35276g, aVar.m140421a(versionRequirementTable), metadataVersion);
        this.f135785n = c36372jM148514a;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        this.f135786o = classKindM148539a == classKind ? new StaticScopeForKotlinEnum(c36372jM148514a.m148520h(), this) : MemberScope.C36317b.f135693b;
        this.f135787p = new DeserializedClassTypeConstructor();
        this.f135788q = ScopesHolderForClass.f134184e.m145374a(this, c36372jM148514a.m148520h(), c36372jM148514a.m148515c().m148496m().mo148861c(), new DeserializedClassDescriptor$memberScopeHolder$1(this));
        this.f135789r = classKindM148539a == classKind ? new EnumEntryClassDescriptors() : null;
        InterfaceC35911k interfaceC35911kM148517e = outerContext.m148517e();
        this.f135790s = interfaceC35911kM148517e;
        this.f135791t = c36372jM148514a.m148520h().mo148556e(new InterfaceC39199a<InterfaceC35851c>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$primaryConstructor$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final InterfaceC35851c invoke() {
                return this.this$0.m148374R0();
            }
        });
        this.f135792u = c36372jM148514a.m148520h().mo148555d(new InterfaceC39199a<Collection<? extends InterfaceC35851c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$constructors$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends InterfaceC35851c> invoke() {
                return this.this$0.m148373Q0();
            }
        });
        this.f135793v = c36372jM148514a.m148520h().mo148556e(new InterfaceC39199a<InterfaceC35854d>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$companionObjectDescriptor$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final InterfaceC35854d invoke() {
                return this.this$0.m148372P0();
            }
        });
        this.f135794w = c36372jM148514a.m148520h().mo148555d(new InterfaceC39199a<Collection<? extends InterfaceC35854d>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$sealedSubclasses$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Collection<? extends InterfaceC35854d> invoke() {
                return this.this$0.m148376T0();
            }
        });
        this.f135795x = c36372jM148514a.m148520h().mo148556e(new InterfaceC39199a<AbstractC35969z0<AbstractC36484j0>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$valueClassRepresentation$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final AbstractC35969z0<AbstractC36484j0> invoke() {
                return this.this$0.m148377U0();
            }
        });
        InterfaceC35272c interfaceC35272cM148519g = c36372jM148514a.m148519g();
        C35276g c35276gM148522j = c36372jM148514a.m148522j();
        DeserializedClassDescriptor deserializedClassDescriptor = interfaceC35911kM148517e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) interfaceC35911kM148517e : null;
        this.f135796y = new AbstractC36382t.a(classProto, interfaceC35272cM148519g, c35276gM148522j, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.f135796y : null);
        this.f135797z = !C35271b.f133221c.mo140383d(classProto.getFlags()).booleanValue() ? InterfaceC35844e.f134204w0.m145396b() : new C36366k(c36372jM148514a.m148520h(), new InterfaceC39199a<List<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$annotations$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35842c> invoke() {
                return C35411r0.m143288a6(this.this$0.m148378V0().m148515c().m148487d().mo146492b(this.this$0.m148383a1()));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: j0 */
    public boolean mo473j0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: B */
    public InterfaceC35851c mo458B() {
        return this.f135791t.invoke();
    }

    /* renamed from: P0 */
    public final InterfaceC35854d m148372P0() {
        if (!this.f135778g.hasCompanionObjectName()) {
            return null;
        }
        InterfaceC35860f interfaceC35860fMo146093h = m148380X0().mo146093h(C36380r.m148528b(this.f135785n.m148519g(), this.f135778g.getCompanionObjectName()), NoLookupLocation.FROM_DESERIALIZATION);
        if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fMo146093h;
        }
        return null;
    }

    /* renamed from: R0 */
    public final InterfaceC35851c m148374R0() {
        Object next;
        if (this.f135784m.isSingleton()) {
            C35882e c35882eM147997l = C36270c.m147997l(this, InterfaceC35957t0.f134543a);
            c35882eM147997l.m145628c1(mo145407u());
            return c35882eM147997l;
        }
        List<ProtoBuf.Constructor> constructorList = this.f135778g.getConstructorList();
        C35645f0.m144275o(constructorList, "classProto.constructorList");
        Iterator<T> it = constructorList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!C35271b.f133231m.mo140383d(((ProtoBuf.Constructor) next).getFlags()).booleanValue()) {
                break;
            }
        }
        ProtoBuf.Constructor constructor = (ProtoBuf.Constructor) next;
        if (constructor != null) {
            return this.f135785n.m148518f().m148320i(constructor, true);
        }
        return null;
    }

    /* renamed from: S0 */
    public final List<InterfaceC35851c> m148375S0() {
        List<ProtoBuf.Constructor> constructorList = this.f135778g.getConstructorList();
        C35645f0.m144275o(constructorList, "classProto.constructorList");
        ArrayList<ProtoBuf.Constructor> arrayList = new ArrayList();
        for (Object obj : constructorList) {
            Boolean boolMo140383d = C35271b.f133231m.mo140383d(((ProtoBuf.Constructor) obj).getFlags());
            C35645f0.m144275o(boolMo140383d, "IS_SECONDARY.get(it.flags)");
            if (boolMo140383d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        for (ProtoBuf.Constructor it : arrayList) {
            MemberDeserializer memberDeserializerM148518f = this.f135785n.m148518f();
            C35645f0.m144275o(it, "it");
            arrayList2.add(memberDeserializerM148518f.m148320i(it, false));
        }
        return arrayList2;
    }

    /* renamed from: T0 */
    public final Collection<InterfaceC35854d> m148376T0() {
        if (this.f135782k != Modality.SEALED) {
            return C35381h0.m142535J();
        }
        List<Integer> fqNames = this.f135778g.getSealedSubclassFqNameList();
        C35645f0.m144275o(fqNames, "fqNames");
        if (fqNames.isEmpty()) {
            return C36268a.f135630a.m147985a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer index : fqNames) {
            C36370h c36370hM148515c = this.f135785n.m148515c();
            InterfaceC35272c interfaceC35272cM148519g = this.f135785n.m148519g();
            C35645f0.m144275o(index, "index");
            InterfaceC35854d interfaceC35854dM148485b = c36370hM148515c.m148485b(C36380r.m148527a(interfaceC35272cM148519g, index.intValue()));
            if (interfaceC35854dM148485b != null) {
                arrayList.add(interfaceC35854dM148485b);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: V0 */
    public final C36372j m148378V0() {
        return this.f135785n;
    }

    @NotNull
    /* renamed from: W0 */
    public final ProtoBuf.Class m148379W0() {
        return this.f135778g;
    }

    /* renamed from: X0 */
    public final DeserializedClassMemberScope m148380X0() {
        return (DeserializedClassMemberScope) this.f135788q.m145372c(this.f135785n.m148515c().m148496m().mo148861c());
    }

    @NotNull
    /* renamed from: Y0 */
    public final AbstractC35270a m148381Y0() {
        return this.f135779h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public AbstractC36324f mo480s0() {
        return this.f135786o;
    }

    @NotNull
    /* renamed from: a1 */
    public final AbstractC36382t.a m148383a1() {
        return this.f135796y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        return this.f135790s;
    }

    /* renamed from: c1 */
    public final boolean m148385c1(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return m148380X0().m148410r().contains(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: f */
    public Collection<InterfaceC35851c> mo469f() {
        return this.f135792u.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        return this.f135797z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        return this.f135780i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    public AbstractC35954s getVisibility() {
        return this.f135783l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: h */
    public ClassKind mo470h() {
        return this.f135784m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: h0 */
    public AbstractC35969z0<AbstractC36484j0> mo471h0() {
        return this.f135795x.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    @NotNull
    /* renamed from: i */
    public Modality mo472i() {
        return this.f135782k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        Boolean boolMo140383d = C35271b.f133227i.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_EXTERNAL_CLASS.get(classProto.flags)");
        return boolMo140383d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    public boolean isInline() {
        Boolean boolMo140383d = C35271b.f133229k.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolMo140383d.booleanValue() && this.f135779h.m140377e(1, 4, 1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    /* renamed from: k */
    public boolean mo474k() {
        Boolean boolMo140383d = C35271b.f133225g.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_INNER.get(classProto.flags)");
        return boolMo140383d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: k0 */
    public List<InterfaceC35926r0> mo145419k0() {
        List<ProtoBuf.Type> listM140400b = C35275f.m140400b(this.f135778g, this.f135785n.m148522j());
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM140400b, 10));
        Iterator<T> it = listM140400b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C35879c0(mo145418W(), new C39468b(this, this.f135785n.m148521i().m148344q((ProtoBuf.Type) it.next()), null, null), InterfaceC35844e.f134204w0.m145396b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: m0 */
    public boolean mo475m0() {
        return C35271b.f133224f.mo140383d(this.f135778g.getFlags()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p0 */
    public MemberScope mo476p0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f135788q.m145372c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f
    @NotNull
    /* renamed from: q */
    public InterfaceC36526z0 mo477q() {
        return this.f135787p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @NotNull
    /* renamed from: r */
    public Collection<InterfaceC35854d> mo478r() {
        return this.f135794w.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    /* renamed from: r0 */
    public boolean mo479r0() {
        Boolean boolMo140383d = C35271b.f133228j.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_EXPECT_CLASS.get(classProto.flags)");
        return boolMo140383d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    @Nullable
    /* renamed from: t0 */
    public InterfaceC35854d mo481t0() {
        return this.f135793v.invoke();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(mo479r0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g
    @NotNull
    /* renamed from: v */
    public List<InterfaceC35967y0> mo482v() {
        return this.f135785n.m148521i().m148339j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: w */
    public boolean mo483w() {
        Boolean boolMo140383d = C35271b.f133230l.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_FUN_INTERFACE.get(classProto.flags)");
        return boolMo140383d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: x */
    public boolean mo484x() {
        Boolean boolMo140383d = C35271b.f133229k.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolMo140383d.booleanValue() && this.f135779h.m140375c(1, 4, 2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d
    /* renamed from: y */
    public boolean mo485y() {
        Boolean boolMo140383d = C35271b.f133226h.mo140383d(this.f135778g.getFlags());
        C35645f0.m144275o(boolMo140383d, "IS_DATA.get(classProto.flags)");
        return boolMo140383d.booleanValue();
    }

    /* renamed from: Q0 */
    public final Collection<InterfaceC35851c> m148373Q0() {
        return C35411r0.m143197I4(C35411r0.m143197I4(m148375S0(), C35381h0.m142543R(mo458B())), this.f135785n.m148515c().m148486c().mo3997b(this));
    }

    /* renamed from: U0 */
    public final AbstractC35969z0<AbstractC36484j0> m148377U0() {
        if (!isInline() && !mo484x()) {
            return null;
        }
        AbstractC35969z0<AbstractC36484j0> abstractC35969z0M148546a = C36387y.m148546a(this.f135778g, this.f135785n.m148519g(), this.f135785n.m148522j(), new DeserializedClassDescriptor$computeValueClassRepresentation$1(this.f135785n.m148521i()), new DeserializedClassDescriptor$computeValueClassRepresentation$2(this));
        if (abstractC35969z0M148546a != null) {
            return abstractC35969z0M148546a;
        }
        if (this.f135779h.m140375c(1, 5, 1)) {
            return null;
        }
        InterfaceC35851c interfaceC35851cMo458B = mo458B();
        if (interfaceC35851cMo458B != null) {
            List<InterfaceC35850b1> listMo145382g = interfaceC35851cMo458B.mo145382g();
            C35645f0.m144275o(listMo145382g, "constructor.valueParameters");
            C36206f name = ((InterfaceC35850b1) C35411r0.m143185G2(listMo145382g)).getName();
            C35645f0.m144275o(name, "constructor.valueParameters.first().name");
            AbstractC36484j0 abstractC36484j0M148384b1 = m148384b1(name);
            if (abstractC36484j0M148384b1 != null) {
                return new C35964x(name, abstractC36484j0M148384b1);
            }
            throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
        }
        throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
    }

    /* renamed from: b1 */
    public final AbstractC36484j0 m148384b1(C36206f c36206f) {
        Iterator<T> it = m148380X0().mo145593c(c36206f, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        AbstractC36466d0 type = null;
        boolean z11 = false;
        Object obj = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((InterfaceC35920o0) next).mo145383g0() == null) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj = next;
                }
            } else if (!z11) {
                break;
            }
        }
        obj = null;
        InterfaceC35920o0 interfaceC35920o0 = (InterfaceC35920o0) obj;
        if (interfaceC35920o0 != null) {
            type = interfaceC35920o0.getType();
        }
        return (AbstractC36484j0) type;
    }
}
