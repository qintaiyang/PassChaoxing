package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3516l0<T> extends C3639w2<T> {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3516l0(String str, Type type, Class cls, int i9, long j9, String str2, JSONSchema jSONSchema, Method method) {
        Type type2;
        super(str, type, cls, i9, j9, str2, null, null, jSONSchema, method, null, null);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            type2 = actualTypeArguments.length > 0 ? actualTypeArguments[0] : null;
        }
        this.f6559r = type2;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        if (this.f6930u == null) {
            this.f6930u = jSONReader.m6871t0().m6904l(this.f6545d);
        }
        mo7409i(t9, jSONReader.mo6780S0() ? this.f6930u.mo6463K(jSONReader, this.f6545d, this.f6543b, 0L) : this.f6930u.mo6470e(jSONReader, this.f6545d, this.f6543b, 0L));
    }

    @Override // com.alibaba.fastjson2.reader.C3639w2, com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Collection collection = (Collection) this.f6548g.invoke(t9, null);
            if (collection == Collections.EMPTY_LIST || collection == Collections.EMPTY_SET || collection == null) {
                JSONSchema jSONSchema = this.f6552k;
                if (jSONSchema != null) {
                    jSONSchema.m7736j(collection);
                    return;
                }
                return;
            }
            String name = collection.getClass().getName();
            if ("java.util.Collections$UnmodifiableRandomAccessList".equals(name) || "java.util.Arrays$ArrayList".equals(name) || "java.util.Collections$SingletonList".equals(name) || name.startsWith("java.util.ImmutableCollections$") || obj == collection) {
                return;
            }
            for (Object objMo6479s : (Collection) obj) {
                if (objMo6479s == null) {
                    collection.add(objMo6479s);
                } else {
                    if (objMo6479s instanceof Map) {
                        Type type = this.f6559r;
                        if ((type instanceof Class) && !((Class) type).isAssignableFrom(objMo6479s.getClass())) {
                            if (this.f6561t == null) {
                                this.f6561t = C3359l.m7331q().m7393p(this.f6559r);
                            }
                            objMo6479s = this.f6561t.mo6479s((Map) objMo6479s, 0L);
                        }
                    }
                    collection.add(objMo6479s);
                }
            }
            JSONSchema jSONSchema2 = this.f6552k;
            if (jSONSchema2 != null) {
                jSONSchema2.m7736j(collection);
            }
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
