package io.socket.parseqs;

import io.socket.global.Global;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ParseQS {
    public static Map<String, String> decode(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            map.put(Global.decodeURIComponent(strArrSplit[0]), strArrSplit.length > 1 ? Global.decodeURIComponent(strArrSplit[1]) : "");
        }
        return map;
    }

    public static String encode(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(Global.encodeURIComponent(entry.getKey()));
            sb2.append("=");
            sb2.append(Global.encodeURIComponent(entry.getValue()));
        }
        return sb2.toString();
    }

    private ParseQS() {
    }
}
