package p052o;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2512d;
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
import p051n.C2893a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2896b {

    /* renamed from: a */
    public static final String f3842a = "SERVICE_OPTIMIZE";

    /* renamed from: b */
    public static final String f3843b = "SESSION_ASYNC_OPTIMIZE";

    /* renamed from: c */
    public static volatile boolean f3844c = true;

    /* renamed from: d */
    public static volatile boolean f3845d = true;

    /* renamed from: e */
    public static volatile boolean f3846e = true;

    /* renamed from: f */
    public static volatile int f3847f = 5;

    /* renamed from: g */
    public static volatile boolean f3848g = true;

    /* renamed from: h */
    public static volatile boolean f3849h = true;

    /* renamed from: i */
    public static volatile boolean f3850i;

    /* renamed from: j */
    public static volatile long f3851j;

    /* renamed from: k */
    public static volatile boolean f3852k;

    /* renamed from: l */
    public static volatile ConcurrentHashMap<String, List<String>> f3853l;

    /* renamed from: m */
    public static volatile CopyOnWriteArrayList<String> f3854m;

    /* renamed from: n */
    public static final List<String> f3855n = new ArrayList();

    /* renamed from: o */
    public static volatile int f3856o = 10000;

    /* renamed from: p */
    public static volatile boolean f3857p = true;

    /* renamed from: q */
    public static volatile boolean f3858q = false;

    /* renamed from: r */
    public static volatile int f3859r = 60000;

    /* renamed from: s */
    public static volatile CopyOnWriteArrayList<String> f3860s = null;

    /* renamed from: t */
    public static volatile ConcurrentHashMap<String, List<String>> f3861t = null;

    /* renamed from: u */
    public static volatile boolean f3862u = true;

    /* renamed from: v */
    public static volatile boolean f3863v = false;

    /* renamed from: w */
    public static volatile boolean f3864w = false;

    /* renamed from: x */
    public static volatile boolean f3865x = true;

    /* renamed from: y */
    public static volatile boolean f3866y = true;

    /* renamed from: z */
    public static volatile InterfaceC2895a f3867z;

    /* renamed from: G */
    public static void m4175G(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f3861t = null;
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
                    if (ProxyConfig.MATCH_ALL_SCHEMES.equals(obj)) {
                        concurrentHashMap.put(next, f3855n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i2 = 0; i2 < length; i2++) {
                            Object obj2 = jSONArray.get(i2);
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
        } catch (JSONException e2) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e2, new Object[0]);
        }
        f3861t = concurrentHashMap;
    }

    /* renamed from: U */
    public static void m4189U(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f3854m = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3854m = copyOnWriteArrayList;
        } catch (JSONException e2) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse bizId failed", null, e2, new Object[0]);
        }
    }

    /* renamed from: V */
    public static void m4190V(String str) throws JSONException {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f3853l = null;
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
                    if (ProxyConfig.MATCH_ALL_SCHEMES.equals(obj)) {
                        concurrentHashMap.put(next, f3855n);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i2 = 0; i2 < length; i2++) {
                            Object obj2 = jSONArray.get(i2);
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
        } catch (JSONException e2) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse jsonObject failed", null, e2, new Object[0]);
        }
        f3853l = concurrentHashMap;
    }

    /* renamed from: r */
    public static boolean m4208r(RequestStatistic requestStatistic) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (requestStatistic == null || (copyOnWriteArrayList = f3860s) == null || TextUtils.isEmpty(requestStatistic.host)) {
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
    public static boolean m4212v(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f3861t) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f3855n) {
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
    public static boolean m4213w(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (httpUrl == null || (concurrentHashMap = f3853l) == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        if (list == f3855n) {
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
    public static void m4169A(int i2) {
        f3859r = i2;
    }

    /* renamed from: B */
    public static void m4170B(boolean z) {
        f3852k = z;
    }

    /* renamed from: C */
    public static void m4171C(boolean z) {
        f3863v = z;
    }

    /* renamed from: D */
    public static void m4172D(long j2) {
        if (j2 != f3851j) {
            ALog.m1719i("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f3851j), "new", Long.valueOf(j2));
            f3851j = j2;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f3851j);
            editorEdit.apply();
            C2893a.m4165b();
        }
    }

    /* renamed from: E */
    public static void m4173E(boolean z) {
        f3864w = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", f3864w);
        editorEdit.apply();
    }

    /* renamed from: F */
    public static void m4174F(boolean z) {
        f3866y = z;
    }

    /* renamed from: H */
    public static void m4176H(boolean z) {
        f3858q = z;
    }

    /* renamed from: I */
    public static void m4177I(boolean z) {
        f3849h = z;
    }

    /* renamed from: J */
    public static void m4178J(boolean z) {
        f3848g = z;
    }

    /* renamed from: M */
    public static void m4181M(InterfaceC2895a interfaceC2895a) {
        if (f3867z != null) {
            f3867z.unRegister();
        }
        if (interfaceC2895a != null) {
            interfaceC2895a.register();
        }
        f3867z = interfaceC2895a;
    }

    /* renamed from: N */
    public static void m4182N(boolean z) {
        f3846e = z;
    }

    /* renamed from: O */
    public static void m4183O(boolean z) {
        f3862u = z;
    }

    /* renamed from: P */
    public static void m4184P(int i2) {
        f3856o = i2;
    }

    /* renamed from: Q */
    public static void m4185Q(boolean z) {
        f3857p = z;
    }

    /* renamed from: S */
    public static void m4187S(int i2) {
        f3847f = i2;
    }

    /* renamed from: a */
    public static void m4191a(boolean z) {
        if (!z) {
            m4176H(false);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(6);
        } else {
            m4176H(true);
            ThreadPoolExecutorFactory.setNormalExecutorPoolSize(16);
            AwcnConfig.registerPresetSessions("[{\"host\":\"trade-acs.m.taobao.com\", \"protocol\":\"http2\", \"rtt\":\"0rtt\", \"publicKey\": \"acs\", \"isKeepAlive\":true}]");
        }
    }

    /* renamed from: b */
    public static int m4192b() {
        return f3859r;
    }

    /* renamed from: c */
    public static int m4193c() {
        return f3856o;
    }

    /* renamed from: d */
    public static int m4194d() {
        return f3847f;
    }

    /* renamed from: f */
    public static boolean m4196f() {
        return f3848g && f3850i;
    }

    /* renamed from: g */
    public static boolean m4197g() {
        return f3865x;
    }

    /* renamed from: h */
    public static boolean m4198h() {
        return f3852k;
    }

    /* renamed from: i */
    public static boolean m4199i() {
        return f3863v;
    }

    /* renamed from: k */
    public static boolean m4201k() {
        return f3864w;
    }

    /* renamed from: l */
    public static boolean m4202l() {
        return f3866y;
    }

    /* renamed from: m */
    public static boolean m4203m() {
        return f3858q;
    }

    /* renamed from: n */
    public static boolean m4204n() {
        return f3849h;
    }

    /* renamed from: o */
    public static boolean m4205o() {
        return f3848g;
    }

    /* renamed from: p */
    public static boolean m4206p() {
        return f3846e;
    }

    /* renamed from: q */
    public static boolean m4207q() {
        return f3862u;
    }

    /* renamed from: s */
    public static boolean m4209s() {
        return f3857p;
    }

    /* renamed from: t */
    public static boolean m4210t() {
        return f3844c;
    }

    /* renamed from: u */
    public static boolean m4211u() {
        return f3845d;
    }

    /* renamed from: x */
    public static void m4214x(boolean z) {
        f3850i = z;
    }

    /* renamed from: y */
    public static void m4215y(boolean z) {
        f3865x = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", f3865x);
        editorEdit.apply();
    }

    /* renamed from: L */
    public static void m4180L(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f3860s = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("host");
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                if (C2512d.m1712c(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f3860s = copyOnWriteArrayList;
        } catch (JSONException e2) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse hosts failed", null, e2, new Object[0]);
        }
    }

    /* renamed from: R */
    public static void m4186R(boolean z) {
        ALog.m1719i("anet.NetworkConfigCenter", "[setSSLEnabled]", null, "enable", Boolean.valueOf(z));
        f3844c = z;
    }

    /* renamed from: T */
    public static void m4188T(boolean z) {
        ALog.m1719i("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", Boolean.valueOf(z));
        f3845d = z;
    }

    /* renamed from: e */
    public static void m4195e() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        f3851j = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        f3864w = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        f3865x = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
    }

    /* renamed from: j */
    public static boolean m4200j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f3854m;
        if (f3854m == null) {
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
    public static void m4216z(String str) throws JSONException {
        if (!GlobalAppRuntimeInfo.isTargetProcess()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                if (C2512d.m1712c(string)) {
                    arrayList.add(string);
                }
            }
            HttpDispatcher.getInstance().addHosts(arrayList);
        } catch (JSONException e2) {
            ALog.m1717e("anet.NetworkConfigCenter", "parse hosts failed", null, e2, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: K */
    public static void m4179K(boolean z) {
    }
}
