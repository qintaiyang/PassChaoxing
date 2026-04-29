package org.json;

import androidx.activity.C0264s;
import com.alibaba.android.arouter.utils.C3734b;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.C36700v0;
import p951t.C40111a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JSONObject {
    public static final Object NULL = new Null();
    private Map map;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Null {
        private Null() {
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return "null";
        }

        public final Object clone() {
            return this;
        }
    }

    public JSONObject() {
        this.map = new HashMap();
    }

    public static String[] getNames(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length == 0) {
            return null;
        }
        Iterator itKeys = jSONObject.keys();
        String[] strArr = new String[length];
        int i11 = 0;
        while (itKeys.hasNext()) {
            strArr[i11] = (String) itKeys.next();
            i11++;
        }
        return strArr;
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof JSONString)) {
            return obj instanceof Number ? numberToString((Number) obj) : ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) ? obj.toString() : obj instanceof Map ? new JSONObject((Map) obj).toString() : obj instanceof Collection ? new JSONArray((Collection) obj).toString() : obj.getClass().isArray() ? new JSONArray(obj).toString() : quote(obj.toString());
        }
        try {
            String jSONString = ((JSONString) obj).toJSONString();
            if (C0264s.m968a(jSONString)) {
                return jSONString;
            }
            throw new JSONException("Bad value from toJSONString: " + ((Object) jSONString));
        } catch (Exception e11) {
            throw new JSONException(e11);
        }
    }

    public boolean optBoolean(String str) {
        return optBoolean(str, false);
    }

    public double optDouble(String str) {
        return optDouble(str, Double.NaN);
    }

    public int optInt(String str) {
        return optInt(str, 0);
    }

    public long optLong(String str) {
        return optLong(str, 0L);
    }

    public String optString(String str) {
        return optString(str, "");
    }

    public JSONObject put(String str, Collection collection) throws JSONException {
        put(str, new JSONArray(collection));
        return this;
    }

    public String toString() {
        try {
            Iterator itKeys = keys();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itKeys.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = itKeys.next();
                stringBuffer.append(quote(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(valueToString(this.map.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String numberToString(Number number) throws JSONException {
        if (number == null) {
            throw new JSONException("Null pointer");
        }
        testValidity(number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(C3734b.f7400h) ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String quote(String str) {
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(C36700v0.f136558b);
        int i11 = 0;
        char c11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\f') {
                stringBuffer.append("\\f");
            } else if (cCharAt == '\r') {
                stringBuffer.append("\\r");
            } else if (cCharAt == '\"') {
                stringBuffer.append('\\');
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '/') {
                if (c11 == '<') {
                    stringBuffer.append('\\');
                }
                stringBuffer.append(cCharAt);
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        stringBuffer.append("\\b");
                        break;
                    case '\t':
                        stringBuffer.append("\\t");
                        break;
                    case '\n':
                        stringBuffer.append("\\n");
                        break;
                    default:
                        if (cCharAt >= ' ' && ((cCharAt < 128 || cCharAt >= 160) && (cCharAt < 8192 || cCharAt >= 8448))) {
                            stringBuffer.append(cCharAt);
                            break;
                        } else {
                            stringBuffer.append("\\u" + ("000" + Integer.toHexString(cCharAt)).substring(r4.length() - 4));
                            break;
                        }
                }
            }
            i11++;
            c11 = cCharAt;
        }
        stringBuffer.append(C36700v0.f136558b);
        return stringBuffer.toString();
    }

    public static Object stringToValue(String str) {
        if (!str.equals("")) {
            if (str.equalsIgnoreCase(C40111a.f146200j)) {
                return Boolean.TRUE;
            }
            if (str.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            }
            if (str.equalsIgnoreCase("null")) {
                return NULL;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == '-' || cCharAt == '+') {
                if (cCharAt == '0') {
                    try {
                        return (str.length() <= 2 || !(str.charAt(1) == 'x' || str.charAt(1) == 'X')) ? new Integer(Integer.parseInt(str, 8)) : new Integer(Integer.parseInt(str.substring(2), 16));
                    } catch (Exception unused) {
                    }
                }
                try {
                    try {
                        try {
                            return new Integer(str);
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                        return new Double(str);
                    }
                } catch (Exception unused4) {
                    return new Long(str);
                }
            }
        }
        return str;
    }

    public static void testValidity(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                if (d11.isInfinite() || d11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f11 = (Float) obj;
                if (f11.isInfinite() || f11.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    public boolean has(String str) {
        return this.map.containsKey(str);
    }

    public boolean isNull(String str) {
        return NULL.equals(opt(str));
    }

    public Iterator keys() {
        return this.map.keySet().iterator();
    }

    public int length() {
        return this.map.size();
    }

    public JSONArray names() {
        JSONArray jSONArray = new JSONArray();
        Iterator itKeys = keys();
        while (itKeys.hasNext()) {
            jSONArray.put(itKeys.next());
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    public Object opt(String str) {
        if (str == null) {
            return null;
        }
        return this.map.get(str);
    }

    public boolean optBoolean(String str, boolean z11) {
        try {
            return getBoolean(str);
        } catch (Exception unused) {
            return z11;
        }
    }

    public double optDouble(String str, double d11) {
        try {
            Object objOpt = opt(str);
            return objOpt instanceof Number ? ((Number) objOpt).doubleValue() : new Double((String) objOpt).doubleValue();
        } catch (Exception unused) {
            return d11;
        }
    }

    public int optInt(String str, int i11) {
        try {
            return getInt(str);
        } catch (Exception unused) {
            return i11;
        }
    }

    public long optLong(String str, long j11) {
        try {
            return getLong(str);
        } catch (Exception unused) {
            return j11;
        }
    }

    public String optString(String str, String str2) {
        Object objOpt = opt(str);
        return objOpt != null ? objOpt.toString() : str2;
    }

    public JSONObject put(String str, boolean z11) throws JSONException {
        put(str, z11 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public JSONObject putOnce(String str, Object obj) throws JSONException {
        if (str == null || obj == null) {
            return this;
        }
        if (opt(str) == null) {
            put(str, obj);
            return this;
        }
        throw new JSONException("Duplicate key \"" + str + "\"");
    }

    public JSONObject putOpt(String str, Object obj) throws JSONException {
        if (str != null && obj != null) {
            put(str, obj);
        }
        return this;
    }

    public Object remove(String str) {
        return this.map.remove(str);
    }

    public Iterator sortedKeys() {
        return new TreeSet(this.map.keySet()).iterator();
    }

    public JSONArray toJSONArray(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            jSONArray2.put(opt(jSONArray.getString(i11)));
        }
        return jSONArray2;
    }

    public JSONObject(JSONObject jSONObject, String[] strArr) throws JSONException {
        this();
        for (String str : strArr) {
            putOnce(str, jSONObject.opt(str));
        }
    }

    public static String doubleToString(double d11) {
        if (!Double.isInfinite(d11) && !Double.isNaN(d11)) {
            String string = Double.toString(d11);
            if (string.indexOf(46) > 0 && string.indexOf(101) < 0 && string.indexOf(69) < 0) {
                while (string.endsWith("0")) {
                    string = string.substring(0, string.length() - 1);
                }
                if (string.endsWith(C3734b.f7400h)) {
                    return string.substring(0, string.length() - 1);
                }
                return string;
            }
            return string;
        }
        return "null";
    }

    private boolean isStandardProperty(Class cls) {
        if (!cls.isPrimitive() && !cls.isAssignableFrom(Byte.class) && !cls.isAssignableFrom(Short.class) && !cls.isAssignableFrom(Integer.class) && !cls.isAssignableFrom(Long.class) && !cls.isAssignableFrom(Float.class) && !cls.isAssignableFrom(Double.class) && !cls.isAssignableFrom(Character.class) && !cls.isAssignableFrom(String.class) && !cls.isAssignableFrom(Boolean.class)) {
            return false;
        }
        return true;
    }

    private void populateInternalMap(Object obj, boolean z11) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods;
        Class<?> cls = obj.getClass();
        if (cls.getClassLoader() == null) {
            z11 = false;
        }
        if (z11) {
            declaredMethods = cls.getMethods();
        } else {
            declaredMethods = cls.getDeclaredMethods();
        }
        for (Method method : declaredMethods) {
            try {
                String name = method.getName();
                String strSubstring = "";
                if (name.startsWith(C40592d.f148095f)) {
                    strSubstring = name.substring(3);
                } else if (name.startsWith("is")) {
                    strSubstring = name.substring(2);
                }
                if (strSubstring.length() > 0 && Character.isUpperCase(strSubstring.charAt(0)) && method.getParameterTypes().length == 0) {
                    if (strSubstring.length() == 1) {
                        strSubstring = strSubstring.toLowerCase();
                    } else if (!Character.isUpperCase(strSubstring.charAt(1))) {
                        strSubstring = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                    }
                    Object objInvoke = method.invoke(obj, null);
                    if (objInvoke == null) {
                        this.map.put(strSubstring, NULL);
                    } else if (objInvoke.getClass().isArray()) {
                        this.map.put(strSubstring, new JSONArray(objInvoke, z11));
                    } else if (objInvoke instanceof Collection) {
                        this.map.put(strSubstring, new JSONArray((Collection) objInvoke, z11));
                    } else if (objInvoke instanceof Map) {
                        this.map.put(strSubstring, new JSONObject((Map) objInvoke, z11));
                    } else if (isStandardProperty(objInvoke.getClass())) {
                        this.map.put(strSubstring, objInvoke);
                    } else if (!objInvoke.getClass().getPackage().getName().startsWith("java") && objInvoke.getClass().getClassLoader() != null) {
                        this.map.put(strSubstring, new JSONObject(objInvoke, z11));
                    } else {
                        this.map.put(strSubstring, objInvoke.toString());
                    }
                }
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    public JSONObject accumulate(String str, Object obj) throws JSONException {
        testValidity(obj);
        Object objOpt = opt(str);
        if (objOpt == null) {
            if (obj instanceof JSONArray) {
                obj = new JSONArray().put(obj);
            }
            put(str, obj);
            return this;
        }
        if (objOpt instanceof JSONArray) {
            ((JSONArray) objOpt).put(obj);
            return this;
        }
        put(str, new JSONArray().put(objOpt).put(obj));
        return this;
    }

    public JSONObject append(String str, Object obj) throws JSONException {
        testValidity(obj);
        Object objOpt = opt(str);
        if (objOpt == null) {
            put(str, new JSONArray().put(obj));
            return this;
        }
        if (objOpt instanceof JSONArray) {
            put(str, ((JSONArray) objOpt).put(obj));
            return this;
        }
        throw new JSONException("JSONObject[" + str + "] is not a JSONArray.");
    }

    public Object get(String str) throws JSONException {
        Object objOpt = opt(str);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] not found.");
    }

    public boolean getBoolean(String str) throws JSONException {
        Object obj = get(str);
        if (!obj.equals(Boolean.FALSE)) {
            boolean z11 = obj instanceof String;
            if (!z11 || !((String) obj).equalsIgnoreCase("false")) {
                if (!obj.equals(Boolean.TRUE)) {
                    if (!z11 || !((String) obj).equalsIgnoreCase(C40111a.f146200j)) {
                        throw new JSONException("JSONObject[" + quote(str) + "] is not a Boolean.");
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public double getDouble(String str) throws JSONException {
        Object obj = get(str);
        try {
            if (obj instanceof Number) {
                return ((Number) obj).doubleValue();
            }
            return Double.valueOf((String) obj).doubleValue();
        } catch (Exception unused) {
            throw new JSONException("JSONObject[" + quote(str) + "] is not a number.");
        }
    }

    public int getInt(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return (int) getDouble(str);
    }

    public JSONArray getJSONArray(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONArray.");
    }

    public JSONObject getJSONObject(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONObject.");
    }

    public long getLong(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        return (long) getDouble(str);
    }

    public String getString(String str) throws JSONException {
        return get(str).toString();
    }

    public JSONArray optJSONArray(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public JSONObject optJSONObject(String str) {
        Object objOpt = opt(str);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public JSONObject put(String str, double d11) throws JSONException {
        put(str, new Double(d11));
        return this;
    }

    public Writer write(Writer writer) throws JSONException, IOException {
        try {
            Iterator itKeys = keys();
            writer.write(123);
            boolean z11 = false;
            while (itKeys.hasNext()) {
                if (z11) {
                    writer.write(44);
                }
                Object next = itKeys.next();
                writer.write(quote(next.toString()));
                writer.write(58);
                Object obj = this.map.get(next);
                if (obj instanceof JSONObject) {
                    ((JSONObject) obj).write(writer);
                } else if (obj instanceof JSONArray) {
                    ((JSONArray) obj).write(writer);
                } else {
                    writer.write(valueToString(obj));
                }
                z11 = true;
            }
            writer.write(125);
            return writer;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONObject put(String str, int i11) throws JSONException {
        put(str, new Integer(i11));
        return this;
    }

    public JSONObject put(String str, long j11) throws JSONException {
        put(str, new Long(j11));
        return this;
    }

    public JSONObject(JSONTokener jSONTokener) throws JSONException {
        this();
        if (jSONTokener.nextClean() != '{') {
            throw jSONTokener.syntaxError("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cNextClean = jSONTokener.nextClean();
            if (cNextClean == 0) {
                throw jSONTokener.syntaxError("A JSONObject text must end with '}'");
            }
            if (cNextClean == '}') {
                return;
            }
            jSONTokener.back();
            String string = jSONTokener.nextValue().toString();
            char cNextClean2 = jSONTokener.nextClean();
            if (cNextClean2 == '=') {
                if (jSONTokener.next() != '>') {
                    jSONTokener.back();
                }
            } else if (cNextClean2 != ':') {
                throw jSONTokener.syntaxError("Expected a ':' after a key");
            }
            putOnce(string, jSONTokener.nextValue());
            char cNextClean3 = jSONTokener.nextClean();
            if (cNextClean3 != ',' && cNextClean3 != ';') {
                if (cNextClean3 != '}') {
                    throw jSONTokener.syntaxError("Expected a ',' or '}'");
                }
                return;
            } else if (jSONTokener.nextClean() == '}') {
                return;
            } else {
                jSONTokener.back();
            }
        }
    }

    public static String[] getNames(Object obj) {
        Field[] fields;
        int length;
        if (obj == null || (length = (fields = obj.getClass().getFields()).length) == 0) {
            return null;
        }
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = fields[i11].getName();
        }
        return strArr;
    }

    public JSONObject put(String str, Map map) throws JSONException {
        put(str, new JSONObject(map));
        return this;
    }

    public JSONObject put(String str, Object obj) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (obj != null) {
            testValidity(obj);
            this.map.put(str, obj);
            return this;
        }
        remove(str);
        return this;
    }

    public String toString(int i11) throws JSONException {
        return toString(i11, 0);
    }

    public String toString(int i11, int i12) throws JSONException {
        int i13;
        int length = length();
        if (length == 0) {
            return "{}";
        }
        Iterator itSortedKeys = sortedKeys();
        StringBuffer stringBuffer = new StringBuffer("{");
        int i14 = i12 + i11;
        if (length == 1) {
            Object next = itSortedKeys.next();
            stringBuffer.append(quote(next.toString()));
            stringBuffer.append(": ");
            stringBuffer.append(valueToString(this.map.get(next), i11, i12));
        } else {
            while (true) {
                i13 = 0;
                if (!itSortedKeys.hasNext()) {
                    break;
                }
                Object next2 = itSortedKeys.next();
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(",\n");
                } else {
                    stringBuffer.append('\n');
                }
                while (i13 < i14) {
                    stringBuffer.append(C34207e.f129636e);
                    i13++;
                }
                stringBuffer.append(quote(next2.toString()));
                stringBuffer.append(": ");
                stringBuffer.append(valueToString(this.map.get(next2), i11, i14));
            }
            if (stringBuffer.length() > 1) {
                stringBuffer.append('\n');
                while (i13 < i12) {
                    stringBuffer.append(C34207e.f129636e);
                    i13++;
                }
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public static String valueToString(Object obj, int i11, int i12) throws JSONException {
        if (obj != null && !obj.equals(null)) {
            try {
                if (obj instanceof JSONString) {
                    String jSONString = ((JSONString) obj).toJSONString();
                    if (C0264s.m968a(jSONString)) {
                        return jSONString;
                    }
                }
            } catch (Exception unused) {
            }
            if (obj instanceof Number) {
                return numberToString((Number) obj);
            }
            if (obj instanceof Boolean) {
                return obj.toString();
            }
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).toString(i11, i12);
            }
            if (obj instanceof JSONArray) {
                return ((JSONArray) obj).toString(i11, i12);
            }
            if (obj instanceof Map) {
                return new JSONObject((Map) obj).toString(i11, i12);
            }
            if (obj instanceof Collection) {
                return new JSONArray((Collection) obj).toString(i11, i12);
            }
            if (obj.getClass().isArray()) {
                return new JSONArray(obj).toString(i11, i12);
            }
            return quote(obj.toString());
        }
        return "null";
    }

    public JSONObject(Map map) {
        this.map = map == null ? new HashMap() : map;
    }

    public JSONObject(Map map, boolean z11) {
        this.map = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                this.map.put(entry.getKey(), new JSONObject(entry.getValue(), z11));
            }
        }
    }

    public JSONObject(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this();
        populateInternalMap(obj, false);
    }

    public JSONObject(Object obj, boolean z11) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this();
        populateInternalMap(obj, z11);
    }

    public JSONObject(Object obj, String[] strArr) {
        this();
        Class<?> cls = obj.getClass();
        for (String str : strArr) {
            try {
                putOpt(str, cls.getField(str).get(obj));
            } catch (Exception unused) {
            }
        }
    }

    public JSONObject(String str) throws JSONException {
        this(new JSONTokener(str));
    }
}
