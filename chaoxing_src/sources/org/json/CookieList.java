package org.json;

import java.io.IOException;
import java.util.Iterator;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CookieList {
    public static JSONObject toJSONObject(String str) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        JSONTokener jSONTokener = new JSONTokener(str);
        while (jSONTokener.more()) {
            String strUnescape = Cookie.unescape(jSONTokener.nextTo(C32947a.f126952h));
            jSONTokener.next(C32947a.f126952h);
            jSONObject.put(strUnescape, Cookie.unescape(jSONTokener.nextTo(';')));
            jSONTokener.next();
        }
        return jSONObject;
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        Iterator itKeys = jSONObject.keys();
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = false;
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            if (!jSONObject.isNull(string)) {
                if (z11) {
                    stringBuffer.append(';');
                }
                stringBuffer.append(Cookie.escape(string));
                stringBuffer.append("=");
                stringBuffer.append(Cookie.escape(jSONObject.getString(string)));
                z11 = true;
            }
        }
        return stringBuffer.toString();
    }
}
