package p1052wj;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import com.chaoxing.android.log.C6335d;
import p1018vj.C40759a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wj.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41209d {

    /* renamed from: a */
    public static final String f149639a = "OppoUtils";

    /* renamed from: a */
    public static void m166607a(Context context) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            m166610d(context, intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m166608b(Context context) {
        return m166609c(context, 24);
    }

    @TargetApi(19)
    /* renamed from: c */
    public static boolean m166609c(Context context, int op2) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(op2), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f149639a, (String) null, e11);
            return false;
        }
    }

    /* renamed from: d */
    public static void m166610d(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, C40759a.f148427c);
        } else {
            m166610d(context, intent);
        }
    }
}
