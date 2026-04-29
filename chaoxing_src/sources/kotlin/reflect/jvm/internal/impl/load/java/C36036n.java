package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35994c;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractC36111k;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36036n implements ExternalOverridabilityCondition {

    /* renamed from: a */
    @NotNull
    public static final a f134824a = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: a */
        public final boolean m146308a(@NotNull InterfaceC35834a superDescriptor, @NotNull InterfaceC35834a subDescriptor) {
            C35645f0.m144276p(superDescriptor, "superDescriptor");
            C35645f0.m144276p(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof InterfaceC35962w)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.mo145382g().size();
                InterfaceC35962w interfaceC35962w = (InterfaceC35962w) superDescriptor;
                interfaceC35962w.mo145382g().size();
                List<InterfaceC35850b1> listMo145382g = javaMethodDescriptor.mo145348a().mo145382g();
                C35645f0.m144275o(listMo145382g, "subDescriptor.original.valueParameters");
                List<InterfaceC35850b1> listMo145382g2 = interfaceC35962w.mo145348a().mo145382g();
                C35645f0.m144275o(listMo145382g2, "superDescriptor.original.valueParameters");
                for (Pair pair : C35411r0.m143358o6(listMo145382g, listMo145382g2)) {
                    InterfaceC35850b1 subParameter = (InterfaceC35850b1) pair.component1();
                    InterfaceC35850b1 superParameter = (InterfaceC35850b1) pair.component2();
                    C35645f0.m144275o(subParameter, "subParameter");
                    boolean z11 = m146310c((InterfaceC35962w) subDescriptor, subParameter) instanceof AbstractC36111k.d;
                    C35645f0.m144275o(superParameter, "superParameter");
                    if (z11 != (m146310c(interfaceC35962w, superParameter) instanceof AbstractC36111k.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m146309b(InterfaceC35962w interfaceC35962w) {
            InterfaceC35854d interfaceC35854d;
            if (interfaceC35962w.mo145382g().size() != 1) {
                return false;
            }
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35962w.mo468b();
            InterfaceC35854d interfaceC35854d2 = null;
            if (interfaceC35911kMo468b instanceof InterfaceC35854d) {
                interfaceC35854d = (InterfaceC35854d) interfaceC35911kMo468b;
            } else {
                interfaceC35854d = null;
            }
            if (interfaceC35854d == null) {
                return false;
            }
            List<InterfaceC35850b1> listMo145382g = interfaceC35962w.mo145382g();
            C35645f0.m144275o(listMo145382g, "f.valueParameters");
            InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC35850b1) C35411r0.m143347m5(listMo145382g)).getType().mo148013J0().mo486c();
            if (interfaceC35860fMo486c instanceof InterfaceC35854d) {
                interfaceC35854d2 = (InterfaceC35854d) interfaceC35860fMo486c;
            }
            if (interfaceC35854d2 == null || !AbstractC35802g.m145189r0(interfaceC35854d) || !C35645f0.m144267g(DescriptorUtilsKt.m148119l(interfaceC35854d), DescriptorUtilsKt.m148119l(interfaceC35854d2))) {
                return false;
            }
            return true;
        }

        /* renamed from: c */
        public final AbstractC36111k m146310c(InterfaceC35962w interfaceC35962w, InterfaceC35850b1 interfaceC35850b1) {
            if (!C36121u.m146674e(interfaceC35962w) && !m146309b(interfaceC35962w)) {
                AbstractC36466d0 type = interfaceC35850b1.getType();
                C35645f0.m144275o(type, "valueParameterDescriptor.type");
                return C36121u.m146676g(type);
            }
            AbstractC36466d0 type2 = interfaceC35850b1.getType();
            C35645f0.m144275o(type2, "valueParameterDescriptor.type");
            return C36121u.m146676g(TypeUtilsKt.m149028w(type2));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: a */
    public ExternalOverridabilityCondition.Contract mo145894a() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: b */
    public ExternalOverridabilityCondition.Result mo145895b(@NotNull InterfaceC35834a superDescriptor, @NotNull InterfaceC35834a subDescriptor, @Nullable InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(superDescriptor, "superDescriptor");
        C35645f0.m144276p(subDescriptor, "subDescriptor");
        return m146307c(superDescriptor, subDescriptor, interfaceC35854d) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : f134824a.m146308a(superDescriptor, subDescriptor) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }

    /* renamed from: c */
    public final boolean m146307c(InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2, InterfaceC35854d interfaceC35854d) {
        if ((interfaceC35834a instanceof CallableMemberDescriptor) && (interfaceC35834a2 instanceof InterfaceC35962w) && !AbstractC35802g.m145178g0(interfaceC35834a2)) {
            BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f134554n;
            InterfaceC35962w interfaceC35962w = (InterfaceC35962w) interfaceC35834a2;
            C36206f name = interfaceC35962w.getName();
            C35645f0.m144275o(name, "subDescriptor.name");
            if (!builtinMethodsWithSpecialGenericSignature.m145890l(name)) {
                SpecialGenericSignatures.C35980a c35980a = SpecialGenericSignatures.f134570a;
                C36206f name2 = interfaceC35962w.getName();
                C35645f0.m144275o(name2, "subDescriptor.name");
                if (!c35980a.m145933k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorM145911e = SpecialBuiltinMembers.m145911e((CallableMemberDescriptor) interfaceC35834a);
            boolean z11 = interfaceC35834a instanceof InterfaceC35962w;
            InterfaceC35962w interfaceC35962w2 = z11 ? (InterfaceC35962w) interfaceC35834a : null;
            if (!(interfaceC35962w2 != null && interfaceC35962w.mo145611E0() == interfaceC35962w2.mo145611E0()) && (callableMemberDescriptorM145911e == null || !interfaceC35962w.mo145611E0())) {
                return true;
            }
            if ((interfaceC35854d instanceof InterfaceC35994c) && interfaceC35962w.mo145632y0() == null && callableMemberDescriptorM145911e != null && !SpecialBuiltinMembers.m145912f(interfaceC35854d, callableMemberDescriptorM145911e)) {
                if ((callableMemberDescriptorM145911e instanceof InterfaceC35962w) && z11 && BuiltinMethodsWithSpecialGenericSignature.m145887k((InterfaceC35962w) callableMemberDescriptorM145911e) != null) {
                    String strM146672c = C36121u.m146672c(interfaceC35962w, false, false, 2, null);
                    InterfaceC35962w interfaceC35962wMo145348a = ((InterfaceC35962w) interfaceC35834a).mo145348a();
                    C35645f0.m144275o(interfaceC35962wMo145348a, "superDescriptor.original");
                    if (C35645f0.m144267g(strM146672c, C36121u.m146672c(interfaceC35962wMo145348a, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
