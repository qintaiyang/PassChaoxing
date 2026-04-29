package com.meizu.p331a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p346h0.C28946a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28869a {
    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: c */
    private static void m115400c(Context context) {
        if (Build.VERSION.SDK_INT > 22) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent(PushConstants.MZ_PUSH_TRACKER_SERVICE_ACTION), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
            C28946a.m115754a(context, false).m116035b();
        }
    }

    /* renamed from: a */
    public static void m115398a(Context context) {
        String str;
        if (MzSystemUtils.isWatch()) {
            str = PushConstants.WEARABLE_PUSH_PACKAGE_NAME;
        } else {
            str = PushConstants.PUSH_PACKAGE_NAME;
        }
        if (context.getPackageName().equalsIgnoreCase(str)) {
            return;
        }
        m115399b(context);
        m115400c(context);
    }

    /* renamed from: b */
    private static void m115399b(Context context) {
        String str;
        if (MzSystemUtils.isWatch()) {
            str = PushConstants.WEARABLE_PUSH_PACKAGE_NAME;
        } else {
            str = PushConstants.PUSH_PACKAGE_NAME;
        }
        String appVersionName = MzSystemUtils.getAppVersionName(context, str);
        DebugLogger.m115485i("PullUpPush", context.getPackageName() + " start register cloudVersion_name " + appVersionName);
        Intent intent = new Intent();
        if (str.equals(MzSystemUtils.getMzPushServicePackageName(context))) {
            DebugLogger.m115483e("PullUpPush", "cloud pushService start");
            intent.setAction(PushConstants.PUSH_SERVICE_ACTION);
            intent.setClassName(str, PushConstants.MZ_PUSH_SERVICE_NAME);
        } else if (!TextUtils.isEmpty(appVersionName) && MzSystemUtils.compareVersion(appVersionName, PushConstants.PUSH_FLYME_4_CHANGE_VERSION)) {
            DebugLogger.m115483e("PullUpPush", "flyme 4.x start register cloud versionName " + appVersionName);
            intent.setPackage(str);
            intent.setAction(PushConstants.MZ_PUSH_ON_START_PUSH_REGISTER);
        } else if (!TextUtils.isEmpty(appVersionName) && appVersionName.startsWith("3")) {
            DebugLogger.m115483e("PullUpPush", "flyme 3.x start register cloud versionName " + appVersionName);
            intent.setAction(PushConstants.REQUEST_REGISTER_INTENT);
            intent.setPackage(str);
        } else {
            DebugLogger.m115483e("PullUpPush", context.getPackageName() + " start register ");
            intent.setClassName(context.getPackageName(), PushConstants.MZ_PUSH_SERVICE_NAME);
            intent.setAction(PushConstants.PUSH_SERVICE_ACTION);
        }
        try {
            context.startService(intent);
        } catch (Exception e11) {
            DebugLogger.m115483e("PullUpPush", "start service error " + e11.getMessage());
        }
    }
}
