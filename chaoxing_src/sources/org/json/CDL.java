package org.json;

import java.io.IOException;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CDL {
    public static JSONArray toJSONArray(String str) throws JSONException {
        return toJSONArray(new JSONTokener(str));
    }

    public static String toString(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArrayNames;
        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
            return null;
        }
        return rowToString(jSONArrayNames) + toString(jSONArrayNames, jSONArray);
    }

    public static JSONArray rowToJSONArray(JSONTokener jSONTokener) throws JSONException, IOException {
        char next;
        JSONArray jSONArray = new JSONArray();
        while (true) {
            String value = getValue(jSONTokener);
            if (value == null) {
                return null;
            }
            if (jSONArray.length() == 0 && value.length() == 0) {
                return null;
            }
            jSONArray.put(value);
            do {
                next = jSONTokener.next();
                if (next == ',') {
                    break;
                }
            } while (next == ' ');
            if (next == '\n' || next == '\r' || next == 0) {
                return jSONArray;
            }
            throw jSONTokener.syntaxError("Bad character '" + next + "' (" + ((int) next) + ").");
        }
    }

    public static String rowToString(JSONArray jSONArray) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (i11 > 0) {
                stringBuffer.append(',');
            }
            Object objOpt = jSONArray.opt(i11);
            if (objOpt != null) {
                String string = objOpt.toString();
                if (string.indexOf(44) < 0) {
                    stringBuffer.append(string);
                } else if (string.indexOf(34) >= 0) {
                    stringBuffer.append('\'');
                    stringBuffer.append(string);
                    stringBuffer.append('\'');
                } else {
                    stringBuffer.append(C36700v0.f136558b);
                    stringBuffer.append(string);
                    stringBuffer.append(C36700v0.f136558b);
                }
            }
        }
        stringBuffer.append('\n');
        return stringBuffer.toString();
    }

    public static JSONArray toJSONArray(JSONTokener jSONTokener) throws JSONException {
        return toJSONArray(rowToJSONArray(jSONTokener), jSONTokener);
    }

    private static String getValue(JSONTokener jSONTokener) throws JSONException, IOException {
        char next;
        while (true) {
            next = jSONTokener.next();
            if (next != ' ' && next != '\t') {
                break;
            }
        }
        if (next != 0) {
            if (next != '\"' && next != '\'') {
                if (next != ',') {
                    jSONTokener.back();
                    return jSONTokener.nextTo(',');
                }
                jSONTokener.back();
                return "";
            }
            return jSONTokener.nextString(next);
        }
        return null;
    }

    public static JSONObject rowToJSONObject(JSONArray jSONArray, JSONTokener jSONTokener) throws JSONException, IOException {
        JSONArray jSONArrayRowToJSONArray = rowToJSONArray(jSONTokener);
        if (jSONArrayRowToJSONArray != null) {
            return jSONArrayRowToJSONArray.toJSONObject(jSONArray);
        }
        return null;
    }

    public static JSONArray toJSONArray(JSONArray jSONArray, String str) throws JSONException {
        return toJSONArray(jSONArray, new JSONTokener(str));
    }

    public static JSONArray toJSONArray(JSONArray jSONArray, JSONTokener jSONTokener) throws JSONException, IOException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        while (true) {
            JSONObject jSONObjectRowToJSONObject = rowToJSONObject(jSONArray, jSONTokener);
            if (jSONObjectRowToJSONObject == null) {
                break;
            }
            jSONArray2.put(jSONObjectRowToJSONObject);
        }
        if (jSONArray2.length() == 0) {
            return null;
        }
        return jSONArray2;
    }

    public static String toString(JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                stringBuffer.append(rowToString(jSONObjectOptJSONObject.toJSONArray(jSONArray)));
            }
        }
        return stringBuffer.toString();
    }
}
