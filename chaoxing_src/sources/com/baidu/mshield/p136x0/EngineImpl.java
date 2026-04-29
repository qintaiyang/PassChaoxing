package com.baidu.mshield.p136x0;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.p137c.C4549a;
import com.baidu.mshield.p136x0.p137c.C4551c;
import com.baidu.mshield.p136x0.p138d.C4553b;
import com.baidu.mshield.p136x0.p138d.C4554c;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p138d.C4556e;
import com.baidu.mshield.p136x0.p138d.C4558g;
import com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b;
import com.baidu.mshield.p136x0.p138d.p139h.C4562d;
import com.baidu.mshield.p136x0.p140e.C4563a;
import com.baidu.mshield.p136x0.p142g.C4566a;
import com.baidu.mshield.p136x0.p143h.C4567a;
import com.baidu.mshield.p136x0.p145j.C4572a;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p136x0.p147l.C4576c;
import com.baidu.mshield.p136x0.receiver.ReceiverWork;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.xclient.gdid.C4845a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EngineImpl {
    public static final String KEY_ACCOUNT_ID = "aid";
    public static final String KEY_ANDROID_ID = "arid";
    public static final String KEY_ANDROID_LEVEL = "arl";
    public static final String KEY_ANDROID_VERSION = "arv";
    public static final String KEY_CUID = "cuid";
    public static final String KEY_MODEL = "mod";
    public static final String KEY_PACKAGE = "p";
    public static final String KEY_SENSOR_LIST = "sl";
    public static final String KEY_SIGNATURE = "s";
    public static final String KEY_WIFI_STATE = "ws";
    public static boolean isUnload = false;
    public static Context mContext = null;
    public static String sAppkey = "";
    private static EngineImpl sInstance = null;
    public static boolean sIsArm = true;
    public static boolean sIsX86 = false;
    public static String sSecKey = "";
    public String ids = "{}";
    private IntentFilter mSecAlarmFilter;
    private IntentFilter mSecSystemFilter;
    private C4574a pref;
    private ReceiverWork secReceiver;
    private C4576c sofirePreferences;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static int sScreenStatus = 1;
    public static String sLoadVersion = C4547a.f12646c;
    public static String secName = C4547a.f12647d;
    public static String secPackageName = C4547a.f12644a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.EngineImpl$a */
    public class RunnableC4545a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f12640a;

        /* renamed from: b */
        public final /* synthetic */ boolean f12641b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4545a(int i9, boolean z9) {
            this.f12640a = i9;
            this.f12641b = z9;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EngineImpl.this.doInit(this.f12640a, this.f12641b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.EngineImpl$b */
    public class C4546b extends AbstractC4560b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mshield.x0.EngineImpl$b$a */
        public class a extends TimerTask {
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C4555d.m12321b(EngineImpl.mContext);
            }

            public a(C4546b c4546b) {
            }
        }

        public C4546b() {
        }

        @Override // com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b
        /* renamed from: a */
        public void mo12281a() {
            try {
                C4510a.m12010b("setAliveDate");
                C4555d.m12343q(EngineImpl.mContext);
                C4555d.m12311a(EngineImpl.mContext.getApplicationContext(), C4547a.f12647d, C4547a.f12644a, EngineImpl.sLoadVersion, "1001003", "1001002");
                if (EngineImpl.this.pref.m12438d("1001003").equals("")) {
                    new Timer().schedule(new a(this), 60000L);
                } else {
                    C4555d.m12321b(EngineImpl.mContext);
                }
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInit(int i9, boolean z9) {
        try {
            isUnload = false;
            C4555d.m12339m(mContext);
            C4845a.m13683a(mContext, sAppkey, sSecKey);
            this.pref.m12452g(sLoadVersion);
            registerReceiver();
            C4553b.m12294a(mContext, true);
            initReport();
            setAlarms();
            C4549a.m12283a(mContext);
            C4551c.m12289a(mContext);
            com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).init(i9, z9);
            com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).setSecImpl(new C4548b());
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public int adm(String str) {
        return 0;
    }

    public int aen(String str) {
        return 0;
    }

    public String ice() {
        return ice(-1);
    }

    public synchronized boolean init(int i9, boolean z9) {
        new Thread(new RunnableC4545a(i9, z9)).start();
        return true;
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new EngineImpl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    private void handleTokenLogic() {
        try {
            if (C4555d.m12316a(mContext, "plc95", false, this.pref)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C4580b c4580b = new C4580b(mContext);
                String strM12480B = c4580b.m12480B();
                int iM12567w = c4580b.m12567w();
                int iM12565v = c4580b.m12565v();
                JSONArray jSONArray = TextUtils.isEmpty(strM12480B) ? new JSONArray() : new JSONArray(strM12480B);
                if (jSONArray.length() + 1 > iM12567w) {
                    jSONArray.remove(0);
                }
                StringBuilder sb = new StringBuilder();
                int i9 = iM12565v + 1;
                sb.append(i9);
                sb.append("#");
                sb.append(this.sofirePreferences.m12469d());
                sb.append("#");
                sb.append(jCurrentTimeMillis);
                jSONArray.put(sb.toString());
                c4580b.m12497a(i9);
                c4580b.m12539j(jSONArray.toString());
                String strM12471e = this.sofirePreferences.m12471e();
                long jM12460o = this.pref.m12460o();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C4555d.m12310a(mContext, "plc95", new C4554c(), this.pref);
                long j9 = r7.f12663d * 60000;
                if (TextUtils.isEmpty(strM12471e)) {
                    new C4567a().m12389a(mContext, 6, 1, j9);
                    this.pref.m12448f(jCurrentTimeMillis2);
                } else if (jCurrentTimeMillis2 - jM12460o >= j9) {
                    this.sofirePreferences.m12470d(strM12471e);
                    this.sofirePreferences.m12472e("");
                    this.pref.m12448f(jCurrentTimeMillis2);
                    new C4567a().m12389a(mContext, 6, 1, j9);
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    private void registerReceiver() {
        try {
            this.secReceiver = new ReceiverWork();
            if (this.mSecAlarmFilter == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.mSecAlarmFilter = intentFilter;
                intentFilter.addAction("com.baidu.mshield.x0.alarm.action");
                mContext.registerReceiver(this.secReceiver, this.mSecAlarmFilter);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    private void setAlarms() {
        long jCurrentTimeMillis;
        try {
            C4574a c4574a = new C4574a(mContext);
            C4553b.m12294a(mContext, false);
            long jM12459n = c4574a.m12459n();
            if (jM12459n == 0) {
                jCurrentTimeMillis = C4553b.m12295b(mContext) * 60000;
                c4574a.m12444e(System.currentTimeMillis() + jCurrentTimeMillis);
            } else {
                jCurrentTimeMillis = jM12459n - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 50;
                }
            }
            C4553b.m12291a(mContext, jCurrentTimeMillis);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public String getAidFWM() {
        return C4556e.m12346a(mContext);
    }

    public String getIccFWM() {
        return "";
    }

    public String getIds() {
        return this.ids;
    }

    public String getImeFWM() {
        return "";
    }

    public String getImsFWM() {
        return "";
    }

    public String getMaFWM() {
        return "";
    }

    public String getNui() {
        return C4558g.m12348b(mContext);
    }

    public String getPropertyByType(String str) {
        try {
            HashMap<String, String> map = PROPERTY_MAP;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } finally {
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    public int gpol() {
        return C4572a.m12408a(mContext).m12410a((C4572a.b) null, false);
    }

    public String ice(int i9) {
        return ice("", i9);
    }

    public String mqa(int i9, String str, int i10) {
        return "";
    }

    public void reportAlive() {
        C4555d.m12321b(mContext);
    }

    public void sendWMCrashLog(int i9) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", i9);
            jSONArray.put(jSONObject);
            C4555d.m12312a(mContext, jSONArray, "1001133");
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public void setPkgNameVersion(String str, String str2) {
        try {
            C4510a.m12010b("p : " + str + " : v : " + str2);
            com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).setPkgNameVersion(str, str2);
            if (!TextUtils.isEmpty(str)) {
                C4547a.f12644a = str;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            sLoadVersion = str2;
            this.pref.m12452g(str2);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public void setRunStatus(int i9) {
        try {
            this.pref.m12443e(i9);
            com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).setRunStatus(i9);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        try {
            C4510a.m12010b("a : " + str + " s : " + str2);
            com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).setSecurityVerifyInfo(str, str2, map);
            C4845a.m13684a(mContext, str, str2, map);
            sAppkey = str;
            sSecKey = str2;
            if (map != null) {
                HashMap<String, String> map2 = PROPERTY_MAP;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public Boolean stop() {
        return Boolean.TRUE;
    }

    /* renamed from: ud */
    public void m12280ud(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (PROPERTY_MAP) {
                    try {
                        for (String str : map.keySet()) {
                            PROPERTY_MAP.put(str, map.get(str));
                        }
                    } finally {
                    }
                }
                com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).m12477ud(map);
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
    }

    public void unload() {
        try {
            mContext.unregisterReceiver(this.secReceiver);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        C4553b.m12290a(mContext);
        stop();
        C4563a.m12364a().m12367b();
        C4845a.m13692c();
        C4562d.m12360b().m12363c();
        com.baidu.mshield.p148x6.EngineImpl.getInstance(mContext).unload();
        isUnload = true;
    }

    public String uqi() {
        return "";
    }

    public String xgz(String str) {
        return "";
    }

    private EngineImpl(Context context) {
        mContext = context;
        this.pref = new C4574a(context);
        this.sofirePreferences = new C4576c(context);
    }

    private void initReport() {
        C4562d.m12360b().m12362a(new C4546b());
    }

    public String gtdid() {
        try {
            return C4845a.m13687b();
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    public String ice(String str, int i9) {
        return ice(str, i9, "");
    }

    public String ice(String str, int i9, String str2) {
        handleTokenLogic();
        return C4566a.m12375a(mContext, str, i9, str2);
    }

    public void setBusy(boolean z9) {
    }
}
