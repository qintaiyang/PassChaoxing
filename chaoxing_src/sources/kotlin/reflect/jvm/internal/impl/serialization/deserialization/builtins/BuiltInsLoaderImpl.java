package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import b60.InterfaceC2885a;
import b60.InterfaceC2886b;
import b60.InterfaceC2887c;
import f60.InterfaceC32982c;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36335b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36373k;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36369g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36371i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36376n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36379q;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q60.C39226b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuiltInsLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1549#2:94\n1620#2,3:95\n*S KotlinDebug\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n*L\n57#1:94\n57#1:95,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BuiltInsLoaderImpl implements BuiltInsLoader {

    /* renamed from: b */
    @NotNull
    public final C36338c f135771b = new C36338c();

    @Override // kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader
    @NotNull
    /* renamed from: a */
    public InterfaceC35867h0 mo145119a(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 builtInsModule, @NotNull Iterable<? extends InterfaceC2886b> classDescriptorFactories, @NotNull InterfaceC2887c platformDependentDeclarationFilter, @NotNull InterfaceC2885a additionalClassPartsProvider, boolean z11) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(builtInsModule, "builtInsModule");
        C35645f0.m144276p(classDescriptorFactories, "classDescriptorFactories");
        C35645f0.m144276p(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C35645f0.m144276p(additionalClassPartsProvider, "additionalClassPartsProvider");
        return m148350b(storageManager, builtInsModule, C35803h.f133989C, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z11, new BuiltInsLoaderImpl$createPackageFragmentProvider$1(this.f135771b));
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35867h0 m148350b(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull Set<C36203c> packageFqNames, @NotNull Iterable<? extends InterfaceC2886b> classDescriptorFactories, @NotNull InterfaceC2887c platformDependentDeclarationFilter, @NotNull InterfaceC2885a additionalClassPartsProvider, boolean z11, @NotNull InterfaceC39210l<? super String, ? extends InputStream> loadResource) {
        InterfaceC36414m storageManager = interfaceC36414m;
        InterfaceC35855d0 module = interfaceC35855d0;
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(packageFqNames, "packageFqNames");
        C35645f0.m144276p(classDescriptorFactories, "classDescriptorFactories");
        C35645f0.m144276p(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C35645f0.m144276p(additionalClassPartsProvider, "additionalClassPartsProvider");
        C35645f0.m144276p(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(packageFqNames, 10));
        for (C36203c c36203c : packageFqNames) {
            String strM148352r = C36336a.f135772r.m148352r(c36203c);
            InputStream inputStreamInvoke = loadResource.invoke(strM148352r);
            if (inputStreamInvoke == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strM148352r);
            }
            InterfaceC35855d0 interfaceC35855d02 = module;
            storageManager = interfaceC36414m;
            module = interfaceC35855d02;
            arrayList.add(C36337b.f135773o.m148354a(c36203c, interfaceC36414m, interfaceC35855d02, inputStreamInvoke, z11));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl = new PackageFragmentProviderImpl(arrayList);
        NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager, module);
        InterfaceC36371i.a aVar = InterfaceC36371i.a.f135901a;
        C36373k c36373k = new C36373k(packageFragmentProviderImpl);
        C36336a c36336a = C36336a.f135772r;
        C36335b c36335b = new C36335b(module, notFoundClasses, c36336a);
        InterfaceC36379q.a aVar2 = InterfaceC36379q.a.f135921a;
        InterfaceC36375m DO_NOTHING = InterfaceC36375m.f135913a;
        C35645f0.m144275o(DO_NOTHING, "DO_NOTHING");
        C36370h c36370h = new C36370h(storageManager, interfaceC35855d0, aVar, c36373k, c36335b, packageFragmentProviderImpl, aVar2, DO_NOTHING, InterfaceC32982c.a.f127085a, InterfaceC36376n.a.f135914a, classDescriptorFactories, notFoundClasses, InterfaceC36369g.f135877a.m148483a(), additionalClassPartsProvider, platformDependentDeclarationFilter, c36336a.m162691e(), null, new C39226b(storageManager, C35381h0.m142535J()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C36337b) it.next()).mo148310H0(c36370h);
        }
        return packageFragmentProviderImpl;
    }
}
