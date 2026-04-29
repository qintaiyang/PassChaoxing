package com.rongkecloud.android.lps;

import android.app.IntentService;
import android.content.Intent;
import com.rongkecloud.android.lps.util.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKPushNotifyService extends IntentService {
    private static final String TAG = "RKPushNotifyService";

    public RKPushNotifyService() {
        super("----------RKNotifyService------------");
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        String str = intent.getPackage();
        String type = intent.getType();
        String str2 = TAG;
        RKCloudLog.m121487i(str2, "RKNotifyService:onHandleIntent--action=" + intent.getAction() + ",  type = " + type);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("----------------RKNotifyService:onHandleIntent--begin----------------pckName = ");
        sb2.append(str);
        RKCloudLog.m121487i(str2, sb2.toString());
        if (!getPackageName().equals(str)) {
            RKCloudLog.m121489w(str2, "recive new message, but pckName is wrong, so not notify.");
            return;
        }
        String action = intent.getAction();
        if ("lps.message.receive".equals(action)) {
            String stringExtra = intent.getStringExtra("lps.message.key");
            RKCloudLog.m121487i(str2, "----------------RKNotifyService:onHandleIntent--type : " + type + ", message : " + stringExtra);
            LPS.notifiyNPSMessage(type, stringExtra);
        } else if ("lps.connection.state.change".equals(action)) {
            ConnectState connectStateValueOf = ConnectState.valueOf(intent.getIntExtra("key.connection.state.int", 0));
            RKCloudLog.m121487i(str2, "----------------RKNotifyService:onHandleIntent--type : " + type + ", state : " + connectStateValueOf);
            LPS.notifiyNPSConnectStateChange(type, connectStateValueOf);
        } else if ("lps.auth.result.broadcast".equals(action)) {
            boolean booleanExtra = intent.getBooleanExtra("key.auth.result", false);
            RKCloudLog.m121487i(str2, "----------------RKNotifyService:onHandleIntent--type : " + type + ", auth result : " + booleanExtra);
            LPS.notifyNPSAuthResult(type, booleanExtra);
        }
        RKCloudLog.m121487i(str2, "----------------RKNotifyService:onHandleIntent--end----------------");
    }
}
