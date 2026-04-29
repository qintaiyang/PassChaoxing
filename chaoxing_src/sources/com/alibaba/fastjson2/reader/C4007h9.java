package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4007h9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4007h9 f8144c = new C4007h9();

    public C4007h9() {
        super(Number[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Number[] numberArr = new Number[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            numberArr[i11] = jSONReader.mo10075W2();
        }
        return numberArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Number[] numberArr = new Number[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - numberArr.length > 0) {
                    int length = numberArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    numberArr = (Number[]) Arrays.copyOf(numberArr, i13);
                }
                numberArr[i11] = jSONReader.mo10075W2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(numberArr, i11);
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        Number[] numberArr = new Number[collection.size()];
        int i11 = 0;
        for (Object objApply : collection) {
            if (objApply != null && !(objApply instanceof Number)) {
                Function functionM10678s = C3885l.m10613q().m10678s(objApply.getClass(), Number.class);
                if (functionM10678s != null) {
                    objApply = functionM10678s.apply(objApply);
                } else {
                    throw new JSONException("can not cast to Number " + objApply.getClass());
                }
            }
            numberArr[i11] = (Number) objApply;
            i11++;
        }
        return numberArr;
    }
}
