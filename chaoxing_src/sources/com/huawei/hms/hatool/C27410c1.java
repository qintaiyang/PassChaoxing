package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27410c1 {
    /* renamed from: a */
    public static Map<String, List<C27407b1>> m110150a(Context context, String str) {
        if (context == null) {
            return null;
        }
        Map<String, ?> mapM110159a = C27411d.m110159a(context, str);
        m110156b(mapM110159a);
        return m110152a(mapM110159a);
    }

    /* renamed from: b */
    public static Map<String, List<C27407b1>> m110155b(Context context, String str, String str2) {
        String strM110158a = C27411d.m110158a(context, str, str2, "");
        HashMap map = new HashMap();
        m110154a(str2, strM110158a, map);
        return map;
    }

    /* renamed from: a */
    public static Map<String, List<C27407b1>> m110151a(Context context, String str, String str2) {
        Map<String, List<C27407b1>> mapM110150a;
        Map<String, List<C27407b1>> mapM110150a2;
        if ("alltype".equals(str2) || TextUtils.isEmpty(str)) {
            C27460v.m110474c("hmsSdk", "read all event records");
            mapM110150a = m110150a(context, "stat_v2_1");
            mapM110150a2 = m110150a(context, "cached_v2_1");
        } else {
            String strM110342a = AbstractC27443n1.m110342a(str, str2);
            mapM110150a = m110155b(context, "stat_v2_1", strM110342a);
            mapM110150a2 = m110155b(context, "cached_v2_1", strM110342a);
        }
        return m110153a(mapM110150a, mapM110150a2);
    }

    /* renamed from: b */
    private static void m110156b(Map<String, ?> map) {
        Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
        Set<String> setM110344a = AbstractC27443n1.m110344a(AbstractC27451q0.m110386b());
        while (it.hasNext()) {
            if (!setM110344a.contains(it.next().getKey())) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    private static Map<String, List<C27407b1>> m110152a(Map<String, ?> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                m110154a(key, (String) entry.getValue(), map2);
            }
        }
        return map2;
    }

    /* renamed from: a */
    private static Map<String, List<C27407b1>> m110153a(Map<String, List<C27407b1>> map, Map<String, List<C27407b1>> map2) {
        if (map.size() == 0 && map2.size() == 0) {
            return new HashMap();
        }
        if (map.size() == 0) {
            return map2;
        }
        if (map2.size() == 0) {
            return map;
        }
        HashMap map3 = new HashMap(map);
        map3.putAll(map2);
        return map3;
    }

    /* renamed from: a */
    private static void m110154a(String str, String str2, Map<String, List<C27407b1>> map) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() == 0) {
                return;
            }
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                C27407b1 c27407b1 = new C27407b1();
                try {
                    c27407b1.m110135a(jSONArray.getJSONObject(i11));
                    arrayList.add(c27407b1);
                } catch (JSONException unused) {
                    C27460v.m110478e("hmsSdk", "JSON Exception happened when create data for report - readDataToRecord");
                }
            }
            map.put(str, arrayList);
        } catch (JSONException unused2) {
            C27460v.m110478e("hmsSdk", "When events turn to JSONArray,JSON Exception has happened");
        }
    }
}
