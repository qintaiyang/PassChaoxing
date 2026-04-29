package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.AbstractC4285v2;
import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import io.noties.markwon.ext.latex.C34207e;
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
import p1035w1.C41018p2;
import p1141z0.C41819a;
import p1141z0.C41821c;
import p501d1.C32358g;
import p642i1.InterfaceC33754c;
import p642i1.InterfaceC33756e;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.m5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4058m5 {

    /* renamed from: a */
    public static final C4058m5 f8377a = new C4058m5();

    /* renamed from: c */
    public static /* synthetic */ Object m10904c(Method method, Object obj) {
        try {
            return method.invoke(obj, null);
        } catch (Throwable th2) {
            throw new JSONException("create instance error", th2);
        }
    }

    /* renamed from: B */
    public <T> Function<Map<Long, Object>, T> m10910B(Constructor constructor, Constructor constructor2, String... strArr) throws SecurityException {
        if (constructor2 == null) {
            constructor.setAccessible(true);
        } else {
            constructor2.setAccessible(true);
        }
        return new C3949d(constructor, constructor2, strArr);
    }

    /* renamed from: C */
    public <T> Function<Map<Long, Object>, T> m10911C(Constructor constructor, String... strArr) throws SecurityException {
        constructor.setAccessible(true);
        return new C3949d(constructor, strArr);
    }

    /* renamed from: F */
    public <T> InterfaceC4144u3<T> m10914F(Class<T> cls) {
        return m10917I(cls, cls, false, C3885l.m10613q());
    }

    /* renamed from: G */
    public <T> InterfaceC4144u3<T> m10915G(Class<T> cls, long j11, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        return m10916H(cls, null, j11, null, supplier, function, abstractC4030kArr);
    }

    /* renamed from: J */
    public <T> InterfaceC4144u3<T> m10918J(Class<T> cls, Supplier<T> supplier, AbstractC4030k... abstractC4030kArr) {
        return m10916H(cls, null, 0L, null, supplier, null, abstractC4030kArr);
    }

    /* renamed from: h */
    public <T, R> Function<T, R> m10931h(final Method method) throws SecurityException {
        method.setAccessible(true);
        return new Function() { // from class: com.alibaba.fastjson2.reader.l5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C4058m5.m10904c(method, obj);
            }
        };
    }

    /* renamed from: j */
    public <T> Function<Map<Long, Object>, T> m10933j(Method method, String... strArr) throws SecurityException {
        method.setAccessible(true);
        return new C3985g(method, strArr);
    }

    /* renamed from: l */
    public <T> AbstractC4030k m10935l(Class<T> cls, String str, Type type, Class cls2, Method method) {
        return m10945v(cls, cls, str, 0, 0L, null, null, null, null, type, cls2, method, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC4030k<T> m10936m(Class cls, Type type, String str, int i11, long j11, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Field field, InterfaceC4144u3 interfaceC4144u3) throws SecurityException {
        JSONSchema jSONSchemaM11002x;
        Type typeM11043B;
        Class<?> clsM11195k;
        Object objApply = obj;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM10678s = C3885l.m10613q().m10678s(objApply.getClass(), type2);
            if (functionM10678s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM10678s.apply(objApply);
        }
        Object obj2 = objApply;
        Type type3 = null;
        if (str3 == null || str3.isEmpty()) {
            jSONSchemaM11002x = null;
        } else {
            JSONObject jSONObjectM10439O = C3853d.m10439O(str3);
            if (!jSONObjectM10439O.isEmpty()) {
                jSONSchemaM11002x = JSONSchema.m11002x(jSONObjectM10439O, cls2);
            }
        }
        if (field != null) {
            String name = cls.getName();
            if (!name.startsWith("java.lang") && !name.startsWith("java.time")) {
                field.setAccessible(true);
            }
        }
        if (interfaceC4144u3 != null) {
            C4176x2 c4176x2 = new C4176x2(str, type2, cls2, i11, j11 | C41821c.f151791r, str2, obj2, jSONSchemaM11002x, field);
            c4176x2.f8657u = interfaceC4144u3;
            return c4176x2;
        }
        if (cls2 == Integer.TYPE) {
            return new C4087p1(str, cls2, i11, str2, (Integer) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Integer.class) {
            return new C4032k1(str, cls2, i11, j11, str2, (Integer) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Long.TYPE) {
            return new C4186y1(str, cls2, i11, j11, str2, (Long) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Long.class) {
            return new C4131t1(str, cls2, i11, j11, str2, (Long) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Short.TYPE) {
            return new C3999h1(str, cls2, i11, j11, str2, (Short) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Short.class) {
            return new C3951d1(str, cls2, i11, j11, str2, (Short) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Boolean.TYPE) {
            return new C3986g0(str, cls2, i11, j11, str2, (Boolean) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Boolean.class) {
            return new C3938c0(str, cls2, i11, j11, str2, (Boolean) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Byte.TYPE) {
            return new C3988g2(str, cls2, i11, j11, str2, (Byte) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Byte.class) {
            return new C3940c2(str, cls2, i11, j11, str2, (Byte) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Float.TYPE) {
            return new C4174x0(str, cls2, i11, j11, str2, (Float) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Float.class) {
            return new C4152v0(str, cls2, i11, j11, str2, (Float) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Double.TYPE) {
            return new C4108r0(str, cls2, i11, j11, str2, (Double) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Double.class) {
            return new C4086p0(str, cls2, i11, j11, str2, (Double) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Character.TYPE) {
            return new C4009i0(str, i11, j11, str2, (Character) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == BigDecimal.class) {
            return new C4151v(str, cls2, i11, j11, str2, (BigDecimal) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == BigInteger.class) {
            return new C4195z(str, cls2, i11, j11, str2, (BigInteger) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == String.class) {
            return new C3941c3(str, cls2, i11, j11, str2, (String) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == Date.class) {
            return new C4053m0(str, cls2, i11, j11, str2, locale, (Date) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == AtomicBoolean.class) {
            return new C4052m(str, cls2, i11, str2, (AtomicBoolean) obj2, jSONSchemaM11002x, field);
        }
        if (cls2 == AtomicReference.class) {
            return new C4129t(str, type2, cls2, i11, str2, jSONSchemaM11002x, field);
        }
        if (type2 instanceof Class) {
            typeM11043B = null;
            clsM11195k = null;
        } else {
            typeM11043B = BeanUtils.m11043B(AbstractC4285v2.m11272b(type), cls, field, type2);
            clsM11195k = C4271s0.m11195k(typeM11043B);
        }
        boolean zIsFinal = Modifier.isFinal(field.getModifiers());
        if (!Collection.class.isAssignableFrom(cls2)) {
            Class<?> cls3 = clsM11195k;
            if (Map.class.isAssignableFrom(cls2) && (typeM11043B instanceof ParameterizedType) && ((ParameterizedType) typeM11043B).getActualTypeArguments().length == 2 && zIsFinal && (!C4237b0.f8814h || (j11 & JSONReader.Feature.FieldBased.mask) == 0)) {
                return new C4055m2(str, typeM11043B, cls3, i11, j11, str2, jSONSchemaM11002x, field);
            }
            if (zIsFinal) {
                if (cls2 == int[].class) {
                    return new C4076o1(str, cls2, i11, j11, str2, (int[]) obj2, jSONSchemaM11002x, field);
                }
                if (cls2 == long[].class) {
                    return new C4175x1(str, cls2, i11, j11, str2, (long[]) obj2, jSONSchemaM11002x, field);
                }
            }
            return cls3 != null ? C4237b0.f8814h ? new C4187y2(str, typeM11043B, cls2, i11, j11, str2, obj2, jSONSchemaM11002x, field) : new C4176x2(str, typeM11043B, cls2, i11, j11, str2, obj2, jSONSchemaM11002x, field) : C4237b0.f8814h ? new C4187y2(str, type2, cls2, i11, j11, str2, obj2, jSONSchemaM11002x, field) : new C4176x2(str, type2, cls2, i11, j11, str2, obj2, jSONSchemaM11002x, field);
        }
        if (typeM11043B instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) typeM11043B).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type4 = actualTypeArguments[0];
                Type type5 = typeM11043B;
                Class<?> clsM11195k2 = C4271s0.m11195k(type4);
                if (clsM11195k2 != String.class) {
                    Class<?> cls4 = clsM11195k;
                    return C4237b0.f8814h ? new C4033k2(str, type5, cls4, type4, clsM11195k2, i11, j11, str2, locale, (Collection) obj2, jSONSchemaM11002x, field) : new C4022j2(str, type5, cls4, type4, clsM11195k2, i11, j11, str2, locale, (Collection) obj2, jSONSchemaM11002x, null, field, null);
                }
                if (zIsFinal) {
                    return (!C4237b0.f8814h || (j11 & JSONReader.Feature.FieldBased.mask) == 0) ? new C4031k0(str, type5, clsM11195k, i11, j11, str2, jSONSchemaM11002x, field) : new C4033k2(str, type5, clsM11195k, String.class, String.class, i11, j11, str2, locale, null, jSONSchemaM11002x, field);
                }
                Class<?> cls5 = clsM11195k;
                return C4237b0.f8814h ? new C4033k2(str, type5, cls5, String.class, String.class, i11, j11, str2, locale, null, jSONSchemaM11002x, field) : new C4022j2(str, type5, cls5, String.class, String.class, i11, j11, str2, locale, null, jSONSchemaM11002x, null, field, null);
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
        Class<?> clsM11190f = C4271s0.m11190f(type3);
        return C4237b0.f8814h ? new C4033k2(str, type2, cls2, type3, clsM11190f, i11, j11, str2, locale, (Collection) obj2, jSONSchemaM11002x, field) : new C4022j2(str, type2, cls2, type3, clsM11190f, i11, j11, str2, locale, (Collection) obj2, jSONSchemaM11002x, null, field, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a1  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T, V> AbstractC4030k m10938o(Class cls, Type type, String str, Type type2, Class<V> cls2, int i11, long j11, String str2, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer, InterfaceC4144u3 interfaceC4144u3) {
        Type typeM11043B;
        Class<?> clsM11195k;
        Type type3;
        Class cls3;
        if (cls2 == Integer.class) {
            return new C4043l1(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Long.class) {
            return new C4142u1(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == String.class) {
            return new C3953d3(str, cls2, i11, j11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Boolean.class) {
            return new C3950d0(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Short.class) {
            return new C3963e1(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Byte.class) {
            return new C3952d2(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == BigDecimal.class) {
            return new C4173x(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == BigInteger.class) {
            return new C3914a0(str, cls2, i11, str2, null, obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Number.class) {
            return new C4077o2(str, cls2, i11, str2, null, (Number) obj, jSONSchema, method, biConsumer);
        }
        if (cls2 == Date.class) {
            return new C4064n0(str, cls2, i11, j11, str2, null, (Date) obj, jSONSchema, method, biConsumer);
        }
        if (type2 instanceof Class) {
            typeM11043B = null;
            clsM11195k = null;
        } else {
            typeM11043B = BeanUtils.m11043B(AbstractC4285v2.m11272b(type), cls, method, type2);
            clsM11195k = C4271s0.m11195k(typeM11043B);
        }
        if (cls2 != List.class && cls2 != ArrayList.class) {
            return typeM11043B != null ? new C3917a3(str, typeM11043B, cls2, i11, j11, str2, null, obj, jSONSchema, method, biConsumer, interfaceC4144u3) : new C3917a3(str, type2, cls2, i11, j11, str2, null, obj, jSONSchema, method, biConsumer, interfaceC4144u3);
        }
        Type type4 = typeM11043B;
        if (type4 instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type4).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type5 = actualTypeArguments[0];
                Class<?> clsM11195k2 = C4271s0.m11195k(type5);
                if (clsM11195k2 == String.class) {
                    return new C4022j2(str, type4, clsM11195k, String.class, String.class, i11, j11, str2, null, obj, jSONSchema, method, null, biConsumer);
                }
                type3 = type5;
                cls3 = clsM11195k2;
            } else {
                type3 = Object.class;
                cls3 = type3;
            }
        }
        return new C4022j2(str, type4, clsM11195k, type3, cls3, i11, j11, str2, null, obj, jSONSchema, method, null, biConsumer);
    }

    /* renamed from: q */
    public <T, V> AbstractC4030k m10940q(String str, Type type, Class<V> cls, Method method, BiConsumer<T, V> biConsumer) {
        return m10938o(null, null, str, type, cls, 0, 0L, null, null, null, method, biConsumer, null);
    }

    /* renamed from: r */
    public <T> AbstractC4030k<T> m10941r(String str, Type type, Field field) {
        return m10939p(str, null, type, field);
    }

    /* renamed from: u */
    public <T> AbstractC4030k m10944u(Class<T> cls, String str, String str2, Type type, Class cls2, Method method) {
        return m10945v(cls, cls, str, 0, 0L, str2, null, null, null, type, cls2, method, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> AbstractC4030k m10945v(Class<T> cls, Type type, String str, int i11, long j11, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Method method, InterfaceC4144u3 interfaceC4144u3) throws SecurityException {
        JSONSchema jSONSchemaM11002x;
        Method method2;
        Class cls3;
        Type type3;
        Class<?> clsM11195k;
        Object objApply = obj;
        if (method != null) {
            method.setAccessible(true);
        }
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM10678s = C3885l.m10613q().m10678s(objApply.getClass(), type2);
            if (functionM10678s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM10678s.apply(objApply);
        }
        Object obj2 = objApply;
        Type typeM11043B = null;
        if (str3 == null || str3.isEmpty()) {
            jSONSchemaM11002x = null;
        } else {
            JSONObject jSONObjectM10439O = C3853d.m10439O(str3);
            if (!jSONObjectM10439O.isEmpty()) {
                jSONSchemaM11002x = JSONSchema.m11002x(jSONObjectM10439O, cls2);
            }
        }
        if (interfaceC4144u3 != null) {
            C4165w2 c4165w2 = new C4165w2(str, type2, cls2, i11, j11 | C41821c.f151791r, str2, locale, obj2, jSONSchemaM11002x, method, null, null);
            c4165w2.f8657u = interfaceC4144u3;
            return c4165w2;
        }
        if (type2 == Boolean.TYPE) {
            return new C3998h0(str, type2, cls2, i11, j11, str2, (Boolean) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Boolean.class) {
            return new C3962e0(str, type2, cls2, i11, j11, str2, locale, (Boolean) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Byte.TYPE) {
            return new C4011i2(str, type2, cls2, i11, j11, str2, locale, (Byte) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Short.TYPE) {
            return new C4021j1(str, type2, cls2, i11, j11, str2, locale, (Short) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Integer.TYPE) {
            return new C4120s1(str, type2, cls2, i11, j11, str2, (Integer) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Long.TYPE) {
            return new C3928b2(str, type2, cls2, i11, j11, str2, locale, (Long) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Float.TYPE) {
            return new C4196z0(str, type2, cls2, i11, j11, str2, locale, (Float) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Double.TYPE) {
            return new C4141u0(str, type2, cls2, i11, j11, str2, locale, (Double) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Byte.class) {
            return new C3964e2(str, type2, cls2, i11, j11, str2, locale, (Byte) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Short.class) {
            return new C3975f1(str, type2, cls2, i11, j11, str2, locale, (Short) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Integer.class) {
            return new C4054m1(str, type2, cls2, i11, j11, str2, locale, (Integer) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Long.class) {
            return new C4153v1(str, type2, cls2, i11, j11, str2, locale, (Long) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Float.class) {
            return new C4163w0(str, type2, cls2, i11, j11, str2, locale, (Float) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == Double.class) {
            return new C4097q0(str, type2, cls2, i11, j11, str2, (Double) obj2, jSONSchemaM11002x, method);
        }
        if (cls2 == BigDecimal.class) {
            return new C4184y(str, type2, cls2, i11, j11, str2, locale, (BigDecimal) obj2, jSONSchemaM11002x, method);
        }
        if (cls2 == BigInteger.class) {
            return new C3926b0(str, type2, cls2, i11, j11, str2, locale, (BigInteger) obj2, jSONSchemaM11002x, method);
        }
        if (type2 == String.class) {
            return new C3965e3(str, type2, cls2, i11, j11, str2, locale, (String) obj2, jSONSchemaM11002x, method);
        }
        if (C3889m.m10632a(method) != 0) {
            method2 = method;
            cls3 = cls2;
            type3 = type2;
        } else {
            if (cls2 == AtomicInteger.class) {
                return new C4085p(str, cls2, i11, jSONSchemaM11002x, method);
            }
            if (cls2 == AtomicLong.class) {
                return new C4107r(str, cls2, i11, jSONSchemaM11002x, method);
            }
            if (cls2 == AtomicIntegerArray.class) {
                return new C4074o(str, cls2, i11, jSONSchemaM11002x, method);
            }
            if (cls2 == AtomicLongArray.class) {
                return new C4096q(str, cls2, i11, jSONSchemaM11002x, method);
            }
            if (cls2 == AtomicBoolean.class) {
                return new C4063n(str, cls2, i11, jSONSchemaM11002x, method);
            }
            if (cls2 == AtomicReference.class) {
                return new C4140u(str, type2, cls2, i11, jSONSchemaM11002x, method);
            }
            if (Collection.class.isAssignableFrom(cls2)) {
                return new C4042l0(str, type2, cls2, i11, j11, str2, jSONSchemaM11002x, method);
            }
            if (Map.class.isAssignableFrom(cls2)) {
                return new C4066n2(str, type2, cls2, i11, j11, str2, jSONSchemaM11002x, method);
            }
            method2 = method;
            cls3 = cls2;
            type3 = type2;
            if (!cls.isInterface()) {
                return null;
            }
        }
        if (type3 instanceof Class) {
            clsM11195k = null;
        } else {
            typeM11043B = BeanUtils.m11043B(AbstractC4285v2.m11272b(type), cls, method2, type3);
            clsM11195k = C4271s0.m11195k(typeM11043B);
        }
        if (cls3 != List.class && cls3 != ArrayList.class) {
            if (cls3 == Date.class) {
                return new C4075o0(str, cls3, i11, j11, str2, locale, jSONSchemaM11002x, method2);
            }
            Class cls4 = cls3;
            long j12 = (cls4 == StackTraceElement[].class && method.getDeclaringClass() == Throwable.class) ? j11 | JSONReader.Feature.IgnoreSetNullValue.mask : j11;
            Type type4 = typeM11043B;
            if (type4 == null) {
                type4 = type2;
            }
            return new C4165w2(str, type4, cls4, i11, j12, str2, locale, obj2, jSONSchemaM11002x, method, null, null);
        }
        Type type5 = typeM11043B;
        if (type5 instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type5).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type6 = actualTypeArguments[0];
                Class<?> cls5 = clsM11195k;
                Class<?> clsM11195k2 = C4271s0.m11195k(type6);
                return clsM11195k2 == String.class ? new C4022j2(str, type5, cls2, String.class, String.class, i11, j11, str2, locale, null, jSONSchemaM11002x, method, null, null) : new C4022j2(str, type5, cls5, type6, clsM11195k2, i11, j11, str2, locale, null, jSONSchemaM11002x, method, null, null);
            }
        }
        return new C4022j2(str, type2, cls2, Object.class, Object.class, i11, j11, str2, locale, null, jSONSchemaM11002x, method, null, null);
    }

    /* renamed from: x */
    public <T> AbstractC4030k[] m10947x(Class<T> cls) {
        return m10949z(cls, cls, null, false, C3885l.m10613q());
    }

    /* renamed from: y */
    public <T> AbstractC4030k[] m10948y(Class<T> cls, Type type) {
        return m10949z(cls, type, null, false, C3885l.m10613q());
    }

    /* renamed from: b */
    public static /* synthetic */ void m10903b(C4058m5 c4058m5, C41821c c41821c, ObjectReaderProvider objectReaderProvider, Class cls, String str, int i11, Class cls2, Map map, Type type, Method method) throws SecurityException {
        String strM11067Z;
        String[] strArr;
        int i12;
        int i13;
        String str2;
        c4058m5.getClass();
        c41821c.m169108b();
        Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
        while (it.hasNext()) {
            InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
            if (interfaceC33754cMo9745b != null) {
                interfaceC33754cMo9745b.mo10761c(c41821c, cls, method);
            }
        }
        if (c41821c.f151799f) {
            return;
        }
        String name = method.getName();
        String str3 = c41821c.f151794a;
        if (str3 != null && !str3.isEmpty()) {
            strM11067Z = c41821c.f151794a;
        } else if (name.length() <= str.length() || !name.startsWith(str)) {
            return;
        } else {
            strM11067Z = BeanUtils.m11067Z(name, i11);
        }
        String str4 = strM11067Z;
        if (C3889m.m10632a(method) == 0) {
            AbstractC4030k abstractC4030kM10945v = c4058m5.m10945v(cls2, cls2, str4, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, method.getGenericReturnType(), method.getReturnType(), method, null);
            AbstractC4030k abstractC4030k = (AbstractC4030k) map.putIfAbsent(str4, abstractC4030kM10945v);
            if (abstractC4030k == null || abstractC4030k.compareTo(abstractC4030kM10945v) <= 0) {
                return;
            }
            map.put(str4, abstractC4030kM10945v);
            return;
        }
        Type type2 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        method.setAccessible(true);
        AbstractC4030k abstractC4030kM10945v2 = c4058m5.m10945v(cls2, type, str4, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, type2, cls3, method, null);
        String str5 = str4;
        AbstractC4030k abstractC4030k2 = (AbstractC4030k) map.putIfAbsent(str5, abstractC4030kM10945v2);
        if (abstractC4030k2 != null && abstractC4030k2.compareTo(abstractC4030kM10945v2) > 0) {
            map.put(str5, abstractC4030kM10945v2);
        }
        String[] strArr2 = c41821c.f151800g;
        if (strArr2 != null) {
            int length = strArr2.length;
            int i14 = 0;
            while (i14 < length) {
                int i15 = i14;
                String str6 = strArr2[i15];
                if (str5.equals(str6)) {
                    strArr = strArr2;
                    i12 = length;
                    i13 = i15;
                    str2 = str5;
                } else {
                    strArr = strArr2;
                    i12 = length;
                    i13 = i15;
                    str2 = str5;
                    map.putIfAbsent(str6, c4058m5.m10945v(cls2, type, str6, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, type2, cls3, method, null));
                }
                i14 = i13 + 1;
                str5 = str2;
                strArr2 = strArr;
                length = i12;
            }
        }
    }

    /* renamed from: A */
    public AbstractC4030k[] m10909A(Parameter[] parameterArr, String... strArr) {
        AbstractC4030k[] abstractC4030kArr = new AbstractC4030k[parameterArr.length];
        int i11 = 0;
        while (i11 < parameterArr.length) {
            Parameter parameter = parameterArr[i11];
            String name = i11 < strArr.length ? strArr[i11] : parameter.getName();
            abstractC4030kArr[i11] = m10946w(null, null, name, i11, 0L, null, parameter.getParameterizedType(), parameter.getType(), name, parameter, null);
            i11++;
        }
        return abstractC4030kArr;
    }

    /* renamed from: E */
    public <T> Supplier<T> m10913E(Constructor constructor) {
        return new C3961e(constructor);
    }

    /* renamed from: H */
    public <T> InterfaceC4144u3<T> m10916H(Class<T> cls, String str, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        if (cls != null) {
            int modifiers = cls.getModifiers();
            if (Modifier.isAbstract(modifiers) || Modifier.isInterface(modifiers)) {
                return new C4155v3(cls, str, null, j11, jSONSchema, supplier, function, abstractC4030kArr);
            }
        }
        switch (abstractC4030kArr.length) {
        }
        return new C4155v3(cls, str, null, j11, jSONSchema, supplier, function, abstractC4030kArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01ea  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> InterfaceC4144u3<T> m10917I(Class<T> cls, Type type, boolean z11, ObjectReaderProvider objectReaderProvider) throws SecurityException, IOException {
        boolean z12;
        Constructor constructor;
        int i11;
        JSONSchema jSONSchemaM11002x;
        Method method;
        Class<T> cls2 = cls;
        C41819a c41819a = new C41819a();
        if (z11) {
            c41819a.f151760l |= JSONReader.Feature.FieldBased.mask;
        }
        Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
        while (it.hasNext()) {
            InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
            if (interfaceC33754cMo9745b != null) {
                interfaceC33754cMo9745b.mo10759a(c41819a, cls2);
            }
        }
        Class cls3 = c41819a.f151770v;
        if (cls3 != null && InterfaceC4144u3.class.isAssignableFrom(cls3)) {
            try {
                return (InterfaceC4144u3) c41819a.f151770v.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException("create deserializer error", e11);
            }
        }
        InterfaceC4144u3<T> interfaceC4144u3M10930V = m10930V(objectReaderProvider, cls2, c41819a);
        if (interfaceC4144u3M10930V != null) {
            return interfaceC4144u3M10930V;
        }
        if (z11) {
            c41819a.f151760l |= JSONReader.Feature.FieldBased.mask;
        }
        int i12 = 1;
        if (Enum.class.isAssignableFrom(cls2) && ((method = c41819a.f151758j) == null || C3889m.m10632a(method) == 1)) {
            return m10932i(cls2, c41819a.f151758j, objectReaderProvider);
        }
        if (Throwable.class.isAssignableFrom(cls2)) {
            c41819a.f151760l |= JSONReader.Feature.IgnoreSetNullValue.mask;
            z12 = false;
        } else {
            z12 = z11;
        }
        boolean z13 = (z12 && cls2.isInterface()) ? false : z12;
        AbstractC4030k[] abstractC4030kArrM10949z = m10949z(cls2, type, c41819a, z13, objectReaderProvider);
        boolean z14 = z13;
        Constructor constructor2 = c41819a.f151756h;
        if (constructor2 != null || c41819a.f151758j != null) {
            return m10929U(cls2, type, objectReaderProvider, c41819a);
        }
        if (c41819a.f151751c != null) {
            return m10928T(cls2, type, objectReaderProvider, c41819a);
        }
        final ArrayList arrayList = new ArrayList();
        BeanUtils.m11092o(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.j5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add((Constructor) obj);
            }
        });
        if (Throwable.class.isAssignableFrom(cls2)) {
            return new C4102q5(cls2, arrayList, abstractC4030kArrM10949z);
        }
        Class<?> declaringClass = cls2.getDeclaringClass();
        int i13 = 0;
        int i14 = -1;
        Constructor constructor3 = null;
        while (true) {
            if (i13 >= arrayList.size()) {
                constructor = constructor2;
                i13 = i14;
                break;
            }
            Constructor constructor4 = (Constructor) arrayList.get(i13);
            if (constructor4.getParameterCount() == 0) {
                constructor3 = constructor4;
            }
            if (declaringClass != null && constructor4.getParameterCount() == i12 && declaringClass.equals(constructor4.getParameterTypes()[0])) {
                constructor = constructor4;
                break;
            }
            if (constructor2 == null || constructor4.getParameterCount() == 0 || constructor2.getParameterCount() < constructor4.getParameterCount()) {
                constructor2 = constructor4;
                i14 = i13;
            }
            i13++;
            i12 = 1;
        }
        if (i13 != -1) {
            arrayList.remove(i13);
        }
        if (constructor != null && constructor.getParameterCount() != 0 && c41819a.f151754f == null) {
            constructor.setAccessible(true);
            String[] strArrM131840b = c41819a.f151759k;
            if (strArrM131840b == null || strArrM131840b.length == 0) {
                strArrM131840b = C32358g.m131840b(constructor);
            }
            String[] strArr = strArrM131840b;
            if (constructor3 != null) {
                i11 = 0;
                for (String str : strArr) {
                    if (str != null) {
                        int i15 = 0;
                        while (true) {
                            if (i15 >= abstractC4030kArrM10949z.length) {
                                break;
                            }
                            AbstractC4030k abstractC4030k = abstractC4030kArrM10949z[i15];
                            if (abstractC4030k != null && str.equals(abstractC4030k.f8270b)) {
                                i11++;
                                break;
                            }
                            i15++;
                        }
                    }
                }
            } else {
                i11 = 0;
            }
            if ((!z14 || !C4237b0.f8814h) && !Throwable.class.isAssignableFrom(cls2) && constructor3 == null && i11 != strArr.length) {
                if (constructor.getParameterCount() == 1) {
                    C41821c c41821c = new C41821c();
                    Iterator<InterfaceC33756e> it2 = objectReaderProvider.f7969i.iterator();
                    while (it2.hasNext()) {
                        InterfaceC33754c interfaceC33754cMo9745b2 = it2.next().mo9745b();
                        if (interfaceC33754cMo9745b2 != null) {
                            interfaceC33754cMo9745b2.mo10763e(c41821c, cls2, constructor, 0, constructor.getParameters()[0]);
                        }
                        cls2 = cls;
                    }
                    if ((c41821c.f151798e & C41821c.f151788o) != 0) {
                        Type type2 = constructor.getGenericParameterTypes()[0];
                        Class<?> cls4 = constructor.getParameterTypes()[0];
                        String str2 = c41821c.f151807n;
                        if (str2 == null || str2.isEmpty()) {
                            jSONSchemaM11002x = null;
                        } else {
                            JSONObject jSONObjectM10439O = C3853d.m10439O(c41821c.f151807n);
                            if (!jSONObjectM10439O.isEmpty()) {
                                jSONSchemaM11002x = JSONSchema.m11002x(jSONObjectM10439O, cls4);
                            }
                        }
                        Object objApply = c41821c.f151805l;
                        if (objApply != null && objApply.getClass() != cls4) {
                            Function functionM10678s = C3885l.m10613q().m10678s(objApply.getClass(), type2);
                            if (functionM10678s == null) {
                                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls4.getName());
                            }
                            objApply = functionM10678s.apply(objApply);
                        }
                        return new C4150u9(cls, type2, cls4, c41821c.f151798e, c41821c.f151795b, objApply, jSONSchemaM11002x, constructor, null, null);
                    }
                }
                return new C4205z9(cls, c41819a.f151749a, c41819a.f151750b, c41819a.f151760l, new C3949d(arrayList, constructor, strArr), arrayList, strArr, m10909A(constructor.getParameters(), strArr), abstractC4030kArrM10949z);
            }
        }
        Supplier<T> supplierM10912D = m10912D(cls);
        Class[] clsArr = c41819a.f151754f;
        return (clsArr == null || clsArr.length == 0) ? cls.isInterface() ? new C4172w9(cls, null, null, 0L, null, null, abstractC4030kArrM10949z) : m10916H(cls, c41819a.f151749a, c41819a.f151760l, JSONSchema.m11002x(C3853d.m10439O(c41819a.f151772x), cls), supplierM10912D, null, abstractC4030kArrM10949z) : m10926R(cls, supplierM10912D, c41819a.f151749a, clsArr, c41819a.f151755g, abstractC4030kArrM10949z);
    }

    /* renamed from: M */
    public <T> InterfaceC4144u3<T> m10921M(Type type) {
        if (type instanceof Class) {
            return m10914F((Class) type);
        }
        Class<?> clsM11195k = C4271s0.m11195k(type);
        return m10918J(clsM11195k, m10912D(clsM11195k), m10948y(clsM11195k, type));
    }

    /* renamed from: P */
    public <T> InterfaceC4144u3<T> m10924P(Class cls, Function<Map<Long, Object>, T> function, AbstractC4030k... abstractC4030kArr) {
        return new C4205z9(cls, null, null, 0L, function, null, null, abstractC4030kArr, null);
    }

    /* renamed from: R */
    public <T> InterfaceC4144u3<T> m10926R(Class<T> cls, Supplier<T> supplier, String str, Class[] clsArr, String[] strArr, AbstractC4030k... abstractC4030kArr) {
        return new C3960da(cls, supplier, str, clsArr, strArr, abstractC4030kArr);
    }

    /* renamed from: T */
    public <T> InterfaceC4144u3<T> m10928T(final Class<T> cls, final Type type, final ObjectReaderProvider objectReaderProvider, C41819a c41819a) throws SecurityException {
        Method method = c41819a.f151752d;
        Function functionM10931h = method != null ? m10931h(method) : null;
        final Class<T> cls2 = c41819a.f151751c;
        String str = c41819a.f151753e;
        if (str == null || str.isEmpty()) {
            str = "with";
        }
        final String str2 = str;
        final int length = str2.length();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final C41821c c41821c = new C41821c();
        BeanUtils.m11073c0(cls2, false, new Consumer() { // from class: com.alibaba.fastjson2.reader.k5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) throws SecurityException {
                C4058m5.m10903b(this.f8338a, c41821c, objectReaderProvider, cls, str2, length, cls2, linkedHashMap, type, (Method) obj);
            }
        });
        AbstractC4030k[] abstractC4030kArr = new AbstractC4030k[linkedHashMap.size()];
        linkedHashMap.values().toArray(abstractC4030kArr);
        Arrays.sort(abstractC4030kArr);
        return m10915G(cls2, 0L, m10912D(cls2), functionM10931h, abstractC4030kArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x017c  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> InterfaceC4144u3<T> m10929U(Class<T> cls, Type type, ObjectReaderProvider objectReaderProvider, C41819a c41819a) throws IOException, SecurityException {
        Parameter[] parameters;
        String[] strArrM131840b;
        C41821c c41821c;
        C4058m5 c4058m5;
        String[] strArr;
        String[] strArr2;
        Function<Map<Long, Object>, T> functionM10933j;
        JSONSchema jSONSchemaM11002x;
        String[] strArr3;
        int i11;
        int i12;
        C41819a c41819a2 = c41819a;
        C41821c c41821c2 = new C41821c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Constructor constructor = c41819a2.f151756h;
        if (constructor != null) {
            parameters = constructor.getParameters();
            strArrM131840b = C32358g.m131840b(c41819a2.f151756h);
        } else {
            parameters = c41819a2.f151758j.getParameters();
            strArrM131840b = C32358g.m131840b(c41819a2.f151758j);
        }
        Parameter[] parameterArr = parameters;
        String[] strArr4 = strArrM131840b;
        int i13 = 0;
        while (true) {
            if (i13 >= parameterArr.length) {
                c41821c = c41821c2;
                c4058m5 = this;
                strArr = strArr4;
                break;
            }
            c41821c2.m169108b();
            Parameter parameter = parameterArr[i13];
            Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
            while (it.hasNext()) {
                InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
                if (interfaceC33754cMo9745b != null) {
                    Constructor constructor2 = c41819a2.f151756h;
                    if (constructor2 != null) {
                        interfaceC33754cMo9745b.mo10763e(c41821c2, cls, constructor2, i13, parameter);
                    } else {
                        interfaceC33754cMo9745b.mo10760b(c41821c2, cls, c41819a2.f151758j, i13, parameter);
                    }
                    c41821c2 = c41821c2;
                }
            }
            C41821c c41821c3 = c41821c2;
            if (parameterArr.length == 1 && (c41821c3.f151798e & C41821c.f151788o) != 0) {
                c41821c = c41821c3;
                strArr = strArr4;
                c4058m5 = this;
                break;
            }
            String name = c41821c3.f151794a;
            if (name == null || name.isEmpty()) {
                String[] strArr5 = c41819a2.f151759k;
                if (strArr5 != null && i13 < strArr5.length) {
                    name = strArr5[i13];
                }
                if (name == null || name.isEmpty()) {
                    name = parameter.getName();
                }
            }
            if (name == null || name.isEmpty()) {
                name = strArr4[i13];
            } else if (!name.startsWith("arg")) {
                strArr4[i13] = name;
            } else if (strArr4 != null && strArr4.length > i13) {
                name = strArr4[i13];
            }
            String str = name;
            Type parameterizedType = parameter.getParameterizedType();
            String[] strArr6 = strArr4;
            linkedHashMap.put(str, m10946w(cls, type, str, i13, c41821c3.f151798e, c41821c3.f151795b, parameterizedType, parameter.getType(), str, parameter, null));
            String[] strArr7 = c41821c3.f151800g;
            if (strArr7 != null) {
                int length = strArr7.length;
                int i14 = 0;
                while (i14 < length) {
                    String str2 = strArr7[i14];
                    if (str.equals(str2)) {
                        strArr3 = strArr7;
                        i11 = length;
                        i12 = i14;
                    } else {
                        String str3 = str;
                        strArr3 = strArr7;
                        i11 = length;
                        i12 = i14;
                        str = str3;
                        linkedHashMap.putIfAbsent(str2, m10946w(cls, type, str2, i13, c41821c3.f151798e, c41821c3.f151795b, parameterizedType, parameter.getType(), str3, parameter, null));
                    }
                    i14 = i12 + 1;
                    strArr7 = strArr3;
                    length = i11;
                }
            }
            i13++;
            c41821c2 = c41821c3;
            strArr4 = strArr6;
            c41819a2 = c41819a;
        }
        if (parameterArr.length != 1 || (c41821c.f151798e & C41821c.f151788o) == 0) {
            Constructor constructor3 = c41819a.f151756h;
            if (constructor3 != null) {
                strArr2 = strArr;
                functionM10933j = c4058m5.m10910B(constructor3, c41819a.f151757i, strArr2);
            } else {
                strArr2 = strArr;
                functionM10933j = c4058m5.m10933j(c41819a.f151758j, strArr2);
            }
            Function<Map<Long, Object>, T> function = functionM10933j;
            AbstractC4030k[] abstractC4030kArr = new AbstractC4030k[linkedHashMap.size()];
            linkedHashMap.values().toArray(abstractC4030kArr);
            AbstractC4030k[] abstractC4030kArrM10948y = m10948y(cls, type);
            Arrays.sort(abstractC4030kArrM10948y);
            Arrays.sort(abstractC4030kArr);
            return new C4205z9(cls, c41819a.f151749a, c41819a.f151750b, c41819a.f151760l, function, null, strArr2, abstractC4030kArr, abstractC4030kArrM10948y);
        }
        Constructor constructor4 = c41819a.f151756h;
        Type type2 = constructor4 == null ? c41819a.f151758j.getGenericParameterTypes()[0] : constructor4.getGenericParameterTypes()[0];
        Constructor constructor5 = c41819a.f151756h;
        Class<?> cls2 = constructor5 == null ? c41819a.f151758j.getParameterTypes()[0] : constructor5.getParameterTypes()[0];
        String str4 = c41821c.f151807n;
        if (str4 == null || str4.isEmpty()) {
            jSONSchemaM11002x = null;
        } else {
            JSONObject jSONObjectM10439O = C3853d.m10439O(c41821c.f151807n);
            if (!jSONObjectM10439O.isEmpty()) {
                jSONSchemaM11002x = JSONSchema.m11002x(jSONObjectM10439O, cls2);
            }
        }
        JSONSchema jSONSchema = jSONSchemaM11002x;
        Object objApply = c41821c.f151805l;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionM10678s = C3885l.m10613q().m10678s(objApply.getClass(), type2);
            if (functionM10678s == null) {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
            objApply = functionM10678s.apply(objApply);
        }
        return new C4150u9(cls, type2, cls2, c41821c.f151798e, c41821c.f151795b, objApply, jSONSchema, c41819a.f151756h, c41819a.f151758j, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0014, B:10:0x0018, B:12:0x0022, B:17:0x002b, B:19:0x0031, B:21:0x003d, B:23:0x0047), top: B:27:0x0014 }] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC4144u3 m10930V(ObjectReaderProvider objectReaderProvider, Class cls, C41819a c41819a) {
        Field declaredField;
        Class cls2;
        if ((c41819a.f151760l & C41821c.f151793t) == 0) {
            return null;
        }
        String str = c41819a.f151748C;
        if (str == null) {
            str = "objectReader";
        }
        try {
            if (!c41819a.f151767s || (cls2 = objectReaderProvider.f7965e.get(cls)) == null) {
                declaredField = null;
                if (declaredField == null) {
                    declaredField = cls.getDeclaredField(str);
                }
                if (declaredField != null && InterfaceC4144u3.class.isAssignableFrom(declaredField.getType()) && Modifier.isStatic(declaredField.getModifiers())) {
                    declaredField.setAccessible(true);
                    return (InterfaceC4144u3) declaredField.get(null);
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
                    return (InterfaceC4144u3) declaredField.get(null);
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC4144u3 m10932i(Class cls, Method method, ObjectReaderProvider objectReaderProvider) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Class clsMo10660a;
        C41821c c41821c = new C41821c();
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        HashMap map = new HashMap();
        for (int i11 = 0; enumArr != null && i11 < enumArr.length; i11++) {
            Enum r42 = enumArr[i11];
            String strName = r42.name();
            map.put(Long.valueOf(C4279x.m11246a(strName)), r42);
            try {
                c41821c.m169108b();
                Field field = cls.getField(strName);
                Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
                while (it.hasNext()) {
                    InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
                    if (interfaceC33754cMo9745b != null) {
                        interfaceC33754cMo9745b.mo10762d(c41821c, cls, field);
                    }
                }
                String str = c41821c.f151794a;
                if (str != null && !str.isEmpty() && !str.equals(strName)) {
                    map.putIfAbsent(Long.valueOf(C4279x.m11246a(str)), r42);
                }
                String[] strArr = c41821c.f151800g;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (str2 != null && !str2.isEmpty()) {
                            map.putIfAbsent(Long.valueOf(C4279x.m11246a(str2)), r42);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        for (int i12 = 0; enumArr != null && i12 < enumArr.length; i12++) {
            Enum r32 = enumArr[i12];
            map.putIfAbsent(Long.valueOf(C4279x.m11248c(r32.name())), r32);
        }
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it2 = map.keySet().iterator();
        int i13 = 0;
        while (it2.hasNext()) {
            jArr[i13] = ((Long) it2.next()).longValue();
            i13++;
        }
        Arrays.sort(jArr);
        Member memberM11042A = BeanUtils.m11042A(cls, objectReaderProvider);
        if (memberM11042A == null && objectReaderProvider.f7969i.size() > 0 && (clsMo10660a = objectReaderProvider.mo10660a(cls)) != null) {
            Member memberM11042A2 = BeanUtils.m11042A(clsMo10660a, objectReaderProvider);
            if (memberM11042A2 instanceof Field) {
                try {
                    memberM11042A = cls.getField(memberM11042A2.getName());
                } catch (NoSuchFieldException | NoSuchMethodException unused2) {
                }
            } else if (memberM11042A2 instanceof Method) {
                memberM11042A = cls.getMethod(memberM11042A2.getName(), null);
            }
        }
        Member member = memberM11042A;
        Enum[] enumArr2 = new Enum[size];
        for (int i14 = 0; i14 < size; i14++) {
            enumArr2[i14] = (Enum) map.get(Long.valueOf(jArr[i14]));
        }
        if (method == null && member == null && enumArr != null && enumArr.length == 2) {
            Enum r14 = enumArr[0];
            int i15 = 0;
            for (int i16 = 0; i16 < size; i16++) {
                if (enumArr2[i16] == r14) {
                    i15++;
                }
            }
            if (i15 == 2) {
                return new C4092p6(cls, enumArr2, enumArr, jArr);
            }
        }
        return new C4103q6(cls, method, member, enumArr2, enumArr, jArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[ORIG_RETURN, RETURN] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10942s(Class cls, Type type, String str, C41821c c41821c, Field field, Map<String, AbstractC4030k> map, ObjectReaderProvider objectReaderProvider) throws SecurityException {
        String str2;
        String strM11099v;
        AbstractC4030k abstractC4030kM10936m;
        String str3;
        AbstractC4030k abstractC4030k;
        String[] strArr;
        int i11;
        Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
        while (it.hasNext()) {
            InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
            if (interfaceC33754cMo9745b != null) {
                interfaceC33754cMo9745b.mo10762d(c41821c, cls, field);
            }
        }
        if (c41821c.f151799f) {
            return;
        }
        String str4 = c41821c.f151794a;
        if (str4 == null || str4.isEmpty()) {
            String name = field.getName();
            if (str == null) {
                str2 = name;
                Type genericType = field.getGenericType();
                Class<?> type2 = field.getType();
                abstractC4030kM10936m = m10936m(cls, type, str2, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, genericType, type2, field, c41821c.m169107a());
                str3 = str2;
                abstractC4030k = (AbstractC4030k) map.putIfAbsent(str3, abstractC4030kM10936m);
                if (abstractC4030k != null && abstractC4030kM10936m.compareTo(abstractC4030k) > 0) {
                    map.put(str3, abstractC4030kM10936m);
                }
                strArr = c41821c.f151800g;
                if (strArr == null) {
                    int length = strArr.length;
                    int i12 = 0;
                    while (i12 < length) {
                        String str5 = strArr[i12];
                        if (str3.equals(str5)) {
                            i11 = i12;
                        } else {
                            i11 = i12;
                            map.putIfAbsent(str5, m10936m(cls, type, str5, c41821c.f151797d, c41821c.f151798e, null, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, genericType, type2, field, null));
                        }
                        i12 = i11 + 1;
                    }
                    return;
                }
                return;
            }
            strM11099v = BeanUtils.m11099v(name, str);
        } else {
            strM11099v = c41821c.f151794a;
        }
        str2 = strM11099v;
        Type genericType2 = field.getGenericType();
        Class<?> type22 = field.getType();
        abstractC4030kM10936m = m10936m(cls, type, str2, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, genericType2, type22, field, c41821c.m169107a());
        str3 = str2;
        abstractC4030k = (AbstractC4030k) map.putIfAbsent(str3, abstractC4030kM10936m);
        if (abstractC4030k != null) {
            map.put(str3, abstractC4030kM10936m);
        }
        strArr = c41821c.f151800g;
        if (strArr == null) {
        }
    }

    /* renamed from: t */
    public void m10943t(Class cls, Type type, String str, String[] strArr, C41821c c41821c, Method method, Map<String, AbstractC4030k> map, ObjectReaderProvider objectReaderProvider) throws SecurityException {
        String strM11069a0;
        char cCharAt;
        String[] strArr2;
        int i11;
        int i12;
        String str2;
        InterfaceC4144u3 interfaceC4144u3M10675p;
        Iterator<InterfaceC33756e> it = objectReaderProvider.f7969i.iterator();
        while (it.hasNext()) {
            InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
            if (interfaceC33754cMo9745b != null) {
                interfaceC33754cMo9745b.mo10761c(c41821c, cls, method);
            }
        }
        if (c41821c.f151799f) {
            return;
        }
        String str3 = c41821c.f151794a;
        if (str3 == null || str3.isEmpty()) {
            String name = method.getName();
            strM11069a0 = name.startsWith(C40592d.f148097h) ? BeanUtils.m11069a0(name, str) : BeanUtils.m11051J(method, str);
            int length = strM11069a0.length();
            char cCharAt2 = length > 0 ? strM11069a0.charAt(0) : (char) 0;
            if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strM11069a0.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = strM11069a0.toCharArray();
                if (length == 1) {
                    charArray[0] = (char) (charArray[0] - ' ');
                } else {
                    charArray[0] = (char) (charArray[0] + C34207e.f129636e);
                }
                Field fieldM11102y = BeanUtils.m11102y(cls, new String(charArray));
                if (fieldM11102y != null) {
                    if (Modifier.isPublic(fieldM11102y.getModifiers())) {
                        strM11069a0 = fieldM11102y.getName();
                    } else if (length == 1) {
                        c41821c.f151800g = new String[]{strM11069a0};
                        strM11069a0 = fieldM11102y.getName();
                    }
                }
            }
        } else {
            strM11069a0 = c41821c.f151794a;
        }
        if (strArr != null && strArr.length > 0) {
            int i13 = 0;
            while (true) {
                if (i13 < strArr.length) {
                    if (strM11069a0.equals(strArr[i13])) {
                        c41821c.f151797d = i13;
                        break;
                    }
                    i13++;
                } else if (c41821c.f151797d == 0) {
                    c41821c.f151797d = strArr.length;
                }
            }
        }
        int iM10632a = C3889m.m10632a(method);
        if (iM10632a == 0) {
            String str4 = strM11069a0;
            AbstractC4030k abstractC4030kM10945v = m10945v(cls, type, str4, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, method.getGenericReturnType(), method.getReturnType(), method, c41821c.m169107a());
            AbstractC4030k abstractC4030k = (AbstractC4030k) map.putIfAbsent(str4, abstractC4030kM10945v);
            if (abstractC4030k == null || abstractC4030k.compareTo(abstractC4030kM10945v) <= 0) {
                return;
            }
            map.put(str4, abstractC4030kM10945v);
            return;
        }
        if (iM10632a == 2) {
            Class<?> cls2 = method.getParameterTypes()[1];
            Type type2 = method.getGenericParameterTypes()[1];
            method.setAccessible(true);
            C4041l c4041l = new C4041l(type2, cls2, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, null, method);
            map.put(c4041l.f8270b, c4041l);
            return;
        }
        Type type3 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        InterfaceC4144u3 interfaceC4144u3M169107a = c41821c.m169107a();
        InterfaceC4144u3 interfaceC4144u3 = (interfaceC4144u3M169107a != null || !(cls3 == Long.TYPE || cls3 == Long.class) || (interfaceC4144u3M10675p = objectReaderProvider.m10675p(Long.class)) == C4005h7.f8143c) ? interfaceC4144u3M169107a : interfaceC4144u3M10675p;
        String str5 = strM11069a0;
        AbstractC4030k abstractC4030kM10945v2 = m10945v(cls, type, str5, c41821c.f151797d, c41821c.f151798e, c41821c.f151795b, c41821c.f151806m, c41821c.f151805l, c41821c.f151807n, type3, cls3, method, interfaceC4144u3);
        String str6 = str5;
        AbstractC4030k abstractC4030k2 = (AbstractC4030k) map.putIfAbsent(str6, abstractC4030kM10945v2);
        if (abstractC4030k2 != null && abstractC4030k2.compareTo(abstractC4030kM10945v2) > 0) {
            map.put(str6, abstractC4030kM10945v2);
        }
        C41821c c41821c2 = c41821c;
        String[] strArr3 = c41821c2.f151800g;
        if (strArr3 != null) {
            int length2 = strArr3.length;
            int i14 = 0;
            while (i14 < length2) {
                int i15 = length2;
                String str7 = strArr3[i14];
                if (str6.equals(str7)) {
                    str2 = str6;
                    strArr2 = strArr3;
                    i12 = i14;
                    i11 = i15;
                } else {
                    strArr2 = strArr3;
                    i11 = i15;
                    i12 = i14;
                    str2 = str6;
                    map.putIfAbsent(str7, m10945v(cls, type, str7, c41821c2.f151797d, c41821c2.f151798e, c41821c2.f151795b, c41821c2.f151806m, c41821c2.f151805l, c41821c2.f151807n, type3, cls3, method, interfaceC4144u3));
                }
                i14 = i12 + 1;
                c41821c2 = c41821c;
                str6 = str2;
                strArr3 = strArr2;
                length2 = i11;
            }
        }
    }

    /* renamed from: w */
    public <T> AbstractC4030k m10946w(Class<T> cls, Type type, String str, int i11, long j11, String str2, Type type2, Class cls2, String str3, Parameter parameter, JSONSchema jSONSchema) {
        return (type2 == Byte.TYPE || type2 == Byte.class) ? new C3976f2(str, cls2, str3, parameter, i11, j11, str2, jSONSchema) : (type2 == Short.TYPE || type2 == Short.class) ? new C3987g1(str, cls2, str3, parameter, i11, j11, str2, jSONSchema) : (type2 == Integer.TYPE || type2 == Integer.class) ? new C4065n1(str, cls2, str3, parameter, i11, j11, str2, jSONSchema) : (type2 == Long.TYPE || type2 == Long.class) ? new C4164w1(str, cls2, str3, parameter, i11, j11, str2, jSONSchema) : new C3929b3(str, type2, cls2, str3, parameter, i11, j11, str2, jSONSchema);
    }

    /* renamed from: z */
    public <T> AbstractC4030k[] m10949z(final Class<T> cls, final Type type, C41819a c41819a, boolean z11, final ObjectReaderProvider objectReaderProvider) throws SecurityException {
        ObjectReaderProvider objectReaderProvider2;
        if (c41819a == null) {
            c41819a = new C41819a();
            objectReaderProvider2 = objectReaderProvider;
            Iterator<InterfaceC33756e> it = objectReaderProvider2.f7969i.iterator();
            while (it.hasNext()) {
                InterfaceC33754c interfaceC33754cMo9745b = it.next().mo9745b();
                if (interfaceC33754cMo9745b != null) {
                    interfaceC33754cMo9745b.mo10759a(c41819a, cls);
                }
            }
        } else {
            objectReaderProvider2 = objectReaderProvider;
        }
        final String str = c41819a.f151763o;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final long j11 = c41819a.f151760l;
        final C41821c c41821c = new C41821c();
        final String[] strArr = c41819a.f151765q;
        if (z11) {
            final ObjectReaderProvider objectReaderProvider3 = objectReaderProvider2;
            BeanUtils.m11094q(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.f5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C4058m5.m10902a(this.f8095a, c41821c, j11, cls, type, str, linkedHashMap, objectReaderProvider3, (Field) obj);
                }
            });
        } else {
            BeanUtils.m11100w(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.g5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C4058m5.m10908g(this.f8119a, c41821c, j11, cls, type, str, linkedHashMap, objectReaderProvider, (Field) obj);
                }
            });
            Consumer consumer = new Consumer() { // from class: com.alibaba.fastjson2.reader.h5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws SecurityException {
                    C4058m5.m10906e(this.f8134a, c41821c, j11, cls, type, str, strArr, linkedHashMap, objectReaderProvider, (Method) obj);
                }
            };
            linkedHashMap = linkedHashMap;
            BeanUtils.m11071b0(cls, consumer);
            if (cls.isInterface()) {
                Consumer consumer2 = new Consumer() { // from class: com.alibaba.fastjson2.reader.i5
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws SecurityException {
                        C4058m5.m10907f(this.f8186a, c41821c, j11, cls, type, str, strArr, linkedHashMap, objectReaderProvider, (Method) obj);
                    }
                };
                linkedHashMap = linkedHashMap;
                BeanUtils.m11052K(cls, consumer2);
            }
        }
        AbstractC4030k[] abstractC4030kArr = new AbstractC4030k[linkedHashMap.size()];
        linkedHashMap.values().toArray(abstractC4030kArr);
        Arrays.sort(abstractC4030kArr);
        return abstractC4030kArr;
    }

    /* renamed from: a */
    public static /* synthetic */ void m10902a(C4058m5 c4058m5, C41821c c41821c, long j11, Class cls, Type type, String str, Map map, ObjectReaderProvider objectReaderProvider, Field field) throws SecurityException {
        c4058m5.getClass();
        c41821c.m169108b();
        c41821c.f151798e = j11 | c41821c.f151798e | JSONReader.Feature.FieldBased.mask;
        c4058m5.m10942s(cls, type, str, c41821c, field, map, objectReaderProvider);
    }

    /* renamed from: e */
    public static /* synthetic */ void m10906e(C4058m5 c4058m5, C41821c c41821c, long j11, Class cls, Type type, String str, String[] strArr, Map map, ObjectReaderProvider objectReaderProvider, Method method) throws SecurityException {
        c4058m5.getClass();
        c41821c.m169108b();
        c41821c.f151798e = j11 | c41821c.f151798e;
        c4058m5.m10943t(cls, type, str, strArr, c41821c, method, map, objectReaderProvider);
    }

    /* renamed from: f */
    public static /* synthetic */ void m10907f(C4058m5 c4058m5, C41821c c41821c, long j11, Class cls, Type type, String str, String[] strArr, Map map, ObjectReaderProvider objectReaderProvider, Method method) throws SecurityException {
        c4058m5.getClass();
        c41821c.m169108b();
        c41821c.f151798e = j11 | c41821c.f151798e;
        c4058m5.m10943t(cls, type, str, strArr, c41821c, method, map, objectReaderProvider);
    }

    /* renamed from: g */
    public static /* synthetic */ void m10908g(C4058m5 c4058m5, C41821c c41821c, long j11, Class cls, Type type, String str, Map map, ObjectReaderProvider objectReaderProvider, Field field) throws SecurityException {
        c4058m5.getClass();
        c41821c.m169108b();
        c41821c.f151798e = j11 | c41821c.f151798e;
        c4058m5.m10942s(cls, type, str, c41821c, field, map, objectReaderProvider);
    }

    /* renamed from: D */
    public <T> Supplier<T> m10912D(Class<T> cls) {
        if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return new C3961e(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Throwable th2) {
            throw new JSONException("get constructor error, class " + cls.getName(), th2);
        }
    }

    /* renamed from: K */
    public <T> InterfaceC4144u3<T> m10919K(Class<T> cls, boolean z11) {
        return m10917I(cls, cls, z11, C3885l.m10613q());
    }

    /* renamed from: L */
    public <T> InterfaceC4144u3<T> m10920L(Class<T> cls, AbstractC4030k... abstractC4030kArr) {
        return m10916H(cls, null, 0L, null, m10912D(cls), null, abstractC4030kArr);
    }

    /* renamed from: N */
    public <T> InterfaceC4144u3<T> m10922N(Method method, String... strArr) {
        return new C4205z9(null, null, null, 0L, m10933j(method, strArr), null, strArr, m10909A(method.getParameters(), strArr), null);
    }

    /* renamed from: O */
    public <T> InterfaceC4144u3<T> m10923O(Class cls, Constructor constructor, String[] strArr, AbstractC4030k[] abstractC4030kArr, AbstractC4030k[] abstractC4030kArr2) {
        return new C4205z9(cls, null, null, 0L, m10911C(constructor, strArr), null, strArr, abstractC4030kArr, abstractC4030kArr2);
    }

    /* renamed from: Q */
    public <T> InterfaceC4144u3<T> m10925Q(Constructor constructor, String... strArr) throws SecurityException {
        return m10924P(constructor.getDeclaringClass(), m10911C(constructor, strArr), m10909A(constructor.getParameters(), strArr));
    }

    /* renamed from: S */
    public <T> InterfaceC4144u3<T> m10927S(Class<T> cls, Class[] clsArr, AbstractC4030k... abstractC4030kArr) {
        return new C3960da(cls, m10912D(cls), C41018p2.f149107x, clsArr, null, abstractC4030kArr);
    }

    /* renamed from: k */
    public <T> AbstractC4030k m10934k(Class<T> cls, String str, String str2, Type type, Class cls2, Method method) {
        return m10944u(cls, str, str2, type, cls2, method);
    }

    /* renamed from: n */
    public <T> AbstractC4030k<T> m10937n(Class cls, Type type, String str, long j11, String str2, Type type2, Class cls2, Field field) {
        return m10936m(cls, type, str, 0, j11, str2, null, null, null, type2, field.getType(), field, null);
    }

    /* renamed from: p */
    public <T> AbstractC4030k<T> m10939p(String str, String str2, Type type, Field field) {
        Class<?> declaringClass = field.getDeclaringClass();
        return m10937n(declaringClass, declaringClass, str, 0L, str2, type, field.getType(), field);
    }
}
