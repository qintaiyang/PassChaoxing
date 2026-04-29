package com.networkbench.com.google.gson.internal;

import com.networkbench.com.google.gson.InstanceCreator;
import com.networkbench.com.google.gson.JsonIOException;
import com.networkbench.com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ConstructorConstructor {
    private final Map<Type, InstanceCreator<?>> instanceCreators;

    private <T> ObjectConstructor<T> newDefaultConstructor(Class<? super T> cls) throws NoSuchMethodException, SecurityException {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.6
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e11) {
                        throw new AssertionError(e11);
                    } catch (InstantiationException e12) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e12);
                    } catch (InvocationTargetException e13) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e13.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> ObjectConstructor<T> newDefaultImplementationConstructor(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.7
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new TreeSet();
                }
            } : EnumSet.class.isAssignableFrom(cls) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.8
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    Type type2 = type;
                    if (!(type2 instanceof ParameterizedType)) {
                        throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                    }
                    Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof Class) {
                        return (T) EnumSet.noneOf((Class) type3);
                    }
                    throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                }
            } : Set.class.isAssignableFrom(cls) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.9
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new LinkedHashSet();
                }
            } : Queue.class.isAssignableFrom(cls) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.10
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new LinkedList();
                }
            } : new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.11
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new ArrayList();
                }
            };
        }
        if (Map.class.isAssignableFrom(cls)) {
            return SortedMap.class.isAssignableFrom(cls) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.12
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new TreeMap();
                }
            } : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.3
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new LinkedTreeMap();
                }
            } : new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.2
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new LinkedHashMap();
                }
            };
        }
        return null;
    }

    private <T> ObjectConstructor<T> newUnsafeAllocator(final Type type, final Class<? super T> cls) {
        return new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.4

            /* renamed from: d */
            private final UnsafeAllocator f112616d = UnsafeAllocator.create();

            @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
            public T construct() {
                try {
                    return (T) this.f112616d.newInstance(cls);
                } catch (Throwable th2) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Register an InstanceCreator with Gson for this type may fix this problem.", th2);
                }
            }
        };
    }

    public String toString() {
        return this.instanceCreators.toString();
    }

    public ConstructorConstructor(Map<Type, InstanceCreator<?>> map) {
        this.instanceCreators = map;
    }

    public <T> ObjectConstructor<T> get(TypeToken<T> typeToken) throws NoSuchMethodException, SecurityException {
        final Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        final InstanceCreator<?> instanceCreator = this.instanceCreators.get(type);
        if (instanceCreator != null) {
            return new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.1
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) instanceCreator.createInstance(type);
                }
            };
        }
        final InstanceCreator<?> instanceCreator2 = this.instanceCreators.get(rawType);
        if (instanceCreator2 != null) {
            return new ObjectConstructor<T>() { // from class: com.networkbench.com.google.gson.internal.ConstructorConstructor.5
                @Override // com.networkbench.com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) instanceCreator2.createInstance(type);
                }
            };
        }
        ObjectConstructor<T> objectConstructorNewDefaultConstructor = newDefaultConstructor(rawType);
        if (objectConstructorNewDefaultConstructor != null) {
            return objectConstructorNewDefaultConstructor;
        }
        ObjectConstructor<T> objectConstructorNewDefaultImplementationConstructor = newDefaultImplementationConstructor(type, rawType);
        if (objectConstructorNewDefaultImplementationConstructor != null) {
            return objectConstructorNewDefaultImplementationConstructor;
        }
        return newUnsafeAllocator(type, rawType);
    }
}
