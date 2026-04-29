package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3451f3 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3451f3 f6364c = new C3451f3();

    /* renamed from: d */
    public static final long f6365d = C3753x.m7964a("[O");

    public C3451f3() {
        super(Object[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo6462I(long j9) {
        return super.mo6462I(j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objMo6801Z1;
        InterfaceC3618u3 interfaceC3618u3Mo6840l0;
        if (jSONReader.mo6755F0() == -110 && (interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(Object[].class, f6365d, j9)) != this) {
            return interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        Object[] objArr = new Object[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            byte bMo6755F0 = jSONReader.mo6755F0();
            if (bMo6755F0 >= 73 && bMo6755F0 <= 125) {
                objMo6801Z1 = jSONReader.mo6819e3();
            } else if (bMo6755F0 == -110) {
                objMo6801Z1 = jSONReader.mo6840l0(Object.class, 0L, j9).mo6463K(jSONReader, null, null, j9);
            } else if (bMo6755F0 == -81) {
                jSONReader.mo6824g1();
                objMo6801Z1 = null;
            } else if (bMo6755F0 == -79) {
                jSONReader.mo6824g1();
                objMo6801Z1 = Boolean.TRUE;
            } else if (bMo6755F0 == -80) {
                jSONReader.mo6824g1();
                objMo6801Z1 = Boolean.FALSE;
            } else if (bMo6755F0 == -66) {
                objMo6801Z1 = Long.valueOf(jSONReader.mo6890z2());
            } else {
                objMo6801Z1 = jSONReader.mo6801Z1();
            }
            objArr[i9] = objMo6801Z1;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object[] mo6476p(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            objArr[i9] = it.next();
            i9++;
        }
        return objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objMo6819e3;
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            Object[] objArrCopyOf = new Object[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
                }
                char cM6844m0 = jSONReader.m6844m0();
                if (cM6844m0 != '\"') {
                    if (cM6844m0 != '+') {
                        if (cM6844m0 != '[') {
                            if (cM6844m0 != 'f') {
                                if (cM6844m0 != 'n') {
                                    if (cM6844m0 != 't') {
                                        if (cM6844m0 != '{') {
                                            if (cM6844m0 != '-' && cM6844m0 != '.') {
                                                switch (cM6844m0) {
                                                    case '0':
                                                    case '1':
                                                    case '2':
                                                    case '3':
                                                    case '4':
                                                    case '5':
                                                    case '6':
                                                    case '7':
                                                    case '8':
                                                    case '9':
                                                        break;
                                                    default:
                                                        throw new JSONException(jSONReader.m6763J0());
                                                }
                                            }
                                            objMo6819e3 = jSONReader.mo6793W2();
                                        } else {
                                            objMo6819e3 = jSONReader.mo6802Z2();
                                        }
                                    }
                                } else {
                                    jSONReader.mo6787U2();
                                    objMo6819e3 = null;
                                }
                            } else {
                                objMo6819e3 = Boolean.valueOf(jSONReader.mo6835j2());
                            }
                        } else {
                            objMo6819e3 = jSONReader.mo6805a2();
                        }
                    } else {
                        objMo6819e3 = jSONReader.mo6793W2();
                    }
                } else {
                    objMo6819e3 = jSONReader.mo6819e3();
                }
                objArrCopyOf[i9] = objMo6819e3;
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(objArrCopyOf, i9);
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
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo6471f() {
        return super.mo6471f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return super.mo6474k(j9);
    }
}
