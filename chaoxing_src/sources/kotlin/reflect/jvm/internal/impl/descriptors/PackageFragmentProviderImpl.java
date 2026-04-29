package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35700o;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPackageFragmentProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackageFragmentProviderImpl.kt\norg/jetbrains/kotlin/descriptors/PackageFragmentProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n857#2,2:43\n2624#2,3:45\n766#2:48\n857#2,2:49\n*S KotlinDebug\n*F\n+ 1 PackageFragmentProviderImpl.kt\norg/jetbrains/kotlin/descriptors/PackageFragmentProviderImpl\n*L\n26#1:43,2\n30#1:45,3\n34#1:48\n34#1:49,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PackageFragmentProviderImpl implements InterfaceC35910j0 {

    /* renamed from: a */
    @NotNull
    public final Collection<InterfaceC35864g0> f134183a;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageFragmentProviderImpl(@NotNull Collection<? extends InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(packageFragments, "packageFragments");
        this.f134183a = packageFragments;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @InterfaceC35700o(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    /* renamed from: a */
    public List<InterfaceC35864g0> mo145366a(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        Collection<InterfaceC35864g0> collection = this.f134183a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (C35645f0.m144267g(((InterfaceC35864g0) obj).mo145436d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: b */
    public void mo145367b(@NotNull C36203c fqName, @NotNull Collection<InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(packageFragments, "packageFragments");
        for (Object obj : this.f134183a) {
            if (C35645f0.m144267g(((InterfaceC35864g0) obj).mo145436d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: c */
    public boolean mo145368c(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        Collection<InterfaceC35864g0> collection = this.f134183a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (C35645f0.m144267g(((InterfaceC35864g0) it.next()).mo145436d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @NotNull
    /* renamed from: n */
    public Collection<C36203c> mo145369n(@NotNull final C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149360P0(SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(this.f134183a), new InterfaceC39210l<InterfaceC35864g0, C36203c>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$getSubPackagesOf$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final C36203c invoke(@NotNull InterfaceC35864g0 it) {
                C35645f0.m144276p(it, "it");
                return it.mo145436d();
            }
        }), new InterfaceC39210l<C36203c, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$getSubPackagesOf$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull C36203c it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(!it.m147305d() && C35645f0.m144267g(it.m147306e(), fqName));
            }

            {
                super(1);
            }
        }));
    }
}
