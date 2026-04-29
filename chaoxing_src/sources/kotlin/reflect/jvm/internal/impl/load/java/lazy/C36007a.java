package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import f60.InterfaceC32982c;
import g60.InterfaceC33261b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.load.java.C35982b;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36005k;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36037o;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35986c;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d;
import kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35988e;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36122v;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j;
import org.jetbrains.annotations.NotNull;
import p60.InterfaceC38945e;
import q60.InterfaceC39225a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36007a {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36414m f134668a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36004j f134669b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36114n f134670c;

    /* renamed from: d */
    @NotNull
    public final DeserializedDescriptorResolver f134671d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC35988e f134672e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC36375m f134673f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC35987d f134674g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC35986c f134675h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC39225a f134676i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC33261b f134677j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC36027e f134678k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC36122v f134679l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC35963w0 f134680m;

    /* renamed from: n */
    @NotNull
    public final InterfaceC32982c f134681n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC35855d0 f134682o;

    /* renamed from: p */
    @NotNull
    public final ReflectionTypes f134683p;

    /* renamed from: q */
    @NotNull
    public final C35982b f134684q;

    /* renamed from: r */
    @NotNull
    public final SignatureEnhancement f134685r;

    /* renamed from: s */
    @NotNull
    public final InterfaceC36005k f134686s;

    /* renamed from: t */
    @NotNull
    public final InterfaceC36008b f134687t;

    /* renamed from: u */
    @NotNull
    public final InterfaceC36452j f134688u;

    /* renamed from: v */
    @NotNull
    public final JavaTypeEnhancementState f134689v;

    /* renamed from: w */
    @NotNull
    public final InterfaceC36037o f134690w;

    /* renamed from: x */
    @NotNull
    public final InterfaceC38945e f134691x;

    public C36007a(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC36004j finder, @NotNull InterfaceC36114n kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull InterfaceC35988e signaturePropagator, @NotNull InterfaceC36375m errorReporter, @NotNull InterfaceC35987d javaResolverCache, @NotNull InterfaceC35986c javaPropertyInitializerEvaluator, @NotNull InterfaceC39225a samConversionResolver, @NotNull InterfaceC33261b sourceElementFactory, @NotNull InterfaceC36027e moduleClassResolver, @NotNull InterfaceC36122v packagePartProvider, @NotNull InterfaceC35963w0 supertypeLoopChecker, @NotNull InterfaceC32982c lookupTracker, @NotNull InterfaceC35855d0 module, @NotNull ReflectionTypes reflectionTypes, @NotNull C35982b annotationTypeQualifierResolver, @NotNull SignatureEnhancement signatureEnhancement, @NotNull InterfaceC36005k javaClassesTracker, @NotNull InterfaceC36008b settings, @NotNull InterfaceC36452j kotlinTypeChecker, @NotNull JavaTypeEnhancementState javaTypeEnhancementState, @NotNull InterfaceC36037o javaModuleResolver, @NotNull InterfaceC38945e syntheticPartsProvider) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(finder, "finder");
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        C35645f0.m144276p(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        C35645f0.m144276p(signaturePropagator, "signaturePropagator");
        C35645f0.m144276p(errorReporter, "errorReporter");
        C35645f0.m144276p(javaResolverCache, "javaResolverCache");
        C35645f0.m144276p(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        C35645f0.m144276p(samConversionResolver, "samConversionResolver");
        C35645f0.m144276p(sourceElementFactory, "sourceElementFactory");
        C35645f0.m144276p(moduleClassResolver, "moduleClassResolver");
        C35645f0.m144276p(packagePartProvider, "packagePartProvider");
        C35645f0.m144276p(supertypeLoopChecker, "supertypeLoopChecker");
        C35645f0.m144276p(lookupTracker, "lookupTracker");
        C35645f0.m144276p(module, "module");
        C35645f0.m144276p(reflectionTypes, "reflectionTypes");
        C35645f0.m144276p(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        C35645f0.m144276p(signatureEnhancement, "signatureEnhancement");
        C35645f0.m144276p(javaClassesTracker, "javaClassesTracker");
        C35645f0.m144276p(settings, "settings");
        C35645f0.m144276p(kotlinTypeChecker, "kotlinTypeChecker");
        C35645f0.m144276p(javaTypeEnhancementState, "javaTypeEnhancementState");
        C35645f0.m144276p(javaModuleResolver, "javaModuleResolver");
        C35645f0.m144276p(syntheticPartsProvider, "syntheticPartsProvider");
        this.f134668a = storageManager;
        this.f134669b = finder;
        this.f134670c = kotlinClassFinder;
        this.f134671d = deserializedDescriptorResolver;
        this.f134672e = signaturePropagator;
        this.f134673f = errorReporter;
        this.f134674g = javaResolverCache;
        this.f134675h = javaPropertyInitializerEvaluator;
        this.f134676i = samConversionResolver;
        this.f134677j = sourceElementFactory;
        this.f134678k = moduleClassResolver;
        this.f134679l = packagePartProvider;
        this.f134680m = supertypeLoopChecker;
        this.f134681n = lookupTracker;
        this.f134682o = module;
        this.f134683p = reflectionTypes;
        this.f134684q = annotationTypeQualifierResolver;
        this.f134685r = signatureEnhancement;
        this.f134686s = javaClassesTracker;
        this.f134687t = settings;
        this.f134688u = kotlinTypeChecker;
        this.f134689v = javaTypeEnhancementState;
        this.f134690w = javaModuleResolver;
        this.f134691x = syntheticPartsProvider;
    }

    @NotNull
    /* renamed from: a */
    public final C35982b m146047a() {
        return this.f134684q;
    }

    @NotNull
    /* renamed from: b */
    public final DeserializedDescriptorResolver m146048b() {
        return this.f134671d;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC36375m m146049c() {
        return this.f134673f;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC36004j m146050d() {
        return this.f134669b;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC36005k m146051e() {
        return this.f134686s;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC36037o m146052f() {
        return this.f134690w;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC35986c m146053g() {
        return this.f134675h;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC35987d m146054h() {
        return this.f134674g;
    }

    @NotNull
    /* renamed from: i */
    public final JavaTypeEnhancementState m146055i() {
        return this.f134689v;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC36114n m146056j() {
        return this.f134670c;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC36452j m146057k() {
        return this.f134688u;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC32982c m146058l() {
        return this.f134681n;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC35855d0 m146059m() {
        return this.f134682o;
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC36027e m146060n() {
        return this.f134678k;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC36122v m146061o() {
        return this.f134679l;
    }

    @NotNull
    /* renamed from: p */
    public final ReflectionTypes m146062p() {
        return this.f134683p;
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC36008b m146063q() {
        return this.f134687t;
    }

    @NotNull
    /* renamed from: r */
    public final SignatureEnhancement m146064r() {
        return this.f134685r;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC35988e m146065s() {
        return this.f134672e;
    }

    @NotNull
    /* renamed from: t */
    public final InterfaceC33261b m146066t() {
        return this.f134677j;
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC36414m m146067u() {
        return this.f134668a;
    }

    @NotNull
    /* renamed from: v */
    public final InterfaceC35963w0 m146068v() {
        return this.f134680m;
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC38945e m146069w() {
        return this.f134691x;
    }

    @NotNull
    /* renamed from: x */
    public final C36007a m146070x(@NotNull InterfaceC35987d javaResolverCache) {
        C35645f0.m144276p(javaResolverCache, "javaResolverCache");
        return new C36007a(this.f134668a, this.f134669b, this.f134670c, this.f134671d, this.f134672e, this.f134673f, javaResolverCache, this.f134675h, this.f134676i, this.f134677j, this.f134678k, this.f134679l, this.f134680m, this.f134681n, this.f134682o, this.f134683p, this.f134684q, this.f134685r, this.f134686s, this.f134687t, this.f134688u, this.f134689v, this.f134690w, null, 8388608, null);
    }

    public /* synthetic */ C36007a(InterfaceC36414m interfaceC36414m, InterfaceC36004j interfaceC36004j, InterfaceC36114n interfaceC36114n, DeserializedDescriptorResolver deserializedDescriptorResolver, InterfaceC35988e interfaceC35988e, InterfaceC36375m interfaceC36375m, InterfaceC35987d interfaceC35987d, InterfaceC35986c interfaceC35986c, InterfaceC39225a interfaceC39225a, InterfaceC33261b interfaceC33261b, InterfaceC36027e interfaceC36027e, InterfaceC36122v interfaceC36122v, InterfaceC35963w0 interfaceC35963w0, InterfaceC32982c interfaceC32982c, InterfaceC35855d0 interfaceC35855d0, ReflectionTypes reflectionTypes, C35982b c35982b, SignatureEnhancement signatureEnhancement, InterfaceC36005k interfaceC36005k, InterfaceC36008b interfaceC36008b, InterfaceC36452j interfaceC36452j, JavaTypeEnhancementState javaTypeEnhancementState, InterfaceC36037o interfaceC36037o, InterfaceC38945e interfaceC38945e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36414m, interfaceC36004j, interfaceC36114n, deserializedDescriptorResolver, interfaceC35988e, interfaceC36375m, interfaceC35987d, interfaceC35986c, interfaceC39225a, interfaceC33261b, interfaceC36027e, interfaceC36122v, interfaceC35963w0, interfaceC32982c, interfaceC35855d0, reflectionTypes, c35982b, signatureEnhancement, interfaceC36005k, interfaceC36008b, interfaceC36452j, javaTypeEnhancementState, interfaceC36037o, (i11 & 8388608) != 0 ? InterfaceC38945e.f141913a.m158911a() : interfaceC38945e);
    }
}
