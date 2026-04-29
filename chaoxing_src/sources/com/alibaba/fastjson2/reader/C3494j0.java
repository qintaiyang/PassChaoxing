package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3494j0<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public final b1.c<T> f6470u;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3494j0(String str, int i9, String str2, Character ch, JSONSchema jSONSchema, Method method, b1.c<T> cVar) {
        Class cls = Character.TYPE;
        super(str, cls, cls, i9, 0L, str2, null, ch, jSONSchema, method, null);
        this.f6470u = cVar;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: b */
    public void mo7580b(T t9, char c10) {
        this.f6470u.a(t9, c10);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) {
        char cCharValue;
        if (obj instanceof String) {
            cCharValue = ((String) obj).charAt(0);
        } else {
            if (!(obj instanceof Character)) {
                throw new JSONException("cast to char error");
            }
            cCharValue = ((Character) obj).charValue();
        }
        mo7580b(t9, cCharValue);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) {
        char cMo6838k2 = jSONReader.mo6838k2();
        if (cMo6838k2 == 0 && jSONReader.wasNull()) {
            return;
        }
        this.f6470u.a(t9, cMo6838k2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public String mo7405H(JSONReader jSONReader) {
        return jSONReader.mo6819e3();
    }
}
