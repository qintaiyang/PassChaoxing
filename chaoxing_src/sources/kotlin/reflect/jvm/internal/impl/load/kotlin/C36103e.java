package kotlin.reflect.jvm.internal.impl.load.kotlin;

import b60.InterfaceC2885a;
import b60.InterfaceC2887c;
import f60.InterfaceC32982c;
import g60.InterfaceC33261b;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35822g;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35888h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36028f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36122v;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C36370h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36369g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36371i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36379q;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j;
import kotlin.text.C36700v0;
import m60.C37674e;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import p60.C38943c;
import q60.C39226b;
import u60.C40476a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36103e {

    /* renamed from: b */
    @NotNull
    public static final a f134980b = new a(null);

    /* renamed from: a */
    @NotNull
    public final C36370h f134981a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.e$a */
    public static final class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.e$a$a, reason: collision with other inner class name */
        public static final class C42260a {

            /* renamed from: a */
            @NotNull
            public final C36103e f134982a;

            /* renamed from: b */
            @NotNull
            public final DeserializedDescriptorResolver f134983b;

            public C42260a(@NotNull C36103e deserializationComponentsForJava, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver) {
                C35645f0.m144276p(deserializationComponentsForJava, "deserializationComponentsForJava");
                C35645f0.m144276p(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f134982a = deserializationComponentsForJava;
                this.f134983b = deserializedDescriptorResolver;
            }

            @NotNull
            /* renamed from: a */
            public final C36103e m146569a() {
                return this.f134982a;
            }

            @NotNull
            /* renamed from: b */
            public final DeserializedDescriptorResolver m146570b() {
                return this.f134983b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C42260a m146568a(@NotNull InterfaceC36114n kotlinClassFinder, @NotNull InterfaceC36114n jvmBuiltInsKotlinClassFinder, @NotNull InterfaceC36004j javaClassFinder, @NotNull String moduleName, @NotNull InterfaceC36375m errorReporter, @NotNull InterfaceC33261b javaSourceElementFactory) {
            C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
            C35645f0.m144276p(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            C35645f0.m144276p(javaClassFinder, "javaClassFinder");
            C35645f0.m144276p(moduleName, "moduleName");
            C35645f0.m144276p(errorReporter, "errorReporter");
            C35645f0.m144276p(javaSourceElementFactory, "javaSourceElementFactory");
            LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
            JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(lockBasedStorageManager, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
            C36206f c36206fM147337k = C36206f.m147337k(C36700v0.f136561e + moduleName + C36700v0.f136562f);
            C35645f0.m144275o(c36206fM147337k, "special(\"<$moduleName>\")");
            ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(c36206fM147337k, lockBasedStorageManager, jvmBuiltIns, null, null, null, 56, null);
            jvmBuiltIns.m145202E0(moduleDescriptorImpl);
            jvmBuiltIns.m145275J0(moduleDescriptorImpl, true);
            DeserializedDescriptorResolver deserializedDescriptorResolver = new DeserializedDescriptorResolver();
            C36028f c36028f = new C36028f();
            NotFoundClasses notFoundClasses = new NotFoundClasses(lockBasedStorageManager, moduleDescriptorImpl);
            LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProviderM146572b = C36104f.m146572b(javaClassFinder, moduleDescriptorImpl, lockBasedStorageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, javaSourceElementFactory, c36028f, (512 & 512) != 0 ? InterfaceC36122v.a.f135051a : null);
            C36103e c36103eM146571a = C36104f.m146571a(moduleDescriptorImpl, lockBasedStorageManager, notFoundClasses, lazyJavaPackageFragmentProviderM146572b, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, C37674e.f138756i);
            deserializedDescriptorResolver.m146524m(c36103eM146571a);
            InterfaceC35987d EMPTY = InterfaceC35987d.f134624a;
            C35645f0.m144275o(EMPTY, "EMPTY");
            C38943c c38943c = new C38943c(lazyJavaPackageFragmentProviderM146572b, EMPTY);
            c36028f.m146243c(c38943c);
            C35822g c35822g = new C35822g(lockBasedStorageManager, jvmBuiltInsKotlinClassFinder, moduleDescriptorImpl, notFoundClasses, jvmBuiltIns.m145274I0(), jvmBuiltIns.m145274I0(), InterfaceC36371i.a.f135901a, InterfaceC36452j.f136067b.m148862a(), new C39226b(lockBasedStorageManager, C35381h0.m142535J()));
            moduleDescriptorImpl.m145477U0(moduleDescriptorImpl);
            moduleDescriptorImpl.m145472O0(new C35888h(C35381h0.m142542Q(c38943c.m158902a(), c35822g), "CompositeProvider@RuntimeModuleData for " + moduleDescriptorImpl));
            return new C42260a(c36103eM146571a, deserializedDescriptorResolver);
        }
    }

    public C36103e(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 moduleDescriptor, @NotNull InterfaceC36371i configuration, @NotNull C36105g classDataFinder, @NotNull C36100b annotationAndConstantLoader, @NotNull LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC36375m errorReporter, @NotNull InterfaceC32982c lookupTracker, @NotNull InterfaceC36369g contractDeserializer, @NotNull InterfaceC36452j kotlinTypeChecker, @NotNull C40476a typeAttributeTranslators) {
        InterfaceC2887c interfaceC2887cM145274I0;
        InterfaceC2885a interfaceC2885aM145274I0;
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(configuration, "configuration");
        C35645f0.m144276p(classDataFinder, "classDataFinder");
        C35645f0.m144276p(annotationAndConstantLoader, "annotationAndConstantLoader");
        C35645f0.m144276p(packageFragmentProvider, "packageFragmentProvider");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(errorReporter, "errorReporter");
        C35645f0.m144276p(lookupTracker, "lookupTracker");
        C35645f0.m144276p(contractDeserializer, "contractDeserializer");
        C35645f0.m144276p(kotlinTypeChecker, "kotlinTypeChecker");
        C35645f0.m144276p(typeAttributeTranslators, "typeAttributeTranslators");
        AbstractC35802g abstractC35802gMo145426s = moduleDescriptor.mo145426s();
        JvmBuiltIns jvmBuiltIns = abstractC35802gMo145426s instanceof JvmBuiltIns ? (JvmBuiltIns) abstractC35802gMo145426s : null;
        this.f134981a = new C36370h(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, InterfaceC36379q.a.f135921a, errorReporter, lookupTracker, C36106h.f134986a, C35381h0.m142535J(), notFoundClasses, contractDeserializer, (jvmBuiltIns == null || (interfaceC2885aM145274I0 = jvmBuiltIns.m145274I0()) == null) ? InterfaceC2885a.a.f2883a : interfaceC2885aM145274I0, (jvmBuiltIns == null || (interfaceC2887cM145274I0 = jvmBuiltIns.m145274I0()) == null) ? InterfaceC2887c.b.f2885a : interfaceC2887cM145274I0, C37678i.f138769a.m154781a(), kotlinTypeChecker, new C39226b(storageManager, C35381h0.m142535J()), null, typeAttributeTranslators.m164574a(), 262144, null);
    }

    @NotNull
    /* renamed from: a */
    public final C36370h m146567a() {
        return this.f134981a;
    }
}
