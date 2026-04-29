package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4271s0;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.function.Function;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p1069x0.C41263e;
import p772n0.C37835j;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONArray extends AbstractC3746g implements List, Serializable, Cloneable {
    static InterfaceC4144u3<JSONArray> arrayReader;
    static InterfaceC4144u3<JSONObject> objectReader;
    protected transient Type componentType;
    private List list;
    protected transient Object relatedArray;

    public JSONArray() {
        this.list = new com.alibaba.fastjson2.JSONArray();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.list.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return this.list.addAll(collection);
    }

    public JSONArray fluentRemove(int i11) {
        this.list.remove(i11);
        return this;
    }

    public <T> T getObject(int i11, Type type) {
        Object obj = this.list.get(i11);
        return type instanceof Class ? (T) C4271s0.m11185a(obj, (Class) type) : (T) AbstractC3746g.parseObject(AbstractC3746g.toJSONString(obj), type, new Feature[0]);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.list.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.list.remove(obj);
    }

    @Override // java.util.List
    public Object set(int i11, Object obj) {
        if (i11 == -1) {
            this.list.add(obj);
            return null;
        }
        if (this.list.size() > i11) {
            return this.list.set(i11, obj);
        }
        for (int size = this.list.size(); size < i11; size++) {
            this.list.add(null);
        }
        this.list.add(obj);
        return null;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.list.toArray();
    }

    @Override // com.alibaba.fastjson.AbstractC3746g
    public <T> T toJavaObject(Class<T> cls) {
        return (T) C3885l.m10613q().m10675p(cls).mo9764p(this);
    }

    @Override // java.util.List
    public void add(int i11, Object obj) {
        this.list.add(i11, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection collection) {
        return this.list.addAll(i11, collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.list.clear();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public JSONArray m170480clone() {
        return new JSONArray(new ArrayList(this.list));
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.list.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.list.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj instanceof JSONArray ? this.list.equals(((JSONArray) obj).list) : this.list.equals(obj);
    }

    public JSONArray fluentAdd(Object obj) {
        this.list.add(obj);
        return this;
    }

    public JSONArray fluentAddAll(Collection<?> collection) {
        this.list.addAll(collection);
        return this;
    }

    public JSONArray fluentClear() {
        this.list.clear();
        return this;
    }

    public JSONArray fluentRemove(Object obj) {
        this.list.remove(obj);
        return this;
    }

    public JSONArray fluentRemoveAll(Collection<?> collection) {
        this.list.removeAll(collection);
        return this;
    }

    @Override // java.util.List
    public Object get(int i11) {
        return this.list.get(i11);
    }

    public BigInteger getBigInteger(int i11) {
        Object obj = this.list.get(i11);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return obj instanceof BigInteger ? (BigInteger) obj : obj instanceof BigDecimal ? ((BigDecimal) obj).toBigInteger() : BigInteger.valueOf(((Number) obj).longValue());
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

    public byte getByteValue(int i11) {
        Object obj = this.list.get(i11);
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

    @Deprecated
    public Type getComponentType() {
        return this.componentType;
    }

    public double getDoubleValue(int i11) {
        Object obj = this.list.get(i11);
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

    public float getFloatValue(int i11) {
        Object obj = this.list.get(i11);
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

    public Long getLong(int i11) {
        Object obj = this.list.get(i11);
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

    @Deprecated
    public Object getRelatedArray() {
        return this.relatedArray;
    }

    public short getShortValue(int i11) {
        Object obj = this.list.get(i11);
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
        Object obj = this.list.get(i11);
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? (String) obj : C3853d.m10462Z0(obj);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.list.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.list.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.list.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.list.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i11) {
        return this.list.listIterator(i11);
    }

    @Override // java.util.List
    public Object remove(int i11) {
        return this.list.remove(i11);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.list.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.list.retainAll(collection);
    }

    @Deprecated
    public void setComponentType(Type type) {
        this.componentType = type;
    }

    @Deprecated
    public void setRelatedArray(Object obj) {
        this.relatedArray = obj;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.list.size();
    }

    @Override // java.util.List
    public List subList(int i11, int i12) {
        return this.list.subList(i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.list.toArray(objArr);
    }

    public <T> List<T> toJavaList(Class<T> cls) {
        ArrayList arrayList = new ArrayList(size());
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        InterfaceC4144u3 interfaceC4144u3M10675p = objectReaderProviderM10613q.m10675p(cls);
        Iterator it = iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof Map) {
                arrayList.add(interfaceC4144u3M10675p.mo9767s((Map) next, 0L));
            } else if (next == null || next.getClass() == cls) {
                arrayList.add(next);
            } else {
                Function functionM10678s = objectReaderProviderM10613q.m10678s(next.getClass(), cls);
                if (functionM10678s == null) {
                    throw new com.alibaba.fastjson2.JSONException(next.getClass() + " cannot be converted to " + cls);
                }
                arrayList.add(functionM10678s.apply(next));
            }
        }
        return arrayList;
    }

    public JSONArray(List list) {
        new com.alibaba.fastjson2.JSONArray();
        this.list = list;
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
        throw new JSONException("Can not cast '" + obj.getClass() + "' to BigDecimal");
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
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
            if (arrayReader == null) {
                arrayReader = jSONReaderM9991A1.m10028B0(JSONArray.class);
            }
            return arrayReader.mo9758e(jSONReaderM9991A1, null, null, 0L);
        }
        if (!(obj instanceof List)) {
            return null;
        }
        return new JSONArray((List) obj);
    }

    public JSONObject getJSONObject(int i11) {
        Object obj = get(i11);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                return null;
            }
            JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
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
        if (!(interfaceC41010o2M166026g instanceof C41018p2)) {
            return null;
        }
        return new JSONObject(((C41018p2) interfaceC41010o2M166026g).m166131d(obj));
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

    public java.sql.Date getSqlDate(int i11) {
        return (java.sql.Date) C4271s0.m11185a(get(i11), java.sql.Date.class);
    }

    public Timestamp getTimestamp(int i11) {
        return (Timestamp) C4271s0.m11185a(get(i11), Timestamp.class);
    }

    public String toString() {
        return AbstractC3746g.toJSONString(this);
    }

    @Override // com.alibaba.fastjson.AbstractC3746g
    public <T> T toJavaObject(Type type) {
        return (T) C41263e.m167011d(this, type, C37835j.m155628m());
    }

    public JSONArray(int i11) {
        this.list = new com.alibaba.fastjson2.JSONArray();
        this.list = new ArrayList(i11);
    }

    public <T> T getObject(int i11, Class<T> cls) {
        T t11 = (T) this.list.get(i11);
        if (t11 == null) {
            return null;
        }
        if (cls.isInstance(t11)) {
            return t11;
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Function functionM10678s = objectReaderProviderM10613q.m10678s(t11.getClass(), cls);
        if (functionM10678s != null) {
            return (T) functionM10678s.apply(t11);
        }
        String jSONString = AbstractC3746g.toJSONString(t11);
        InterfaceC4144u3 interfaceC4144u3M10675p = objectReaderProviderM10613q.m10675p(cls);
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(jSONString);
        String str = AbstractC3746g.DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str)) {
            jSONReaderM9991A1.m10153t0().m10196v(str);
        }
        return (T) interfaceC4144u3M10675p.mo9758e(jSONReaderM9991A1, null, null, 0L);
    }
}
