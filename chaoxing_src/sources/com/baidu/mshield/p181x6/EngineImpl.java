package com.baidu.mshield.p181x6;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p185e.C5119h;
import com.baidu.mshield.p181x6.p186f.C5120a;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5126g;
import com.baidu.mshield.p181x6.p186f.p187m.C5134c;
import com.baidu.mshield.p181x6.recv.MyReceiver;
import com.baidu.xclient.gdid.C5371a;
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
    private InterfaceC5104a mSecApi;
    private MyReceiver receiver;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static boolean isUnload = false;

    public synchronized boolean init(int i11, boolean z11) {
        isUnload = false;
        C5125f.m15976h(this.mContext);
        registerReceiver();
        C5120a.m15929b(this.mContext);
        C5120a.m15930c(this.mContext);
        C5119h.m15921a(this.mContext).m15926b();
        return true;
    }

    public synchronized void unload() {
        C5120a.m15928a(this.mContext);
        unRegister();
        C5134c.m15996b().m15999c();
        isUnload = true;
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (instance == null) {
                instance = new EngineImpl(context);
            }
        } catch (Throwable th2) {
            throw th2;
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
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    private void unRegister() {
        try {
            this.mContext.unregisterReceiver(this.receiver);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    public void bdsd(int i11, boolean z11) {
        C5119h.m15921a(this.mContext).m15925a(i11, z11);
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
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    public InterfaceC5104a getSecApi() {
        return this.mSecApi;
    }

    public void setSecImpl(InterfaceC5104a interfaceC5104a) {
        this.mSecApi = interfaceC5104a;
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

    public void uccs(int i11, int i12) {
        new C5106b(this.mContext).m15822k(i11);
        C5119h.m15921a(this.mContext).m15924a(i11, i12);
    }

    /* renamed from: ud */
    public void m15758ud(HashMap<String, String> map) {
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
                C5371a.m16966a(map);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
    }

    private EngineImpl(Context context) {
        this.mContext = context;
    }

    public void setPkgNameVersion(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            C5126g.f14520a = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            sLoadVersion = str2;
        }
    }

    public void setBusy(boolean z11) {
    }

    public void setRunStatus(int i11) {
    }
}
