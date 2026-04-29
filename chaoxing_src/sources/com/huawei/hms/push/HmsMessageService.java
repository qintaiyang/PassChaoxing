package com.huawei.hms.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.threads.AsyncExec;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.HandlerC27534f;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.log.HMSLog;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsMessageService extends Service {
    public static final String PROXY_TYPE = "proxy_type";
    public static final String SUBJECT_ID = "subject_id";

    /* renamed from: a */
    private final Messenger f103480a = new Messenger(new HandlerC27534f(new C27527b(this, null)));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.push.HmsMessageService$a */
    public class RunnableC27526a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f103481a;

        /* renamed from: b */
        final /* synthetic */ String f103482b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27526a(String str, String str2) {
            this.f103481a = str;
            this.f103482b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Context applicationContext = HmsMessageService.this.getApplicationContext();
            if (!this.f103482b.equals(BaseUtils.getLocalToken(applicationContext, this.f103481a))) {
                HMSLog.m112536i("HmsMessageService", "receive a new token, refresh the local token");
                BaseUtils.saveToken(applicationContext, this.f103481a, this.f103482b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.push.HmsMessageService$b */
    public class C27527b implements HandlerC27534f.a {
        private C27527b() {
        }

        public /* synthetic */ C27527b(HmsMessageService hmsMessageService, RunnableC27526a runnableC27526a) {
            this();
        }

        @Override // com.huawei.hms.push.HandlerC27534f.a
        /* renamed from: a */
        public void mo110701a(Message message) {
            if (message == null) {
                HMSLog.m112534e("HmsMessageService", "receive message is null");
                return;
            }
            HMSLog.m112536i("HmsMessageService", "handle message start...");
            Bundle data = Message.obtain(message).getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                intent.putExtra(RemoteMessageConst.INPUT_TYPE, data.getInt(RemoteMessageConst.INPUT_TYPE, -1));
                HmsMessageService.this.handleIntentMessage(intent);
            }
        }
    }

    /* renamed from: a */
    private void m110696a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AsyncExec.submitSeqIO(new RunnableC27526a(str2, str));
    }

    /* renamed from: b */
    private void m110698b(Intent intent) {
        HMSLog.m112536i("HmsMessageService", "parse batch response.");
        String stringExtra = intent.getStringExtra("batchMsgbody");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(stringExtra);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                String strOptString = jSONObject.optString("transactionId");
                String strOptString2 = jSONObject.optString(RemoteMessageConst.MSGID);
                int iOptInt = jSONObject.optInt(SpeechUtility.TAG_RESOURCE_RET, ErrorEnum.ERROR_UNKNOWN.getInternalCode());
                if (ErrorEnum.SUCCESS.getInternalCode() == iOptInt) {
                    m110699b(strOptString, strOptString2);
                } else {
                    m110700b(strOptString, strOptString2, iOptInt);
                }
            }
        } catch (JSONException unused) {
            HMSLog.m112537w("HmsMessageService", "parse batch response failed.");
        }
    }

    public void onNewToken(String str) {
    }

    public void onTokenError(Exception exc) {
    }

    public void handleIntentMessage(Intent intent) {
        if (intent == null) {
            HMSLog.m112534e("HmsMessageService", "receive message is null");
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("message_id");
            String stringExtra2 = intent.getStringExtra("message_type");
            String stringExtra3 = intent.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);
            if ("new_token".equals(stringExtra2)) {
                HMSLog.m112536i("HmsMessageService", "onNewToken");
                m110695a(intent, stringExtra3);
                return;
            }
            if ("received_message".equals(stringExtra2)) {
                HMSLog.m112536i("HmsMessageService", "onMessageReceived, message id:" + stringExtra);
                m110697a(PushNaming.RECEIVE_MSG_RSP, stringExtra, ErrorEnum.SUCCESS.getInternalCode());
                doMsgReceived(intent);
                return;
            }
            if ("sent_message".equals(stringExtra2)) {
                m110699b(stringExtra3, stringExtra);
                return;
            }
            if ("send_error".equals(stringExtra2)) {
                m110700b(stringExtra3, stringExtra, intent.getIntExtra("error", ErrorEnum.ERROR_UNKNOWN.getInternalCode()));
                return;
            }
            if ("delivery".equals(stringExtra2)) {
                int intExtra = intent.getIntExtra("error", ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode());
                HMSLog.m112536i("HmsMessageService", "onMessageDelivery, message id:" + stringExtra + ", status:" + intExtra + ", transactionId: " + stringExtra3);
                m110697a(PushNaming.UPSEND_RECEIPT, stringExtra3, intExtra);
                onMessageDelivered(stringExtra, new SendException(intExtra));
                return;
            }
            if ("server_deleted_message".equals(stringExtra2)) {
                HMSLog.m112536i("HmsMessageService", "delete message, message id:" + stringExtra);
                onDeletedMessages();
                return;
            }
            if ("batchSent".equals(stringExtra2)) {
                m110698b(intent);
                return;
            }
            HMSLog.m112534e("HmsMessageService", "Receive unknown message: " + stringExtra2);
        } catch (RuntimeException e11) {
            HMSLog.m112534e("HmsMessageService", "handle intent RuntimeException: " + e11.getMessage());
        } catch (Exception e12) {
            HMSLog.m112534e("HmsMessageService", "handle intent exception: " + e12.getMessage());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.m112536i("HmsMessageService", "start to bind");
        return this.f103480a.getBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        HMSLog.m112536i("HmsMessageService", "start to destroy");
        super.onDestroy();
    }

    public void onNewToken(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        HMSLog.m112536i("HmsMessageService", "start to command , startId = " + i12);
        handleIntentMessage(intent);
        return 2;
    }

    public void onTokenError(Exception exc, Bundle bundle) {
    }

    /* renamed from: a */
    private Bundle m110692a(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("message_id", intent.getStringExtra("message_id"));
        bundle.putByteArray(RemoteMessageConst.MSGBODY, intent.getByteArrayExtra(RemoteMessageConst.MSGBODY));
        bundle.putString(RemoteMessageConst.DEVICE_TOKEN, intent.getStringExtra(RemoteMessageConst.DEVICE_TOKEN));
        if (intent.getIntExtra(RemoteMessageConst.INPUT_TYPE, -1) == 1) {
            bundle.putInt(RemoteMessageConst.INPUT_TYPE, 1);
        }
        return bundle;
    }

    public void doMsgReceived(Intent intent) {
        onMessageReceived(new RemoteMessage(m110692a(intent)));
    }

    /* renamed from: a */
    private void m110695a(Intent intent, String str) {
        ErrorEnum errorEnum = ErrorEnum.SUCCESS;
        int intExtra = intent.getIntExtra("error", errorEnum.getInternalCode());
        m110697a(PushNaming.GETTOKEN_ASYNC_RSP, str, intExtra);
        String stringExtra = intent.getStringExtra("subjectId");
        String stringExtra2 = intent.getStringExtra("message_proxy_type");
        HMSLog.m112536i("HmsMessageService", "doOnNewToken:transactionId = " + str + " , internalCode = " + intExtra + ",subjectId:" + stringExtra + ",proxyType:" + stringExtra2);
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(stringExtra)) {
            bundle.putString(SUBJECT_ID, stringExtra);
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            bundle.putString(PROXY_TYPE, stringExtra2);
        }
        if (intExtra == errorEnum.getInternalCode()) {
            HMSLog.m112536i("HmsMessageService", "Apply token OnNewToken, subId: " + stringExtra);
            m110693a(intent, bundle, stringExtra);
            return;
        }
        HMSLog.m112536i("HmsMessageService", "Apply token failed, subId: " + stringExtra);
        m110694a(intent, bundle, stringExtra, intExtra);
    }

    /* renamed from: b */
    private void m110699b(String str, String str2) {
        HMSLog.m112536i("HmsMessageService", "onMessageSent, message id:" + str2 + ", transactionId: " + str);
        m110697a(PushNaming.UPSEND_MSG_ASYNC_RSP, str, ErrorEnum.SUCCESS.getInternalCode());
        onMessageSent(str2);
    }

    /* renamed from: b */
    private void m110700b(String str, String str2, int i11) {
        HMSLog.m112536i("HmsMessageService", "onSendError, message id:" + str2 + " error:" + i11 + ", transactionId: " + str);
        m110697a(PushNaming.UPSEND_MSG_ASYNC_RSP, str, i11);
        onSendError(str2, new SendException(i11));
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    public void onMessageSent(String str) {
    }

    /* renamed from: a */
    private synchronized void m110694a(Intent intent, Bundle bundle, String str, int i11) {
        try {
            Context applicationContext = getApplicationContext();
            boolean zIsEmpty = TextUtils.isEmpty(BaseUtils.getCacheData(applicationContext, applicationContext.getPackageName(), false));
            if (bundle.isEmpty() && !zIsEmpty) {
                HMSLog.m112536i("HmsMessageService", "onTokenError to host app.");
                onTokenError(new BaseException(i11));
                BaseUtils.deleteCacheData(applicationContext, applicationContext.getPackageName());
            }
            if (TextUtils.isEmpty(str)) {
                String[] subjectIds = BaseUtils.getSubjectIds(applicationContext);
                if (subjectIds != null && subjectIds.length != 0) {
                    for (int i12 = 0; i12 < subjectIds.length; i12++) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(SUBJECT_ID, subjectIds[i12]);
                        HMSLog.m112536i("HmsMessageService", "onTokenError to sub app, subjectId:" + subjectIds[i12]);
                        onTokenError(new BaseException(i11), bundle2);
                    }
                    BaseUtils.clearSubjectIds(applicationContext);
                }
                HMSLog.m112536i("HmsMessageService", "onTokenError to host app with bundle.");
                onTokenError(new BaseException(i11), bundle);
                return;
            }
            HMSLog.m112536i("HmsMessageService", "onTokenError to sub app, subjectId:" + str);
            onTokenError(new BaseException(i11), bundle);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private synchronized void m110693a(Intent intent, Bundle bundle, String str) {
        try {
            String stringExtra = intent.getStringExtra(RemoteMessageConst.DEVICE_TOKEN);
            m110696a(stringExtra, str);
            Context applicationContext = getApplicationContext();
            boolean zIsEmpty = TextUtils.isEmpty(BaseUtils.getCacheData(applicationContext, applicationContext.getPackageName(), false));
            if (bundle.isEmpty() && !zIsEmpty) {
                HMSLog.m112536i("HmsMessageService", "onNewToken to host app.");
                onNewToken(stringExtra);
                BaseUtils.deleteCacheData(applicationContext, applicationContext.getPackageName());
            }
            if (TextUtils.isEmpty(str)) {
                String[] subjectIds = BaseUtils.getSubjectIds(applicationContext);
                if (subjectIds != null && subjectIds.length != 0) {
                    for (int i11 = 0; i11 < subjectIds.length; i11++) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(SUBJECT_ID, subjectIds[i11]);
                        HMSLog.m112536i("HmsMessageService", "onNewToken to sub app, subjectId:" + subjectIds[i11]);
                        onNewToken(stringExtra, bundle2);
                        m110696a(stringExtra, subjectIds[i11]);
                    }
                    BaseUtils.clearSubjectIds(applicationContext);
                }
                HMSLog.m112536i("HmsMessageService", "onNewToken to host app with bundle.");
                bundle.putString("belongId", intent.getStringExtra("belongId"));
                onNewToken(stringExtra, bundle);
                return;
            }
            HMSLog.m112536i("HmsMessageService", "onNewToken to sub app, subjectId:" + str);
            onNewToken(stringExtra, bundle);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void onMessageDelivered(String str, Exception exc) {
    }

    public void onSendError(String str, Exception exc) {
    }

    /* renamed from: a */
    private void m110697a(String str, String str2, int i11) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        PushBiUtil.reportExit(getApplicationContext(), str, str2, i11);
    }
}
