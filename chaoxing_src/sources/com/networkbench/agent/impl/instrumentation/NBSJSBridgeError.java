package com.networkbench.agent.impl.instrumentation;

import android.webkit.JavascriptInterface;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSJSBridgeError {
    private static InterfaceC29242e log = C29243f.m117462a();
    private static String METHOD = "method";
    private static String PARAMS = "params";

    public static Map<String, Object> JsonToHashMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = String.valueOf(itKeys.next()).toString();
                map.put(string, jSONObject.get(string).toString());
            }
            return map;
        } catch (Throwable th2) {
            C29245h.m117475c("JsonToHashMap has an error : ", th2);
            return map;
        }
    }

    /* renamed from: a */
    public static Map<String, Object> m118543a(JSONObject jSONObject) {
        return JsonToHashMap(jSONObject);
    }

    @JavascriptInterface
    public void parseArguments(String str) {
        try {
            toggleDataCollect(str);
        } catch (Throwable th2) {
            C29245h.m117475c("parseArguments has an error : ", th2);
        }
    }

    private void toggleDataCollect(String str) {
    }
}
