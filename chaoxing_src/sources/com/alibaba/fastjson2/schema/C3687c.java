package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3687c extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema[] f6985o;

    public C3687c(JSONSchema[] jSONSchemaArr) {
        super(null, null);
        this.f6985o = jSONSchemaArr;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        for (JSONSchema jSONSchema : this.f6985o) {
            C6065o c6065oMo7729I = jSONSchema.mo7729I(obj);
            C6065o c6065o = JSONSchema.f6968e;
            if (c6065oMo7729I == c6065o) {
                return c6065o;
            }
        }
        return JSONSchema.f6970g;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.AllOf;
    }

    public C3687c(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("anyOf");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            this.f6985o = new JSONSchema[jSONArray.size()];
            for (int i9 = 0; i9 < this.f6985o.length; i9++) {
                Object obj = jSONArray.get(i9);
                if (obj instanceof Boolean) {
                    this.f6985o[i9] = ((Boolean) obj).booleanValue() ? C3686b.f6983o : C3686b.f6984p;
                } else {
                    this.f6985o[i9] = JSONSchema.m7719w((JSONObject) obj, jSONSchema);
                }
            }
            return;
        }
        throw new JSONException("anyOf not found");
    }
}
