package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3698n extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema[] f7052o;

    public C3698n(JSONSchema[] jSONSchemaArr) {
        super(null, null);
        this.f7052o = jSONSchemaArr;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        int i9 = 0;
        for (JSONSchema jSONSchema : this.f7052o) {
            if (jSONSchema.mo7729I(obj).m20397b() && (i9 = i9 + 1) > 1) {
                return JSONSchema.f6971h;
            }
        }
        return i9 != 1 ? JSONSchema.f6971h : JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.AllOf;
    }

    public C3698n(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("oneOf");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            this.f7052o = new JSONSchema[jSONArray.size()];
            for (int i9 = 0; i9 < this.f7052o.length; i9++) {
                Object obj = jSONArray.get(i9);
                if (obj instanceof Boolean) {
                    this.f7052o[i9] = ((Boolean) obj).booleanValue() ? C3686b.f6983o : C3686b.f6984p;
                } else {
                    this.f7052o[i9] = JSONSchema.m7719w((JSONObject) obj, jSONSchema);
                }
            }
            return;
        }
        throw new JSONException("oneOf not found");
    }
}
