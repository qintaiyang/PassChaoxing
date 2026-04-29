package p1052wj;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import com.chaoxing.android.log.C6335d;
import p1018vj.C40759a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wj.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41208c {

    /* renamed from: a */
    public static final String f149638a = "MiuiUtils";

    /* renamed from: i */
    public static boolean m166605i(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: b */
    public static boolean m166598b(Context context) {
        return m166599c(context, 24);
    }

    @TargetApi(19)
    /* renamed from: c */
    public static boolean m166599c(Context context, int op2) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(op2), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f149638a, (String) null, e11);
            return false;
        }
    }

    /* renamed from: d */
    public static int m166600d() throws Throwable {
        String strM166624i = C41211f.m166624i("ro.miui.ui.version.name");
        if (strM166624i == null) {
            return -1;
        }
        try {
            return Integer.parseInt(strM166624i.substring(1));
        } catch (Exception e11) {
            C6335d.m22919d().mo22907e(f149638a, "get miui version code error, version : " + strM166624i);
            C6335d.m22919d().mo22908e(f149638a, (String) null, e11);
            return -1;
        }
    }

    /* renamed from: f */
    public static void m166602f(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m166605i(intent, context)) {
            m166606j(context, intent);
        } else {
            C6335d.m22919d().mo22907e(f149638a, "Intent is not available!");
        }
    }

    /* renamed from: g */
    public static void m166603g(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m166605i(intent, context)) {
            m166606j(context, intent);
        } else {
            C6335d.m22919d().mo22907e(f149638a, "Intent is not available!");
        }
    }

    /* renamed from: h */
    public static void m166604h(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m166605i(intent, context)) {
            m166606j(context, intent);
            return;
        }
        Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent2.setPackage("com.miui.securitycenter");
        intent2.putExtra("extra_pkgname", context.getPackageName());
        intent2.setFlags(268435456);
        if (m166605i(intent2, context)) {
            m166606j(context, intent2);
        } else {
            C6335d.m22919d().mo22907e(f149638a, "Intent is not available!");
        }
    }

    /* renamed from: j */
    public static void m166606j(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, C40759a.f148427c);
        } else {
            m166606j(context, intent);
        }
    }

    /* renamed from: a */
    public static void m166597a(Context context) throws Throwable {
        int iM166600d = m166600d();
        if (iM166600d == 5) {
            m166601e(context);
            return;
        }
        if (iM166600d == 6) {
            m166602f(context);
            return;
        }
        if (iM166600d == 7) {
            m166603g(context);
            return;
        }
        if (iM166600d == 8) {
            m166604h(context);
            return;
        }
        C6335d.m22919d().mo22907e(f149638a, "this is a special MIUI rom version, its version code " + iM166600d);
    }

    /* renamed from: e */
    public static void m166601e(Context context) {
        String packageName = context.getPackageName();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", packageName, null));
        intent.setFlags(268435456);
        if (m166605i(intent, context)) {
            m166606j(context, intent);
        } else {
            C6335d.m22919d().mo22907e(f149638a, "intent is not available!");
        }
    }
}
