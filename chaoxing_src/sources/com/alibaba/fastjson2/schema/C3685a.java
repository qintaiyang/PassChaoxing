package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3685a extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema[] f6981o;

    public C3685a(JSONSchema[] jSONSchemaArr) {
        super(null, null);
        this.f6981o = jSONSchemaArr;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        int i9 = 0;
        while (true) {
            JSONSchema[] jSONSchemaArr = this.f6981o;
            if (i9 >= jSONSchemaArr.length) {
                return JSONSchema.f6968e;
            }
            C6065o c6065oMo7729I = jSONSchemaArr[i9].mo7729I(obj);
            if (!c6065oMo7729I.m20397b()) {
                return c6065oMo7729I;
            }
            i9++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6982a;

        static {
            int[] iArr = new int[JSONSchema.Type.values().length];
            f6982a = iArr;
            try {
                iArr[JSONSchema.Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6982a[JSONSchema.Type.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6982a[JSONSchema.Type.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6982a[JSONSchema.Type.Boolean.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6982a[JSONSchema.Type.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6982a[JSONSchema.Type.Object.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.AllOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3685a(JSONObject jSONObject, JSONSchema jSONSchema) {
        JSONSchema jSONSchemaM7719w;
        super(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("allOf");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            this.f6981o = new JSONSchema[jSONArray.size()];
            int i9 = 0;
            JSONSchema.Type type = null;
            while (i9 < this.f6981o.length) {
                Object obj = jSONArray.get(i9);
                if (obj instanceof Boolean) {
                    jSONSchemaM7719w = ((Boolean) obj).booleanValue() ? C3686b.f6983o : C3686b.f6984p;
                } else {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.containsKey("type") || type == null) {
                        jSONSchemaM7719w = null;
                        if (jSONSchemaM7719w != null) {
                            jSONSchemaM7719w = JSONSchema.m7719w(jSONObject2, jSONSchema);
                        }
                    } else {
                        switch (a.f6982a[type.ordinal()]) {
                            case 1:
                                jSONSchemaM7719w = new C3699o(jSONObject2);
                                break;
                            case 2:
                                jSONSchemaM7719w = new C3693i(jSONObject2);
                                break;
                            case 3:
                                jSONSchemaM7719w = new C3696l(jSONObject2);
                                break;
                            case 4:
                                jSONSchemaM7719w = new C3689e(jSONObject2);
                                break;
                            case 5:
                                jSONSchemaM7719w = new C3688d(jSONObject2, null);
                                break;
                            case 6:
                                jSONSchemaM7719w = new C3697m(jSONObject2);
                                break;
                        }
                        if (jSONSchemaM7719w != null) {
                        }
                    }
                }
                JSONSchema.Type typeMo7739m = jSONSchemaM7719w.mo7739m();
                this.f6981o[i9] = jSONSchemaM7719w;
                i9++;
                type = typeMo7739m;
            }
            return;
        }
        throw new JSONException("allOf not found");
    }
}
