package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4103q6;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4238c;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0047v;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p1106y0.InterfaceC41505d;
import p951t.C40111a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONObject extends LinkedHashMap<String, Object> implements InvocationHandler {
    static final long NONE_DIRECT_FEATURES = ((JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask) | JSONWriter.Feature.NotWriteEmptyArray.mask) | JSONWriter.Feature.NotWriteDefaultValue.mask;
    static InterfaceC4144u3<JSONArray> arrayReader = null;
    private static final long serialVersionUID = 1;

    public JSONObject() {
    }

    public static void nameFilter(Iterable<?> iterable, InterfaceC0047v interfaceC0047v) {
        for (Object obj : iterable) {
            if (obj instanceof JSONObject) {
                ((JSONObject) obj).nameFilter(interfaceC0047v);
            } else if (obj instanceof Iterable) {
                nameFilter((Iterable<?>) obj, interfaceC0047v);
            }
        }
    }

    /* renamed from: of */
    public static JSONObject m9912of() {
        return new JSONObject();
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        return (T) C3853d.m10482g0(str, cls);
    }

    public static void valueFilter(Iterable<?> iterable, InterfaceC0032g0 interfaceC0032g0) {
        for (Object obj : iterable) {
            if (obj instanceof Map) {
                valueFilter((Map) obj, interfaceC0032g0);
            } else if (obj instanceof Iterable) {
                valueFilter((Iterable<?>) obj, interfaceC0032g0);
            }
        }
    }

    public boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public Object get(String str) {
        return super.get((Object) str);
    }

    public boolean getBooleanValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() == 1;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            return C40111a.f146200j.equalsIgnoreCase(str2) || "1".equals(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to boolean value");
    }

    public int getIntValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return 0;
            }
            return str2.indexOf(46) != -1 ? (int) Double.parseDouble(str2) : Integer.parseInt(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to int value");
    }

    public long getLongValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return 0L;
            }
            return str2.indexOf(46) != -1 ? (long) Double.parseDouble(str2) : Long.parseLong(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to long value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Class<T> cls, JSONReader.Feature... featureArr) throws Throwable {
        T t11 = (T) super.get((Object) str);
        InterfaceC4144u3 interfaceC4144u3M10676q = null;
        if (t11 == 0) {
            return null;
        }
        if (cls != Object.class || featureArr.length != 0) {
            int length = featureArr.length;
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (featureArr[i11] == JSONReader.Feature.FieldBased) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            Class<?> cls2 = t11.getClass();
            ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
            Function functionM10678s = objectReaderProviderM10613q.m10678s(cls2, cls);
            if (functionM10678s != null) {
                return (T) functionM10678s.apply(t11);
            }
            if (t11 instanceof Map) {
                return (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9760g((Map) t11, featureArr);
            }
            if (t11 instanceof Collection) {
                return (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9764p((Collection) t11);
            }
            Class<?> clsM11195k = C4271s0.m11195k(cls);
            if (!clsM11195k.isInstance(t11)) {
                if (t11 instanceof String) {
                    String str2 = (String) t11;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                    if (clsM11195k.isEnum()) {
                        interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(clsM11195k, z11);
                        if (interfaceC4144u3M10676q instanceof C4103q6) {
                            return (T) ((C4103q6) interfaceC4144u3M10676q).m10964c(C4279x.m11246a(str2));
                        }
                    }
                }
                String strM10462Z0 = C3853d.m10462Z0(t11);
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(strM10462Z0);
                jSONReaderM9991A1.f7643a.m10178d(featureArr);
                if (interfaceC4144u3M10676q == null) {
                    interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(clsM11195k, z11);
                }
                T t12 = (T) interfaceC4144u3M10676q.mo9758e(jSONReaderM9991A1, null, null, 0L);
                if (jSONReaderM9991A1.m10055O0()) {
                    return t12;
                }
                throw new JSONException("not support input " + strM10462Z0);
            }
        }
        return t11;
    }

    public Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    /* renamed from: to */
    public <T> T m9920to(Function<JSONObject, T> function) {
        return (T) function.apply(this);
    }

    public String toJSONString(JSONWriter.Feature... featureArr) {
        return toString(featureArr);
    }

    @Deprecated
    public <T> T toJavaObject(Class<T> cls, JSONReader.Feature... featureArr) {
        return (T) m9918to((Class) cls, featureArr);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        JSONWriter jSONWriterM10206K0 = JSONWriter.m10206K0();
        try {
            jSONWriterM10206K0.m10266c1(this);
            jSONWriterM10206K0.mo10279h1(this);
            String string = jSONWriterM10206K0.toString();
            jSONWriterM10206K0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10206K0 != null) {
                try {
                    jSONWriterM10206K0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONObject$a */
    public static class C3785a implements Consumer<Method> {

        /* renamed from: a */
        public final Annotation f7489a;

        /* renamed from: b */
        public String f7490b;

        public C3785a(Annotation annotation) {
            this.f7489a = annotation;
        }

        @Override // java.util.function.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Method method) {
            if ("name".equals(method.getName())) {
                try {
                    String str = (String) method.invoke(this.f7489a, null);
                    if (!str.isEmpty()) {
                        this.f7490b = str;
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        }
    }

    public JSONObject(int i11) {
        super(i11);
    }

    /* renamed from: of */
    public static JSONObject m9913of(String str, Object obj) {
        JSONObject jSONObject = new JSONObject(2);
        jSONObject.put(str, obj);
        return jSONObject;
    }

    public static <T> T parseObject(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        return (T) C3853d.m10494k0(str, cls, featureArr);
    }

    public static String toJSONString(Object obj, JSONWriter.Feature... featureArr) {
        return C3853d.m10480f1(obj, featureArr);
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public JSONObject clone() {
        return new JSONObject(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) ? super.containsKey(obj) || super.containsKey((Object) obj.toString()) : super.containsKey(obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Object obj2;
        return (((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) && (obj2 = super.get((Object) obj.toString())) != null) ? obj2 : super.get(obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        return ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) ? super.getOrDefault((Object) obj.toString(), (String) obj2) : super.getOrDefault(obj, obj2);
    }

    /* renamed from: to */
    public <T> T m9919to(Type type, JSONReader.Feature... featureArr) {
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
            j11 |= feature.mask;
        }
        return type == String.class ? (T) toString() : (T) C3885l.m10613q().m10676q(type, z11).mo9767s(this, j11);
    }

    @Deprecated
    public <T> T toJavaObject(Type type, JSONReader.Feature... featureArr) {
        return (T) m9919to(type, featureArr);
    }

    public JSONObject(int i11, float f11) {
        super(i11, f11);
    }

    private String getJSONFieldName(Method method) throws SecurityException {
        String strName = null;
        for (Annotation annotation : C4238c.m11113f(method)) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC41505d interfaceC41505d = (InterfaceC41505d) C4238c.m11108a(annotation, InterfaceC41505d.class);
            if (C3893n.m10636a(interfaceC41505d)) {
                strName = interfaceC41505d.name();
                if (strName.isEmpty()) {
                    strName = null;
                }
            } else if ("m0.b".equals(clsAnnotationType.getName())) {
                C3785a c3785a = new C3785a(annotation);
                BeanUtils.m11078f(clsAnnotationType, c3785a);
                String str = c3785a.f7490b;
                if (str != null) {
                    strName = str;
                }
            }
        }
        return strName;
    }

    public static JSONObject parse(String str, JSONReader.Feature... featureArr) {
        return C3853d.m10445R(str, featureArr);
    }

    public static <T> T parseObject(String str, Type type, JSONReader.Feature... featureArr) {
        return (T) C3853d.m10504p0(str, type, featureArr);
    }

    public Object eval(JSONPath jSONPath) {
        return jSONPath.mo9957h(this);
    }

    public JSONObject fluentPut(String str, Object obj) {
        put(str, obj);
        return this;
    }

    public BigDecimal getBigDecimal(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if (obj instanceof BigDecimal) {
                return (BigDecimal) obj;
            }
            if (obj instanceof BigInteger) {
                return new BigDecimal((BigInteger) obj);
            }
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                return BigDecimal.valueOf(((Number) obj).longValue());
            }
            return new BigDecimal(obj.toString());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return new BigDecimal(str2);
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return BigDecimal.ONE;
            }
            return BigDecimal.ZERO;
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to BigDecimal");
    }

    public BigInteger getBigInteger(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if (obj instanceof Number) {
            if (obj instanceof BigDecimal) {
                return ((BigDecimal) obj).toBigInteger();
            }
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return new BigInteger(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to BigInteger");
    }

    public Boolean getBoolean(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        boolean z11 = false;
        if (obj instanceof Number) {
            if (((Number) obj).intValue() == 1) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            if (C40111a.f146200j.equalsIgnoreCase(str2) || "1".equals(str2)) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Boolean");
    }

    public Byte getByte(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Byte");
    }

    public byte getByteValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return (byte) 0;
            }
            return Byte.parseByte(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to byte value");
    }

    public Date getDate(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            return C4272t.m11214d((String) obj);
        }
        if (obj instanceof Number) {
            return new Date(((Number) obj).longValue());
        }
        return C4271s0.m11205u(obj);
    }

    public Double getDouble(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Double");
    }

    public double getDoubleValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return 0.0d;
            }
            return Double.parseDouble(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to double value");
    }

    public Float getFloat(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Float");
    }

    public float getFloatValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return 0.0f;
            }
            return Float.parseFloat(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to float value");
    }

    public Instant getInstant(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (C3861f.m10531a(obj)) {
            return C3865g.m10535a(obj);
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue != 0) {
                return Instant.ofEpochMilli(jLongValue);
            }
            return null;
        }
        return C4271s0.m11210z(obj);
    }

    public Integer getInteger(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            if (str2.indexOf(46) != -1) {
                return Integer.valueOf((int) Double.parseDouble(str2));
            }
            return Integer.valueOf(Integer.parseInt(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Integer");
    }

    public JSONArray getJSONArray(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof JSONObject) {
            return JSONArray.m9906of(obj);
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str2);
            if (arrayReader == null) {
                arrayReader = jSONReaderM9991A1.m10028B0(JSONArray.class);
            }
            return arrayReader.mo9758e(jSONReaderM9991A1, null, null, 0L);
        }
        if (obj instanceof Collection) {
            return new JSONArray((Collection<?>) obj);
        }
        if (obj instanceof Object[]) {
            return JSONArray.m9909of((Object[]) obj);
        }
        if (!obj.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(obj);
        JSONArray jSONArray = new JSONArray(length);
        for (int i11 = 0; i11 < length; i11++) {
            jSONArray.add(Array.get(obj, i11));
        }
        return jSONArray;
    }

    public JSONObject getJSONObject(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return C3885l.f7882K.mo9758e(JSONReader.m9991A1(str2), null, null, 0L);
        }
        if (obj instanceof Map) {
            return new JSONObject((Map) obj);
        }
        InterfaceC41010o2 interfaceC41010o2M166026g = C3885l.m10615s().m166026g(obj.getClass());
        if (!(interfaceC41010o2M166026g instanceof C41018p2)) {
            return null;
        }
        return ((C41018p2) interfaceC41010o2M166026g).m166131d(obj);
    }

    public <T> List<T> getList(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        JSONArray jSONArray = getJSONArray(str);
        if (jSONArray == null) {
            return null;
        }
        return jSONArray.toList(cls, featureArr);
    }

    public Long getLong(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            if (str2.indexOf(46) != -1) {
                return Long.valueOf((long) Double.parseDouble(str2));
            }
            return Long.valueOf(Long.parseLong(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Long");
    }

    public Short getShort(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Short) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str2));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Short");
    }

    public short getShortValue(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return (short) 0;
            }
            return Short.parseShort(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to short value");
    }

    public String getString(String str) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Date) {
            return C4272t.m11234x(((Date) obj).getTime(), false, C4281z.f8981f);
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Character) && !(obj instanceof Number) && !(obj instanceof UUID) && !(obj instanceof Enum)) {
            return C3853d.m10462Z0(obj);
        }
        return obj.toString();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Object obj2;
        String name = method.getName();
        int iM10632a = C3889m.m10632a(method);
        Class<?> cls = Void.TYPE;
        if (iM10632a == 1) {
            if ("equals".equals(name)) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() == cls) {
                String jSONFieldName = getJSONFieldName(method);
                if (jSONFieldName == null) {
                    if (name.startsWith(C40592d.f148097h)) {
                        String strSubstring = name.substring(3);
                        if (strSubstring.length() != 0) {
                            jSONFieldName = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
                        } else {
                            throw new JSONException("This method '" + name + "' is an illegal setter");
                        }
                    } else {
                        throw new JSONException("This method '" + name + "' is not a setter");
                    }
                }
                put(jSONFieldName, objArr[0]);
                return null;
            }
            throw new JSONException("This method '" + name + "' is not a setter");
        }
        if (iM10632a == 0) {
            if (method.getReturnType() != cls) {
                String jSONFieldName2 = getJSONFieldName(method);
                if (jSONFieldName2 == null) {
                    if (name.startsWith(C40592d.f148095f)) {
                        String strSubstring2 = name.substring(3);
                        if (!strSubstring2.isEmpty()) {
                            obj2 = get(Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1));
                            if (obj2 == null) {
                                return null;
                            }
                        } else {
                            throw new JSONException("This method '" + name + "' is an illegal getter");
                        }
                    } else if (name.startsWith("is")) {
                        if ("isEmpty".equals(name)) {
                            obj2 = get("empty");
                            if (obj2 == null) {
                                return Boolean.valueOf(isEmpty());
                            }
                        } else {
                            String strSubstring3 = name.substring(2);
                            if (!strSubstring3.isEmpty()) {
                                obj2 = get(Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1));
                                if (obj2 == null) {
                                    return Boolean.FALSE;
                                }
                            } else {
                                throw new JSONException("This method '" + name + "' is an illegal getter");
                            }
                        }
                    } else {
                        if ("hashCode".equals(name)) {
                            return Integer.valueOf(hashCode());
                        }
                        if ("toString".equals(name)) {
                            return toString();
                        }
                        if (name.startsWith("entrySet")) {
                            return entrySet();
                        }
                        if ("size".equals(name)) {
                            return Integer.valueOf(size());
                        }
                        throw new JSONException("This method '" + name + "' is not a getter");
                    }
                } else {
                    obj2 = get(jSONFieldName2);
                    if (obj2 == null) {
                        return null;
                    }
                }
                Function functionM10678s = C3885l.m10613q().m10678s(obj2.getClass(), method.getGenericReturnType());
                if (functionM10678s != null) {
                    return functionM10678s.apply(obj2);
                }
                return obj2;
            }
            throw new JSONException("This method '" + name + "' is not a getter");
        }
        throw new UnsupportedOperationException(method.toGenericString());
    }

    public boolean isValid(JSONSchema jSONSchema) {
        return jSONSchema.m11029u(this);
    }

    public byte[] toJSONBBytes(JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10212Q0 = JSONWriter.m10212Q0(featureArr);
        try {
            jSONWriterM10212Q0.m10266c1(this);
            jSONWriterM10212Q0.mo10279h1(this);
            byte[] bArrMo10322v = jSONWriterM10212Q0.mo10322v();
            jSONWriterM10212Q0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10212Q0 != null) {
                try {
                    jSONWriterM10212Q0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Deprecated
    public <T> T toJavaObject(AbstractC4285v2<?> abstractC4285v2, JSONReader.Feature... featureArr) {
        return (T) m9917to(abstractC4285v2, featureArr);
    }

    public JSONObject(int i11, float f11, boolean z11) {
        super(i11, f11, z11);
    }

    /* renamed from: of */
    public static JSONObject m9914of(String str, Object obj, String str2, Object obj2) {
        JSONObject jSONObject = new JSONObject(3);
        jSONObject.put(str, obj);
        jSONObject.put(str2, obj2);
        return jSONObject;
    }

    public static <T> T parseObject(String str, AbstractC4285v2<?> abstractC4285v2, JSONReader.Feature... featureArr) {
        return (T) C3853d.m10479f0(str, abstractC4285v2, featureArr);
    }

    public JSONObject(Map map) {
        super(map);
    }

    public static JSONObject parseObject(String str) {
        return C3853d.m10439O(str);
    }

    public static void nameFilter(Map map, InterfaceC0047v interfaceC0047v) {
        String str;
        String strMo131f;
        Iterator it = map.entrySet().iterator();
        JSONObject jSONObject = null;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                ((JSONObject) value).nameFilter(interfaceC0047v);
            } else if (value instanceof Iterable) {
                nameFilter((Iterable<?>) value, interfaceC0047v);
            }
            if ((key instanceof String) && (strMo131f = interfaceC0047v.mo131f(map, (str = (String) key), value)) != null && !strMo131f.equals(str)) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(strMo131f, value);
                it.remove();
            }
        }
        if (jSONObject != null) {
            map.putAll(jSONObject);
        }
    }

    public static void valueFilter(Map map, InterfaceC0032g0 interfaceC0032g0) {
        Object objMo102a;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                valueFilter((Map) value, interfaceC0032g0);
            } else if (value instanceof Iterable) {
                valueFilter((Iterable<?>) value, interfaceC0032g0);
            }
            if ((key instanceof String) && (objMo102a = interfaceC0032g0.mo102a(map, (String) key, value)) != value) {
                entry.setValue(objMo102a);
            }
        }
    }

    /* renamed from: of */
    public static JSONObject m9915of(String str, Object obj, String str2, Object obj2, String str3, Object obj3) {
        JSONObject jSONObject = new JSONObject(5);
        jSONObject.put(str, obj);
        jSONObject.put(str2, obj2);
        jSONObject.put(str3, obj3);
        return jSONObject;
    }

    public String toString(JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            jSONWriterM10209N0.m10266c1(this);
            jSONWriterM10209N0.mo10279h1(this);
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 != null) {
                try {
                    jSONWriterM10209N0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public boolean getBooleanValue(String str, boolean z11) {
        Object obj = super.get((Object) str);
        if (obj == null) {
            return z11;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() == 1;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            return C40111a.f146200j.equalsIgnoreCase(str2) || "1".equals(str2);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to boolean value");
    }

    /* renamed from: to */
    public <T> T m9917to(AbstractC4285v2<?> abstractC4285v2, JSONReader.Feature... featureArr) {
        return (T) m9919to(abstractC4285v2.m11274d(), featureArr);
    }

    /* renamed from: of */
    public static JSONObject m9916of(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4) {
        JSONObject jSONObject = new JSONObject(5);
        jSONObject.put(str, obj);
        jSONObject.put(str2, obj2);
        jSONObject.put(str3, obj3);
        jSONObject.put(str4, obj4);
        return jSONObject;
    }

    public int getIntValue(String str, int i11) {
        Object obj = super.get((Object) str);
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.isEmpty() && !"null".equalsIgnoreCase(str2)) {
                    if (str2.indexOf(46) != -1) {
                        return (int) Double.parseDouble(str2);
                    }
                    return Integer.parseInt(str2);
                }
            } else {
                throw new JSONException("Can not cast '" + obj.getClass() + "' to int value");
            }
        }
        return i11;
    }

    public long getLongValue(String str, long j11) {
        Object obj = super.get((Object) str);
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).longValue();
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.isEmpty() && !"null".equalsIgnoreCase(str2)) {
                    if (str2.indexOf(46) != -1) {
                        return (long) Double.parseDouble(str2);
                    }
                    return Long.parseLong(str2);
                }
            } else {
                throw new JSONException("Can not cast '" + obj.getClass() + "' to long value");
            }
        }
        return j11;
    }

    /* renamed from: to */
    public <T> T m9918to(Class<T> cls, JSONReader.Feature... featureArr) {
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
            j11 |= feature.mask;
        }
        if (cls == String.class) {
            return (T) toString();
        }
        return (T) C3885l.m10613q().m10676q(cls, z11).mo9767s(this, j11);
    }

    public void valueFilter(InterfaceC0032g0 interfaceC0032g0) {
        valueFilter(this, interfaceC0032g0);
    }

    public void nameFilter(InterfaceC0047v interfaceC0047v) {
        nameFilter(this, interfaceC0047v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Type type, JSONReader.Feature... featureArr) {
        T t11 = (T) super.get((Object) str);
        if (t11 == 0) {
            return null;
        }
        if (type != Object.class || featureArr.length != 0) {
            int length = featureArr.length;
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (featureArr[i11] == JSONReader.Feature.FieldBased) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            Class<?> cls = t11.getClass();
            ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
            Function functionM10678s = objectReaderProviderM10613q.m10678s(cls, type);
            if (functionM10678s != null) {
                return (T) functionM10678s.apply(t11);
            }
            if (t11 instanceof Map) {
                return (T) objectReaderProviderM10613q.m10676q(type, z11).mo9760g((Map) t11, featureArr);
            }
            if (t11 instanceof Collection) {
                return (T) objectReaderProviderM10613q.m10676q(type, z11).mo9764p((Collection) t11);
            }
            if (!(type instanceof Class) || !((Class) type).isInstance(t11)) {
                if (t11 instanceof String) {
                    String str2 = (String) t11;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                }
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(C3853d.m10462Z0(t11));
                jSONReaderM9991A1.f7643a.m10178d(featureArr);
                return (T) objectReaderProviderM10613q.m10676q(type, z11).mo9758e(jSONReaderM9991A1, null, null, 0L);
            }
        }
        return t11;
    }

    public <T> T getObject(String str, AbstractC4285v2<?> abstractC4285v2, JSONReader.Feature... featureArr) {
        return (T) getObject(str, abstractC4285v2.f8985a, featureArr);
    }

    public <T> T getObject(String str, Function<JSONObject, T> function) {
        JSONObject jSONObject = getJSONObject(str);
        if (jSONObject == null) {
            return null;
        }
        return (T) function.apply(jSONObject);
    }
}
