package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3753x;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import p243j1.C6052b;
import p243j1.C6065o;
import p379w1.AbstractC7494e;
import p379w1.C7585p2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3697m extends JSONSchema {

    /* renamed from: A */
    public final Map<String, String[]> f7028A;

    /* renamed from: B */
    public final Map<Long, long[]> f7029B;

    /* renamed from: C */
    public final Map<String, JSONSchema> f7030C;

    /* renamed from: D */
    public final Map<Long, JSONSchema> f7031D;

    /* renamed from: E */
    public final JSONSchema f7032E;

    /* renamed from: F */
    public final JSONSchema f7033F;

    /* renamed from: G */
    public final JSONSchema f7034G;

    /* renamed from: H */
    public final C3685a f7035H;

    /* renamed from: I */
    public final C3687c f7036I;

    /* renamed from: J */
    public final C3698n f7037J;

    /* renamed from: o */
    public final boolean f7038o;

    /* renamed from: p */
    public final Map<String, JSONSchema> f7039p;

    /* renamed from: q */
    public final Map<String, JSONSchema> f7040q;

    /* renamed from: r */
    public final Map<String, JSONSchema> f7041r;

    /* renamed from: s */
    public final Set<String> f7042s;

    /* renamed from: t */
    public final boolean f7043t;

    /* renamed from: u */
    public final JSONSchema f7044u;

    /* renamed from: v */
    public final long[] f7045v;

    /* renamed from: w */
    public final a[] f7046w;

    /* renamed from: x */
    public final JSONSchema f7047x;

    /* renamed from: y */
    public final int f7048y;

    /* renamed from: z */
    public final int f7049z;

    public C3697m(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3697m.class == obj.getClass()) {
            C3697m c3697m = (C3697m) obj;
            if (Objects.equals(this.f7041r, c3697m.f7041r) && Objects.equals(this.f7042s, c3697m.f7042s)) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.m$a */
    public static final class a {

        /* renamed from: a */
        public final Pattern f7050a;

        /* renamed from: b */
        public final JSONSchema f7051b;

        public a(Pattern pattern, JSONSchema jSONSchema) {
            this.f7050a = pattern;
            this.f7051b = jSONSchema;
        }
    }

    public C3697m(JSONObject jSONObject, JSONSchema jSONSchema) {
        super(jSONObject);
        this.f7038o = "object".equalsIgnoreCase(jSONObject.getString("type"));
        this.f7041r = new LinkedHashMap();
        this.f7039p = new LinkedHashMap();
        this.f7040q = new LinkedHashMap();
        JSONObject jSONObject2 = jSONObject.getJSONObject("definitions");
        if (jSONObject2 != null) {
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                this.f7039p.put(entry.getKey(), JSONSchema.m7719w((JSONObject) entry.getValue(), jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("$defs");
        if (jSONObject3 != null) {
            for (Map.Entry<String, Object> entry2 : jSONObject3.entrySet()) {
                this.f7040q.put(entry2.getKey(), JSONSchema.m7719w((JSONObject) entry2.getValue(), jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("properties");
        if (jSONObject4 != null) {
            for (Map.Entry<String, Object> entry3 : jSONObject4.entrySet()) {
                String key = entry3.getKey();
                Object value = entry3.getValue();
                this.f7041r.put(key, value instanceof Boolean ? ((Boolean) value).booleanValue() ? C3686b.f6983o : C3686b.f6984p : JSONSchema.m7719w((JSONObject) value, jSONSchema == null ? this : jSONSchema));
            }
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("patternProperties");
        if (jSONObject5 != null) {
            this.f7046w = new a[jSONObject5.size()];
            int i9 = 0;
            for (Map.Entry<String, Object> entry4 : jSONObject5.entrySet()) {
                String key2 = entry4.getKey();
                Object value2 = entry4.getValue();
                this.f7046w[i9] = new a(Pattern.compile(key2), value2 instanceof Boolean ? ((Boolean) value2).booleanValue() ? C3686b.f6983o : C3686b.f6984p : JSONSchema.m7719w((JSONObject) value2, jSONSchema == null ? this : jSONSchema));
                i9++;
            }
        } else {
            this.f7046w = new a[0];
        }
        JSONArray jSONArray = jSONObject.getJSONArray("required");
        if (jSONArray == null) {
            this.f7042s = Collections.EMPTY_SET;
            this.f7045v = new long[0];
        } else {
            this.f7042s = new LinkedHashSet(jSONArray.size());
            for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                this.f7042s.add(jSONArray.getString(i10));
            }
            this.f7045v = new long[this.f7042s.size()];
            Iterator<String> it = this.f7042s.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                this.f7045v[i11] = C3753x.m7964a(it.next());
                i11++;
            }
        }
        Object obj = jSONObject.get("additionalProperties");
        if (obj instanceof Boolean) {
            this.f7044u = null;
            this.f7043t = ((Boolean) obj).booleanValue();
        } else if (obj instanceof JSONObject) {
            this.f7044u = JSONSchema.m7719w((JSONObject) obj, jSONSchema);
            this.f7043t = false;
        } else {
            this.f7044u = null;
            this.f7043t = true;
        }
        Object obj2 = jSONObject.get("propertyNames");
        if (obj2 == null) {
            this.f7047x = null;
        } else if (obj2 instanceof Boolean) {
            this.f7047x = ((Boolean) obj2).booleanValue() ? C3686b.f6983o : C3686b.f6984p;
        } else {
            this.f7047x = new C3699o((JSONObject) obj2);
        }
        this.f7048y = jSONObject.getIntValue("minProperties", -1);
        this.f7049z = jSONObject.getIntValue("maxProperties", -1);
        JSONObject jSONObject6 = jSONObject.getJSONObject("dependentRequired");
        if (jSONObject6 == null || jSONObject6.isEmpty()) {
            this.f7028A = null;
            this.f7029B = null;
        } else {
            this.f7028A = new LinkedHashMap(jSONObject6.size());
            this.f7029B = new LinkedHashMap(jSONObject6.size());
            for (String str : jSONObject6.keySet()) {
                String[] strArr = (String[]) jSONObject6.getObject(str, String[].class, new JSONReader.Feature[0]);
                long[] jArr = new long[strArr.length];
                for (int i12 = 0; i12 < strArr.length; i12++) {
                    jArr[i12] = C3753x.m7964a(strArr[i12]);
                }
                this.f7028A.put(str, strArr);
                this.f7029B.put(Long.valueOf(C3753x.m7964a(str)), jArr);
            }
        }
        JSONObject jSONObject7 = jSONObject.getJSONObject("dependentSchemas");
        if (jSONObject7 == null || jSONObject7.isEmpty()) {
            this.f7030C = null;
            this.f7031D = null;
        } else {
            this.f7030C = new LinkedHashMap(jSONObject7.size());
            this.f7031D = new LinkedHashMap(jSONObject7.size());
            for (String str2 : jSONObject7.keySet()) {
                JSONSchema jSONSchema2 = (JSONSchema) jSONObject7.getObject(str2, new C6052b());
                this.f7030C.put(str2, jSONSchema2);
                this.f7031D.put(Long.valueOf(C3753x.m7964a(str2)), jSONSchema2);
            }
        }
        this.f7032E = (JSONSchema) jSONObject.getObject("if", new C6052b());
        this.f7034G = (JSONSchema) jSONObject.getObject("else", new C6052b());
        this.f7033F = (JSONSchema) jSONObject.getObject("then", new C6052b());
        this.f7035H = JSONSchema.m7715a(jSONObject, null);
        this.f7036I = JSONSchema.m7717c(jSONObject, null);
        this.f7037J = JSONSchema.m7713A(jSONObject, null);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        Object objMo24935a;
        if (obj == null) {
            return this.f7038o ? JSONSchema.f6969f : JSONSchema.f6968e;
        }
        if (obj instanceof Map) {
            return m7752M((Map) obj);
        }
        Class<?> cls = obj.getClass();
        InterfaceC7577o2 interfaceC7577o2M24970g = C3359l.m7333s().m24970g(cls);
        if (!(interfaceC7577o2M24970g instanceof C7585p2)) {
            return this.f7038o ? new C6065o(false, "expect type %s, but %s", JSONSchema.Type.Object, cls) : JSONSchema.f6968e;
        }
        int i9 = 0;
        while (true) {
            long[] jArr = this.f7045v;
            String str = null;
            if (i9 >= jArr.length) {
                for (Map.Entry<String, JSONSchema> entry : this.f7041r.entrySet()) {
                    long jM7964a = C3753x.m7964a(entry.getKey());
                    JSONSchema value = entry.getValue();
                    AbstractC7494e abstractC7494eMo6496N = interfaceC7577o2M24970g.mo6496N(jM7964a);
                    if (abstractC7494eMo6496N != null && (objMo24935a = abstractC7494eMo6496N.mo24935a(obj)) != null) {
                        C6065o c6065oMo7729I = value.mo7729I(objMo24935a);
                        if (!c6065oMo7729I.m20397b()) {
                            return c6065oMo7729I;
                        }
                    }
                }
                if (this.f7048y >= 0 || this.f7049z >= 0) {
                    Iterator<AbstractC7494e> it = interfaceC7577o2M24970g.mo6494J().iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        if (it.next().mo24935a(obj) != null) {
                            i10++;
                        }
                    }
                    int i11 = this.f7048y;
                    if (i11 >= 0 && i10 < i11) {
                        return new C6065o(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i11), Integer.valueOf(i10));
                    }
                    int i12 = this.f7049z;
                    if (i12 >= 0 && i10 > i12) {
                        return new C6065o(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i12), Integer.valueOf(i10));
                    }
                }
                Map<Long, long[]> map = this.f7029B;
                if (map != null) {
                    int i13 = 0;
                    for (Map.Entry<Long, long[]> entry2 : map.entrySet()) {
                        Long key = entry2.getKey();
                        long[] value2 = entry2.getValue();
                        if (interfaceC7577o2M24970g.mo6496N(key.longValue()).mo24935a(obj) != null) {
                            for (int i14 = 0; i14 < value2.length; i14++) {
                                AbstractC7494e abstractC7494eMo6496N2 = interfaceC7577o2M24970g.mo6496N(value2[i14]);
                                if (abstractC7494eMo6496N2 == null || abstractC7494eMo6496N2.mo24935a(obj) == null) {
                                    String str2 = null;
                                    int i15 = 0;
                                    for (Map.Entry<String, String[]> entry3 : this.f7028A.entrySet()) {
                                        if (i13 == i15) {
                                            String key2 = entry3.getKey();
                                            str2 = entry3.getValue()[i14];
                                            str = key2;
                                        }
                                        i15++;
                                    }
                                    return new C6065o(false, "property %s, dependentRequired property %s", str, str2);
                                }
                            }
                        }
                        i13++;
                    }
                }
                Map<Long, JSONSchema> map2 = this.f7031D;
                if (map2 != null) {
                    for (Map.Entry<Long, JSONSchema> entry4 : map2.entrySet()) {
                        AbstractC7494e abstractC7494eMo6496N3 = interfaceC7577o2M24970g.mo6496N(entry4.getKey().longValue());
                        if (abstractC7494eMo6496N3 != null && abstractC7494eMo6496N3.mo24935a(obj) != null) {
                            C6065o c6065oMo7729I2 = entry4.getValue().mo7729I(obj);
                            if (!c6065oMo7729I2.m20397b()) {
                                return c6065oMo7729I2;
                            }
                        }
                    }
                }
                JSONSchema jSONSchema = this.f7032E;
                if (jSONSchema != null) {
                    if (jSONSchema.mo7729I(obj).m20397b()) {
                        JSONSchema jSONSchema2 = this.f7033F;
                        if (jSONSchema2 != null) {
                            C6065o c6065oMo7729I3 = jSONSchema2.mo7729I(obj);
                            if (!c6065oMo7729I3.m20397b()) {
                                return c6065oMo7729I3;
                            }
                        }
                    } else {
                        JSONSchema jSONSchema3 = this.f7034G;
                        if (jSONSchema3 != null) {
                            C6065o c6065oMo7729I4 = jSONSchema3.mo7729I(obj);
                            if (!c6065oMo7729I4.m20397b()) {
                                return c6065oMo7729I4;
                            }
                        }
                    }
                }
                C3685a c3685a = this.f7035H;
                if (c3685a != null) {
                    C6065o c6065oMo7729I5 = c3685a.mo7729I(obj);
                    if (!c6065oMo7729I5.m20397b()) {
                        return c6065oMo7729I5;
                    }
                }
                C3687c c3687c = this.f7036I;
                if (c3687c != null) {
                    C6065o c6065oMo7729I6 = c3687c.mo7729I(obj);
                    if (!c6065oMo7729I6.m20397b()) {
                        return c6065oMo7729I6;
                    }
                }
                C3698n c3698n = this.f7037J;
                if (c3698n != null) {
                    C6065o c6065oMo7729I7 = c3698n.mo7729I(obj);
                    if (!c6065oMo7729I7.m20397b()) {
                        return c6065oMo7729I7;
                    }
                }
                return JSONSchema.f6968e;
            }
            AbstractC7494e abstractC7494eMo6496N4 = interfaceC7577o2M24970g.mo6496N(jArr[i9]);
            if ((abstractC7494eMo6496N4 != null ? abstractC7494eMo6496N4.mo24935a(obj) : null) == null) {
                int i16 = 0;
                for (String str3 : this.f7042s) {
                    i16++;
                    if (i16 == i9) {
                        str = str3;
                    }
                }
                return new C6065o(false, "required property %s", str);
            }
            i9++;
        }
    }

    /* renamed from: J */
    public Map<String, JSONSchema> m7749J() {
        return this.f7041r;
    }

    /* renamed from: K */
    public JSONSchema m7750K(String str) {
        return this.f7041r.get(str);
    }

    /* renamed from: L */
    public Set<String> m7751L() {
        return this.f7042s;
    }

    /* renamed from: M */
    public C6065o m7752M(Map map) {
        int i9;
        for (String str : this.f7042s) {
            if (!map.containsKey(str)) {
                return new C6065o(false, "required %s", str);
            }
        }
        for (Map.Entry<String, JSONSchema> entry : this.f7041r.entrySet()) {
            String key = entry.getKey();
            JSONSchema value = entry.getValue();
            Object obj = map.get(key);
            if (obj != null || map.containsKey(key)) {
                C6065o c6065oMo7729I = value.mo7729I(obj);
                if (!c6065oMo7729I.m20397b()) {
                    return new C6065o(c6065oMo7729I, "property %s invalid", key);
                }
            }
        }
        for (a aVar : this.f7046w) {
            for (Map.Entry entry2 : map.entrySet()) {
                Object key2 = entry2.getKey();
                if ((key2 instanceof String) && aVar.f7050a.matcher((String) key2).find()) {
                    C6065o c6065oMo7729I2 = aVar.f7051b.mo7729I(entry2.getValue());
                    if (!c6065oMo7729I2.m20397b()) {
                        return c6065oMo7729I2;
                    }
                }
            }
        }
        if (!this.f7043t) {
            for (Map.Entry entry3 : map.entrySet()) {
                Object key3 = entry3.getKey();
                if (!this.f7041r.containsKey(key3)) {
                    a[] aVarArr = this.f7046w;
                    int length = aVarArr.length;
                    while (true) {
                        if (i9 >= length) {
                            JSONSchema jSONSchema = this.f7044u;
                            if (jSONSchema == null) {
                                return new C6065o(false, "add additionalProperties %s", key3);
                            }
                            C6065o c6065oMo7729I3 = jSONSchema.mo7729I(entry3.getValue());
                            if (!c6065oMo7729I3.m20397b()) {
                                return c6065oMo7729I3;
                            }
                        } else {
                            i9 = ((key3 instanceof String) && aVarArr[i9].f7050a.matcher((String) key3).find()) ? 0 : i9 + 1;
                        }
                    }
                }
            }
        }
        if (this.f7047x != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (!this.f7047x.mo7729I(it.next()).m20397b()) {
                    return JSONSchema.f6974k;
                }
            }
        }
        if (this.f7048y >= 0) {
            int size = map.size();
            int i10 = this.f7048y;
            if (size < i10) {
                return new C6065o(false, "minProperties not match, expect %s, but %s", Integer.valueOf(i10), Integer.valueOf(map.size()));
            }
        }
        if (this.f7049z >= 0) {
            int size2 = map.size();
            int i11 = this.f7049z;
            if (size2 > i11) {
                return new C6065o(false, "maxProperties not match, expect %s, but %s", Integer.valueOf(i11), Integer.valueOf(map.size()));
            }
        }
        Map<String, String[]> map2 = this.f7028A;
        if (map2 != null) {
            for (Map.Entry<String, String[]> entry4 : map2.entrySet()) {
                String key4 = entry4.getKey();
                if (map.get(key4) != null) {
                    for (String str2 : entry4.getValue()) {
                        if (!map.containsKey(str2)) {
                            return new C6065o(false, "property %s, dependentRequired property %s", key4, str2);
                        }
                    }
                }
            }
        }
        Map<String, JSONSchema> map3 = this.f7030C;
        if (map3 != null) {
            for (Map.Entry<String, JSONSchema> entry5 : map3.entrySet()) {
                if (map.get(entry5.getKey()) != null) {
                    C6065o c6065oMo7729I4 = entry5.getValue().mo7729I(map);
                    if (!c6065oMo7729I4.m20397b()) {
                        return c6065oMo7729I4;
                    }
                }
            }
        }
        JSONSchema jSONSchema2 = this.f7032E;
        if (jSONSchema2 != null) {
            if (jSONSchema2.mo7729I(map) == JSONSchema.f6968e) {
                JSONSchema jSONSchema3 = this.f7033F;
                if (jSONSchema3 != null) {
                    C6065o c6065oMo7729I5 = jSONSchema3.mo7729I(map);
                    if (!c6065oMo7729I5.m20397b()) {
                        return c6065oMo7729I5;
                    }
                }
            } else {
                JSONSchema jSONSchema4 = this.f7034G;
                if (jSONSchema4 != null) {
                    C6065o c6065oMo7729I6 = jSONSchema4.mo7729I(map);
                    if (!c6065oMo7729I6.m20397b()) {
                        return c6065oMo7729I6;
                    }
                }
            }
        }
        C3685a c3685a = this.f7035H;
        if (c3685a != null) {
            C6065o c6065oMo7729I7 = c3685a.mo7729I(map);
            if (!c6065oMo7729I7.m20397b()) {
                return c6065oMo7729I7;
            }
        }
        C3687c c3687c = this.f7036I;
        if (c3687c != null) {
            C6065o c6065oMo7729I8 = c3687c.mo7729I(map);
            if (!c6065oMo7729I8.m20397b()) {
                return c6065oMo7729I8;
            }
        }
        C3698n c3698n = this.f7037J;
        if (c3698n != null) {
            C6065o c6065oMo7729I9 = c3698n.mo7729I(map);
            if (!c6065oMo7729I9.m20397b()) {
                return c6065oMo7729I9;
            }
        }
        return JSONSchema.f6968e;
    }

    public int hashCode() {
        return Objects.hash(this.f7041r, this.f7042s);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Object;
    }
}
