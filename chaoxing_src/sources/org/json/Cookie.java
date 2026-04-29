package org.json;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import org.apache.commons.httpclient.cookie.Cookie2;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Cookie {
    public static JSONObject toJSONObject(String str) throws JSONException, IOException {
        Object objUnescape;
        JSONObject jSONObject = new JSONObject();
        JSONTokener jSONTokener = new JSONTokener(str);
        jSONObject.put("name", jSONTokener.nextTo(C32947a.f126952h));
        jSONTokener.next(C32947a.f126952h);
        jSONObject.put("value", jSONTokener.nextTo(';'));
        jSONTokener.next();
        while (jSONTokener.more()) {
            String strUnescape = unescape(jSONTokener.nextTo("=;"));
            if (jSONTokener.next() == '=') {
                objUnescape = unescape(jSONTokener.nextTo(';'));
                jSONTokener.next();
            } else {
                if (!strUnescape.equals(Cookie2.SECURE)) {
                    throw jSONTokener.syntaxError("Missing '=' in cookie parameter.");
                }
                objUnescape = Boolean.TRUE;
            }
            jSONObject.put(strUnescape, objUnescape);
        }
        return jSONObject;
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(escape(jSONObject.getString("name")));
        stringBuffer.append("=");
        stringBuffer.append(escape(jSONObject.getString("value")));
        if (jSONObject.has("expires")) {
            stringBuffer.append(";expires=");
            stringBuffer.append(jSONObject.getString("expires"));
        }
        if (jSONObject.has("domain")) {
            stringBuffer.append(";domain=");
            stringBuffer.append(escape(jSONObject.getString("domain")));
        }
        if (jSONObject.has("path")) {
            stringBuffer.append(";path=");
            stringBuffer.append(escape(jSONObject.getString("path")));
        }
        if (jSONObject.optBoolean(Cookie2.SECURE)) {
            stringBuffer.append(";secure");
        }
        return stringBuffer.toString();
    }

    public static String escape(String str) {
        String strTrim = str.trim();
        StringBuffer stringBuffer = new StringBuffer();
        int length = strTrim.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = strTrim.charAt(i11);
            if (cCharAt >= ' ' && cCharAt != '+' && cCharAt != '%' && cCharAt != '=' && cCharAt != ';') {
                stringBuffer.append(cCharAt);
            } else {
                stringBuffer.append('%');
                stringBuffer.append(Character.forDigit((char) ((cCharAt >>> 4) & 15), 16));
                stringBuffer.append(Character.forDigit((char) (cCharAt & 15), 16));
            }
        }
        return stringBuffer.toString();
    }

    public static String unescape(String str) {
        int i11;
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '+') {
                cCharAt = C34207e.f129636e;
            } else if (cCharAt == '%' && (i11 = i12 + 2) < length) {
                int iDehexchar = JSONTokener.dehexchar(str.charAt(i12 + 1));
                int iDehexchar2 = JSONTokener.dehexchar(str.charAt(i11));
                if (iDehexchar >= 0 && iDehexchar2 >= 0) {
                    cCharAt = (char) ((iDehexchar * 16) + iDehexchar2);
                    i12 = i11;
                }
            }
            stringBuffer.append(cCharAt);
            i12++;
        }
        return stringBuffer.toString();
    }
}
