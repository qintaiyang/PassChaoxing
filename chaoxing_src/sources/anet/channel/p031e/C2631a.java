package anet.channel.p031e;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.chaoxing.mobile.office.utils.C20074a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2631a {

    /* renamed from: a */
    private static b f2087a;

    /* renamed from: b */
    private static String f2088b;

    /* renamed from: f */
    private static SharedPreferences f2092f;

    /* renamed from: c */
    private static AtomicBoolean f2089c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f2090d = new AtomicBoolean(false);

    /* renamed from: e */
    private static long f2091e = C20074a.f73705f;

    /* renamed from: g */
    private static IStrategyFilter f2093g = new C2632b();

    /* renamed from: h */
    private static AtomicInteger f2094h = new AtomicInteger(1);

    /* renamed from: i */
    private static IStrategyListener f2095i = new C2633c();

    /* renamed from: j */
    private static NetworkStatusHelper.INetworkStatusChangeListener f2096j = new C2634d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.e.a$a */
    public static class a {

        /* renamed from: a */
        long f2097a;

        /* renamed from: b */
        boolean f2098b;

        private a() {
        }

        public /* synthetic */ a(C2632b c2632b) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.e.a$b */
    public static class b {

        /* renamed from: a */
        private Map<String, a> f2099a = new ConcurrentHashMap();

        /* renamed from: a */
        private void m2442a() {
            C2632b c2632b = null;
            String string = C2631a.f2092f.getString("networksdk_http3_history_records", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                    a aVar = new a(c2632b);
                    String string2 = jSONObject.getString("networkUniqueId");
                    aVar.f2097a = jSONObject.getLong("time");
                    aVar.f2098b = jSONObject.getBoolean("enable");
                    if (m2443a(aVar.f2097a)) {
                        synchronized (this.f2099a) {
                            this.f2099a.put(string2, aVar);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }

        /* renamed from: b */
        public boolean m2446b(String str) {
            synchronized (this.f2099a) {
                try {
                    a aVar = this.f2099a.get(str);
                    if (aVar == null) {
                        return false;
                    }
                    return aVar.f2098b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b() {
            m2442a();
        }

        /* renamed from: a */
        public boolean m2445a(String str) {
            synchronized (this.f2099a) {
                try {
                    if (this.f2099a.get(str) == null) {
                        return true;
                    }
                    return !m2443a(r5.f2097a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        private boolean m2443a(long j11) {
            return System.currentTimeMillis() - j11 < C2631a.f2091e;
        }

        /* renamed from: a */
        public void m2444a(String str, boolean z11) {
            a aVar = new a(null);
            aVar.f2098b = z11;
            aVar.f2097a = System.currentTimeMillis();
            JSONArray jSONArray = new JSONArray();
            synchronized (this.f2099a) {
                this.f2099a.put(str, aVar);
                for (Map.Entry<String, a> entry : this.f2099a.entrySet()) {
                    String key = entry.getKey();
                    a value = entry.getValue();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("networkUniqueId", key);
                        jSONObject.put("time", value.f2097a);
                        jSONObject.put("enable", value.f2098b);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            C2631a.f2092f.edit().putString("networksdk_http3_history_records", jSONArray.toString()).apply();
        }
    }

    /* renamed from: b */
    public static boolean m2436b() {
        b bVar = f2087a;
        if (bVar != null) {
            return bVar.m2446b(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()));
        }
        return false;
    }

    /* renamed from: a */
    public static void m2433a(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (!AwcnConfig.isHttp3Enable()) {
            ALog.m2655i("awcn.Http3ConnDetector", "startDetect", null, "http3 global config close.");
            return;
        }
        if (f2090d.get()) {
            ALog.m2654e("awcn.Http3ConnDetector", "tnet exception.", null, new Object[0]);
            return;
        }
        if (NetworkStatusHelper.isConnected()) {
            if (TextUtils.isEmpty(f2088b)) {
                ALog.m2654e("awcn.Http3ConnDetector", "startDetect", null, "host is null");
                return;
            }
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(f2088b, f2093g);
            if (connStrategyListByHost.isEmpty()) {
                ALog.m2654e("awcn.Http3ConnDetector", "startDetect", null, "http3 strategy is null.");
                return;
            }
            if (f2089c.compareAndSet(false, true)) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                    ALog.m2654e("awcn.Http3ConnDetector", "tnet init http3.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th2) {
                    ALog.m2653e("awcn.Http3ConnDetector", "tnet init http3 error.", null, th2, new Object[0]);
                    f2090d.set(true);
                    return;
                }
            }
            if (f2087a == null) {
                f2087a = new b();
            }
            if (f2087a.m2445a(NetworkStatusHelper.getUniqueId(networkStatus))) {
                ThreadPoolExecutorFactory.submitDetectTask(new RunnableC2635e(connStrategyListByHost, networkStatus));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static IConnStrategy m2435b(IConnStrategy iConnStrategy) {
        return new C2637g(iConnStrategy);
    }

    /* renamed from: a */
    public static void m2431a() {
        try {
            ALog.m2654e("awcn.Http3ConnDetector", "registerListener", null, "http3Enable", Boolean.valueOf(AwcnConfig.isHttp3Enable()));
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
            f2092f = defaultSharedPreferences;
            f2088b = defaultSharedPreferences.getString("http3_detector_host", "");
            m2433a(NetworkStatusHelper.getStatus());
            NetworkStatusHelper.addStatusChangeListener(f2096j);
            StrategyCenter.getInstance().registerListener(f2095i);
        } catch (Exception e11) {
            ALog.m2653e("awcn.Http3ConnDetector", "[registerListener]error", null, e11, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m2432a(long j11) {
        if (j11 < 0) {
            return;
        }
        f2091e = j11;
    }

    /* renamed from: a */
    public static void m2434a(boolean z11) {
        b bVar = f2087a;
        if (bVar != null) {
            bVar.m2444a(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()), z11);
        }
    }
}
