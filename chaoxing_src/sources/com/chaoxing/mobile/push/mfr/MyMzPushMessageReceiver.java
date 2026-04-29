package com.chaoxing.mobile.push.mfr;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.MeizuTestReceiver;
import com.hyphenate.push.platform.meizu.EMMzMsgReceiver;
import com.meizu.cloud.pushsdk.MzPushMessageReceiver;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyMzPushMessageReceiver extends MzPushMessageReceiver {

    /* renamed from: a */
    public final MeizuTestReceiver f76087a = new MeizuTestReceiver();

    /* renamed from: b */
    public final EMMzMsgReceiver f76088b = new EMMzMsgReceiver();

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onMessage(Context context, Intent intent) {
        this.f76087a.onMessage(context, intent);
        this.f76088b.onMessage(context, intent);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onPushStatus(Context context, PushSwitchStatus pushSwitchStatus) {
        this.f76087a.onPushStatus(context, pushSwitchStatus);
        this.f76088b.onPushStatus(context, pushSwitchStatus);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onRegisterStatus(Context context, RegisterStatus registerStatus) {
        this.f76087a.onRegisterStatus(context, registerStatus);
        this.f76088b.onRegisterStatus(context, registerStatus);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onSubAliasStatus(Context context, SubAliasStatus subAliasStatus) {
        this.f76087a.onSubAliasStatus(context, subAliasStatus);
        this.f76088b.onSubAliasStatus(context, subAliasStatus);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onSubTagsStatus(Context context, SubTagsStatus subTagsStatus) {
        this.f76087a.onSubTagsStatus(context, subTagsStatus);
        this.f76088b.onSubTagsStatus(context, subTagsStatus);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onUnRegisterStatus(Context context, UnRegisterStatus unRegisterStatus) {
        this.f76087a.onUnRegisterStatus(context, unRegisterStatus);
        this.f76088b.onUnRegisterStatus(context, unRegisterStatus);
    }

    @Override // com.meizu.cloud.pushsdk.MzPushMessageReceiver
    public void onMessage(Context context, String s11, String s12) {
        this.f76087a.onMessage(context, s11, s12);
        this.f76088b.onMessage(context, s11, s12);
    }
}
