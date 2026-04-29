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
public final class C3433d9 extends C3445e9 {
    public C3433d9(Class cls, Class cls2, long j9) {
        super(cls, cls2, null, String.class, j9, null);
    }

    @Override // com.alibaba.fastjson2.reader.C3445e9, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        C3433d9 c3433d9;
        JSONReader jSONReader2;
        Map map;
        Object objPut;
        JSONReader jSONReader3;
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, j9);
        }
        if (!jSONReader.mo6837k1('{')) {
            if (jSONReader.m6844m0() == '[') {
                jSONReader.mo6824g1();
                if (jSONReader.m6844m0() == '{') {
                    jSONReader3 = jSONReader;
                    Object objMo6470e = mo6470e(jSONReader3, String.class, obj, j9);
                    if (jSONReader3.mo6837k1(']')) {
                        jSONReader3.mo6837k1(',');
                        return objMo6470e;
                    }
                } else {
                    jSONReader3 = jSONReader;
                }
                throw new JSONException(jSONReader3.mo6765K0("expect '{', but '['"));
            }
            c3433d9 = this;
            jSONReader2 = jSONReader;
            if (jSONReader2.mo6857p1()) {
                return null;
            }
        } else {
            c3433d9 = this;
            jSONReader2 = jSONReader;
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader2.m6871t0();
        if (c3433d9.f6354c == HashMap.class) {
            map = new HashMap();
        } else {
            map = (Map) mo6462I(c3311bM6871t0.m6902j() | j9);
        }
        long jM6902j = j9 | c3311bM6871t0.m6902j();
        int i9 = 0;
        while (!jSONReader2.mo6837k1('}')) {
            String strMo6850n2 = jSONReader2.mo6850n2();
            String strMo6819e3 = jSONReader2.mo6819e3();
            if ((i9 != 0 || (JSONReader.Feature.SupportAutoType.mask & jM6902j) == 0 || !strMo6850n2.equals(mo6467Q())) && (objPut = map.put(strMo6850n2, strMo6819e3)) != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & jM6902j) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(strMo6819e3);
                    map.put(strMo6850n2, strMo6819e3);
                } else {
                    map.put(strMo6850n2, JSONArray.m6625of(objPut, (Object) strMo6819e3));
                }
            }
            i9++;
        }
        jSONReader2.mo6837k1(',');
        return map;
    }
}
