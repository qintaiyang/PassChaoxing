package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35700o;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35869i0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCompositePackageFragmentProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositePackageFragmentProvider.kt\norg/jetbrains/kotlin/descriptors/impl/CompositePackageFragmentProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1726#2,3:64\n*S KotlinDebug\n*F\n+ 1 CompositePackageFragmentProvider.kt\norg/jetbrains/kotlin/descriptors/impl/CompositePackageFragmentProvider\n*L\n51#1:64,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35888h implements InterfaceC35910j0 {

    /* renamed from: a */
    @NotNull
    public final List<InterfaceC35867h0> f134315a;

    /* renamed from: b */
    @NotNull
    public final String f134316b;

    /* JADX WARN: Multi-variable type inference failed */
    public C35888h(@NotNull List<? extends InterfaceC35867h0> providers, @NotNull String debugName) {
        C35645f0.m144276p(providers, "providers");
        C35645f0.m144276p(debugName, "debugName");
        this.f134315a = providers;
        this.f134316b = debugName;
        providers.size();
        C35411r0.m143313f6(providers).size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @InterfaceC35700o(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    /* renamed from: a */
    public List<InterfaceC35864g0> mo145366a(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC35867h0> it = this.f134315a.iterator();
        while (it.hasNext()) {
            C35869i0.m145440a(it.next(), fqName, arrayList);
        }
        return C35411r0.m143288a6(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: b */
    public void mo145367b(@NotNull C36203c fqName, @NotNull Collection<InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(packageFragments, "packageFragments");
        Iterator<InterfaceC35867h0> it = this.f134315a.iterator();
        while (it.hasNext()) {
            C35869i0.m145440a(it.next(), fqName, packageFragments);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: c */
    public boolean mo145368c(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        List<InterfaceC35867h0> list = this.f134315a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!C35869i0.m145441b((InterfaceC35867h0) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @NotNull
    /* renamed from: n */
    public Collection<C36203c> mo145369n(@NotNull C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC35867h0> it = this.f134315a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().mo145369n(fqName, nameFilter));
        }
        return hashSet;
    }

    @NotNull
    public String toString() {
        return this.f134316b;
    }
}
