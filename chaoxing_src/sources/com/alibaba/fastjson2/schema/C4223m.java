package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4279x;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import me.C37737b;
import p1035w1.AbstractC40927e;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p670j1.C35012b;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4223m extends JSONSchema {

    /* renamed from: A */
    public final Map<String, String[]> f8755A;

    /* renamed from: B */
    public final Map<Long, long[]> f8756B;

    /* renamed from: C */
    public final Map<String, JSONSchema> f8757C;

    /* renamed from: D */
    public final Map<Long, JSONSchema> f8758D;

    /* renamed from: E */
    public final JSONSchema f8759E;

    /* renamed from: F */
    public final JSONSchema f8760F;

    /* renamed from: G */
    public final JSONSchema f8761G;

    /* renamed from: H */
    public final C4211a f8762H;

    /* renamed from: I */
    public final C4213c f8763I;

    /* renamed from: J */
    public final C4224n f8764J;

    /* renamed from: o */
    public final boolean f8765o;

    /* renamed from: p */
    public final Map<String, JSONSchema> f8766p;

    /* renamed from: q */
    public final Map<String, JSONSchema> f8767q;

    /* renamed from: r */
    public final Map<String, JSONSchema> f8768r;

    /* renamed from: s */
    public final Set<String> f8769s;

    /* renamed from: t */
    public final boolean f8770t;

    /* renamed from: u */
    public final JSONSchema f8771u;

    /* renamed from: v */
    public final long[] f8772v;

    /* renamed from: w */
    public final a[] f8773w;

    /* renamed from: x */
    public final JSONSchema f8774x;

    /* renamed from: y */
    public final int f8775y;

    /* renamed from: z */
    public final int f8776z;

    public C4223m(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4223m.class == obj.getClass()) {
            C4223m c4223m = (C4223m) obj;
            if (Objects.equals(this.f8768r, c4223m.f8768r) && Objects.equals(this.f8769s, c4223m.f8769s)) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.m$a */
    public static final class a {

        /* renamed from: a */
        public final Pattern f8777a;

        /* renamed from: b */
        public final JSONSchema f8778b;

        public a(Pattern pattern, JSONSchema jSONSchema) {
            this.f8777a = pattern;
            this.f8778b = jSONSchema;
        }
    }

    public C4223m(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        this.f8765o = "object".equalsIgnoreCase(jSONObject.getString("type"));
        this.f8768r = new LinkedHashMap();
        this.f8766p = new LinkedHashMap();
        this.f8767q = new LinkedHashMap();
        JSONObject jSONObject2 = jSONObject.getJSONObject("definitions");
        if (jSONObject2 != null) {
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                this.f8766p.put(entry.getKey(), JSONSchema.m11001w((JSONObject) entry.getValue(), jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("$defs");
        if (jSONObject3 != null) {
            for (Map.Entry<String, Object> entry2 : jSONObject3.entrySet()) {
                this.f8767q.put(entry2.getKey(), JSONSchema.m11001w((JSONObject) entry2.getValue(), jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject(C37737b.f139187u);
        if (jSONObject4 != null) {
            for (Map.Entry<String, Object> entry3 : jSONObject4.entrySet()) {
                String key = entry3.getKey();
                Object value = entry3.getValue();
                this.f8768r.put(key, value instanceof Boolean ? ((Boolean) value).booleanValue() ? C4212b.f8710o : C4212b.f8711p : JSONSchema.m11001w((JSONObject) value, jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("patternProperties");
        if (jSONObject5 != null) {
            this.f8773w = new a[jSONObject5.size()];
            int i11 = 0;
            for (Map.Entry<String, Object> entry4 : jSONObject5.entrySet()) {
                String key2 = entry4.getKey();
                Object value2 = entry4.getValue();
                this.f8773w[i11] = new a(Pattern.compile(key2), value2 instanceof Boolean ? ((Boolean) value2).booleanValue() ? C4212b.f8710o : C4212b.f8711p : JSONSchema.m11001w((JSONObject) value2, jSONSchema == null ? this : jSONSchema));
                i11++;
            }
        } else {
            this.f8773w = new a[0];
        }
        JSONArray jSONArray = jSONObject.getJSONArray("required");
        if (jSONArray == null) {
            this.f8769s = Collections.EMPTY_SET;
            this.f8772v = new long[0];
        } else {
            this.f8769s = new LinkedHashSet(jSONArray.size());
            for (int i12 = 0; i12 < jSONArray.size(); i12++) {
                this.f8769s.add(jSONArray.getString(i12));
            }
            this.f8772v = new long[this.f8769s.size()];
            Iterator<String> it = this.f8769s.iterator();
            int i13 = 0;
            while (it.hasNext()) {
                this.f8772v[i13] = C4279x.m11246a(it.next());
                i13++;
            }
        }
        Object obj = jSONObject.get("additionalProperties");
        if (obj instanceof Boolean) {
            this.f8771u = null;
            this.f8770t = ((Boolean) obj).booleanValue();
        } else if (obj instanceof JSONObject) {
            this.f8771u = JSONSchema.m11001w((JSONObject) obj, jSONSchema);
            this.f8770t = false;
        } else {
            this.f8771u = null;
            this.f8770t = true;
        }
        Object obj2 = jSONObject.get("propertyNames");
        if (obj2 == null) {
            this.f8774x = null;
        } else if (obj2 instanceof Boolean) {
            this.f8774x = ((Boolean) obj2).booleanValue() ? C4212b.f8710o : C4212b.f8711p;
        } else {
            this.f8774x = new C4225o((JSONObject) obj2);
        }
        this.f8775y = jSONObject.getIntValue("minProperties", -1);
        this.f8776z = jSONObject.getIntValue("maxProperties", -1);
        JSONObject jSONObject6 = jSONObject.getJSONObject("dependentRequired");
        if (jSONObject6 == null || jSONObject6.isEmpty()) {
            this.f8755A = null;
            this.f8756B = null;
        } else {
            this.f8755A = new LinkedHashMap(jSONObject6.size());
            this.f8756B = new LinkedHashMap(jSONObject6.size());
            for (String str : jSONObject6.keySet()) {
                String[] strArr = (String[]) jSONObject6.getObject(str, String[].class, new JSONReader.Feature[0]);
                long[] jArr = new long[strArr.length];
                for (int i14 = 0; i14 < strArr.length; i14++) {
                    jArr[i14] = C4279x.m11246a(strArr[i14]);
                }
                this.f8755A.put(str, strArr);
                this.f8756B.put(Long.valueOf(C4279x.m11246a(str)), jArr);
            }
        }
        JSONObject jSONObject7 = jSONObject.getJSONObject("dependentSchemas");
        if (jSONObject7 == null || jSONObject7.isEmpty()) {
            this.f8757C = null;
            this.f8758D = null;
        } else {
            this.f8757C = new LinkedHashMap(jSONObject7.size());
            this.f8758D = new LinkedHashMap(jSONObject7.size());
            for (String str2 : jSONObject7.keySet()) {
                JSONSchema jSONSchema2 = (JSONSchema) jSONObject7.getObject(str2, new C35012b());
                this.f8757C.put(str2, jSONSchema2);
                this.f8758D.put(Long.valueOf(C4279x.m11246a(str2)), jSONSchema2);
            }
        }
        this.f8759E = (JSONSchema) jSONObject.getObject("if", new C35012b());
        this.f8761G = (JSONSchema) jSONObject.getObject("else", new C35012b());
        this.f8760F = (JSONSchema) jSONObject.getObject("then", new C35012b());
        this.f8762H = JSONSchema.m10997a(jSONObject, null);
        this.f8763I = JSONSchema.m10999c(jSONObject, null);
        this.f8764J = JSONSchema.m10995A(jSONObject, null);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        Object objMo165991a;
        if (obj == null) {
            return this.f8765o ? JSONSchema.f8696f : JSONSchema.f8695e;
        }
        if (obj instanceof Map) {
            return m11034M((Map) obj);
        }
        Class<?> cls = obj.getClass();
        InterfaceC41010o2 interfaceC41010o2M166026g = C3885l.m10615s().m166026g(cls);
        if (!(interfaceC41010o2M166026g instanceof C41018p2)) {
            return this.f8765o ? new C35025o(false, "expect type %s, but %s", JSONSchema.Type.Object, cls) : JSONSchema.f8695e;
        }
        int i11 = 0;
        while (true) {
            long[] jArr = this.f8772v;
            String str = null;
            if (i11 >= jArr.length) {
                for (Map.Entry<String, JSONSchema> entry : this.f8768r.entrySet()) {
                    long jM11246a = C4279x.m11246a(entry.getKey());
                    JSONSchema value = entry.getValue();
                    AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2M166026g.mo9784N(jM11246a);
                    if (abstractC40927eMo9784N != null && (objMo165991a = abstractC40927eMo9784N.mo165991a(obj)) != null) {
                        C35025o c35025oMo11011I = value.mo11011I(objMo165991a);
                        if (!c35025oMo11011I.m139048b()) {
                            return c35025oMo11011I;
                        }
                    }
                }
                if (this.f8775y >= 0 || this.f8776z >= 0) {
                    Iterator<AbstractC40927e> it = interfaceC41010o2M166026g.mo9782J().iterator();
                    int i12 = 0;
                    while (it.hasNext()) {
                        if (it.next().mo165991a(obj) != null) {
                            i12++;
                        }
                    }
                    int i13 = this.f8775y;
                    if (i13 >= 0 && i12 < i13) {
                        return new C35025o(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i13), Integer.valueOf(i12));
                    }
                    int i14 = this.f8776z;
                    if (i14 >= 0 && i12 > i14) {
                        return new C35025o(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i14), Integer.valueOf(i12));
                    }
                }
                Map<Long, long[]> map = this.f8756B;
                if (map != null) {
                    int i15 = 0;
                    for (Map.Entry<Long, long[]> entry2 : map.entrySet()) {
                        Long key = entry2.getKey();
                        long[] value2 = entry2.getValue();
                        if (interfaceC41010o2M166026g.mo9784N(key.longValue()).mo165991a(obj) != null) {
                            for (int i16 = 0; i16 < value2.length; i16++) {
                                AbstractC40927e abstractC40927eMo9784N2 = interfaceC41010o2M166026g.mo9784N(value2[i16]);
                                if (abstractC40927eMo9784N2 == null || abstractC40927eMo9784N2.mo165991a(obj) == null) {
                                    String str2 = null;
                                    int i17 = 0;
                                    for (Map.Entry<String, String[]> entry3 : this.f8755A.entrySet()) {
                                        if (i15 == i17) {
                                            String key2 = entry3.getKey();
                                            str2 = entry3.getValue()[i16];
                                            str = key2;
                                        }
                                        i17++;
                                    }
                                    return new C35025o(false, "property %s, dependentRequired property %s", str, str2);
                                }
                            }
                        }
                        i15++;
                    }
                }
                Map<Long, JSONSchema> map2 = this.f8758D;
                if (map2 != null) {
                    for (Map.Entry<Long, JSONSchema> entry4 : map2.entrySet()) {
                        AbstractC40927e abstractC40927eMo9784N3 = interfaceC41010o2M166026g.mo9784N(entry4.getKey().longValue());
                        if (abstractC40927eMo9784N3 != null && abstractC40927eMo9784N3.mo165991a(obj) != null) {
                            C35025o c35025oMo11011I2 = entry4.getValue().mo11011I(obj);
                            if (!c35025oMo11011I2.m139048b()) {
                                return c35025oMo11011I2;
                            }
                        }
                    }
                }
                JSONSchema jSONSchema = this.f8759E;
                if (jSONSchema != null) {
                    if (jSONSchema.mo11011I(obj).m139048b()) {
                        JSONSchema jSONSchema2 = this.f8760F;
                        if (jSONSchema2 != null) {
                            C35025o c35025oMo11011I3 = jSONSchema2.mo11011I(obj);
                            if (!c35025oMo11011I3.m139048b()) {
                                return c35025oMo11011I3;
                            }
                        }
                    } else {
                        JSONSchema jSONSchema3 = this.f8761G;
                        if (jSONSchema3 != null) {
                            C35025o c35025oMo11011I4 = jSONSchema3.mo11011I(obj);
                            if (!c35025oMo11011I4.m139048b()) {
                                return c35025oMo11011I4;
                            }
                        }
                    }
                }
                C4211a c4211a = this.f8762H;
                if (c4211a != null) {
                    C35025o c35025oMo11011I5 = c4211a.mo11011I(obj);
                    if (!c35025oMo11011I5.m139048b()) {
                        return c35025oMo11011I5;
                    }
                }
                C4213c c4213c = this.f8763I;
                if (c4213c != null) {
                    C35025o c35025oMo11011I6 = c4213c.mo11011I(obj);
                    if (!c35025oMo11011I6.m139048b()) {
                        return c35025oMo11011I6;
                    }
                }
                C4224n c4224n = this.f8764J;
                if (c4224n != null) {
                    C35025o c35025oMo11011I7 = c4224n.mo11011I(obj);
                    if (!c35025oMo11011I7.m139048b()) {
                        return c35025oMo11011I7;
                    }
                }
                return JSONSchema.f8695e;
            }
            AbstractC40927e abstractC40927eMo9784N4 = interfaceC41010o2M166026g.mo9784N(jArr[i11]);
            if ((abstractC40927eMo9784N4 != null ? abstractC40927eMo9784N4.mo165991a(obj) : null) == null) {
                int i18 = 0;
                for (String str3 : this.f8769s) {
                    i18++;
                    if (i18 == i11) {
                        str = str3;
                    }
                }
                return new C35025o(false, "required property %s", str);
            }
            i11++;
        }
    }

    /* renamed from: J */
    public Map<String, JSONSchema> m11031J() {
        return this.f8768r;
    }

    /* renamed from: K */
    public JSONSchema m11032K(String str) {
        return this.f8768r.get(str);
    }

    /* renamed from: L */
    public Set<String> m11033L() {
        return this.f8769s;
    }

    /* renamed from: M */
    public C35025o m11034M(Map map) {
        int i11;
        for (String str : this.f8769s) {
            if (!map.containsKey(str)) {
                return new C35025o(false, "required %s", str);
            }
        }
        for (Map.Entry<String, JSONSchema> entry : this.f8768r.entrySet()) {
            String key = entry.getKey();
            JSONSchema value = entry.getValue();
            Object obj = map.get(key);
            if (obj != null || map.containsKey(key)) {
                C35025o c35025oMo11011I = value.mo11011I(obj);
                if (!c35025oMo11011I.m139048b()) {
                    return new C35025o(c35025oMo11011I, "property %s invalid", key);
                }
            }
        }
        for (a aVar : this.f8773w) {
            for (Map.Entry entry2 : map.entrySet()) {
                Object key2 = entry2.getKey();
                if ((key2 instanceof String) && aVar.f8777a.matcher((String) key2).find()) {
                    C35025o c35025oMo11011I2 = aVar.f8778b.mo11011I(entry2.getValue());
                    if (!c35025oMo11011I2.m139048b()) {
                        return c35025oMo11011I2;
                    }
                }
            }
        }
        if (!this.f8770t) {
            for (Map.Entry entry3 : map.entrySet()) {
                Object key3 = entry3.getKey();
                if (!this.f8768r.containsKey(key3)) {
                    a[] aVarArr = this.f8773w;
                    int length = aVarArr.length;
                    while (true) {
                        if (i11 >= length) {
                            JSONSchema jSONSchema = this.f8771u;
                            if (jSONSchema == null) {
                                return new C35025o(false, "add additionalProperties %s", key3);
                            }
                            C35025o c35025oMo11011I3 = jSONSchema.mo11011I(entry3.getValue());
                            if (!c35025oMo11011I3.m139048b()) {
                                return c35025oMo11011I3;
                            }
                        } else {
                            i11 = ((key3 instanceof String) && aVarArr[i11].f8777a.matcher((String) key3).find()) ? 0 : i11 + 1;
                        }
                    }
                }
            }
        }
        if (this.f8774x != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (!this.f8774x.mo11011I(it.next()).m139048b()) {
                    return JSONSchema.f8701k;
                }
            }
        }
        if (this.f8775y >= 0) {
            int size = map.size();
            int i12 = this.f8775y;
            if (size < i12) {
                return new C35025o(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i12), Integer.valueOf(map.size()));
            }
        }
        if (this.f8776z >= 0) {
            int size2 = map.size();
            int i13 = this.f8776z;
            if (size2 > i13) {
                return new C35025o(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i13), Integer.valueOf(map.size()));
            }
        }
        Map<String, String[]> map2 = this.f8755A;
        if (map2 != null) {
            for (Map.Entry<String, String[]> entry4 : map2.entrySet()) {
                String key4 = entry4.getKey();
                if (map.get(key4) != null) {
                    for (String str2 : entry4.getValue()) {
                        if (!map.containsKey(str2)) {
                            return new C35025o(false, "property %s, dependentRequired property %s", key4, str2);
                        }
                    }
                }
            }
        }
        Map<String, JSONSchema> map3 = this.f8757C;
        if (map3 != null) {
            for (Map.Entry<String, JSONSchema> entry5 : map3.entrySet()) {
                if (map.get(entry5.getKey()) != null) {
                    C35025o c35025oMo11011I4 = entry5.getValue().mo11011I(map);
                    if (!c35025oMo11011I4.m139048b()) {
                        return c35025oMo11011I4;
                    }
                }
            }
        }
        JSONSchema jSONSchema2 = this.f8759E;
        if (jSONSchema2 != null) {
            if (jSONSchema2.mo11011I(map) == JSONSchema.f8695e) {
                JSONSchema jSONSchema3 = this.f8760F;
                if (jSONSchema3 != null) {
                    C35025o c35025oMo11011I5 = jSONSchema3.mo11011I(map);
                    if (!c35025oMo11011I5.m139048b()) {
                        return c35025oMo11011I5;
                    }
                }
            } else {
                JSONSchema jSONSchema4 = this.f8761G;
                if (jSONSchema4 != null) {
                    C35025o c35025oMo11011I6 = jSONSchema4.mo11011I(map);
                    if (!c35025oMo11011I6.m139048b()) {
                        return c35025oMo11011I6;
                    }
                }
            }
        }
        C4211a c4211a = this.f8762H;
        if (c4211a != null) {
            C35025o c35025oMo11011I7 = c4211a.mo11011I(map);
            if (!c35025oMo11011I7.m139048b()) {
                return c35025oMo11011I7;
            }
        }
        C4213c c4213c = this.f8763I;
        if (c4213c != null) {
            C35025o c35025oMo11011I8 = c4213c.mo11011I(map);
            if (!c35025oMo11011I8.m139048b()) {
                return c35025oMo11011I8;
            }
        }
        C4224n c4224n = this.f8764J;
        if (c4224n != null) {
            C35025o c35025oMo11011I9 = c4224n.mo11011I(map);
            if (!c35025oMo11011I9.m139048b()) {
                return c35025oMo11011I9;
            }
        }
        return JSONSchema.f8695e;
    }

    public int hashCode() {
        return Objects.hash(this.f8768r, this.f8769s);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Object;
    }
}
