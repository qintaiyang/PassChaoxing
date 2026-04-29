package pa;

import android.R;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.DialogC8106g;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38964a {
    /* renamed from: a */
    public static boolean m158942a(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(context);
        }
        int iIntValue = 3;
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getApplicationContext().getSystemService("appops");
            Class cls = Integer.TYPE;
            iIntValue = ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, 24, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return iIntValue == 0;
    }

    /* renamed from: b */
    public static Intent m158943b(Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            return intent;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.addCategory("android.intent.category.DEFAULT");
        intent2.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() == 0) {
            return null;
        }
        return intent2;
    }

    /* renamed from: c */
    public static void m158944c(Context context, DialogInterface.OnClickListener positiveListener, DialogInterface.OnClickListener negativeListener) {
        SpannableString spannableString = new SpannableString("悬浮窗权限：可用于直播、课堂活动、超星课堂、录音打点悬浮球、专题悬浮球");
        spannableString.setSpan(new StyleSpan(1), 0, 5, 17);
        DialogC8106g dialogC8106gM31021F = new DialogC8106g(context).m31040u("请授权必要的权限").m31045z(spannableString).m31026K(R.string.ok, positiveListener).m31021F(R.string.cancel, negativeListener);
        TextView textView = (TextView) dialogC8106gM31021F.findViewById(C8096R.id.tvMessage);
        textView.setTextSize(2, 13.0f);
        textView.setGravity(0);
        dialogC8106gM31021F.show();
    }
}
