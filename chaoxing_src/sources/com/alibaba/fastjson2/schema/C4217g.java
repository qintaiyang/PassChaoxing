package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4217g extends JSONSchema {

    /* renamed from: o */
    public final String f8730o;

    public C4217g(String str) {
        super(null, null);
        this.f8730o = str;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        return obj == null ? JSONSchema.f8695e : !this.f8730o.equals(obj) ? new C35025o(false, "const not match, expect %s, but %s", this.f8730o, obj) : JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Const;
    }
}
