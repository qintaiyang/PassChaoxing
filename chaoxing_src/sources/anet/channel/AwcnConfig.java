package anet.channel;

import android.text.TextUtils;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import com.chaoxing.mobile.resource.ResSubjectFragment;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AwcnConfig {
    public static final String HTTP3_ENABLE = "HTTP3_ENABLE";
    public static final String NEXT_LAUNCH_FORBID = "NEXT_LAUNCH_FORBID";

    /* renamed from: a */
    private static volatile boolean f1905a = false;

    /* renamed from: b */
    private static volatile boolean f1906b = true;

    /* renamed from: c */
    private static volatile boolean f1907c = true;

    /* renamed from: d */
    private static volatile boolean f1908d = true;

    /* renamed from: e */
    private static volatile boolean f1909e = false;

    /* renamed from: f */
    private static volatile boolean f1910f = true;

    /* renamed from: g */
    private static volatile long f1911g = 43200000;

    /* renamed from: h */
    private static volatile boolean f1912h = true;

    /* renamed from: i */
    private static volatile boolean f1913i = true;

    /* renamed from: j */
    private static boolean f1914j = true;

    /* renamed from: k */
    private static boolean f1915k = false;

    /* renamed from: l */
    private static volatile boolean f1916l = false;

    /* renamed from: m */
    private static volatile boolean f1917m = true;

    /* renamed from: n */
    private static volatile boolean f1918n = false;

    /* renamed from: o */
    private static volatile int f1919o = 10000;

    /* renamed from: p */
    private static volatile boolean f1920p = false;

    /* renamed from: q */
    private static volatile boolean f1921q = true;

    /* renamed from: r */
    private static volatile int f1922r = -1;

    /* renamed from: s */
    private static volatile boolean f1923s = true;

    /* renamed from: t */
    private static volatile boolean f1924t = true;

    /* renamed from: u */
    private static volatile boolean f1925u = false;

    /* renamed from: v */
    private static volatile boolean f1926v = true;

    /* renamed from: w */
    private static volatile CopyOnWriteArrayList<String> f1927w = null;

    /* renamed from: x */
    private static volatile boolean f1928x = true;

    /* renamed from: y */
    private static volatile boolean f1929y = true;

    public static int getAccsReconnectionDelayPeriod() {
        return f1919o;
    }

    public static long getIpv6BlackListTtl() {
        return f1911g;
    }

    public static int getXquicCongControl() {
        return f1922r;
    }

    public static boolean isAccsSessionCreateForbiddenInBg() {
        return f1905a;
    }

    public static boolean isAllowHttpDnsNotify(String str) {
        if (f1927w == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return f1927w.contains(str);
    }

    public static boolean isAppLifeCycleListenerEnable() {
        return f1914j;
    }

    public static boolean isAsyncLoadStrategyEnable() {
        return f1915k;
    }

    public static boolean isCarrierInfoEnable() {
        return f1929y;
    }

    public static boolean isCookieHeaderRedundantFix() {
        return f1924t;
    }

    public static boolean isHorseRaceEnable() {
        return f1907c;
    }

    public static boolean isHttp3Enable() {
        return f1920p;
    }

    public static boolean isHttp3OrangeEnable() {
        return f1921q;
    }

    public static boolean isHttpsSniEnable() {
        return f1906b;
    }

    public static boolean isIdleSessionCloseEnable() {
        return f1910f;
    }

    public static boolean isIpStackDetectByUdpConnect() {
        return f1923s;
    }

    public static boolean isIpv6BlackListEnable() {
        return f1913i;
    }

    public static boolean isIpv6Enable() {
        return f1912h;
    }

    public static boolean isNetworkDetectEnable() {
        return f1918n;
    }

    public static boolean isPing6Enable() {
        return f1917m;
    }

    public static boolean isQuicEnable() {
        return f1909e;
    }

    public static boolean isSendConnectInfoByBroadcast() {
        return f1925u;
    }

    public static boolean isSendConnectInfoByService() {
        return f1926v;
    }

    public static boolean isTbNextLaunch() {
        return f1916l;
    }

    public static boolean isTnetHeaderCacheEnable() {
        return f1908d;
    }

    public static boolean isWifiInfoEnable() {
        return f1928x;
    }

    public static void setAccsReconnectionDelayPeriod(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 > 10000) {
            i11 = 10000;
        }
        f1919o = i11;
    }

    public static void setAccsSessionCreateForbiddenInBg(boolean z11) {
        f1905a = z11;
    }

    public static void setAppLifeCycleListenerEnable(boolean z11) {
        f1914j = z11;
    }

    public static void setAsyncLoadStrategyEnable(boolean z11) {
        f1915k = z11;
    }

    public static void setCarrierInfoEnable(boolean z11) {
        f1929y = z11;
    }

    public static void setCookieHeaderRedundantFix(boolean z11) {
        f1924t = z11;
    }

    public static void setHorseRaceEnable(boolean z11) {
        f1907c = z11;
    }

    public static void setHttp3Enable(boolean z11) {
        f1920p = z11;
        ALog.m2654e("awcn.AwcnConfig", "[setHttp3Enable]", null, "enable", Boolean.valueOf(z11));
    }

    public static void setHttp3OrangeEnable(boolean z11) {
        f1921q = z11;
    }

    public static void setHttpsSniEnable(boolean z11) {
        f1906b = z11;
    }

    public static void setIdleSessionCloseEnable(boolean z11) {
        f1910f = z11;
    }

    public static void setIpStackDetectByUdpConnect(boolean z11) {
        f1923s = z11;
    }

    public static void setIpv6BlackListEnable(boolean z11) {
        f1913i = z11;
    }

    public static void setIpv6BlackListTtl(long j11) {
        f1911g = j11;
    }

    public static void setIpv6Enable(boolean z11) {
        f1912h = z11;
    }

    public static void setNetworkDetectEnable(boolean z11) {
        f1918n = z11;
    }

    public static void setPing6Enable(boolean z11) {
        f1917m = z11;
    }

    public static void setQuicEnable(boolean z11) {
        f1909e = z11;
    }

    public static void setSendConnectInfoByBroadcast(boolean z11) {
        f1925u = z11;
    }

    public static void setSendConnectInfoByService(boolean z11) {
        f1926v = z11;
    }

    public static void setTbNextLaunch(boolean z11) {
        f1916l = z11;
    }

    public static void setTnetHeaderCacheEnable(boolean z11) {
        f1908d = z11;
    }

    public static void setWifiInfoEnable(boolean z11) {
        f1928x = z11;
    }

    public static void setXquicCongControl(int i11) {
        if (i11 < 0) {
            return;
        }
        f1922r = i11;
    }

    public static void registerPresetSessions(String str) {
        if (GlobalAppRuntimeInfo.isTargetProcess() && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    String string = jSONObject.getString("host");
                    if (C2708d.m2648c(string)) {
                        StrategyTemplate.getInstance().registerConnProtocol(string, ConnProtocol.valueOf(jSONObject.getString(ResSubjectFragment.f76710J), jSONObject.getString("rtt"), jSONObject.getString("publicKey")));
                        if (jSONObject.getBoolean("isKeepAlive")) {
                            SessionCenter.getInstance().registerSessionInfo(SessionInfo.create(string, true, false, null, null, null));
                        }
                    } else {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void setHttpDnsNotifyWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f1927w = copyOnWriteArrayList;
        } catch (Exception e11) {
            ALog.m2653e("awcn.AwcnConfig", "[setHttpDnsNotifyWhiteList] error", null, e11, new Object[0]);
        }
    }
}
