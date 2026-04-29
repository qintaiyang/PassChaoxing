package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35381h0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nGivenFunctionsMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,91:1\n109#2,5:92\n109#2,5:97\n1360#3:102\n1446#3,5:103\n800#3,11:108\n1477#3:119\n1502#3,3:120\n1505#3,3:130\n1477#3:133\n1502#3,3:134\n1505#3,3:144\n766#3:147\n857#3,2:148\n361#4,7:123\n361#4,7:137\n*S KotlinDebug\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n*L\n51#1:92,5\n55#1:97,5\n61#1:102\n61#1:103,5\n62#1:108,11\n63#1:119\n63#1:120,3\n63#1:130,3\n64#1:133\n64#1:134,3\n64#1:144,3\n68#1:147\n68#1:148,2\n63#1:123,7\n64#1:137,7\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class GivenFunctionsMemberScope extends AbstractC36324f {

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f135684d = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* renamed from: b */
    @NotNull
    public final InterfaceC35854d f135685b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36409h f135686c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class C36315a extends AbstractC36308g {

        /* renamed from: a */
        public final /* synthetic */ ArrayList<InterfaceC35911k> f135687a;

        /* renamed from: b */
        public final /* synthetic */ GivenFunctionsMemberScope f135688b;

        public C36315a(ArrayList<InterfaceC35911k> arrayList, GivenFunctionsMemberScope givenFunctionsMemberScope) {
            this.f135687a = arrayList;
            this.f135688b = givenFunctionsMemberScope;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
        /* renamed from: a */
        public void mo145604a(@NotNull CallableMemberDescriptor fakeOverride) {
            C35645f0.m144276p(fakeOverride, "fakeOverride");
            OverridingUtil.m147939K(fakeOverride, null);
            this.f135687a.add(fakeOverride);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g
        /* renamed from: e */
        public void mo145605e(@NotNull CallableMemberDescriptor fromSuper, @NotNull CallableMemberDescriptor fromCurrent) {
            C35645f0.m144276p(fromSuper, "fromSuper");
            C35645f0.m144276p(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f135688b.m148243m() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    @NotNull
    /* renamed from: j */
    public abstract List<InterfaceC35962w> mo492j();

    public GivenFunctionsMemberScope(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35854d containingClass) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(containingClass, "containingClass");
        this.f135685b = containingClass;
        this.f135686c = storageManager.mo148555d(new InterfaceC39199a<List<? extends InterfaceC35911k>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$allDescriptors$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35911k> invoke() {
                List<InterfaceC35962w> listMo492j = this.this$0.mo492j();
                return C35411r0.m143197I4(listMo492j, this.this$0.m148241k(listMo492j));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        List<InterfaceC35911k> listM148242l = m148242l();
        C36555e c36555e = new C36555e();
        for (Object obj : listM148242l) {
            if ((obj instanceof InterfaceC35955s0) && C35645f0.m144267g(((InterfaceC35955s0) obj).getName(), name)) {
                c36555e.add(obj);
            }
        }
        return c36555e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        List<InterfaceC35911k> listM148242l = m148242l();
        C36555e c36555e = new C36555e();
        for (Object obj : listM148242l) {
            if ((obj instanceof InterfaceC35920o0) && C35645f0.m144267g(((InterfaceC35920o0) obj).getName(), name)) {
                c36555e.add(obj);
            }
        }
        return c36555e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return !kindFilter.m148275a(C36322d.f135725p.m148277m()) ? C35381h0.m142535J() : m148242l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final List<InterfaceC35911k> m148241k(List<? extends InterfaceC35962w> list) {
        Collection<? extends CallableMemberDescriptor> collectionM142535J;
        ArrayList arrayList = new ArrayList(3);
        Collection<AbstractC36466d0> collectionMo145452i = this.f135685b.mo477q().mo145452i();
        C35645f0.m144275o(collectionMo145452i, "containingClass.typeConstructor.supertypes");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionMo145452i.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList2, InterfaceC36326h.a.m148293a(((AbstractC36466d0) it.next()).mo146279t(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            C36206f name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C36206f c36206f = (C36206f) entry.getKey();
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof InterfaceC35962w);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.f135613f;
                List list4 = list3;
                if (zBooleanValue) {
                    collectionM142535J = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (C35645f0.m144267g(((InterfaceC35962w) obj4).getName(), c36206f)) {
                            collectionM142535J.add(obj4);
                        }
                    }
                } else {
                    collectionM142535J = C35381h0.m142535J();
                }
                overridingUtil.m147969v(c36206f, list4, collectionM142535J, this.f135685b, new C36315a(arrayList, this));
            }
        }
        return C36551a.m149114c(arrayList);
    }

    /* renamed from: l */
    public final List<InterfaceC35911k> m148242l() {
        return (List) C36413l.m148597a(this.f135686c, this, f135684d[0]);
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC35854d m148243m() {
        return this.f135685b;
    }
}
