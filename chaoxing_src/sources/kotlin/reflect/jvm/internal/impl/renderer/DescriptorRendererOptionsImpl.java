package kotlin.reflect.jvm.internal.impl.renderer;

import java.lang.reflect.Field;
import java.util.Set;
import junit.framework.C35212b;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import uz.C40592d;
import w50.AbstractC41133c;
import w50.C41131a;
import w50.InterfaceC41136f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDescriptorRendererOptionsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,134:1\n1#2:135\n51#3,3:136\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n60#1:136,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DescriptorRendererOptionsImpl implements InterfaceC36253b {

    /* renamed from: X */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f135552X = {C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), C35661n0.m144346k(new MutablePropertyReference1Impl(C35661n0.m144339d(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* renamed from: A */
    @NotNull
    public final InterfaceC41136f f135553A;

    /* renamed from: B */
    @NotNull
    public final InterfaceC41136f f135554B;

    /* renamed from: C */
    @NotNull
    public final InterfaceC41136f f135555C;

    /* renamed from: D */
    @NotNull
    public final InterfaceC41136f f135556D;

    /* renamed from: E */
    @NotNull
    public final InterfaceC41136f f135557E;

    /* renamed from: F */
    @NotNull
    public final InterfaceC41136f f135558F;

    /* renamed from: G */
    @NotNull
    public final InterfaceC41136f f135559G;

    /* renamed from: H */
    @NotNull
    public final InterfaceC41136f f135560H;

    /* renamed from: I */
    @NotNull
    public final InterfaceC41136f f135561I;

    /* renamed from: J */
    @NotNull
    public final InterfaceC41136f f135562J;

    /* renamed from: K */
    @NotNull
    public final InterfaceC41136f f135563K;

    /* renamed from: L */
    @NotNull
    public final InterfaceC41136f f135564L;

    /* renamed from: M */
    @NotNull
    public final InterfaceC41136f f135565M;

    /* renamed from: N */
    @NotNull
    public final InterfaceC41136f f135566N;

    /* renamed from: O */
    @NotNull
    public final InterfaceC41136f f135567O;

    /* renamed from: P */
    @NotNull
    public final InterfaceC41136f f135568P;

    /* renamed from: Q */
    @NotNull
    public final InterfaceC41136f f135569Q;

    /* renamed from: R */
    @NotNull
    public final InterfaceC41136f f135570R;

    /* renamed from: S */
    @NotNull
    public final InterfaceC41136f f135571S;

    /* renamed from: T */
    @NotNull
    public final InterfaceC41136f f135572T;

    /* renamed from: U */
    @NotNull
    public final InterfaceC41136f f135573U;

    /* renamed from: V */
    @NotNull
    public final InterfaceC41136f f135574V;

    /* renamed from: W */
    @NotNull
    public final InterfaceC41136f f135575W;

    /* renamed from: a */
    public boolean f135576a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC41136f f135577b = m147898o0(InterfaceC36252a.c.f135605a);

    /* renamed from: c */
    @NotNull
    public final InterfaceC41136f f135578c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC41136f f135579d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC41136f f135580e;

    /* renamed from: f */
    @NotNull
    public final InterfaceC41136f f135581f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC41136f f135582g;

    /* renamed from: h */
    @NotNull
    public final InterfaceC41136f f135583h;

    /* renamed from: i */
    @NotNull
    public final InterfaceC41136f f135584i;

    /* renamed from: j */
    @NotNull
    public final InterfaceC41136f f135585j;

    /* renamed from: k */
    @NotNull
    public final InterfaceC41136f f135586k;

    /* renamed from: l */
    @NotNull
    public final InterfaceC41136f f135587l;

    /* renamed from: m */
    @NotNull
    public final InterfaceC41136f f135588m;

    /* renamed from: n */
    @NotNull
    public final InterfaceC41136f f135589n;

    /* renamed from: o */
    @NotNull
    public final InterfaceC41136f f135590o;

    /* renamed from: p */
    @NotNull
    public final InterfaceC41136f f135591p;

    /* renamed from: q */
    @NotNull
    public final InterfaceC41136f f135592q;

    /* renamed from: r */
    @NotNull
    public final InterfaceC41136f f135593r;

    /* renamed from: s */
    @NotNull
    public final InterfaceC41136f f135594s;

    /* renamed from: t */
    @NotNull
    public final InterfaceC41136f f135595t;

    /* renamed from: u */
    @NotNull
    public final InterfaceC41136f f135596u;

    /* renamed from: v */
    @NotNull
    public final InterfaceC41136f f135597v;

    /* renamed from: w */
    @NotNull
    public final InterfaceC41136f f135598w;

    /* renamed from: x */
    @NotNull
    public final InterfaceC41136f f135599x;

    /* renamed from: y */
    @NotNull
    public final InterfaceC41136f f135600y;

    /* renamed from: z */
    @NotNull
    public final InterfaceC41136f f135601z;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$vetoable$1\n+ 2 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n1#1,70:1\n61#2,5:71\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$a */
    public static final class C36251a<T> extends AbstractC41133c<T> {

        /* renamed from: b */
        public final /* synthetic */ DescriptorRendererOptionsImpl f135602b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36251a(Object obj, DescriptorRendererOptionsImpl descriptorRendererOptionsImpl) {
            super(obj);
            this.f135602b = descriptorRendererOptionsImpl;
        }

        @Override // w50.AbstractC41133c
        /* renamed from: d */
        public boolean mo147907d(@NotNull InterfaceC36574n<?> property, T t11, T t12) {
            C35645f0.m144276p(property, "property");
            if (this.f135602b.m147896m0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    /* renamed from: n0 */
    public final void m147897n0() {
        this.f135576a = true;
    }

    /* renamed from: A */
    public boolean m147858A() {
        return ((Boolean) this.f135561I.mo149098a(this, f135552X[33])).booleanValue();
    }

    @NotNull
    /* renamed from: B */
    public Set<C36203c> m147859B() {
        return (Set) this.f135562J.mo149098a(this, f135552X[34]);
    }

    /* renamed from: C */
    public boolean m147860C() {
        return ((Boolean) this.f135570R.mo149098a(this, f135552X[42])).booleanValue();
    }

    /* renamed from: F */
    public boolean m147863F() {
        return ((Boolean) this.f135596u.mo149098a(this, f135552X[19])).booleanValue();
    }

    /* renamed from: G */
    public boolean m147864G() {
        return ((Boolean) this.f135575W.mo149098a(this, f135552X[47])).booleanValue();
    }

    @NotNull
    /* renamed from: H */
    public Set<DescriptorRendererModifier> m147865H() {
        return (Set) this.f135580e.mo149098a(this, f135552X[3]);
    }

    /* renamed from: I */
    public boolean m147866I() {
        return ((Boolean) this.f135589n.mo149098a(this, f135552X[12])).booleanValue();
    }

    @NotNull
    /* renamed from: J */
    public OverrideRenderingPolicy m147867J() {
        return (OverrideRenderingPolicy) this.f135553A.mo149098a(this, f135552X[25]);
    }

    @NotNull
    /* renamed from: K */
    public ParameterNameRenderingPolicy m147868K() {
        return (ParameterNameRenderingPolicy) this.f135556D.mo149098a(this, f135552X[28]);
    }

    /* renamed from: L */
    public boolean m147869L() {
        return ((Boolean) this.f135571S.mo149098a(this, f135552X[43])).booleanValue();
    }

    /* renamed from: M */
    public boolean m147870M() {
        return ((Boolean) this.f135573U.mo149098a(this, f135552X[45])).booleanValue();
    }

    @NotNull
    /* renamed from: N */
    public PropertyAccessorRenderingPolicy m147871N() {
        return (PropertyAccessorRenderingPolicy) this.f135559G.mo149098a(this, f135552X[31]);
    }

    /* renamed from: O */
    public boolean m147872O() {
        return ((Boolean) this.f135557E.mo149098a(this, f135552X[29])).booleanValue();
    }

    /* renamed from: P */
    public boolean m147873P() {
        return ((Boolean) this.f135558F.mo149098a(this, f135552X[30])).booleanValue();
    }

    /* renamed from: Q */
    public boolean m147874Q() {
        return ((Boolean) this.f135592q.mo149098a(this, f135552X[15])).booleanValue();
    }

    /* renamed from: R */
    public boolean m147875R() {
        return ((Boolean) this.f135567O.mo149098a(this, f135552X[39])).booleanValue();
    }

    /* renamed from: S */
    public boolean m147876S() {
        return ((Boolean) this.f135560H.mo149098a(this, f135552X[32])).booleanValue();
    }

    /* renamed from: T */
    public boolean m147877T() {
        return ((Boolean) this.f135591p.mo149098a(this, f135552X[14])).booleanValue();
    }

    /* renamed from: U */
    public boolean m147878U() {
        return ((Boolean) this.f135590o.mo149098a(this, f135552X[13])).booleanValue();
    }

    /* renamed from: V */
    public boolean m147879V() {
        return ((Boolean) this.f135593r.mo149098a(this, f135552X[16])).booleanValue();
    }

    /* renamed from: W */
    public boolean m147880W() {
        return ((Boolean) this.f135569Q.mo149098a(this, f135552X[41])).booleanValue();
    }

    /* renamed from: X */
    public boolean m147881X() {
        return ((Boolean) this.f135568P.mo149098a(this, f135552X[40])).booleanValue();
    }

    /* renamed from: Y */
    public boolean m147882Y() {
        return ((Boolean) this.f135601z.mo149098a(this, f135552X[24])).booleanValue();
    }

    /* renamed from: Z */
    public boolean m147883Z() {
        return ((Boolean) this.f135582g.mo149098a(this, f135552X[5])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: a */
    public void mo147773a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        C35645f0.m144276p(parameterNameRenderingPolicy, "<set-?>");
        this.f135556D.mo166424b(this, f135552X[28], parameterNameRenderingPolicy);
    }

    /* renamed from: a0 */
    public boolean m147884a0() {
        return ((Boolean) this.f135581f.mo149098a(this, f135552X[4])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: b */
    public boolean mo147777b() {
        return ((Boolean) this.f135588m.mo149098a(this, f135552X[11])).booleanValue();
    }

    @NotNull
    /* renamed from: b0 */
    public RenderingFormat m147885b0() {
        return (RenderingFormat) this.f135555C.mo149098a(this, f135552X[27]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    @NotNull
    /* renamed from: c */
    public Set<C36203c> mo147780c() {
        return (Set) this.f135563K.mo149098a(this, f135552X[35]);
    }

    @NotNull
    /* renamed from: c0 */
    public InterfaceC39210l<AbstractC36466d0, AbstractC36466d0> m147886c0() {
        return (InterfaceC39210l) this.f135599x.mo149098a(this, f135552X[22]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: d */
    public boolean mo147783d() {
        return ((Boolean) this.f135583h.mo149098a(this, f135552X[6])).booleanValue();
    }

    /* renamed from: d0 */
    public boolean m147887d0() {
        return ((Boolean) this.f135595t.mo149098a(this, f135552X[18])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    @NotNull
    /* renamed from: e */
    public AnnotationArgumentsRenderingPolicy mo147786e() {
        return (AnnotationArgumentsRenderingPolicy) this.f135565M.mo149098a(this, f135552X[37]);
    }

    /* renamed from: e0 */
    public boolean m147888e0() {
        return ((Boolean) this.f135586k.mo149098a(this, f135552X[9])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: f */
    public void mo147789f(@NotNull Set<C36203c> set) {
        C35645f0.m144276p(set, "<set-?>");
        this.f135563K.mo166424b(this, f135552X[35], set);
    }

    @NotNull
    /* renamed from: f0 */
    public DescriptorRenderer.InterfaceC36246b m147889f0() {
        return (DescriptorRenderer.InterfaceC36246b) this.f135554B.mo149098a(this, f135552X[26]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: g */
    public void mo147792g(@NotNull Set<? extends DescriptorRendererModifier> set) {
        C35645f0.m144276p(set, "<set-?>");
        this.f135580e.mo166424b(this, f135552X[3], set);
    }

    /* renamed from: g0 */
    public boolean m147890g0() {
        return ((Boolean) this.f135585j.mo149098a(this, f135552X[8])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: h */
    public void mo147795h(boolean z11) {
        this.f135585j.mo166424b(this, f135552X[8], Boolean.valueOf(z11));
    }

    /* renamed from: h0 */
    public boolean m147891h0() {
        return ((Boolean) this.f135578c.mo149098a(this, f135552X[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: i */
    public void mo147798i(boolean z11) {
        this.f135583h.mo166424b(this, f135552X[6], Boolean.valueOf(z11));
    }

    /* renamed from: i0 */
    public boolean m147892i0() {
        return ((Boolean) this.f135579d.mo149098a(this, f135552X[2])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: j */
    public void mo147801j(boolean z11) {
        this.f135597v.mo166424b(this, f135552X[20], Boolean.valueOf(z11));
    }

    /* renamed from: j0 */
    public boolean m147893j0() {
        return ((Boolean) this.f135587l.mo149098a(this, f135552X[10])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: k */
    public void mo147804k(boolean z11) {
        this.f135581f.mo166424b(this, f135552X[4], Boolean.valueOf(z11));
    }

    /* renamed from: k0 */
    public boolean m147894k0() {
        return ((Boolean) this.f135598w.mo149098a(this, f135552X[21])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: l */
    public void mo147807l(boolean z11) {
        this.f135578c.mo166424b(this, f135552X[1], Boolean.valueOf(z11));
    }

    /* renamed from: l0 */
    public boolean m147895l0() {
        return ((Boolean) this.f135597v.mo149098a(this, f135552X[20])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: m */
    public void mo147810m(boolean z11) {
        this.f135598w.mo166424b(this, f135552X[21], Boolean.valueOf(z11));
    }

    /* renamed from: m0 */
    public final boolean m147896m0() {
        return this.f135576a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: n */
    public void mo147813n(boolean z11) {
        this.f135557E.mo166424b(this, f135552X[29], Boolean.valueOf(z11));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: o */
    public void mo147816o(@NotNull RenderingFormat renderingFormat) {
        C35645f0.m144276p(renderingFormat, "<set-?>");
        this.f135555C.mo166424b(this, f135552X[27], renderingFormat);
    }

    /* renamed from: o0 */
    public final <T> InterfaceC41136f<DescriptorRendererOptionsImpl, T> m147898o0(T t11) {
        C41131a c41131a = C41131a.f149395a;
        return new C36251a(t11, this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: p */
    public void mo147819p(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        C35645f0.m144276p(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f135565M.mo166424b(this, f135552X[37], annotationArgumentsRenderingPolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: q */
    public void mo147822q(@NotNull InterfaceC36252a interfaceC36252a) {
        C35645f0.m144276p(interfaceC36252a, "<set-?>");
        this.f135577b.mo166424b(this, f135552X[0], interfaceC36252a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36253b
    /* renamed from: r */
    public void mo147825r(boolean z11) {
        this.f135558F.mo166424b(this, f135552X[30], Boolean.valueOf(z11));
    }

    @NotNull
    /* renamed from: s */
    public final DescriptorRendererOptionsImpl m147899s() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Field[] declaredFields = DescriptorRendererOptionsImpl.class.getDeclaredFields();
        C35645f0.m144275o(declaredFields, "this::class.java.declaredFields");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                AbstractC41133c abstractC41133c = obj instanceof AbstractC41133c ? (AbstractC41133c) obj : null;
                if (abstractC41133c != null) {
                    String name = field.getName();
                    C35645f0.m144275o(name, "field.name");
                    C36670g0.m149884J2(name, "is", false, 2, null);
                    InterfaceC35725d interfaceC35725dM144339d = C35661n0.m144339d(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C40592d.f148095f);
                    String name3 = field.getName();
                    C35645f0.m144275o(name3, "field.name");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.m147898o0(abstractC41133c.mo149098a(this, new PropertyReference1Impl(interfaceC35725dM144339d, name2, sb2.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    /* renamed from: t */
    public boolean m147900t() {
        return ((Boolean) this.f135594s.mo149098a(this, f135552X[17])).booleanValue();
    }

    /* renamed from: u */
    public boolean m147901u() {
        return ((Boolean) this.f135566N.mo149098a(this, f135552X[38])).booleanValue();
    }

    @Nullable
    /* renamed from: v */
    public InterfaceC39210l<InterfaceC35842c, Boolean> m147902v() {
        return (InterfaceC39210l) this.f135564L.mo149098a(this, f135552X[36]);
    }

    /* renamed from: w */
    public boolean m147903w() {
        return ((Boolean) this.f135574V.mo149098a(this, f135552X[46])).booleanValue();
    }

    /* renamed from: x */
    public boolean m147904x() {
        return ((Boolean) this.f135584i.mo149098a(this, f135552X[7])).booleanValue();
    }

    @NotNull
    /* renamed from: y */
    public InterfaceC36252a m147905y() {
        return (InterfaceC36252a) this.f135577b.mo149098a(this, f135552X[0]);
    }

    @Nullable
    /* renamed from: z */
    public InterfaceC39210l<InterfaceC35850b1, String> m147906z() {
        return (InterfaceC39210l) this.f135600y.mo149098a(this, f135552X[23]);
    }

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f135578c = m147898o0(bool);
        this.f135579d = m147898o0(bool);
        this.f135580e = m147898o0(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f135581f = m147898o0(bool2);
        this.f135582g = m147898o0(bool2);
        this.f135583h = m147898o0(bool2);
        this.f135584i = m147898o0(bool2);
        this.f135585j = m147898o0(bool2);
        this.f135586k = m147898o0(bool);
        this.f135587l = m147898o0(bool2);
        this.f135588m = m147898o0(bool2);
        this.f135589n = m147898o0(bool2);
        this.f135590o = m147898o0(bool);
        this.f135591p = m147898o0(bool);
        this.f135592q = m147898o0(bool2);
        this.f135593r = m147898o0(bool2);
        this.f135594s = m147898o0(bool2);
        this.f135595t = m147898o0(bool2);
        this.f135596u = m147898o0(bool2);
        this.f135597v = m147898o0(bool2);
        this.f135598w = m147898o0(bool2);
        this.f135599x = m147898o0(new InterfaceC39210l<AbstractC36466d0, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$typeNormalizer$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final AbstractC36466d0 invoke(@NotNull AbstractC36466d0 it) {
                C35645f0.m144276p(it, "it");
                return it;
            }
        });
        this.f135600y = m147898o0(new InterfaceC39210l<InterfaceC35850b1, String>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$defaultParameterValueRenderer$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final String invoke(@NotNull InterfaceC35850b1 it) {
                C35645f0.m144276p(it, "it");
                return C35212b.f133044f;
            }
        });
        this.f135601z = m147898o0(bool);
        this.f135553A = m147898o0(OverrideRenderingPolicy.RENDER_OPEN);
        this.f135554B = m147898o0(DescriptorRenderer.InterfaceC36246b.a.f135545a);
        this.f135555C = m147898o0(RenderingFormat.PLAIN);
        this.f135556D = m147898o0(ParameterNameRenderingPolicy.ALL);
        this.f135557E = m147898o0(bool2);
        this.f135558F = m147898o0(bool2);
        this.f135559G = m147898o0(PropertyAccessorRenderingPolicy.DEBUG);
        this.f135560H = m147898o0(bool2);
        this.f135561I = m147898o0(bool2);
        this.f135562J = m147898o0(C35424v1.m143436k());
        this.f135563K = m147898o0(C36254c.f135606a.m147913a());
        this.f135564L = m147898o0(null);
        this.f135565M = m147898o0(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
        this.f135566N = m147898o0(bool2);
        this.f135567O = m147898o0(bool);
        this.f135568P = m147898o0(bool);
        this.f135569Q = m147898o0(bool2);
        this.f135570R = m147898o0(bool);
        this.f135571S = m147898o0(bool);
        this.f135572T = m147898o0(bool2);
        this.f135573U = m147898o0(bool2);
        this.f135574V = m147898o0(bool2);
        this.f135575W = m147898o0(bool);
    }

    /* renamed from: D */
    public boolean m147861D() {
        return InterfaceC36253b.a.m147911a(this);
    }

    /* renamed from: E */
    public boolean m147862E() {
        return InterfaceC36253b.a.m147912b(this);
    }
}
