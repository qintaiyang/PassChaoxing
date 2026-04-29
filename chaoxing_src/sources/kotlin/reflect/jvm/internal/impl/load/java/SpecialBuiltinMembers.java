package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35918n0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC35994c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.checker.C36461s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nspecialBuiltinMembers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 specialBuiltinMembers.kt\norg/jetbrains/kotlin/load/java/SpecialBuiltinMembers\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
@InterfaceC38925j(name = "SpecialBuiltinMembers")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SpecialBuiltinMembers {
    /* renamed from: a */
    public static final boolean m145907a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        return m145910d(callableMemberDescriptor) != null;
    }

    @Nullable
    /* renamed from: b */
    public static final String m145908b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM148126s;
        C36206f c36206fM145883i;
        C35645f0.m144276p(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorM145909c = m145909c(callableMemberDescriptor);
        if (callableMemberDescriptorM145909c != null && (callableMemberDescriptorM148126s = DescriptorUtilsKt.m148126s(callableMemberDescriptorM145909c)) != null) {
            if (callableMemberDescriptorM148126s instanceof InterfaceC35920o0) {
                return ClassicBuiltinSpecialProperties.f134555a.m145891a(callableMemberDescriptorM148126s);
            }
            if ((callableMemberDescriptorM148126s instanceof InterfaceC35955s0) && (c36206fM145883i = BuiltinMethodsWithDifferentJvmName.f134553n.m145883i((InterfaceC35955s0) callableMemberDescriptorM148126s)) != null) {
                return c36206fM145883i.m147338b();
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public static final <T extends CallableMemberDescriptor> T m145910d(@NotNull T t11) {
        C35645f0.m144276p(t11, "<this>");
        if (!SpecialGenericSignatures.f134570a.m145929g().contains(t11.getName()) && !C35983c.f134593a.m145953d().contains(DescriptorUtilsKt.m148126s(t11).getName())) {
            return null;
        }
        if (t11 instanceof InterfaceC35920o0 ? true : t11 instanceof InterfaceC35918n0) {
            return (T) DescriptorUtilsKt.m148113f(t11, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.valueOf(ClassicBuiltinSpecialProperties.f134555a.m145892b(DescriptorUtilsKt.m148126s(it)));
                }
            }, 1, null);
        }
        if (t11 instanceof InterfaceC35955s0) {
            return (T) DescriptorUtilsKt.m148113f(t11, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$2
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.valueOf(BuiltinMethodsWithDifferentJvmName.f134553n.m145884j((InterfaceC35955s0) it));
                }
            }, 1, null);
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static final <T extends CallableMemberDescriptor> T m145911e(@NotNull T t11) {
        C35645f0.m144276p(t11, "<this>");
        T t12 = (T) m145910d(t11);
        if (t12 != null) {
            return t12;
        }
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f134554n;
        C36206f name = t11.getName();
        C35645f0.m144275o(name, "name");
        if (builtinMethodsWithSpecialGenericSignature.m145890l(name)) {
            return (T) DescriptorUtilsKt.m148113f(t11, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenSpecialBuiltin$2
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.valueOf(AbstractC35802g.m145178g0(it) && BuiltinMethodsWithSpecialGenericSignature.m145888m(it) != null);
                }
            }, 1, null);
        }
        return null;
    }

    /* renamed from: f */
    public static final boolean m145912f(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35834a specialCallableDescriptor) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        C35645f0.m144276p(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC35911k interfaceC35911kMo468b = specialCallableDescriptor.mo468b();
        C35645f0.m144274n(interfaceC35911kMo468b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC36484j0 abstractC36484j0Mo145407u = ((InterfaceC35854d) interfaceC35911kMo468b).mo145407u();
        C35645f0.m144275o(abstractC36484j0Mo145407u, "specialCallableDescripto…ssDescriptor).defaultType");
        for (InterfaceC35854d interfaceC35854dM148100s = C36302d.m148100s(interfaceC35854d); interfaceC35854dM148100s != null; interfaceC35854dM148100s = C36302d.m148100s(interfaceC35854dM148100s)) {
            if (!(interfaceC35854dM148100s instanceof InterfaceC35994c) && C36461s.m148876b(interfaceC35854dM148100s.mo145407u(), abstractC36484j0Mo145407u) != null) {
                return !AbstractC35802g.m145178g0(interfaceC35854dM148100s);
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final boolean m145913g(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        return DescriptorUtilsKt.m148126s(callableMemberDescriptor).mo468b() instanceof InterfaceC35994c;
    }

    /* renamed from: h */
    public static final boolean m145914h(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        return m145913g(callableMemberDescriptor) || AbstractC35802g.m145178g0(callableMemberDescriptor);
    }

    /* renamed from: c */
    public static final CallableMemberDescriptor m145909c(CallableMemberDescriptor callableMemberDescriptor) {
        if (AbstractC35802g.m145178g0(callableMemberDescriptor)) {
            return m145910d(callableMemberDescriptor);
        }
        return null;
    }
}
