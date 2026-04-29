package p796o;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2708d;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p771n.C37824a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C38032b {

    /* renamed from: a */
    public static final String f140472a = "SERVICE_OPTIMIZE";

    /* renamed from: b */
    public static final String f140473b = "SESSION_ASYNC_OPTIMIZE";

    /* renamed from: c */
    public static volatile boolean f140474c = true;

    /* renamed from: d */
    public static volatile boolean f140475d = true;

    /* renamed from: e */
    public static volatile boolean f140476e = true;

    /* renamed from: f */
    public static volatile int f140477f = 5;

    /* renamed from: g */
    public static volatile boolean f140478g = true;

    /* renamed from: h */
    public static volatile boolean f140479h = true;

    /* renamed from: i */
    public static volatile boolean f140480i;

    /* renamed from: j */
    public static volatile long f140481j;

    /* renamed from: k */
    public static volatile boolean f140482k;

    /* renamed from: l */
    public static volatile ConcurrentHashMap<String, List<String>> f140483l;

    /* renamed from: m */
    public static volatile CopyOnWriteArrayList<String> f140484m;

    /* renamed from: n */
    public static final List<String> f140485n = new ArrayList();

    /* renamed from: o */
    public static volatile int f140486o = 10000;

    /* renamed from: p */
    public static volatile boolean f140487p = true;

    /* renamed from: q */
    public static volatile boolean f140488q = false;

    /* renamed from: r */
    public static volatile int f140489r = 60000;

    /* renamed from: s */
    public static volatile CopyOnWriteArrayList<String> f140490s = null;

    /* renamed from: t */
    public static volatile ConcurrentHashMap<String, List<String>> f140491t = null;

    /* renamed from: u */
    public static volatile boolean f140492u = true;

    /* renamed from: v */
    public static volatile boolean f140493v = false;

    /* renamed from: w */
    public static volatile boolean f140494w = false;

    /* renamed from: x */
    public static volatile boolean f140495x = true;

    /* renamed from: y */
    public static volatile boolean f140496y = true;

    /* renamed from: z */
    public static volatile InterfaceC38031a f140497z;

    /* renamed from: G */
    public static void m156658G(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f140491t = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                Object obj = jSONObject.get(str2);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(str2, f140485n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj2 = jSONArray.get(i11);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(str2, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e11) {
            ALog.m2653e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e11, new Object[0]);
        }
        f140491t = concurrentHashMap;
    }

    /* renamed from: U */
    public static void m156672U(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f140484m = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i11 = 0; i11 < length; i11++) {
                String string = jSONArray.getString(i11);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f140484m = copyOnWriteArrayList;
        } catch (JSONException e11) {
            ALog.m2653e("anet.NetworkConfigCenter", "parse bizId failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: V */
    public static void m156673V(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f140483l = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                Object obj = jSONObject.get(str2);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(str2, f140485n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj2 = jSONArray.get(i11);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(str2, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e11) {
            ALog.m2653e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e11, new Object[0]);
        }
        f140483l = concurrentHashMap;
    }

    /* renamed from: r */
    public static boolean m156691r(RequestStatistic requestStatistic) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (requestStatistic == null || (copyOnWriteArrayList = f140490s) == null || TextUtils.isEmpty(requestStatistic.host)) {
            return false;
        }
        Iterator<String> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (requestStatistic.host.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public static boolean m156695v(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f140491t) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f140485n) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (httpUrl.path().startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w */
    public static boolean m156696w(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f140483l) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f140485n) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (httpUrl.path().startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A */
    public static void m156652A(int i11) {
        f140489r = i11;
    }

    /* renamed from: B */
    public static void m156653B(boolean z11) {
        f140482k = z11;
    }

    /* renamed from: C */
    public static void m156654C(boolean z11) {
        f140493v = z11;
    }

    /* renamed from: D */
    public static void m156655D(long j11) {
        if (j11 != f140481j) {
            ALog.m2655i("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f140481j), "new", Long.valueOf(j11));
            f140481j = j11;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f140481j);
            editorEdit.apply();
            C37824a.m155586b();
        }
    }

    /* renamed from: E */
    public static void m156656E(boolean z11) {
        f140494w = z11;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", f140494w);
        editorEdit.apply();
    }

    /* renamed from: F */
    public static void m156657F(boolean z11) {
        f140496y = z11;
    }

    /* renamed from: H */
    public static void m156659H(boolean z11) {
        f140488q = z11;
    }

    /* renamed from: I */
    public static void m156660I(boolean z11) {
        f140479h = z11;
    }

    /* renamed from: J */
    public static void m156661J(boolean z11) {
        f140478g = z11;
    }

    /* renamed from: M */
    public static void m156664M(InterfaceC38031a interfaceC38031a) {
        if (f140497z != null) {
            f140497z.unRegister();
        }
        if (interfaceC38031a != null) {
            interfaceC38031a.register();
        }
        f140497z = interfaceC38031a;
    }

    /* renamed from: N */
    public static void m156665N(boolean z11) {
        f140476e = z11;
    }

    /* renamed from: O */
    public static void m156666O(boolean z11) {
        f140492u = z11;
    }

    /* renamed from: P */
    public static void m156667P(int i11) {
        f140486o = i11;
    }

    /* renamed from: Q */
    public static void m156668Q(boolean z11) {
        f140487p = z11;
    }

    /* renamed from: S */
    public static void m156670S(int i11) {
        f140477f = i11;
    }

    /* renamed from: a */
    public static void m156674a(boolean z11) {
        if (!z11) {
            m156659H(false);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(6);
        } else {
            m156659H(true);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(16);
            AwcnConfig.registerPresetSessions("[{\"host\":\"trade-acs.m.taobao.com\", \"protocol\":\"http2\", \"rtt\":\"0rtt\", \"publicKey\": \"acs\", \"isKeepAlive\":true}]");
        }
    }

    /* renamed from: b */
    public static int m156675b() {
        return f140489r;
    }

    /* renamed from: c */
    public static int m156676c() {
        return f140486o;
    }

    /* renamed from: d */
    public static int m156677d() {
        return f140477f;
    }

    /* renamed from: f */
    public static boolean m156679f() {
        return f140478g && f140480i;
    }

    /* renamed from: g */
    public static boolean m156680g() {
        return f140495x;
    }

    /* renamed from: h */
    public static boolean m156681h() {
        return f140482k;
    }

    /* renamed from: i */
    public static boolean m156682i() {
        return f140493v;
    }

    /* renamed from: k */
    public static boolean m156684k() {
        return f140494w;
    }

    /* renamed from: l */
    public static boolean m156685l() {
        return f140496y;
    }

    /* renamed from: m */
    public static boolean m156686m() {
        return f140488q;
    }

    /* renamed from: n */
    public static boolean m156687n() {
        return f140479h;
    }

    /* renamed from: o */
    public static boolean m156688o() {
        return f140478g;
    }

    /* renamed from: p */
    public static boolean m156689p() {
        return f140476e;
    }

    /* renamed from: q */
    public static boolean m156690q() {
        return f140492u;
    }

    /* renamed from: s */
    public static boolean m156692s() {
        return f140487p;
    }

    /* renamed from: t */
    public static boolean m156693t() {
        return f140474c;
    }

    /* renamed from: u */
    public static boolean m156694u() {
        return f140475d;
    }

    /* renamed from: x */
    public static void m156697x(boolean z11) {
        f140480i = z11;
    }

    /* renamed from: y */
    public static void m156698y(boolean z11) {
        f140495x = z11;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", f140495x);
        editorEdit.apply();
    }

    /* renamed from: L */
    public static void m156663L(String str) {
        if (TextUtils.isEmpty(str)) {
            f140490s = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("host");
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i11 = 0; i11 < length; i11++) {
                String string = jSONArray.getString(i11);
                if (C2708d.m2648c(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f140490s = copyOnWriteArrayList;
        } catch (JSONException e11) {
            ALog.m2653e("anet.NetworkConfigCenter", "parse hosts failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: R */
    public static void m156669R(boolean z11) {
        ALog.m2655i("anet.NetworkConfigCenter", "[setSSLEnabled]", null, "enable", Boolean.valueOf(z11));
        f140474c = z11;
    }

    /* renamed from: T */
    public static void m156671T(boolean z11) {
        ALog.m2655i("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", Boolean.valueOf(z11));
        f140475d = z11;
    }

    /* renamed from: e */
    public static void m156678e() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        f140481j = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        f140494w = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        f140495x = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
    }

    /* renamed from: j */
    public static boolean m156683j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f140484m;
        if (f140484m == null) {
            return false;
        }
        Iterator<String> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public static void m156699z(String str) {
        if (!GlobalAppRuntimeInfo.isTargetProcess()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i11 = 0; i11 < length; i11++) {
                String string = jSONArray.getString(i11);
                if (C2708d.m2648c(string)) {
                    arrayList.add(string);
                }
            }
            HttpDispatcher.getInstance().addHosts(arrayList);
        } catch (JSONException e11) {
            ALog.m2653e("anet.NetworkConfigCenter", "parse hosts failed", null, e11, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: K */
    public static void m156662K(boolean z11) {
    }
}
