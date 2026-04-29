package p1052wj;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import com.chaoxing.android.log.C6335d;
import p1018vj.C40759a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wj.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41210e {

    /* renamed from: a */
    public static final String f149640a = "QikuUtils";

    /* renamed from: d */
    public static boolean m166614d(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    public static void m166611a(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$OverlaySettingsActivity");
        intent.setFlags(268435456);
        if (m166614d(intent, context)) {
            m166615e(context, intent);
            return;
        }
        intent.setClassName("com.qihoo360.mobilesafe", "com.qihoo360.mobilesafe.ui.index.AppEnterActivity");
        if (m166614d(intent, context)) {
            m166615e(context, intent);
        } else {
            C6335d.m22919d().mo22907e(f149640a, "can't open permission page with particular name, please use \"adb shell dumpsys activity\" command and tell me the name of the float window permission page");
        }
    }

    /* renamed from: b */
    public static boolean m166612b(Context context) {
        return m166613c(context, 24);
    }

    @TargetApi(19)
    /* renamed from: c */
    public static boolean m166613c(Context context, int op2) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(op2), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f149640a, (String) null, e11);
            return false;
        }
    }

    /* renamed from: e */
    public static void m166615e(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, C40759a.f148427c);
        } else {
            m166615e(context, intent);
        }
    }
}
