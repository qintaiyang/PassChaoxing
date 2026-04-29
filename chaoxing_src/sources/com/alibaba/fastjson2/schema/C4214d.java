package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import p670j1.C35011a;
import p670j1.C35012b;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4214d extends JSONSchema {

    /* renamed from: A */
    public final boolean f8713A;

    /* renamed from: B */
    public final C4211a f8714B;

    /* renamed from: C */
    public final C4213c f8715C;

    /* renamed from: D */
    public final C4224n f8716D;

    /* renamed from: o */
    public final Map<String, JSONSchema> f8717o;

    /* renamed from: p */
    public final Map<String, JSONSchema> f8718p;

    /* renamed from: q */
    public final boolean f8719q;

    /* renamed from: r */
    public final int f8720r;

    /* renamed from: s */
    public final int f8721s;

    /* renamed from: t */
    public final JSONSchema f8722t;

    /* renamed from: u */
    public final JSONSchema[] f8723u;

    /* renamed from: v */
    public final boolean f8724v;

    /* renamed from: w */
    public final JSONSchema f8725w;

    /* renamed from: x */
    public final JSONSchema f8726x;

    /* renamed from: y */
    public final int f8727y;

    /* renamed from: z */
    public final int f8728z;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4214d.class == obj.getClass()) {
            C4214d c4214d = (C4214d) obj;
            if (Objects.equals(this.f8705a, c4214d.f8705a) && Objects.equals(this.f8706b, c4214d.f8706b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        JSONSchema jSONSchema;
        if (obj == null) {
            return this.f8719q ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        HashSet hashSet = null;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            int i11 = this.f8721s;
            if (i11 >= 0 && length < i11) {
                return new C35025o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i11), Integer.valueOf(length));
            }
            int i12 = this.f8720r;
            if (i12 >= 0 && i12 >= 0 && length > i12) {
                return new C35025o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i12), Integer.valueOf(length));
            }
            int i13 = 0;
            for (int i14 = 0; i14 < objArr.length; i14++) {
                Object objM139024a = objArr[i14];
                JSONSchema[] jSONSchemaArr = this.f8723u;
                if (i14 < jSONSchemaArr.length) {
                    C35025o c35025oMo11011I = jSONSchemaArr[i14].mo11011I(objM139024a);
                    if (!c35025oMo11011I.m139048b()) {
                        return c35025oMo11011I;
                    }
                } else {
                    JSONSchema jSONSchema2 = this.f8722t;
                    if (jSONSchema2 != null) {
                        C35025o c35025oMo11011I2 = jSONSchema2.mo11011I(objM139024a);
                        if (!c35025oMo11011I2.m139048b()) {
                            return c35025oMo11011I2;
                        }
                    }
                }
                JSONSchema jSONSchema3 = this.f8726x;
                if (jSONSchema3 != null && ((this.f8727y > 0 || this.f8728z > 0 || i13 == 0) && jSONSchema3.mo11011I(objM139024a) == JSONSchema.f8695e)) {
                    i13++;
                }
                if (this.f8713A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length);
                    }
                    if (objM139024a instanceof BigDecimal) {
                        objM139024a = C35011a.m139024a((BigDecimal) objM139024a);
                    }
                    if (!hashSet.add(objM139024a)) {
                        return JSONSchema.f8703m;
                    }
                }
            }
            if (this.f8726x != null && i13 == 0) {
                return JSONSchema.f8702l;
            }
            int i15 = this.f8727y;
            if (i15 >= 0 && i13 < i15) {
                return new C35025o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i15), Integer.valueOf(i13));
            }
            int i16 = this.f8728z;
            if (i16 >= 0 && i13 > i16) {
                return new C35025o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i16), Integer.valueOf(i13));
            }
            if (!this.f8724v) {
                JSONSchema[] jSONSchemaArr2 = this.f8723u;
                if (length > jSONSchemaArr2.length) {
                    return new C35025o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr2.length), Integer.valueOf(length));
                }
            }
            C4211a c4211a = this.f8714B;
            if (c4211a != null) {
                C35025o c35025oMo11011I3 = c4211a.mo11011I(obj);
                if (!c35025oMo11011I3.m139048b()) {
                    return c35025oMo11011I3;
                }
            }
            C4213c c4213c = this.f8715C;
            if (c4213c != null) {
                C35025o c35025oMo11011I4 = c4213c.mo11011I(obj);
                if (!c35025oMo11011I4.m139048b()) {
                    return c35025oMo11011I4;
                }
            }
            C4224n c4224n = this.f8716D;
            if (c4224n != null) {
                C35025o c35025oMo11011I5 = c4224n.mo11011I(obj);
                if (!c35025oMo11011I5.m139048b()) {
                    return c35025oMo11011I5;
                }
            }
            return JSONSchema.f8695e;
        }
        if (obj.getClass().isArray()) {
            int length2 = Array.getLength(obj);
            int i17 = this.f8721s;
            if (i17 >= 0 && length2 < i17) {
                return new C35025o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i17), Integer.valueOf(length2));
            }
            int i18 = this.f8720r;
            if (i18 >= 0 && i18 >= 0 && length2 > i18) {
                return new C35025o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i18), Integer.valueOf(length2));
            }
            int i19 = 0;
            for (int i21 = 0; i21 < length2; i21++) {
                Object objM139024a2 = Array.get(obj, i21);
                JSONSchema[] jSONSchemaArr3 = this.f8723u;
                if (i21 < jSONSchemaArr3.length) {
                    C35025o c35025oMo11011I6 = jSONSchemaArr3[i21].mo11011I(objM139024a2);
                    if (!c35025oMo11011I6.m139048b()) {
                        return c35025oMo11011I6;
                    }
                } else {
                    JSONSchema jSONSchema4 = this.f8722t;
                    if (jSONSchema4 != null) {
                        C35025o c35025oMo11011I7 = jSONSchema4.mo11011I(objM139024a2);
                        if (!c35025oMo11011I7.m139048b()) {
                            return c35025oMo11011I7;
                        }
                    }
                }
                JSONSchema jSONSchema5 = this.f8726x;
                if (jSONSchema5 != null && ((this.f8727y > 0 || this.f8728z > 0 || i19 == 0) && jSONSchema5.mo11011I(objM139024a2) == JSONSchema.f8695e)) {
                    i19++;
                }
                if (this.f8713A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length2);
                    }
                    if (objM139024a2 instanceof BigDecimal) {
                        objM139024a2 = C35011a.m139024a((BigDecimal) objM139024a2);
                    }
                    if (!hashSet.add(objM139024a2)) {
                        return JSONSchema.f8703m;
                    }
                }
            }
            if (this.f8726x != null && i19 == 0) {
                return JSONSchema.f8702l;
            }
            int i22 = this.f8727y;
            if (i22 >= 0 && i19 < i22) {
                return new C35025o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i22), Integer.valueOf(i19));
            }
            int i23 = this.f8728z;
            if (i23 >= 0 && i19 > i23) {
                return new C35025o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i23), Integer.valueOf(i19));
            }
            if (!this.f8724v) {
                JSONSchema[] jSONSchemaArr4 = this.f8723u;
                if (length2 > jSONSchemaArr4.length) {
                    return new C35025o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr4.length), Integer.valueOf(length2));
                }
            }
            C4211a c4211a2 = this.f8714B;
            if (c4211a2 != null) {
                C35025o c35025oMo11011I8 = c4211a2.mo11011I(obj);
                if (!c35025oMo11011I8.m139048b()) {
                    return c35025oMo11011I8;
                }
            }
            C4213c c4213c2 = this.f8715C;
            if (c4213c2 != null) {
                C35025o c35025oMo11011I9 = c4213c2.mo11011I(obj);
                if (!c35025oMo11011I9.m139048b()) {
                    return c35025oMo11011I9;
                }
            }
            C4224n c4224n2 = this.f8716D;
            if (c4224n2 != null) {
                C35025o c35025oMo11011I10 = c4224n2.mo11011I(obj);
                if (!c35025oMo11011I10.m139048b()) {
                    return c35025oMo11011I10;
                }
            }
            return JSONSchema.f8695e;
        }
        if (!(obj instanceof Collection)) {
            return this.f8719q ? JSONSchema.f8700j : JSONSchema.f8695e;
        }
        int size = ((Collection) obj).size();
        int i24 = this.f8721s;
        if (i24 >= 0 && size < i24) {
            return new C35025o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i24), Integer.valueOf(size));
        }
        int i25 = this.f8720r;
        if (i25 >= 0 && i25 >= 0 && size > i25) {
            return new C35025o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i25), Integer.valueOf(size));
        }
        if (!this.f8724v) {
            JSONSchema[] jSONSchemaArr5 = this.f8723u;
            if (size > jSONSchemaArr5.length) {
                return new C35025o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr5.length), Integer.valueOf(size));
            }
        }
        Iterator it = ((Iterable) obj).iterator();
        int i26 = 0;
        int i27 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            JSONSchema[] jSONSchemaArr6 = this.f8723u;
            if (i26 < jSONSchemaArr6.length) {
                C35025o c35025oMo11011I11 = jSONSchemaArr6[i26].mo11011I(next);
                if (!c35025oMo11011I11.m139048b()) {
                    return c35025oMo11011I11;
                }
            } else {
                if (this.f8722t == null && (jSONSchema = this.f8725w) != null) {
                    C35025o c35025oMo11011I12 = jSONSchema.mo11011I(next);
                    if (!c35025oMo11011I12.m139048b()) {
                        return c35025oMo11011I12;
                    }
                }
                JSONSchema jSONSchema6 = this.f8722t;
                if (jSONSchema6 != null) {
                    C35025o c35025oMo11011I13 = jSONSchema6.mo11011I(next);
                    if (!c35025oMo11011I13.m139048b()) {
                        return c35025oMo11011I13;
                    }
                }
            }
            JSONSchema jSONSchema7 = this.f8726x;
            if (jSONSchema7 != null && ((this.f8727y > 0 || this.f8728z > 0 || i27 == 0) && jSONSchema7.mo11011I(next) == JSONSchema.f8695e)) {
                i27++;
            }
            if (this.f8713A) {
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                if (next instanceof BigDecimal) {
                    next = C35011a.m139024a((BigDecimal) next);
                }
                if (!hashSet.add(next)) {
                    return JSONSchema.f8703m;
                }
            }
            i26++;
        }
        if (this.f8726x != null) {
            int i28 = this.f8727y;
            if (i28 >= 0 && i27 < i28) {
                return new C35025o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i28), Integer.valueOf(i27));
            }
            if (i27 == 0 && i28 != 0) {
                return JSONSchema.f8702l;
            }
            int i29 = this.f8728z;
            if (i29 >= 0 && i27 > i29) {
                return new C35025o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i29), Integer.valueOf(i27));
            }
        }
        C4211a c4211a3 = this.f8714B;
        if (c4211a3 != null) {
            C35025o c35025oMo11011I14 = c4211a3.mo11011I(obj);
            if (!c35025oMo11011I14.m139048b()) {
                return c35025oMo11011I14;
            }
        }
        C4213c c4213c3 = this.f8715C;
        if (c4213c3 != null) {
            C35025o c35025oMo11011I15 = c4213c3.mo11011I(obj);
            if (!c35025oMo11011I15.m139048b()) {
                return c35025oMo11011I15;
            }
        }
        C4224n c4224n3 = this.f8716D;
        if (c4224n3 != null) {
            C35025o c35025oMo11011I16 = c4224n3.mo11011I(obj);
            if (!c35025oMo11011I16.m139048b()) {
                return c35025oMo11011I16;
            }
        }
        return JSONSchema.f8695e;
    }

    public int hashCode() {
        return Objects.hash(this.f8705a, this.f8706b);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Array;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4214d(JSONObject jSONObject, JSONSchema jSONSchema) {
        boolean zBooleanValue;
        JSONSchema jSONSchema2;
        JSONSchema jSONSchema3;
        JSONSchema jSONSchemaM11001w;
        JSONSchema jSONSchema4;
        JSONSchema jSONSchema5;
        JSONSchema jSONSchema6;
        super(jSONObject);
        this.f8719q = "array".equals(jSONObject.get("type"));
        this.f8717o = new LinkedHashMap();
        this.f8718p = new LinkedHashMap();
        JSONObject jSONObject2 = jSONObject.getJSONObject("definitions");
        if (jSONObject2 != null) {
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                String key = entry.getKey();
                JSONObject jSONObject3 = (JSONObject) entry.getValue();
                if (jSONSchema == null) {
                    jSONSchema6 = this;
                } else {
                    jSONSchema6 = jSONSchema;
                }
                this.f8717o.put(key, JSONSchema.m11001w(jSONObject3, jSONSchema6));
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("$defs");
        if (jSONObject4 != null) {
            for (Map.Entry<String, Object> entry2 : jSONObject4.entrySet()) {
                String key2 = entry2.getKey();
                JSONObject jSONObject5 = (JSONObject) entry2.getValue();
                if (jSONSchema == null) {
                    jSONSchema5 = this;
                } else {
                    jSONSchema5 = jSONSchema;
                }
                this.f8718p.put(key2, JSONSchema.m11001w(jSONObject5, jSONSchema5));
            }
        }
        this.f8721s = jSONObject.getIntValue("minItems", -1);
        this.f8720r = jSONObject.getIntValue("maxItems", -1);
        Object obj = jSONObject.get("items");
        Object obj2 = jSONObject.get("additionalItems");
        JSONArray jSONArray = jSONObject.getJSONArray("prefixItems");
        boolean z11 = true;
        if (obj == null) {
            this.f8722t = null;
        } else {
            if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                this.f8722t = null;
                if (!(obj2 instanceof JSONObject)) {
                    JSONObject jSONObject6 = (JSONObject) obj2;
                    if (jSONSchema == null) {
                        jSONSchema4 = this;
                    } else {
                        jSONSchema4 = jSONSchema;
                    }
                    this.f8725w = JSONSchema.m11001w(jSONObject6, jSONSchema4);
                    zBooleanValue = true;
                } else if (obj2 instanceof Boolean) {
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                    this.f8725w = null;
                } else {
                    this.f8725w = null;
                }
                jSONSchema2 = this.f8722t;
                if ((jSONSchema2 != null || (jSONSchema2 instanceof C4212b)) && (jSONArray != null || (obj instanceof Boolean))) {
                }
                this.f8724v = z11;
                if (jSONArray != null) {
                    this.f8723u = new JSONSchema[0];
                } else {
                    this.f8723u = new JSONSchema[jSONArray.size()];
                    for (int i11 = 0; i11 < jSONArray.size(); i11++) {
                        Object obj3 = jSONArray.get(i11);
                        if (obj3 instanceof Boolean) {
                            if (((Boolean) obj3).booleanValue()) {
                                jSONSchemaM11001w = C4212b.f8710o;
                            } else {
                                jSONSchemaM11001w = C4212b.f8711p;
                            }
                        } else {
                            JSONObject jSONObject7 = (JSONObject) obj3;
                            if (jSONSchema == null) {
                                jSONSchema3 = this;
                            } else {
                                jSONSchema3 = jSONSchema;
                            }
                            jSONSchemaM11001w = JSONSchema.m11001w(jSONObject7, jSONSchema3);
                        }
                        this.f8723u[i11] = jSONSchemaM11001w;
                    }
                }
                this.f8726x = (JSONSchema) jSONObject.getObject("contains", new C35012b());
                this.f8727y = jSONObject.getIntValue("minContains", -1);
                this.f8728z = jSONObject.getIntValue("maxContains", -1);
                this.f8713A = jSONObject.getBooleanValue("uniqueItems");
                this.f8714B = JSONSchema.m10997a(jSONObject, null);
                this.f8715C = JSONSchema.m10999c(jSONObject, null);
                this.f8716D = JSONSchema.m10995A(jSONObject, null);
            }
            if (obj instanceof JSONArray) {
                if (jSONArray == null) {
                    jSONArray = (JSONArray) obj;
                    this.f8722t = null;
                } else {
                    throw new JSONException("schema error, items : " + obj);
                }
            } else {
                this.f8722t = JSONSchema.m11001w((JSONObject) obj, jSONSchema);
            }
        }
        zBooleanValue = true;
        if (!(obj2 instanceof JSONObject)) {
        }
        jSONSchema2 = this.f8722t;
        z11 = jSONSchema2 != null ? zBooleanValue : zBooleanValue;
        this.f8724v = z11;
        if (jSONArray != null) {
        }
        this.f8726x = (JSONSchema) jSONObject.getObject("contains", new C35012b());
        this.f8727y = jSONObject.getIntValue("minContains", -1);
        this.f8728z = jSONObject.getIntValue("maxContains", -1);
        this.f8713A = jSONObject.getBooleanValue("uniqueItems");
        this.f8714B = JSONSchema.m10997a(jSONObject, null);
        this.f8715C = JSONSchema.m10999c(jSONObject, null);
        this.f8716D = JSONSchema.m10995A(jSONObject, null);
    }
}
