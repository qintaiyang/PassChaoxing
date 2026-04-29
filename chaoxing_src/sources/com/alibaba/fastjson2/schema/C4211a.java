package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4211a extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema[] f8708o;

    public C4211a(JSONSchema[] jSONSchemaArr) {
        super(null, null);
        this.f8708o = jSONSchemaArr;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        int i11 = 0;
        while (true) {
            JSONSchema[] jSONSchemaArr = this.f8708o;
            if (i11 >= jSONSchemaArr.length) {
                return JSONSchema.f8695e;
            }
            C35025o c35025oMo11011I = jSONSchemaArr[i11].mo11011I(obj);
            if (!c35025oMo11011I.m139048b()) {
                return c35025oMo11011I;
            }
            i11++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8709a;

        static {
            int[] iArr = new int[JSONSchema.Type.values().length];
            f8709a = iArr;
            try {
                iArr[JSONSchema.Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8709a[JSONSchema.Type.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8709a[JSONSchema.Type.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8709a[JSONSchema.Type.Boolean.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8709a[JSONSchema.Type.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8709a[JSONSchema.Type.Object.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.AllOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4211a(JSONObject jSONObject, JSONSchema jSONSchema) {
        JSONSchema jSONSchemaM11001w;
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("allOf");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            this.f8708o = new JSONSchema[jSONArray.size()];
            int i11 = 0;
            JSONSchema.Type type = null;
            while (i11 < this.f8708o.length) {
                Object obj = jSONArray.get(i11);
                if (obj instanceof Boolean) {
                    jSONSchemaM11001w = ((Boolean) obj).booleanValue() ? C4212b.f8710o : C4212b.f8711p;
                } else {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.containsKey("type") || type == null) {
                        jSONSchemaM11001w = null;
                        if (jSONSchemaM11001w != null) {
                            jSONSchemaM11001w = JSONSchema.m11001w(jSONObject2, jSONSchema);
                        }
                    } else {
                        switch (a.f8709a[type.ordinal()]) {
                            case 1:
                                jSONSchemaM11001w = new C4225o(jSONObject2);
                                break;
                            case 2:
                                jSONSchemaM11001w = new C4219i(jSONObject2);
                                break;
                            case 3:
                                jSONSchemaM11001w = new C4222l(jSONObject2);
                                break;
                            case 4:
                                jSONSchemaM11001w = new C4215e(jSONObject2);
                                break;
                            case 5:
                                jSONSchemaM11001w = new C4214d(jSONObject2, null);
                                break;
                            case 6:
                                jSONSchemaM11001w = new C4223m(jSONObject2);
                                break;
                        }
                        if (jSONSchemaM11001w != null) {
                        }
                    }
                }
                JSONSchema.Type typeMo11021m = jSONSchemaM11001w.mo11021m();
                this.f8708o[i11] = jSONSchemaM11001w;
                i11++;
                type = typeMo11021m;
            }
            return;
        }
        throw new JSONException("allOf not found");
    }
}
