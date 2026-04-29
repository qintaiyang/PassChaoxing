package androidx.test.espresso.remote;

import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.cache.Cache;
import androidx.test.espresso.core.internal.deps.guava.cache.CacheBuilder;
import androidx.test.internal.util.LogUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ConstructorInvocation {
    private static final String TAG = "ConstructorInvocation";
    private static final Cache<ConstructorKey, Constructor<?>> constructorCache = CacheBuilder.newBuilder().maximumSize(256).build();
    private final Class<? extends Annotation> annotationClass;
    private final Class<?> clazz;
    private final Class<?>[] parameterTypes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConstructorKey {
        private final Class<?>[] parameterTypes;
        private final Class<?> type;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ConstructorKey.class != obj.getClass()) {
                return false;
            }
            ConstructorKey constructorKey = (ConstructorKey) obj;
            if (this.type.equals(constructorKey.type)) {
                return Arrays.equals(this.parameterTypes, constructorKey.parameterTypes);
            }
            return false;
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + Arrays.hashCode(this.parameterTypes);
        }

        public ConstructorKey(Class<?> cls, Class<?>[] clsArr) {
            this.type = cls;
            this.parameterTypes = clsArr;
        }
    }

    public static void invalidateCache() {
        constructorCache.invalidateAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[Catch: all -> 0x0053, NoSuchMethodException -> 0x0058, InstantiationException -> 0x005b, IllegalAccessException -> 0x005e, SecurityException -> 0x006f, InvocationTargetException -> 0x0071, TRY_ENTER, TryCatch #7 {InstantiationException -> 0x005b, blocks: (B:3:0x0016, B:5:0x0020, B:7:0x003a, B:9:0x0044, B:27:0x0066, B:35:0x0079, B:39:0x00a4, B:37:0x008d), top: B:56:0x0016, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object invokeConstructorExplosively(Object... objArr) {
        ConstructorKey constructorKey = new ConstructorKey(this.clazz, this.parameterTypes);
        Constructor<?> constructor = null;
        try {
            try {
                try {
                    try {
                        Constructor<?> constructor2 = (Constructor) constructorCache.getIfPresent(constructorKey);
                        try {
                            if (constructor2 == null) {
                                LogUtil.logDebug(TAG, "Cache miss for constructor: %s(%s). Loading into cache.", this.clazz.getSimpleName(), Arrays.toString(objArr));
                                if (this.annotationClass != null) {
                                    for (Constructor<?> constructor3 : this.clazz.getDeclaredConstructors()) {
                                        if (constructor3.isAnnotationPresent(this.annotationClass)) {
                                            constructor = constructor3;
                                            break;
                                        }
                                    }
                                    constructor = constructor2;
                                    if (constructor == null) {
                                        constructor = this.clazz.getConstructor(this.parameterTypes);
                                    }
                                    Preconditions.checkState(constructor == null, "No constructor found for annotation: %s, or parameter types: %s", this.annotationClass, Arrays.asList(this.parameterTypes));
                                    constructorCache.put(constructorKey, constructor);
                                } else {
                                    constructor = constructor2;
                                    if (constructor == null) {
                                    }
                                    Preconditions.checkState(constructor == null, "No constructor found for annotation: %s, or parameter types: %s", this.annotationClass, Arrays.asList(this.parameterTypes));
                                    constructorCache.put(constructorKey, constructor);
                                }
                            } else {
                                LogUtil.logDebug(TAG, "Cache hit for constructor: %s(%s).", this.clazz.getSimpleName(), Arrays.toString(objArr));
                                constructor = constructor2;
                            }
                            constructor.setAccessible(true);
                            Object objNewInstance = constructor.newInstance(objArr);
                            LogUtil.logDebug(TAG, "%s(%s)", this.clazz.getSimpleName(), Arrays.toString(objArr));
                            return objNewInstance;
                        } catch (SecurityException e11) {
                            e = e11;
                            constructor = constructor2;
                            throw new RemoteProtocolException(String.format(Locale.ROOT, "Constructor not accessible: %s", constructor.getName()), e);
                        } catch (InvocationTargetException e12) {
                            e = e12;
                            constructor = constructor2;
                            throw new RemoteProtocolException(String.format(Locale.ROOT, "Cannot invoke constructor %s with constructorParams [%s] on clazz %s", constructor, Arrays.toString(objArr), this.clazz.getName()), e);
                        }
                    } catch (InstantiationException e13) {
                        throw new RemoteProtocolException(String.format(Locale.ROOT, "Cannot create instance of %s", this.clazz.getName()), e13);
                    }
                } catch (IllegalAccessException e14) {
                    throw new RemoteProtocolException(String.format(Locale.ROOT, "Cannot create instance of %s", this.clazz.getName()), e14);
                } catch (NoSuchMethodException e15) {
                    throw new RemoteProtocolException(String.format(Locale.ROOT, "No constructor found for clazz: %s. Available constructors: %s", this.clazz.getName(), Arrays.asList(this.clazz.getConstructors())), e15);
                }
            } catch (Throwable th2) {
                LogUtil.logDebug(TAG, "%s(%s)", this.clazz.getSimpleName(), Arrays.toString(objArr));
                throw th2;
            }
        } catch (SecurityException e16) {
            e = e16;
        } catch (InvocationTargetException e17) {
            e = e17;
        }
    }

    public ConstructorInvocation(Class<?> cls, Class<? extends Annotation> cls2, Class<?>... clsArr) {
        this.clazz = (Class) Preconditions.checkNotNull(cls, "clazz cannot be null!");
        this.annotationClass = cls2;
        this.parameterTypes = clsArr;
    }

    public Object invokeConstructor(Object... objArr) {
        return invokeConstructorExplosively(objArr);
    }
}
