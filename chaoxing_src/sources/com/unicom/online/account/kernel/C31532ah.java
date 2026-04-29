package com.unicom.online.account.kernel;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31532ah {
    /* renamed from: a */
    public static String m127346a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            boolean z11 = true;
            for (Map.Entry<?, ?> entry : m127347a(new JSONObject(str).toString()).entrySet()) {
                stringBuffer.append(z11 ? "" : str2);
                stringBuffer.append((String) entry.getKey());
                stringBuffer.append("=");
                stringBuffer.append(entry.getValue() != null ? entry.getValue() : "");
                z11 = false;
            }
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static TreeMap<?, ?> m127347a(String str) {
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
            C31534aj.m127356a(e11);
            return null;
        }
    }
}
