package io.socket.hasbinary;

import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HasBinary {
    private static final Logger logger = Logger.getLogger(HasBinary.class.getName());

    private static boolean _hasBinary(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof byte[]) {
            return true;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    if (_hasBinary(jSONArray.isNull(i11) ? null : jSONArray.get(i11))) {
                        return true;
                    }
                } catch (JSONException e11) {
                    logger.log(Level.WARNING, "An error occured while retrieving data from JSONArray", (Throwable) e11);
                    return false;
                }
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    if (_hasBinary(jSONObject.get((String) itKeys.next()))) {
                        return true;
                    }
                } catch (JSONException e12) {
                    logger.log(Level.WARNING, "An error occured while retrieving data from JSONObject", (Throwable) e12);
                }
            }
        }
        return false;
    }

    private HasBinary() {
    }

    public static boolean hasBinary(Object obj) {
        return _hasBinary(obj);
    }
}
