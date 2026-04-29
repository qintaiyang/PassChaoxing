package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import b60.InterfaceC2885a;
import b60.InterfaceC2886b;
import b60.InterfaceC2887c;
import b60.InterfaceC2889e;
import f60.InterfaceC32982c;
import java.util.List;
import k60.AbstractC35270a;
import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.C36492m;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36518v0;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36452j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q60.InterfaceC39225a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36370h {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36414m f135880a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f135881b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36371i f135882c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36368f f135883d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36334a<InterfaceC35842c, AbstractC36283g<?>> f135884e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC35867h0 f135885f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC36379q f135886g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC36375m f135887h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC32982c f135888i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC36376n f135889j;

    /* renamed from: k */
    @NotNull
    public final Iterable<InterfaceC2886b> f135890k;

    /* renamed from: l */
    @NotNull
    public final NotFoundClasses f135891l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC36369g f135892m;

    /* renamed from: n */
    @NotNull
    public final InterfaceC2885a f135893n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC2887c f135894o;

    /* renamed from: p */
    @NotNull
    public final C36228f f135895p;

    /* renamed from: q */
    @NotNull
    public final InterfaceC36452j f135896q;

    /* renamed from: r */
    @NotNull
    public final InterfaceC39225a f135897r;

    /* renamed from: s */
    @NotNull
    public final InterfaceC2889e f135898s;

    /* renamed from: t */
    @NotNull
    public final List<InterfaceC36518v0> f135899t;

    /* renamed from: u */
    @NotNull
    public final ClassDeserializer f135900u;

    /* JADX WARN: Multi-variable type inference failed */
    public C36370h(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 moduleDescriptor, @NotNull InterfaceC36371i configuration, @NotNull InterfaceC36368f classDataFinder, @NotNull InterfaceC36334a<? extends InterfaceC35842c, ? extends AbstractC36283g<?>> annotationAndConstantLoader, @NotNull InterfaceC35867h0 packageFragmentProvider, @NotNull InterfaceC36379q localClassifierTypeSettings, @NotNull InterfaceC36375m errorReporter, @NotNull InterfaceC32982c lookupTracker, @NotNull InterfaceC36376n flexibleTypeDeserializer, @NotNull Iterable<? extends InterfaceC2886b> fictitiousClassDescriptorFactories, @NotNull NotFoundClasses notFoundClasses, @NotNull InterfaceC36369g contractDeserializer, @NotNull InterfaceC2885a additionalClassPartsProvider, @NotNull InterfaceC2887c platformDependentDeclarationFilter, @NotNull C36228f extensionRegistryLite, @NotNull InterfaceC36452j kotlinTypeChecker, @NotNull InterfaceC39225a samConversionResolver, @NotNull InterfaceC2889e platformDependentTypeTransformer, @NotNull List<? extends InterfaceC36518v0> typeAttributeTranslators) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(configuration, "configuration");
        C35645f0.m144276p(classDataFinder, "classDataFinder");
        C35645f0.m144276p(annotationAndConstantLoader, "annotationAndConstantLoader");
        C35645f0.m144276p(packageFragmentProvider, "packageFragmentProvider");
        C35645f0.m144276p(localClassifierTypeSettings, "localClassifierTypeSettings");
        C35645f0.m144276p(errorReporter, "errorReporter");
        C35645f0.m144276p(lookupTracker, "lookupTracker");
        C35645f0.m144276p(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        C35645f0.m144276p(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        C35645f0.m144276p(contractDeserializer, "contractDeserializer");
        C35645f0.m144276p(additionalClassPartsProvider, "additionalClassPartsProvider");
        C35645f0.m144276p(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C35645f0.m144276p(extensionRegistryLite, "extensionRegistryLite");
        C35645f0.m144276p(kotlinTypeChecker, "kotlinTypeChecker");
        C35645f0.m144276p(samConversionResolver, "samConversionResolver");
        C35645f0.m144276p(platformDependentTypeTransformer, "platformDependentTypeTransformer");
        C35645f0.m144276p(typeAttributeTranslators, "typeAttributeTranslators");
        this.f135880a = storageManager;
        this.f135881b = moduleDescriptor;
        this.f135882c = configuration;
        this.f135883d = classDataFinder;
        this.f135884e = annotationAndConstantLoader;
        this.f135885f = packageFragmentProvider;
        this.f135886g = localClassifierTypeSettings;
        this.f135887h = errorReporter;
        this.f135888i = lookupTracker;
        this.f135889j = flexibleTypeDeserializer;
        this.f135890k = fictitiousClassDescriptorFactories;
        this.f135891l = notFoundClasses;
        this.f135892m = contractDeserializer;
        this.f135893n = additionalClassPartsProvider;
        this.f135894o = platformDependentDeclarationFilter;
        this.f135895p = extensionRegistryLite;
        this.f135896q = kotlinTypeChecker;
        this.f135897r = samConversionResolver;
        this.f135898s = platformDependentTypeTransformer;
        this.f135899t = typeAttributeTranslators;
        this.f135900u = new ClassDeserializer(this);
    }

    @NotNull
    /* renamed from: a */
    public final C36372j m148484a(@NotNull InterfaceC35864g0 descriptor, @NotNull InterfaceC35272c nameResolver, @NotNull C35276g typeTable, @NotNull C35277h versionRequirementTable, @NotNull AbstractC35270a metadataVersion, @Nullable InterfaceC36360e interfaceC36360e) {
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(nameResolver, "nameResolver");
        C35645f0.m144276p(typeTable, "typeTable");
        C35645f0.m144276p(versionRequirementTable, "versionRequirementTable");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        return new C36372j(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, interfaceC36360e, null, C35381h0.m142535J());
    }

    @Nullable
    /* renamed from: b */
    public final InterfaceC35854d m148485b(@NotNull C36202b classId) {
        C35645f0.m144276p(classId, "classId");
        return ClassDeserializer.m148302e(this.f135900u, classId, null, 2, null);
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC2885a m148486c() {
        return this.f135893n;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC36334a<InterfaceC35842c, AbstractC36283g<?>> m148487d() {
        return this.f135884e;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC36368f m148488e() {
        return this.f135883d;
    }

    @NotNull
    /* renamed from: f */
    public final ClassDeserializer m148489f() {
        return this.f135900u;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC36371i m148490g() {
        return this.f135882c;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC36369g m148491h() {
        return this.f135892m;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC36375m m148492i() {
        return this.f135887h;
    }

    @NotNull
    /* renamed from: j */
    public final C36228f m148493j() {
        return this.f135895p;
    }

    @NotNull
    /* renamed from: k */
    public final Iterable<InterfaceC2886b> m148494k() {
        return this.f135890k;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC36376n m148495l() {
        return this.f135889j;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC36452j m148496m() {
        return this.f135896q;
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC36379q m148497n() {
        return this.f135886g;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC32982c m148498o() {
        return this.f135888i;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC35855d0 m148499p() {
        return this.f135881b;
    }

    @NotNull
    /* renamed from: q */
    public final NotFoundClasses m148500q() {
        return this.f135891l;
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC35867h0 m148501r() {
        return this.f135885f;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC2887c m148502s() {
        return this.f135894o;
    }

    @NotNull
    /* renamed from: t */
    public final InterfaceC2889e m148503t() {
        return this.f135898s;
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC36414m m148504u() {
        return this.f135880a;
    }

    @NotNull
    /* renamed from: v */
    public final List<InterfaceC36518v0> m148505v() {
        return this.f135899t;
    }

    public /* synthetic */ C36370h(InterfaceC36414m interfaceC36414m, InterfaceC35855d0 interfaceC35855d0, InterfaceC36371i interfaceC36371i, InterfaceC36368f interfaceC36368f, InterfaceC36334a interfaceC36334a, InterfaceC35867h0 interfaceC35867h0, InterfaceC36379q interfaceC36379q, InterfaceC36375m interfaceC36375m, InterfaceC32982c interfaceC32982c, InterfaceC36376n interfaceC36376n, Iterable iterable, NotFoundClasses notFoundClasses, InterfaceC36369g interfaceC36369g, InterfaceC2885a interfaceC2885a, InterfaceC2887c interfaceC2887c, C36228f c36228f, InterfaceC36452j interfaceC36452j, InterfaceC39225a interfaceC39225a, InterfaceC2889e interfaceC2889e, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36414m, interfaceC35855d0, interfaceC36371i, interfaceC36368f, interfaceC36334a, interfaceC35867h0, interfaceC36379q, interfaceC36375m, interfaceC32982c, interfaceC36376n, iterable, notFoundClasses, interfaceC36369g, (i11 & 8192) != 0 ? InterfaceC2885a.a.f2883a : interfaceC2885a, (i11 & 16384) != 0 ? InterfaceC2887c.a.f2884a : interfaceC2887c, c36228f, (65536 & i11) != 0 ? InterfaceC36452j.f136067b.m148862a() : interfaceC36452j, interfaceC39225a, (262144 & i11) != 0 ? InterfaceC2889e.a.f2887a : interfaceC2889e, (i11 & 524288) != 0 ? C35378g0.m142517l(C36492m.f136112a) : list);
    }
}
