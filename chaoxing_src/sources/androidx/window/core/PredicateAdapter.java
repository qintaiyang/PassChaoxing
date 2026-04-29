package androidx.window.core;

import android.annotation.SuppressLint;
import android.util.Pair;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.reflect.C35726e;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"BanUncheckedReflection"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PredicateAdapter {

    @NotNull
    private final ClassLoader loader;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseHandler<T> implements InvocationHandler {

        @NotNull
        private final InterfaceC35725d<T> clazz;

        public abstract boolean invokeTest(@NotNull Object obj, @NotNull T t11);

        public BaseHandler(@NotNull InterfaceC35725d<T> clazz) {
            C35645f0.m144276p(clazz, "clazz");
            this.clazz = clazz;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        @NotNull
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(obj, "obj");
            C35645f0.m144276p(method, "method");
            if (isTest(method, objArr)) {
                return Boolean.valueOf(invokeTest(obj, C35726e.m144813a(this.clazz, objArr != null ? objArr[0] : null)));
            }
            if (isEquals(method, objArr)) {
                Object obj2 = objArr != null ? objArr[0] : null;
                C35645f0.m144273m(obj2);
                return Boolean.valueOf(obj == obj2);
            }
            if (isHashCode(method, objArr)) {
                return Integer.valueOf(hashCode());
            }
            if (isToString(method, objArr)) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }

        public final boolean isEquals(@NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(method, "<this>");
            return C35645f0.m144267g(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        public final boolean isHashCode(@NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(method, "<this>");
            return C35645f0.m144267g(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null;
        }

        public final boolean isTest(@NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(method, "<this>");
            return C35645f0.m144267g(method.getName(), "test") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        public final boolean isToString(@NotNull Method method, @Nullable Object[] objArr) {
            C35645f0.m144276p(method, "<this>");
            return C35645f0.m144267g(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PairPredicateStubHandler<T, U> extends BaseHandler<Pair<?, ?>> {

        @NotNull
        private final InterfaceC35725d<T> clazzT;

        @NotNull
        private final InterfaceC35725d<U> clazzU;

        @NotNull
        private final InterfaceC39214p<T, U, Boolean> predicate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PairPredicateStubHandler(@NotNull InterfaceC35725d<T> clazzT, @NotNull InterfaceC35725d<U> clazzU, @NotNull InterfaceC39214p<? super T, ? super U, Boolean> predicate) {
            super(C35661n0.m144339d(Pair.class));
            C35645f0.m144276p(clazzT, "clazzT");
            C35645f0.m144276p(clazzU, "clazzU");
            C35645f0.m144276p(predicate, "predicate");
            this.clazzT = clazzT;
            this.clazzU = clazzU;
            this.predicate = predicate;
        }

        public int hashCode() {
            return this.predicate.hashCode();
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public boolean invokeTest(@NotNull Object obj, @NotNull Pair<?, ?> parameter) {
            C35645f0.m144276p(obj, "obj");
            C35645f0.m144276p(parameter, "parameter");
            return ((Boolean) this.predicate.invoke(C35726e.m144813a(this.clazzT, parameter.first), C35726e.m144813a(this.clazzU, parameter.second))).booleanValue();
        }

        @NotNull
        public String toString() {
            return this.predicate.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PredicateStubHandler<T> extends BaseHandler<T> {

        @NotNull
        private final InterfaceC39210l<T, Boolean> predicate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PredicateStubHandler(@NotNull InterfaceC35725d<T> clazzT, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
            super(clazzT);
            C35645f0.m144276p(clazzT, "clazzT");
            C35645f0.m144276p(predicate, "predicate");
            this.predicate = predicate;
        }

        public int hashCode() {
            return this.predicate.hashCode();
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public boolean invokeTest(@NotNull Object obj, @NotNull T parameter) {
            C35645f0.m144276p(obj, "obj");
            C35645f0.m144276p(parameter, "parameter");
            return this.predicate.invoke(parameter).booleanValue();
        }

        @NotNull
        public String toString() {
            return this.predicate.toString();
        }
    }

    public PredicateAdapter(@NotNull ClassLoader loader) {
        C35645f0.m144276p(loader, "loader");
        this.loader = loader;
    }

    private final Class<?> predicateClassOrThrow() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.loader.loadClass("java.util.function.Predicate");
        C35645f0.m144275o(clsLoadClass, "loader.loadClass(\"java.util.function.Predicate\")");
        return clsLoadClass;
    }

    @NotNull
    public final <T, U> Object buildPairPredicate(@NotNull InterfaceC35725d<T> firstClazz, @NotNull InterfaceC35725d<U> secondClazz, @NotNull InterfaceC39214p<? super T, ? super U, Boolean> predicate) throws IllegalArgumentException {
        C35645f0.m144276p(firstClazz, "firstClazz");
        C35645f0.m144276p(secondClazz, "secondClazz");
        C35645f0.m144276p(predicate, "predicate");
        Object objNewProxyInstance = Proxy.newProxyInstance(this.loader, new Class[]{predicateClassOrThrow()}, new PairPredicateStubHandler(firstClazz, secondClazz, predicate));
        C35645f0.m144275o(objNewProxyInstance, "newProxyInstance(loader,…row()), predicateHandler)");
        return objNewProxyInstance;
    }

    @NotNull
    public final <T> Object buildPredicate(@NotNull InterfaceC35725d<T> clazz, @NotNull InterfaceC39210l<? super T, Boolean> predicate) throws IllegalArgumentException {
        C35645f0.m144276p(clazz, "clazz");
        C35645f0.m144276p(predicate, "predicate");
        Object objNewProxyInstance = Proxy.newProxyInstance(this.loader, new Class[]{predicateClassOrThrow()}, new PredicateStubHandler(clazz, predicate));
        C35645f0.m144275o(objNewProxyInstance, "newProxyInstance(loader,…row()), predicateHandler)");
        return objNewProxyInstance;
    }

    @Nullable
    public final Class<?> predicateClassOrNull$window_release() {
        try {
            return predicateClassOrThrow();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
