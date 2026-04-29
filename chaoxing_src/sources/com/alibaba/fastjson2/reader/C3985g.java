package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3985g<T> implements Function<Map<Long, Object>, T> {

    /* renamed from: a */
    public final Method f8109a;

    /* renamed from: b */
    public final String[] f8110b;

    /* renamed from: c */
    public final long[] f8111c;

    @Override // java.util.function.Function
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(Map<Long, Object> map) {
        int length = this.f8111c.length;
        Object[] objArr = new Object[length];
        for (int i11 = 0; i11 < length; i11++) {
            objArr[i11] = map.get(Long.valueOf(this.f8111c[i11]));
        }
        try {
            return (T) this.f8109a.invoke(null, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            throw new JSONException("invoke factoryMethod error", e11);
        }
    }

    public C3985g(Method method, String... strArr) {
        String name;
        this.f8109a = method;
        Parameter[] parameters = method.getParameters();
        this.f8110b = new String[parameters.length];
        this.f8111c = new long[parameters.length];
        for (int i11 = 0; i11 < parameters.length; i11++) {
            if (i11 >= strArr.length) {
                name = parameters[i11].getName();
            } else {
                name = strArr[i11];
            }
            strArr[i11] = name;
            this.f8111c[i11] = C4279x.m11246a(name);
        }
    }
}
