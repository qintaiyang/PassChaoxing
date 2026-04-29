package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import x60.C41314a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeIntersectionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n3190#2,10:60\n*S KotlinDebug\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope\n*L\n36#1:60,10\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeIntersectionScope extends AbstractC36319a {

    /* renamed from: d */
    @NotNull
    public static final C36318a f135703d = new C36318a(null);

    /* renamed from: b */
    @NotNull
    public final String f135704b;

    /* renamed from: c */
    @NotNull
    public final MemberScope f135705c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeIntersectionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1549#2:60\n1620#2,3:61\n*S KotlinDebug\n*F\n+ 1 TypeIntersectionScope.kt\norg/jetbrains/kotlin/resolve/scopes/TypeIntersectionScope$Companion\n*L\n50#1:60\n50#1:61,3\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$a */
    public static final class C36318a {
        public /* synthetic */ C36318a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C36318a() {
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final MemberScope m148259a(@NotNull String message, @NotNull Collection<? extends AbstractC36466d0> types) {
            C35645f0.m144276p(message, "message");
            C35645f0.m144276p(types, "types");
            Collection<? extends AbstractC36466d0> collection = types;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC36466d0) it.next()).mo146279t());
            }
            C36555e<MemberScope> c36555eM167161b = C41314a.m167161b(arrayList);
            MemberScope memberScopeM148263b = C36320b.f135706d.m148263b(message, c36555eM167161b);
            return c36555eM167161b.size() <= 1 ? memberScopeM148263b : new TypeIntersectionScope(message, memberScopeM148263b, null);
        }
    }

    public /* synthetic */ TypeIntersectionScope(String str, MemberScope memberScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScope);
    }

    public TypeIntersectionScope(String str, MemberScope memberScope) {
        this.f135704b = str;
        this.f135705c = memberScope;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: k */
    public static final MemberScope m148258k(@NotNull String str, @NotNull Collection<? extends AbstractC36466d0> collection) {
        return f135703d.m148259a(str, collection);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36319a, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return OverridingUtilsKt.m147983a(super.mo145591a(name, location), new InterfaceC39210l<InterfaceC35955s0, InterfaceC35834a>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$getContributedFunctions$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35834a invoke(@NotNull InterfaceC35955s0 selectMostSpecificInEachOverridableGroup) {
                C35645f0.m144276p(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36319a, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        return OverridingUtilsKt.m147983a(super.mo145593c(name, location), new InterfaceC39210l<InterfaceC35920o0, InterfaceC35834a>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$getContributedVariables$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35834a invoke(@NotNull InterfaceC35920o0 selectMostSpecificInEachOverridableGroup) {
                C35645f0.m144276p(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36319a, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        Collection<InterfaceC35911k> collectionMo145547g = super.mo145547g(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionMo145547g) {
            if (((InterfaceC35911k) obj) instanceof InterfaceC35834a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        C35645f0.m144274n(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return C35411r0.m143197I4(OverridingUtilsKt.m147983a(list, new InterfaceC39210l<InterfaceC35834a, InterfaceC35834a>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$getContributedDescriptors$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC35834a invoke(@NotNull InterfaceC35834a selectMostSpecificInEachOverridableGroup) {
                C35645f0.m144276p(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            }
        }), list2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36319a
    @NotNull
    /* renamed from: j */
    public MemberScope mo148244j() {
        return this.f135705c;
    }
}
