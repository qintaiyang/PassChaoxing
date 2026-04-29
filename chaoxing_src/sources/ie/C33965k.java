package ie;

import android.app.Activity;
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
import androidx.fragment.app.Fragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33965k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.k$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f129430a;

        /* renamed from: b */
        public final /* synthetic */ e f129431b;

        public a(final Context val$context, final e val$callBack) {
            this.f129430a = val$context;
            this.f129431b = val$callBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C33965k.m137183k(this.f129430a.getApplicationContext(), "android.settings.action.MANAGE_OVERLAY_PERMISSION");
            e eVar = this.f129431b;
            if (eVar != null) {
                eVar.m137186a();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.k$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f129432a;

        /* renamed from: b */
        public final /* synthetic */ int f129433b;

        /* renamed from: c */
        public final /* synthetic */ e f129434c;

        public b(final Activity val$activity, final int val$requestCode, final e val$callBack) {
            this.f129432a = val$activity;
            this.f129433b = val$requestCode;
            this.f129434c = val$callBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C33965k.m137182j(this.f129432a, "android.settings.action.MANAGE_OVERLAY_PERMISSION", this.f129433b);
            e eVar = this.f129434c;
            if (eVar != null) {
                eVar.m137186a();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.k$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Fragment f129435a;

        /* renamed from: b */
        public final /* synthetic */ int f129436b;

        /* renamed from: c */
        public final /* synthetic */ e f129437c;

        public c(final Fragment val$fragment, final int val$requestCode, final e val$callBack) {
            this.f129435a = val$fragment;
            this.f129436b = val$requestCode;
            this.f129437c = val$callBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C33965k.m137184l(this.f129435a, "android.settings.action.MANAGE_OVERLAY_PERMISSION", this.f129436b);
            e eVar = this.f129437c;
            if (eVar != null) {
                eVar.m137186a();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.k$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ e f129438a;

        public d(final e val$callBack) {
            this.f129438a = val$callBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            e eVar = this.f129438a;
            if (eVar != null) {
                eVar.onCancel();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ie.k$e */
    public interface e {
        /* renamed from: a */
        void m137186a();

        void onCancel();
    }

    /* renamed from: d */
    public static void m137176d(Activity activity, int requestCode) {
        m137177e(activity, requestCode, null);
    }

    /* renamed from: f */
    public static void m137178f(Context context) {
        m137179g(context, null);
    }

    /* renamed from: h */
    public static void m137180h(Fragment fragment, int requestCode) {
        m137181i(fragment, requestCode, null);
    }

    /* renamed from: a */
    public static boolean m137173a(Context context) {
        return Build.VERSION.SDK_INT < 23 ? m137174b(context, 24) : Settings.canDrawOverlays(context);
    }

    /* renamed from: b */
    public static boolean m137174b(Context context, int op2) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class<?> cls = appOpsManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getDeclaredMethod("checkOp", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(op2), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static Intent m137175c(Context context, String action) {
        try {
            if (!Objects.equals(action, "android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(268435456);
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if ((listQueryIntentActivities != null ? listQueryIntentActivities.size() : 0) == 1) {
                return intent;
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static void m137177e(Activity activity, int requestCode, e callBack) {
        m137185m(activity, callBack, new b(activity, requestCode, callBack));
    }

    /* renamed from: g */
    public static void m137179g(Context context, e callBack) {
        if (context instanceof Activity) {
            m137185m((Activity) context, callBack, new a(context, callBack));
        } else {
            m137183k(context.getApplicationContext(), "android.settings.action.MANAGE_OVERLAY_PERMISSION");
        }
    }

    /* renamed from: j */
    public static void m137182j(Activity activity, String action, int requestCode) {
        try {
            Intent intent = new Intent(action);
            intent.setData(Uri.parse("package:" + activity.getPackageName()));
            intent.addFlags(268435456);
            activity.startActivityForResult(intent, requestCode);
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                Intent intentM137175c = m137175c(activity, action);
                if (intentM137175c != null) {
                    activity.startActivityForResult(intentM137175c, requestCode);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    public static void m137183k(Context context, String action) {
        try {
            Intent intent = new Intent(action);
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                Intent intentM137175c = m137175c(context, action);
                if (intentM137175c != null) {
                    context.startActivity(intentM137175c);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: m */
    public static void m137185m(Activity activity, e callBack, DialogInterface.OnClickListener listener) {
        if (activity != null) {
            SpannableString spannableString = new SpannableString("悬浮窗权限：可用于直播、课堂活动、超星课堂、录音打点悬浮球、专题悬浮球");
            spannableString.setSpan(new StyleSpan(1), 0, 5, 17);
            DialogC8106g dialogC8106gM31023H = new DialogC8106g(activity).m31040u("请授权必要的权限").m31045z(spannableString).m31028M("去开启", listener).m31023H(EditorForHtmlFragment.f41743O1, new d(callBack));
            TextView textView = (TextView) dialogC8106gM31023H.findViewById(C8096R.id.tvMessage);
            textView.setTextSize(2, 13.0f);
            textView.setGravity(0);
            dialogC8106gM31023H.show();
        }
    }

    /* renamed from: i */
    public static void m137181i(Fragment fragment, int requestCode, e callBack) {
        m137185m(fragment.getActivity(), callBack, new c(fragment, requestCode, callBack));
    }

    /* renamed from: l */
    public static void m137184l(Fragment fragment, String action, int requestCode) {
        try {
            if (fragment.getActivity() != null) {
                Intent intent = new Intent(action);
                intent.setData(Uri.parse("package:" + fragment.getActivity().getPackageName()));
                intent.addFlags(268435456);
                fragment.startActivityForResult(intent, requestCode);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                Intent intentM137175c = m137175c(fragment.getContext(), action);
                if (intentM137175c != null) {
                    fragment.startActivityForResult(intentM137175c, requestCode);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
