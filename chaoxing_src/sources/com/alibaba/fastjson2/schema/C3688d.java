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
import p243j1.C6051a;
import p243j1.C6052b;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3688d extends JSONSchema {

    /* renamed from: A */
    public final boolean f6986A;

    /* renamed from: B */
    public final C3685a f6987B;

    /* renamed from: C */
    public final C3687c f6988C;

    /* renamed from: D */
    public final C3698n f6989D;

    /* renamed from: o */
    public final Map<String, JSONSchema> f6990o;

    /* renamed from: p */
    public final Map<String, JSONSchema> f6991p;

    /* renamed from: q */
    public final boolean f6992q;

    /* renamed from: r */
    public final int f6993r;

    /* renamed from: s */
    public final int f6994s;

    /* renamed from: t */
    public final JSONSchema f6995t;

    /* renamed from: u */
    public final JSONSchema[] f6996u;

    /* renamed from: v */
    public final boolean f6997v;

    /* renamed from: w */
    public final JSONSchema f6998w;

    /* renamed from: x */
    public final JSONSchema f6999x;

    /* renamed from: y */
    public final int f7000y;

    /* renamed from: z */
    public final int f7001z;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3688d.class == obj.getClass()) {
            C3688d c3688d = (C3688d) obj;
            if (Objects.equals(this.f6978a, c3688d.f6978a) && Objects.equals(this.f6979b, c3688d.f6979b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        JSONSchema jSONSchema;
        if (obj == null) {
            return this.f6992q ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        HashSet hashSet = null;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            int i9 = this.f6994s;
            if (i9 >= 0 && length < i9) {
                return new C6065o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i9), Integer.valueOf(length));
            }
            int i10 = this.f6993r;
            if (i10 >= 0 && i10 >= 0 && length > i10) {
                return new C6065o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i10), Integer.valueOf(length));
            }
            int i11 = 0;
            for (int i12 = 0; i12 < objArr.length; i12++) {
                Object objM20373a = objArr[i12];
                JSONSchema[] jSONSchemaArr = this.f6996u;
                if (i12 < jSONSchemaArr.length) {
                    C6065o c6065oMo7729I = jSONSchemaArr[i12].mo7729I(objM20373a);
                    if (!c6065oMo7729I.m20397b()) {
                        return c6065oMo7729I;
                    }
                } else {
                    JSONSchema jSONSchema2 = this.f6995t;
                    if (jSONSchema2 != null) {
                        C6065o c6065oMo7729I2 = jSONSchema2.mo7729I(objM20373a);
                        if (!c6065oMo7729I2.m20397b()) {
                            return c6065oMo7729I2;
                        }
                    }
                }
                JSONSchema jSONSchema3 = this.f6999x;
                if (jSONSchema3 != null && ((this.f7000y > 0 || this.f7001z > 0 || i11 == 0) && jSONSchema3.mo7729I(objM20373a) == JSONSchema.f6968e)) {
                    i11++;
                }
                if (this.f6986A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length);
                    }
                    if (objM20373a instanceof BigDecimal) {
                        objM20373a = C6051a.m20373a((BigDecimal) objM20373a);
                    }
                    if (!hashSet.add(objM20373a)) {
                        return JSONSchema.f6976m;
                    }
                }
            }
            if (this.f6999x != null && i11 == 0) {
                return JSONSchema.f6975l;
            }
            int i13 = this.f7000y;
            if (i13 >= 0 && i11 < i13) {
                return new C6065o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i13), Integer.valueOf(i11));
            }
            int i14 = this.f7001z;
            if (i14 >= 0 && i11 > i14) {
                return new C6065o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i14), Integer.valueOf(i11));
            }
            if (!this.f6997v) {
                JSONSchema[] jSONSchemaArr2 = this.f6996u;
                if (length > jSONSchemaArr2.length) {
                    return new C6065o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr2.length), Integer.valueOf(length));
                }
            }
            C3685a c3685a = this.f6987B;
            if (c3685a != null) {
                C6065o c6065oMo7729I3 = c3685a.mo7729I(obj);
                if (!c6065oMo7729I3.m20397b()) {
                    return c6065oMo7729I3;
                }
            }
            C3687c c3687c = this.f6988C;
            if (c3687c != null) {
                C6065o c6065oMo7729I4 = c3687c.mo7729I(obj);
                if (!c6065oMo7729I4.m20397b()) {
                    return c6065oMo7729I4;
                }
            }
            C3698n c3698n = this.f6989D;
            if (c3698n != null) {
                C6065o c6065oMo7729I5 = c3698n.mo7729I(obj);
                if (!c6065oMo7729I5.m20397b()) {
                    return c6065oMo7729I5;
                }
            }
            return JSONSchema.f6968e;
        }
        if (obj.getClass().isArray()) {
            int length2 = Array.getLength(obj);
            int i15 = this.f6994s;
            if (i15 >= 0 && length2 < i15) {
                return new C6065o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i15), Integer.valueOf(length2));
            }
            int i16 = this.f6993r;
            if (i16 >= 0 && i16 >= 0 && length2 > i16) {
                return new C6065o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i16), Integer.valueOf(length2));
            }
            int i17 = 0;
            for (int i18 = 0; i18 < length2; i18++) {
                Object objM20373a2 = Array.get(obj, i18);
                JSONSchema[] jSONSchemaArr3 = this.f6996u;
                if (i18 < jSONSchemaArr3.length) {
                    C6065o c6065oMo7729I6 = jSONSchemaArr3[i18].mo7729I(objM20373a2);
                    if (!c6065oMo7729I6.m20397b()) {
                        return c6065oMo7729I6;
                    }
                } else {
                    JSONSchema jSONSchema4 = this.f6995t;
                    if (jSONSchema4 != null) {
                        C6065o c6065oMo7729I7 = jSONSchema4.mo7729I(objM20373a2);
                        if (!c6065oMo7729I7.m20397b()) {
                            return c6065oMo7729I7;
                        }
                    }
                }
                JSONSchema jSONSchema5 = this.f6999x;
                if (jSONSchema5 != null && ((this.f7000y > 0 || this.f7001z > 0 || i17 == 0) && jSONSchema5.mo7729I(objM20373a2) == JSONSchema.f6968e)) {
                    i17++;
                }
                if (this.f6986A) {
                    if (hashSet == null) {
                        hashSet = new HashSet(length2);
                    }
                    if (objM20373a2 instanceof BigDecimal) {
                        objM20373a2 = C6051a.m20373a((BigDecimal) objM20373a2);
                    }
                    if (!hashSet.add(objM20373a2)) {
                        return JSONSchema.f6976m;
                    }
                }
            }
            if (this.f6999x != null && i17 == 0) {
                return JSONSchema.f6975l;
            }
            int i19 = this.f7000y;
            if (i19 >= 0 && i17 < i19) {
                return new C6065o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i19), Integer.valueOf(i17));
            }
            int i20 = this.f7001z;
            if (i20 >= 0 && i17 > i20) {
                return new C6065o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i20), Integer.valueOf(i17));
            }
            if (!this.f6997v) {
                JSONSchema[] jSONSchemaArr4 = this.f6996u;
                if (length2 > jSONSchemaArr4.length) {
                    return new C6065o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr4.length), Integer.valueOf(length2));
                }
            }
            C3685a c3685a2 = this.f6987B;
            if (c3685a2 != null) {
                C6065o c6065oMo7729I8 = c3685a2.mo7729I(obj);
                if (!c6065oMo7729I8.m20397b()) {
                    return c6065oMo7729I8;
                }
            }
            C3687c c3687c2 = this.f6988C;
            if (c3687c2 != null) {
                C6065o c6065oMo7729I9 = c3687c2.mo7729I(obj);
                if (!c6065oMo7729I9.m20397b()) {
                    return c6065oMo7729I9;
                }
            }
            C3698n c3698n2 = this.f6989D;
            if (c3698n2 != null) {
                C6065o c6065oMo7729I10 = c3698n2.mo7729I(obj);
                if (!c6065oMo7729I10.m20397b()) {
                    return c6065oMo7729I10;
                }
            }
            return JSONSchema.f6968e;
        }
        if (!(obj instanceof Collection)) {
            return this.f6992q ? JSONSchema.f6973j : JSONSchema.f6968e;
        }
        int size = ((Collection) obj).size();
        int i21 = this.f6994s;
        if (i21 >= 0 && size < i21) {
            return new C6065o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i21), Integer.valueOf(size));
        }
        int i22 = this.f6993r;
        if (i22 >= 0 && i22 >= 0 && size > i22) {
            return new C6065o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i22), Integer.valueOf(size));
        }
        if (!this.f6997v) {
            JSONSchema[] jSONSchemaArr5 = this.f6996u;
            if (size > jSONSchemaArr5.length) {
                return new C6065o(false, "additional items not match, max size %s, but %s", Integer.valueOf(jSONSchemaArr5.length), Integer.valueOf(size));
            }
        }
        Iterator it = ((Iterable) obj).iterator();
        int i23 = 0;
        int i24 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            JSONSchema[] jSONSchemaArr6 = this.f6996u;
            if (i23 < jSONSchemaArr6.length) {
                C6065o c6065oMo7729I11 = jSONSchemaArr6[i23].mo7729I(next);
                if (!c6065oMo7729I11.m20397b()) {
                    return c6065oMo7729I11;
                }
            } else {
                if (this.f6995t == null && (jSONSchema = this.f6998w) != null) {
                    C6065o c6065oMo7729I12 = jSONSchema.mo7729I(next);
                    if (!c6065oMo7729I12.m20397b()) {
                        return c6065oMo7729I12;
                    }
                }
                JSONSchema jSONSchema6 = this.f6995t;
                if (jSONSchema6 != null) {
                    C6065o c6065oMo7729I13 = jSONSchema6.mo7729I(next);
                    if (!c6065oMo7729I13.m20397b()) {
                        return c6065oMo7729I13;
                    }
                }
            }
            JSONSchema jSONSchema7 = this.f6999x;
            if (jSONSchema7 != null && ((this.f7000y > 0 || this.f7001z > 0 || i24 == 0) && jSONSchema7.mo7729I(next) == JSONSchema.f6968e)) {
                i24++;
            }
            if (this.f6986A) {
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                if (next instanceof BigDecimal) {
                    next = C6051a.m20373a((BigDecimal) next);
                }
                if (!hashSet.add(next)) {
                    return JSONSchema.f6976m;
                }
            }
            i23++;
        }
        if (this.f6999x != null) {
            int i25 = this.f7000y;
            if (i25 >= 0 && i24 < i25) {
                return new C6065o(false, "minContains not match, expect %s, but %s", Integer.valueOf(i25), Integer.valueOf(i24));
            }
            if (i24 == 0 && i25 != 0) {
                return JSONSchema.f6975l;
            }
            int i26 = this.f7001z;
            if (i26 >= 0 && i24 > i26) {
                return new C6065o(false, "maxContains not match, expect %s, but %s", Integer.valueOf(i26), Integer.valueOf(i24));
            }
        }
        C3685a c3685a3 = this.f6987B;
        if (c3685a3 != null) {
            C6065o c6065oMo7729I14 = c3685a3.mo7729I(obj);
            if (!c6065oMo7729I14.m20397b()) {
                return c6065oMo7729I14;
            }
        }
        C3687c c3687c3 = this.f6988C;
        if (c3687c3 != null) {
            C6065o c6065oMo7729I15 = c3687c3.mo7729I(obj);
            if (!c6065oMo7729I15.m20397b()) {
                return c6065oMo7729I15;
            }
        }
        C3698n c3698n3 = this.f6989D;
        if (c3698n3 != null) {
            C6065o c6065oMo7729I16 = c3698n3.mo7729I(obj);
            if (!c6065oMo7729I16.m20397b()) {
                return c6065oMo7729I16;
            }
        }
        return JSONSchema.f6968e;
    }

    public int hashCode() {
        return Objects.hash(this.f6978a, this.f6979b);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Array;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3688d(JSONObject jSONObject, JSONSchema jSONSchema) {
        boolean zBooleanValue;
        JSONSchema jSONSchema2;
        JSONSchema jSONSchema3;
        JSONSchema jSONSchemaM7719w;
        JSONSchema jSONSchema4;
        JSONSchema jSONSchema5;
        JSONSchema jSONSchema6;
        super(jSONObject);
        this.f6992q = "array".equals(jSONObject.get("type"));
        this.f6990o = new LinkedHashMap();
        this.f6991p = new LinkedHashMap();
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
                this.f6990o.put(key, JSONSchema.m7719w(jSONObject3, jSONSchema6));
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
                this.f6991p.put(key2, JSONSchema.m7719w(jSONObject5, jSONSchema5));
            }
        }
        this.f6994s = jSONObject.getIntValue("minItems", -1);
        this.f6993r = jSONObject.getIntValue("maxItems", -1);
        Object obj = jSONObject.get("items");
        Object obj2 = jSONObject.get("additionalItems");
        JSONArray jSONArray = jSONObject.getJSONArray("prefixItems");
        boolean z9 = true;
        if (obj == null) {
            this.f6995t = null;
        } else {
            if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                this.f6995t = null;
                if (!(obj2 instanceof JSONObject)) {
                    JSONObject jSONObject6 = (JSONObject) obj2;
                    if (jSONSchema == null) {
                        jSONSchema4 = this;
                    } else {
                        jSONSchema4 = jSONSchema;
                    }
                    this.f6998w = JSONSchema.m7719w(jSONObject6, jSONSchema4);
                    zBooleanValue = true;
                } else if (obj2 instanceof Boolean) {
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                    this.f6998w = null;
                } else {
                    this.f6998w = null;
                }
                jSONSchema2 = this.f6995t;
                if ((jSONSchema2 != null || (jSONSchema2 instanceof C3686b)) && (jSONArray != null || (obj instanceof Boolean))) {
                }
                this.f6997v = z9;
                if (jSONArray != null) {
                    this.f6996u = new JSONSchema[0];
                } else {
                    this.f6996u = new JSONSchema[jSONArray.size()];
                    for (int i9 = 0; i9 < jSONArray.size(); i9++) {
                        Object obj3 = jSONArray.get(i9);
                        if (obj3 instanceof Boolean) {
                            if (((Boolean) obj3).booleanValue()) {
                                jSONSchemaM7719w = C3686b.f6983o;
                            } else {
                                jSONSchemaM7719w = C3686b.f6984p;
                            }
                        } else {
                            JSONObject jSONObject7 = (JSONObject) obj3;
                            if (jSONSchema == null) {
                                jSONSchema3 = this;
                            } else {
                                jSONSchema3 = jSONSchema;
                            }
                            jSONSchemaM7719w = JSONSchema.m7719w(jSONObject7, jSONSchema3);
                        }
                        this.f6996u[i9] = jSONSchemaM7719w;
                    }
                }
                this.f6999x = (JSONSchema) jSONObject.getObject("contains", new C6052b());
                this.f7000y = jSONObject.getIntValue("minContains", -1);
                this.f7001z = jSONObject.getIntValue("maxContains", -1);
                this.f6986A = jSONObject.getBooleanValue("uniqueItems");
                this.f6987B = JSONSchema.m7715a(jSONObject, null);
                this.f6988C = JSONSchema.m7717c(jSONObject, null);
                this.f6989D = JSONSchema.m7713A(jSONObject, null);
            }
            if (obj instanceof JSONArray) {
                if (jSONArray == null) {
                    jSONArray = (JSONArray) obj;
                    this.f6995t = null;
                } else {
                    throw new JSONException("schema error, items : " + obj);
                }
            } else {
                this.f6995t = JSONSchema.m7719w((JSONObject) obj, jSONSchema);
            }
        }
        zBooleanValue = true;
        if (!(obj2 instanceof JSONObject)) {
        }
        jSONSchema2 = this.f6995t;
        z9 = jSONSchema2 != null ? zBooleanValue : zBooleanValue;
        this.f6997v = z9;
        if (jSONArray != null) {
        }
        this.f6999x = (JSONSchema) jSONObject.getObject("contains", new C6052b());
        this.f7000y = jSONObject.getIntValue("minContains", -1);
        this.f7001z = jSONObject.getIntValue("maxContains", -1);
        this.f6986A = jSONObject.getBooleanValue("uniqueItems");
        this.f6987B = JSONSchema.m7715a(jSONObject, null);
        this.f6988C = JSONSchema.m7717c(jSONObject, null);
        this.f6989D = JSONSchema.m7713A(jSONObject, null);
    }
}
