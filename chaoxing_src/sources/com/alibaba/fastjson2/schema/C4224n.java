package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4224n extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema[] f8779o;

    public C4224n(JSONSchema[] jSONSchemaArr) {
        super(null, null);
        this.f8779o = jSONSchemaArr;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        int i11 = 0;
        for (JSONSchema jSONSchema : this.f8779o) {
            if (jSONSchema.mo11011I(obj).m139048b() && (i11 = i11 + 1) > 1) {
                return JSONSchema.f8698h;
            }
        }
        return i11 != 1 ? JSONSchema.f8698h : JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.AllOf;
    }

    public C4224n(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("oneOf");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            this.f8779o = new JSONSchema[jSONArray.size()];
            for (int i11 = 0; i11 < this.f8779o.length; i11++) {
                Object obj = jSONArray.get(i11);
                if (obj instanceof Boolean) {
                    this.f8779o[i11] = ((Boolean) obj).booleanValue() ? C4212b.f8710o : C4212b.f8711p;
                } else {
                    this.f8779o[i11] = JSONSchema.m11001w((JSONObject) obj, jSONSchema);
                }
            }
            return;
        }
        throw new JSONException("oneOf not found");
    }
}
