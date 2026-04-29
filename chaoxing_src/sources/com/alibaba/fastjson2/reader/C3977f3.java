package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3977f3 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3977f3 f8091c = new C3977f3();

    /* renamed from: d */
    public static final long f8092d = C4279x.m11246a("[O");

    public C3977f3() {
        super(Object[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo9750I(long j11) {
        return super.mo9750I(j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objMo10083Z1;
        InterfaceC4144u3 interfaceC4144u3Mo10122l0;
        if (jSONReader.mo10037F0() == -110 && (interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(Object[].class, f8092d, j11)) != this) {
            return interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Object[] objArr = new Object[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            byte bMo10037F0 = jSONReader.mo10037F0();
            if (bMo10037F0 >= 73 && bMo10037F0 <= 125) {
                objMo10083Z1 = jSONReader.mo10101e3();
            } else if (bMo10037F0 == -110) {
                objMo10083Z1 = jSONReader.mo10122l0(Object.class, 0L, j11).mo9751K(jSONReader, null, null, j11);
            } else if (bMo10037F0 == -81) {
                jSONReader.mo10106g1();
                objMo10083Z1 = null;
            } else if (bMo10037F0 == -79) {
                jSONReader.mo10106g1();
                objMo10083Z1 = Boolean.TRUE;
            } else if (bMo10037F0 == -80) {
                jSONReader.mo10106g1();
                objMo10083Z1 = Boolean.FALSE;
            } else if (bMo10037F0 == -66) {
                objMo10083Z1 = Long.valueOf(jSONReader.mo10172z2());
            } else {
                objMo10083Z1 = jSONReader.mo10083Z1();
            }
            objArr[i11] = objMo10083Z1;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object[] mo9764p(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objMo10101e3;
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Object[] objArrCopyOf = new Object[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                }
                char cM10126m0 = jSONReader.m10126m0();
                if (cM10126m0 != '\"') {
                    if (cM10126m0 != '+') {
                        if (cM10126m0 != '[') {
                            if (cM10126m0 != 'f') {
                                if (cM10126m0 != 'n') {
                                    if (cM10126m0 != 't') {
                                        if (cM10126m0 != '{') {
                                            if (cM10126m0 != '-' && cM10126m0 != '.') {
                                                switch (cM10126m0) {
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
                                                        throw new JSONException(jSONReader.m10045J0());
                                                }
                                            }
                                            objMo10101e3 = jSONReader.mo10075W2();
                                        } else {
                                            objMo10101e3 = jSONReader.mo10084Z2();
                                        }
                                    }
                                } else {
                                    jSONReader.mo10069U2();
                                    objMo10101e3 = null;
                                }
                            } else {
                                objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                            }
                        } else {
                            objMo10101e3 = jSONReader.mo10087a2();
                        }
                    } else {
                        objMo10101e3 = jSONReader.mo10075W2();
                    }
                } else {
                    objMo10101e3 = jSONReader.mo10101e3();
                }
                objArrCopyOf[i11] = objMo10101e3;
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(objArrCopyOf, i11);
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
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo9759f() {
        return super.mo9759f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return super.mo9762k(j11);
    }
}
