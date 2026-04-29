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
public final class C3603t<T> extends AbstractC3592s<T> {

    /* renamed from: v */
    public final boolean f6854v;

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: C */
    public boolean mo7601C() {
        return true;
    }

    public C3603t(String str, Type type, Class cls, int i9, String str2, JSONSchema jSONSchema, Field field) {
        super(str, type, cls, i9, 0L, str2, jSONSchema, null, field);
        this.f6854v = Modifier.isFinal(field.getModifiers());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        try {
            if (this.f6854v) {
                ((AtomicReference) this.f6549h.get(t9)).set(obj);
            } else {
                this.f6549h.set(t9, new AtomicReference(obj));
            }
        } catch (Exception e10) {
            throw new JSONException("set " + this.f6543b + " error", e10);
        }
    }
}
