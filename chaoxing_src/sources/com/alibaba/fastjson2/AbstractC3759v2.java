package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3725i0;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3759v2<T> {

    /* renamed from: a */
    public final Type f7258a;

    /* renamed from: b */
    public final Class<? super T> f7259b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.v2$a */
    public class a extends AbstractC3759v2<Object> {
        public a(Type type, boolean z9) {
            super(type, z9, null);
        }
    }

    public /* synthetic */ AbstractC3759v2(Type type, boolean z9, a aVar) {
        this(type, z9);
    }

    public AbstractC3759v2() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        this.f7258a = type;
        this.f7259b = (Class<? super T>) BeanUtils.m7766G(type);
    }

    /* renamed from: b */
    public static AbstractC3759v2<?> m7990b(Type type) {
        return new a(type, true);
    }

    /* renamed from: c */
    public final Class<? super T> m7991c() {
        return this.f7259b;
    }

    /* renamed from: d */
    public final Type m7992d() {
        return this.f7258a;
    }

    /* renamed from: e */
    public List<T> m7993e(String str, JSONReader.Feature... featureArr) {
        return C3327d.m7139F(str, this.f7258a, featureArr);
    }

    /* renamed from: f */
    public List<T> m7994f(byte[] bArr, JSONReader.Feature... featureArr) {
        return C3327d.m7147J(bArr, this.f7258a, featureArr);
    }

    /* renamed from: g */
    public T m7995g(String str) {
        return (T) C3327d.m7214l0(str, this.f7258a);
    }

    /* renamed from: h */
    public T m7996h(byte[] bArr) {
        return (T) C3327d.m7130A0(bArr, this.f7258a);
    }

    /* renamed from: i */
    public T m7997i(JSONArray jSONArray) {
        return (T) jSONArray.m6629to(this.f7258a);
    }

    /* renamed from: j */
    public T m7998j(JSONObject jSONObject, JSONReader.Feature... featureArr) {
        return (T) jSONObject.m6637to(this.f7258a, featureArr);
    }

    @Deprecated
    /* renamed from: k */
    public T m7999k(JSONArray jSONArray) {
        return (T) jSONArray.m6629to(this.f7258a);
    }

    @Deprecated
    /* renamed from: l */
    public T m8000l(JSONObject jSONObject, JSONReader.Feature... featureArr) {
        return (T) jSONObject.m6637to(this.f7258a, featureArr);
    }

    /* renamed from: a */
    public static Type m7989a(Class<?> cls, ParameterizedType parameterizedType, Type[] typeArr, int i9) {
        char c10;
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
            if ((actualTypeArguments[i10] instanceof TypeVariable) && i9 < typeArr.length) {
                actualTypeArguments[i10] = typeArr[i9];
                i9++;
            }
            Type genericComponentType = actualTypeArguments[i10];
            if (genericComponentType instanceof GenericArrayType) {
                int i11 = 0;
                while (genericComponentType instanceof GenericArrayType) {
                    i11++;
                    genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
                }
                if (genericComponentType instanceof Class) {
                    Class cls2 = (Class) genericComponentType;
                    if (cls2.isPrimitive()) {
                        if (cls2 == Integer.TYPE) {
                            c10 = 'I';
                        } else if (cls2 == Long.TYPE) {
                            c10 = 'J';
                        } else if (cls2 == Float.TYPE) {
                            c10 = 'F';
                        } else if (cls2 == Double.TYPE) {
                            c10 = 'D';
                        } else if (cls2 == Boolean.TYPE) {
                            c10 = 'Z';
                        } else if (cls2 == Character.TYPE) {
                            c10 = 'C';
                        } else if (cls2 == Byte.TYPE) {
                            c10 = 'B';
                        } else if (cls2 == Short.TYPE) {
                            c10 = 'S';
                        }
                        char[] cArr = new char[i11 + 1];
                        for (int i12 = 0; i12 < i11; i12++) {
                            cArr[i12] = '[';
                        }
                        cArr[i11] = c10;
                        actualTypeArguments[i10] = C3745s0.m7916n(new String(cArr));
                    }
                }
            }
            Type type = actualTypeArguments[i10];
            if (type instanceof ParameterizedType) {
                actualTypeArguments[i10] = m7989a(cls, (ParameterizedType) type, typeArr, i9);
            }
        }
        return new C3725i0(actualTypeArguments, cls, rawType);
    }

    public AbstractC3759v2(Type type, boolean z9) {
        type.getClass();
        this.f7258a = BeanUtils.m7802i(type);
        this.f7259b = (Class<? super T>) BeanUtils.m7766G(type);
    }

    public AbstractC3759v2(Type... typeArr) {
        if (typeArr != null && typeArr.length != 0) {
            Class<?> cls = getClass();
            Type typeM7989a = m7989a(cls, (ParameterizedType) ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0], typeArr, 0);
            this.f7258a = typeM7989a;
            this.f7259b = (Class<? super T>) BeanUtils.m7766G(typeM7989a);
            return;
        }
        throw null;
    }
}
