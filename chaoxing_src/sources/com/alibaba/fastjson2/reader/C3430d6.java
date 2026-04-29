package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3430d6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3430d6 f6336c = new C3430d6();

    /* renamed from: d */
    public static final long f6337d = C3753x.m7964a("[C");

    public C3430d6() {
        super(char[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != f6337d) {
            throw new JSONException("not support autoType : " + jSONReader.mo6751D0());
        }
        if (jSONReader.mo6800Z0()) {
            return jSONReader.mo6819e3().toCharArray();
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        char[] cArr = new char[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            if (jSONReader.mo6778R0()) {
                cArr[i9] = (char) jSONReader.mo6885x2();
            } else {
                cArr[i9] = jSONReader.mo6819e3().charAt(0);
            }
        }
        return cArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        char cCharAt;
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.m6844m0() == '\"') {
            return jSONReader.mo6819e3().toCharArray();
        }
        if (jSONReader.mo6837k1('[')) {
            char[] cArrCopyOf = new char[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - cArrCopyOf.length > 0) {
                    int length = cArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf, i11);
                }
                if (jSONReader.mo6778R0()) {
                    cArrCopyOf[i9] = (char) jSONReader.mo6885x2();
                } else {
                    String strMo6819e3 = jSONReader.mo6819e3();
                    if (strMo6819e3 == null) {
                        cCharAt = 0;
                    } else {
                        cCharAt = strMo6819e3.charAt(0);
                    }
                    cArrCopyOf[i9] = cCharAt;
                }
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(cArrCopyOf, i9);
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }
}
