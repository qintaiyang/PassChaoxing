package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nspecialBuiltinMembers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 specialBuiltinMembers.kt\norg/jetbrains/kotlin/load/java/BuiltinMethodsWithSpecialGenericSignature\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures {

    /* renamed from: n */
    @NotNull
    public static final BuiltinMethodsWithSpecialGenericSignature f134554n = new BuiltinMethodsWithSpecialGenericSignature();

    @InterfaceC38930o
    @Nullable
    /* renamed from: k */
    public static final InterfaceC35962w m145887k(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = f134554n;
        C36206f name = functionDescriptor.getName();
        C35645f0.m144275o(name, "functionDescriptor.name");
        if (builtinMethodsWithSpecialGenericSignature.m145890l(name)) {
            return (InterfaceC35962w) DescriptorUtilsKt.m148113f(functionDescriptor, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature$getOverriddenBuiltinFunctionWithErasedValueParametersInJava$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.valueOf(BuiltinMethodsWithSpecialGenericSignature.f134554n.m145889j(it));
                }
            }, 1, null);
        }
        return null;
    }

    @InterfaceC38930o
    @Nullable
    /* renamed from: m */
    public static final SpecialGenericSignatures.SpecialSignatureInfo m145888m(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM148113f;
        String strM146673d;
        C35645f0.m144276p(callableMemberDescriptor, "<this>");
        SpecialGenericSignatures.C35980a c35980a = SpecialGenericSignatures.f134570a;
        if (!c35980a.m145926d().contains(callableMemberDescriptor.getName()) || (callableMemberDescriptorM148113f = DescriptorUtilsKt.m148113f(callableMemberDescriptor, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature$getSpecialSignatureInfo$builtinSignature$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf((it instanceof InterfaceC35962w) && BuiltinMethodsWithSpecialGenericSignature.f134554n.m145889j(it));
            }
        }, 1, null)) == null || (strM146673d = C36121u.m146673d(callableMemberDescriptorM148113f)) == null) {
            return null;
        }
        return c35980a.m145934l(strM146673d);
    }

    /* renamed from: j */
    public final boolean m145889j(CallableMemberDescriptor callableMemberDescriptor) {
        return C35411r0.m143284a2(SpecialGenericSignatures.f134570a.m145927e(), C36121u.m146673d(callableMemberDescriptor));
    }

    /* renamed from: l */
    public final boolean m145890l(@NotNull C36206f c36206f) {
        C35645f0.m144276p(c36206f, "<this>");
        return SpecialGenericSignatures.f134570a.m145926d().contains(c36206f);
    }
}
