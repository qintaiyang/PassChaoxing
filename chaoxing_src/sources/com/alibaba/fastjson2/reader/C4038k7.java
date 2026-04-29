package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4038k7 extends AbstractC3924aa {

    /* renamed from: d */
    public static final C4038k7 f8347d = new C4038k7(null);

    /* renamed from: c */
    public final String f8348c;

    public C4038k7(String str) {
        super(Byte[].class);
        this.f8348c = str;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Byte bValueOf;
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Byte[] bArr = new Byte[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            Integer numMo10164w2 = jSONReader.mo10164w2();
            if (numMo10164w2 == null) {
                bValueOf = null;
            } else {
                bValueOf = Byte.valueOf(numMo10164w2.byteValue());
            }
            bArr[i11] = bValueOf;
        }
        return bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.alibaba.fastjson2.JSONReader] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.fastjson2.JSONReader] */
    /* JADX WARN: Type inference failed for: r3v4, types: [byte[], java.lang.Object] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws IOException {
        Byte bValueOf;
        if (jSONReader.mo10157u2()) {
            return null;
        }
        int i11 = 0;
        if (jSONReader.mo10119k1('[')) {
            Byte[] bArr = new Byte[16];
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - bArr.length > 0) {
                    int length = bArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    bArr = (Byte[]) Arrays.copyOf(bArr, i13);
                }
                Integer numMo10164w2 = jSONReader.mo10164w2();
                if (numMo10164w2 == null) {
                    bValueOf = null;
                } else {
                    bValueOf = Byte.valueOf(numMo10164w2.byteValue());
                }
                bArr[i11] = bValueOf;
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(bArr, i11);
        }
        if (jSONReader.m10126m0() == 'x') {
            return jSONReader.mo10111h2();
        }
        if (jSONReader.mo10082Z0()) {
            String strMo10101e3 = jSONReader.mo10101e3();
            if (strMo10101e3.isEmpty()) {
                return null;
            }
            if ("base64".equals(this.f8348c)) {
                return Base64.getDecoder().decode(strMo10101e3);
            }
            if ("gzip,base64".equals(this.f8348c) || "gzip".equals(this.f8348c)) {
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(strMo10101e3)));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte[] bArr2 = new byte[1024];
                        int i14 = gZIPInputStream.read(bArr2);
                        if (i14 == -1) {
                            jSONReader = byteArrayOutputStream.toByteArray();
                            return jSONReader;
                        }
                        if (i14 > 0) {
                            byteArrayOutputStream.write(bArr2, 0, i14);
                        }
                    }
                } catch (IOException e11) {
                    throw new JSONException(jSONReader.mo10047K0("unzip bytes error."), e11);
                }
            }
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        Byte bValueOf;
        Byte[] bArr = new Byte[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bValueOf = null;
            } else if (obj instanceof Number) {
                bValueOf = Byte.valueOf(((Number) obj).byteValue());
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Byte.class);
                if (functionM10678s != null) {
                    bValueOf = (Byte) functionM10678s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Byte " + obj.getClass());
                }
            }
            bArr[i11] = bValueOf;
            i11++;
        }
        return bArr;
    }
}
