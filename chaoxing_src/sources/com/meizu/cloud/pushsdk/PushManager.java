package com.meizu.cloud.pushsdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p342f0.C28928b;
import com.meizu.p364q0.C29010b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PushManager {
    private static final String KEY_PUSH_ID = "pushId";
    private static final String PUSH_ID_PREFERENCE_NAME = "com.meizu.flyme.push";
    private static final int PUSH_SUPPORT_CHECK_NOTIFICATION_MSG_VERSION_START = 6;
    public static final String TAG = "4.2.7";

    public static void clearNotification(Context context) {
        C28928b.m115643a(context).m115645a(context.getPackageName());
    }

    @Deprecated
    public static void register(Context context) {
        String str;
        DebugLogger.init(context);
        if (MzSystemUtils.isBrandMeizu(context)) {
            String packageName = PushConstants.PUSH_PACKAGE_NAME;
            String appVersionName = MzSystemUtils.getAppVersionName(context, PushConstants.PUSH_PACKAGE_NAME);
            DebugLogger.m115485i(TAG, context.getPackageName() + " start register cloudVersion_name " + appVersionName);
            Intent intent = new Intent(PushConstants.MZ_PUSH_ON_START_PUSH_REGISTER);
            if (PushConstants.PUSH_PACKAGE_NAME.equals(MzSystemUtils.getMzPushServicePackageName(context))) {
                intent.setClassName(packageName, PushConstants.MZ_PUSH_SERVICE_NAME);
                intent.putExtra("sender", context.getPackageName());
                context.startService(intent);
                return;
            }
            try {
                if (!TextUtils.isEmpty(appVersionName) && MzSystemUtils.compareVersion(appVersionName, PushConstants.PUSH_FLYME_4_CHANGE_VERSION)) {
                    DebugLogger.m115483e(TAG, "flyme 4.x start register cloud versionName " + appVersionName);
                } else {
                    if (TextUtils.isEmpty(appVersionName) || !appVersionName.startsWith("3")) {
                        DebugLogger.m115483e(TAG, context.getPackageName() + " start register ");
                        packageName = context.getPackageName();
                        intent.setClassName(packageName, PushConstants.MZ_PUSH_SERVICE_NAME);
                        intent.putExtra("sender", context.getPackageName());
                        context.startService(intent);
                        return;
                    }
                    DebugLogger.m115483e(TAG, "flyme 3.x start register cloud versionName " + appVersionName);
                    intent.setAction(PushConstants.REQUEST_REGISTER_INTENT);
                }
                context.startService(intent);
                return;
            } catch (Exception e11) {
                str = "start register service error " + e11.getMessage();
            }
            intent.setPackage(PushConstants.PUSH_PACKAGE_NAME);
            intent.putExtra("sender", context.getPackageName());
        } else {
            str = "please invoke register on meizu device Build-in FlymeOS";
        }
        DebugLogger.m115483e(TAG, str);
    }

    public static void switchPush(Context context, String str, String str2, String str3, int i11, boolean z11) {
        if (MzSystemUtils.isBrandMeizu(context)) {
            C28928b.m115643a(context).m115649a(str, str2, context.getPackageName(), str3, i11, z11);
        } else {
            DebugLogger.m115483e(TAG, "please invoke switchPush on meizu device Build-in FlymeOS");
        }
    }

    @Deprecated
    public static void unRegister(Context context) {
        String str;
        if (MzSystemUtils.isBrandMeizu(context)) {
            String packageName = PushConstants.PUSH_PACKAGE_NAME;
            String appVersionName = MzSystemUtils.getAppVersionName(context, PushConstants.PUSH_PACKAGE_NAME);
            DebugLogger.m115483e(TAG, context.getPackageName() + " start unRegister cloud versionName " + appVersionName);
            Intent intent = new Intent(PushConstants.MZ_PUSH_ON_STOP_PUSH_REGISTER);
            if (PushConstants.PUSH_PACKAGE_NAME.equals(MzSystemUtils.getMzPushServicePackageName(context))) {
                intent.setClassName(packageName, PushConstants.MZ_PUSH_SERVICE_NAME);
                intent.putExtra("sender", context.getPackageName());
                context.startService(intent);
                return;
            }
            try {
                if (TextUtils.isEmpty(appVersionName) || !MzSystemUtils.compareVersion(appVersionName, PushConstants.PUSH_FLYME_4_CHANGE_VERSION)) {
                    if (TextUtils.isEmpty(appVersionName) || !appVersionName.startsWith("3")) {
                        DebugLogger.m115483e(TAG, context.getPackageName() + " start unRegister ");
                        packageName = context.getPackageName();
                        intent.setClassName(packageName, PushConstants.MZ_PUSH_SERVICE_NAME);
                        intent.putExtra("sender", context.getPackageName());
                        context.startService(intent);
                        return;
                    }
                    intent.setAction(PushConstants.REQUEST_UNREGISTER_INTENT);
                }
                context.startService(intent);
                return;
            } catch (Exception e11) {
                str = "start unRegister service error " + e11.getMessage();
            }
            intent.setPackage(PushConstants.PUSH_PACKAGE_NAME);
            intent.putExtra("sender", context.getPackageName());
        } else {
            str = "please invoke unRegister on meizu device Build-in FlymeOS";
        }
        DebugLogger.m115483e(TAG, str);
    }

    public static void checkNotificationMessage(Context context) {
        String appVersionName = MzSystemUtils.getAppVersionName(context, PushConstants.PUSH_PACKAGE_NAME);
        DebugLogger.m115485i(TAG, context.getPackageName() + " checkNotificationMessage cloudVersion_name " + appVersionName);
        if (TextUtils.isEmpty(appVersionName) || Integer.parseInt(appVersionName.substring(0, 1)) < 6) {
            return;
        }
        Intent intent = new Intent(PushConstants.MZ_PUSH_ON_GET_NOTIFICATION_MESSAGE);
        intent.putExtra(PushConstants.EXTRA_GET_NOTIFICATION_PACKAGE_NAME, context.getPackageName());
        intent.setClassName(PushConstants.PUSH_PACKAGE_NAME, PushConstants.MZ_PUSH_SERVICE_NAME);
        try {
            context.startService(intent);
        } catch (Exception e11) {
            DebugLogger.m115483e(TAG, "start check notification message service error " + e11.getMessage());
        }
    }

    public static void clearNotification(Context context, int... iArr) {
        C28928b.m115643a(context).m115652a(context.getPackageName(), iArr);
    }

    public static void register(Context context, String str, String str2) {
        DebugLogger.init(context);
        if (MzSystemUtils.isBrandMeizu(context)) {
            C28928b.m115643a(context).m115647a(str, str2, context.getPackageName());
        } else {
            DebugLogger.m115483e(TAG, "please invoke register on meizu device Build-in FlymeOS");
        }
    }

    public static void switchPush(Context context, String str, String str2, String str3, boolean z11) {
        if (MzSystemUtils.isBrandMeizu(context)) {
            C28928b.m115643a(context).m115651a(str, str2, context.getPackageName(), str3, z11);
        } else {
            DebugLogger.m115483e(TAG, "please invoke switchPush on meizu device Build-in FlymeOS");
        }
    }

    public static void unRegister(Context context, String str, String str2) {
        if (MzSystemUtils.isBrandMeizu(context)) {
            C28928b.m115643a(context).m115653b(str, str2, context.getPackageName());
        } else {
            DebugLogger.m115483e(TAG, "please invoke unRegister on meizu device Build-in FlymeOS");
        }
    }

    public static void checkPush(Context context, String str, String str2, String str3) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke checkPush on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115648a(str, str2, context.getPackageName(), str3);
        }
    }

    public static void checkSubScribeAlias(Context context, String str, String str2, String str3) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke checkSubScribeAlias on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115654b(str, str2, context.getPackageName(), str3);
        }
    }

    public static void checkSubScribeTags(Context context, String str, String str2, String str3) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke checkSubScribeTags on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115656c(str, str2, context.getPackageName(), str3);
        }
    }

    public static String getPushId(Context context) {
        int iM116133h = C29010b.m116133h(context, context.getPackageName());
        if (iM116133h != 0 && System.currentTimeMillis() / 1000 > iM116133h) {
            return null;
        }
        return C29010b.m116131g(context, context.getPackageName());
    }

    public static void subScribeAlias(Context context, String str, String str2, String str3, String str4) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke subScribeAlias on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115650a(str, str2, context.getPackageName(), str3, str4);
        }
    }

    public static void subScribeTags(Context context, String str, String str2, String str3, String str4) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke subScribeTags on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115655b(str, str2, context.getPackageName(), str3, str4);
        }
    }

    public static void unSubScribeAlias(Context context, String str, String str2, String str3, String str4) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke unSubScribeAlias on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115657c(str, str2, context.getPackageName(), str3, str4);
        }
    }

    public static void unSubScribeAllTags(Context context, String str, String str2, String str3) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke unSubScribeAllTags on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115658d(str, str2, context.getPackageName(), str3);
        }
    }

    public static void unSubScribeTags(Context context, String str, String str2, String str3, String str4) {
        if (!MzSystemUtils.isBrandMeizu(context)) {
            DebugLogger.m115483e(TAG, "please invoke unSubScribeTags on meizu device Build-in FlymeOS");
        } else {
            C28928b.m115643a(context).m115659d(str, str2, context.getPackageName(), str3, str4);
        }
    }
}
