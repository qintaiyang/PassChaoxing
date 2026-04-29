package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3691g extends JSONSchema {

    /* renamed from: o */
    public final String f7003o;

    public C3691g(String str) {
        super(null, null);
        this.f7003o = str;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        return obj == null ? JSONSchema.f6968e : !this.f7003o.equals(obj) ? new C6065o(false, "const not match, expect %s, but %s", this.f7003o, obj) : JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Const;
    }
}
