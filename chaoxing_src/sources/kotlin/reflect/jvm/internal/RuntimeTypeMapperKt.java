package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RuntimeTypeMapperKt {
    /* renamed from: b */
    public static final String m145069b(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        C35645f0.m144275o(parameterTypes, "parameterTypes");
        sb2.append(C35340a0.m142263vh(parameterTypes, "", "(", ")", 0, null, new InterfaceC39210l<Class<?>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.RuntimeTypeMapperKt$signature$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final CharSequence invoke(Class<?> it) {
                C35645f0.m144275o(it, "it");
                return ReflectClassUtilKt.m145793b(it);
            }
        }, 24, null));
        Class<?> returnType = method.getReturnType();
        C35645f0.m144275o(returnType, "returnType");
        sb2.append(ReflectClassUtilKt.m145793b(returnType));
        return sb2.toString();
    }
}
