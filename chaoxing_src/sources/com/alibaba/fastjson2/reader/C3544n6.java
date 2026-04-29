package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.n6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3544n6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3544n6 f6667c = new C3544n6();

    public C3544n6() {
        super(Double[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        Double[] dArr = new Double[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            dArr[i9] = jSONReader.m6842l2();
        }
        return dArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            Double[] dArr = new Double[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - dArr.length > 0) {
                    int length = dArr.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    dArr = (Double[]) Arrays.copyOf(dArr, i11);
                }
                dArr[i9] = jSONReader.m6842l2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(dArr, i9);
        }
        if (jSONReader.mo6800Z0()) {
            String strMo6819e3 = jSONReader.mo6819e3();
            if (strMo6819e3.isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.mo6765K0("not support input " + strMo6819e3));
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        Double dValueOf;
        Double[] dArr = new Double[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                dValueOf = null;
            } else if (obj instanceof Number) {
                dValueOf = Double.valueOf(((Number) obj).doubleValue());
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Double.class);
                if (functionM7396s != null) {
                    dValueOf = (Double) functionM7396s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Double " + obj.getClass());
                }
            }
            dArr[i9] = dValueOf;
            i9++;
        }
        return dArr;
    }
}
