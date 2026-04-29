package androidx.window.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.CheckResult;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.C35726e;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"BanUncheckedReflection"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ConsumerAdapter {

    @NotNull
    private final ClassLoader loader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConsumerHandler<T> implements InvocationHandler {

        @NotNull
        private final InterfaceC35725d<T> clazz;

        @NotNull
        private final InterfaceC39210l<T, C35487h2> consumer;

        /* JADX WARN: Multi-variable type inference failed */
        public ConsumerHandler(@NotNull InterfaceC35725d<T> clazz, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) {
            C35645f0.m144276p(clazz, "clazz");
            C35645f0.m144276p(consumer, "consumer");
            this.clazz = clazz;
            this.consumer = consumer;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        @NotNull
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(obj, "obj");
            C35645f0.m144276p(method, "method");
            if (isAccept(method, objArr)) {
                invokeAccept(C35726e.m144813a(this.clazz, objArr != null ? objArr[0] : null));
                return C35487h2.f133515a;
            }
            if (isEquals(method, objArr)) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if (isHashCode(method, objArr)) {
                return Integer.valueOf(this.consumer.hashCode());
            }
            if (isToString(method, objArr)) {
                return this.consumer.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }

        public final void invokeAccept(@NotNull T parameter) {
            C35645f0.m144276p(parameter, "parameter");
            this.consumer.invoke(parameter);
        }

        private final boolean isAccept(Method method, Object[] objArr) {
            if (C35645f0.m144267g(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                return true;
            }
            return false;
        }

        private final boolean isEquals(Method method, Object[] objArr) {
            if (C35645f0.m144267g(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return true;
            }
            return false;
        }

        private final boolean isHashCode(Method method, Object[] objArr) {
            if (C35645f0.m144267g(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return true;
            }
            return false;
        }

        private final boolean isToString(Method method, Object[] objArr) {
            if (C35645f0.m144267g(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Subscription {
        void dispose();
    }

    @CheckResult
    @NotNull
    public final <T> Subscription createSubscription(@NotNull final Object obj, @NotNull InterfaceC35725d<T> clazz, @NotNull String addMethodName, @NotNull String removeMethodName, @NotNull Activity activity, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(obj, "obj");
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(addMethodName, "addMethodName");
        C35645f0.m144276p(removeMethodName, "removeMethodName");
        C35645f0.m144276p(activity, "activity");
        C35645f0.m144276p(consumer, "consumer");
        final Object objBuildConsumer = buildConsumer(clazz, consumer);
        obj.getClass().getMethod(addMethodName, Activity.class, unsafeConsumerClass()).invoke(obj, activity, objBuildConsumer);
        final Method method = obj.getClass().getMethod(removeMethodName, unsafeConsumerClass());
        return new Subscription() { // from class: androidx.window.core.ConsumerAdapter.createSubscription.1
            @Override // androidx.window.core.ConsumerAdapter.Subscription
            public void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                method.invoke(obj, objBuildConsumer);
            }
        };
    }

    public ConsumerAdapter(@NotNull ClassLoader loader) {
        C35645f0.m144276p(loader, "loader");
        this.loader = loader;
    }

    private final <T> Object buildConsumer(InterfaceC35725d<T> interfaceC35725d, InterfaceC39210l<? super T, C35487h2> interfaceC39210l) throws IllegalArgumentException {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.loader, new Class[]{unsafeConsumerClass()}, new ConsumerHandler(interfaceC35725d, interfaceC39210l));
        C35645f0.m144275o(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        return objNewProxyInstance;
    }

    private final Class<?> unsafeConsumerClass() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.loader.loadClass(WindowExtensionsConstants.JAVA_CONSUMER);
        C35645f0.m144275o(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }

    public final <T> void addConsumer(@NotNull Object obj, @NotNull InterfaceC35725d<T> clazz, @NotNull String methodName, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(obj, "obj");
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(methodName, "methodName");
        C35645f0.m144276p(consumer, "consumer");
        obj.getClass().getMethod(methodName, unsafeConsumerClass()).invoke(obj, buildConsumer(clazz, consumer));
    }

    public final <T> void createConsumer(@NotNull Object obj, @NotNull InterfaceC35725d<T> clazz, @NotNull String addMethodName, @NotNull Activity activity, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(obj, "obj");
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(addMethodName, "addMethodName");
        C35645f0.m144276p(activity, "activity");
        C35645f0.m144276p(consumer, "consumer");
        obj.getClass().getMethod(addMethodName, Activity.class, unsafeConsumerClass()).invoke(obj, activity, buildConsumer(clazz, consumer));
    }

    @CheckResult
    @NotNull
    public final <T> Subscription createSubscriptionNoActivity(@NotNull final Object obj, @NotNull InterfaceC35725d<T> clazz, @NotNull String addMethodName, @NotNull String removeMethodName, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(obj, "obj");
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(addMethodName, "addMethodName");
        C35645f0.m144276p(removeMethodName, "removeMethodName");
        C35645f0.m144276p(consumer, "consumer");
        final Object objBuildConsumer = buildConsumer(clazz, consumer);
        obj.getClass().getMethod(addMethodName, unsafeConsumerClass()).invoke(obj, objBuildConsumer);
        final Method method = obj.getClass().getMethod(removeMethodName, unsafeConsumerClass());
        return new Subscription() { // from class: androidx.window.core.ConsumerAdapter.createSubscriptionNoActivity.1
            @Override // androidx.window.core.ConsumerAdapter.Subscription
            public void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                method.invoke(obj, objBuildConsumer);
            }
        };
    }

    @Nullable
    public final Class<?> consumerClassOrNull$window_release() {
        try {
            return unsafeConsumerClass();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @CheckResult
    @NotNull
    public final <T> Subscription createSubscription(@NotNull final Object obj, @NotNull InterfaceC35725d<T> clazz, @NotNull String addMethodName, @NotNull String removeMethodName, @NotNull Context context, @NotNull InterfaceC39210l<? super T, C35487h2> consumer) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(obj, "obj");
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(addMethodName, "addMethodName");
        C35645f0.m144276p(removeMethodName, "removeMethodName");
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(consumer, "consumer");
        final Object objBuildConsumer = buildConsumer(clazz, consumer);
        obj.getClass().getMethod(addMethodName, Context.class, unsafeConsumerClass()).invoke(obj, context, objBuildConsumer);
        final Method method = obj.getClass().getMethod(removeMethodName, unsafeConsumerClass());
        return new Subscription() { // from class: androidx.window.core.ConsumerAdapter.createSubscription.2
            @Override // androidx.window.core.ConsumerAdapter.Subscription
            public void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                method.invoke(obj, objBuildConsumer);
            }
        };
    }
}
