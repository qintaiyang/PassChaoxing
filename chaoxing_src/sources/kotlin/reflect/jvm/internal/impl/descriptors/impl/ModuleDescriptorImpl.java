package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.C35852c0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35966y;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35915m;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35906x;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36407f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import n60.C37881c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nModuleDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n+ 2 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n19#2:177\n19#2:181\n19#2:182\n766#3:178\n857#3,2:179\n1#4:183\n*S KotlinDebug\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n*L\n72#1:177\n75#1:181\n78#1:182\n72#1:178\n72#1:179,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ModuleDescriptorImpl extends AbstractC35890i implements InterfaceC35855d0 {

    /* renamed from: c */
    @NotNull
    public final InterfaceC36414m f134242c;

    /* renamed from: d */
    @NotNull
    public final AbstractC35802g f134243d;

    /* renamed from: e */
    @Nullable
    public final C37881c f134244e;

    /* renamed from: f */
    @Nullable
    public final C36206f f134245f;

    /* renamed from: g */
    @NotNull
    public final Map<C35852c0<?>, Object> f134246g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC35906x f134247h;

    /* renamed from: i */
    @Nullable
    public InterfaceC35902t f134248i;

    /* renamed from: j */
    @Nullable
    public InterfaceC35867h0 f134249j;

    /* renamed from: k */
    public boolean f134250k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC36407f<C36203c, InterfaceC35912k0> f134251l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC35477f0 f134252m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC38926k
    public ModuleDescriptorImpl(@NotNull C36206f moduleName, @NotNull InterfaceC36414m storageManager, @NotNull AbstractC35802g builtIns, @Nullable C37881c c37881c) {
        this(moduleName, storageManager, builtIns, c37881c, null, null, 48, null);
        C35645f0.m144276p(moduleName, "moduleName");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(builtIns, "builtIns");
    }

    public /* synthetic */ ModuleDescriptorImpl(C36206f c36206f, InterfaceC36414m interfaceC36414m, AbstractC35802g abstractC35802g, C37881c c37881c, Map map, C36206f c36206f2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36206f, interfaceC36414m, abstractC35802g, (i11 & 8) != 0 ? null : c37881c, (i11 & 16) != 0 ? C35391k1.m142667z() : map, (i11 & 32) != 0 ? null : c36206f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public final boolean m145466P0() {
        return this.f134249j != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    /* renamed from: D */
    public boolean mo145421D(@NotNull InterfaceC35855d0 targetModule) {
        C35645f0.m144276p(targetModule, "targetModule");
        if (C35645f0.m144267g(this, targetModule)) {
            return true;
        }
        InterfaceC35902t interfaceC35902t = this.f134248i;
        C35645f0.m144273m(interfaceC35902t);
        return C35411r0.m143284a2(interfaceC35902t.mo145696b(), targetModule) || mo145423R().contains(targetModule) || targetModule.mo145423R().contains(this);
    }

    /* renamed from: N0 */
    public final C35888h m145471N0() {
        return (C35888h) this.f134252m.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: O */
    public InterfaceC35912k0 mo145422O(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        m145468K0();
        return this.f134251l.invoke(fqName);
    }

    /* renamed from: O0 */
    public final void m145472O0(@NotNull InterfaceC35867h0 providerForModuleContent) {
        C35645f0.m144276p(providerForModuleContent, "providerForModuleContent");
        m145466P0();
        this.f134249j = providerForModuleContent;
    }

    /* renamed from: Q0 */
    public boolean m145473Q0() {
        return this.f134250k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: R */
    public List<InterfaceC35855d0> mo145423R() {
        InterfaceC35902t interfaceC35902t = this.f134248i;
        if (interfaceC35902t != null) {
            return interfaceC35902t.mo145695a();
        }
        throw new AssertionError("Dependencies of module " + m145469L0() + " were not set");
    }

    /* renamed from: R0 */
    public final void m145474R0(@NotNull List<ModuleDescriptorImpl> descriptors) {
        C35645f0.m144276p(descriptors, "descriptors");
        m145475S0(descriptors, C35424v1.m143436k());
    }

    /* renamed from: S0 */
    public final void m145475S0(@NotNull List<ModuleDescriptorImpl> descriptors, @NotNull Set<ModuleDescriptorImpl> friends) {
        C35645f0.m144276p(descriptors, "descriptors");
        C35645f0.m144276p(friends, "friends");
        m145476T0(new C35903u(descriptors, friends, C35381h0.m142535J(), C35424v1.m143436k()));
    }

    /* renamed from: T0 */
    public final void m145476T0(@NotNull InterfaceC35902t dependencies) {
        C35645f0.m144276p(dependencies, "dependencies");
        this.f134248i = dependencies;
    }

    /* renamed from: U0 */
    public final void m145477U0(@NotNull ModuleDescriptorImpl... descriptors) {
        C35645f0.m144276p(descriptors, "descriptors");
        m145474R0(C35340a0.m141414Uy(descriptors));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @Nullable
    /* renamed from: V */
    public <T> T mo145424V(@NotNull C35852c0<T> capability) {
        C35645f0.m144276p(capability, "capability");
        T t11 = (T) this.f134246g.get(capability);
        if (t11 == null) {
            return null;
        }
        return t11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: n */
    public Collection<C36203c> mo145425n(@NotNull C36203c fqName, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(nameFilter, "nameFilter");
        m145468K0();
        return m145470M0().mo145369n(fqName, nameFilter);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145426s() {
        return this.f134243d;
    }

    /* renamed from: K0 */
    public void m145468K0() {
        if (!m145473Q0()) {
            C35966y.m145859a(this);
        }
    }

    /* renamed from: L0 */
    public final String m145469L0() {
        String string = getName().toString();
        C35645f0.m144275o(string, "name.toString()");
        return string;
    }

    @NotNull
    /* renamed from: M0 */
    public final InterfaceC35867h0 m145470M0() {
        m145468K0();
        return m145471N0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @Nullable
    /* renamed from: X */
    public <R, D> R mo145403X(@NotNull InterfaceC35915m<R, D> interfaceC35915m, D d11) {
        return (R) InterfaceC35855d0.a.m145427a(this, interfaceC35915m, d11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @Nullable
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        return InterfaceC35855d0.a.m145428b(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35890i
    @NotNull
    public String toString() {
        String string = super.toString();
        C35645f0.m144275o(string, "super.toString()");
        if (m145473Q0()) {
            return string;
        }
        return string + " !isValid";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InterfaceC38926k
    public ModuleDescriptorImpl(@NotNull C36206f moduleName, @NotNull InterfaceC36414m storageManager, @NotNull AbstractC35802g builtIns, @Nullable C37881c c37881c, @NotNull Map<C35852c0<?>, ? extends Object> capabilities, @Nullable C36206f c36206f) {
        super(InterfaceC35844e.f134204w0.m145396b(), moduleName);
        C35645f0.m144276p(moduleName, "moduleName");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(builtIns, "builtIns");
        C35645f0.m144276p(capabilities, "capabilities");
        this.f134242c = storageManager;
        this.f134243d = builtIns;
        this.f134244e = c37881c;
        this.f134245f = c36206f;
        if (moduleName.m147341i()) {
            this.f134246g = capabilities;
            InterfaceC35906x interfaceC35906x = (InterfaceC35906x) mo145424V(InterfaceC35906x.f134425a.m145705a());
            this.f134247h = interfaceC35906x == null ? InterfaceC35906x.b.f134428b : interfaceC35906x;
            this.f134250k = true;
            this.f134251l = storageManager.mo148552a(new InterfaceC39210l<C36203c, InterfaceC35912k0>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl$packages$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final InterfaceC35912k0 invoke(@NotNull C36203c fqName) {
                    C35645f0.m144276p(fqName, "fqName");
                    InterfaceC35906x interfaceC35906x2 = this.this$0.f134247h;
                    ModuleDescriptorImpl moduleDescriptorImpl = this.this$0;
                    return interfaceC35906x2.mo145704a(moduleDescriptorImpl, fqName, moduleDescriptorImpl.f134242c);
                }
            });
            this.f134252m = C35485h0.m143661c(new InterfaceC39199a<C35888h>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2
                {
                    super(0);
                }

                @Override // q50.InterfaceC39199a
                @NotNull
                public final C35888h invoke() {
                    InterfaceC35902t interfaceC35902t = this.this$0.f134248i;
                    ModuleDescriptorImpl moduleDescriptorImpl = this.this$0;
                    if (interfaceC35902t == null) {
                        throw new AssertionError("Dependencies of module " + moduleDescriptorImpl.m145469L0() + " were not set before querying module content");
                    }
                    List<ModuleDescriptorImpl> listMo145697c = interfaceC35902t.mo145697c();
                    this.this$0.m145468K0();
                    listMo145697c.contains(this.this$0);
                    List<ModuleDescriptorImpl> list = listMo145697c;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((ModuleDescriptorImpl) it.next()).m145466P0();
                    }
                    ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        InterfaceC35867h0 interfaceC35867h0 = ((ModuleDescriptorImpl) it2.next()).f134249j;
                        C35645f0.m144273m(interfaceC35867h0);
                        arrayList.add(interfaceC35867h0);
                    }
                    return new C35888h(arrayList, "CompositeProvider@ModuleDescriptor for " + this.this$0.getName());
                }
            });
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
