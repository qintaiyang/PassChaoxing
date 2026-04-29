package com.baidu.mshield.p169x0;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.p170c.C5075a;
import com.baidu.mshield.p169x0.p170c.C5077c;
import com.baidu.mshield.p169x0.p171d.C5079b;
import com.baidu.mshield.p169x0.p171d.C5080c;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p171d.C5082e;
import com.baidu.mshield.p169x0.p171d.C5084g;
import com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b;
import com.baidu.mshield.p169x0.p171d.p172h.C5088d;
import com.baidu.mshield.p169x0.p173e.C5089a;
import com.baidu.mshield.p169x0.p175g.C5092a;
import com.baidu.mshield.p169x0.p176h.C5093a;
import com.baidu.mshield.p169x0.p178j.C5098a;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p169x0.p180l.C5102c;
import com.baidu.mshield.p169x0.receiver.ReceiverWork;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.xclient.gdid.C5371a;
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
    private C5100a pref;
    private ReceiverWork secReceiver;
    private C5102c sofirePreferences;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static int sScreenStatus = 1;
    public static String sLoadVersion = C5073a.f14373c;
    public static String secName = C5073a.f14374d;
    public static String secPackageName = C5073a.f14371a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.EngineImpl$a */
    public class RunnableC5071a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f14367a;

        /* renamed from: b */
        public final /* synthetic */ boolean f14368b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5071a(int i11, boolean z11) {
            this.f14367a = i11;
            this.f14368b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EngineImpl.this.doInit(this.f14367a, this.f14368b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.EngineImpl$b */
    public class C5072b extends AbstractC5086b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mshield.x0.EngineImpl$b$a */
        public class a extends TimerTask {
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C5081d.m15602b(EngineImpl.mContext);
            }

            public a(C5072b c5072b) {
            }
        }

        public C5072b() {
        }

        @Override // com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b
        /* renamed from: a */
        public void mo15562a() {
            try {
                C5036a.m15291b("setAliveDate");
                C5081d.m15624q(EngineImpl.mContext);
                C5081d.m15592a(EngineImpl.mContext.getApplicationContext(), C5073a.f14374d, C5073a.f14371a, EngineImpl.sLoadVersion, "1001003", "1001002");
                if (EngineImpl.this.pref.m15719d("1001003").equals("")) {
                    new Timer().schedule(new a(this), 60000L);
                } else {
                    C5081d.m15602b(EngineImpl.mContext);
                }
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInit(int i11, boolean z11) {
        try {
            isUnload = false;
            C5081d.m15620m(mContext);
            C5371a.m16964a(mContext, sAppkey, sSecKey);
            this.pref.m15733g(sLoadVersion);
            registerReceiver();
            C5079b.m15575a(mContext, true);
            initReport();
            setAlarms();
            C5075a.m15564a(mContext);
            C5077c.m15570a(mContext);
            com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).init(i11, z11);
            com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).setSecImpl(new C5074b());
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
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

    public synchronized boolean init(int i11, boolean z11) {
        new Thread(new RunnableC5071a(i11, z11)).start();
        return true;
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new EngineImpl(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private void handleTokenLogic() {
        try {
            if (C5081d.m15597a(mContext, "plc95", false, this.pref)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C5106b c5106b = new C5106b(mContext);
                String strM15761B = c5106b.m15761B();
                int iM15848w = c5106b.m15848w();
                int iM15846v = c5106b.m15846v();
                JSONArray jSONArray = TextUtils.isEmpty(strM15761B) ? new JSONArray() : new JSONArray(strM15761B);
                if (jSONArray.length() + 1 > iM15848w) {
                    jSONArray.remove(0);
                }
                StringBuilder sb2 = new StringBuilder();
                int i11 = iM15846v + 1;
                sb2.append(i11);
                sb2.append("#");
                sb2.append(this.sofirePreferences.m15750d());
                sb2.append("#");
                sb2.append(jCurrentTimeMillis);
                jSONArray.put(sb2.toString());
                c5106b.m15778a(i11);
                c5106b.m15820j(jSONArray.toString());
                String strM15752e = this.sofirePreferences.m15752e();
                long jM15741o = this.pref.m15741o();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C5081d.m15591a(mContext, "plc95", new C5080c(), this.pref);
                long j11 = r7.f14390d * 60000;
                if (TextUtils.isEmpty(strM15752e)) {
                    new C5093a().m15670a(mContext, 6, 1, j11);
                    this.pref.m15729f(jCurrentTimeMillis2);
                } else if (jCurrentTimeMillis2 - jM15741o >= j11) {
                    this.sofirePreferences.m15751d(strM15752e);
                    this.sofirePreferences.m15753e("");
                    this.pref.m15729f(jCurrentTimeMillis2);
                    new C5093a().m15670a(mContext, 6, 1, j11);
                }
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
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
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    private void setAlarms() {
        long jCurrentTimeMillis;
        try {
            C5100a c5100a = new C5100a(mContext);
            C5079b.m15575a(mContext, false);
            long jM15740n = c5100a.m15740n();
            if (jM15740n == 0) {
                jCurrentTimeMillis = C5079b.m15576b(mContext) * 60000;
                c5100a.m15725e(System.currentTimeMillis() + jCurrentTimeMillis);
            } else {
                jCurrentTimeMillis = jM15740n - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 50;
                }
            }
            C5079b.m15572a(mContext, jCurrentTimeMillis);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public String getAidFWM() {
        return C5082e.m15627a(mContext);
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
        return C5084g.m15629b(mContext);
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
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    public int gpol() {
        return C5098a.m15689a(mContext).m15691a((C5098a.b) null, false);
    }

    public String ice(int i11) {
        return ice("", i11);
    }

    public String mqa(int i11, String str, int i12) {
        return "";
    }

    public void reportAlive() {
        C5081d.m15602b(mContext);
    }

    public void sendWMCrashLog(int i11) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", i11);
            jSONArray.put(jSONObject);
            C5081d.m15593a(mContext, jSONArray, "1001133");
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public void setPkgNameVersion(String str, String str2) {
        try {
            C5036a.m15291b("p : " + str + " : v : " + str2);
            com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).setPkgNameVersion(str, str2);
            if (!TextUtils.isEmpty(str)) {
                C5073a.f14371a = str;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            sLoadVersion = str2;
            this.pref.m15733g(str2);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public void setRunStatus(int i11) {
        try {
            this.pref.m15724e(i11);
            com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).setRunStatus(i11);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        try {
            C5036a.m15291b("a : " + str + " s : " + str2);
            com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).setSecurityVerifyInfo(str, str2, map);
            C5371a.m16965a(mContext, str, str2, map);
            sAppkey = str;
            sSecKey = str2;
            if (map != null) {
                HashMap<String, String> map2 = PROPERTY_MAP;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public Boolean stop() {
        return Boolean.TRUE;
    }

    /* renamed from: ud */
    public void m15561ud(HashMap<String, String> map) {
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
                com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).m15758ud(map);
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
    }

    public void unload() {
        try {
            mContext.unregisterReceiver(this.secReceiver);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        C5079b.m15571a(mContext);
        stop();
        C5089a.m15645a().m15648b();
        C5371a.m16973c();
        C5088d.m15641b().m15644c();
        com.baidu.mshield.p181x6.EngineImpl.getInstance(mContext).unload();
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
        this.pref = new C5100a(context);
        this.sofirePreferences = new C5102c(context);
    }

    private void initReport() {
        C5088d.m15641b().m15643a(new C5072b());
    }

    public String gtdid() {
        try {
            return C5371a.m16968b();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    public String ice(String str, int i11) {
        return ice(str, i11, "");
    }

    public String ice(String str, int i11, String str2) {
        handleTokenLogic();
        return C5092a.m15656a(mContext, str, i11, str2);
    }

    public void setBusy(boolean z11) {
    }
}
