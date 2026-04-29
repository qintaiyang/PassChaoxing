package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3947c9 extends AbstractC3924aa {

    /* renamed from: c */
    public final Type f8032c;

    /* renamed from: d */
    public final Type f8033d;

    /* renamed from: e */
    public volatile InterfaceC4144u3 f8034e;

    /* renamed from: f */
    public volatile InterfaceC4144u3 f8035f;

    public C3947c9(Type type, Type type2) {
        super(Map.Entry.class);
        this.f8032c = type;
        this.f8033d = type2;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        JSONReader jSONReader2;
        Object objMo9758e;
        jSONReader.mo10119k1('{');
        Object objMo10083Z1 = jSONReader.mo10083Z1();
        jSONReader.mo10119k1(':');
        if (this.f8033d == null) {
            objMo9758e = jSONReader.mo10083Z1();
            jSONReader2 = jSONReader;
        } else {
            if (this.f8035f == null) {
                this.f8035f = jSONReader.m10028B0(this.f8033d);
            }
            jSONReader2 = jSONReader;
            objMo9758e = this.f8035f.mo9758e(jSONReader2, type, obj, j11);
        }
        jSONReader2.mo10119k1('}');
        jSONReader2.mo10119k1(',');
        return new AbstractMap.SimpleEntry(objMo10083Z1, objMo9758e);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        JSONReader jSONReader2;
        Type type2;
        Object obj2;
        long j12;
        Object objMo9758e;
        Object objMo9758e2;
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == 2) {
            if (this.f8032c == null) {
                objMo9758e = jSONReader.mo10083Z1();
                jSONReader2 = jSONReader;
                type2 = type;
                obj2 = obj;
                j12 = j11;
            } else {
                if (this.f8034e == null) {
                    this.f8034e = jSONReader.m10028B0(this.f8032c);
                }
                jSONReader2 = jSONReader;
                type2 = type;
                obj2 = obj;
                j12 = j11;
                objMo9758e = this.f8034e.mo9758e(jSONReader2, type2, obj2, j12);
            }
            if (this.f8033d == null) {
                objMo9758e2 = jSONReader2.mo10083Z1();
            } else {
                if (this.f8035f == null) {
                    this.f8035f = jSONReader2.m10028B0(this.f8033d);
                }
                objMo9758e2 = this.f8035f.mo9758e(jSONReader2, type2, obj2, j12);
            }
            return new AbstractMap.SimpleEntry(objMo9758e, objMo9758e2);
        }
        throw new JSONException(jSONReader.mo10047K0("entryCnt must be 2, but " + iMo10141p3));
    }
}
