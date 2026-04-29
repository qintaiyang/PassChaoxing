package com.huawei.hms.aaid.init;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.opendevice.C27519i;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AutoInitHelper {
    public static void doAutoInit(Context context) {
        try {
            if (isAutoInitEnabled(context)) {
                HMSLog.m112536i("AutoInit", "Push init start");
                new Thread(new RunnableC27237a(context)).start();
            }
        } catch (Exception e11) {
            HMSLog.m112535e("AutoInit", "Push init failed", e11);
        }
    }

    public static boolean isAutoInitEnabled(Context context) {
        C27519i c27519iM110653a = C27519i.m110653a(context);
        if (c27519iM110653a.containsKey("push_kit_auto_init_enabled")) {
            return c27519iM110653a.getBoolean("push_kit_auto_init_enabled");
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("push_kit_auto_init_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void setAutoInitEnabled(Context context, boolean z11) {
        C27519i c27519iM110653a = C27519i.m110653a(context);
        boolean z12 = c27519iM110653a.getBoolean("push_kit_auto_init_enabled");
        c27519iM110653a.saveBoolean("push_kit_auto_init_enabled", z11);
        if (z11 && !z12) {
            doAutoInit(context);
        }
    }
}
