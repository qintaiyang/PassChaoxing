package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nErasedOverridabilityCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,63:1\n1229#2,2:64\n*S KotlinDebug\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n*L\n44#1:64,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition$a */
    public /* synthetic */ class C35977a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134556a;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f134556a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: a */
    public ExternalOverridabilityCondition.Contract mo145894a() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: b */
    public ExternalOverridabilityCondition.Result mo145895b(@NotNull InterfaceC35834a superDescriptor, @NotNull InterfaceC35834a subDescriptor, @Nullable InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(superDescriptor, "superDescriptor");
        C35645f0.m144276p(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List<InterfaceC35967y0> typeParameters = javaMethodDescriptor.getTypeParameters();
            C35645f0.m144275o(typeParameters, "subDescriptor.typeParameters");
            if (typeParameters.isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfoM147960w = OverridingUtil.m147960w(superDescriptor, subDescriptor);
                if ((overrideCompatibilityInfoM147960w != null ? overrideCompatibilityInfoM147960w.m147974c() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List<InterfaceC35850b1> listMo145382g = javaMethodDescriptor.mo145382g();
                C35645f0.m144275o(listMo145382g, "subDescriptor.valueParameters");
                InterfaceC36625m interfaceC36625mM149353N1 = SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(listMo145382g), new InterfaceC39210l<InterfaceC35850b1, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition$isOverridable$signatureTypes$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final AbstractC36466d0 invoke(InterfaceC35850b1 interfaceC35850b1) {
                        return interfaceC35850b1.getType();
                    }
                });
                AbstractC36466d0 returnType = javaMethodDescriptor.getReturnType();
                C35645f0.m144273m(returnType);
                InterfaceC36625m interfaceC36625mM149374S2 = SequencesKt___SequencesKt.m149374S2(interfaceC36625mM149353N1, returnType);
                InterfaceC35926r0 interfaceC35926r0Mo145383g0 = javaMethodDescriptor.mo145383g0();
                for (AbstractC36466d0 abstractC36466d0 : SequencesKt___SequencesKt.m149370R2(interfaceC36625mM149374S2, C35381h0.m142543R(interfaceC35926r0Mo145383g0 != null ? interfaceC35926r0Mo145383g0.getType() : null))) {
                    if (!abstractC36466d0.mo148011H0().isEmpty() && !(abstractC36466d0.mo148888M0() instanceof RawTypeImpl)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                }
                InterfaceC35834a interfaceC35834aMo145415c = superDescriptor.mo145415c(new RawSubstitution(null, 1, null).m148896c());
                if (interfaceC35834aMo145415c == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if (interfaceC35834aMo145415c instanceof InterfaceC35955s0) {
                    InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) interfaceC35834aMo145415c;
                    List<InterfaceC35967y0> typeParameters2 = interfaceC35955s0.getTypeParameters();
                    C35645f0.m144275o(typeParameters2, "erasedSuper.typeParameters");
                    if (!typeParameters2.isEmpty()) {
                        interfaceC35834aMo145415c = interfaceC35955s0.mo145536o().mo145673k(C35381h0.m142535J()).build();
                        C35645f0.m144273m(interfaceC35834aMo145415c);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result resultM147974c = OverridingUtil.f135613f.m147966F(interfaceC35834aMo145415c, subDescriptor, false).m147974c();
                C35645f0.m144275o(resultM147974c, "DEFAULT.isOverridableByW…Descriptor, false).result");
                return C35977a.f134556a[resultM147974c.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
