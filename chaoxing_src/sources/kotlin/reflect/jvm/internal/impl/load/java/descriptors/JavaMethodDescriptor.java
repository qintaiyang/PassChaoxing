package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36270c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.util.OperatorChecks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JavaMethodDescriptor extends C35881d0 implements InterfaceC35992a {

    /* renamed from: G */
    public static final InterfaceC35834a.a<InterfaceC35850b1> f134632G = new C35990a();

    /* renamed from: H */
    public static final InterfaceC35834a.a<Boolean> f134633H = new C35991b();

    /* renamed from: I */
    public static final /* synthetic */ boolean f134634I = false;

    /* renamed from: E */
    public ParameterNamesStatus f134635E;

    /* renamed from: F */
    public final boolean f134636F;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ParameterNamesStatus {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        private static /* synthetic */ void $$$reportNull$$$0(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", C40592d.f148095f));
        }

        @NotNull
        public static ParameterNamesStatus get(boolean z11, boolean z12) {
            ParameterNamesStatus parameterNamesStatus = z11 ? z12 ? STABLE_SYNTHESIZED : STABLE_DECLARED : z12 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            if (parameterNamesStatus == null) {
                $$$reportNull$$$0(0);
            }
            return parameterNamesStatus;
        }

        ParameterNamesStatus(boolean z11, boolean z12) {
            this.isStable = z11;
            this.isSynthesized = z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor$a */
    public static class C35990a implements InterfaceC35834a.a<InterfaceC35850b1> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor$b */
    public static class C35991b implements InterfaceC35834a.a<Boolean> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaMethodDescriptor(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35955s0 interfaceC35955s0, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull CallableMemberDescriptor.Kind kind, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z11) {
        super(interfaceC35911k, interfaceC35955s0, interfaceC35844e, c36206f, kind, interfaceC35957t0);
        if (interfaceC35911k == null) {
            m145997p(0);
        }
        if (interfaceC35844e == null) {
            m145997p(1);
        }
        if (c36206f == null) {
            m145997p(2);
        }
        if (kind == null) {
            m145997p(3);
        }
        if (interfaceC35957t0 == null) {
            m145997p(4);
        }
        this.f134635E = null;
        this.f134636F = z11;
    }

    @NotNull
    /* renamed from: l1 */
    public static JavaMethodDescriptor m145996l1(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35844e interfaceC35844e, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z11) {
        if (interfaceC35911k == null) {
            m145997p(5);
        }
        if (interfaceC35844e == null) {
            m145997p(6);
        }
        if (c36206f == null) {
            m145997p(7);
        }
        if (interfaceC35957t0 == null) {
            m145997p(8);
        }
        return new JavaMethodDescriptor(interfaceC35911k, null, interfaceC35844e, c36206f, CallableMemberDescriptor.Kind.DECLARATION, interfaceC35957t0, z11);
    }

    /* renamed from: p */
    private static /* synthetic */ void m145997p(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 21) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 13) {
            objArr[1] = "initialize";
        } else if (i11 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    /* renamed from: M0 */
    public boolean mo145613M0() {
        return this.f134635E.isStable;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0
    @NotNull
    /* renamed from: k1 */
    public C35881d0 mo145535k1(@Nullable InterfaceC35926r0 interfaceC35926r0, @Nullable InterfaceC35926r0 interfaceC35926r02, @NotNull List<InterfaceC35926r0> list, @NotNull List<? extends InterfaceC35967y0> list2, @NotNull List<InterfaceC35850b1> list3, @Nullable AbstractC36466d0 abstractC36466d0, @Nullable Modality modality, @NotNull AbstractC35954s abstractC35954s, @Nullable Map<? extends InterfaceC35834a.a<?>, ?> map) {
        if (list == null) {
            m145997p(9);
        }
        if (list2 == null) {
            m145997p(10);
        }
        if (list3 == null) {
            m145997p(11);
        }
        if (abstractC35954s == null) {
            m145997p(12);
        }
        C35881d0 c35881d0Mo145535k1 = super.mo145535k1(interfaceC35926r0, interfaceC35926r02, list, list2, list3, abstractC36466d0, modality, abstractC35954s, map);
        m145627b1(OperatorChecks.f136160a.m149087a(c35881d0Mo145535k1).m149093a());
        if (c35881d0Mo145535k1 == null) {
            m145997p(13);
        }
        return c35881d0Mo145535k1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: m1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo494H0(@NotNull InterfaceC35911k interfaceC35911k, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e interfaceC35844e, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (interfaceC35911k == null) {
            m145997p(14);
        }
        if (kind == null) {
            m145997p(15);
        }
        if (interfaceC35844e == null) {
            m145997p(16);
        }
        if (interfaceC35957t0 == null) {
            m145997p(17);
        }
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) interfaceC35962w;
        if (c36206f == null) {
            c36206f = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(interfaceC35911k, interfaceC35955s0, interfaceC35844e, c36206f, kind, interfaceC35957t0, this.f134636F);
        javaMethodDescriptor.m146001o1(mo145613M0(), mo145384o0());
        return javaMethodDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35992a
    @NotNull
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo145998l0(@Nullable AbstractC36466d0 abstractC36466d0, @NotNull List<AbstractC36466d0> list, @NotNull AbstractC36466d0 abstractC36466d02, @Nullable Pair<InterfaceC35834a.a<?>, ?> pair) {
        if (list == null) {
            m145997p(19);
        }
        if (abstractC36466d02 == null) {
            m145997p(20);
        }
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) mo145536o().mo145676n(C35998g.m146009a(list, mo145382g(), this)).mo145670h(abstractC36466d02).mo145664b(abstractC36466d0 == null ? null : C36270c.m147994i(this, abstractC36466d0, InterfaceC35844e.f134204w0.m145396b())).mo145675m().mo145669g().build();
        if (pair != null) {
            javaMethodDescriptor.m145616Q0(pair.getFirst(), pair.getSecond());
        }
        if (javaMethodDescriptor == null) {
            m145997p(21);
        }
        return javaMethodDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    /* renamed from: o0 */
    public boolean mo145384o0() {
        return this.f134635E.isSynthesized;
    }

    /* renamed from: o1 */
    public void m146001o1(boolean z11, boolean z12) {
        this.f134635E = ParameterNamesStatus.get(z11, z12);
    }
}
