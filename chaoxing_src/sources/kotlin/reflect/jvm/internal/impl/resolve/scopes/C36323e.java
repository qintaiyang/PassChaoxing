package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInnerClassesScopeWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n800#2,11:56\n*S KotlinDebug\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n*L\n35#1:56,11\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36323e extends AbstractC36324f {

    /* renamed from: b */
    @NotNull
    public final MemberScope f135740b;

    public C36323e(@NotNull MemberScope workerScope) {
        C35645f0.m144276p(workerScope, "workerScope");
        this.f135740b = workerScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        return this.f135740b.mo145592b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        return this.f135740b.mo145594d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    /* renamed from: e */
    public void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        this.f135740b.mo146092e(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @Nullable
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return this.f135740b.mo145546f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @Nullable
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        InterfaceC35860f interfaceC35860fMo146093h = this.f135740b.mo146093h(name, location);
        if (interfaceC35860fMo146093h != null) {
            InterfaceC35854d interfaceC35854d = interfaceC35860fMo146093h instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h : null;
            if (interfaceC35854d != null) {
                return interfaceC35854d;
            }
            if (interfaceC35860fMo146093h instanceof InterfaceC35965x0) {
                return (InterfaceC35965x0) interfaceC35860fMo146093h;
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC35860f> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        C36322d c36322dM148278n = kindFilter.m148278n(C36322d.f135712c.m148281c());
        if (c36322dM148278n == null) {
            return C35381h0.m142535J();
        }
        Collection<InterfaceC35911k> collectionMo145547g = this.f135740b.mo145547g(c36322dM148278n, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo145547g) {
            if (obj instanceof InterfaceC35863g) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public String toString() {
        return "Classes from " + this.f135740b;
    }
}
