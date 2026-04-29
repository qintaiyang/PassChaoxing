package com.umeng.message.inapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.entity.UInAppMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengInAppClickHandler implements UInAppHandler {

    /* renamed from: a */
    public String f119643a = null;

    /* renamed from: b */
    public String f119644b = null;

    /* renamed from: c */
    public String f119645c = null;

    @Override // com.umeng.message.inapp.UInAppHandler
    public final void handleInAppMessage(Activity activity, UInAppMessage uInAppMessage, int i11) {
        switch (i11) {
            case 16:
                this.f119643a = uInAppMessage.action_type;
                this.f119644b = uInAppMessage.action_activity;
                this.f119645c = uInAppMessage.action_url;
                break;
            case 17:
                this.f119643a = uInAppMessage.bottom_action_type;
                this.f119644b = uInAppMessage.bottom_action_activity;
                this.f119645c = uInAppMessage.bottom_action_url;
                break;
            case 18:
                this.f119643a = uInAppMessage.plainTextActionType;
                this.f119644b = uInAppMessage.plainTextActivity;
                this.f119645c = uInAppMessage.plainTextUrl;
                break;
            case 19:
                this.f119643a = uInAppMessage.customButtonActionType;
                this.f119644b = uInAppMessage.customButtonActivity;
                this.f119645c = uInAppMessage.customButtonUrl;
                break;
        }
        if (!TextUtils.isEmpty(this.f119643a)) {
            if (TextUtils.equals("go_activity", this.f119643a)) {
                openActivity(activity, this.f119644b);
            } else if (TextUtils.equals("go_url", this.f119643a)) {
                openUrl(activity, this.f119645c);
            } else {
                TextUtils.equals("go_app", this.f119643a);
            }
        }
    }

    public void openActivity(Activity activity, String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str.trim())) {
                    UMLog.mutlInfo("com.umeng.message.inapp.UmengInAppClickHandler", 2, "打开Activity: ".concat(str));
                    Intent intent = new Intent();
                    intent.setClassName(activity, str);
                    intent.setFlags(536870912);
                    activity.startActivity(intent);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void openUrl(Activity activity, String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str.trim())) {
                    UMLog.mutlInfo("com.umeng.message.inapp.UmengInAppClickHandler", 2, "打开链接: ".concat(str));
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
