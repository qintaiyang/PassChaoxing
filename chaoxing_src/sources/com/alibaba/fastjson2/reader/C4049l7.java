package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4049l7 extends AbstractC3924aa {

    /* renamed from: d */
    public static final C4049l7 f8367d = new C4049l7(null);

    /* renamed from: c */
    public final String f8368c;

    public C4049l7(String str) {
        super(byte[].class);
        this.f8368c = str;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10051M0()) {
            return jSONReader.mo10111h2();
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        byte[] bArr = new byte[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            bArr[i11] = (byte) jSONReader.mo10167x2();
        }
        return bArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            byte[] bArrCopyOf = new byte[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - bArrCopyOf.length > 0) {
                    int length = bArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i13);
                }
                bArrCopyOf[i11] = (byte) jSONReader.mo10167x2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(bArrCopyOf, i11);
        }
        if (jSONReader.mo10082Z0()) {
            if ((jSONReader.m10138p0(j11) & JSONReader.Feature.Base64StringAsByteArray.mask) != 0) {
                return Base64.getDecoder().decode(jSONReader.mo10101e3());
            }
            return jSONReader.mo10111h2();
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        byte bByteValue;
        byte[] bArr = new byte[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bByteValue = 0;
            } else if (obj instanceof Number) {
                bByteValue = ((Number) obj).byteValue();
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Byte.TYPE);
                if (functionM10678s != null) {
                    bByteValue = ((Byte) functionM10678s.apply(obj)).byteValue();
                } else {
                    throw new JSONException("can not cast to byte " + obj.getClass());
                }
            }
            bArr[i11] = bByteValue;
            i11++;
        }
        return bArr;
    }
}
