package com.rongkecloud.android.lps;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.RemoteException;
import com.rongkecloud.android.lps.LPSServiceAIDL;
import com.rongkecloud.android.lps.NPSConnect;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKPushService extends Service implements NPSConnect.OnRemoveListener {
    private static final String TAG = "RKPushService";
    private final Map<String, NPSConnect> map = new HashMap();
    private BroadcastReceiver netDetec = new BroadcastReceiver() { // from class: com.rongkecloud.android.lps.RKPushService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            RKPushService.this.writeLog(3, "----------------BroadcastReceiver:onReceive--begin----------------");
            String action = intent.getAction();
            RKPushService.this.writeLog(3, "BroadcastReceiver:onReceive--action=" + action);
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                RKPushService.this.writeLog(3, "BroadcastReceiver:onReceive--network state changed, so reset reconnectCount value, and call reconnect.");
            } else {
                "android.intent.action.SCREEN_ON".equals(action);
            }
            RKPushService.this.writeLog(3, "----------------BroadcastReceiver:onReceive--end----------------");
        }
    };
    private LPSServiceAIDL.Stub mBindler = new LPSServiceAIDL.Stub() { // from class: com.rongkecloud.android.lps.RKPushService.2
        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void connect(String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException {
            RKPushService.this.writeLog(4, "start connect type = " + str + ", ip = " + str2 + ", port = " + str3 + ", id = " + str4);
            synchronized (RKPushService.this.map) {
                try {
                    NPSConnect nPSConnect = (NPSConnect) RKPushService.this.map.remove(str);
                    if (nPSConnect != null) {
                        nPSConnect.disconnect();
                    }
                    NPSConnect nPSConnect2 = new NPSConnect(RKPushService.this, str);
                    nPSConnect2.setOnRemoveListener(RKPushService.this);
                    RKPushService.this.map.put(str, nPSConnect2);
                    nPSConnect2.connect(str2, str3, str4, str5, str6);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            RKPushService.this.writeLog(4, "end connect type = " + str + ", ip = " + str2 + ", port = " + str3 + ", id = " + str4);
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void disconnect(String str) throws RemoteException {
            RKPushService.this.writeLog(4, "start disconnect type = " + str);
            synchronized (RKPushService.this.map) {
                try {
                    NPSConnect nPSConnect = (NPSConnect) RKPushService.this.map.remove(str);
                    if (nPSConnect != null) {
                        nPSConnect.disconnect();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            RKPushService.this.writeLog(4, "end disconnect type = " + str);
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public int getConnectState(String str) throws RemoteException {
            synchronized (RKPushService.this.map) {
                try {
                    NPSConnect nPSConnect = (NPSConnect) RKPushService.this.map.get(str);
                    if (nPSConnect == null) {
                        return ConnectState.DISCONNECT.value();
                    }
                    return nPSConnect.getConnectState().value();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void setDebug(boolean z11) throws RemoteException {
            RKCloudLog.setDebug(z11);
            LPS.setDebug(z11);
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        writeLog(3, "----------------onBind------------------");
        return this.mBindler;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        writeLog(3, "----------------onStartCommand----------------");
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        writeLog(5, "----------------onUnbind------------------");
        return super.onUnbind(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeLog(int i11, String str) {
        com.rongkecloud.android.lps.util.RKCloudLog.log(i11, TAG, str);
    }

    @Override // com.rongkecloud.android.lps.NPSConnect.OnRemoveListener
    public void onRemove(NPSConnect nPSConnect) {
        synchronized (this.map) {
            this.map.values().remove(nPSConnect);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        RKCloudLog.setContext(getApplicationContext());
        LPS.setContext(getApplicationContext());
        writeLog(3, "----------------onCreate--begin-----------connect size -----" + this.map.size());
        if (this.map.size() > 0) {
            writeLog(3, this.map.values().toString());
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        registerReceiver(this.netDetec, intentFilter);
        Intent intent = new Intent();
        intent.setAction("lps.reconnect");
        intent.addFlags(268435456);
        intent.setType(LPS.PREFIX_TYPE + TAG);
        intent.setPackage(getPackageName());
        intent.setComponent(new ComponentName(this, (Class<?>) RKPushBroadcastReceiver.class));
        sendBroadcast(intent);
        writeLog(3, "----------------onCreate--end----------------");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        writeLog(5, "----------------onDestroy--begin----------------");
        unregisterReceiver(this.netDetec);
        synchronized (this.map) {
            try {
                Iterator<NPSConnect> it = this.map.values().iterator();
                while (it.hasNext()) {
                    it.next().disconnect();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        writeLog(5, "----------------onDestroy--end----------------");
    }
}
