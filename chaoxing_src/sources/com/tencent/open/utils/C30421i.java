package com.tencent.open.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import io.agora.rtc2.internal.CommonUtility;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30421i {

    /* renamed from: a */
    private static boolean f115806a;

    /* renamed from: a */
    public static String m123219a(Context context, String str, String str2) {
        if (context != null && str2 != null && str != null) {
            if ("com.tencent.mobileqq".equals(str2)) {
                return m123221b(context, str, "com.tencent.mobileqq");
            }
            if (Constants.PACKAGE_TIM.equals(str2)) {
                return m123221b(context, str, Constants.PACKAGE_TIM);
            }
        }
        return null;
    }

    /* renamed from: c */
    private static Cursor m123222c(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().query(Uri.parse(CommonUtility.PREFIX_URI + str2 + ".openapi.provider/query_app_version"), new String[0], "appid=? and pkgName=?", new String[]{str, context.getPackageName()}, null);
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.OpenApiProviderUtils", "query exception: ", e11);
            return null;
        }
    }

    /* renamed from: b */
    private static String m123221b(Context context, String str, String str2) {
        if (!f115806a) {
            return null;
        }
        try {
            Cursor cursorM123222c = m123222c(context, str, str2);
            if (cursorM123222c == null) {
                SLog.m123116e("openSDK_LOG.OpenApiProviderUtils", "queryTargetAppVersion null");
                return null;
            }
            if (cursorM123222c.getCount() <= 0) {
                SLog.m123116e("openSDK_LOG.OpenApiProviderUtils", "queryTargetAppVersion empty");
                return null;
            }
            cursorM123222c.moveToFirst();
            String string = cursorM123222c.getString(0);
            cursorM123222c.close();
            SLog.m123118i("openSDK_LOG.OpenApiProviderUtils", "AppVersion: " + string);
            return m123220a(string) ? string : "UNKNOWN";
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.OpenApiProviderUtils", "queryTargetAppVersion exception: ", e11);
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m123220a(String str) throws NumberFormatException {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 3) {
            return false;
        }
        for (String str2 : strArrSplit) {
            try {
                Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return true;
    }
}
