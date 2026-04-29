package org.json;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import okhttp3.HttpUrl;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JSONArray {
    private ArrayList myArrayList;

    public JSONArray() {
        this.myArrayList = new ArrayList();
    }

    public boolean optBoolean(int i11) {
        return optBoolean(i11, false);
    }

    public double optDouble(int i11) {
        return optDouble(i11, Double.NaN);
    }

    public int optInt(int i11) {
        return optInt(i11, 0);
    }

    public long optLong(int i11) {
        return optLong(i11, 0L);
    }

    public String optString(int i11) {
        return optString(i11, "");
    }

    public JSONArray put(boolean z11) {
        put(z11 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public String toString() {
        try {
            return '[' + join(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean isNull(int i11) {
        return JSONObject.NULL.equals(opt(i11));
    }

    public int length() {
        return this.myArrayList.size();
    }

    public Object opt(int i11) {
        if (i11 < 0 || i11 >= length()) {
            return null;
        }
        return this.myArrayList.get(i11);
    }

    public boolean optBoolean(int i11, boolean z11) {
        try {
            return getBoolean(i11);
        } catch (Exception unused) {
            return z11;
        }
    }

    public double optDouble(int i11, double d11) {
        try {
            return getDouble(i11);
        } catch (Exception unused) {
            return d11;
        }
    }

    public int optInt(int i11, int i12) {
        try {
            return getInt(i11);
        } catch (Exception unused) {
            return i12;
        }
    }

    public long optLong(int i11, long j11) {
        try {
            return getLong(i11);
        } catch (Exception unused) {
            return j11;
        }
    }

    public String optString(int i11, String str) {
        Object objOpt = opt(i11);
        return objOpt != null ? objOpt.toString() : str;
    }

    public JSONArray put(Collection collection) {
        put(new JSONArray(collection));
        return this;
    }

    public JSONObject toJSONObject(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0 || length() == 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            jSONObject.put(jSONArray.getString(i11), opt(i11));
        }
        return jSONObject;
    }

    public String toString(int i11) throws JSONException {
        return toString(i11, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r0 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        throw r7.syntaxError("Expected a '" + new java.lang.Character(r0) + "'");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        char c11;
        this();
        char cNextClean = jSONTokener.nextClean();
        if (cNextClean == '[') {
            c11 = ']';
        } else {
            if (cNextClean != '(') {
                throw jSONTokener.syntaxError("A JSONArray text must start with '['");
            }
            c11 = ')';
        }
        if (jSONTokener.nextClean() == ']') {
            return;
        }
        jSONTokener.back();
        while (true) {
            if (jSONTokener.nextClean() == ',') {
                jSONTokener.back();
                this.myArrayList.add(null);
            } else {
                jSONTokener.back();
                this.myArrayList.add(jSONTokener.nextValue());
            }
            char cNextClean2 = jSONTokener.nextClean();
            if (cNextClean2 == ')') {
                break;
            }
            if (cNextClean2 == ',' || cNextClean2 == ';') {
                if (jSONTokener.nextClean() == ']') {
                    return;
                } else {
                    jSONTokener.back();
                }
            } else if (cNextClean2 != ']') {
                throw jSONTokener.syntaxError("Expected a ',' or ']'");
            }
        }
    }

    public Object get(int i11) throws JSONException {
        Object objOpt = opt(i11);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public boolean getBoolean(int i11) throws JSONException {
        Object obj = get(i11);
        if (!obj.equals(Boolean.FALSE)) {
            boolean z11 = obj instanceof String;
            if (!z11 || !((String) obj).equalsIgnoreCase("false")) {
                if (!obj.equals(Boolean.TRUE)) {
                    if (!z11 || !((String) obj).equalsIgnoreCase(C40111a.f146200j)) {
                        throw new JSONException("JSONArray[" + i11 + "] is not a Boolean.");
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public double getDouble(int i11) throws JSONException {
        Object obj = get(i11);
        try {
            if (obj instanceof Number) {
                return ((Number) obj).doubleValue();
            }
            return Double.valueOf((String) obj).doubleValue();
        } catch (Exception unused) {
            throw new JSONException("JSONArray[" + i11 + "] is not a number.");
        }
    }

    public int getInt(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return (int) getDouble(i11);
    }

    public JSONArray getJSONArray(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw new JSONException("JSONArray[" + i11 + "] is not a JSONArray.");
    }

    public JSONObject getJSONObject(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw new JSONException("JSONArray[" + i11 + "] is not a JSONObject.");
    }

    public long getLong(int i11) throws JSONException {
        Object obj = get(i11);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        return (long) getDouble(i11);
    }

    public String getString(int i11) throws JSONException {
        return get(i11).toString();
    }

    public String join(String str) throws JSONException {
        int length = length();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(JSONObject.valueToString(this.myArrayList.get(i11)));
        }
        return stringBuffer.toString();
    }

    public JSONArray optJSONArray(int i11) {
        Object objOpt = opt(i11);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public JSONObject optJSONObject(int i11) {
        Object objOpt = opt(i11);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public JSONArray put(double d11) throws JSONException {
        Double d12 = new Double(d11);
        JSONObject.testValidity(d12);
        put(d12);
        return this;
    }

    public String toString(int i11, int i12) throws JSONException {
        int length = length();
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        if (length == 1) {
            stringBuffer.append(JSONObject.valueToString(this.myArrayList.get(0), i11, i12));
        } else {
            int i13 = i12 + i11;
            stringBuffer.append('\n');
            for (int i14 = 0; i14 < length; i14++) {
                if (i14 > 0) {
                    stringBuffer.append(",\n");
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    stringBuffer.append(C34207e.f129636e);
                }
                stringBuffer.append(JSONObject.valueToString(this.myArrayList.get(i14), i11, i13));
            }
            stringBuffer.append('\n');
            for (int i16 = 0; i16 < i12; i16++) {
                stringBuffer.append(C34207e.f129636e);
            }
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    public Writer write(Writer writer) throws JSONException {
        try {
            int length = length();
            writer.write(91);
            int i11 = 0;
            boolean z11 = false;
            while (i11 < length) {
                if (z11) {
                    writer.write(44);
                }
                Object obj = this.myArrayList.get(i11);
                if (obj instanceof JSONObject) {
                    ((JSONObject) obj).write(writer);
                } else if (obj instanceof JSONArray) {
                    ((JSONArray) obj).write(writer);
                } else {
                    writer.write(JSONObject.valueToString(obj));
                }
                i11++;
                z11 = true;
            }
            writer.write(93);
            return writer;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONArray put(int i11) {
        put(new Integer(i11));
        return this;
    }

    public JSONArray put(long j11) {
        put(new Long(j11));
        return this;
    }

    public JSONArray put(Map map) {
        put(new JSONObject(map));
        return this;
    }

    public JSONArray put(Object obj) {
        this.myArrayList.add(obj);
        return this;
    }

    public JSONArray put(int i11, boolean z11) throws JSONException {
        put(i11, z11 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public JSONArray put(int i11, Collection collection) throws JSONException {
        put(i11, new JSONArray(collection));
        return this;
    }

    public JSONArray put(int i11, double d11) throws JSONException {
        put(i11, new Double(d11));
        return this;
    }

    public JSONArray put(int i11, int i12) throws JSONException {
        put(i11, new Integer(i12));
        return this;
    }

    public JSONArray put(int i11, long j11) throws JSONException {
        put(i11, new Long(j11));
        return this;
    }

    public JSONArray put(int i11, Map map) throws JSONException {
        put(i11, new JSONObject(map));
        return this;
    }

    public JSONArray put(int i11, Object obj) throws JSONException {
        JSONObject.testValidity(obj);
        if (i11 >= 0) {
            if (i11 < length()) {
                this.myArrayList.set(i11, obj);
                return this;
            }
            while (i11 != length()) {
                put(JSONObject.NULL);
            }
            put(obj);
            return this;
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public JSONArray(String str) throws JSONException {
        this(new JSONTokener(str));
    }

    public JSONArray(Collection collection) {
        this.myArrayList = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public JSONArray(Collection collection, boolean z11) {
        this.myArrayList = new ArrayList();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.myArrayList.add(new JSONObject(it.next(), z11));
            }
        }
    }

    public JSONArray(Object obj) throws JSONException {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                put(Array.get(obj, i11));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }

    public JSONArray(Object obj, boolean z11) throws JSONException {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                put(new JSONObject(Array.get(obj, i11), z11));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }
}
