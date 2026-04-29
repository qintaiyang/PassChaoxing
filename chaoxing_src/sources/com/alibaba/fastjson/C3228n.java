package com.alibaba.fastjson;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p388x0.C7724d;
import p388x0.C7725e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3228n<T> {

    /* renamed from: b */
    public static ConcurrentMap<Type, Type> f5728b = new ConcurrentHashMap(16, 0.75f, 1);

    /* renamed from: a */
    public final Type f5729a;

    public C3228n() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        Type type2 = f5728b.get(type);
        if (type2 == null) {
            f5728b.putIfAbsent(type, type);
            type2 = f5728b.get(type);
        }
        this.f5729a = type2;
    }

    /* renamed from: c */
    public static Type m6544c(C7724d c7724d) {
        Type type = f5728b.get(c7724d);
        if (type != null) {
            return type;
        }
        f5728b.putIfAbsent(c7724d, c7724d);
        return f5728b.get(c7724d);
    }

    /* renamed from: a */
    public Type m6545a() {
        return this.f5729a;
    }

    /* renamed from: b */
    public final Type m6546b(ParameterizedType parameterizedType, Type[] typeArr, int i9) {
        Class<?> cls = getClass();
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
            if ((actualTypeArguments[i10] instanceof TypeVariable) && i9 < typeArr.length) {
                actualTypeArguments[i10] = typeArr[i9];
                i9++;
            }
            Type type = actualTypeArguments[i10];
            if (type instanceof GenericArrayType) {
                actualTypeArguments[i10] = C7725e.m25332u((GenericArrayType) type);
            }
            Type type2 = actualTypeArguments[i10];
            if (type2 instanceof ParameterizedType) {
                return m6546b((ParameterizedType) type2, typeArr, i9);
            }
        }
        return new C7724d(actualTypeArguments, cls, rawType);
    }

    public C3228n(Type... typeArr) {
        Class<?> cls = getClass();
        ParameterizedType parameterizedType = (ParameterizedType) ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0];
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int i9 = 0;
        for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
            if ((actualTypeArguments[i10] instanceof TypeVariable) && i9 < typeArr.length) {
                actualTypeArguments[i10] = typeArr[i9];
                i9++;
            }
            Type type = actualTypeArguments[i10];
            if (type instanceof GenericArrayType) {
                actualTypeArguments[i10] = C7725e.m25332u((GenericArrayType) type);
            }
            Type type2 = actualTypeArguments[i10];
            if (type2 instanceof ParameterizedType) {
                actualTypeArguments[i10] = m6546b((ParameterizedType) type2, typeArr, i9);
            }
        }
        C7724d c7724d = new C7724d(actualTypeArguments, cls, rawType);
        Type type3 = f5728b.get(c7724d);
        if (type3 == null) {
            f5728b.putIfAbsent(c7724d, c7724d);
            type3 = f5728b.get(c7724d);
        }
        this.f5729a = type3;
    }
}
