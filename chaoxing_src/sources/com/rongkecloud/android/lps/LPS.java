package com.rongkecloud.android.lps;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.rongkecloud.android.lps.LPSServiceAIDL;
import com.rongkecloud.android.lps.util.RKCloudLog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LPS {
    static final String ACTION_LPS_AUTH_RESULT = "lps.auth.result.broadcast";
    static final String ACTION_LPS_CONNECTION_STATE_CHANGE = "lps.connection.state.change";
    static final String ACTION_LPS_MESSAGE_RECEIVE = "lps.message.receive";
    static final String ACTION_LPS_PING = "lps.ping";
    static final String ACTION_LPS_RECONNECT = "lps.reconnect";
    private static boolean IS_DEBUG = false;
    static final String KEY_AUTH_RESULT = "key.auth.result";
    static final String KEY_CONNECTION_STATE_INT = "key.connection.state.int";
    static final String LPS_MESSAGE_KEY = "lps.message.key";
    static final String LPS_MESSAGE_RETAINED = "lps.message.retained";
    static final String LPS_MESSAGE_TYPE = "lps.message.type";
    public static final String PREFIX_TYPE = "vnd.android.rongkecloud.lps/";
    private static final String TAG = "LPS";
    private static final String VERSION = "3.0.0";
    private static final Map<String, Set<RKPushMessageListener>> listeners = new HashMap();
    private static Context mContext;
    private Intent daemonServiceIntent;
    private String password;
    private String topic;
    private final String type;

    /* renamed from: ip */
    private String f113869ip = null;
    private String port = null;
    private String clientId = null;
    private LPSServiceAIDL mLPSService = null;
    private AtomicBoolean working = new AtomicBoolean(false);
    private ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.rongkecloud.android.lps.LPS.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LPS.this.log(3, "----------------ServiceConnection:onServiceConnected--begin----------------");
            LPS.this.mLPSService = LPSServiceAIDL.Stub.asInterface(iBinder);
            try {
                LPS.this.mLPSService.setDebug(LPS.IS_DEBUG);
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
            synchronized (LPS.this.working) {
                try {
                    if (!LPS.this.working.get()) {
                        LPS.this.log(5, "ServiceConnection:onServiceConnected--working was false, so do nothing.");
                    } else if (TextUtils.isEmpty(LPS.this.f113869ip)) {
                        LPS.this.log(5, "ServiceConnection:onServiceConnected--ip was null, so not call startLPS()");
                    } else {
                        LPS.this.log(4, "ServiceConnection:onServiceConnected--ip is not null, and call startLPS()");
                        LPS lps = LPS.this;
                        lps.startLPS(lps.clientId, LPS.this.f113869ip, LPS.this.port, LPS.this.password, LPS.this.topic);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            LPS.this.log(3, "----------------ServiceConnection:onServiceConnected--end----------------");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LPS.this.log(3, "----------------ServiceConnection:onServiceDisconnected--begin----------------");
            LPS.this.mLPSService = null;
            synchronized (LPS.this.working) {
                try {
                    if (!LPS.this.working.get()) {
                        LPS.this.log(5, "onServiceDisconnected--working was false, so do nothing.");
                    } else if (TextUtils.isEmpty(LPS.this.f113869ip)) {
                        LPS.this.log(5, "ServiceConnection:onServiceDisconnected--ip was null, so not call startLPS()");
                    } else {
                        LPS.this.log(4, "ServiceConnection:onServiceDisconnected--ip is not null, and call startLPS()");
                        LPS lps = LPS.this;
                        lps.startLPS(lps.clientId, LPS.this.f113869ip, LPS.this.port, LPS.this.password, LPS.this.topic);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            LPS.this.log(3, "----------------ServiceConnection:onServiceDisconnected--end----------------");
        }
    };

    private synchronized void startLPSService() {
        try {
            log(3, "----------------startLPSService--begin----------------");
            if (this.daemonServiceIntent == null) {
                this.daemonServiceIntent = new Intent(mContext, (Class<?>) RKPushService.class);
            }
            mContext.startService(this.daemonServiceIntent);
            if (this.mLPSService == null) {
                boolean zBindService = mContext.bindService(this.daemonServiceIntent, this.mServiceConnection, 1);
                log(4, "startLPSService--bind service result=" + zBindService);
                if (!zBindService) {
                    this.mLPSService = null;
                }
            } else {
                log(4, "startLPSService--not bind service because mLPSService was not null, and service was binded.");
            }
            log(3, "----------------startLPSService--end----------------");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static Context getContext() {
        return mContext;
    }

    public static String getVersion() {
        return VERSION;
    }

    public static boolean isDebug() {
        return IS_DEBUG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(int i11, String str) {
        LPSLog.log(i11, TAG, str);
    }

    public static void notifiyNPSConnectStateChange(String str, ConnectState connectState) {
        Map<String, Set<RKPushMessageListener>> map = listeners;
        synchronized (map) {
            try {
                Set<RKPushMessageListener> set = map.get(str);
                if (set != null && set.size() != 0) {
                    Iterator<RKPushMessageListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onConnectionChange(str, connectState);
                    }
                    return;
                }
                RKCloudLog.m121489w(TAG, "listener was empty, so notifiNPSConnectStateChange do nothing.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void notifiyNPSMessage(String str, String str2) {
        String str3 = TAG;
        RKCloudLog.m121487i(str3, "notifiNPSMessage type : " + str + ", message : " + str2);
        Map<String, Set<RKPushMessageListener>> map = listeners;
        synchronized (map) {
            try {
                Set<RKPushMessageListener> set = map.get(str);
                if (set != null && set.size() != 0) {
                    Iterator<RKPushMessageListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onReciveMessage(str, str2);
                    }
                    return;
                }
                RKCloudLog.m121489w(str3, "listener was empty, so notifiNPSMessage do nothing.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void notifyNPSAuthResult(String str, boolean z11) {
        Map<String, Set<RKPushMessageListener>> map = listeners;
        synchronized (map) {
            try {
                Set<RKPushMessageListener> set = map.get(str);
                if (set != null && set.size() != 0) {
                    Iterator<RKPushMessageListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onReciveAuthResult(str, z11);
                    }
                    return;
                }
                RKCloudLog.m121489w(TAG, "listener was empty, so notifyNPSAuthResult do nothing.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setContext(Context context) {
        if (context != null) {
            mContext = context.getApplicationContext();
        }
    }

    public static void setDebug(boolean z11) {
        IS_DEBUG = z11;
    }

    private boolean stopLPS() {
        log(3, "----------------stopLPS--begin----------------");
        try {
            LPSServiceAIDL lPSServiceAIDL = this.mLPSService;
            if (lPSServiceAIDL != null) {
                lPSServiceAIDL.disconnect(this.type);
            }
            log(3, "----------------stopLPS--end----------------");
            return true;
        } catch (RemoteException e11) {
            log(5, "stopLPS--disconnect exception, info=" + e11.getMessage());
            e11.getStackTrace();
            return false;
        }
    }

    public ConnectState getConnectState() {
        LPSServiceAIDL lPSServiceAIDL = this.mLPSService;
        if (lPSServiceAIDL == null) {
            return ConnectState.CONNECTING;
        }
        try {
            return ConnectState.valueOf(lPSServiceAIDL.getConnectState(this.type));
        } catch (RemoteException e11) {
            log(5, "startLPS--connect exception, info=" + e11.getMessage());
            e11.getStackTrace();
            return ConnectState.CONNECTING;
        }
    }

    public void init(Context context, String str, String str2, String str3, String str4, String str5) {
        synchronized (this.working) {
            this.working.set(true);
            log(3, "----------------init--begin----------------");
            mContext = context;
            this.clientId = str;
            this.f113869ip = str2;
            this.port = str3;
            this.password = str4;
            this.topic = str5;
            log(3, "init--context=" + mContext);
            log(3, "----------------init--end----------------");
        }
    }

    public boolean startLPS(String str, String str2, String str3, String str4, String str5) {
        log(3, "----------------startLPS--begin----------------");
        log(3, String.format("startLPS--clientId=%s, ip=%s, port=%s", str, str2, str3));
        this.f113869ip = str2;
        this.port = str3;
        this.clientId = str;
        this.password = str4;
        this.topic = str5;
        if (this.mLPSService == null) {
            log(3, "startLPS--remote service is not connect, then start service and return false.");
            startLPSService();
            return false;
        }
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str5)) {
                this.mLPSService.connect(this.type, str2, str3, str, str4, str5);
                log(3, "----------------startLPS--end----------------");
                return true;
            }
            log(5, "startLPS--but connect info not complete.");
            return false;
        } catch (RemoteException e11) {
            log(5, "startLPS--connect exception, info=" + e11.getMessage());
            e11.getStackTrace();
            return false;
        }
    }

    public void unInit() {
        synchronized (this.working) {
            this.working.set(false);
            log(3, "----------------unInit--begin---------------- type = " + this.type);
            stopLPS();
            log(3, "----------------unInit--end----------------type = " + this.type);
        }
    }

    public LPS(String str) {
        this.type = str;
    }

    public static boolean registerNPSMessageListener(String str, RKPushMessageListener rKPushMessageListener) {
        if (!TextUtils.isEmpty(str) && rKPushMessageListener != null) {
            Map<String, Set<RKPushMessageListener>> map = listeners;
            synchronized (map) {
                try {
                    Set<RKPushMessageListener> hashSet = map.get(str);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(str, hashSet);
                    }
                    hashSet.add(rKPushMessageListener);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        LPSLog.log(5, TAG, "type = " + str + " or listener was null, so registerNPSMessageListener do nothing.");
        return false;
    }

    public static boolean unRegisterNPSMessageListener(String str, RKPushMessageListener rKPushMessageListener) {
        if (!TextUtils.isEmpty(str) && rKPushMessageListener != null) {
            Map<String, Set<RKPushMessageListener>> map = listeners;
            synchronized (map) {
                try {
                    Set<RKPushMessageListener> set = map.get(str);
                    if (set == null) {
                        return false;
                    }
                    return set.remove(rKPushMessageListener);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        LPSLog.log(5, TAG, "type = " + str + " or listener was null, so unRegisterNPSMessageListener do nothing.");
        return false;
    }
}
