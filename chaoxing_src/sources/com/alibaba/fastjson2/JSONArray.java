package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4103q6;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONArray extends ArrayList<Object> {
    static InterfaceC41010o2<JSONArray> arrayWriter = null;
    private static final long serialVersionUID = 1;

    public JSONArray() {
    }

    /* renamed from: of */
    public static JSONArray m9909of(Object... objArr) {
        return new JSONArray(objArr);
    }

    public JSONArray fluentRemove(int i11) {
        remove(i11);
        return this;
    }

    public <T> T getObject(int i11, Type type, JSONReader.Feature... featureArr) {
        T t11 = (T) get(i11);
        if (t11 == null) {
            return null;
        }
        Class<?> cls = t11.getClass();
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Function functionM10678s = objectReaderProviderM10613q.m10678s(cls, type);
        if (functionM10678s != null) {
            return (T) functionM10678s.apply(t11);
        }
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
        }
        if (t11 instanceof Map) {
            return (T) objectReaderProviderM10613q.m10676q(type, z11).mo9767s((Map) t11, j11);
        }
        if (t11 instanceof Collection) {
            return (T) objectReaderProviderM10613q.m10676q(type, z11).mo9764p((Collection) t11);
        }
        Class<?> clsM11195k = C4271s0.m11195k(type);
        if (clsM11195k.isInstance(t11)) {
            return t11;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(C3853d.m10462Z0(t11));
        jSONReaderM9991A1.f7643a.m10178d(featureArr);
        return (T) objectReaderProviderM10613q.m10676q(clsM11195k, z11).mo9758e(jSONReaderM9991A1, null, null, 0L);
    }

    /* renamed from: to */
    public <T> T m9911to(Type type) {
        return type == String.class ? (T) toString() : (T) C3885l.m10613q().m10675p(type).mo9764p(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T[] toArray(Class<T> cls, JSONReader.Feature... featureArr) {
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        InterfaceC4144u3 interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(cls, z11);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, size()));
        for (int i11 = 0; i11 < size(); i11++) {
            Object objMo9767s = get(i11);
            if ((objMo9767s instanceof JSONObject) || (objMo9767s instanceof Map)) {
                objMo9767s = interfaceC4144u3M10676q.mo9767s((Map) objMo9767s, j11);
            } else {
                if (objMo9767s != null && !cls.isInstance(objMo9767s)) {
                    Class<?> cls2 = objMo9767s.getClass();
                    Function functionM10678s = objectReaderProviderM10613q.m10678s(cls2, cls);
                    if (functionM10678s == null) {
                        throw new JSONException(cls2 + " cannot be converted to " + cls);
                    }
                    tArr[i11] = functionM10678s.apply(objMo9767s);
                }
            }
            tArr[i11] = objMo9767s;
        }
        return tArr;
    }

    public String toJSONString(JSONWriter.Feature... featureArr) {
        return toString(featureArr);
    }

    public <T> List<T> toList(Class<T> cls, JSONReader.Feature... featureArr) {
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        InterfaceC4144u3 interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(cls, z11);
        ArrayList arrayList = new ArrayList(size());
        for (int i11 = 0; i11 < size(); i11++) {
            Object objMo9767s = get(i11);
            if ((objMo9767s instanceof JSONObject) || (objMo9767s instanceof Map)) {
                objMo9767s = interfaceC4144u3M10676q.mo9767s((Map) objMo9767s, j11);
            } else {
                if (objMo9767s != null && !cls.isInstance(objMo9767s)) {
                    Class<?> cls2 = objMo9767s.getClass();
                    Function functionM10678s = objectReaderProviderM10613q.m10678s(cls2, cls);
                    if (functionM10678s == null) {
                        throw new JSONException(cls2 + " cannot be converted to " + cls);
                    }
                    arrayList.add(functionM10678s.apply(objMo9767s));
                }
            }
            arrayList.add(objMo9767s);
        }
        return arrayList;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        JSONWriter jSONWriterM10206K0 = JSONWriter.m10206K0();
        try {
            jSONWriterM10206K0.m10266c1(this);
            jSONWriterM10206K0.mo10283i1(this);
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

    public JSONArray(int i11) {
        super(i11);
    }

    /* renamed from: of */
    public static JSONArray m9906of(Object obj) {
        JSONArray jSONArray = new JSONArray(1);
        jSONArray.add(obj);
        return jSONArray;
    }

    public static String toJSONString(Object obj, JSONWriter.Feature... featureArr) {
        return C3853d.m10480f1(obj, featureArr);
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return new JSONArray(this);
    }

    public JSONArray fluentRemove(Object obj) {
        remove(obj);
        return this;
    }

    public JSONArray(Collection<?> collection) {
        super(collection);
    }

    public static JSONArray parse(String str, JSONReader.Feature... featureArr) {
        return C3853d.m10523z(str, featureArr);
    }

    public static JSONArray parseArray(String str, JSONReader.Feature... featureArr) {
        return C3853d.m10523z(str, featureArr);
    }

    public JSONArray fluentAdd(Object obj) {
        add(obj);
        return this;
    }

    public JSONArray fluentAddAll(Collection<?> collection) {
        addAll(collection);
        return this;
    }

    public JSONArray fluentClear() {
        clear();
        return this;
    }

    public JSONArray fluentRemoveAll(Collection<?> collection) {
        removeAll(collection);
        return this;
    }

    public JSONArray fluentSet(int i11, Object obj) {
        set(i11, obj);
        return this;
    }

    public BigDecimal getBigDecimal(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return new BigDecimal(str);
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return BigDecimal.ONE;
            }
            return BigDecimal.ZERO;
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to BigDecimal");
    }

    public BigInteger getBigInteger(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if (obj instanceof BigInteger) {
                return (BigInteger) obj;
            }
            if (obj instanceof BigDecimal) {
                return ((BigDecimal) obj).toBigInteger();
            }
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return new BigInteger(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to BigInteger");
    }

    public Boolean getBoolean(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            if (C40111a.f146200j.equalsIgnoreCase(str) || "1".equals(str)) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Boolean");
    }

    public boolean getBooleanValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            if (((Number) obj).intValue() != 1) {
                return false;
            }
            return true;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!C40111a.f146200j.equalsIgnoreCase(str) && !"1".equals(str)) {
                return false;
            }
            return true;
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to boolean value");
    }

    public Byte getByte(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Byte");
    }

    public byte getByteValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return (byte) 0;
            }
            return Byte.parseByte(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to byte value");
    }

    public Date getDate(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue == 0) {
                return null;
            }
            return new Date(jLongValue);
        }
        return C4271s0.m11205u(obj);
    }

    public Double getDouble(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Double");
    }

    public double getDoubleValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to double value");
    }

    public Float getFloat(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Float");
    }

    public float getFloatValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return 0.0f;
            }
            return Float.parseFloat(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to float value");
    }

    public Instant getInstant(int i11) {
        Object obj = get(i11);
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

    public int getIntValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return 0;
            }
            return Integer.parseInt(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to int value");
    }

    public Integer getInteger(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Integer");
    }

    public JSONArray getJSONArray(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return C3885l.f7881J.mo9758e(JSONReader.m9991A1(str), null, null, 0L);
        }
        if (obj instanceof Collection) {
            return new JSONArray((Collection<?>) obj);
        }
        if (obj instanceof Object[]) {
            return m9909of((Object[]) obj);
        }
        if (!obj.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(obj);
        JSONArray jSONArray = new JSONArray(length);
        for (int i12 = 0; i12 < length; i12++) {
            jSONArray.add(Array.get(obj, i12));
        }
        return jSONArray;
    }

    public JSONObject getJSONObject(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return C3885l.f7882K.mo9758e(JSONReader.m9991A1(str), null, null, 0L);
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

    public Long getLong(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Long.valueOf(Long.parseLong(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Long");
    }

    public long getLongValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to long value");
    }

    public Short getShort(int i11) {
        Object obj = get(i11);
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
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to Short");
    }

    public short getShortValue(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return (short) 0;
            }
            return Short.parseShort(str);
        }
        throw new JSONException("Can not cast '" + obj.getClass() + "' to short value");
    }

    public String getString(int i11) {
        Object obj = get(i11);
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

    public boolean isValid(JSONSchema jSONSchema) {
        return jSONSchema.mo11011I(this).m139048b();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i11, Object obj) {
        int size = super.size();
        if (i11 < 0) {
            int i12 = i11 + size;
            if (i12 < 0) {
                super.add(0, obj);
                return null;
            }
            return super.set(i12, obj);
        }
        if (i11 < size) {
            return super.set(i11, obj);
        }
        if (i11 < size + 4096) {
            while (true) {
                int i13 = i11 - 1;
                if (i11 == size) {
                    break;
                }
                super.add(null);
                i11 = i13;
            }
            super.add(obj);
        }
        return null;
    }

    public byte[] toJSONBBytes(JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10212Q0 = JSONWriter.m10212Q0(featureArr);
        try {
            jSONWriterM10212Q0.m10266c1(this);
            jSONWriterM10212Q0.mo10283i1(this);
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

    public <T> List<T> toJavaList(Class<T> cls, JSONReader.Feature... featureArr) {
        return toList(cls, featureArr);
    }

    @Deprecated
    public <T> T toJavaObject(Type type) {
        return (T) m9911to(type);
    }

    public JSONArray(Object... objArr) {
        super(objArr.length);
        for (Object obj : objArr) {
            super.add(obj);
        }
    }

    /* renamed from: of */
    public static JSONArray m9907of(Object obj, Object obj2) {
        JSONArray jSONArray = new JSONArray(2);
        jSONArray.add(obj);
        jSONArray.add(obj2);
        return jSONArray;
    }

    /* renamed from: to */
    public <T> T m9910to(Class<T> cls) {
        if (cls == String.class) {
            return (T) toString();
        }
        return (T) C3885l.m10613q().m10675p(cls).mo9764p(this);
    }

    /* renamed from: of */
    public static JSONArray m9908of(Object obj, Object obj2, Object obj3) {
        JSONArray jSONArray = new JSONArray(3);
        jSONArray.add(obj);
        jSONArray.add(obj2);
        jSONArray.add(obj3);
        return jSONArray;
    }

    public String toString(JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            if ((jSONWriterM10209N0.f7694a.f7718k & JSONObject.NONE_DIRECT_FEATURES) == 0) {
                jSONWriterM10209N0.mo10283i1(this);
            } else {
                jSONWriterM10209N0.m10266c1(this);
                if (arrayWriter == null) {
                    arrayWriter = jSONWriterM10209N0.m10293m0(JSONArray.class, JSONArray.class);
                }
                arrayWriter.mo9787c(jSONWriterM10209N0, this, null, null, 0L);
            }
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 == null) {
                throw th2;
            }
            try {
                jSONWriterM10209N0.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getObject(int i11, Class<T> cls, JSONReader.Feature... featureArr) throws Throwable {
        T t11 = (T) get(i11);
        InterfaceC4144u3 interfaceC4144u3M10676q = null;
        if (t11 == 0) {
            return null;
        }
        Class<?> cls2 = t11.getClass();
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Function functionM10678s = objectReaderProviderM10613q.m10678s(cls2, cls);
        if (functionM10678s != null) {
            return (T) functionM10678s.apply(t11);
        }
        long j11 = 0;
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONReader.Feature.FieldBased) {
                z11 = true;
            }
        }
        if (t11 instanceof Map) {
            return (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9767s((Map) t11, j11);
        }
        if (t11 instanceof Collection) {
            return (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9764p((Collection) t11);
        }
        Class<?> clsM11195k = C4271s0.m11195k(cls);
        if (clsM11195k.isInstance(t11)) {
            return t11;
        }
        if (t11 instanceof String) {
            String str = (String) t11;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            if (clsM11195k.isEnum()) {
                interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(clsM11195k, z11);
                if (interfaceC4144u3M10676q instanceof C4103q6) {
                    return (T) ((C4103q6) interfaceC4144u3M10676q).m10964c(C4279x.m11246a(str));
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

    public <T> T getObject(int i11, Function<JSONObject, T> function) {
        JSONObject jSONObject = getJSONObject(i11);
        if (jSONObject == null) {
            return null;
        }
        return (T) function.apply(jSONObject);
    }
}
