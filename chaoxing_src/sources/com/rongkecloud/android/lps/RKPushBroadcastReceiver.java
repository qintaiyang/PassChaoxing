package com.rongkecloud.android.lps;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.rongkecloud.android.lps.util.RKCloudLog;
import com.rongkecloud.sdkbase.impl.LogoutManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKPushBroadcastReceiver extends BroadcastReceiver {
    private static final String TAG = "RKPushBroadcastReceiver";

    private boolean isSystemWakeUp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!"android.intent.action.USER_PRESENT".equals(str) && !"android.net.conn.CONNECTIVITY_CHANGE".equals(str) && !"android.net.wifi.WIFI_STATE_CHANGED".equals(str) && !"android.net.wifi.RSSI_CHANGED".equals(str) && !"android.net.wifi.STATE_CHANGE".equals(str)) {
            return false;
        }
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str = intent.getPackage();
        String type = intent.getType();
        if (context.getPackageName().equals(str)) {
            String action = intent.getAction();
            if ("lps.message.receive".equals(action)) {
                String stringExtra = intent.getStringExtra("lps.message.key");
                RKCloudLog.m121487i(TAG, "----------------RKCLoudBroadcastReceiver:onReceive--type : " + type + ", message : " + stringExtra);
                LPS.notifiyNPSMessage(type, stringExtra);
                return;
            }
            if ("lps.connection.state.change".equals(action)) {
                ConnectState connectStateValueOf = ConnectState.valueOf(intent.getIntExtra("key.connection.state.int", 0));
                RKCloudLog.m121487i(TAG, "----------------RKCLoudBroadcastReceiver:onReceive--type : " + type + ", state : " + connectStateValueOf);
                LPS.notifiyNPSConnectStateChange(type, connectStateValueOf);
                return;
            }
            if ("lps.auth.result.broadcast".equals(action)) {
                boolean booleanExtra = intent.getBooleanExtra("key.auth.result", false);
                RKCloudLog.m121487i(TAG, "----------------RKCLoudBroadcastReceiver:onReceive--type : " + type + ", auth result : " + booleanExtra);
                LPS.notifyNPSAuthResult(type, booleanExtra);
                return;
            }
            if (isSystemWakeUp(action)) {
                LogoutManager.getInstance().systemWakeUp(context.getApplicationContext());
            }
        }
    }
}
