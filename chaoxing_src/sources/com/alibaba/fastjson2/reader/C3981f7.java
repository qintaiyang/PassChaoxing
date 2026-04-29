package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3981f7 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3981f7 f8105c = new C3981f7();

    public C3981f7() {
        super(Integer[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Integer[] numArr = new Integer[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            numArr[i11] = jSONReader.mo10164w2();
        }
        return numArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Integer[] numArr = new Integer[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - numArr.length > 0) {
                    int length = numArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    numArr = (Integer[]) Arrays.copyOf(numArr, i13);
                }
                numArr[i11] = jSONReader.mo10164w2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(numArr, i11);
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
        Integer numValueOf;
        Integer[] numArr = new Integer[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                numValueOf = null;
            } else if (obj instanceof Number) {
                numValueOf = Integer.valueOf(((Number) obj).intValue());
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Integer.class);
                if (functionM10678s != null) {
                    numValueOf = (Integer) functionM10678s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Integer " + obj.getClass());
                }
            }
            numArr[i11] = numValueOf;
            i11++;
        }
        return numArr;
    }
}
