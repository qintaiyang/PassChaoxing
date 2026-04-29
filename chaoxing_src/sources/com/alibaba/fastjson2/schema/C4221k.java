package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.Objects;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4221k extends JSONSchema {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4221k.class == obj.getClass()) {
            C4221k c4221k = (C4221k) obj;
            if (Objects.equals(this.f8705a, c4221k.f8705a) && Objects.equals(this.f8706b, c4221k.f8706b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        return obj == null ? JSONSchema.f8695e : new C35025o(false, "expect type %s, but %s", JSONSchema.Type.Null, obj.getClass());
    }

    public int hashCode() {
        return Objects.hash(this.f8705a, this.f8706b);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Null;
    }

    public C4221k(JSONObject jSONObject) {
        super(jSONObject);
    }
}
