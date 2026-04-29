package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.da */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3434da<T> extends C3629v3<T> {

    /* renamed from: u */
    public final Class[] f6339u;

    /* renamed from: v */
    public final String[] f6340v;

    /* renamed from: w */
    public final Map<Long, Class> f6341w;

    public C3434da(Class cls, Supplier<T> supplier, String str, Class[] clsArr, String[] strArr, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, null, JSONReader.Feature.SupportAutoType.mask, null, supplier, null, abstractC3504kArr);
        this.f6339u = clsArr;
        this.f6341w = new HashMap(clsArr.length);
        this.f6340v = new String[clsArr.length];
        for (int i9 = 0; i9 < clsArr.length; i9++) {
            Class cls2 = clsArr[i9];
            String simpleName = (strArr == null || strArr.length < i9 + 1) ? null : strArr[i9];
            if (simpleName == null || simpleName.isEmpty()) {
                simpleName = cls2.getSimpleName();
            }
            this.f6341w.put(Long.valueOf(C3753x.m7964a(simpleName)), cls2);
            this.f6340v[i9] = simpleName;
        }
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public T mo6462I(long j9) {
        Supplier<T> supplier = this.f6327c;
        if (supplier == null) {
            return null;
        }
        return (T) supplier.get();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (!jSONReader.mo6800Z0()) {
            return (T) super.mo6470e(jSONReader, type, obj, j9);
        }
        long jMo6833i3 = jSONReader.mo6833i3();
        for (Class cls : this.f6339u) {
            if (Enum.class.isAssignableFrom(cls)) {
                InterfaceC3618u3 interfaceC3618u3M6746B0 = jSONReader.m6746B0(cls);
                T t9 = interfaceC3618u3M6746B0 instanceof C3577q6 ? (T) ((C3577q6) interfaceC3618u3M6746B0).m7682c(jMo6833i3) : interfaceC3618u3M6746B0 instanceof C3566p6 ? (T) ((C3566p6) interfaceC3618u3M6746B0).m7675c(jMo6833i3) : null;
                if (t9 != null) {
                    return t9;
                }
            }
        }
        throw new JSONException(jSONReader.mo6765K0("not support input " + jSONReader.mo6751D0()));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: r */
    public InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9) {
        Class cls = this.f6341w.get(Long.valueOf(j9));
        if (cls == null) {
            return null;
        }
        return objectReaderProvider.m7393p(cls);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: w */
    public InterfaceC3618u3 mo6482w(JSONReader.C3311b c3311b, long j9) {
        Class cls = this.f6341w.get(Long.valueOf(j9));
        if (cls == null) {
            return null;
        }
        return c3311b.m6904l(cls);
    }
}
