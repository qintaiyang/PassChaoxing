package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3459g<T> implements Function<Map<Long, Object>, T> {

    /* renamed from: a */
    public final Method f6382a;

    /* renamed from: b */
    public final String[] f6383b;

    /* renamed from: c */
    public final long[] f6384c;

    @Override // java.util.function.Function
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(Map<Long, Object> map) {
        int length = this.f6384c.length;
        Object[] objArr = new Object[length];
        for (int i9 = 0; i9 < length; i9++) {
            objArr[i9] = map.get(Long.valueOf(this.f6384c[i9]));
        }
        try {
            return (T) this.f6382a.invoke(null, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            throw new JSONException("invoke factoryMethod error", e10);
        }
    }

    public C3459g(Method method, String... strArr) {
        String name;
        this.f6382a = method;
        Parameter[] parameters = method.getParameters();
        this.f6383b = new String[parameters.length];
        this.f6384c = new long[parameters.length];
        for (int i9 = 0; i9 < parameters.length; i9++) {
            if (i9 >= strArr.length) {
                name = parameters[i9].getName();
            } else {
                name = strArr[i9];
            }
            strArr[i9] = name;
            this.f6384c[i9] = C3753x.m7964a(name);
        }
    }
}
