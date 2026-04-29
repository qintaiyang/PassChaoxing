package anet.channel.strategy.dispatch;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2512d;
import anet.channel.util.ALog;
import anet.channel.util.C2521c;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.dispatch.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2496d {
    public static final String TAG = "amdc.DispatchParamBuilder";

    /* renamed from: a */
    public static Map m1686a(Map<String, Object> map) {
        IAmdcSign sign = AmdcRuntimeInfo.getSign();
        if (sign == null || TextUtils.isEmpty(sign.getAppkey())) {
            ALog.m1718e(TAG, "amdc sign is null or appkey is empty", null, new Object[0]);
            return null;
        }
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (!NetworkStatusHelper.isConnected()) {
            ALog.m1718e(TAG, "no network, don't send amdc request", null, new Object[0]);
            return null;
        }
        map.put(DispatchConstants.APPKEY, sign.getAppkey());
        map.put(DispatchConstants.VERSION, DispatchConstants.VER_CODE);
        map.put(DispatchConstants.PLATFORM, DispatchConstants.ANDROID);
        map.put(DispatchConstants.PLATFORM_VERSION, Build.VERSION.RELEASE);
        if (!TextUtils.isEmpty(GlobalAppRuntimeInfo.getUserId())) {
            map.put(DispatchConstants.SID, GlobalAppRuntimeInfo.getUserId());
        }
        map.put(DispatchConstants.NET_TYPE, status.toString());
        map.put(DispatchConstants.CARRIER, NetworkStatusHelper.getCarrier());
        map.put(DispatchConstants.MNC, NetworkStatusHelper.getSimOp());
        if (AmdcRuntimeInfo.latitude != 0.0d) {
            map.put(DispatchConstants.LATITUDE, String.valueOf(AmdcRuntimeInfo.latitude));
        }
        if (AmdcRuntimeInfo.longitude != 0.0d) {
            map.put(DispatchConstants.LONGTITUDE, String.valueOf(AmdcRuntimeInfo.longitude));
        }
        map.putAll(AmdcRuntimeInfo.getParams());
        map.put("channel", AmdcRuntimeInfo.appChannel);
        map.put(DispatchConstants.APP_NAME, AmdcRuntimeInfo.appName);
        map.put(DispatchConstants.APP_VERSION, AmdcRuntimeInfo.appVersion);
        map.put(DispatchConstants.STACK_TYPE, Integer.toString(m1684a()));
        map.put(DispatchConstants.DOMAIN, m1687b(map));
        map.put(DispatchConstants.SIGNTYPE, sign.useSecurityGuard() ? "sec" : "noSec");
        map.put(DispatchConstants.TIMESTAMP, String.valueOf(System.currentTimeMillis()));
        String strM1685a = m1685a(sign, map);
        if (TextUtils.isEmpty(strM1685a)) {
            return null;
        }
        map.put(DispatchConstants.SIGN, strM1685a);
        return map;
    }

    /* renamed from: b */
    private static String m1687b(Map map) {
        Set set = (Set) map.remove(DispatchConstants.HOSTS);
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static int m1684a() {
        int iM1725b = C2521c.m1725b();
        if (iM1725b != 2) {
            return iM1725b != 3 ? 4 : 1;
        }
        return 2;
    }

    /* renamed from: a */
    public static String m1685a(IAmdcSign iAmdcSign, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.APPKEY)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.DOMAIN)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.APP_NAME)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.APP_VERSION)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.BSSID)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get("channel")));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.DEVICEID)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.LATITUDE)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.LONGTITUDE)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.MACHINE)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.NET_TYPE)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.OTHER)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.PLATFORM)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.PLATFORM_VERSION)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.PRE_IP)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.SID)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.TIMESTAMP)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.VERSION)));
        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
        sb.append(C2512d.m1713d(map.get(DispatchConstants.SIGNTYPE)));
        try {
            return iAmdcSign.sign(sb.toString());
        } catch (Exception e2) {
            ALog.m1717e(TAG, "get sign failed", null, e2, new Object[0]);
            return null;
        }
    }
}
