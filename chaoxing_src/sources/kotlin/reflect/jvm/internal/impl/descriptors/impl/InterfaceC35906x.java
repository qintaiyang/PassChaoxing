package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35852c0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35906x {

    /* renamed from: a */
    @NotNull
    public static final a f134425a = a.f134426a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.x$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f134426a = new a();

        /* renamed from: b */
        @NotNull
        public static final C35852c0<InterfaceC35906x> f134427b = new C35852c0<>("PackageViewDescriptorFactory");

        @NotNull
        /* renamed from: a */
        public final C35852c0<InterfaceC35906x> m145705a() {
            return f134427b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.x$b */
    public static final class b implements InterfaceC35906x {

        /* renamed from: b */
        @NotNull
        public static final b f134428b = new b();

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35906x
        @NotNull
        /* renamed from: a */
        public InterfaceC35912k0 mo145704a(@NotNull ModuleDescriptorImpl module, @NotNull C36203c fqName, @NotNull InterfaceC36414m storageManager) {
            C35645f0.m144276p(module, "module");
            C35645f0.m144276p(fqName, "fqName");
            C35645f0.m144276p(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC35912k0 mo145704a(@NotNull ModuleDescriptorImpl moduleDescriptorImpl, @NotNull C36203c c36203c, @NotNull InterfaceC36414m interfaceC36414m);
}
