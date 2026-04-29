package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4251i0;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4285v2<T> {

    /* renamed from: a */
    public final Type f8985a;

    /* renamed from: b */
    public final Class<? super T> f8986b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.v2$a */
    public class a extends AbstractC4285v2<Object> {
        public a(Type type, boolean z11) {
            super(type, z11, null);
        }
    }

    public /* synthetic */ AbstractC4285v2(Type type, boolean z11, a aVar) {
        this(type, z11);
    }

    public AbstractC4285v2() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        this.f8985a = type;
        this.f8986b = (Class<? super T>) BeanUtils.m11048G(type);
    }

    /* renamed from: b */
    public static AbstractC4285v2<?> m11272b(Type type) {
        return new a(type, true);
    }

    /* renamed from: c */
    public final Class<? super T> m11273c() {
        return this.f8986b;
    }

    /* renamed from: d */
    public final Type m11274d() {
        return this.f8985a;
    }

    /* renamed from: e */
    public List<T> m11275e(String str, JSONReader.Feature... featureArr) {
        return C3853d.m10421F(str, this.f8985a, featureArr);
    }

    /* renamed from: f */
    public List<T> m11276f(byte[] bArr, JSONReader.Feature... featureArr) {
        return C3853d.m10429J(bArr, this.f8985a, featureArr);
    }

    /* renamed from: g */
    public T m11277g(String str) {
        return (T) C3853d.m10496l0(str, this.f8985a);
    }

    /* renamed from: h */
    public T m11278h(byte[] bArr) {
        return (T) C3853d.m10412A0(bArr, this.f8985a);
    }

    /* renamed from: i */
    public T m11279i(JSONArray jSONArray) {
        return (T) jSONArray.m9911to(this.f8985a);
    }

    /* renamed from: j */
    public T m11280j(JSONObject jSONObject, JSONReader.Feature... featureArr) {
        return (T) jSONObject.m9919to(this.f8985a, featureArr);
    }

    @Deprecated
    /* renamed from: k */
    public T m11281k(JSONArray jSONArray) {
        return (T) jSONArray.m9911to(this.f8985a);
    }

    @Deprecated
    /* renamed from: l */
    public T m11282l(JSONObject jSONObject, JSONReader.Feature... featureArr) {
        return (T) jSONObject.m9919to(this.f8985a, featureArr);
    }

    /* renamed from: a */
    public static Type m11271a(Class<?> cls, ParameterizedType parameterizedType, Type[] typeArr, int i11) {
        char c11;
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i12 = 0; i12 < actualTypeArguments.length; i12++) {
            if ((actualTypeArguments[i12] instanceof TypeVariable) && i11 < typeArr.length) {
                actualTypeArguments[i12] = typeArr[i11];
                i11++;
            }
            Type genericComponentType = actualTypeArguments[i12];
            if (genericComponentType instanceof GenericArrayType) {
                int i13 = 0;
                while (genericComponentType instanceof GenericArrayType) {
                    i13++;
                    genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
                }
                if (genericComponentType instanceof Class) {
                    Class cls2 = (Class) genericComponentType;
                    if (cls2.isPrimitive()) {
                        if (cls2 == Integer.TYPE) {
                            c11 = 'I';
                        } else if (cls2 == Long.TYPE) {
                            c11 = 'J';
                        } else if (cls2 == Float.TYPE) {
                            c11 = 'F';
                        } else if (cls2 == Double.TYPE) {
                            c11 = 'D';
                        } else if (cls2 == Boolean.TYPE) {
                            c11 = 'Z';
                        } else if (cls2 == Character.TYPE) {
                            c11 = 'C';
                        } else if (cls2 == Byte.TYPE) {
                            c11 = 'B';
                        } else if (cls2 == Short.TYPE) {
                            c11 = 'S';
                        }
                        char[] cArr = new char[i13 + 1];
                        for (int i14 = 0; i14 < i13; i14++) {
                            cArr[i14] = '[';
                        }
                        cArr[i13] = c11;
                        actualTypeArguments[i12] = C4271s0.m11198n(new String(cArr));
                    }
                }
            }
            Type type = actualTypeArguments[i12];
            if (type instanceof ParameterizedType) {
                actualTypeArguments[i12] = m11271a(cls, (ParameterizedType) type, typeArr, i11);
            }
        }
        return new C4251i0(actualTypeArguments, cls, rawType);
    }

    public AbstractC4285v2(Type type, boolean z11) {
        type.getClass();
        this.f8985a = BeanUtils.m11084i(type);
        this.f8986b = (Class<? super T>) BeanUtils.m11048G(type);
    }

    public AbstractC4285v2(Type... typeArr) {
        if (typeArr != null && typeArr.length != 0) {
            Class<?> cls = getClass();
            Type typeM11271a = m11271a(cls, (ParameterizedType) ((ParameterizedType) cls.getGenericSuperclass()).getActualTypeArguments()[0], typeArr, 0);
            this.f8985a = typeM11271a;
            this.f8986b = (Class<? super T>) BeanUtils.m11048G(typeM11271a);
            return;
        }
        throw null;
    }
}
