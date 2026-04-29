package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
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
public class C3523l7 extends AbstractC3398aa {

    /* renamed from: d */
    public static final C3523l7 f6640d = new C3523l7(null);

    /* renamed from: c */
    public final String f6641c;

    public C3523l7(String str) {
        super(byte[].class);
        this.f6641c = str;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6769M0()) {
            return jSONReader.mo6829h2();
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        byte[] bArr = new byte[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            bArr[i9] = (byte) jSONReader.mo6885x2();
        }
        return bArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            byte[] bArrCopyOf = new byte[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - bArrCopyOf.length > 0) {
                    int length = bArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11);
                }
                bArrCopyOf[i9] = (byte) jSONReader.mo6885x2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(bArrCopyOf, i9);
        }
        if (jSONReader.mo6800Z0()) {
            if ((jSONReader.m6856p0(j9) & JSONReader.Feature.Base64StringAsByteArray.mask) != 0) {
                return Base64.getDecoder().decode(jSONReader.mo6819e3());
            }
            return jSONReader.mo6829h2();
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        byte bByteValue;
        byte[] bArr = new byte[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bByteValue = 0;
            } else if (obj instanceof Number) {
                bByteValue = ((Number) obj).byteValue();
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Byte.TYPE);
                if (functionM7396s != null) {
                    bByteValue = ((Byte) functionM7396s.apply(obj)).byteValue();
                } else {
                    throw new JSONException("can not cast to byte " + obj.getClass());
                }
            }
            bArr[i9] = bByteValue;
            i9++;
        }
        return bArr;
    }
}
