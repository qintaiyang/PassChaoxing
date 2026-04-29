package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3421c9 extends AbstractC3398aa {

    /* renamed from: c */
    public final Type f6305c;

    /* renamed from: d */
    public final Type f6306d;

    /* renamed from: e */
    public volatile InterfaceC3618u3 f6307e;

    /* renamed from: f */
    public volatile InterfaceC3618u3 f6308f;

    public C3421c9(Type type, Type type2) {
        super(Map.Entry.class);
        this.f6305c = type;
        this.f6306d = type2;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        JSONReader jSONReader2;
        Object objMo6470e;
        jSONReader.mo6837k1('{');
        Object objMo6801Z1 = jSONReader.mo6801Z1();
        jSONReader.mo6837k1(':');
        if (this.f6306d == null) {
            objMo6470e = jSONReader.mo6801Z1();
            jSONReader2 = jSONReader;
        } else {
            if (this.f6308f == null) {
                this.f6308f = jSONReader.m6746B0(this.f6306d);
            }
            jSONReader2 = jSONReader;
            objMo6470e = this.f6308f.mo6470e(jSONReader2, type, obj, j9);
        }
        jSONReader2.mo6837k1('}');
        jSONReader2.mo6837k1(',');
        return new AbstractMap.SimpleEntry(objMo6801Z1, objMo6470e);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        JSONReader jSONReader2;
        Type type2;
        Object obj2;
        long j10;
        Object objMo6470e;
        Object objMo6470e2;
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == 2) {
            if (this.f6305c == null) {
                objMo6470e = jSONReader.mo6801Z1();
                jSONReader2 = jSONReader;
                type2 = type;
                obj2 = obj;
                j10 = j9;
            } else {
                if (this.f6307e == null) {
                    this.f6307e = jSONReader.m6746B0(this.f6305c);
                }
                jSONReader2 = jSONReader;
                type2 = type;
                obj2 = obj;
                j10 = j9;
                objMo6470e = this.f6307e.mo6470e(jSONReader2, type2, obj2, j10);
            }
            if (this.f6306d == null) {
                objMo6470e2 = jSONReader2.mo6801Z1();
            } else {
                if (this.f6308f == null) {
                    this.f6308f = jSONReader2.m6746B0(this.f6306d);
                }
                objMo6470e2 = this.f6308f.mo6470e(jSONReader2, type2, obj2, j10);
            }
            return new AbstractMap.SimpleEntry(objMo6470e, objMo6470e2);
        }
        throw new JSONException(jSONReader.mo6765K0("entryCnt must be 2, but " + iMo6859p3));
    }
}
