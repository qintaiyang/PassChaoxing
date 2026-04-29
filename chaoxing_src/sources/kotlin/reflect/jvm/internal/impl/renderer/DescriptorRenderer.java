package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.InterfaceC36252a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DescriptorRenderer {

    /* renamed from: a */
    @NotNull
    public static final C36245a f135533a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135534b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135535c;

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135536d;

    /* renamed from: e */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135537e;

    /* renamed from: f */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135538f;

    /* renamed from: g */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135539g;

    /* renamed from: h */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135540h;

    /* renamed from: i */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135541i;

    /* renamed from: j */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135542j;

    /* renamed from: k */
    @InterfaceC38922g
    @NotNull
    public static final DescriptorRenderer f135543k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$a */
    public static final class C36245a {
        public /* synthetic */ C36245a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$a$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f135544a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f135544a = iArr;
            }
        }

        public C36245a() {
        }

        @NotNull
        /* renamed from: a */
        public final String m147690a(@NotNull InterfaceC35863g classifier) {
            C35645f0.m144276p(classifier, "classifier");
            if (classifier instanceof InterfaceC35965x0) {
                return "typealias";
            }
            if (!(classifier instanceof InterfaceC35854d)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            InterfaceC35854d interfaceC35854d = (InterfaceC35854d) classifier;
            if (interfaceC35854d.mo475m0()) {
                return "companion object";
            }
            switch (a.f135544a[interfaceC35854d.mo470h().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        /* renamed from: b */
        public final DescriptorRenderer m147691b(@NotNull InterfaceC39210l<? super InterfaceC36253b, C35487h2> changeOptions) {
            C35645f0.m144276p(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.m147897n0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$b */
    public interface InterfaceC36246b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$b$a */
        public static final class a implements InterfaceC36246b {

            /* renamed from: a */
            @NotNull
            public static final a f135545a = new a();

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.InterfaceC36246b
            /* renamed from: a */
            public void mo147692a(int i11, @NotNull StringBuilder builder) {
                C35645f0.m144276p(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.InterfaceC36246b
            /* renamed from: b */
            public void mo147693b(int i11, @NotNull StringBuilder builder) {
                C35645f0.m144276p(builder, "builder");
                builder.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.InterfaceC36246b
            /* renamed from: c */
            public void mo147694c(@NotNull InterfaceC35850b1 parameter, int i11, int i12, @NotNull StringBuilder builder) {
                C35645f0.m144276p(parameter, "parameter");
                C35645f0.m144276p(builder, "builder");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.InterfaceC36246b
            /* renamed from: d */
            public void mo147695d(@NotNull InterfaceC35850b1 parameter, int i11, int i12, @NotNull StringBuilder builder) {
                C35645f0.m144276p(parameter, "parameter");
                C35645f0.m144276p(builder, "builder");
                if (i11 != i12 - 1) {
                    builder.append(", ");
                }
            }
        }

        /* renamed from: a */
        void mo147692a(int i11, @NotNull StringBuilder sb2);

        /* renamed from: b */
        void mo147693b(int i11, @NotNull StringBuilder sb2);

        /* renamed from: c */
        void mo147694c(@NotNull InterfaceC35850b1 interfaceC35850b1, int i11, int i12, @NotNull StringBuilder sb2);

        /* renamed from: d */
        void mo147695d(@NotNull InterfaceC35850b1 interfaceC35850b1, int i11, int i12, @NotNull StringBuilder sb2);
    }

    @NotNull
    /* renamed from: s */
    public abstract String mo147683s(@NotNull InterfaceC35911k interfaceC35911k);

    @NotNull
    /* renamed from: t */
    public abstract String mo147684t(@NotNull InterfaceC35842c interfaceC35842c, @Nullable AnnotationUseSiteTarget annotationUseSiteTarget);

    @NotNull
    /* renamed from: v */
    public abstract String mo147685v(@NotNull String str, @NotNull String str2, @NotNull AbstractC35802g abstractC35802g);

    @NotNull
    /* renamed from: w */
    public abstract String mo147686w(@NotNull C36204d c36204d);

    @NotNull
    /* renamed from: x */
    public abstract String mo147687x(@NotNull C36206f c36206f, boolean z11);

    @NotNull
    /* renamed from: y */
    public abstract String mo147688y(@NotNull AbstractC36466d0 abstractC36466d0);

    @NotNull
    /* renamed from: z */
    public abstract String mo147689z(@NotNull InterfaceC36437c1 interfaceC36437c1);

    static {
        C36245a c36245a = new C36245a(null);
        f135533a = c36245a;
        f135534b = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITH_MODIFIERS$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147807l(false);
            }
        });
        f135535c = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147807l(false);
                withOptions.mo147792g(C35424v1.m143436k());
            }
        });
        f135536d = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITHOUT_SUPERTYPES$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147807l(false);
                withOptions.mo147792g(C35424v1.m143436k());
                withOptions.mo147810m(true);
            }
        });
        f135537e = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$COMPACT_WITH_SHORT_TYPES$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147792g(C35424v1.m143436k());
                withOptions.mo147822q(InterfaceC36252a.b.f135604a);
                withOptions.mo147773a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
            }
        });
        f135538f = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147807l(false);
                withOptions.mo147792g(C35424v1.m143436k());
                withOptions.mo147822q(InterfaceC36252a.b.f135604a);
                withOptions.mo147801j(true);
                withOptions.mo147773a(ParameterNameRenderingPolicy.NONE);
                withOptions.mo147813n(true);
                withOptions.mo147825r(true);
                withOptions.mo147810m(true);
                withOptions.mo147804k(true);
            }
        });
        f135539g = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147792g(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
            }
        });
        f135540h = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147792g(DescriptorRendererModifier.ALL);
            }
        });
        f135541i = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$SHORT_NAMES_IN_TYPES$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147822q(InterfaceC36252a.b.f135604a);
                withOptions.mo147773a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
            }
        });
        f135542j = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$DEBUG_TEXT$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147798i(true);
                withOptions.mo147822q(InterfaceC36252a.a.f135603a);
                withOptions.mo147792g(DescriptorRendererModifier.ALL);
            }
        });
        f135543k = c36245a.m147691b(new InterfaceC39210l<InterfaceC36253b, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$Companion$HTML$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(InterfaceC36253b interfaceC36253b) {
                invoke2(interfaceC36253b);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC36253b withOptions) {
                C35645f0.m144276p(withOptions, "$this$withOptions");
                withOptions.mo147816o(RenderingFormat.HTML);
                withOptions.mo147792g(DescriptorRendererModifier.ALL);
            }
        });
    }

    /* renamed from: u */
    public static /* synthetic */ String m147681u(DescriptorRenderer descriptorRenderer, InterfaceC35842c interfaceC35842c, AnnotationUseSiteTarget annotationUseSiteTarget, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i11 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer.mo147684t(interfaceC35842c, annotationUseSiteTarget);
    }

    @NotNull
    /* renamed from: A */
    public final DescriptorRenderer m147682A(@NotNull InterfaceC39210l<? super InterfaceC36253b, C35487h2> changeOptions) {
        C35645f0.m144276p(changeOptions, "changeOptions");
        C35645f0.m144274n(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplM147899s = ((DescriptorRendererImpl) this).m147799i0().m147899s();
        changeOptions.invoke(descriptorRendererOptionsImplM147899s);
        descriptorRendererOptionsImplM147899s.m147897n0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplM147899s);
    }
}
