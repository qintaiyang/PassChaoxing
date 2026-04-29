package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import e60.C32734a;
import f60.InterfaceC32981b;
import h60.InterfaceC33582u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.C35340a0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36325g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import x60.C41314a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,109:1\n92#2,14:110\n60#2,5:124\n60#2,5:129\n60#2,5:134\n10664#3,5:139\n10664#3,5:144\n*S KotlinDebug\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n*L\n58#1:110,14\n63#1:124,5\n68#1:129,5\n74#1:134,5\n76#1:139,5\n80#1:144,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JvmPackageScope implements MemberScope {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134706f = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* renamed from: b */
    @NotNull
    public final C36010d f134707b;

    /* renamed from: c */
    @NotNull
    public final LazyJavaPackageFragment f134708c;

    /* renamed from: d */
    @NotNull
    public final LazyJavaPackageScope f134709d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36409h f134710e;

    public JvmPackageScope(@NotNull C36010d c11, @NotNull InterfaceC33582u jPackage, @NotNull LazyJavaPackageFragment packageFragment) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(jPackage, "jPackage");
        C35645f0.m144276p(packageFragment, "packageFragment");
        this.f134707b = c11;
        this.f134708c = packageFragment;
        this.f134709d = new LazyJavaPackageScope(c11, jPackage, packageFragment);
        this.f134710e = c11.m146080e().mo148555d(new InterfaceC39199a<MemberScope[]>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JvmPackageScope$kotlinScopes$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope[] invoke() {
                Collection<InterfaceC36116p> collectionValues = this.this$0.f134708c.m146187J0().values();
                JvmPackageScope jvmPackageScope = this.this$0;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    MemberScope memberScopeM146513b = jvmPackageScope.f134707b.m146076a().m146048b().m146513b(jvmPackageScope.f134708c, (InterfaceC36116p) it.next());
                    if (memberScopeM146513b != null) {
                        arrayList.add(memberScopeM146513b);
                    }
                }
                return (MemberScope[]) C41314a.m167161b(arrayList).toArray(new MemberScope[0]);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f134709d;
        MemberScope[] memberScopeArrM146095l = m146095l();
        Collection<? extends InterfaceC35955s0> collectionMo145591a = lazyJavaPackageScope.mo145591a(name, location);
        int length = memberScopeArrM146095l.length;
        int i11 = 0;
        Collection collection = collectionMo145591a;
        while (i11 < length) {
            Collection collectionM167160a = C41314a.m167160a(collection, memberScopeArrM146095l[i11].mo145591a(name, location));
            i11++;
            collection = collectionM167160a;
        }
        return collection == null ? C35424v1.m143436k() : collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f134709d;
        MemberScope[] memberScopeArrM146095l = m146095l();
        Collection<? extends InterfaceC35920o0> collectionMo145593c = lazyJavaPackageScope.mo145593c(name, location);
        int length = memberScopeArrM146095l.length;
        int i11 = 0;
        Collection collection = collectionMo145593c;
        while (i11 < length) {
            Collection collectionM167160a = C41314a.m167160a(collection, memberScopeArrM146095l[i11].mo145593c(name, location));
            i11++;
            collection = collectionM167160a;
        }
        return collection == null ? C35424v1.m143436k() : collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        C32734a.m133120b(this.f134707b.m146076a().m146058l(), location, this.f134708c, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f134709d;
        MemberScope[] memberScopeArrM146095l = m146095l();
        Collection<InterfaceC35911k> collectionMo145547g = lazyJavaPackageScope.mo145547g(kindFilter, nameFilter);
        for (MemberScope memberScope : memberScopeArrM146095l) {
            collectionMo145547g = C41314a.m167160a(collectionMo145547g, memberScope.mo145547g(kindFilter, nameFilter));
        }
        return collectionMo145547g == null ? C35424v1.m143436k() : collectionMo145547g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        mo146092e(name, location);
        InterfaceC35854d interfaceC35854dM146194R = this.f134709d.mo146093h(name, location);
        if (interfaceC35854dM146194R != null) {
            return interfaceC35854dM146194R;
        }
        InterfaceC35860f interfaceC35860f = null;
        for (MemberScope memberScope : m146095l()) {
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
    /* renamed from: k */
    public final LazyJavaPackageScope m146094k() {
        return this.f134709d;
    }

    /* renamed from: l */
    public final MemberScope[] m146095l() {
        return (MemberScope[]) C36413l.m148597a(this.f134710e, this, f134706f[0]);
    }

    @NotNull
    public String toString() {
        return "scope for " + this.f134708c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        MemberScope[] memberScopeArrM146095l = m146095l();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM146095l) {
            C35396m0.m142729s0(linkedHashSet, memberScope.mo145592b());
        }
        linkedHashSet.addAll(this.f134709d.mo145592b());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        MemberScope[] memberScopeArrM146095l = m146095l();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM146095l) {
            C35396m0.m142729s0(linkedHashSet, memberScope.mo145594d());
        }
        linkedHashSet.addAll(this.f134709d.mo145594d());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @Nullable
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        Set<C36206f> setM148292a = C36325g.m148292a(C35340a0.m141063K5(m146095l()));
        if (setM148292a != null) {
            setM148292a.addAll(this.f134709d.mo145546f());
            return setM148292a;
        }
        return null;
    }
}
