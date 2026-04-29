package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3956d6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3956d6 f8063c = new C3956d6();

    /* renamed from: d */
    public static final long f8064d = C4279x.m11246a("[C");

    public C3956d6() {
        super(char[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) && jSONReader.mo10108g3() != f8064d) {
            throw new JSONException("not support autoType : " + jSONReader.mo10033D0());
        }
        if (jSONReader.mo10082Z0()) {
            return jSONReader.mo10101e3().toCharArray();
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        char[] cArr = new char[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            if (jSONReader.mo10060R0()) {
                cArr[i11] = (char) jSONReader.mo10167x2();
            } else {
                cArr[i11] = jSONReader.mo10101e3().charAt(0);
            }
        }
        return cArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        char cCharAt;
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.m10126m0() == '\"') {
            return jSONReader.mo10101e3().toCharArray();
        }
        if (jSONReader.mo10119k1('[')) {
            char[] cArrCopyOf = new char[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - cArrCopyOf.length > 0) {
                    int length = cArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf, i13);
                }
                if (jSONReader.mo10060R0()) {
                    cArrCopyOf[i11] = (char) jSONReader.mo10167x2();
                } else {
                    String strMo10101e3 = jSONReader.mo10101e3();
                    if (strMo10101e3 == null) {
                        cCharAt = 0;
                    } else {
                        cCharAt = strMo10101e3.charAt(0);
                    }
                    cArrCopyOf[i11] = cCharAt;
                }
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(cArrCopyOf, i11);
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }
}
