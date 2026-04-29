package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.InterfaceC4277v0;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p1069x0.C41261c;
import p1069x0.C41263e;
import p755m0.InterfaceC37587b;
import p772n0.C37835j;
import p951t.C40111a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONObject extends AbstractC3746g implements Map<String, Object>, Cloneable, Serializable, InvocationHandler, InterfaceC4277v0 {
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    static InterfaceC4144u3<JSONArray> arrayReader = null;
    static InterfaceC4144u3<JSONObject> objectReader = null;
    private static final long serialVersionUID = 1;
    private final Map<String, Object> map;

    public JSONObject() {
        this(16, false);
    }

    public static <T> T toJavaObject(AbstractC3746g abstractC3746g, Class<T> cls) {
        return (T) C4271s0.m11186b(abstractC3746g, cls, C3885l.m10613q());
    }

    public <T> T getObject(String str, Class<T> cls) {
        return (T) getObject(str, (Class) cls, new Feature[0]);
    }

    public String toString() {
        return C3853d.m10480f1(this, JSONWriter.Feature.ReferenceDetection);
    }

    public JSONObject(Map<String, Object> map) {
        if (map == null) {
            throw new IllegalArgumentException("map is null.");
        }
        this.map = map;
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    public Object clone() {
        return new JSONObject((Map<String, Object>) (this.map instanceof LinkedHashMap ? new LinkedHashMap(this.map) : new HashMap(this.map)));
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        boolean zContainsKey = this.map.containsKey(obj);
        return (zContainsKey || !((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID))) ? zContainsKey : this.map.containsKey(obj.toString());
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.map.equals(obj);
    }

    public JSONObject fluentClear() {
        this.map.clear();
        return this;
    }

    public JSONObject fluentPut(String str, Object obj) {
        this.map.put(str, obj);
        return this;
    }

    public JSONObject fluentPutAll(Map<? extends String, ? extends Object> map) {
        this.map.putAll(map);
        return this;
    }

    public JSONObject fluentRemove(Object obj) {
        this.map.remove(obj);
        return this;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        Object obj2 = this.map.get(obj);
        return (obj2 == null && ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character))) ? this.map.get(obj.toString()) : obj2;
    }

    public BigDecimal getBigDecimal(String str) {
        Object obj = this.map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return obj instanceof BigDecimal ? (BigDecimal) obj : obj instanceof BigInteger ? new BigDecimal((BigInteger) obj) : ((obj instanceof Float) || (obj instanceof Double)) ? new BigDecimal(obj.toString()) : BigDecimal.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return new BigDecimal(str2);
        }
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to BigDecimal");
    }

    public BigInteger getBigInteger(String str) {
        Object obj = this.map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if (obj instanceof Number) {
            return obj instanceof BigDecimal ? ((BigDecimal) obj).toBigInteger() : BigInteger.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return new BigInteger(str2);
        }
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to BigInteger");
    }

    public Boolean getBoolean(String str) {
        Object obj = this.map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            return Boolean.valueOf(C40111a.f146200j.equalsIgnoreCase(str2) || "1".equals(str2));
        }
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Boolean");
    }

    public Byte getByte(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Byte");
    }

    public byte getByteValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to byte value");
    }

    public Double getDouble(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Double");
    }

    public double getDoubleValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to double value");
    }

    public Float getFloat(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Float");
    }

    public float getFloatValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to float value");
    }

    public Map<String, Object> getInnerMap() {
        return this.map;
    }

    public int getIntValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to int value");
    }

    public Integer getInteger(String str) {
        Object obj = this.map.get(str);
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
            return str2.indexOf(46) != -1 ? Integer.valueOf((int) Double.parseDouble(str2)) : Integer.valueOf(Integer.parseInt(str2));
        }
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Integer");
    }

    public JSONArray getJSONArray(String str) {
        Object obj = this.map.get(str);
        if (obj == null || (obj instanceof JSONArray)) {
            return (JSONArray) obj;
        }
        if (!(obj instanceof String)) {
            return obj instanceof List ? new JSONArray((List) obj) : AbstractC3746g.parseArray(AbstractC3746g.toJSONString(obj));
        }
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

    public JSONObject getJSONObject(String str) {
        Object obj = this.map.get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.isEmpty() || "null".equalsIgnoreCase(str2)) {
                return null;
            }
            JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str2);
            if (objectReader == null) {
                objectReader = jSONReaderM9991A1.m10028B0(JSONObject.class);
            }
            return objectReader.mo9758e(jSONReaderM9991A1, null, null, 0L);
        }
        if (obj instanceof Map) {
            return new JSONObject((Map<String, Object>) obj);
        }
        if (obj == null) {
            return null;
        }
        InterfaceC41010o2 interfaceC41010o2M166026g = C3885l.m10615s().m166026g(obj.getClass());
        if (interfaceC41010o2M166026g instanceof C41018p2) {
            return new JSONObject(((C41018p2) interfaceC41010o2M166026g).m166131d(obj));
        }
        return null;
    }

    public Long getLong(String str) {
        Object obj = this.map.get(str);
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
            return str2.indexOf(46) != -1 ? Long.valueOf((long) Double.parseDouble(str2)) : Long.valueOf(Long.parseLong(str2));
        }
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Long");
    }

    public long getLongValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to long value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Class<T> cls, Feature... featureArr) {
        T t11 = (T) this.map.get(str);
        if (t11 == 0) {
            return null;
        }
        if (cls == Object.class && (t11 instanceof JSONObject)) {
            return t11;
        }
        if (cls != Object.class && cls.isInstance(t11)) {
            return t11;
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Function functionM10678s = objectReaderProviderM10613q.m10678s(t11.getClass(), cls);
        if (functionM10678s != null) {
            return (T) functionM10678s.apply(t11);
        }
        if (t11 instanceof String) {
            String str2 = (String) t11;
            if (str2.isEmpty() || "null".equals(str2)) {
                return null;
            }
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(AbstractC3746g.toJSONString(t11), AbstractC3746g.createReadContext(C3885l.m10613q(), AbstractC3746g.DEFAULT_PARSER_FEATURE, featureArr));
        InterfaceC4144u3 interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(cls, jSONReaderM9994D1.m10153t0().m10194t(JSONReader.Feature.FieldBased));
        String str3 = AbstractC3746g.DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str3)) {
            jSONReaderM9994D1.m10153t0().m10196v(str3);
        }
        return (T) interfaceC4144u3M10676q.mo9758e(jSONReaderM9994D1, null, null, 0L);
    }

    public Short getShort(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to Short");
    }

    public short getShortValue(String str) {
        Object obj = this.map.get(str);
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
        throw new com.alibaba.fastjson2.JSONException("Can not cast '" + obj.getClass() + "' to short value");
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public Object put(String str, Object obj) {
        return this.map.put(str, obj);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        this.map.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.map.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // com.alibaba.fastjson.AbstractC3746g
    public <T> T toJavaObject(Type type) {
        return type instanceof Class ? (T) C3885l.m10613q().m10675p(type).mo9767s(this, 0L) : (T) C3853d.m10496l0(C3853d.m10462Z0(this), type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.util.InterfaceC4277v0
    public <T> T unwrap(Class<T> cls) {
        return cls == Map.class ? (T) this.map : this;
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.map.values();
    }

    public boolean getBooleanValue(String str) {
        Boolean boolM11201q = C4271s0.m11201q(get(str));
        if (boolM11201q == null) {
            return false;
        }
        return boolM11201q.booleanValue();
    }

    public byte[] getBytes(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return C41261c.m166974c((String) obj);
        }
        throw new JSONException("can not cast to byte[], value : " + obj);
    }

    public Date getDate(String str) {
        return C4271s0.m11205u(get(str));
    }

    public java.sql.Date getSqlDate(String str) {
        return (java.sql.Date) C4271s0.m11186b(get(str), java.sql.Date.class, C3885l.m10613q());
    }

    public String getString(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public Timestamp getTimestamp(String str) {
        return (Timestamp) C4271s0.m11186b(get(str), Timestamp.class, C3885l.m10613q());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String strName;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length;
        Class<?> cls = Void.TYPE;
        String strName2 = null;
        if (length == 1) {
            if ("equals".equals(method.getName())) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() == cls) {
                InterfaceC37587b interfaceC37587b = (InterfaceC37587b) method.getAnnotation(InterfaceC37587b.class);
                if (interfaceC37587b != null && interfaceC37587b.name().length() != 0) {
                    strName = interfaceC37587b.name();
                } else {
                    strName = null;
                }
                if (strName == null) {
                    String name = method.getName();
                    if (name.startsWith(C40592d.f148097h)) {
                        String strSubstring = name.substring(3);
                        if (strSubstring.length() != 0) {
                            strName = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
                        } else {
                            throw new com.alibaba.fastjson2.JSONException("illegal setter");
                        }
                    } else {
                        throw new com.alibaba.fastjson2.JSONException("illegal setter");
                    }
                }
                this.map.put(strName, objArr[0]);
                return null;
            }
            throw new com.alibaba.fastjson2.JSONException("illegal setter");
        }
        if (parameterTypes.length == 0) {
            if (method.getReturnType() != cls) {
                InterfaceC37587b interfaceC37587b2 = (InterfaceC37587b) method.getAnnotation(InterfaceC37587b.class);
                if (interfaceC37587b2 != null && interfaceC37587b2.name().length() != 0) {
                    strName2 = interfaceC37587b2.name();
                }
                if (strName2 == null) {
                    String name2 = method.getName();
                    if (name2.startsWith(C40592d.f148095f)) {
                        String strSubstring2 = name2.substring(3);
                        if (strSubstring2.length() != 0) {
                            strName2 = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
                        } else {
                            throw new com.alibaba.fastjson2.JSONException("illegal getter");
                        }
                    } else if (name2.startsWith("is")) {
                        String strSubstring3 = name2.substring(2);
                        if (strSubstring3.length() != 0) {
                            strName2 = Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1);
                        } else {
                            throw new com.alibaba.fastjson2.JSONException("illegal getter");
                        }
                    } else {
                        if (name2.startsWith("hashCode")) {
                            return Integer.valueOf(hashCode());
                        }
                        if (name2.startsWith("toString")) {
                            return toString();
                        }
                        throw new com.alibaba.fastjson2.JSONException("illegal getter");
                    }
                }
                return C41263e.m167011d(this.map.get(strName2), method.getGenericReturnType(), C37835j.m155628m());
            }
            throw new com.alibaba.fastjson2.JSONException("illegal getter");
        }
        throw new UnsupportedOperationException(method.toGenericString());
    }

    public JSONObject(boolean z11) {
        this(16, z11);
    }

    public JSONObject(int i11) {
        this(i11, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson.AbstractC3746g
    public <T> T toJavaObject(Class<T> cls) {
        return (cls != Map.class && (cls != Object.class || containsKey(AbstractC3746g.DEFAULT_TYPE_KEY)) && !cls.isInstance(this)) ? (T) C3885l.m10613q().m10675p(cls).mo9767s(this, 0L) : this;
    }

    public JSONObject(int i11, boolean z11) {
        if (z11) {
            this.map = new LinkedHashMap(i11);
        } else {
            this.map = new HashMap(i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T toJavaObject(Class<T> cls, C37835j c37835j, int i11) {
        return (cls != Map.class && (cls != Object.class || containsKey(AbstractC3746g.DEFAULT_TYPE_KEY))) ? (T) C41263e.m167022o(this, cls, c37835j) : this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, C3753n c3753n) {
        Class cls;
        T t11 = (T) this.map.get(str);
        if (c3753n != null) {
            Type typeM9833a = c3753n.m9833a();
            if (!(typeM9833a instanceof Class) || (cls = (Class) typeM9833a) == Object.class || !cls.isInstance(t11)) {
                ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
                Function functionM10678s = objectReaderProviderM10613q.m10678s(t11.getClass(), typeM9833a);
                if (functionM10678s != null) {
                    return (T) functionM10678s.apply(t11);
                }
                if (t11 instanceof String) {
                    String str2 = (String) t11;
                    if (str2.isEmpty() || "null".equals(str2)) {
                        return null;
                    }
                }
                String jSONString = AbstractC3746g.toJSONString(t11);
                InterfaceC4144u3 interfaceC4144u3M10675p = objectReaderProviderM10613q.m10675p(typeM9833a);
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(jSONString);
                String str3 = AbstractC3746g.DEFFAULT_DATE_FORMAT;
                if (!"yyyy-MM-dd HH:mm:ss".equals(str3)) {
                    jSONReaderM9991A1.m10153t0().m10196v(str3);
                }
                return (T) interfaceC4144u3M10675p.mo9758e(jSONReaderM9991A1, null, null, 0L);
            }
        }
        return t11;
    }

    public <T> T getObject(String str, Type type) {
        return (T) getObject(str, type, new Feature[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(String str, Type type, Feature... featureArr) {
        Class cls;
        T t11 = (T) this.map.get(str);
        if (t11 == 0) {
            return null;
        }
        if ((type instanceof Class) && (cls = (Class) type) != Object.class && cls.isInstance(t11)) {
            return t11;
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Function functionM10678s = objectReaderProviderM10613q.m10678s(t11.getClass(), type);
        if (functionM10678s != null) {
            return (T) functionM10678s.apply(t11);
        }
        if ((t11 instanceof String) && ((String) t11).isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(AbstractC3746g.toJSONString(t11), AbstractC3746g.createReadContext(C3885l.m10613q(), AbstractC3746g.DEFAULT_PARSER_FEATURE, featureArr));
        InterfaceC4144u3 interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(type, jSONReaderM9994D1.m10153t0().m10194t(JSONReader.Feature.FieldBased));
        String str2 = AbstractC3746g.DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str2)) {
            jSONReaderM9994D1.m10153t0().m10196v(str2);
        }
        return (T) interfaceC4144u3M10676q.mo9758e(jSONReaderM9994D1, null, null, 0L);
    }
}
