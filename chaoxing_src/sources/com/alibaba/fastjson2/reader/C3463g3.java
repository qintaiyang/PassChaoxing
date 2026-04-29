package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3463g3 extends AbstractC3398aa {

    /* renamed from: c */
    public final Class f6385c;

    /* renamed from: d */
    public final Class f6386d;

    /* renamed from: e */
    public final long f6387e;

    /* renamed from: f */
    public final String f6388f;

    /* renamed from: g */
    public final long f6389g;

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        int i9;
        Class<?> cls;
        Function functionM7396s;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f6386d, collection.size());
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null && (cls = next.getClass()) != this.f6385c && (functionM7396s = C3359l.m7331q().m7396s(cls, this.f6385c)) != null) {
                next = functionM7396s.apply(next);
            }
            if (this.f6385c.isInstance(next)) {
                i9 = i10 + 1;
                objArr[i10] = next;
            } else {
                InterfaceC3618u3 interfaceC3618u3M7393p = C3359l.m7331q().m7393p(this.f6385c);
                if (next instanceof Map) {
                    next = interfaceC3618u3M7393p.mo6472g((Map) next, new JSONReader.Feature[0]);
                } else if (next instanceof Collection) {
                    next = interfaceC3618u3M7393p.mo6476p((Collection) next);
                } else if (next instanceof Object[]) {
                    next = interfaceC3618u3M7393p.mo6476p(JSONArray.m6627of((Object[]) next));
                } else if (next != null) {
                    Class<?> cls2 = next.getClass();
                    if (!cls2.isArray()) {
                        throw new JSONException("component type not match, expect " + this.f6385c.getName() + ", but " + cls2);
                    }
                    int length = Array.getLength(next);
                    JSONArray jSONArray = new JSONArray(length);
                    for (int i11 = 0; i11 < length; i11++) {
                        jSONArray.add(Array.get(next, i11));
                    }
                    next = interfaceC3618u3M7393p.mo6476p(jSONArray);
                }
                i9 = i10 + 1;
                objArr[i10] = next;
            }
            i10 = i9;
        }
        return objArr;
    }

    public C3463g3(Class cls) {
        super(cls);
        Class<?> componentType = cls.getComponentType();
        this.f6385c = componentType;
        String strM7914l = C3745s0.m7914l(componentType);
        this.f6387e = C3753x.m7964a(strM7914l);
        String str = '[' + strM7914l;
        this.f6388f = str;
        this.f6389g = C3753x.m7964a(str);
        this.f6386d = C3745s0.m7908f(componentType);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objMo6783T1;
        if (jSONReader.mo6755F0() == -110) {
            jSONReader.mo6824g1();
            long jMo6826g3 = jSONReader.mo6826g3();
            if (jMo6826g3 != C3451f3.f6365d && jMo6826g3 != this.f6389g) {
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                if (jSONReader.m6804a1(j9)) {
                    InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                    if (interfaceC3618u3M6905m == null) {
                        interfaceC3618u3M6905m = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), this.f6261b, j9);
                    }
                    InterfaceC3618u3 interfaceC3618u3 = interfaceC3618u3M6905m;
                    if (interfaceC3618u3 != null) {
                        return interfaceC3618u3.mo6470e(jSONReader, type, obj, j9);
                    }
                    throw new JSONException(jSONReader.mo6765K0("auotype not support : " + jSONReader.mo6751D0()));
                }
                throw new JSONException(jSONReader.mo6765K0("not support autotype : " + jSONReader.mo6751D0()));
            }
        }
        JSONReader jSONReader2 = jSONReader;
        int iMo6859p3 = jSONReader2.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f6386d, iMo6859p3);
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            if (jSONReader2.mo6797Y0()) {
                String strMo6816d3 = jSONReader2.mo6816d3();
                if ("..".equals(strMo6816d3)) {
                    objMo6783T1 = objArr;
                } else {
                    jSONReader2.m6827h(objArr, i9, JSONPath.m6641B(strMo6816d3));
                    objMo6783T1 = null;
                }
            } else {
                InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader2.mo6840l0(this.f6386d, this.f6387e, j9);
                if (interfaceC3618u3Mo6840l0 != null) {
                    JSONReader jSONReader3 = jSONReader2;
                    objMo6783T1 = interfaceC3618u3Mo6840l0.mo6463K(jSONReader3, null, null, j9);
                    jSONReader2 = jSONReader3;
                } else {
                    objMo6783T1 = jSONReader2.mo6783T1(this.f6385c);
                }
            }
            objArr[i9] = objMo6783T1;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            Object[] objArrCopyOf = (Object[]) Array.newInstance((Class<?>) this.f6385c, 16);
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
                }
                objArrCopyOf[i9] = jSONReader.mo6783T1(this.f6385c);
                jSONReader.mo6837k1(',');
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(objArrCopyOf, i9);
        }
        if (jSONReader.m6844m0() == '\"' && jSONReader.mo6819e3().isEmpty()) {
            return null;
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }
}
