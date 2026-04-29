package com.alibaba.fastjson;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p1069x0.C41262d;
import p1069x0.C41263e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3753n<T> {

    /* renamed from: b */
    public static ConcurrentMap<Type, Type> f7455b = new ConcurrentHashMap(16, 0.75f, 1);

    /* renamed from: a */
    public final Type f7456a;

    public C3753n() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        Type type2 = f7455b.get(type);
        if (type2 == null) {
            f7455b.putIfAbsent(type, type);
            type2 = f7455b.get(type);
        }
        this.f7456a = type2;
    }

    /* renamed from: c */
    public static Type m9832c(C41262d c41262d) {
        Type type = f7455b.get(c41262d);
        if (type != null) {
            return type;
        }
        f7455b.putIfAbsent(c41262d, c41262d);
        return f7455b.get(c41262d);
    }

    /* renamed from: a */
    public Type m9833a() {
        return this.f7456a;
    }

    /* renamed from: b */
    public final Type m9834b(ParameterizedType parameterizedType, Type[] typeArr, int i11) {
        Class<?> cls = getClass();
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i12 = 0; i12 < actualTypeArguments.length; i12++) {
            if ((actualTypeArguments[i12] instanceof TypeVariable) && i11 < typeArr.length) {
                actualTypeArguments[i12] = typeArr[i11];
                i11++;
            }
            Type type = actualTypeArguments[i12];
            if (type instanceof GenericArrayType) {
                actualTypeArguments[i12] = C41263e.m167028u((GenericArrayType) type);
            }
            Type type2 = actualTypeArguments[i12];
            if (type2 instanceof ParameterizedType) {
                return m9834b((ParameterizedType) type2, typeArr, i11);
            }
        }
        return new C41262d(actualTypeArguments, cls, rawType);
    }

    public C3753n(Type... typeArr) {
        Class<?> cls = getClass();
        ParameterizedType parameterizedType = (ParameterizedType) ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0];
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int i11 = 0;
        for (int i12 = 0; i12 < actualTypeArguments.length; i12++) {
            if ((actualTypeArguments[i12] instanceof TypeVariable) && i11 < typeArr.length) {
                actualTypeArguments[i12] = typeArr[i11];
                i11++;
            }
            Type type = actualTypeArguments[i12];
            if (type instanceof GenericArrayType) {
                actualTypeArguments[i12] = C41263e.m167028u((GenericArrayType) type);
            }
            Type type2 = actualTypeArguments[i12];
            if (type2 instanceof ParameterizedType) {
                actualTypeArguments[i12] = m9834b((ParameterizedType) type2, typeArr, i11);
            }
        }
        C41262d c41262d = new C41262d(actualTypeArguments, cls, rawType);
        Type type3 = f7455b.get(c41262d);
        if (type3 == null) {
            f7455b.putIfAbsent(c41262d, c41262d);
            type3 = f7455b.get(c41262d);
        }
        this.f7456a = type3;
    }
}
