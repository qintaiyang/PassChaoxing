package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.da */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3960da<T> extends C4155v3<T> {

    /* renamed from: u */
    public final Class[] f8066u;

    /* renamed from: v */
    public final String[] f8067v;

    /* renamed from: w */
    public final Map<Long, Class> f8068w;

    public C3960da(Class cls, Supplier<T> supplier, String str, Class[] clsArr, String[] strArr, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, null, JSONReader.Feature.SupportAutoType.mask, null, supplier, null, abstractC4030kArr);
        this.f8066u = clsArr;
        this.f8068w = new HashMap(clsArr.length);
        this.f8067v = new String[clsArr.length];
        for (int i11 = 0; i11 < clsArr.length; i11++) {
            Class cls2 = clsArr[i11];
            String simpleName = (strArr == null || strArr.length < i11 + 1) ? null : strArr[i11];
            if (simpleName == null || simpleName.isEmpty()) {
                simpleName = cls2.getSimpleName();
            }
            this.f8068w.put(Long.valueOf(C4279x.m11246a(simpleName)), cls2);
            this.f8067v[i11] = simpleName;
        }
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public T mo9750I(long j11) {
        Supplier<T> supplier = this.f8054c;
        if (supplier == null) {
            return null;
        }
        return (T) supplier.get();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        if (!jSONReader.mo10082Z0()) {
            return (T) super.mo9758e(jSONReader, type, obj, j11);
        }
        long jMo10115i3 = jSONReader.mo10115i3();
        for (Class cls : this.f8066u) {
            if (Enum.class.isAssignableFrom(cls)) {
                InterfaceC4144u3 interfaceC4144u3M10028B0 = jSONReader.m10028B0(cls);
                T t11 = interfaceC4144u3M10028B0 instanceof C4103q6 ? (T) ((C4103q6) interfaceC4144u3M10028B0).m10964c(jMo10115i3) : interfaceC4144u3M10028B0 instanceof C4092p6 ? (T) ((C4092p6) interfaceC4144u3M10028B0).m10957c(jMo10115i3) : null;
                if (t11 != null) {
                    return t11;
                }
            }
        }
        throw new JSONException(jSONReader.mo10047K0("not support input " + jSONReader.mo10033D0()));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        Class cls = this.f8068w.get(Long.valueOf(j11));
        if (cls == null) {
            return null;
        }
        return objectReaderProvider.m10675p(cls);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: w */
    public InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11) {
        Class cls = this.f8068w.get(Long.valueOf(j11));
        if (cls == null) {
            return null;
        }
        return c3837b.m10186l(cls);
    }
}
