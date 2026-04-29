package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4129t<T> extends AbstractC4118s<T> {

    /* renamed from: v */
    public final boolean f8581v;

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: C */
    public boolean mo10883C() {
        return true;
    }

    public C4129t(String str, Type type, Class cls, int i11, String str2, JSONSchema jSONSchema, Field field) {
        super(str, type, cls, i11, 0L, str2, jSONSchema, null, field);
        this.f8581v = Modifier.isFinal(field.getModifiers());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        try {
            if (this.f8581v) {
                ((AtomicReference) this.f8276h.get(t11)).set(obj);
            } else {
                this.f8276h.set(t11, new AtomicReference(obj));
            }
        } catch (Exception e11) {
            throw new JSONException("set " + this.f8270b + " error", e11);
        }
    }
}
