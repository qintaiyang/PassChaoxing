package p1052wj;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import p1018vj.C40759a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41206a {

    /* renamed from: a */
    public static final String f149636a = "HuaweiUtils";

    /* renamed from: a */
    public static void m166589a(Context context) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
            if (C41211f.m166622g() == 3.1d) {
                m166592d(context, intent);
            } else {
                intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
                m166592d(context, intent);
            }
        } catch (ActivityNotFoundException e11) {
            Intent intent2 = new Intent();
            intent2.setFlags(268435456);
            intent2.setComponent(new ComponentName("com.Android.settings", "com.android.settings.permission.TabItem"));
            m166592d(context, intent2);
            e11.printStackTrace();
            C6335d.m22919d().mo22908e(f149636a, (String) null, e11);
        } catch (SecurityException e12) {
            Intent intent3 = new Intent();
            intent3.setFlags(268435456);
            intent3.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            m166592d(context, intent3);
            C6335d.m22919d().mo22908e(f149636a, (String) null, e12);
        } catch (Exception e13) {
            C6518a.m23606k(context, "进入设置页面失败，请手动设置").m23617m(1).m23623s();
            C6335d.m22919d().mo22908e(f149636a, (String) null, e13);
        }
    }

    /* renamed from: b */
    public static boolean m166590b(Context context) {
        return m166591c(context, 24);
    }

    @TargetApi(19)
    /* renamed from: c */
    public static boolean m166591c(Context context, int op2) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(op2), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f149636a, (String) null, e11);
            return false;
        }
    }

    /* renamed from: d */
    public static void m166592d(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, C40759a.f148427c);
        } else {
            m166592d(context, intent);
        }
    }
}
