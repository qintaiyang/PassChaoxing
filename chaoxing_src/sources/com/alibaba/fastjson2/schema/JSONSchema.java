package com.alibaba.fastjson2.schema;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONSchemaValidException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import me.C37737b;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import p1106y0.InterfaceC41504c;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class JSONSchema {

    /* renamed from: c */
    public static final Map<String, JSONSchema> f8693c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final JSONReader.C3837b f8694d = C3885l.m10600d();

    /* renamed from: e */
    public static final C35025o f8695e = new C35025o(true, "success", new Object[0]);

    /* renamed from: f */
    public static final C35025o f8696f = new C35025o(false, "input null", new Object[0]);

    /* renamed from: g */
    public static final C35025o f8697g = new C35025o(false, "anyOf fail", new Object[0]);

    /* renamed from: h */
    public static final C35025o f8698h = new C35025o(false, "oneOf fail", new Object[0]);

    /* renamed from: i */
    public static final C35025o f8699i = new C35025o(false, "not fail", new Object[0]);

    /* renamed from: j */
    public static final C35025o f8700j = new C35025o(false, "type not match", new Object[0]);

    /* renamed from: k */
    public static final C35025o f8701k = new C35025o(false, "propertyName not match", new Object[0]);

    /* renamed from: l */
    public static final C35025o f8702l = new C35025o(false, "contains not match", new Object[0]);

    /* renamed from: m */
    public static final C35025o f8703m = new C35025o(false, "uniqueItems not match", new Object[0]);

    /* renamed from: n */
    public static final C35025o f8704n = new C35025o(false, "required", new Object[0]);

    /* renamed from: a */
    public final String f8705a;

    /* renamed from: b */
    public final String f8706b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        Null,
        Boolean,
        Object,
        Array,
        Number,
        String,
        Integer,
        Enum,
        Const,
        AllOf,
        Any;

        /* renamed from: of */
        public static Type m11030of(String str) {
            if (str == null) {
                return null;
            }
            switch (str) {
            }
            return null;
        }
    }

    public JSONSchema(JSONObject jSONObject) {
        this.f8705a = jSONObject.getString("title");
        this.f8706b = jSONObject.getString("description");
    }

    @InterfaceC41504c
    /* renamed from: v */
    public static JSONSchema m11000v(JSONObject jSONObject) {
        return m11001w(jSONObject, null);
    }

    /* renamed from: x */
    public static JSONSchema m11002x(JSONObject jSONObject, Class cls) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        return (cls == null || cls == Object.class) ? m11000v(jSONObject) : (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Long.TYPE || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class) ? jSONObject.containsKey("AnyOf") ? m10999c(jSONObject, cls) : jSONObject.containsKey("anyOf") ? m10999c(jSONObject, cls) : jSONObject.containsKey("oneOf") ? m10995A(jSONObject, cls) : jSONObject.containsKey("not") ? m11003y(jSONObject, cls) : new C4219i(jSONObject) : (cls == BigDecimal.class || cls == Float.TYPE || cls == Double.TYPE || cls == Float.class || cls == Double.class || cls == Number.class) ? jSONObject.containsKey("AnyOf") ? m10999c(jSONObject, cls) : jSONObject.containsKey("anyOf") ? m10999c(jSONObject, cls) : jSONObject.containsKey("oneOf") ? m10995A(jSONObject, cls) : jSONObject.containsKey("not") ? m11003y(jSONObject, cls) : new C4222l(jSONObject) : (cls == Boolean.TYPE || cls == Boolean.class) ? new C4215e(jSONObject) : cls == String.class ? new C4225o(jSONObject) : Collection.class.isAssignableFrom(cls) ? new C4214d(jSONObject, null) : cls.isArray() ? new C4214d(jSONObject, null) : Map.class.isAssignableFrom(cls) ? new C4223m(jSONObject, null) : new C4223m(jSONObject, null);
    }

    /* renamed from: I */
    public abstract C35025o mo11011I(Object obj);

    /* renamed from: m */
    public abstract Type mo11021m();

    /* renamed from: o */
    public boolean m11023o(float f11) {
        return mo11005C(f11).m139048b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.JSONSchema$a */
    public static /* synthetic */ class C4210a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8707a;

        static {
            int[] iArr = new int[Type.values().length];
            f8707a = iArr;
            try {
                iArr[Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8707a[Type.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8707a[Type.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8707a[Type.Boolean.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8707a[Type.Null.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8707a[Type.Object.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8707a[Type.Array.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: A */
    public static C4224n m10995A(JSONObject jSONObject, Class cls) {
        JSONArray jSONArray = jSONObject.getJSONArray("oneOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        JSONSchema[] jSONSchemaArr = new JSONSchema[size];
        for (int i11 = 0; i11 < size; i11++) {
            jSONSchemaArr[i11] = m11002x(jSONArray.getJSONObject(i11), cls);
        }
        return new C4224n(jSONSchemaArr);
    }

    /* renamed from: a */
    public static C4211a m10997a(JSONObject jSONObject, Class cls) {
        JSONArray jSONArray = jSONObject.getJSONArray("allOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        JSONSchema[] jSONSchemaArr = new JSONSchema[size];
        for (int i11 = 0; i11 < size; i11++) {
            jSONSchemaArr[i11] = m11002x(jSONArray.getJSONObject(i11), cls);
        }
        return new C4211a(jSONSchemaArr);
    }

    /* renamed from: b */
    public static C4213c m10998b(JSONArray jSONArray, Class cls) {
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        JSONSchema[] jSONSchemaArr = new JSONSchema[size];
        for (int i11 = 0; i11 < size; i11++) {
            jSONSchemaArr[i11] = m11002x(jSONArray.getJSONObject(i11), cls);
        }
        return new C4213c(jSONSchemaArr);
    }

    /* renamed from: c */
    public static C4213c m10999c(JSONObject jSONObject, Class cls) {
        JSONArray jSONArray = jSONObject.getJSONArray("anyOf");
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        JSONSchema[] jSONSchemaArr = new JSONSchema[size];
        for (int i11 = 0; i11 < size; i11++) {
            jSONSchemaArr[i11] = m11002x(jSONArray.getJSONObject(i11), cls);
        }
        return new C4213c(jSONSchemaArr);
    }

    @InterfaceC41504c
    /* renamed from: w */
    public static JSONSchema m11001w(JSONObject jSONObject, JSONSchema jSONSchema) {
        Map<String, JSONSchema> map;
        Map<String, JSONSchema> map2;
        Map<String, JSONSchema> map3;
        Type typeM11030of = Type.m11030of(jSONObject.getString("type"));
        if (typeM11030of != null) {
            switch (C4210a.f8707a[typeM11030of.ordinal()]) {
                case 1:
                    return new C4225o(jSONObject);
                case 2:
                    return new C4219i(jSONObject);
                case 3:
                    return new C4222l(jSONObject);
                case 4:
                    return new C4215e(jSONObject);
                case 5:
                    return new C4221k(jSONObject);
                case 6:
                    return new C4223m(jSONObject, jSONSchema);
                case 7:
                    return new C4214d(jSONObject, jSONSchema);
                default:
                    throw new JSONException("not support type : " + typeM11030of);
            }
        }
        int i11 = 0;
        Object[] objArr = (Object[]) jSONObject.getObject("enum", Object[].class, new JSONReader.Feature[0]);
        if (objArr != null) {
            return new C4218h(objArr);
        }
        Object obj = jSONObject.get("const");
        if (obj instanceof String) {
            return new C4217g((String) obj);
        }
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            return new C4216f(((Number) obj).longValue());
        }
        if (jSONObject.size() == 1) {
            String string = jSONObject.getString("$ref");
            if (string != null && !string.isEmpty()) {
                if ("http://json-schema.org/draft-04/schema#".equals(string)) {
                    Map<String, JSONSchema> map4 = f8693c;
                    JSONSchema jSONSchemaM11001w = map4.get(string);
                    if (jSONSchemaM11001w == null) {
                        jSONSchemaM11001w = m11001w(C3853d.m10447S(JSONSchema.class.getClassLoader().getResource("schema/draft-04.json")), null);
                        JSONSchema jSONSchema2 = (JSONSchema) map4.putIfAbsent(string, jSONSchemaM11001w);
                        if (jSONSchema2 != null) {
                            return jSONSchema2;
                        }
                    }
                    return jSONSchemaM11001w;
                }
                if ("#".equals(string)) {
                    return jSONSchema;
                }
                if (jSONSchema instanceof C4223m) {
                    C4223m c4223m = (C4223m) jSONSchema;
                    map2 = c4223m.f8766p;
                    map3 = c4223m.f8767q;
                    map = c4223m.f8768r;
                } else if (jSONSchema instanceof C4214d) {
                    C4214d c4214d = (C4214d) jSONSchema;
                    map2 = c4214d.f8717o;
                    map3 = c4214d.f8718p;
                    map = null;
                } else {
                    map = null;
                    map2 = null;
                    map3 = null;
                }
                if (map2 != null && string.startsWith("#/definitions/")) {
                    return map2.get(string.substring(14));
                }
                if (map3 != null && string.startsWith("#/$defs/")) {
                    JSONSchema jSONSchema3 = map3.get(URLDecoder.decode(string.substring(8)));
                    return jSONSchema3 == null ? C4212b.f8711p : jSONSchema3;
                }
                if (map != null && string.startsWith("#/properties/")) {
                    return map.get(string.substring(13));
                }
                if (string.startsWith("#/prefixItems/") && (jSONSchema instanceof C4214d)) {
                    return ((C4214d) jSONSchema).f8723u[Integer.parseInt(string.substring(14))];
                }
            }
            Object obj2 = jSONObject.get("exclusiveMaximum");
            Object obj3 = jSONObject.get("exclusiveMinimum");
            if ((obj2 instanceof Integer) || (obj3 instanceof Integer) || (obj2 instanceof Long) || (obj3 instanceof Long)) {
                return new C4219i(jSONObject);
            }
            if ((obj2 instanceof Number) || (obj3 instanceof Number)) {
                return new C4222l(jSONObject);
            }
        }
        if (jSONObject.containsKey(C37737b.f139187u) || jSONObject.containsKey("dependentSchemas") || jSONObject.containsKey("if") || jSONObject.containsKey("required") || jSONObject.containsKey("patternProperties") || jSONObject.containsKey("additionalProperties") || jSONObject.containsKey("minProperties") || jSONObject.containsKey("maxProperties") || jSONObject.containsKey("propertyNames") || jSONObject.containsKey("$ref")) {
            return new C4223m(jSONObject, jSONSchema);
        }
        if (jSONObject.containsKey("maxItems") || jSONObject.containsKey("minItems") || jSONObject.containsKey("additionalItems") || jSONObject.containsKey("items") || jSONObject.containsKey("prefixItems") || jSONObject.containsKey("uniqueItems") || jSONObject.containsKey("maxContains") || jSONObject.containsKey("minContains")) {
            return new C4214d(jSONObject, jSONSchema);
        }
        if (jSONObject.containsKey("pattern") || jSONObject.containsKey("format") || jSONObject.containsKey("minLength") || jSONObject.containsKey("maxLength")) {
            return new C4225o(jSONObject);
        }
        boolean zContainsKey = jSONObject.containsKey("allOf");
        boolean zContainsKey2 = jSONObject.containsKey("anyOf");
        boolean zContainsKey3 = jSONObject.containsKey("oneOf");
        if (zContainsKey || zContainsKey2 || zContainsKey3) {
            int i12 = (zContainsKey ? 1 : 0) + (zContainsKey2 ? 1 : 0) + (zContainsKey3 ? 1 : 0);
            if (i12 == 1) {
                if (zContainsKey) {
                    return new C4211a(jSONObject, jSONSchema);
                }
                if (zContainsKey2) {
                    return new C4213c(jSONObject, jSONSchema);
                }
                if (zContainsKey3) {
                    return new C4224n(jSONObject, jSONSchema);
                }
            }
            JSONSchema[] jSONSchemaArr = new JSONSchema[i12];
            if (zContainsKey) {
                jSONSchemaArr[0] = new C4211a(jSONObject, jSONSchema);
                i11 = 1;
            }
            if (zContainsKey2) {
                jSONSchemaArr[i11] = new C4213c(jSONObject, jSONSchema);
                i11++;
            }
            if (zContainsKey3) {
                jSONSchemaArr[i11] = new C4224n(jSONObject, jSONSchema);
            }
            return new C4211a(jSONSchemaArr);
        }
        if (jSONObject.containsKey("not")) {
            return m11003y(jSONObject, null);
        }
        if ((jSONObject.get("maximum") instanceof Number) || (jSONObject.get("minimum") instanceof Number) || jSONObject.containsKey("multipleOf")) {
            return new C4222l(jSONObject);
        }
        if (jSONObject.isEmpty()) {
            return C4212b.f8710o;
        }
        if (jSONObject.size() == 1) {
            Object obj4 = jSONObject.get("type");
            if (obj4 instanceof JSONArray) {
                new JSONObject();
                JSONArray jSONArray = (JSONArray) obj4;
                JSONSchema[] jSONSchemaArr2 = new JSONSchema[jSONArray.size()];
                while (i11 < jSONArray.size()) {
                    Type typeM11030of2 = Type.m11030of(jSONArray.getString(i11));
                    switch (C4210a.f8707a[typeM11030of2.ordinal()]) {
                        case 1:
                            jSONSchemaArr2[i11] = new C4225o(JSONObject.m9913of("type", (Object) TypedValues.Custom.S_STRING));
                            break;
                        case 2:
                            jSONSchemaArr2[i11] = new C4219i(JSONObject.m9913of("type", (Object) TypedValues.Custom.S_INT));
                            break;
                        case 3:
                            jSONSchemaArr2[i11] = new C4222l(JSONObject.m9913of("type", (Object) OPPOHomeBader.f139275e));
                            break;
                        case 4:
                            jSONSchemaArr2[i11] = new C4215e(JSONObject.m9913of("type", (Object) TypedValues.Custom.S_BOOLEAN));
                            break;
                        case 5:
                            jSONSchemaArr2[i11] = new C4221k(JSONObject.m9913of("type", (Object) "null"));
                            break;
                        case 6:
                            jSONSchemaArr2[i11] = new C4223m(JSONObject.m9913of("type", (Object) "object"));
                            break;
                        case 7:
                            jSONSchemaArr2[i11] = new C4214d(JSONObject.m9913of("type", (Object) "array"), null);
                            break;
                        default:
                            throw new JSONException("not support type : " + typeM11030of2);
                    }
                    i11++;
                }
                return new C4213c(jSONSchemaArr2);
            }
        }
        throw new JSONException("type required");
    }

    /* renamed from: y */
    public static C4220j m11003y(JSONObject jSONObject, Class cls) {
        Object obj = jSONObject.get("not");
        if (obj instanceof Boolean) {
            return new C4220j(null, null, (Boolean) obj);
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 != null && jSONObject2.isEmpty()) {
            return new C4220j(null, new Type[]{Type.Any}, null);
        }
        if (jSONObject2.size() == 1) {
            Object obj2 = jSONObject2.get("type");
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj2;
                Type[] typeArr = new Type[jSONArray.size()];
                for (int i11 = 0; i11 < jSONArray.size(); i11++) {
                    typeArr[i11] = (Type) jSONArray.getObject(i11, Type.class, new JSONReader.Feature[0]);
                }
                return new C4220j(null, typeArr, null);
            }
        }
        return new C4220j(m11002x(jSONObject2, cls), null, null);
    }

    /* renamed from: z */
    public static C4224n m11004z(JSONArray jSONArray, Class cls) {
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        int size = jSONArray.size();
        JSONSchema[] jSONSchemaArr = new JSONSchema[size];
        for (int i11 = 0; i11 < size; i11++) {
            jSONSchemaArr[i11] = m11002x(jSONArray.getJSONObject(i11), cls);
        }
        return new C4224n(jSONSchemaArr);
    }

    /* renamed from: k */
    public String m11019k() {
        return this.f8706b;
    }

    /* renamed from: l */
    public String m11020l() {
        return this.f8705a;
    }

    /* renamed from: B */
    public static JSONSchema m10996B(String str) {
        Object objM10507r = C3853d.m10507r(str);
        if (objM10507r instanceof JSONObject) {
            return m11000v((JSONObject) objM10507r);
        }
        if (objM10507r instanceof Boolean) {
            if (((Boolean) objM10507r).booleanValue()) {
                return C4212b.f8710o;
            }
            return C4212b.f8711p;
        }
        return null;
    }

    /* renamed from: C */
    public C35025o mo11005C(double d11) {
        return mo11011I(Double.valueOf(d11));
    }

    /* renamed from: D */
    public C35025o mo11006D(long j11) {
        return mo11011I(Long.valueOf(j11));
    }

    /* renamed from: E */
    public C35025o mo11007E(Double d11) {
        return mo11011I(d11);
    }

    /* renamed from: F */
    public C35025o mo11008F(Float f11) {
        return mo11011I(f11);
    }

    /* renamed from: G */
    public C35025o mo11009G(Integer num) {
        return mo11011I(num);
    }

    /* renamed from: H */
    public C35025o mo11010H(Long l11) {
        return mo11011I(l11);
    }

    /* renamed from: d */
    public void m11012d(double d11) {
        C35025o c35025oMo11005C = mo11005C(d11);
        if (c35025oMo11005C.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11005C.m139047a());
        }
    }

    /* renamed from: e */
    public void m11013e(long j11) {
        C35025o c35025oMo11006D = mo11006D(j11);
        if (c35025oMo11006D.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11006D.m139047a());
        }
    }

    /* renamed from: f */
    public void m11014f(Double d11) {
        C35025o c35025oMo11007E = mo11007E(d11);
        if (c35025oMo11007E.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11007E.m139047a());
        }
    }

    /* renamed from: g */
    public void m11015g(Float f11) {
        C35025o c35025oMo11008F = mo11008F(f11);
        if (c35025oMo11008F.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11008F.m139047a());
        }
    }

    /* renamed from: h */
    public void m11016h(Integer num) {
        C35025o c35025oMo11009G = mo11009G(num);
        if (c35025oMo11009G.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11009G.m139047a());
        }
    }

    /* renamed from: i */
    public void m11017i(Long l11) {
        C35025o c35025oMo11010H = mo11010H(l11);
        if (c35025oMo11010H.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11010H.m139047a());
        }
    }

    /* renamed from: j */
    public void m11018j(Object obj) {
        C35025o c35025oMo11011I = mo11011I(obj);
        if (c35025oMo11011I.m139048b()) {
        } else {
            throw new JSONSchemaValidException(c35025oMo11011I.m139047a());
        }
    }

    /* renamed from: n */
    public boolean m11022n(double d11) {
        return mo11005C(d11).m139048b();
    }

    /* renamed from: p */
    public boolean m11024p(long j11) {
        return mo11006D(j11).m139048b();
    }

    /* renamed from: q */
    public boolean m11025q(Double d11) {
        return mo11007E(d11).m139048b();
    }

    /* renamed from: r */
    public boolean m11026r(Float f11) {
        return mo11008F(f11).m139048b();
    }

    /* renamed from: s */
    public boolean m11027s(Integer num) {
        return mo11009G(num).m139048b();
    }

    /* renamed from: t */
    public boolean m11028t(Long l11) {
        return mo11010H(l11).m139048b();
    }

    /* renamed from: u */
    public boolean m11029u(Object obj) {
        return mo11011I(obj).m139048b();
    }

    public JSONSchema(String str, String str2) {
        this.f8705a = str;
        this.f8706b = str2;
    }
}
