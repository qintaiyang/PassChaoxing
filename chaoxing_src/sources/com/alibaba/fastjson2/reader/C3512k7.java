package com.alibaba.fastjson2.reader;

import anet.channel.util.HttpConstant;
import com.alibaba.fastjson2.C3359l;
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
public class C3512k7 extends AbstractC3398aa {

    /* renamed from: d */
    public static final C3512k7 f6620d = new C3512k7(null);

    /* renamed from: c */
    public final String f6621c;

    public C3512k7(String str) {
        super(Byte[].class);
        this.f6621c = str;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Byte bValueOf;
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        Byte[] bArr = new Byte[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            Integer numMo6882w2 = jSONReader.mo6882w2();
            if (numMo6882w2 == null) {
                bValueOf = null;
            } else {
                bValueOf = Byte.valueOf(numMo6882w2.byteValue());
            }
            bArr[i9] = bValueOf;
        }
        return bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.alibaba.fastjson2.JSONReader] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.fastjson2.JSONReader] */
    /* JADX WARN: Type inference failed for: r3v4, types: [byte[], java.lang.Object] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws IOException {
        Byte bValueOf;
        if (jSONReader.mo6875u2()) {
            return null;
        }
        int i9 = 0;
        if (jSONReader.mo6837k1('[')) {
            Byte[] bArr = new Byte[16];
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - bArr.length > 0) {
                    int length = bArr.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    bArr = (Byte[]) Arrays.copyOf(bArr, i11);
                }
                Integer numMo6882w2 = jSONReader.mo6882w2();
                if (numMo6882w2 == null) {
                    bValueOf = null;
                } else {
                    bValueOf = Byte.valueOf(numMo6882w2.byteValue());
                }
                bArr[i9] = bValueOf;
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(bArr, i9);
        }
        if (jSONReader.m6844m0() == 'x') {
            return jSONReader.mo6829h2();
        }
        if (jSONReader.mo6800Z0()) {
            String strMo6819e3 = jSONReader.mo6819e3();
            if (strMo6819e3.isEmpty()) {
                return null;
            }
            if ("base64".equals(this.f6621c)) {
                return Base64.getDecoder().decode(strMo6819e3);
            }
            if ("gzip,base64".equals(this.f6621c) || HttpConstant.GZIP.equals(this.f6621c)) {
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(strMo6819e3)));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte[] bArr2 = new byte[1024];
                        int i12 = gZIPInputStream.read(bArr2);
                        if (i12 == -1) {
                            jSONReader = byteArrayOutputStream.toByteArray();
                            return jSONReader;
                        }
                        if (i12 > 0) {
                            byteArrayOutputStream.write(bArr2, 0, i12);
                        }
                    }
                } catch (IOException e10) {
                    throw new JSONException(jSONReader.mo6765K0("unzip bytes error."), e10);
                }
            }
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        Byte bValueOf;
        Byte[] bArr = new Byte[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bValueOf = null;
            } else if (obj instanceof Number) {
                bValueOf = Byte.valueOf(((Number) obj).byteValue());
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Byte.class);
                if (functionM7396s != null) {
                    bValueOf = (Byte) functionM7396s.apply(obj);
                } else {
                    throw new JSONException("can not cast to Byte " + obj.getClass());
                }
            }
            bArr[i9] = bValueOf;
            i9++;
        }
        return bArr;
    }
}
