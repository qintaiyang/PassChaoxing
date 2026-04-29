package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3957d7 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3957d7 f8065c = new C3957d7();

    public C3957d7() {
        super(Short[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Short shValueOf;
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Short[] shArr = new Short[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            Integer numMo10164w2 = jSONReader.mo10164w2();
            if (numMo10164w2 == null) {
                shValueOf = null;
            } else {
                shValueOf = Short.valueOf(numMo10164w2.shortValue());
            }
            shArr[i11] = shValueOf;
        }
        return shArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        short sShortValue;
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Short[] shArr = new Short[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - shArr.length > 0) {
                    int length = shArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    shArr = (Short[]) Arrays.copyOf(shArr, i13);
                }
                Integer numMo10164w2 = jSONReader.mo10164w2();
                if (numMo10164w2 == null) {
                    sShortValue = 0;
                } else {
                    sShortValue = numMo10164w2.shortValue();
                }
                shArr[i11] = Short.valueOf(sShortValue);
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(shArr, i11);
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
        Short shValueOf;
        Short[] shArr = new Short[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                shValueOf = null;
            } else if (obj instanceof Number) {
                shValueOf = Short.valueOf(((Number) obj).shortValue());
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Short.class);
                if (functionM10678s != null) {
                    shValueOf = (Short) functionM10678s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Short " + obj.getClass());
                }
            }
            shArr[i11] = shValueOf;
            i11++;
        }
        return shArr;
    }
}
