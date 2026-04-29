package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4022j2<T, V> extends C4165w2<T> {

    /* renamed from: w */
    public final long f8198w;

    /* renamed from: x */
    public final long f8199x;

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        InterfaceC4144u3 interfaceC4144u3;
        Function functionMo9761i = null;
        if (jSONReader.mo10139p1()) {
            mo10691i(t11, null);
            return;
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        InterfaceC4144u3 interfaceC4144u3Mo10707A = mo10707A(c3837bM10153t0);
        InterfaceC4144u3 interfaceC4144u32 = this.f8657u;
        if (interfaceC4144u32 != null) {
            functionMo9761i = interfaceC4144u32.mo9761i();
        } else if (interfaceC4144u3Mo10707A instanceof C4028j8) {
            functionMo9761i = interfaceC4144u3Mo10707A.mo9761i();
        }
        Function functionMo9761i2 = functionMo9761i;
        if (!jSONReader.mo10062S0()) {
            char cM10126m0 = jSONReader.m10126m0();
            if (cM10126m0 != '[') {
                if (cM10126m0 != '{' || !(m10894x(c3837bM10153t0) instanceof AbstractC3955d5)) {
                    mo10691i(t11, jSONReader.mo10062S0() ? interfaceC4144u3Mo10707A.mo9751K(jSONReader, null, null, this.f8273e) : interfaceC4144u3Mo10707A.mo9758e(jSONReader, null, null, this.f8273e));
                    return;
                }
                Object objMo9751K = jSONReader.mo10062S0() ? this.f8288t.mo9751K(jSONReader, null, null, this.f8273e) : this.f8288t.mo9758e(jSONReader, null, null, this.f8273e);
                Collection collection = (Collection) interfaceC4144u3Mo10707A.mo9750I(this.f8273e);
                collection.add(objMo9751K);
                if (functionMo9761i2 != null) {
                    collection = (Collection) functionMo9761i2.apply(collection);
                }
                mo10691i(t11, collection);
                jSONReader.mo10119k1(',');
                return;
            }
            InterfaceC4144u3 interfaceC4144u3M10894x = m10894x(c3837bM10153t0);
            Collection<V> collectionMo10863M = mo10863M(c3837bM10153t0);
            jSONReader.mo10106g1();
            while (!jSONReader.mo10119k1(']')) {
                InterfaceC4144u3 interfaceC4144u33 = interfaceC4144u3M10894x;
                collectionMo10863M.add(interfaceC4144u33.mo9758e(jSONReader, null, null, 0L));
                jSONReader.mo10119k1(',');
                interfaceC4144u3M10894x = interfaceC4144u33;
            }
            if (functionMo9761i2 != null) {
                collectionMo10863M = (Collection<V>) ((Collection) functionMo9761i2.apply(collectionMo10863M));
            }
            mo10691i(t11, collectionMo10863M);
            jSONReader.mo10119k1(',');
            return;
        }
        Class cls = this.f8271c;
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c)) {
            long jMo10108g3 = jSONReader.mo10108g3();
            if (jMo10108g3 != this.f8198w && jSONReader.m10086a1(this.f8273e)) {
                InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
                interfaceC4144u3Mo10707A = interfaceC4144u3M10187m == null ? c3837bM10153t0.m10189o(jSONReader.mo10033D0(), cls, this.f8198w) : interfaceC4144u3M10187m;
                functionMo9761i2 = interfaceC4144u3Mo10707A.mo9761i();
            }
        }
        if (jSONReader.mo10079Y0()) {
            String strMo10098d3 = jSONReader.mo10098d3();
            if ("..".equals(strMo10098d3)) {
                mo10691i(t11, t11);
                return;
            } else {
                m10888o(jSONReader, t11, strMo10098d3);
                return;
            }
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        Object[] objArr = new Object[iMo10141p3];
        InterfaceC4144u3 interfaceC4144u3M10894x2 = m10894x(c3837bM10153t0);
        int i11 = 0;
        while (i11 < iMo10141p3) {
            InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(m10893v(), mo10865w(), this.f8273e);
            if (interfaceC4144u3Mo10122l0 != null) {
                objArr[i11] = interfaceC4144u3Mo10122l0.mo9751K(jSONReader, this.f8272d, this.f8270b, 0L);
                interfaceC4144u3 = interfaceC4144u3M10894x2;
            } else {
                interfaceC4144u3 = interfaceC4144u3M10894x2;
                objArr[i11] = interfaceC4144u3.mo9751K(jSONReader, this.f8272d, this.f8270b, 0L);
            }
            i11++;
            interfaceC4144u3M10894x2 = interfaceC4144u3;
        }
        Collection collection2 = (Collection) interfaceC4144u3Mo10707A.mo9750I(this.f8273e);
        for (int i12 = 0; i12 < iMo10141p3; i12++) {
            collection2.add(objArr[i12]);
        }
        if (functionMo9761i2 != null) {
            collection2 = (Collection) functionMo9761i2.apply(collection2);
        }
        mo10691i(t11, collection2);
    }

    public C4022j2(String str, Type type, Class cls, Type type2, Class cls2, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i11, j11, str2, locale, obj, jSONSchema, method, field, biConsumer);
        this.f8286r = type2;
        this.f8287s = cls2;
        this.f8199x = cls2 == null ? 0L : C4279x.m11246a(cls2.getName());
        this.f8198w = cls != null ? C4279x.m11246a(C4271s0.m11196l(cls)) : 0L;
        if (str2 == null || type2 != Date.class) {
            return;
        }
        this.f8288t = new C4048l6(str2, locale);
    }

    /* renamed from: M */
    public Collection<V> mo10863M(JSONReader.C3837b c3837b) {
        Class cls = this.f8271c;
        return (cls == List.class || cls == Collection.class || cls == ArrayList.class) ? new ArrayList() : (Collection) mo10707A(c3837b).mo9752L();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: r */
    public InterfaceC4144u3 mo10864r(JSONReader jSONReader) {
        if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7823c)) {
            return null;
        }
        long jMo10108g3 = jSONReader.mo10108g3();
        long jM10138p0 = jSONReader.m10138p0(this.f8273e);
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        JSONReader.InterfaceC3836a interfaceC3836aM10180f = c3837bM10153t0.m10180f();
        if (interfaceC3836aM10180f != null) {
            Class<?> clsMo122e = interfaceC3836aM10180f.mo122e(jMo10108g3, this.f8271c, jM10138p0);
            if (clsMo122e == null) {
                clsMo122e = interfaceC3836aM10180f.mo121c(jSONReader.mo10033D0(), this.f8271c, jM10138p0);
            }
            if (clsMo122e != null) {
                return c3837bM10153t0.m10186l(this.f8271c);
            }
        }
        if (!jSONReader.m10086a1(jM10138p0)) {
            throw new JSONException(jSONReader.mo10047K0("autoType not support input " + jSONReader.mo10033D0()));
        }
        InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
        if (interfaceC4144u3M10187m == null) {
            interfaceC4144u3M10187m = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), this.f8271c, jM10138p0);
        }
        if (interfaceC4144u3M10187m instanceof C4028j8) {
            C4028j8 c4028j8 = (C4028j8) interfaceC4144u3M10187m;
            interfaceC4144u3M10187m = new C4028j8(this.f8272d, this.f8271c, c4028j8.f8260d, this.f8286r, c4028j8.f8266j);
        }
        if (interfaceC4144u3M10187m != null) {
            return interfaceC4144u3M10187m;
        }
        throw new JSONException(jSONReader.mo10047K0("auotype not support : " + jSONReader.mo10033D0()));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: w */
    public long mo10865w() {
        return this.f8199x;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        Function functionM10678s;
        int i11 = 0;
        if (jSONReader.mo10062S0()) {
            int iMo10141p3 = jSONReader.mo10141p3();
            Object[] objArr = new Object[iMo10141p3];
            InterfaceC4144u3 interfaceC4144u3M10894x = m10894x(jSONReader.m10153t0());
            while (i11 < iMo10141p3) {
                JSONReader jSONReader2 = jSONReader;
                objArr[i11] = interfaceC4144u3M10894x.mo9758e(jSONReader2, null, null, 0L);
                i11++;
                jSONReader = jSONReader2;
            }
            return Arrays.asList(objArr);
        }
        if (jSONReader.m10126m0() == '[') {
            JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
            InterfaceC4144u3 interfaceC4144u3M10894x2 = m10894x(c3837bM10153t0);
            Collection<V> collectionMo10863M = mo10863M(c3837bM10153t0);
            jSONReader.mo10106g1();
            while (!jSONReader.mo10119k1(']')) {
                collectionMo10863M.add(interfaceC4144u3M10894x2.mo9758e(jSONReader, null, null, 0L));
                jSONReader.mo10119k1(',');
                interfaceC4144u3M10894x2 = interfaceC4144u3M10894x2;
            }
            jSONReader.mo10119k1(',');
            return collectionMo10863M;
        }
        if (jSONReader.mo10082Z0()) {
            String strMo10101e3 = jSONReader.mo10101e3();
            Type type = this.f8286r;
            if ((type instanceof Class) && Number.class.isAssignableFrom((Class) type) && (functionM10678s = jSONReader.m10153t0().m10191q().m10678s(String.class, this.f8286r)) != null) {
                Collection<V> collectionMo10863M2 = mo10863M(jSONReader.m10153t0());
                if (strMo10101e3.indexOf(44) != -1) {
                    String[] strArrSplit = strMo10101e3.split(",");
                    int length = strArrSplit.length;
                    while (i11 < length) {
                        collectionMo10863M2.add(functionM10678s.apply(strArrSplit[i11]));
                        i11++;
                    }
                }
                return collectionMo10863M2;
            }
        }
        throw new JSONException(jSONReader.mo10047K0("TODO : " + getClass()));
    }
}
