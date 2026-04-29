package p291o;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2513d;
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
import p180d2.C5694c;
import p281n.C6254a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C6301b {

    /* renamed from: a */
    public static final String f19429a = "SERVICE_OPTIMIZE";

    /* renamed from: b */
    public static final String f19430b = "SESSION_ASYNC_OPTIMIZE";

    /* renamed from: c */
    public static volatile boolean f19431c = true;

    /* renamed from: d */
    public static volatile boolean f19432d = true;

    /* renamed from: e */
    public static volatile boolean f19433e = true;

    /* renamed from: f */
    public static volatile int f19434f = 5;

    /* renamed from: g */
    public static volatile boolean f19435g = true;

    /* renamed from: h */
    public static volatile boolean f19436h = true;

    /* renamed from: i */
    public static volatile boolean f19437i;

    /* renamed from: j */
    public static volatile long f19438j;

    /* renamed from: k */
    public static volatile boolean f19439k;

    /* renamed from: l */
    public static volatile ConcurrentHashMap<String, List<String>> f19440l;

    /* renamed from: m */
    public static volatile CopyOnWriteArrayList<String> f19441m;

    /* renamed from: n */
    public static final List<String> f19442n = new ArrayList();

    /* renamed from: o */
    public static volatile int f19443o = 10000;

    /* renamed from: p */
    public static volatile boolean f19444p = true;

    /* renamed from: q */
    public static volatile boolean f19445q = false;

    /* renamed from: r */
    public static volatile int f19446r = 60000;

    /* renamed from: s */
    public static volatile CopyOnWriteArrayList<String> f19447s = null;

    /* renamed from: t */
    public static volatile ConcurrentHashMap<String, List<String>> f19448t = null;

    /* renamed from: u */
    public static volatile boolean f19449u = true;

    /* renamed from: v */
    public static volatile boolean f19450v = false;

    /* renamed from: w */
    public static volatile boolean f19451w = false;

    /* renamed from: x */
    public static volatile boolean f19452x = true;

    /* renamed from: y */
    public static volatile boolean f19453y = true;

    /* renamed from: z */
    public static volatile InterfaceC6300a f19454z;

    /* renamed from: G */
    public static void m21009G(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f19448t = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f19442n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i9 = 0; i9 < length; i9++) {
                            Object obj2 = jSONArray.get(i9);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e10) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f19448t = concurrentHashMap;
    }

    /* renamed from: U */
    public static void m21023U(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f19441m = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i9 = 0; i9 < length; i9++) {
                String string = jSONArray.getString(i9);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f19441m = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse bizId failed", null, e10, new Object[0]);
        }
    }

    /* renamed from: V */
    public static void m21024V(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f19440l = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f19442n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i9 = 0; i9 < length; i9++) {
                            Object obj2 = jSONArray.get(i9);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e10) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f19440l = concurrentHashMap;
    }

    /* renamed from: r */
    public static boolean m21042r(RequestStatistic requestStatistic) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (requestStatistic == null || (copyOnWriteArrayList = f19447s) == null || TextUtils.isEmpty(requestStatistic.host)) {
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
    public static boolean m21046v(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f19448t) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f19442n) {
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
    public static boolean m21047w(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f19440l) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f19442n) {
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
    public static void m21003A(int i9) {
        f19446r = i9;
    }

    /* renamed from: B */
    public static void m21004B(boolean z9) {
        f19439k = z9;
    }

    /* renamed from: C */
    public static void m21005C(boolean z9) {
        f19450v = z9;
    }

    /* renamed from: D */
    public static void m21006D(long j9) {
        if (j9 != f19438j) {
            ALog.m1719i("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f19438j), "new", Long.valueOf(j9));
            f19438j = j9;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f19438j);
            editorEdit.apply();
            C6254a.m20787b();
        }
    }

    /* renamed from: E */
    public static void m21007E(boolean z9) {
        f19451w = z9;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", f19451w);
        editorEdit.apply();
    }

    /* renamed from: F */
    public static void m21008F(boolean z9) {
        f19453y = z9;
    }

    /* renamed from: H */
    public static void m21010H(boolean z9) {
        f19445q = z9;
    }

    /* renamed from: I */
    public static void m21011I(boolean z9) {
        f19436h = z9;
    }

    /* renamed from: J */
    public static void m21012J(boolean z9) {
        f19435g = z9;
    }

    /* renamed from: M */
    public static void m21015M(InterfaceC6300a interfaceC6300a) {
        if (f19454z != null) {
            f19454z.unRegister();
        }
        if (interfaceC6300a != null) {
            interfaceC6300a.register();
        }
        f19454z = interfaceC6300a;
    }

    /* renamed from: N */
    public static void m21016N(boolean z9) {
        f19433e = z9;
    }

    /* renamed from: O */
    public static void m21017O(boolean z9) {
        f19449u = z9;
    }

    /* renamed from: P */
    public static void m21018P(int i9) {
        f19443o = i9;
    }

    /* renamed from: Q */
    public static void m21019Q(boolean z9) {
        f19444p = z9;
    }

    /* renamed from: S */
    public static void m21021S(int i9) {
        f19434f = i9;
    }

    /* renamed from: a */
    public static void m21025a(boolean z9) {
        if (!z9) {
            m21010H(false);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(6);
        } else {
            m21010H(true);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(16);
            AwcnConfig.registerPresetSessions("[{\"host\":\"trade-acs.m.taobao.com\", \"protocol\":\"http2\", \"rtt\":\"0rtt\", \"publicKey\": \"acs\", \"isKeepAlive\":true}]");
        }
    }

    /* renamed from: b */
    public static int m21026b() {
        return f19446r;
    }

    /* renamed from: c */
    public static int m21027c() {
        return f19443o;
    }

    /* renamed from: d */
    public static int m21028d() {
        return f19434f;
    }

    /* renamed from: f */
    public static boolean m21030f() {
        return f19435g && f19437i;
    }

    /* renamed from: g */
    public static boolean m21031g() {
        return f19452x;
    }

    /* renamed from: h */
    public static boolean m21032h() {
        return f19439k;
    }

    /* renamed from: i */
    public static boolean m21033i() {
        return f19450v;
    }

    /* renamed from: k */
    public static boolean m21035k() {
        return f19451w;
    }

    /* renamed from: l */
    public static boolean m21036l() {
        return f19453y;
    }

    /* renamed from: m */
    public static boolean m21037m() {
        return f19445q;
    }

    /* renamed from: n */
    public static boolean m21038n() {
        return f19436h;
    }

    /* renamed from: o */
    public static boolean m21039o() {
        return f19435g;
    }

    /* renamed from: p */
    public static boolean m21040p() {
        return f19433e;
    }

    /* renamed from: q */
    public static boolean m21041q() {
        return f19449u;
    }

    /* renamed from: s */
    public static boolean m21043s() {
        return f19444p;
    }

    /* renamed from: t */
    public static boolean m21044t() {
        return f19431c;
    }

    /* renamed from: u */
    public static boolean m21045u() {
        return f19432d;
    }

    /* renamed from: x */
    public static void m21048x(boolean z9) {
        f19437i = z9;
    }

    /* renamed from: y */
    public static void m21049y(boolean z9) {
        f19452x = z9;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", f19452x);
        editorEdit.apply();
    }

    /* renamed from: L */
    public static void m21014L(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f19447s = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray(C5694c.f17705f);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i9 = 0; i9 < length; i9++) {
                String string = jSONArray.getString(i9);
                if (C2513d.m1712c(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f19447s = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse hosts failed", null, e10, new Object[0]);
        }
    }

    /* renamed from: R */
    public static void m21020R(boolean z9) {
        ALog.m1719i("anet.NetworkConfigCenter", "[setSSLEnabled]", null, "enable", Boolean.valueOf(z9));
        f19431c = z9;
    }

    /* renamed from: T */
    public static void m21022T(boolean z9) {
        ALog.m1719i("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", Boolean.valueOf(z9));
        f19432d = z9;
    }

    /* renamed from: e */
    public static void m21029e() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        f19438j = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        f19451w = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        f19452x = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
    }

    /* renamed from: j */
    public static boolean m21034j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f19441m;
        if (f19441m == null) {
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
    public static void m21050z(String str) throws JSONException {
        if (!GlobalAppRuntimeInfo.isTargetProcess()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i9 = 0; i9 < length; i9++) {
                String string = jSONArray.getString(i9);
                if (C2513d.m1712c(string)) {
                    arrayList.add(string);
                }
            }
            HttpDispatcher.getInstance().addHosts(arrayList);
        } catch (JSONException e10) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse hosts failed", null, e10, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: K */
    public static void m21013K(boolean z9) {
    }
}
