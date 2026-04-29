package androidx.window.reflection;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionUtils.kt\nandroidx/window/reflection/ReflectionUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n12541#2,2:106\n*S KotlinDebug\n*F\n+ 1 ReflectionUtils.kt\nandroidx/window/reflection/ReflectionUtils\n*L\n97#1:106,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ReflectionUtils {

    @NotNull
    public static final ReflectionUtils INSTANCE = new ReflectionUtils();

    public final boolean doesReturn$window_release(@NotNull Method method, @NotNull InterfaceC35725d<?> clazz) {
        C35645f0.m144276p(method, "<this>");
        C35645f0.m144276p(clazz, "clazz");
        return doesReturn$window_release(method, C38917b.m158879e(clazz));
    }

    public final boolean isPublic$window_release(@NotNull Constructor<?> constructor) {
        C35645f0.m144276p(constructor, "<this>");
        return Modifier.isPublic(constructor.getModifiers());
    }

    @InterfaceC38930o
    public static final boolean validateReflection$window_release(@Nullable String str, @NotNull InterfaceC39199a<Boolean> block) {
        C35645f0.m144276p(block, "block");
        try {
            boolean zBooleanValue = block.invoke().booleanValue();
            if (zBooleanValue || str == null) {
                return zBooleanValue;
            }
            Log.e("ReflectionGuard", str);
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ClassNotFound: ");
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            Log.e("ReflectionGuard", sb2.toString());
            return false;
        } catch (NoSuchMethodException unused2) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("NoSuchMethod: ");
            if (str == null) {
                str = "";
            }
            sb3.append(str);
            Log.e("ReflectionGuard", sb3.toString());
            return false;
        }
    }

    public static /* synthetic */ boolean validateReflection$window_release$default(String str, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return validateReflection$window_release(str, interfaceC39199a);
    }

    public final boolean checkIsPresent$window_release(@NotNull InterfaceC39199a<? extends Class<?>> classLoader) {
        C35645f0.m144276p(classLoader, "classLoader");
        try {
            classLoader.invoke();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public final boolean doesReturn$window_release(@NotNull Method method, @NotNull Class<?> clazz) {
        C35645f0.m144276p(method, "<this>");
        C35645f0.m144276p(clazz, "clazz");
        return method.getReturnType().equals(clazz);
    }

    public final boolean isPublic$window_release(@NotNull Method method) {
        C35645f0.m144276p(method, "<this>");
        return Modifier.isPublic(method.getModifiers());
    }

    public final boolean validateImplementation$window_release(@NotNull final Class<?> implementation, @NotNull Class<?> requirements) throws SecurityException {
        C35645f0.m144276p(implementation, "implementation");
        C35645f0.m144276p(requirements, "requirements");
        Method[] methods = requirements.getMethods();
        C35645f0.m144275o(methods, "requirements.methods");
        for (final Method method : methods) {
            if (!validateReflection$window_release(implementation.getName() + '#' + method.getName() + " is not valid", new InterfaceC39199a<Boolean>() { // from class: androidx.window.reflection.ReflectionUtils$validateImplementation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
                @Override // q50.InterfaceC39199a
                @NotNull
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Boolean invoke() throws NoSuchMethodException, SecurityException {
                    boolean z11;
                    Class<?> cls = implementation;
                    String name = method.getName();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    Method implementedMethod = cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                    ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
                    C35645f0.m144275o(implementedMethod, "implementedMethod");
                    if (reflectionUtils.isPublic$window_release(implementedMethod)) {
                        Class<?> returnType = method.getReturnType();
                        C35645f0.m144275o(returnType, "it.returnType");
                        z11 = reflectionUtils.doesReturn$window_release(implementedMethod, returnType);
                    }
                    return Boolean.valueOf(z11);
                }
            })) {
                return false;
            }
        }
        return true;
    }

    private ReflectionUtils() {
    }
}
