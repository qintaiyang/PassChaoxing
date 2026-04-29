package com.tencent.p447mm.opensdk.channel;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.tencent.p447mm.opensdk.channel.p448a.C30352b;
import com.tencent.p447mm.opensdk.constants.Build;
import com.tencent.p447mm.opensdk.constants.ConstantsAPI;
import com.tencent.p447mm.opensdk.utils.C30373d;
import com.tencent.p447mm.opensdk.utils.Log;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MMessageActV2 {
    public static final String DEFAULT_ENTRY_CLASS_NAME = ".wxapi.WXEntryActivity";
    public static final String MM_ENTRY_PACKAGE_NAME = "com.tencent.mm";
    public static final String MM_MSG_ENTRY_CLASS_NAME = "com.tencent.mm.plugin.base.stub.WXEntryActivity";
    private static final String TAG = "MicroMsg.SDK.MMessageAct";

    public static class Args {
        public static final int INVALID_FLAGS = -1;
        public Bundle bundle;
        public String content;
        public int flags = -1;
        public int launchMode = 2;
        public String targetClassName;
        public String targetPkgName;
        public String token;

        public String toString() {
            return "targetPkgName:" + this.targetPkgName + ", targetClassName:" + this.targetClassName + ", content:" + this.content + ", flags:" + this.flags + ", bundle:" + this.bundle;
        }
    }

    public static boolean send(Context context, Args args) {
        String str;
        if (context == null || args == null) {
            str = "send fail, invalid argument";
        } else if (C30373d.m122991b(args.targetPkgName)) {
            str = "send fail, invalid targetPkgName, targetPkgName = " + args.targetPkgName;
        } else {
            if (C30373d.m122991b(args.targetClassName)) {
                args.targetClassName = args.targetPkgName + DEFAULT_ENTRY_CLASS_NAME;
            }
            Log.m122980i(TAG, "send, targetPkgName = " + args.targetPkgName + ", targetClassName = " + args.targetClassName + ", launchMode = " + args.launchMode);
            Intent intent = new Intent();
            intent.setClassName(args.targetPkgName, args.targetClassName);
            Bundle bundle = args.bundle;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            String packageName = context.getPackageName();
            intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
            intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
            intent.putExtra(ConstantsAPI.CONTENT, args.content);
            intent.putExtra(ConstantsAPI.CHECK_SUM, C30352b.m122964a(args.content, Build.SDK_INT, packageName));
            intent.putExtra(ConstantsAPI.TOKEN, args.token);
            int i11 = args.flags;
            if (i11 == -1) {
                intent.addFlags(268435456).addFlags(134217728);
            } else {
                intent.setFlags(i11);
            }
            try {
                if (Build.VERSION.SDK_INT < 29 || args.launchMode != 2) {
                    context.startActivity(intent);
                } else {
                    sendUsingPendingIntent(context, intent);
                }
                Log.m122978d(TAG, "send mm message, intent=".concat(String.valueOf(intent)));
                return true;
            } catch (Exception e11) {
                str = "send fail, ex = " + android.util.Log.getStackTraceString(e11);
            }
        }
        Log.m122979e(TAG, str);
        return false;
    }

    private static void sendUsingPendingIntent(Context context, Intent intent) throws PendingIntent.CanceledException {
        Context context2;
        PendingIntent activity;
        try {
            Log.m122980i(TAG, "sendUsingPendingIntent");
            int i11 = Build.VERSION.SDK_INT;
            int i12 = i11 >= 23 ? 201326592 : 134217728;
            if (i11 >= 35) {
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                activity = PendingIntent.getActivity(context, 3, intent, i12, activityOptionsMakeBasic.toBundle());
            } else {
                activity = PendingIntent.getActivity(context, 3, intent, i12);
            }
            context2 = context;
            try {
                activity.send(context2, 4, null, new PendingIntent.OnFinished() { // from class: com.tencent.mm.opensdk.channel.MMessageActV2.1
                    @Override // android.app.PendingIntent.OnFinished
                    public final void onSendFinished(PendingIntent pendingIntent, Intent intent2, int i13, String str, Bundle bundle) {
                        Log.m122980i(MMessageActV2.TAG, "sendUsingPendingIntent onSendFinished resultCode: " + i13 + ", resultData: " + str);
                    }
                }, null);
            } catch (Exception e11) {
                e = e11;
                Log.m122979e(TAG, "sendUsingPendingIntent fail, ex = " + e.getMessage());
                context2.startActivity(intent);
            }
        } catch (Exception e12) {
            e = e12;
            context2 = context;
        }
    }
}
