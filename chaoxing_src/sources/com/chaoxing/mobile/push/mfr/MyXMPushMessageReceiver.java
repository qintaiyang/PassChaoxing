package com.chaoxing.mobile.push.mfr;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.receiver.CXEMMiMsgReceiver;
import com.chaoxing.mobile.push.C20731s;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import java.util.List;
import org.android.agoo.xiaomi.MiPushBroadcastReceiver;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyXMPushMessageReceiver extends PushMessageReceiver {

    /* renamed from: a */
    public final MiPushBroadcastReceiver f76091a = new MiPushBroadcastReceiver();

    /* renamed from: b */
    public final CXEMMiMsgReceiver f76092b = new CXEMMiMsgReceiver();

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageClicked(Context var1, MiPushMessage var2) {
        this.f76091a.onNotificationMessageClicked(var1, var2);
        this.f76092b.onNotificationMessageClicked(var1, var2);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
        this.f76091a.onReceivePassThroughMessage(context, miPushMessage);
        this.f76092b.onReceivePassThroughMessage(context, miPushMessage);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceiveRegisterResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        this.f76091a.onReceiveRegisterResult(context, miPushCommandMessage);
        this.f76092b.onReceiveRegisterResult(context, miPushCommandMessage);
        String command = miPushCommandMessage.getCommand();
        List<String> commandArguments = miPushCommandMessage.getCommandArguments();
        String str = (commandArguments == null || commandArguments.size() <= 0) ? null : commandArguments.get(0);
        if ("register".equals(command) && miPushCommandMessage.getResultCode() == 0) {
            C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：regId：-------->  " + str);
            EMPushHelper.getInstance().onReceiveToken(EMPushType.MIPUSH, str);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onCommandResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        super.onCommandResult(context, miPushCommandMessage);
        this.f76091a.onCommandResult(context, miPushCommandMessage);
        this.f76092b.onCommandResult(context, miPushCommandMessage);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
        super.onNotificationMessageArrived(context, miPushMessage);
        this.f76091a.onNotificationMessageArrived(context, miPushMessage);
        this.f76092b.onNotificationMessageArrived(context, miPushMessage);
    }
}
