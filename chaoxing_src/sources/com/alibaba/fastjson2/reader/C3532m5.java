package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.AbstractC3759v2;
import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.C3363m;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import p179d1.C5676g;
import p233i1.InterfaceC6010c;
import p233i1.InterfaceC6012e;
import p379w1.C7585p2;
import p408z0.C7863a;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.m5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3532m5 {

    /* renamed from: a */
    public static final C3532m5 f6650a = new C3532m5();

    /* renamed from: c */
    public static /* synthetic */ Object m7622c(Method method, Object obj) {
        try {
            return method.invoke(obj, null);
        } catch (Throwable th) {
            throw new JSONException("create instance error", th);
        }
    }

    /* renamed from: B */
    public <T> Function<Map<Long, Object>, T> m7628B(Constructor constructor, Constructor constructor2, String... strArr) throws SecurityException {
        if (constructor2 == null) {
            constructor.setAccessible(true);
        } else {
            constructor2.setAccessible(true);
        }
        return new C3423d(constructor, constructor2, strArr);
    }

    /* renamed from: C */
    public <T> Function<Map<Long, Object>, T> m7629C(Constructor constructor, String... strArr) throws SecurityException {
        constructor.setAccessible(true);
        return new C3423d(constructor, strArr);
    }

    /* renamed from: F */
    public <T> InterfaceC3618u3<T> m7632F(Class<T> cls) {
        return m7635I(cls, cls, false, C3359l.m7331q());
    }

    /* renamed from: G */
    public <T> InterfaceC3618u3<T> m7633G(Class<T> cls, long j9, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        return m7634H(cls, null, j9, null, supplier, function, abstractC3504kArr);
    }

    /* renamed from: J */
    public <T> InterfaceC3618u3<T> m7636J(Class<T> cls, Supplier<T> supplier, AbstractC3504k... abstractC3504kArr) {
        return m7634H(cls, null, 0L, null, supplier, null, abstractC3504kArr);
    }

    /* renamed from: h */
    public <T, R> Function<T, R> m7649h(final Method method) throws SecurityException {
        method.setAccessible(true);
        return new Function() { // from class: com.alibaba.fastjson2.reader.l5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C3532m5.m7622c(method, obj);
            }
        };
    }

    /* renamed from: j */
    public <T> Function<Map<Long, Object>, T> m7651j(Method method, String... strArr) throws SecurityException {
        method.setAccessible(true);
        return new C3459g(method, strArr);
    }

    /* renamed from: l */
    public <T> AbstractC3504k m7653l(Class<T> cls, String str, Type type, Class cls2, Method method) {
        return m7663v(cls, cls, str, 0, 0L, null, null, null, null, type, cls2, method, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC3504k<T> m7654m(Class cls, Type type, String str, int i9, long j9, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Field field, InterfaceC3618u3 interfaceC3618u3) throws SecurityException {
        JSONSchema jSONSchemaM7720x;
        Type typeM7761B;
        Class<?> clsM7913k;
        Object objApply = obj;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM7396s = C3359l.m7331q().m7396s(objApply.getClass(), type2);
            if (functionM7396s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM7396s.apply(objApply);
        }
        Object obj2 = objApply;
        Type type3 = null;
        if (str3 == null || str3.isEmpty()) {
            jSONSchemaM7720x = null;
        } else {
            JSONObject jSONObjectM7157O = C3327d.m7157O(str3);
            if (!jSONObjectM7157O.isEmpty()) {
                jSONSchemaM7720x = JSONSchema.m7720x(jSONObjectM7157O, cls2);
            }
        }
        if (field != null) {
            String name = cls.getName();
            if (!name.startsWith("java.lang") && !name.startsWith("java.time")) {
                field.setAccessible(true);
            }
        }
        if (interfaceC3618u3 != null) {
            C3650x2 c3650x2 = new C3650x2(str, type2, cls2, i9, j9 | C7865c.f24531r, str2, obj2, jSONSchemaM7720x, field);
            c3650x2.f6930u = interfaceC3618u3;
            return c3650x2;
        }
        if (cls2 == Integer.TYPE) {
            return new C3561p1(str, cls2, i9, str2, (Integer) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Integer.class) {
            return new C3506k1(str, cls2, i9, j9, str2, (Integer) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Long.TYPE) {
            return new C3660y1(str, cls2, i9, j9, str2, (Long) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Long.class) {
            return new C3605t1(str, cls2, i9, j9, str2, (Long) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Short.TYPE) {
            return new C3473h1(str, cls2, i9, j9, str2, (Short) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Short.class) {
            return new C3425d1(str, cls2, i9, j9, str2, (Short) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Boolean.TYPE) {
            return new C3460g0(str, cls2, i9, j9, str2, (Boolean) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Boolean.class) {
            return new C3412c0(str, cls2, i9, j9, str2, (Boolean) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Byte.TYPE) {
            return new C3462g2(str, cls2, i9, j9, str2, (Byte) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Byte.class) {
            return new C3414c2(str, cls2, i9, j9, str2, (Byte) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Float.TYPE) {
            return new C3648x0(str, cls2, i9, j9, str2, (Float) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Float.class) {
            return new C3626v0(str, cls2, i9, j9, str2, (Float) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Double.TYPE) {
            return new C3582r0(str, cls2, i9, j9, str2, (Double) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Double.class) {
            return new C3560p0(str, cls2, i9, j9, str2, (Double) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Character.TYPE) {
            return new C3483i0(str, i9, j9, str2, (Character) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == BigDecimal.class) {
            return new C3625v(str, cls2, i9, j9, str2, (BigDecimal) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == BigInteger.class) {
            return new C3669z(str, cls2, i9, j9, str2, (BigInteger) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == String.class) {
            return new C3415c3(str, cls2, i9, j9, str2, (String) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == Date.class) {
            return new C3527m0(str, cls2, i9, j9, str2, locale, (Date) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == AtomicBoolean.class) {
            return new C3526m(str, cls2, i9, str2, (AtomicBoolean) obj2, jSONSchemaM7720x, field);
        }
        if (cls2 == AtomicReference.class) {
            return new C3603t(str, type2, cls2, i9, str2, jSONSchemaM7720x, field);
        }
        if (type2 instanceof Class) {
            typeM7761B = null;
            clsM7913k = null;
        } else {
            typeM7761B = BeanUtils.m7761B(AbstractC3759v2.m7990b(type), cls, field, type2);
            clsM7913k = C3745s0.m7913k(typeM7761B);
        }
        boolean zIsFinal = Modifier.isFinal(field.getModifiers());
        if (!Collection.class.isAssignableFrom(cls2)) {
            Class<?> cls3 = clsM7913k;
            if (Map.class.isAssignableFrom(cls2) && (typeM7761B instanceof ParameterizedType) && ((ParameterizedType) typeM7761B).getActualTypeArguments().length == 2 && zIsFinal && (!C3711b0.f7087h || (j9 & JSONReader.Feature.FieldBased.mask) == 0)) {
                return new C3529m2(str, typeM7761B, cls3, i9, j9, str2, jSONSchemaM7720x, field);
            }
            if (zIsFinal) {
                if (cls2 == int[].class) {
                    return new C3550o1(str, cls2, i9, j9, str2, (int[]) obj2, jSONSchemaM7720x, field);
                }
                if (cls2 == long[].class) {
                    return new C3649x1(str, cls2, i9, j9, str2, (long[]) obj2, jSONSchemaM7720x, field);
                }
            }
            return cls3 != null ? C3711b0.f7087h ? new C3661y2(str, typeM7761B, cls2, i9, j9, str2, obj2, jSONSchemaM7720x, field) : new C3650x2(str, typeM7761B, cls2, i9, j9, str2, obj2, jSONSchemaM7720x, field) : C3711b0.f7087h ? new C3661y2(str, type2, cls2, i9, j9, str2, obj2, jSONSchemaM7720x, field) : new C3650x2(str, type2, cls2, i9, j9, str2, obj2, jSONSchemaM7720x, field);
        }
        if (typeM7761B instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) typeM7761B).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type4 = actualTypeArguments[0];
                Type type5 = typeM7761B;
                Class<?> clsM7913k2 = C3745s0.m7913k(type4);
                if (clsM7913k2 != String.class) {
                    Class<?> cls4 = clsM7913k;
                    return C3711b0.f7087h ? new C3507k2(str, type5, cls4, type4, clsM7913k2, i9, j9, str2, locale, (Collection) obj2, jSONSchemaM7720x, field) : new C3496j2(str, type5, cls4, type4, clsM7913k2, i9, j9, str2, locale, (Collection) obj2, jSONSchemaM7720x, null, field, null);
                }
                if (zIsFinal) {
                    return (!C3711b0.f7087h || (j9 & JSONReader.Feature.FieldBased.mask) == 0) ? new C3505k0(str, type5, clsM7913k, i9, j9, str2, jSONSchemaM7720x, field) : new C3507k2(str, type5, clsM7913k, String.class, String.class, i9, j9, str2, locale, null, jSONSchemaM7720x, field);
                }
                Class<?> cls5 = clsM7913k;
                return C3711b0.f7087h ? new C3507k2(str, type5, cls5, String.class, String.class, i9, j9, str2, locale, null, jSONSchemaM7720x, field) : new C3496j2(str, type5, cls5, String.class, String.class, i9, j9, str2, locale, null, jSONSchemaM7720x, null, field, null);
            }
        }
        if (type2 instanceof ParameterizedType) {
            Type[] actualTypeArguments2 = ((ParameterizedType) type2).getActualTypeArguments();
            if (actualTypeArguments2.length > 0) {
                type3 = actualTypeArguments2[0];
            }
        }
        if (type3 == null) {
            type3 = Object.class;
        }
        Class<?> clsM7908f = C3745s0.m7908f(type3);
        return C3711b0.f7087h ? new C3507k2(str, type2, cls2, type3, clsM7908f, i9, j9, str2, locale, (Collection) obj2, jSONSchemaM7720x, field) : new C3496j2(str, type2, cls2, type3, clsM7908f, i9, j9, str2, locale, (Collection) obj2, jSONSchemaM7720x, null, field, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a1  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T, V> AbstractC3504k m7656o(Class cls, Type type, String str, Type type2, Class<V> cls2, int i9, long j9, String str2, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer, InterfaceC3618u3 interfaceC3618u3) {
        Type typeM7761B;
        Class<?> clsM7913k;
        Type type3;
        Class cls3;
        if (cls2 == Integer.class) {
            return new C3517l1(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Long.class) {
            return new C3616u1(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == String.class) {
            return new C3427d3(str, cls2, i9, j9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Boolean.class) {
            return new C3424d0(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Short.class) {
            return new C3437e1(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Byte.class) {
            return new C3426d2(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == BigDecimal.class) {
            return new C3647x(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == BigInteger.class) {
            return new C3388a0(str, cls2, i9, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Number.class) {
            return new C3551o2(str, cls2, i9, str2, null, (Number) obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Date.class) {
            return new C3538n0(str, cls2, i9, j9, str2, null, (Date) obj, jSONSchema, method, biConsumer);
        }
        if (type2 instanceof Class) {
            typeM7761B = null;
            clsM7913k = null;
        } else {
            typeM7761B = BeanUtils.m7761B(AbstractC3759v2.m7990b(type), cls, method, type2);
            clsM7913k = C3745s0.m7913k(typeM7761B);
        }
        if (cls2 != List.class && cls2 != ArrayList.class) {
            return typeM7761B != null ? new C3391a3(str, typeM7761B, cls2, i9, j9, str2, null, obj, jSONSchema, method, biConsumer, interfaceC3618u3) : new C3391a3(str, type2, cls2, i9, j9, str2, null, obj, jSONSchema, method, biConsumer, interfaceC3618u3);
        }
        Type type4 = typeM7761B;
        if (type4 instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type4).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type5 = actualTypeArguments[0];
                Class<?> clsM7913k2 = C3745s0.m7913k(type5);
                if (clsM7913k2 == String.class) {
                    return new C3496j2(str, type4, clsM7913k, String.class, String.class, i9, j9, str2, null, obj, jSONSchema, method, null, biConsumer);
                }
                type3 = type5;
                cls3 = clsM7913k2;
            } else {
                type3 = Object.class;
                cls3 = type3;
            }
        }
        return new C3496j2(str, type4, clsM7913k, type3, cls3, i9, j9, str2, null, obj, jSONSchema, method, null, biConsumer);
    }

    /* renamed from: q */
    public <T, V> AbstractC3504k m7658q(String str, Type type, Class<V> cls, Method method, BiConsumer<T, V> biConsumer) {
        return m7656o(null, null, str, type, cls, 0, 0L, null, null, null, method, biConsumer, null);
    }

    /* renamed from: r */
    public <T> AbstractC3504k<T> m7659r(String str, Type type, Field field) {
        return m7657p(str, null, type, field);
    }

    /* renamed from: u */
    public <T> AbstractC3504k m7662u(Class<T> cls, String str, String str2, Type type, Class cls2, Method method) {
        return m7663v(cls, cls, str, 0, 0L, str2, null, null, null, type, cls2, method, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC3504k m7663v(Class<T> cls, Type type, String str, int i9, long j9, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Method method, InterfaceC3618u3 interfaceC3618u3) throws SecurityException {
        JSONSchema jSONSchemaM7720x;
        Method method2;
        Class cls3;
        Type type3;
        Class<?> clsM7913k;
        Object objApply = obj;
        if (method != null) {
            method.setAccessible(true);
        }
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM7396s = C3359l.m7331q().m7396s(objApply.getClass(), type2);
            if (functionM7396s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM7396s.apply(objApply);
        }
        Object obj2 = objApply;
        Type typeM7761B = null;
        if (str3 == null || str3.isEmpty()) {
            jSONSchemaM7720x = null;
        } else {
            JSONObject jSONObjectM7157O = C3327d.m7157O(str3);
            if (!jSONObjectM7157O.isEmpty()) {
                jSONSchemaM7720x = JSONSchema.m7720x(jSONObjectM7157O, cls2);
            }
        }
        if (interfaceC3618u3 != null) {
            C3639w2 c3639w2 = new C3639w2(str, type2, cls2, i9, j9 | C7865c.f24531r, str2, locale, obj2, jSONSchemaM7720x, method, null, null);
            c3639w2.f6930u = interfaceC3618u3;
            return c3639w2;
        }
        if (type2 == Boolean.TYPE) {
            return new C3472h0(str, type2, cls2, i9, j9, str2, (Boolean) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Boolean.class) {
            return new C3436e0(str, type2, cls2, i9, j9, str2, locale, (Boolean) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Byte.TYPE) {
            return new C3485i2(str, type2, cls2, i9, j9, str2, locale, (Byte) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Short.TYPE) {
            return new C3495j1(str, type2, cls2, i9, j9, str2, locale, (Short) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Integer.TYPE) {
            return new C3594s1(str, type2, cls2, i9, j9, str2, (Integer) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Long.TYPE) {
            return new C3402b2(str, type2, cls2, i9, j9, str2, locale, (Long) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Float.TYPE) {
            return new C3670z0(str, type2, cls2, i9, j9, str2, locale, (Float) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Double.TYPE) {
            return new C3615u0(str, type2, cls2, i9, j9, str2, locale, (Double) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Byte.class) {
            return new C3438e2(str, type2, cls2, i9, j9, str2, locale, (Byte) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Short.class) {
            return new C3449f1(str, type2, cls2, i9, j9, str2, locale, (Short) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Integer.class) {
            return new C3528m1(str, type2, cls2, i9, j9, str2, locale, (Integer) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Long.class) {
            return new C3627v1(str, type2, cls2, i9, j9, str2, locale, (Long) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Float.class) {
            return new C3637w0(str, type2, cls2, i9, j9, str2, locale, (Float) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == Double.class) {
            return new C3571q0(str, type2, cls2, i9, j9, str2, (Double) obj2, jSONSchemaM7720x, method);
        }
        if (cls2 == BigDecimal.class) {
            return new C3658y(str, type2, cls2, i9, j9, str2, locale, (BigDecimal) obj2, jSONSchemaM7720x, method);
        }
        if (cls2 == BigInteger.class) {
            return new C3400b0(str, type2, cls2, i9, j9, str2, locale, (BigInteger) obj2, jSONSchemaM7720x, method);
        }
        if (type2 == String.class) {
            return new C3439e3(str, type2, cls2, i9, j9, str2, locale, (String) obj2, jSONSchemaM7720x, method);
        }
        if (C3363m.m7350a(method) != 0) {
            method2 = method;
            cls3 = cls2;
            type3 = type2;
        } else {
            if (cls2 == AtomicInteger.class) {
                return new C3559p(str, cls2, i9, jSONSchemaM7720x, method);
            }
            if (cls2 == AtomicLong.class) {
                return new C3581r(str, cls2, i9, jSONSchemaM7720x, method);
            }
            if (cls2 == AtomicIntegerArray.class) {
                return new C3548o(str, cls2, i9, jSONSchemaM7720x, method);
            }
            if (cls2 == AtomicLongArray.class) {
                return new C3570q(str, cls2, i9, jSONSchemaM7720x, method);
            }
            if (cls2 == AtomicBoolean.class) {
                return new C3537n(str, cls2, i9, jSONSchemaM7720x, method);
            }
            if (cls2 == AtomicReference.class) {
                return new C3614u(str, type2, cls2, i9, jSONSchemaM7720x, method);
            }
            if (Collection.class.isAssignableFrom(cls2)) {
                return new C3516l0(str, type2, cls2, i9, j9, str2, jSONSchemaM7720x, method);
            }
            if (Map.class.isAssignableFrom(cls2)) {
                return new C3540n2(str, type2, cls2, i9, j9, str2, jSONSchemaM7720x, method);
            }
            method2 = method;
            cls3 = cls2;
            type3 = type2;
            if (!cls.isInterface()) {
                return null;
            }
        }
        if (type3 instanceof Class) {
            clsM7913k = null;
        } else {
            typeM7761B = BeanUtils.m7761B(AbstractC3759v2.m7990b(type), cls, method2, type3);
            clsM7913k = C3745s0.m7913k(typeM7761B);
        }
        if (cls3 != List.class && cls3 != ArrayList.class) {
            if (cls3 == Date.class) {
                return new C3549o0(str, cls3, i9, j9, str2, locale, jSONSchemaM7720x, method2);
            }
            Class cls4 = cls3;
            long j10 = (cls4 == StackTraceElement[].class && method.getDeclaringClass() == Throwable.class) ? j9 | JSONReader.Feature.IgnoreSetNullValue.mask : j9;
            Type type4 = typeM7761B;
            if (type4 == null) {
                type4 = type2;
            }
            return new C3639w2(str, type4, cls4, i9, j10, str2, locale, obj2, jSONSchemaM7720x, method, null, null);
        }
        Type type5 = typeM7761B;
        if (type5 instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type5).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type6 = actualTypeArguments[0];
                Class<?> cls5 = clsM7913k;
                Class<?> clsM7913k2 = C3745s0.m7913k(type6);
                return clsM7913k2 == String.class ? new C3496j2(str, type5, cls2, String.class, String.class, i9, j9, str2, locale, null, jSONSchemaM7720x, method, null, null) : new C3496j2(str, type5, cls5, type6, clsM7913k2, i9, j9, str2, locale, null, jSONSchemaM7720x, method, null, null);
            }
        }
        return new C3496j2(str, type2, cls2, Object.class, Object.class, i9, j9, str2, locale, null, jSONSchemaM7720x, method, null, null);
    }

    /* renamed from: x */
    public <T> AbstractC3504k[] m7665x(Class<T> cls) {
        return m7667z(cls, cls, null, false, C3359l.m7331q());
    }

    /* renamed from: y */
    public <T> AbstractC3504k[] m7666y(Class<T> cls, Type type) {
        return m7667z(cls, type, null, false, C3359l.m7331q());
    }

    /* renamed from: b */
    public static /* synthetic */ void m7621b(C3532m5 c3532m5, C7865c c7865c, ObjectReaderProvider objectReaderProvider, Class cls, String str, int i9, Class cls2, Map map, Type type, Method method) throws SecurityException {
        String strM7785Z;
        String[] strArr;
        int i10;
        int i11;
        String str2;
        c3532m5.getClass();
        c7865c.m25937b();
        Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
        while (it.hasNext()) {
            InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
            if (interfaceC6010cMo6457b != null) {
                interfaceC6010cMo6457b.mo7479c(c7865c, cls, method);
            }
        }
        if (c7865c.f24539f) {
            return;
        }
        String name = method.getName();
        String str3 = c7865c.f24534a;
        if (str3 != null && !str3.isEmpty()) {
            strM7785Z = c7865c.f24534a;
        } else if (name.length() <= str.length() || !name.startsWith(str)) {
            return;
        } else {
            strM7785Z = BeanUtils.m7785Z(name, i9);
        }
        String str4 = strM7785Z;
        if (C3363m.m7350a(method) == 0) {
            AbstractC3504k abstractC3504kM7663v = c3532m5.m7663v(cls2, cls2, str4, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, method.getGenericReturnType(), method.getReturnType(), method, null);
            AbstractC3504k abstractC3504k = (AbstractC3504k) a1.d.a(map, str4, abstractC3504kM7663v);
            if (abstractC3504k == null || abstractC3504k.compareTo(abstractC3504kM7663v) <= 0) {
                return;
            }
            map.put(str4, abstractC3504kM7663v);
            return;
        }
        Type type2 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        method.setAccessible(true);
        AbstractC3504k abstractC3504kM7663v2 = c3532m5.m7663v(cls2, type, str4, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, type2, cls3, method, null);
        String str5 = str4;
        AbstractC3504k abstractC3504k2 = (AbstractC3504k) a1.d.a(map, str5, abstractC3504kM7663v2);
        if (abstractC3504k2 != null && abstractC3504k2.compareTo(abstractC3504kM7663v2) > 0) {
            map.put(str5, abstractC3504kM7663v2);
        }
        String[] strArr2 = c7865c.f24540g;
        if (strArr2 != null) {
            int length = strArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = i12;
                String str6 = strArr2[i13];
                if (str5.equals(str6)) {
                    strArr = strArr2;
                    i10 = length;
                    i11 = i13;
                    str2 = str5;
                } else {
                    strArr = strArr2;
                    i10 = length;
                    i11 = i13;
                    str2 = str5;
                    a1.d.a(map, str6, c3532m5.m7663v(cls2, type, str6, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, type2, cls3, method, null));
                }
                i12 = i11 + 1;
                str5 = str2;
                strArr2 = strArr;
                length = i10;
            }
        }
    }

    /* renamed from: A */
    public AbstractC3504k[] m7627A(Parameter[] parameterArr, String... strArr) {
        AbstractC3504k[] abstractC3504kArr = new AbstractC3504k[parameterArr.length];
        int i9 = 0;
        while (i9 < parameterArr.length) {
            Parameter parameter = parameterArr[i9];
            String name = i9 < strArr.length ? strArr[i9] : parameter.getName();
            abstractC3504kArr[i9] = m7664w(null, null, name, i9, 0L, null, parameter.getParameterizedType(), parameter.getType(), name, parameter, null);
            i9++;
        }
        return abstractC3504kArr;
    }

    /* renamed from: E */
    public <T> Supplier<T> m7631E(Constructor constructor) {
        return new C3435e(constructor);
    }

    /* renamed from: H */
    public <T> InterfaceC3618u3<T> m7634H(Class<T> cls, String str, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        if (cls != null) {
            int modifiers = cls.getModifiers();
            if (Modifier.isAbstract(modifiers) || Modifier.isInterface(modifiers)) {
                return new C3629v3(cls, str, null, j9, jSONSchema, supplier, function, abstractC3504kArr);
            }
        }
        switch (abstractC3504kArr.length) {
        }
        return new C3629v3(cls, str, null, j9, jSONSchema, supplier, function, abstractC3504kArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01ea  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> InterfaceC3618u3<T> m7635I(Class<T> cls, Type type, boolean z9, ObjectReaderProvider objectReaderProvider) throws SecurityException, IOException {
        boolean z10;
        Constructor constructor;
        int i9;
        JSONSchema jSONSchemaM7720x;
        Method method;
        Class<T> cls2 = cls;
        C7863a c7863a = new C7863a();
        if (z9) {
            c7863a.f24500l |= JSONReader.Feature.FieldBased.mask;
        }
        Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
        while (it.hasNext()) {
            InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
            if (interfaceC6010cMo6457b != null) {
                interfaceC6010cMo6457b.mo7477a(c7863a, cls2);
            }
        }
        Class cls3 = c7863a.f24510v;
        if (cls3 != null && InterfaceC3618u3.class.isAssignableFrom(cls3)) {
            try {
                return (InterfaceC3618u3) c7863a.f24510v.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException("create deserializer error", e10);
            }
        }
        InterfaceC3618u3<T> interfaceC3618u3M7648V = m7648V(objectReaderProvider, cls2, c7863a);
        if (interfaceC3618u3M7648V != null) {
            return interfaceC3618u3M7648V;
        }
        if (z9) {
            c7863a.f24500l |= JSONReader.Feature.FieldBased.mask;
        }
        int i10 = 1;
        if (Enum.class.isAssignableFrom(cls2) && ((method = c7863a.f24498j) == null || C3363m.m7350a(method) == 1)) {
            return m7650i(cls2, c7863a.f24498j, objectReaderProvider);
        }
        if (Throwable.class.isAssignableFrom(cls2)) {
            c7863a.f24500l |= JSONReader.Feature.IgnoreSetNullValue.mask;
            z10 = false;
        } else {
            z10 = z9;
        }
        boolean z11 = (z10 && cls2.isInterface()) ? false : z10;
        AbstractC3504k[] abstractC3504kArrM7667z = m7667z(cls2, type, c7863a, z11, objectReaderProvider);
        boolean z12 = z11;
        Constructor constructor2 = c7863a.f24496h;
        if (constructor2 != null || c7863a.f24498j != null) {
            return m7647U(cls2, type, objectReaderProvider, c7863a);
        }
        if (c7863a.f24491c != null) {
            return m7646T(cls2, type, objectReaderProvider, c7863a);
        }
        final ArrayList arrayList = new ArrayList();
        BeanUtils.m7810o(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.j5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add((Constructor) obj);
            }
        });
        if (Throwable.class.isAssignableFrom(cls2)) {
            return new C3576q5(cls2, arrayList, abstractC3504kArrM7667z);
        }
        Class<?> declaringClass = cls2.getDeclaringClass();
        int i11 = 0;
        int i12 = -1;
        Constructor constructor3 = null;
        while (true) {
            if (i11 >= arrayList.size()) {
                constructor = constructor2;
                i11 = i12;
                break;
            }
            Constructor constructor4 = (Constructor) arrayList.get(i11);
            if (constructor4.getParameterCount() == 0) {
                constructor3 = constructor4;
            }
            if (declaringClass != null && constructor4.getParameterCount() == i10 && declaringClass.equals(constructor4.getParameterTypes()[0])) {
                constructor = constructor4;
                break;
            }
            if (constructor2 == null || constructor4.getParameterCount() == 0 || constructor2.getParameterCount() < constructor4.getParameterCount()) {
                constructor2 = constructor4;
                i12 = i11;
            }
            i11++;
            i10 = 1;
        }
        if (i11 != -1) {
            arrayList.remove(i11);
        }
        if (constructor != null && constructor.getParameterCount() != 0 && c7863a.f24494f == null) {
            constructor.setAccessible(true);
            String[] strArrM19085b = c7863a.f24499k;
            if (strArrM19085b == null || strArrM19085b.length == 0) {
                strArrM19085b = C5676g.m19085b(constructor);
            }
            String[] strArr = strArrM19085b;
            if (constructor3 != null) {
                i9 = 0;
                for (String str : strArr) {
                    if (str != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= abstractC3504kArrM7667z.length) {
                                break;
                            }
                            AbstractC3504k abstractC3504k = abstractC3504kArrM7667z[i13];
                            if (abstractC3504k != null && str.equals(abstractC3504k.f6543b)) {
                                i9++;
                                break;
                            }
                            i13++;
                        }
                    }
                }
            } else {
                i9 = 0;
            }
            if ((!z12 || !C3711b0.f7087h) && !Throwable.class.isAssignableFrom(cls2) && constructor3 == null && i9 != strArr.length) {
                if (constructor.getParameterCount() == 1) {
                    C7865c c7865c = new C7865c();
                    Iterator<InterfaceC6012e> it2 = objectReaderProvider.f6242i.iterator();
                    while (it2.hasNext()) {
                        InterfaceC6010c interfaceC6010cMo6457b2 = it2.next().mo6457b();
                        if (interfaceC6010cMo6457b2 != null) {
                            interfaceC6010cMo6457b2.mo7481e(c7865c, cls2, constructor, 0, constructor.getParameters()[0]);
                        }
                        cls2 = cls;
                    }
                    if ((c7865c.f24538e & C7865c.f24528o) != 0) {
                        Type type2 = constructor.getGenericParameterTypes()[0];
                        Class<?> cls4 = constructor.getParameterTypes()[0];
                        String str2 = c7865c.f24547n;
                        if (str2 == null || str2.isEmpty()) {
                            jSONSchemaM7720x = null;
                        } else {
                            JSONObject jSONObjectM7157O = C3327d.m7157O(c7865c.f24547n);
                            if (!jSONObjectM7157O.isEmpty()) {
                                jSONSchemaM7720x = JSONSchema.m7720x(jSONObjectM7157O, cls4);
                            }
                        }
                        Object objApply = c7865c.f24545l;
                        if (objApply != null && objApply.getClass() != cls4) {
                            Function functionM7396s = C3359l.m7331q().m7396s(objApply.getClass(), type2);
                            if (functionM7396s == null) {
                                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls4.getName());
                            }
                            objApply = functionM7396s.apply(objApply);
                        }
                        return new C3624u9(cls, type2, cls4, c7865c.f24538e, c7865c.f24535b, objApply, jSONSchemaM7720x, constructor, null, null);
                    }
                }
                return new C3679z9(cls, c7863a.f24489a, c7863a.f24490b, c7863a.f24500l, new C3423d(arrayList, constructor, strArr), arrayList, strArr, m7627A(constructor.getParameters(), strArr), abstractC3504kArrM7667z);
            }
        }
        Supplier<T> supplierM7630D = m7630D(cls);
        Class[] clsArr = c7863a.f24494f;
        return (clsArr == null || clsArr.length == 0) ? cls.isInterface() ? new C3646w9(cls, null, null, 0L, null, null, abstractC3504kArrM7667z) : m7634H(cls, c7863a.f24489a, c7863a.f24500l, JSONSchema.m7720x(C3327d.m7157O(c7863a.f24512x), cls), supplierM7630D, null, abstractC3504kArrM7667z) : m7644R(cls, supplierM7630D, c7863a.f24489a, clsArr, c7863a.f24495g, abstractC3504kArrM7667z);
    }

    /* renamed from: M */
    public <T> InterfaceC3618u3<T> m7639M(Type type) {
        if (type instanceof Class) {
            return m7632F((Class) type);
        }
        Class<?> clsM7913k = C3745s0.m7913k(type);
        return m7636J(clsM7913k, m7630D(clsM7913k), m7666y(clsM7913k, type));
    }

    /* renamed from: P */
    public <T> InterfaceC3618u3<T> m7642P(Class cls, Function<Map<Long, Object>, T> function, AbstractC3504k... abstractC3504kArr) {
        return new C3679z9(cls, null, null, 0L, function, null, null, abstractC3504kArr, null);
    }

    /* renamed from: R */
    public <T> InterfaceC3618u3<T> m7644R(Class<T> cls, Supplier<T> supplier, String str, Class[] clsArr, String[] strArr, AbstractC3504k... abstractC3504kArr) {
        return new C3434da(cls, supplier, str, clsArr, strArr, abstractC3504kArr);
    }

    /* renamed from: T */
    public <T> InterfaceC3618u3<T> m7646T(final Class<T> cls, final Type type, final ObjectReaderProvider objectReaderProvider, C7863a c7863a) throws SecurityException {
        Method method = c7863a.f24492d;
        Function functionM7649h = method != null ? m7649h(method) : null;
        final Class<T> cls2 = c7863a.f24491c;
        String str = c7863a.f24493e;
        if (str == null || str.isEmpty()) {
            str = "with";
        }
        final String str2 = str;
        final int length = str2.length();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final C7865c c7865c = new C7865c();
        BeanUtils.m7791c0(cls2, false, new Consumer() { // from class: com.alibaba.fastjson2.reader.k5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) throws SecurityException {
                C3532m5.m7621b(this.f6611a, c7865c, objectReaderProvider, cls, str2, length, cls2, linkedHashMap, type, (Method) obj);
            }
        });
        AbstractC3504k[] abstractC3504kArr = new AbstractC3504k[linkedHashMap.size()];
        linkedHashMap.values().toArray(abstractC3504kArr);
        Arrays.sort(abstractC3504kArr);
        return m7633G(cls2, 0L, m7630D(cls2), functionM7649h, abstractC3504kArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x017c  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> InterfaceC3618u3<T> m7647U(Class<T> cls, Type type, ObjectReaderProvider objectReaderProvider, C7863a c7863a) throws IOException, SecurityException {
        Parameter[] parameters;
        String[] strArrM19085b;
        C7865c c7865c;
        C3532m5 c3532m5;
        String[] strArr;
        String[] strArr2;
        Function<Map<Long, Object>, T> functionM7651j;
        JSONSchema jSONSchemaM7720x;
        String[] strArr3;
        int i9;
        int i10;
        C7863a c7863a2 = c7863a;
        C7865c c7865c2 = new C7865c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Constructor constructor = c7863a2.f24496h;
        if (constructor != null) {
            parameters = constructor.getParameters();
            strArrM19085b = C5676g.m19085b(c7863a2.f24496h);
        } else {
            parameters = c7863a2.f24498j.getParameters();
            strArrM19085b = C5676g.m19085b(c7863a2.f24498j);
        }
        Parameter[] parameterArr = parameters;
        String[] strArr4 = strArrM19085b;
        int i11 = 0;
        while (true) {
            if (i11 >= parameterArr.length) {
                c7865c = c7865c2;
                c3532m5 = this;
                strArr = strArr4;
                break;
            }
            c7865c2.m25937b();
            Parameter parameter = parameterArr[i11];
            Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
            while (it.hasNext()) {
                InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
                if (interfaceC6010cMo6457b != null) {
                    Constructor constructor2 = c7863a2.f24496h;
                    if (constructor2 != null) {
                        interfaceC6010cMo6457b.mo7481e(c7865c2, cls, constructor2, i11, parameter);
                    } else {
                        interfaceC6010cMo6457b.mo7478b(c7865c2, cls, c7863a2.f24498j, i11, parameter);
                    }
                    c7865c2 = c7865c2;
                }
            }
            C7865c c7865c3 = c7865c2;
            if (parameterArr.length == 1 && (c7865c3.f24538e & C7865c.f24528o) != 0) {
                c7865c = c7865c3;
                strArr = strArr4;
                c3532m5 = this;
                break;
            }
            String name = c7865c3.f24534a;
            if (name == null || name.isEmpty()) {
                String[] strArr5 = c7863a2.f24499k;
                if (strArr5 != null && i11 < strArr5.length) {
                    name = strArr5[i11];
                }
                if (name == null || name.isEmpty()) {
                    name = parameter.getName();
                }
            }
            if (name == null || name.isEmpty()) {
                name = strArr4[i11];
            } else if (!name.startsWith("arg")) {
                strArr4[i11] = name;
            } else if (strArr4 != null && strArr4.length > i11) {
                name = strArr4[i11];
            }
            String str = name;
            Type parameterizedType = parameter.getParameterizedType();
            String[] strArr6 = strArr4;
            linkedHashMap.put(str, m7664w(cls, type, str, i11, c7865c3.f24538e, c7865c3.f24535b, parameterizedType, parameter.getType(), str, parameter, null));
            String[] strArr7 = c7865c3.f24540g;
            if (strArr7 != null) {
                int length = strArr7.length;
                int i12 = 0;
                while (i12 < length) {
                    String str2 = strArr7[i12];
                    if (str.equals(str2)) {
                        strArr3 = strArr7;
                        i9 = length;
                        i10 = i12;
                    } else {
                        String str3 = str;
                        strArr3 = strArr7;
                        i9 = length;
                        i10 = i12;
                        str = str3;
                        a1.d.a(linkedHashMap, str2, m7664w(cls, type, str2, i11, c7865c3.f24538e, c7865c3.f24535b, parameterizedType, parameter.getType(), str3, parameter, null));
                    }
                    i12 = i10 + 1;
                    strArr7 = strArr3;
                    length = i9;
                }
            }
            i11++;
            c7865c2 = c7865c3;
            strArr4 = strArr6;
            c7863a2 = c7863a;
        }
        if (parameterArr.length != 1 || (c7865c.f24538e & C7865c.f24528o) == 0) {
            Constructor constructor3 = c7863a.f24496h;
            if (constructor3 != null) {
                strArr2 = strArr;
                functionM7651j = c3532m5.m7628B(constructor3, c7863a.f24497i, strArr2);
            } else {
                strArr2 = strArr;
                functionM7651j = c3532m5.m7651j(c7863a.f24498j, strArr2);
            }
            Function<Map<Long, Object>, T> function = functionM7651j;
            AbstractC3504k[] abstractC3504kArr = new AbstractC3504k[linkedHashMap.size()];
            linkedHashMap.values().toArray(abstractC3504kArr);
            AbstractC3504k[] abstractC3504kArrM7666y = m7666y(cls, type);
            Arrays.sort(abstractC3504kArrM7666y);
            Arrays.sort(abstractC3504kArr);
            return new C3679z9(cls, c7863a.f24489a, c7863a.f24490b, c7863a.f24500l, function, null, strArr2, abstractC3504kArr, abstractC3504kArrM7666y);
        }
        Constructor constructor4 = c7863a.f24496h;
        Type type2 = constructor4 == null ? c7863a.f24498j.getGenericParameterTypes()[0] : constructor4.getGenericParameterTypes()[0];
        Constructor constructor5 = c7863a.f24496h;
        Class<?> cls2 = constructor5 == null ? c7863a.f24498j.getParameterTypes()[0] : constructor5.getParameterTypes()[0];
        String str4 = c7865c.f24547n;
        if (str4 == null || str4.isEmpty()) {
            jSONSchemaM7720x = null;
        } else {
            JSONObject jSONObjectM7157O = C3327d.m7157O(c7865c.f24547n);
            if (!jSONObjectM7157O.isEmpty()) {
                jSONSchemaM7720x = JSONSchema.m7720x(jSONObjectM7157O, cls2);
            }
        }
        JSONSchema jSONSchema = jSONSchemaM7720x;
        Object objApply = c7865c.f24545l;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM7396s = C3359l.m7331q().m7396s(objApply.getClass(), type2);
            if (functionM7396s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM7396s.apply(objApply);
        }
        return new C3624u9(cls, type2, cls2, c7865c.f24538e, c7865c.f24535b, objApply, jSONSchema, c7863a.f24496h, c7863a.f24498j, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0014, B:10:0x0018, B:12:0x0022, B:17:0x002b, B:19:0x0031, B:21:0x003d, B:23:0x0047), top: B:27:0x0014 }] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC3618u3 m7648V(ObjectReaderProvider objectReaderProvider, Class cls, C7863a c7863a) {
        Field declaredField;
        Class cls2;
        if ((c7863a.f24500l & C7865c.f24533t) == 0) {
            return null;
        }
        String str = c7863a.f24488C;
        if (str == null) {
            str = "objectReader";
        }
        try {
            if (!c7863a.f24507s || (cls2 = objectReaderProvider.f6238e.get(cls)) == null) {
                declaredField = null;
                if (declaredField == null) {
                    declaredField = cls.getDeclaredField(str);
                }
                if (declaredField != null && InterfaceC3618u3.class.isAssignableFrom(declaredField.getType()) && Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    return (InterfaceC3618u3) declaredField.get(null);
                }
            } else {
                try {
                    declaredField = cls2.getDeclaredField(str);
                } catch (NoSuchFieldException | SecurityException unused) {
                }
                if (declaredField == null) {
                }
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    return (InterfaceC3618u3) declaredField.get(null);
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC3618u3 m7650i(Class cls, Method method, ObjectReaderProvider objectReaderProvider) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Class clsMo7378a;
        C7865c c7865c = new C7865c();
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        HashMap map = new HashMap();
        for (int i9 = 0; enumArr != null && i9 < enumArr.length; i9++) {
            Enum r42 = enumArr[i9];
            String strName = r42.name();
            map.put(Long.valueOf(C3753x.m7964a(strName)), r42);
            try {
                c7865c.m25937b();
                Field field = cls.getField(strName);
                Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
                while (it.hasNext()) {
                    InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
                    if (interfaceC6010cMo6457b != null) {
                        interfaceC6010cMo6457b.mo7480d(c7865c, cls, field);
                    }
                }
                String str = c7865c.f24534a;
                if (str != null && !str.isEmpty() && !str.equals(strName)) {
                    a1.d.a(map, Long.valueOf(C3753x.m7964a(str)), r42);
                }
                String[] strArr = c7865c.f24540g;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (str2 != null && !str2.isEmpty()) {
                            a1.d.a(map, Long.valueOf(C3753x.m7964a(str2)), r42);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        for (int i10 = 0; enumArr != null && i10 < enumArr.length; i10++) {
            Enum r32 = enumArr[i10];
            a1.d.a(map, Long.valueOf(C3753x.m7966c(r32.name())), r32);
        }
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            jArr[i11] = ((Long) it2.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        Member memberM7760A = BeanUtils.m7760A(cls, objectReaderProvider);
        if (memberM7760A == null && objectReaderProvider.f6242i.size() > 0 && (clsMo7378a = objectReaderProvider.mo7378a(cls)) != null) {
            Member memberM7760A2 = BeanUtils.m7760A(clsMo7378a, objectReaderProvider);
            if (memberM7760A2 instanceof Field) {
                try {
                    memberM7760A = cls.getField(memberM7760A2.getName());
                } catch (NoSuchFieldException | NoSuchMethodException unused2) {
                }
            } else if (memberM7760A2 instanceof Method) {
                memberM7760A = cls.getMethod(memberM7760A2.getName(), null);
            }
        }
        Member member = memberM7760A;
        Enum[] enumArr2 = new Enum[size];
        for (int i12 = 0; i12 < size; i12++) {
            enumArr2[i12] = (Enum) map.get(Long.valueOf(jArr[i12]));
        }
        if (method == null && member == null && enumArr != null && enumArr.length == 2) {
            Enum r14 = enumArr[0];
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                if (enumArr2[i14] == r14) {
                    i13++;
                }
            }
            if (i13 == 2) {
                return new C3566p6(cls, enumArr2, enumArr, jArr);
            }
        }
        return new C3577q6(cls, method, member, enumArr2, enumArr, jArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[ORIG_RETURN, RETURN] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7660s(Class cls, Type type, String str, C7865c c7865c, Field field, Map<String, AbstractC3504k> map, ObjectReaderProvider objectReaderProvider) throws SecurityException {
        String str2;
        String strM7817v;
        AbstractC3504k abstractC3504kM7654m;
        String str3;
        AbstractC3504k abstractC3504k;
        String[] strArr;
        int i9;
        Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
        while (it.hasNext()) {
            InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
            if (interfaceC6010cMo6457b != null) {
                interfaceC6010cMo6457b.mo7480d(c7865c, cls, field);
            }
        }
        if (c7865c.f24539f) {
            return;
        }
        String str4 = c7865c.f24534a;
        if (str4 == null || str4.isEmpty()) {
            String name = field.getName();
            if (str == null) {
                str2 = name;
                Type genericType = field.getGenericType();
                Class<?> type2 = field.getType();
                abstractC3504kM7654m = m7654m(cls, type, str2, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, genericType, type2, field, c7865c.m25936a());
                str3 = str2;
                abstractC3504k = (AbstractC3504k) a1.d.a(map, str3, abstractC3504kM7654m);
                if (abstractC3504k != null && abstractC3504kM7654m.compareTo(abstractC3504k) > 0) {
                    map.put(str3, abstractC3504kM7654m);
                }
                strArr = c7865c.f24540g;
                if (strArr == null) {
                    int length = strArr.length;
                    int i10 = 0;
                    while (i10 < length) {
                        String str5 = strArr[i10];
                        if (str3.equals(str5)) {
                            i9 = i10;
                        } else {
                            i9 = i10;
                            a1.d.a(map, str5, m7654m(cls, type, str5, c7865c.f24537d, c7865c.f24538e, null, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, genericType, type2, field, null));
                        }
                        i10 = i9 + 1;
                    }
                    return;
                }
                return;
            }
            strM7817v = BeanUtils.m7817v(name, str);
        } else {
            strM7817v = c7865c.f24534a;
        }
        str2 = strM7817v;
        Type genericType2 = field.getGenericType();
        Class<?> type22 = field.getType();
        abstractC3504kM7654m = m7654m(cls, type, str2, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, genericType2, type22, field, c7865c.m25936a());
        str3 = str2;
        abstractC3504k = (AbstractC3504k) a1.d.a(map, str3, abstractC3504kM7654m);
        if (abstractC3504k != null) {
            map.put(str3, abstractC3504kM7654m);
        }
        strArr = c7865c.f24540g;
        if (strArr == null) {
        }
    }

    /* renamed from: t */
    public void m7661t(Class cls, Type type, String str, String[] strArr, C7865c c7865c, Method method, Map<String, AbstractC3504k> map, ObjectReaderProvider objectReaderProvider) throws SecurityException {
        String strM7787a0;
        char cCharAt;
        String[] strArr2;
        int i9;
        int i10;
        String str2;
        InterfaceC3618u3 interfaceC3618u3M7393p;
        Iterator<InterfaceC6012e> it = objectReaderProvider.f6242i.iterator();
        while (it.hasNext()) {
            InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
            if (interfaceC6010cMo6457b != null) {
                interfaceC6010cMo6457b.mo7479c(c7865c, cls, method);
            }
        }
        if (c7865c.f24539f) {
            return;
        }
        String str3 = c7865c.f24534a;
        if (str3 == null || str3.isEmpty()) {
            String name = method.getName();
            strM7787a0 = name.startsWith("set") ? BeanUtils.m7787a0(name, str) : BeanUtils.m7769J(method, str);
            int length = strM7787a0.length();
            char cCharAt2 = length > 0 ? strM7787a0.charAt(0) : (char) 0;
            if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strM7787a0.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = strM7787a0.toCharArray();
                if (length == 1) {
                    charArray[0] = (char) (charArray[0] - ' ');
                } else {
                    charArray[0] = (char) (charArray[0] + ' ');
                }
                Field fieldM7820y = BeanUtils.m7820y(cls, new String(charArray));
                if (fieldM7820y != null) {
                    if (Modifier.isPublic(fieldM7820y.getModifiers())) {
                        strM7787a0 = fieldM7820y.getName();
                    } else if (length == 1) {
                        c7865c.f24540g = new String[]{strM7787a0};
                        strM7787a0 = fieldM7820y.getName();
                    }
                }
            }
        } else {
            strM7787a0 = c7865c.f24534a;
        }
        if (strArr != null && strArr.length > 0) {
            int i11 = 0;
            while (true) {
                if (i11 < strArr.length) {
                    if (strM7787a0.equals(strArr[i11])) {
                        c7865c.f24537d = i11;
                        break;
                    }
                    i11++;
                } else if (c7865c.f24537d == 0) {
                    c7865c.f24537d = strArr.length;
                }
            }
        }
        int iM7350a = C3363m.m7350a(method);
        if (iM7350a == 0) {
            String str4 = strM7787a0;
            AbstractC3504k abstractC3504kM7663v = m7663v(cls, type, str4, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, method.getGenericReturnType(), method.getReturnType(), method, c7865c.m25936a());
            AbstractC3504k abstractC3504k = (AbstractC3504k) a1.d.a(map, str4, abstractC3504kM7663v);
            if (abstractC3504k == null || abstractC3504k.compareTo(abstractC3504kM7663v) <= 0) {
                return;
            }
            map.put(str4, abstractC3504kM7663v);
            return;
        }
        if (iM7350a == 2) {
            Class<?> cls2 = method.getParameterTypes()[1];
            Type type2 = method.getGenericParameterTypes()[1];
            method.setAccessible(true);
            C3515l c3515l = new C3515l(type2, cls2, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, null, method);
            map.put(c3515l.f6543b, c3515l);
            return;
        }
        Type type3 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        InterfaceC3618u3 interfaceC3618u3M25936a = c7865c.m25936a();
        InterfaceC3618u3 interfaceC3618u3 = (interfaceC3618u3M25936a != null || !(cls3 == Long.TYPE || cls3 == Long.class) || (interfaceC3618u3M7393p = objectReaderProvider.m7393p(Long.class)) == C3479h7.f6416c) ? interfaceC3618u3M25936a : interfaceC3618u3M7393p;
        String str5 = strM7787a0;
        AbstractC3504k abstractC3504kM7663v2 = m7663v(cls, type, str5, c7865c.f24537d, c7865c.f24538e, c7865c.f24535b, c7865c.f24546m, c7865c.f24545l, c7865c.f24547n, type3, cls3, method, interfaceC3618u3);
        String str6 = str5;
        AbstractC3504k abstractC3504k2 = (AbstractC3504k) a1.d.a(map, str6, abstractC3504kM7663v2);
        if (abstractC3504k2 != null && abstractC3504k2.compareTo(abstractC3504kM7663v2) > 0) {
            map.put(str6, abstractC3504kM7663v2);
        }
        C7865c c7865c2 = c7865c;
        String[] strArr3 = c7865c2.f24540g;
        if (strArr3 != null) {
            int length2 = strArr3.length;
            int i12 = 0;
            while (i12 < length2) {
                int i13 = length2;
                String str7 = strArr3[i12];
                if (str6.equals(str7)) {
                    str2 = str6;
                    strArr2 = strArr3;
                    i10 = i12;
                    i9 = i13;
                } else {
                    strArr2 = strArr3;
                    i9 = i13;
                    i10 = i12;
                    str2 = str6;
                    a1.d.a(map, str7, m7663v(cls, type, str7, c7865c2.f24537d, c7865c2.f24538e, c7865c2.f24535b, c7865c2.f24546m, c7865c2.f24545l, c7865c2.f24547n, type3, cls3, method, interfaceC3618u3));
                }
                i12 = i10 + 1;
                c7865c2 = c7865c;
                str6 = str2;
                strArr3 = strArr2;
                length2 = i9;
            }
        }
    }

    /* renamed from: w */
    public <T> AbstractC3504k m7664w(Class<T> cls, Type type, String str, int i9, long j9, String str2, Type type2, Class cls2, String str3, Parameter parameter, JSONSchema jSONSchema) {
        return (type2 == Byte.TYPE || type2 == Byte.class) ? new C3450f2(str, cls2, str3, parameter, i9, j9, str2, jSONSchema) : (type2 == Short.TYPE || type2 == Short.class) ? new C3461g1(str, cls2, str3, parameter, i9, j9, str2, jSONSchema) : (type2 == Integer.TYPE || type2 == Integer.class) ? new C3539n1(str, cls2, str3, parameter, i9, j9, str2, jSONSchema) : (type2 == Long.TYPE || type2 == Long.class) ? new C3638w1(str, cls2, str3, parameter, i9, j9, str2, jSONSchema) : new C3403b3(str, type2, cls2, str3, parameter, i9, j9, str2, jSONSchema);
    }

    /* renamed from: z */
    public <T> AbstractC3504k[] m7667z(final Class<T> cls, final Type type, C7863a c7863a, boolean z9, final ObjectReaderProvider objectReaderProvider) throws SecurityException {
        ObjectReaderProvider objectReaderProvider2;
        if (c7863a == null) {
            c7863a = new C7863a();
            objectReaderProvider2 = objectReaderProvider;
            Iterator<InterfaceC6012e> it = objectReaderProvider2.f6242i.iterator();
            while (it.hasNext()) {
                InterfaceC6010c interfaceC6010cMo6457b = it.next().mo6457b();
                if (interfaceC6010cMo6457b != null) {
                    interfaceC6010cMo6457b.mo7477a(c7863a, cls);
                }
            }
        } else {
            objectReaderProvider2 = objectReaderProvider;
        }
        final String str = c7863a.f24503o;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final long j9 = c7863a.f24500l;
        final C7865c c7865c = new C7865c();
        final String[] strArr = c7863a.f24505q;
        if (z9) {
            final ObjectReaderProvider objectReaderProvider3 = objectReaderProvider2;
            BeanUtils.m7812q(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.f5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C3532m5.m7620a(this.f6368a, c7865c, j9, cls, type, str, linkedHashMap, objectReaderProvider3, (Field) obj);
                }
            });
        } else {
            BeanUtils.m7818w(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.g5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C3532m5.m7626g(this.f6392a, c7865c, j9, cls, type, str, linkedHashMap, objectReaderProvider, (Field) obj);
                }
            });
            Consumer consumer = new Consumer() { // from class: com.alibaba.fastjson2.reader.h5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C3532m5.m7624e(this.f6407a, c7865c, j9, cls, type, str, strArr, linkedHashMap, objectReaderProvider, (Method) obj);
                }
            };
            linkedHashMap = linkedHashMap;
            BeanUtils.m7789b0(cls, consumer);
            if (cls.isInterface()) {
                Consumer consumer2 = new Consumer() { // from class: com.alibaba.fastjson2.reader.i5
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws SecurityException {
                        C3532m5.m7625f(this.f6459a, c7865c, j9, cls, type, str, strArr, linkedHashMap, objectReaderProvider, (Method) obj);
                    }
                };
                linkedHashMap = linkedHashMap;
                BeanUtils.m7770K(cls, consumer2);
            }
        }
        AbstractC3504k[] abstractC3504kArr = new AbstractC3504k[linkedHashMap.size()];
        linkedHashMap.values().toArray(abstractC3504kArr);
        Arrays.sort(abstractC3504kArr);
        return abstractC3504kArr;
    }

    /* renamed from: a */
    public static /* synthetic */ void m7620a(C3532m5 c3532m5, C7865c c7865c, long j9, Class cls, Type type, String str, Map map, ObjectReaderProvider objectReaderProvider, Field field) throws SecurityException {
        c3532m5.getClass();
        c7865c.m25937b();
        c7865c.f24538e = j9 | c7865c.f24538e | JSONReader.Feature.FieldBased.mask;
        c3532m5.m7660s(cls, type, str, c7865c, field, map, objectReaderProvider);
    }

    /* renamed from: e */
    public static /* synthetic */ void m7624e(C3532m5 c3532m5, C7865c c7865c, long j9, Class cls, Type type, String str, String[] strArr, Map map, ObjectReaderProvider objectReaderProvider, Method method) throws SecurityException {
        c3532m5.getClass();
        c7865c.m25937b();
        c7865c.f24538e = j9 | c7865c.f24538e;
        c3532m5.m7661t(cls, type, str, strArr, c7865c, method, map, objectReaderProvider);
    }

    /* renamed from: f */
    public static /* synthetic */ void m7625f(C3532m5 c3532m5, C7865c c7865c, long j9, Class cls, Type type, String str, String[] strArr, Map map, ObjectReaderProvider objectReaderProvider, Method method) throws SecurityException {
        c3532m5.getClass();
        c7865c.m25937b();
        c7865c.f24538e = j9 | c7865c.f24538e;
        c3532m5.m7661t(cls, type, str, strArr, c7865c, method, map, objectReaderProvider);
    }

    /* renamed from: g */
    public static /* synthetic */ void m7626g(C3532m5 c3532m5, C7865c c7865c, long j9, Class cls, Type type, String str, Map map, ObjectReaderProvider objectReaderProvider, Field field) throws SecurityException {
        c3532m5.getClass();
        c7865c.m25937b();
        c7865c.f24538e = j9 | c7865c.f24538e;
        c3532m5.m7660s(cls, type, str, c7865c, field, map, objectReaderProvider);
    }

    /* renamed from: D */
    public <T> Supplier<T> m7630D(Class<T> cls) {
        if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return new C3435e(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Throwable th) {
            throw new JSONException("get constructor error, class " + cls.getName(), th);
        }
    }

    /* renamed from: K */
    public <T> InterfaceC3618u3<T> m7637K(Class<T> cls, boolean z9) {
        return m7635I(cls, cls, z9, C3359l.m7331q());
    }

    /* renamed from: L */
    public <T> InterfaceC3618u3<T> m7638L(Class<T> cls, AbstractC3504k... abstractC3504kArr) {
        return m7634H(cls, null, 0L, null, m7630D(cls), null, abstractC3504kArr);
    }

    /* renamed from: N */
    public <T> InterfaceC3618u3<T> m7640N(Method method, String... strArr) {
        return new C3679z9(null, null, null, 0L, m7651j(method, strArr), null, strArr, m7627A(method.getParameters(), strArr), null);
    }

    /* renamed from: O */
    public <T> InterfaceC3618u3<T> m7641O(Class cls, Constructor constructor, String[] strArr, AbstractC3504k[] abstractC3504kArr, AbstractC3504k[] abstractC3504kArr2) {
        return new C3679z9(cls, null, null, 0L, m7629C(constructor, strArr), null, strArr, abstractC3504kArr, abstractC3504kArr2);
    }

    /* renamed from: Q */
    public <T> InterfaceC3618u3<T> m7643Q(Constructor constructor, String... strArr) throws SecurityException {
        return m7642P(constructor.getDeclaringClass(), m7629C(constructor, strArr), m7627A(constructor.getParameters(), strArr));
    }

    /* renamed from: S */
    public <T> InterfaceC3618u3<T> m7645S(Class<T> cls, Class[] clsArr, AbstractC3504k... abstractC3504kArr) {
        return new C3434da(cls, m7630D(cls), C7585p2.f23450x, clsArr, null, abstractC3504kArr);
    }

    /* renamed from: k */
    public <T> AbstractC3504k m7652k(Class<T> cls, String str, String str2, Type type, Class cls2, Method method) {
        return m7662u(cls, str, str2, type, cls2, method);
    }

    /* renamed from: n */
    public <T> AbstractC3504k<T> m7655n(Class cls, Type type, String str, long j9, String str2, Type type2, Class cls2, Field field) {
        return m7654m(cls, type, str, 0, j9, str2, null, null, null, type2, field.getType(), field, null);
    }

    /* renamed from: p */
    public <T> AbstractC3504k<T> m7657p(String str, String str2, Type type, Field field) {
        Class<?> declaringClass = field.getDeclaringClass();
        return m7655n(declaringClass, declaringClass, str, 0L, str2, type, field.getType(), field);
    }
}
