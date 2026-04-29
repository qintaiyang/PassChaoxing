package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36121u;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {

    /* renamed from: n */
    @NotNull
    public static final BuiltinMethodsWithDifferentJvmName f134553n = new BuiltinMethodsWithDifferentJvmName();

    @Nullable
    /* renamed from: i */
    public final C36206f m145883i(@NotNull InterfaceC35955s0 functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        Map<String, C36206f> mapM145932j = SpecialGenericSignatures.f134570a.m145932j();
        String strM146673d = C36121u.m146673d(functionDescriptor);
        if (strM146673d == null) {
            return null;
        }
        return mapM145932j.get(strM146673d);
    }

    /* renamed from: j */
    public final boolean m145884j(@NotNull final InterfaceC35955s0 functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        return AbstractC35802g.m145178g0(functionDescriptor) && DescriptorUtilsKt.m148113f(functionDescriptor, false, new InterfaceC39210l<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName$isBuiltinFunctionWithDifferentNameInJvm$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull CallableMemberDescriptor it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(SpecialGenericSignatures.f134570a.m145932j().containsKey(C36121u.m146673d(functionDescriptor)));
            }
        }, 1, null) != null;
    }

    /* renamed from: k */
    public final boolean m145885k(@NotNull InterfaceC35955s0 interfaceC35955s0) {
        C35645f0.m144276p(interfaceC35955s0, "<this>");
        return C35645f0.m144267g(interfaceC35955s0.getName().m147338b(), "removeAt") && C35645f0.m144267g(C36121u.m146673d(interfaceC35955s0), SpecialGenericSignatures.f134570a.m145930h().m145937b());
    }
}
