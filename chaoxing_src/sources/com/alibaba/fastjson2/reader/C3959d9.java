package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3959d9 extends C3971e9 {
    public C3959d9(Class cls, Class cls2, long j11) {
        super(cls, cls2, null, String.class, j11, null);
    }

    @Override // com.alibaba.fastjson2.reader.C3971e9, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        C3959d9 c3959d9;
        JSONReader jSONReader2;
        Map map;
        Object objPut;
        JSONReader jSONReader3;
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, j11);
        }
        if (!jSONReader.mo10119k1('{')) {
            if (jSONReader.m10126m0() == '[') {
                jSONReader.mo10106g1();
                if (jSONReader.m10126m0() == '{') {
                    jSONReader3 = jSONReader;
                    Object objMo9758e = mo9758e(jSONReader3, String.class, obj, j11);
                    if (jSONReader3.mo10119k1(']')) {
                        jSONReader3.mo10119k1(',');
                        return objMo9758e;
                    }
                } else {
                    jSONReader3 = jSONReader;
                }
                throw new JSONException(jSONReader3.mo10047K0("expect '{', but '['"));
            }
            c3959d9 = this;
            jSONReader2 = jSONReader;
            if (jSONReader2.mo10139p1()) {
                return null;
            }
        } else {
            c3959d9 = this;
            jSONReader2 = jSONReader;
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader2.m10153t0();
        if (c3959d9.f8081c == HashMap.class) {
            map = new HashMap();
        } else {
            map = (Map) mo9750I(c3837bM10153t0.m10184j() | j11);
        }
        long jM10184j = j11 | c3837bM10153t0.m10184j();
        int i11 = 0;
        while (!jSONReader2.mo10119k1('}')) {
            String strMo10132n2 = jSONReader2.mo10132n2();
            String strMo10101e3 = jSONReader2.mo10101e3();
            if ((i11 != 0 || (JSONReader.Feature.SupportAutoType.mask & jM10184j) == 0 || !strMo10132n2.equals(mo9755Q())) && (objPut = map.put(strMo10132n2, strMo10101e3)) != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & jM10184j) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(strMo10101e3);
                    map.put(strMo10132n2, strMo10101e3);
                } else {
                    map.put(strMo10132n2, JSONArray.m9907of(objPut, (Object) strMo10101e3));
                }
            }
            i11++;
        }
        jSONReader2.mo10119k1(',');
        return map;
    }
}
