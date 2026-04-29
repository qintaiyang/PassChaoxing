package anet.channel.strategy.dispatch;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.C2717c;
import com.taobao.accs.antibrush.C30177b;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.dispatch.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2692d {
    public static final String TAG = "amdc.DispatchParamBuilder";

    /* renamed from: a */
    public static Map m2622a(Map<String, Object> map) {
        IAmdcSign sign = AmdcRuntimeInfo.getSign();
        if (sign == null || TextUtils.isEmpty(sign.getAppkey())) {
            ALog.m2654e(TAG, "amdc sign is null or appkey is empty", null, new Object[0]);
            return null;
        }
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (!NetworkStatusHelper.isConnected()) {
            ALog.m2654e(TAG, "no network, don't send amdc request", null, new Object[0]);
            return null;
        }
        map.put("appkey", sign.getAppkey());
        map.put("v", DispatchConstants.VER_CODE);
        map.put("platform", "android");
        map.put(DispatchConstants.PLATFORM_VERSION, Build.VERSION.RELEASE);
        if (!TextUtils.isEmpty(GlobalAppRuntimeInfo.getUserId())) {
            map.put("sid", GlobalAppRuntimeInfo.getUserId());
        }
        map.put(DispatchConstants.NET_TYPE, status.toString());
        map.put("carrier", NetworkStatusHelper.getCarrier());
        map.put(DispatchConstants.MNC, NetworkStatusHelper.getSimOp());
        if (AmdcRuntimeInfo.latitude != 0.0d) {
            map.put("lat", String.valueOf(AmdcRuntimeInfo.latitude));
        }
        if (AmdcRuntimeInfo.longitude != 0.0d) {
            map.put("lng", String.valueOf(AmdcRuntimeInfo.longitude));
        }
        map.putAll(AmdcRuntimeInfo.getParams());
        map.put("channel", AmdcRuntimeInfo.appChannel);
        map.put("appName", AmdcRuntimeInfo.appName);
        map.put("appVersion", AmdcRuntimeInfo.appVersion);
        map.put(DispatchConstants.STACK_TYPE, Integer.toString(m2620a()));
        map.put("domain", m2623b(map));
        map.put(DispatchConstants.SIGNTYPE, sign.useSecurityGuard() ? C30177b.KEY_SEC : "noSec");
        map.put("t", String.valueOf(System.currentTimeMillis()));
        String strM2621a = m2621a(sign, map);
        if (TextUtils.isEmpty(strM2621a)) {
            return null;
        }
        map.put("sign", strM2621a);
        return map;
    }

    /* renamed from: b */
    private static String m2623b(Map map) {
        Set set = (Set) map.remove(DispatchConstants.HOSTS);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(C34207e.f129636e);
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static int m2620a() {
        int iM2661b = C2717c.m2661b();
        if (iM2661b != 2) {
            return iM2661b != 3 ? 4 : 1;
        }
        return 2;
    }

    /* renamed from: a */
    public static String m2621a(IAmdcSign iAmdcSign, Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(C2708d.m2649d(map.get("appkey")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("domain")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("appName")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("appVersion")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.BSSID)));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("channel")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("deviceId")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("lat")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("lng")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.MACHINE)));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.NET_TYPE)));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("other")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("platform")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.PLATFORM_VERSION)));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.PRE_IP)));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("sid")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("t")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get("v")));
        sb2.append("&");
        sb2.append(C2708d.m2649d(map.get(DispatchConstants.SIGNTYPE)));
        try {
            return iAmdcSign.sign(sb2.toString());
        } catch (Exception e11) {
            ALog.m2653e(TAG, "get sign failed", null, e11, new Object[0]);
            return null;
        }
    }
}
