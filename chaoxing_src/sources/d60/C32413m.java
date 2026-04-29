package d60;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32413m {

    /* renamed from: a */
    @NotNull
    public static final C32413m f125421a = new C32413m();

    @NotNull
    /* renamed from: a */
    public final String m132054a(@NotNull Constructor<?> constructor) {
        C35645f0.m144276p(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        C35645f0.m144275o(parameterTypes, "constructor.parameterTypes");
        for (Class<?> parameterType : parameterTypes) {
            C35645f0.m144275o(parameterType, "parameterType");
            sb2.append(ReflectClassUtilKt.m145793b(parameterType));
        }
        sb2.append(")V");
        String string = sb2.toString();
        C35645f0.m144275o(string, "sb.toString()");
        return string;
    }

    @NotNull
    /* renamed from: b */
    public final String m132055b(@NotNull Field field) {
        C35645f0.m144276p(field, "field");
        Class<?> type = field.getType();
        C35645f0.m144275o(type, "field.type");
        return ReflectClassUtilKt.m145793b(type);
    }

    @NotNull
    /* renamed from: c */
    public final String m132056c(@NotNull Method method) {
        C35645f0.m144276p(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        C35645f0.m144275o(parameterTypes, "method.parameterTypes");
        for (Class<?> parameterType : parameterTypes) {
            C35645f0.m144275o(parameterType, "parameterType");
            sb2.append(ReflectClassUtilKt.m145793b(parameterType));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        C35645f0.m144275o(returnType, "method.returnType");
        sb2.append(ReflectClassUtilKt.m145793b(returnType));
        String string = sb2.toString();
        C35645f0.m144275o(string, "sb.toString()");
        return string;
    }
}
