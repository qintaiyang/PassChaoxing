package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.InterfaceC35700o;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements InterfaceC35910j0 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36414m f135741a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36378p f135742b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35855d0 f135743c;

    /* renamed from: d */
    public C36370h f135744d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36408g<C36203c, InterfaceC35864g0> f135745e;

    @Nullable
    /* renamed from: d */
    public abstract AbstractC36374l mo145335d(@NotNull C36203c c36203c);

    public AbstractDeserializedPackageFragmentProvider(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36378p finder, @NotNull InterfaceC35855d0 moduleDescriptor) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(finder, "finder");
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        this.f135741a = storageManager;
        this.f135742b = finder;
        this.f135743c = moduleDescriptor;
        this.f135745e = storageManager.mo148553b(new InterfaceC39210l<C36203c, InterfaceC35864g0>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider$fragments$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35864g0 invoke(@NotNull C36203c fqName) {
                C35645f0.m144276p(fqName, "fqName");
                AbstractC36374l abstractC36374lMo145335d = this.this$0.mo145335d(fqName);
                if (abstractC36374lMo145335d == null) {
                    return null;
                }
                abstractC36374lMo145335d.mo148310H0(this.this$0.m148295e());
                return abstractC36374lMo145335d;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @InterfaceC35700o(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    /* renamed from: a */
    public List<InterfaceC35864g0> mo145366a(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return C35381h0.m142543R(this.f135745e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: b */
    public void mo145367b(@NotNull C36203c fqName, @NotNull Collection<InterfaceC35864g0> packageFragments) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(packageFragments, "packageFragments");
        C36551a.m149112a(packageFragments, this.f135745e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35910j0
    /* renamed from: c */
    public boolean mo145368c(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return (this.f135745e.mo148583d(fqName) ? (InterfaceC35864g0) this.f135745e.invoke(fqName) : mo145335d(fqName)) == null;
    }

    @NotNull
    /* renamed from: e */
    public final C36370h m148295e() {
        C36370h c36370h = this.f135744d;
        if (c36370h != null) {
            return c36370h;
        }
        C35645f0.m144260S("components");
        return null;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC36378p m148296f() {
        return this.f135742b;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC35855d0 m148297g() {
        return this.f135743c;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC36414m m148298h() {
        return this.f135741a;
    }

    /* renamed from: i */
    public final void m148299i(@NotNull C36370h c36370h) {
        C35645f0.m144276p(c36370h, "<set-?>");
        this.f135744d = c36370h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0
    @NotNull
    /* renamed from: n */
    public Collection<C36203c> mo145369n(@NotNull C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        return C35424v1.m143436k();
    }
}
