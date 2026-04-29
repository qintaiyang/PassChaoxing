package com.chaoxing.monitor.utils;

import ae.C0133a;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.monitor.bean.APPInfo;
import com.chaoxing.monitor.bean.MonitorUserEventData;
import com.chaoxing.monitor.bean.UserEvent;
import com.chaoxing.monitor.bean.UserInfo;
import ie.C33967m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p050bq.C3011a;
import p496cq.C32291a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.monitor.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23437d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.utils.d$a */
    public class a extends C2815a<Map<String, List<UserEvent>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.utils.d$b */
    public class b extends C2815a<Map<String, List<UserEvent>>> {
    }

    /* renamed from: a */
    public static List<MonitorUserEventData> m94068a(Map<String, List<UserEvent>> userEventDatasMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<UserEvent>> entry : userEventDatasMap.entrySet()) {
            MonitorUserEventData monitorUserEventData = new MonitorUserEventData(new UserInfo(entry.getKey()), new APPInfo(C23434a.f86706a), C23434a.m94054b());
            monitorUserEventData.setUserEvents(entry.getValue());
            arrayList.add(monitorUserEventData);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Map<String, List<UserEvent>> m94069b() {
        HashMap map = new HashMap();
        String strM137207n = C33967m.m137207n(C3011a.f3257d, C23438e.f86714a, "");
        return !TextUtils.isEmpty(strM137207n) ? (Map) C0133a.m638c(strM137207n, new b().m2969g()) : map;
    }

    /* renamed from: c */
    public static Map<String, String> m94070c(List<MonitorUserEventData> userEventDatas) {
        HashMap map = new HashMap();
        map.put("secretId", C23439f.f86715a);
        map.put("timestamp", System.currentTimeMillis() + "");
        map.put("version", C23439f.f86717c);
        map.put("params", C0133a.m642g(userEventDatas));
        map.put("signature", C23439f.m94073a(C23439f.f86716b, map));
        map.remove("version");
        return map;
    }

    /* renamed from: e */
    public static Map<String, List<UserEvent>> m94072e() {
        HashMap map = new HashMap();
        String strM137207n = C33967m.m137207n(C3011a.f3257d, C23438e.f86714a, "");
        if (TextUtils.isEmpty(strM137207n)) {
            return map;
        }
        Map<String, List<UserEvent>> map2 = (Map) C0133a.m638c(strM137207n, new a().m2969g());
        C33967m.m137191E(C3011a.f3257d, C23438e.f86714a);
        C32291a.f124570a.clear();
        return map2;
    }

    /* renamed from: d */
    public static void m94071d(Map<String, List<UserEvent>> failMapData) {
        if (!failMapData.isEmpty()) {
            for (String str : failMapData.keySet()) {
                if (C32291a.f124570a.containsKey(str)) {
                    if (C32291a.f124570a.get(str).size() <= C3011a.f3255b) {
                        C32291a.f124570a.get(str).addAll(failMapData.get(str));
                        Map<String, List<UserEvent>> map = C32291a.f124570a;
                        map.put(str, map.get(str));
                    }
                } else {
                    C32291a.f124570a.put(str, failMapData.get(str));
                }
            }
            C33967m.m137219z(C3011a.f3257d, C23438e.f86714a, C0133a.m642g(C32291a.f124570a));
        }
    }
}
