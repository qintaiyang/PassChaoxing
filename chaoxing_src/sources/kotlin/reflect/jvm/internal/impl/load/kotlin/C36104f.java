package kotlin.reflect.jvm.internal.impl.load.kotlin;

import f60.InterfaceC32982c;
import g60.InterfaceC33261b;
import h60.InterfaceC33558a;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.load.java.C35982b;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36005k;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36037o;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35986c;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35988e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36007a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36008b;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36027e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36076c;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36369g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36371i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.C36492m;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q60.C39226b;
import u60.C40476a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36104f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.f$a */
    public static final class a implements InterfaceC36037o {
        @Override // kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36037o
        @Nullable
        /* renamed from: a */
        public List<InterfaceC33558a> mo146311a(@NotNull C36202b classId) {
            C35645f0.m144276p(classId, "classId");
            return null;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C36103e m146571a(@NotNull InterfaceC35855d0 module, @NotNull InterfaceC36414m storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, @NotNull InterfaceC36114n reflectKotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull InterfaceC36375m errorReporter, @NotNull C37674e jvmMetadataVersion) {
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        C35645f0.m144276p(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        C35645f0.m144276p(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        C35645f0.m144276p(errorReporter, "errorReporter");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        return new C36103e(storageManager, module, InterfaceC36371i.a.f135901a, new C36105g(reflectKotlinClassFinder, deserializedDescriptorResolver), C36101c.m146561a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, jvmMetadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, InterfaceC32982c.a.f127085a, InterfaceC36369g.f135877a.m148483a(), InterfaceC36452j.f136067b.m148862a(), new C40476a(C35378g0.m142517l(C36492m.f136112a)));
    }

    @NotNull
    /* renamed from: b */
    public static final LazyJavaPackageFragmentProvider m146572b(@NotNull InterfaceC36004j javaClassFinder, @NotNull InterfaceC35855d0 module, @NotNull InterfaceC36414m storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC36114n reflectKotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull InterfaceC36375m errorReporter, @NotNull InterfaceC33261b javaSourceElementFactory, @NotNull InterfaceC36027e singleModuleClassResolver, @NotNull InterfaceC36122v packagePartProvider) {
        C35645f0.m144276p(javaClassFinder, "javaClassFinder");
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        C35645f0.m144276p(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        C35645f0.m144276p(errorReporter, "errorReporter");
        C35645f0.m144276p(javaSourceElementFactory, "javaSourceElementFactory");
        C35645f0.m144276p(singleModuleClassResolver, "singleModuleClassResolver");
        C35645f0.m144276p(packagePartProvider, "packagePartProvider");
        InterfaceC35988e DO_NOTHING = InterfaceC35988e.f134625a;
        C35645f0.m144275o(DO_NOTHING, "DO_NOTHING");
        InterfaceC35987d EMPTY = InterfaceC35987d.f134624a;
        C35645f0.m144275o(EMPTY, "EMPTY");
        InterfaceC35986c.a aVar = InterfaceC35986c.a.f134623a;
        C39226b c39226b = new C39226b(storageManager, C35381h0.m142535J());
        InterfaceC35963w0.a aVar2 = InterfaceC35963w0.a.f134545a;
        InterfaceC32982c.a aVar3 = InterfaceC32982c.a.f127085a;
        ReflectionTypes reflectionTypes = new ReflectionTypes(module, notFoundClasses);
        JavaTypeEnhancementState.C35978a c35978a = JavaTypeEnhancementState.f134557d;
        C35982b c35982b = new C35982b(c35978a.m145900a());
        InterfaceC36008b.b bVar = InterfaceC36008b.b.f134694b;
        return new LazyJavaPackageFragmentProvider(new C36007a(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, c39226b, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, reflectionTypes, c35982b, new SignatureEnhancement(new C36076c(bVar)), InterfaceC36005k.a.f134653a, bVar, InterfaceC36452j.f136067b.m148862a(), c35978a.m145900a(), new a(), null, 8388608, null));
    }
}
