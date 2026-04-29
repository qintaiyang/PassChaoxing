package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.C35869i0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36320b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LazyPackageViewDescriptorImpl extends AbstractC35890i implements InterfaceC35912k0 {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134236h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* renamed from: c */
    @NotNull
    public final ModuleDescriptorImpl f134237c;

    /* renamed from: d */
    @NotNull
    public final C36203c f134238d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36409h f134239e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC36409h f134240f;

    /* renamed from: g */
    @NotNull
    public final MemberScope f134241g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(@NotNull ModuleDescriptorImpl module, @NotNull C36203c fqName, @NotNull InterfaceC36414m storageManager) {
        super(InterfaceC35844e.f134204w0.m145396b(), fqName.m147309h());
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(storageManager, "storageManager");
        this.f134237c = module;
        this.f134238d = fqName;
        this.f134239e = storageManager.mo148555d(new InterfaceC39199a<List<? extends InterfaceC35864g0>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$fragments$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends InterfaceC35864g0> invoke() {
                return C35869i0.m145442c(this.this$0.mo145454D0().m145470M0(), this.this$0.mo145458d());
            }
        });
        this.f134240f = storageManager.mo148555d(new InterfaceC39199a<Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$empty$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C35869i0.m145441b(this.this$0.mo145454D0().m145470M0(), this.this$0.mo145458d()));
            }
        });
        this.f134241g = new LazyScopeAdapter(storageManager, new InterfaceC39199a<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$memberScope$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final MemberScope invoke() {
                if (this.this$0.isEmpty()) {
                    return MemberScope.C36317b.f135693b;
                }
                List<InterfaceC35864g0> listMo145457N = this.this$0.mo145457N();
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo145457N, 10));
                Iterator<T> it = listMo145457N.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC35864g0) it.next()).mo145299t());
                }
                List listM143202J4 = C35411r0.m143202J4(arrayList, new C35883e0(this.this$0.mo145454D0(), this.this$0.mo145458d()));
                return C36320b.f135706d.m148262a("package view scope for " + this.this$0.mo145458d() + " in " + this.this$0.mo145454D0().getName(), listM143202J4);
            }
        });
    }

    /* renamed from: F0 */
    public final boolean m145455F0() {
        return ((Boolean) C36413l.m148597a(this.f134240f, this, f134236h[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0
    @NotNull
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl mo145454D0() {
        return this.f134237c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0
    @NotNull
    /* renamed from: N */
    public List<InterfaceC35864g0> mo145457N() {
        return (List) C36413l.m148597a(this.f134239e, this, f134236h[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> visitor, D d11) {
        C35645f0.m144276p(visitor, "visitor");
        return visitor.mo145572b(this, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0
    @NotNull
    /* renamed from: d */
    public C36203c mo145458d() {
        return this.f134238d;
    }

    public boolean equals(@Nullable Object obj) {
        InterfaceC35912k0 interfaceC35912k0 = obj instanceof InterfaceC35912k0 ? (InterfaceC35912k0) obj : null;
        return interfaceC35912k0 != null && C35645f0.m144267g(mo145458d(), interfaceC35912k0.mo145458d()) && C35645f0.m144267g(mo145454D0(), interfaceC35912k0.mo145454D0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0
    @NotNull
    /* renamed from: t */
    public MemberScope mo145460t() {
        return this.f134241g;
    }

    public int hashCode() {
        return (mo145454D0().hashCode() * 31) + mo145458d().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0
    public boolean isEmpty() {
        return m145455F0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @Nullable
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public InterfaceC35912k0 mo468b() {
        if (mo145458d().m147305d()) {
            return null;
        }
        ModuleDescriptorImpl moduleDescriptorImplMo145454D0 = mo145454D0();
        C36203c c36203cM147306e = mo145458d().m147306e();
        C35645f0.m144275o(c36203cM147306e, "fqName.parent()");
        return moduleDescriptorImplMo145454D0.mo145422O(c36203cM147306e);
    }
}
