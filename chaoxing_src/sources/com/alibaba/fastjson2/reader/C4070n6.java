package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.n6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4070n6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4070n6 f8394c = new C4070n6();

    public C4070n6() {
        super(Double[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Double[] dArr = new Double[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            dArr[i11] = jSONReader.m10124l2();
        }
        return dArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Double[] dArr = new Double[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - dArr.length > 0) {
                    int length = dArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    dArr = (Double[]) Arrays.copyOf(dArr, i13);
                }
                dArr[i11] = jSONReader.m10124l2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(dArr, i11);
        }
        if (jSONReader.mo10082Z0()) {
            String strMo10101e3 = jSONReader.mo10101e3();
            if (strMo10101e3.isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.mo10047K0("not support input " + strMo10101e3));
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        Double dValueOf;
        Double[] dArr = new Double[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                dValueOf = null;
            } else if (obj instanceof Number) {
                dValueOf = Double.valueOf(((Number) obj).doubleValue());
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Double.class);
                if (functionM10678s != null) {
                    dValueOf = (Double) functionM10678s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Double " + obj.getClass());
                }
            }
            dArr[i11] = dValueOf;
            i11++;
        }
        return dArr;
    }
}
