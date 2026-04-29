package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3481h9 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3481h9 f6417c = new C3481h9();

    public C3481h9() {
        super(Number[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        Number[] numberArr = new Number[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            numberArr[i9] = jSONReader.mo6793W2();
        }
        return numberArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            Number[] numberArr = new Number[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - numberArr.length > 0) {
                    int length = numberArr.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    numberArr = (Number[]) Arrays.copyOf(numberArr, i11);
                }
                numberArr[i9] = jSONReader.mo6793W2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(numberArr, i9);
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        Number[] numberArr = new Number[collection.size()];
        int i9 = 0;
        for (Object objApply : collection) {
            if (objApply != null && !(objApply instanceof Number)) {
                Function functionM7396s = C3359l.m7331q().m7396s(objApply.getClass(), Number.class);
                if (functionM7396s != null) {
                    objApply = functionM7396s.apply(objApply);
                } else {
                    throw new JSONException("can not cast to Number " + objApply.getClass());
                }
            }
            numberArr[i9] = (Number) objApply;
            i9++;
        }
        return numberArr;
    }
}
