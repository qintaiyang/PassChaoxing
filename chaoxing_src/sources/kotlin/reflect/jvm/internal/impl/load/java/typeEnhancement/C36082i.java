package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C35982b;
import kotlin.reflect.jvm.internal.impl.load.java.C36040r;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35997f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C36026e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36488k1;
import kotlin.reflect.jvm.internal.impl.types.checker.C36457o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v60.InterfaceC40669g;
import v60.InterfaceC40676n;
import v60.InterfaceC40680r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36082i extends AbstractSignatureParts<InterfaceC35842c> {

    /* renamed from: a */
    @Nullable
    public final InterfaceC35840a f134901a;

    /* renamed from: b */
    public final boolean f134902b;

    /* renamed from: c */
    @NotNull
    public final C36010d f134903c;

    /* renamed from: d */
    @NotNull
    public final AnnotationQualifierApplicabilityType f134904d;

    /* renamed from: e */
    public final boolean f134905e;

    public /* synthetic */ C36082i(InterfaceC35840a interfaceC35840a, boolean z11, C36010d c36010d, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35840a, z11, c36010d, annotationQualifierApplicabilityType, (i11 & 16) != 0 ? false : z12);
    }

    public C36082i(@Nullable InterfaceC35840a interfaceC35840a, boolean z11, @NotNull C36010d containerContext, @NotNull AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z12) {
        C35645f0.m144276p(containerContext, "containerContext");
        C35645f0.m144276p(containerApplicabilityType, "containerApplicabilityType");
        this.f134901a = interfaceC35840a;
        this.f134902b = z11;
        this.f134903c = containerContext;
        this.f134904d = containerApplicabilityType;
        this.f134905e = z12;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: A */
    public boolean mo146334A(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return ((AbstractC36466d0) interfaceC40669g).mo148888M0() instanceof C36078e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo146343h(@NotNull InterfaceC35842c interfaceC35842c, @Nullable InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC35842c, "<this>");
        if ((interfaceC35842c instanceof InterfaceC35997f) && ((InterfaceC35997f) interfaceC35842c).mo145956e()) {
            return true;
        }
        if ((interfaceC35842c instanceof LazyJavaAnnotationDescriptor) && !mo146351p() && (((LazyJavaAnnotationDescriptor) interfaceC35842c).m146103k() || mo146348m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) {
            return true;
        }
        return interfaceC40669g != null && AbstractC35802g.m145188q0((AbstractC36466d0) interfaceC40669g) && mo146344i().m145875m(interfaceC35842c) && !this.f134903c.m146076a().m146063q().mo146074d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @NotNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C35982b mo146344i() {
        return this.f134903c.m146076a().m146047a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @Nullable
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public AbstractC36466d0 mo146352q(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return C36488k1.m148945a((AbstractC36466d0) interfaceC40669g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @NotNull
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public InterfaceC40680r mo146357v() {
        return C36457o.f136075a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @NotNull
    /* renamed from: j */
    public Iterable<InterfaceC35842c> mo146345j(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return ((AbstractC36466d0) interfaceC40669g).getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @NotNull
    /* renamed from: l */
    public Iterable<InterfaceC35842c> mo146347l() {
        InterfaceC35844e annotations;
        InterfaceC35840a interfaceC35840a = this.f134901a;
        return (interfaceC35840a == null || (annotations = interfaceC35840a.getAnnotations()) == null) ? C35381h0.m142535J() : annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @NotNull
    /* renamed from: m */
    public AnnotationQualifierApplicabilityType mo146348m() {
        return this.f134904d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @Nullable
    /* renamed from: n */
    public C36040r mo146349n() {
        return this.f134903c.m146077b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: o */
    public boolean mo146350o() {
        InterfaceC35840a interfaceC35840a = this.f134901a;
        return (interfaceC35840a instanceof InterfaceC35850b1) && ((InterfaceC35850b1) interfaceC35840a).mo145409A0() != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: p */
    public boolean mo146351p() {
        return this.f134903c.m146076a().m146063q().mo146073c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    @Nullable
    /* renamed from: s */
    public C36204d mo146354s(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        InterfaceC35854d interfaceC35854dM148921f = C36482i1.m148921f((AbstractC36466d0) interfaceC40669g);
        if (interfaceC35854dM148921f != null) {
            return C36302d.m148094m(interfaceC35854dM148921f);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: u */
    public boolean mo146356u() {
        return this.f134905e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: w */
    public boolean mo146358w(@NotNull InterfaceC40669g interfaceC40669g) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        return AbstractC35802g.m145176e0((AbstractC36466d0) interfaceC40669g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: x */
    public boolean mo146359x() {
        return this.f134902b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: y */
    public boolean mo146360y(@NotNull InterfaceC40669g interfaceC40669g, @NotNull InterfaceC40669g other) {
        C35645f0.m144276p(interfaceC40669g, "<this>");
        C35645f0.m144276p(other, "other");
        return this.f134903c.m146076a().m146057k().mo148838a((AbstractC36466d0) interfaceC40669g, (AbstractC36466d0) other);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    /* renamed from: z */
    public boolean mo146361z(@NotNull InterfaceC40676n interfaceC40676n) {
        C35645f0.m144276p(interfaceC40676n, "<this>");
        return interfaceC40676n instanceof C36026e;
    }
}
