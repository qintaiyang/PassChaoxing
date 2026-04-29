package com.baidu.mshield.p148x6;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p152e.C4593h;
import com.baidu.mshield.p148x6.p153f.C4594a;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4600g;
import com.baidu.mshield.p148x6.p153f.p154m.C4608c;
import com.baidu.mshield.p148x6.recv.MyReceiver;
import com.baidu.xclient.gdid.C4845a;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EngineImpl {
    public static final String KEY_ACCOUNT_ID = "aid";
    public static final String KEY_ANDROID_ID = "arid";
    public static final String KEY_ANDROID_LEVEL = "arl";
    public static final String KEY_ANDROID_VERSION = "arv";
    public static final String KEY_CUID = "cuid";
    public static final String KEY_MODEL = "mod";
    public static final String KEY_OAID = "oid";
    public static final String KEY_PACKAGE = "p";
    public static final String KEY_SENSOR_LIST = "sl";
    public static final String KEY_SIGNATURE = "s";
    public static final String KEY_WIFI_STATE = "ws";
    private static EngineImpl instance = null;
    public static String sAppkey = null;
    public static String sLoadVersion = "4.2.4";
    public static String sSecKey;
    private IntentFilter alarmIntentFilter;
    private Context mContext;
    private InterfaceC4578a mSecApi;
    private MyReceiver receiver;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static boolean isUnload = false;

    public synchronized boolean init(int i9, boolean z9) {
        isUnload = false;
        C4599f.m12695h(this.mContext);
        registerReceiver();
        C4594a.m12648b(this.mContext);
        C4594a.m12649c(this.mContext);
        C4593h.m12640a(this.mContext).m12645b();
        return true;
    }

    public synchronized void unload() {
        C4594a.m12647a(this.mContext);
        unRegister();
        C4608c.m12715b().m12718c();
        isUnload = true;
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (instance == null) {
                instance = new EngineImpl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private void registerReceiver() {
        try {
            if (this.alarmIntentFilter == null) {
                this.alarmIntentFilter = new IntentFilter();
            }
            this.alarmIntentFilter.addAction("com.baidu.mshield.x6.alarm.work.zid");
            this.alarmIntentFilter.addAction("com.baidu.mshield.x6.alarm.work.finger");
            this.alarmIntentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.alarmIntentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
            MyReceiver myReceiver = new MyReceiver();
            this.receiver = myReceiver;
            this.mContext.registerReceiver(myReceiver, this.alarmIntentFilter);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    private void unRegister() {
        try {
            this.mContext.unregisterReceiver(this.receiver);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    public void bdsd(int i9, boolean z9) {
        C4593h.m12640a(this.mContext).m12644a(i9, z9);
    }

    public String bqp() {
        return "";
    }

    public String getEmulatorSig() {
        return "";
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
            C4599f.m12685b(th);
            return "";
        }
    }

    public InterfaceC4578a getSecApi() {
        return this.mSecApi;
    }

    public void setSecImpl(InterfaceC4578a interfaceC4578a) {
        this.mSecApi = interfaceC4578a;
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        sAppkey = str;
        sSecKey = str2;
        if (map != null) {
            HashMap<String, String> map2 = PROPERTY_MAP;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    public void uccs(int i9, int i10) {
        new C4580b(this.mContext).m12541k(i9);
        C4593h.m12640a(this.mContext).m12643a(i9, i10);
    }

    /* renamed from: ud */
    public void m12477ud(HashMap<String, String> map) {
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
                C4845a.m13685a(map);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
    }

    private EngineImpl(Context context) {
        this.mContext = context;
    }

    public void setPkgNameVersion(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            C4600g.f12793a = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            sLoadVersion = str2;
        }
    }

    public void setBusy(boolean z9) {
    }

    public void setRunStatus(int i9) {
    }
}
