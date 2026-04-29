package anet.channel.p014e;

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
public class C2436a {

    /* renamed from: a */
    private static b f1357a;

    /* renamed from: b */
    private static String f1358b;

    /* renamed from: f */
    private static SharedPreferences f1362f;

    /* renamed from: c */
    private static AtomicBoolean f1359c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f1360d = new AtomicBoolean(false);

    /* renamed from: e */
    private static long f1361e = 21600000;

    /* renamed from: g */
    private static IStrategyFilter f1363g = new C2437b();

    /* renamed from: h */
    private static AtomicInteger f1364h = new AtomicInteger(1);

    /* renamed from: i */
    private static IStrategyListener f1365i = new C2438c();

    /* renamed from: j */
    private static NetworkStatusHelper.INetworkStatusChangeListener f1366j = new C2439d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.e.a$a */
    public static class a {

        /* renamed from: a */
        long f1367a;

        /* renamed from: b */
        boolean f1368b;

        private a() {
        }

        public /* synthetic */ a(C2437b c2437b) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.e.a$b */
    public static class b {

        /* renamed from: a */
        private Map<String, a> f1369a = new ConcurrentHashMap();

        /* renamed from: a */
        private void m1506a() throws JSONException {
            C2437b c2437b = null;
            String string = C2436a.f1362f.getString("networksdk_http3_history_records", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i9);
                    a aVar = new a(c2437b);
                    String string2 = jSONObject.getString("networkUniqueId");
                    aVar.f1367a = jSONObject.getLong("time");
                    aVar.f1368b = jSONObject.getBoolean("enable");
                    if (m1507a(aVar.f1367a)) {
                        synchronized (this.f1369a) {
                            this.f1369a.put(string2, aVar);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }

        /* renamed from: b */
        public boolean m1510b(String str) {
            synchronized (this.f1369a) {
                try {
                    a aVar = this.f1369a.get(str);
                    if (aVar == null) {
                        return false;
                    }
                    return aVar.f1368b;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public b() throws JSONException {
            m1506a();
        }

        /* renamed from: a */
        public boolean m1509a(String str) {
            synchronized (this.f1369a) {
                try {
                    if (this.f1369a.get(str) == null) {
                        return true;
                    }
                    return !m1507a(r5.f1367a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: a */
        private boolean m1507a(long j9) {
            return System.currentTimeMillis() - j9 < C2436a.f1361e;
        }

        /* renamed from: a */
        public void m1508a(String str, boolean z9) {
            a aVar = new a(null);
            aVar.f1368b = z9;
            aVar.f1367a = System.currentTimeMillis();
            JSONArray jSONArray = new JSONArray();
            synchronized (this.f1369a) {
                this.f1369a.put(str, aVar);
                for (Map.Entry<String, a> entry : this.f1369a.entrySet()) {
                    String key = entry.getKey();
                    a value = entry.getValue();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("networkUniqueId", key);
                        jSONObject.put("time", value.f1367a);
                        jSONObject.put("enable", value.f1368b);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
            C2436a.f1362f.edit().putString("networksdk_http3_history_records", jSONArray.toString()).apply();
        }
    }

    /* renamed from: b */
    public static boolean m1500b() {
        b bVar = f1357a;
        if (bVar != null) {
            return bVar.m1510b(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()));
        }
        return false;
    }

    /* renamed from: a */
    public static void m1497a(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (!AwcnConfig.isHttp3Enable()) {
            ALog.m1719i("awcn.Http3ConnDetector", "startDetect", null, "http3 global config close.");
            return;
        }
        if (f1360d.get()) {
            ALog.m1718e("awcn.Http3ConnDetector", "tnet exception.", null, new Object[0]);
            return;
        }
        if (NetworkStatusHelper.isConnected()) {
            if (TextUtils.isEmpty(f1358b)) {
                ALog.m1718e("awcn.Http3ConnDetector", "startDetect", null, "host is null");
                return;
            }
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(f1358b, f1363g);
            if (connStrategyListByHost.isEmpty()) {
                ALog.m1718e("awcn.Http3ConnDetector", "startDetect", null, "http3 strategy is null.");
                return;
            }
            if (f1359c.compareAndSet(false, true)) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                    ALog.m1718e("awcn.Http3ConnDetector", "tnet init http3.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th) {
                    ALog.m1717e("awcn.Http3ConnDetector", "tnet init http3 error.", null, th, new Object[0]);
                    f1360d.set(true);
                    return;
                }
            }
            if (f1357a == null) {
                f1357a = new b();
            }
            if (f1357a.m1509a(NetworkStatusHelper.getUniqueId(networkStatus))) {
                ThreadPoolExecutorFactory.submitDetectTask(new RunnableC2440e(connStrategyListByHost, networkStatus));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static IConnStrategy m1499b(IConnStrategy iConnStrategy) {
        return new C2442g(iConnStrategy);
    }

    /* renamed from: a */
    public static void m1495a() {
        try {
            ALog.m1718e("awcn.Http3ConnDetector", "registerListener", null, "http3Enable", Boolean.valueOf(AwcnConfig.isHttp3Enable()));
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
            f1362f = defaultSharedPreferences;
            f1358b = defaultSharedPreferences.getString("http3_detector_host", "");
            m1497a(NetworkStatusHelper.getStatus());
            NetworkStatusHelper.addStatusChangeListener(f1366j);
            StrategyCenter.getInstance().registerListener(f1365i);
        } catch (Exception e10) {
            ALog.m1717e("awcn.Http3ConnDetector", "[registerListener]error", null, e10, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m1496a(long j9) {
        if (j9 < 0) {
            return;
        }
        f1361e = j9;
    }

    /* renamed from: a */
    public static void m1498a(boolean z9) {
        b bVar = f1357a;
        if (bVar != null) {
            bVar.m1508a(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()), z9);
        }
    }
}
