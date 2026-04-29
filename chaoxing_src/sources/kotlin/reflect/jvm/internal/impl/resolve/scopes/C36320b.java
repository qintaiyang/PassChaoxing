package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import x60.C41314a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n92#2,14:92\n47#2,11:106\n47#2,11:117\n47#2,11:128\n10664#3,5:139\n10664#3,5:144\n13579#3,2:149\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n*L\n35#1:92,14\n38#1:106,11\n41#1:117,11\n44#1:128,11\n46#1:139,5\n47#1:144,5\n51#1:149,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36320b implements MemberScope {

    /* renamed from: d */
    @NotNull
    public static final a f135706d = new a(null);

    /* renamed from: b */
    @NotNull
    public final String f135707b;

    /* renamed from: c */
    @NotNull
    public final MemberScope[] f135708c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,91:1\n37#2,2:92\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n*L\n87#1:92,2\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final MemberScope m148262a(@NotNull String debugName, @NotNull Iterable<? extends MemberScope> scopes) {
            C35645f0.m144276p(debugName, "debugName");
            C35645f0.m144276p(scopes, "scopes");
            C36555e c36555e = new C36555e();
            for (MemberScope memberScope : scopes) {
                if (memberScope != MemberScope.C36317b.f135693b) {
                    if (memberScope instanceof C36320b) {
                        C35396m0.m142731u0(c36555e, ((C36320b) memberScope).f135708c);
                    } else {
                        c36555e.add(memberScope);
                    }
                }
            }
            return m148263b(debugName, c36555e);
        }

        @NotNull
        /* renamed from: b */
        public final MemberScope m148263b(@NotNull String debugName, @NotNull List<? extends MemberScope> scopes) {
            C35645f0.m144276p(debugName, "debugName");
            C35645f0.m144276p(scopes, "scopes");
            int size = scopes.size();
            return size != 0 ? size != 1 ? new C36320b(debugName, (MemberScope[]) scopes.toArray(new MemberScope[0]), null) : scopes.get(0) : MemberScope.C36317b.f135693b;
        }
    }

    public /* synthetic */ C36320b(String str, MemberScope[] memberScopeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScopeArr);
    }

    public C36320b(String str, MemberScope[] memberScopeArr) {
        this.f135707b = str;
        this.f135708c = memberScopeArr;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        MemberScope[] memberScopeArr = this.f135708c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C35381h0.m142535J();
        }
        if (length == 1) {
            return memberScopeArr[0].mo145591a(name, location);
        }
        Collection<InterfaceC35955s0> collectionM167160a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM167160a = C41314a.m167160a(collectionM167160a, memberScope.mo145591a(name, location));
        }
        return collectionM167160a == null ? C35424v1.m143436k() : collectionM167160a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        MemberScope[] memberScopeArr = this.f135708c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C35396m0.m142729s0(linkedHashSet, memberScope.mo145592b());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        MemberScope[] memberScopeArr = this.f135708c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C35381h0.m142535J();
        }
        if (length == 1) {
            return memberScopeArr[0].mo145593c(name, location);
        }
        Collection<InterfaceC35920o0> collectionM167160a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM167160a = C41314a.m167160a(collectionM167160a, memberScope.mo145593c(name, location));
        }
        return collectionM167160a == null ? C35424v1.m143436k() : collectionM167160a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        MemberScope[] memberScopeArr = this.f135708c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C35396m0.m142729s0(linkedHashSet, memberScope.mo145594d());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        for (MemberScope memberScope : this.f135708c) {
            memberScope.mo146092e(name, location);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @Nullable
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return C36325g.m148292a(C35340a0.m141063K5(this.f135708c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        MemberScope[] memberScopeArr = this.f135708c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C35381h0.m142535J();
        }
        if (length == 1) {
            return memberScopeArr[0].mo145547g(kindFilter, nameFilter);
        }
        Collection<InterfaceC35911k> collectionM167160a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM167160a = C41314a.m167160a(collectionM167160a, memberScope.mo145547g(kindFilter, nameFilter));
        }
        return collectionM167160a == null ? C35424v1.m143436k() : collectionM167160a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        InterfaceC35860f interfaceC35860f = null;
        for (MemberScope memberScope : this.f135708c) {
            InterfaceC35860f interfaceC35860fMo146093h = memberScope.mo146093h(name, location);
            if (interfaceC35860fMo146093h != null) {
                if (!(interfaceC35860fMo146093h instanceof InterfaceC35863g) || !((InterfaceC35863g) interfaceC35860fMo146093h).mo479r0()) {
                    return interfaceC35860fMo146093h;
                }
                if (interfaceC35860f == null) {
                    interfaceC35860f = interfaceC35860fMo146093h;
                }
            }
        }
        return interfaceC35860f;
    }

    @NotNull
    public String toString() {
        return this.f135707b;
    }
}
