package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.Objects;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3695k extends JSONSchema {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3695k.class == obj.getClass()) {
            C3695k c3695k = (C3695k) obj;
            if (Objects.equals(this.f6978a, c3695k.f6978a) && Objects.equals(this.f6979b, c3695k.f6979b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        return obj == null ? JSONSchema.f6968e : new C6065o(false, "expect type %s, but %s", JSONSchema.Type.Null, obj.getClass());
    }

    public int hashCode() {
        return Objects.hash(this.f6978a, this.f6979b);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Null;
    }

    public C3695k(JSONObject jSONObject) {
        super(jSONObject);
    }
}
