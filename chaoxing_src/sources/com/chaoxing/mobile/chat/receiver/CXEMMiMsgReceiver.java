package com.chaoxing.mobile.chat.receiver;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.activity.SplashActivity;
import com.hyphenate.push.platform.p322mi.EMMiMsgReceiver;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;
import p929rq.C39598f;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CXEMMiMsgReceiver extends EMMiMsgReceiver {
    @Override // com.hyphenate.push.platform.p322mi.EMMiMsgReceiver, com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageClicked(Context context, MiPushMessage miPushMessage) {
        try {
            JSONObject jSONObject = new JSONObject(miPushMessage.getContent());
            String strOptString = jSONObject.optString("t");
            String strOptString2 = jSONObject.optString(C39598f.f143720f);
            String strOptString3 = jSONObject.optString(NBSSpanMetricUnit.Minute);
            String strOptString4 = jSONObject.optString(C40559g.f147957g);
            Bundle bundle = new Bundle();
            bundle.putString("t", strOptString);
            bundle.putString(C39598f.f143720f, strOptString2);
            bundle.putString(NBSSpanMetricUnit.Minute, strOptString3);
            bundle.putString(C40559g.f147957g, strOptString4);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            intent.setClass(context, SplashActivity.class);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
