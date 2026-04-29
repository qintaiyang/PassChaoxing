package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4027j7 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4027j7 f8245c = new C4027j7();

    /* renamed from: d */
    public static final long f8246d = C4279x.m11246a("[J");

    public C4027j7() {
        super(long[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) && jSONReader.mo10108g3() != f8246d) {
            throw new JSONException(jSONReader.mo10047K0("not support " + jSONReader.mo10033D0()));
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        long[] jArr = new long[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            jArr[i11] = jSONReader.mo10172z2();
        }
        return jArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, j11);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            long[] jArrCopyOf = new long[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - jArrCopyOf.length > 0) {
                    int length = jArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i13);
                }
                jArrCopyOf[i11] = jSONReader.mo10172z2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(jArrCopyOf, i11);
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
        long jLongValue;
        long[] jArr = new long[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                jLongValue = 0;
            } else if (obj instanceof Number) {
                jLongValue = ((Number) obj).longValue();
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Long.TYPE);
                if (functionM10678s != null) {
                    jLongValue = ((Long) functionM10678s.apply(obj)).longValue();
                } else {
                    throw new JSONException("can not cast to long " + obj.getClass());
                }
            }
            jArr[i11] = jLongValue;
            i11++;
        }
        return jArr;
    }
}
