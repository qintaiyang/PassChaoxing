package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.AbstractC27529a;
import com.huawei.hms.push.AbstractC27532d;
import com.huawei.hms.push.C27545q;
import com.huawei.hms.push.C27546r;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class PushReceiver extends BroadcastReceiver {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.api.push.PushReceiver$b */
    public static class RunnableC27837b implements Runnable {

        /* renamed from: a */
        private Context f105030a;

        /* renamed from: b */
        private Intent f105031b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC27837b(Context context, Intent intent) {
            this.f105030a = context;
            this.f105031b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            intent.setPackage(this.f105031b.getPackage());
            try {
                JSONObject jSONObjectM112505b = PushReceiver.m112505b(this.f105031b);
                String string = JsonUtil.getString(jSONObjectM112505b, "moduleName", "");
                int i11 = JsonUtil.getInt(jSONObjectM112505b, "msgType", 0);
                int internalCode = JsonUtil.getInt(jSONObjectM112505b, "status", 0);
                if (ErrorEnum.SUCCESS.getInternalCode() != internalCode) {
                    internalCode = ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode();
                }
                Bundle bundle = new Bundle();
                if ("Push".equals(string) && i11 == 1) {
                    bundle.putString("message_type", "delivery");
                    bundle.putString("message_id", JsonUtil.getString(jSONObjectM112505b, RemoteMessageConst.MSGID, ""));
                    bundle.putInt("error", internalCode);
                    bundle.putString(CommonCode.MapKey.TRANSACTION_ID, JsonUtil.getString(jSONObjectM112505b, "transactionId", ""));
                } else {
                    if (this.f105031b.getExtras() != null) {
                        bundle.putAll(this.f105031b.getExtras());
                    }
                    bundle.putString("message_type", "received_message");
                    bundle.putString("message_id", this.f105031b.getStringExtra("msgIdStr"));
                    bundle.putByteArray(RemoteMessageConst.MSGBODY, this.f105031b.getByteArrayExtra("msg_data"));
                    bundle.putString(RemoteMessageConst.DEVICE_TOKEN, AbstractC27529a.m110722a(this.f105031b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN)));
                    bundle.putInt(RemoteMessageConst.INPUT_TYPE, 1);
                    bundle.putString("message_proxy_type", this.f105031b.getStringExtra("message_proxy_type"));
                }
                if (new C27546r().m110817a(this.f105030a, bundle, intent)) {
                    HMSLog.m112536i("PushReceiver", "receive " + this.f105031b.getAction() + " and start service success");
                } else {
                    HMSLog.m112534e("PushReceiver", "receive " + this.f105031b.getAction() + " and start service failed");
                }
            } catch (RuntimeException unused) {
                HMSLog.m112534e("PushReceiver", "handle push message occur exception.");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.api.push.PushReceiver$c */
    public static class RunnableC27838c implements Runnable {

        /* renamed from: a */
        private Context f105032a;

        /* renamed from: b */
        private Intent f105033b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC27838c(Context context, Intent intent) {
            this.f105032a = context;
            this.f105033b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] byteArrayExtra;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                byteArrayExtra = this.f105033b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN);
            } catch (RejectedExecutionException unused) {
                HMSLog.m112534e("PushReceiver", "execute task error");
            } catch (Exception unused2) {
                HMSLog.m112534e("PushReceiver", "handle push token error");
            }
            if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                HMSLog.m112536i("PushReceiver", "receive a push token: " + this.f105032a.getPackageName());
                Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                intent.setPackage(this.f105033b.getPackage());
                Bundle bundle = new Bundle();
                bundle.putString("message_type", "new_token");
                bundle.putString(RemoteMessageConst.DEVICE_TOKEN, AbstractC27529a.m110722a(byteArrayExtra));
                bundle.putString(CommonCode.MapKey.TRANSACTION_ID, this.f105033b.getStringExtra(CommonCode.MapKey.TRANSACTION_ID));
                bundle.putString("subjectId", this.f105033b.getStringExtra("subjectId"));
                bundle.putInt("error", this.f105033b.getIntExtra("error", ErrorEnum.SUCCESS.getInternalCode()));
                bundle.putString("belongId", this.f105033b.getStringExtra("belongId"));
                if (!new C27546r().m110817a(this.f105032a, bundle, intent)) {
                    HMSLog.m112534e("PushReceiver", "receive " + this.f105033b.getAction() + " and start service failed");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            HMSLog.m112536i("PushReceiver", "get a deviceToken, but it is null or empty");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    private void m112507b(Context context, Intent intent) {
        try {
            if (intent.hasExtra(RemoteMessageConst.DEVICE_TOKEN)) {
                C27545q.m110813a().execute(new RunnableC27838c(context, intent));
            } else {
                HMSLog.m112536i("PushReceiver", "This message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m112534e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m112534e("PushReceiver", "handlePushTokenEvent execute task error");
        }
    }

    /* renamed from: a */
    private void m112504a(Context context, Intent intent) {
        try {
            if (intent.hasExtra("msg_data")) {
                C27545q.m110813a().execute(new RunnableC27837b(context, intent));
            } else {
                HMSLog.m112536i("PushReceiver", "This push message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m112534e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m112534e("PushReceiver", "handlePushMessageEvent execute task error");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        HMSLog.m112536i("PushReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
        try {
            intent.getStringExtra("TestIntent");
            String action = intent.getAction();
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context.getApplicationContext());
            }
            if ("com.huawei.android.push.intent.REGISTRATION".equals(action)) {
                m112507b(context, intent);
            } else if ("com.huawei.android.push.intent.RECEIVE".equals(action)) {
                m112504a(context, intent);
            } else {
                HMSLog.m112536i("PushReceiver", "message can't be recognised.");
            }
        } catch (Exception unused) {
            HMSLog.m112534e("PushReceiver", "intent has some error");
        }
    }

    /* renamed from: b */
    private static JSONObject m112506b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    /* renamed from: a */
    private static JSONObject m112503a(byte[] bArr) {
        try {
            return new JSONObject(AbstractC27529a.m110722a(bArr));
        } catch (JSONException unused) {
            HMSLog.m112537w("PushReceiver", "JSONException:parse message body failed.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m112505b(Intent intent) throws RuntimeException {
        JSONObject jSONObjectM112503a = m112503a(intent.getByteArrayExtra("msg_data"));
        JSONObject jSONObjectM112502a = m112502a(jSONObjectM112503a);
        String string = JsonUtil.getString(jSONObjectM112502a, "data", null);
        if (AbstractC27532d.m110729a(jSONObjectM112502a, m112506b(jSONObjectM112502a), string)) {
            return jSONObjectM112503a;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m112502a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
