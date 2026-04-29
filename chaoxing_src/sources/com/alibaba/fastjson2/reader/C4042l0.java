package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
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
public class C4042l0<T> extends C4165w2<T> {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4042l0(String str, Type type, Class cls, int i11, long j11, String str2, JSONSchema jSONSchema, Method method) {
        Type type2;
        super(str, type, cls, i11, j11, str2, null, null, jSONSchema, method, null, null);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            type2 = actualTypeArguments.length > 0 ? actualTypeArguments[0] : null;
        }
        this.f8286r = type2;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        if (this.f8657u == null) {
            this.f8657u = jSONReader.m10153t0().m10186l(this.f8272d);
        }
        mo10691i(t11, jSONReader.mo10062S0() ? this.f8657u.mo9751K(jSONReader, this.f8272d, this.f8270b, 0L) : this.f8657u.mo9758e(jSONReader, this.f8272d, this.f8270b, 0L));
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Collection collection = (Collection) this.f8275g.invoke(t11, null);
            if (collection == Collections.EMPTY_LIST || collection == Collections.EMPTY_SET || collection == null) {
                JSONSchema jSONSchema = this.f8279k;
                if (jSONSchema != null) {
                    jSONSchema.m11018j(collection);
                    return;
                }
                return;
            }
            String name = collection.getClass().getName();
            if ("java.util.Collections$UnmodifiableRandomAccessList".equals(name) || "java.util.Arrays$ArrayList".equals(name) || "java.util.Collections$SingletonList".equals(name) || name.startsWith("java.util.ImmutableCollections$") || obj == collection) {
                return;
            }
            for (Object objMo9767s : (Collection) obj) {
                if (objMo9767s == null) {
                    collection.add(objMo9767s);
                } else {
                    if (objMo9767s instanceof Map) {
                        Type type = this.f8286r;
                        if ((type instanceof Class) && !((Class) type).isAssignableFrom(objMo9767s.getClass())) {
                            if (this.f8288t == null) {
                                this.f8288t = C3885l.m10613q().m10675p(this.f8286r);
                            }
                            objMo9767s = this.f8288t.mo9767s((Map) objMo9767s, 0L);
                        }
                    }
                    collection.add(objMo9767s);
                }
            }
            JSONSchema jSONSchema2 = this.f8279k;
            if (jSONSchema2 != null) {
                jSONSchema2.m11018j(collection);
            }
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
