package com.unicom.xiaowo.account.shield.p479e;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31586e {
    /* renamed from: a */
    private static TreeMap<?, ?> m127558a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            TreeMap<?, ?> treeMap = new TreeMap<>();
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                treeMap.put(str2, jSONObject.getString(str2));
            }
            return treeMap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m127557a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            boolean z11 = true;
            for (Map.Entry<?, ?> entry : m127558a(new JSONObject(str).toString()).entrySet()) {
                stringBuffer.append(z11 ? "" : str2);
                stringBuffer.append((String) entry.getKey());
                stringBuffer.append("=");
                stringBuffer.append(entry.getValue() != null ? entry.getValue() : "");
                z11 = false;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return stringBuffer.toString();
    }
}
