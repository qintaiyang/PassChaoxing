package com.umeng.message.component;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.taobao.agoo.TaobaoBaseIntentService;
import com.umeng.message.UTrack;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31317z9;
import com.umeng.message.proguard.AbstractServiceC31016ao;
import com.umeng.message.proguard.C31031b2;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengIntentService extends TaobaoBaseIntentService {
    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public final void onError(Context context, String str) {
        UPLog.m126626e("IntentSvc", "onError msg:", str);
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public final void onMessage(Context context, Intent intent) {
        JSONObject jSONObjectOptJSONObject;
        try {
            UPLog.m126627i("IntentSvc", "onMessage");
            String stringExtra = intent.getStringExtra("body");
            String stringExtra2 = intent.getStringExtra("id");
            String stringExtra3 = intent.getStringExtra("task_id");
            if (stringExtra == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(stringExtra);
            jSONObject.put("agoo_msg_id", stringExtra2);
            jSONObject.put("agoo_task_id", stringExtra3);
            UMessage uMessage = new UMessage(jSONObject);
            if (C31031b2.f119783b == null) {
                C31031b2.f119783b = new C31031b2(context);
            }
            C31031b2.f119783b.m126666a(uMessage.getMsgId(), 0, System.currentTimeMillis());
            UTrack.getInstance().trackMsgArrival(uMessage);
            if (!TextUtils.equals("ad", uMessage.getDisplayType())) {
                UPLog.m126627i("IntentSvc", "message:", jSONObject);
                Intent intent2 = new Intent("com.umeng.message.action");
                intent2.putExtra("um_command", "handle");
                intent2.putExtra("body", uMessage.getRaw().toString());
                AbstractServiceC31016ao.enqueueWork(context, AbstractC31317z9.m126917a(context), intent2);
                return;
            }
            try {
                String custom = uMessage.getCustom();
                if (custom == null || custom.isEmpty() || (jSONObjectOptJSONObject = new JSONObject(custom).optJSONObject("id_res")) == null) {
                    return;
                }
                AbstractC31273v9.m126864a(context, jSONObjectOptJSONObject.optString("id"), jSONObjectOptJSONObject.optLong("d_ts", 0L));
            } catch (Throwable th2) {
                UPLog.m126625e("IntentSvc", th2);
            }
        } catch (Throwable th3) {
            UPLog.m126625e("IntentSvc", th3);
        }
    }

    @Override // org.android.agoo.control.BaseIntentService, android.app.Service
    public final IBinder onBind(Intent intent) {
        try {
            return super.onBind(intent);
        } catch (Throwable th2) {
            UPLog.m126625e("IntentSvc", th2);
            return null;
        }
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public final void onRegistered(Context context, String str) {
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService
    public final void onUnregistered(Context context, String str) {
    }
}
