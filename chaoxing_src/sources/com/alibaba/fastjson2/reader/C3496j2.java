package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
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
public class C3496j2<T, V> extends C3639w2<T> {

    /* renamed from: w */
    public final long f6471w;

    /* renamed from: x */
    public final long f6472x;

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        InterfaceC3618u3 interfaceC3618u3;
        Function functionMo6473i = null;
        if (jSONReader.mo6857p1()) {
            mo7409i(t9, null);
            return;
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        InterfaceC3618u3 interfaceC3618u3Mo7425A = mo7425A(c3311bM6871t0);
        InterfaceC3618u3 interfaceC3618u32 = this.f6930u;
        if (interfaceC3618u32 != null) {
            functionMo6473i = interfaceC3618u32.mo6473i();
        } else if (interfaceC3618u3Mo7425A instanceof C3502j8) {
            functionMo6473i = interfaceC3618u3Mo7425A.mo6473i();
        }
        Function functionMo6473i2 = functionMo6473i;
        if (!jSONReader.mo6780S0()) {
            char cM6844m0 = jSONReader.m6844m0();
            if (cM6844m0 != '[') {
                if (cM6844m0 != '{' || !(m7612x(c3311bM6871t0) instanceof AbstractC3429d5)) {
                    mo7409i(t9, jSONReader.mo6780S0() ? interfaceC3618u3Mo7425A.mo6463K(jSONReader, null, null, this.f6546e) : interfaceC3618u3Mo7425A.mo6470e(jSONReader, null, null, this.f6546e));
                    return;
                }
                Object objMo6463K = jSONReader.mo6780S0() ? this.f6561t.mo6463K(jSONReader, null, null, this.f6546e) : this.f6561t.mo6470e(jSONReader, null, null, this.f6546e);
                Collection collection = (Collection) interfaceC3618u3Mo7425A.mo6462I(this.f6546e);
                collection.add(objMo6463K);
                if (functionMo6473i2 != null) {
                    collection = (Collection) functionMo6473i2.apply(collection);
                }
                mo7409i(t9, collection);
                jSONReader.mo6837k1(',');
                return;
            }
            InterfaceC3618u3 interfaceC3618u3M7612x = m7612x(c3311bM6871t0);
            Collection<V> collectionMo7581M = mo7581M(c3311bM6871t0);
            jSONReader.mo6824g1();
            while (!jSONReader.mo6837k1(']')) {
                InterfaceC3618u3 interfaceC3618u33 = interfaceC3618u3M7612x;
                collectionMo7581M.add(interfaceC3618u33.mo6470e(jSONReader, null, null, 0L));
                jSONReader.mo6837k1(',');
                interfaceC3618u3M7612x = interfaceC3618u33;
            }
            if (functionMo6473i2 != null) {
                collectionMo7581M = (Collection<V>) ((Collection) functionMo6473i2.apply(collectionMo7581M));
            }
            mo7409i(t9, collectionMo7581M);
            jSONReader.mo6837k1(',');
            return;
        }
        Class cls = this.f6544c;
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c)) {
            long jMo6826g3 = jSONReader.mo6826g3();
            if (jMo6826g3 != this.f6471w && jSONReader.m6804a1(this.f6546e)) {
                InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                interfaceC3618u3Mo7425A = interfaceC3618u3M6905m == null ? c3311bM6871t0.m6907o(jSONReader.mo6751D0(), cls, this.f6471w) : interfaceC3618u3M6905m;
                functionMo6473i2 = interfaceC3618u3Mo7425A.mo6473i();
            }
        }
        if (jSONReader.mo6797Y0()) {
            String strMo6816d3 = jSONReader.mo6816d3();
            if ("..".equals(strMo6816d3)) {
                mo7409i(t9, t9);
                return;
            } else {
                m7606o(jSONReader, t9, strMo6816d3);
                return;
            }
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        Object[] objArr = new Object[iMo6859p3];
        InterfaceC3618u3 interfaceC3618u3M7612x2 = m7612x(c3311bM6871t0);
        int i9 = 0;
        while (i9 < iMo6859p3) {
            InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(m7611v(), mo7583w(), this.f6546e);
            if (interfaceC3618u3Mo6840l0 != null) {
                objArr[i9] = interfaceC3618u3Mo6840l0.mo6463K(jSONReader, this.f6545d, this.f6543b, 0L);
                interfaceC3618u3 = interfaceC3618u3M7612x2;
            } else {
                interfaceC3618u3 = interfaceC3618u3M7612x2;
                objArr[i9] = interfaceC3618u3.mo6463K(jSONReader, this.f6545d, this.f6543b, 0L);
            }
            i9++;
            interfaceC3618u3M7612x2 = interfaceC3618u3;
        }
        Collection collection2 = (Collection) interfaceC3618u3Mo7425A.mo6462I(this.f6546e);
        for (int i10 = 0; i10 < iMo6859p3; i10++) {
            collection2.add(objArr[i10]);
        }
        if (functionMo6473i2 != null) {
            collection2 = (Collection) functionMo6473i2.apply(collection2);
        }
        mo7409i(t9, collection2);
    }

    public C3496j2(String str, Type type, Class cls, Type type2, Class cls2, int i9, long j9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i9, j9, str2, locale, obj, jSONSchema, method, field, biConsumer);
        this.f6559r = type2;
        this.f6560s = cls2;
        this.f6472x = cls2 == null ? 0L : C3753x.m7964a(cls2.getName());
        this.f6471w = cls != null ? C3753x.m7964a(C3745s0.m7914l(cls)) : 0L;
        if (str2 == null || type2 != Date.class) {
            return;
        }
        this.f6561t = new C3522l6(str2, locale);
    }

    /* renamed from: M */
    public Collection<V> mo7581M(JSONReader.C3311b c3311b) {
        Class cls = this.f6544c;
        return (cls == List.class || cls == Collection.class || cls == ArrayList.class) ? new ArrayList() : (Collection) mo7425A(c3311b).mo6464L();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: r */
    public InterfaceC3618u3 mo7582r(JSONReader jSONReader) {
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6096c)) {
            return null;
        }
        long jMo6826g3 = jSONReader.mo6826g3();
        long jM6856p0 = jSONReader.m6856p0(this.f6546e);
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        JSONReader.a aVarM6898f = c3311bM6871t0.m6898f();
        if (aVarM6898f != null) {
            Class clsE = aVarM6898f.e(jMo6826g3, this.f6544c, jM6856p0);
            if (clsE == null) {
                clsE = aVarM6898f.c(jSONReader.mo6751D0(), this.f6544c, jM6856p0);
            }
            if (clsE != null) {
                return c3311bM6871t0.m6904l(this.f6544c);
            }
        }
        if (!jSONReader.m6804a1(jM6856p0)) {
            throw new JSONException(jSONReader.mo6765K0("autoType not support input " + jSONReader.mo6751D0()));
        }
        InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
        if (interfaceC3618u3M6905m == null) {
            interfaceC3618u3M6905m = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), this.f6544c, jM6856p0);
        }
        if (interfaceC3618u3M6905m instanceof C3502j8) {
            C3502j8 c3502j8 = (C3502j8) interfaceC3618u3M6905m;
            interfaceC3618u3M6905m = new C3502j8(this.f6545d, this.f6544c, c3502j8.f6533d, this.f6559r, c3502j8.f6539j);
        }
        if (interfaceC3618u3M6905m != null) {
            return interfaceC3618u3M6905m;
        }
        throw new JSONException(jSONReader.mo6765K0("auotype not support : " + jSONReader.mo6751D0()));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: w */
    public long mo7583w() {
        return this.f6472x;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        Function functionM7396s;
        int i9 = 0;
        if (jSONReader.mo6780S0()) {
            int iMo6859p3 = jSONReader.mo6859p3();
            Object[] objArr = new Object[iMo6859p3];
            InterfaceC3618u3 interfaceC3618u3M7612x = m7612x(jSONReader.m6871t0());
            while (i9 < iMo6859p3) {
                JSONReader jSONReader2 = jSONReader;
                objArr[i9] = interfaceC3618u3M7612x.mo6470e(jSONReader2, null, null, 0L);
                i9++;
                jSONReader = jSONReader2;
            }
            return Arrays.asList(objArr);
        }
        if (jSONReader.m6844m0() == '[') {
            JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
            InterfaceC3618u3 interfaceC3618u3M7612x2 = m7612x(c3311bM6871t0);
            Collection<V> collectionMo7581M = mo7581M(c3311bM6871t0);
            jSONReader.mo6824g1();
            while (!jSONReader.mo6837k1(']')) {
                collectionMo7581M.add(interfaceC3618u3M7612x2.mo6470e(jSONReader, null, null, 0L));
                jSONReader.mo6837k1(',');
                interfaceC3618u3M7612x2 = interfaceC3618u3M7612x2;
            }
            jSONReader.mo6837k1(',');
            return collectionMo7581M;
        }
        if (jSONReader.mo6800Z0()) {
            String strMo6819e3 = jSONReader.mo6819e3();
            Type type = this.f6559r;
            if ((type instanceof Class) && Number.class.isAssignableFrom((Class) type) && (functionM7396s = jSONReader.m6871t0().m6909q().m7396s(String.class, this.f6559r)) != null) {
                Collection<V> collectionMo7581M2 = mo7581M(jSONReader.m6871t0());
                if (strMo6819e3.indexOf(44) != -1) {
                    String[] strArrSplit = strMo6819e3.split(",");
                    int length = strArrSplit.length;
                    while (i9 < length) {
                        collectionMo7581M2.add(functionM7396s.apply(strArrSplit[i9]));
                        i9++;
                    }
                }
                return collectionMo7581M2;
            }
        }
        throw new JSONException(jSONReader.mo6765K0("TODO : " + getClass()));
    }
}
