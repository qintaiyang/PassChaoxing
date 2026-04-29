package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import p037b1.InterfaceC2838c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4020j0<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public final InterfaceC2838c<T> f8197u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4020j0(String str, int i11, String str2, Character ch2, JSONSchema jSONSchema, Method method, InterfaceC2838c<T> interfaceC2838c) {
        Class cls = Character.TYPE;
        super(str, cls, cls, i11, 0L, str2, null, ch2, jSONSchema, method, null);
        this.f8197u = interfaceC2838c;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: b */
    public void mo10862b(T t11, char c11) {
        this.f8197u.m3087a(t11, c11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        char cCharValue;
        if (obj instanceof String) {
            cCharValue = ((String) obj).charAt(0);
        } else {
            if (!(obj instanceof Character)) {
                throw new JSONException("cast to char error");
            }
            cCharValue = ((Character) obj).charValue();
        }
        mo10862b(t11, cCharValue);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) {
        char cMo10120k2 = jSONReader.mo10120k2();
        if (cMo10120k2 == 0 && jSONReader.wasNull()) {
            return;
        }
        this.f8197u.m3087a(t11, cMo10120k2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo10687H(JSONReader jSONReader) {
        return jSONReader.mo10101e3();
    }
}
