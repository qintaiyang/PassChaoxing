package com.huawei.hms.push;

import android.R;
import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27536h {
    /* renamed from: a */
    private static int m110745a(Context context) {
        int i11 = context.getApplicationInfo().icon;
        if (i11 != 0) {
            return i11;
        }
        int identifier = context.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
        HMSLog.m112531d("PushSelfShowLog", "icon is btn_star_big_on ");
        if (identifier != 0) {
            return identifier;
        }
        HMSLog.m112531d("PushSelfShowLog", "icon is sym_def_app_icon ");
        return R.drawable.sym_def_app_icon;
    }

    /* renamed from: b */
    private static int m110748b(Context context, C27543o c27543o) throws NoSuchFieldException, PackageManager.NameNotFoundException, NumberFormatException {
        int iM110818a = 0;
        if (context == null || c27543o == null) {
            HMSLog.m112536i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
            return 0;
        }
        if (!TextUtils.isEmpty(c27543o.m110797l())) {
            String[] strArrSplit = c27543o.m110797l().split("/");
            if (strArrSplit.length == 3) {
                iM110818a = C27547s.m110819a(context, strArrSplit[1], strArrSplit[2]);
            }
        }
        if (iM110818a == 0) {
            iM110818a = C27547s.m110818a(context, "com.huawei.messaging.default_notification_icon");
        }
        return iM110818a != 0 ? iM110818a : m110745a(context);
    }

    /* renamed from: a */
    public static Bitmap m110746a(Context context, C27543o c27543o) {
        if (context != null && c27543o != null) {
            try {
                if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) {
                    HMSLog.m112536i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                    return null;
                }
                if (!"com.huawei.android.pushagent".equals(c27543o.m110795j())) {
                    HMSLog.m112536i("PushSelfShowLog", "get left bitmap from " + c27543o.m110795j());
                    return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(c27543o.m110795j())).getBitmap();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.m112534e("PushSelfShowLog", "build left icon occur NameNotFoundException.");
            } catch (Exception unused2) {
                HMSLog.m112534e("PushSelfShowLog", "build left icon occur Exception.");
            }
        }
        return null;
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m110747a(Context context, Notification.Builder builder, C27543o c27543o) {
        if (context != null && builder != null && c27543o != null) {
            builder.setSmallIcon(m110748b(context, c27543o));
        } else {
            HMSLog.m112534e("PushSelfShowLog", "msg is null");
        }
    }
}
