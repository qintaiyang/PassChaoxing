package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3917a3<T, V> extends C4165w2<T> {
    public C3917a3(String str, Type type, Class<V> cls, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, BiConsumer<T, V> biConsumer, InterfaceC4144u3 interfaceC4144u3) {
        super(str, type, cls, i11, j11, str2, locale, obj, jSONSchema, method, null, biConsumer);
        this.f8657u = interfaceC4144u3;
    }

    @Override // com.alibaba.fastjson2.reader.C4165w2, com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) {
        Type type = this.f8272d;
        if (type == Float.class) {
            obj = C4271s0.m11208x(obj);
        } else if (type == Double.class) {
            obj = C4271s0.m11206v(obj);
        }
        if (obj == null && this.f8271c == StackTraceElement[].class) {
            return;
        }
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(obj);
        }
        this.f8658v.accept(t11, obj);
    }
}
