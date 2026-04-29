package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import h60.InterfaceC33582u;
import java.util.Collection;
import java.util.List;
import kotlin.C35489i0;
import kotlin.InterfaceC35700o;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0;
import kotlin.reflect.jvm.internal.impl.load.java.C36003i;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36029g;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36402a;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaPackageFragmentProvider implements InterfaceC35910j0 {

    /* renamed from: a */
    @NotNull
    public final C36010d f134661a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36402a<C36203c, LazyJavaPackageFragment> f134662b;

    public LazyJavaPackageFragmentProvider(@NotNull C36007a components) {
        C35645f0.m144276p(components, "components");
        C36010d c36010d = new C36010d(components, InterfaceC36029g.a.f134802a, C35489i0.m143686e(null));
        this.f134661a = c36010d;
        this.f134662b = c36010d.m146080e().mo148558g();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @InterfaceC35700o(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    /* renamed from: a */
    public List<LazyJavaPackageFragment> mo145366a(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return C35381h0.m142543R(m146040e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: b */
    public void mo145367b(@NotNull C36203c fqName, @NotNull Collection<InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(packageFragments, "packageFragments");
        C36551a.m149112a(packageFragments, m146040e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: c */
    public boolean mo145368c(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return C36003i.m146020a(this.f134661a.m146076a().m146050d(), fqName, false, 2, null) == null;
    }

    /* renamed from: e */
    public final LazyJavaPackageFragment m146040e(C36203c c36203c) {
        final InterfaceC33582u interfaceC33582uM146020a = C36003i.m146020a(this.f134661a.m146076a().m146050d(), c36203c, false, 2, null);
        if (interfaceC33582uM146020a == null) {
            return null;
        }
        return this.f134662b.mo148570a(c36203c, new InterfaceC39199a<LazyJavaPackageFragment>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider$getPackageFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final LazyJavaPackageFragment invoke() {
                return new LazyJavaPackageFragment(this.this$0.f134661a, interfaceC33582uM146020a);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<C36203c> mo145369n(@NotNull C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentM146040e = m146040e(fqName);
        List<C36203c> listM146189L0 = lazyJavaPackageFragmentM146040e != null ? lazyJavaPackageFragmentM146040e.m146189L0() : null;
        return listM146189L0 == null ? C35381h0.m142535J() : listM146189L0;
    }

    @NotNull
    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f134661a.m146076a().m146059m();
    }
}
