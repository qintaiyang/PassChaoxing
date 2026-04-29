package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.message.common.UPLog;
import com.umeng.message.proguard.AbstractServiceC31016ao;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class UmengMessageService extends AbstractServiceC31016ao {
    private static final String TAG = "BaseMsgSvr";

    public abstract void onMessage(Context context, Intent intent);

    @Override // com.umeng.message.proguard.AbstractServiceC31016ao
    public void onHandleWork(Intent intent) {
        try {
            if (intent == null) {
                UPLog.m126629w(TAG, "intent null");
                return;
            }
            String action = intent.getAction();
            if (!TextUtils.equals("com.umeng.message.action", action)) {
                UPLog.m126629w(TAG, "cannot handle action:", action);
                return;
            }
            String stringExtra = intent.getStringExtra("um_command");
            if ("handle".equals(stringExtra)) {
                String stringExtra2 = intent.getStringExtra("body");
                onMessage(getApplicationContext(), intent);
                UPLog.m126627i(TAG, "message:", stringExtra2);
                return;
            }
            if ("third_token".equals(stringExtra)) {
                String stringExtra3 = intent.getStringExtra("third_token");
                String stringExtra4 = intent.getStringExtra("type");
                if (!TextUtils.isEmpty(stringExtra4) && !TextUtils.isEmpty(stringExtra3)) {
                    onThirdToken(getApplicationContext(), stringExtra4, stringExtra3);
                    UPLog.m126627i(TAG, "third push type:", stringExtra4, "token:", stringExtra3);
                    return;
                }
                UPLog.m126627i(TAG, "third push skipped! type:", stringExtra4, "token:", stringExtra3);
                return;
            }
            if (!RemoteMessageConst.DEVICE_TOKEN.equals(stringExtra)) {
                if ("connect".equals(stringExtra)) {
                    boolean booleanExtra = intent.getBooleanExtra("connect", false);
                    onConnectState(getApplicationContext(), booleanExtra);
                    UPLog.m126627i(TAG, "connect state online:", Boolean.valueOf(booleanExtra));
                    return;
                }
                return;
            }
            String stringExtra5 = intent.getStringExtra(RemoteMessageConst.DEVICE_TOKEN);
            if (TextUtils.isEmpty(stringExtra5)) {
                UPLog.m126627i(TAG, "deviceToken is empty!");
            } else {
                onRegister(getApplicationContext(), stringExtra5);
                UPLog.m126627i(TAG, "register success, device token:", stringExtra5);
            }
        } catch (Throwable th2) {
            UPLog.m126625e(TAG, th2);
        }
    }

    public void onConnectState(Context context, boolean z11) {
    }

    public void onRegister(Context context, String str) {
    }

    public void onThirdToken(Context context, String str, String str2) {
    }
}
