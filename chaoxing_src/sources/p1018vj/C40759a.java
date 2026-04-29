package p1018vj;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.fanzhou.C25727R;
import p1052wj.C41206a;
import p1052wj.C41207b;
import p1052wj.C41208c;
import p1052wj.C41209d;
import p1052wj.C41210e;
import p1052wj.C41211f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40759a {

    /* renamed from: b */
    public static final String f148426b = "FloatWindowManager";

    /* renamed from: c */
    public static final int f148427c = 63222;

    /* renamed from: d */
    public static volatile C40759a f148428d;

    /* renamed from: a */
    public Dialog f148429a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$a */
    public class a implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148430a;

        /* renamed from: b */
        public final /* synthetic */ i f148431b;

        public a(final Context val$context, final i val$onConfirmResult) {
            this.f148430a = val$context;
            this.f148431b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) {
            if (confirm) {
                C41210e.m166611a(this.f148430a);
                i iVar = this.f148431b;
                if (iVar != null) {
                    iVar.mo165629a(confirm);
                    return;
                }
                return;
            }
            C6335d.m22919d().mo22907e(C40759a.f148426b, "ROM:360, user manually refuse OVERLAY_PERMISSION");
            i iVar2 = this.f148431b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$b */
    public class b implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148433a;

        /* renamed from: b */
        public final /* synthetic */ i f148434b;

        public b(final Context val$context, final i val$onConfirmResult) {
            this.f148433a = val$context;
            this.f148434b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) {
            if (confirm) {
                C41206a.m166589a(this.f148433a);
                i iVar = this.f148434b;
                if (iVar != null) {
                    iVar.mo165629a(confirm);
                    return;
                }
                return;
            }
            C6335d.m22919d().mo22907e(C40759a.f148426b, "ROM:huawei, user manually refuse OVERLAY_PERMISSION");
            i iVar2 = this.f148434b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$c */
    public class c implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148436a;

        /* renamed from: b */
        public final /* synthetic */ i f148437b;

        public c(final Context val$context, final i val$onConfirmResult) {
            this.f148436a = val$context;
            this.f148437b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) {
            if (confirm) {
                C41207b.m166593a(this.f148436a);
                i iVar = this.f148437b;
                if (iVar != null) {
                    iVar.mo165629a(confirm);
                    return;
                }
                return;
            }
            C6335d.m22919d().mo22907e(C40759a.f148426b, "ROM:meizu, user manually refuse OVERLAY_PERMISSION");
            i iVar2 = this.f148437b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$d */
    public class d implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148439a;

        /* renamed from: b */
        public final /* synthetic */ i f148440b;

        public d(final Context val$context, final i val$onConfirmResult) {
            this.f148439a = val$context;
            this.f148440b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) throws Throwable {
            if (confirm) {
                C41208c.m166597a(this.f148439a);
                i iVar = this.f148440b;
                if (iVar != null) {
                    iVar.mo165629a(confirm);
                    return;
                }
                return;
            }
            C6335d.m22919d().mo22907e(C40759a.f148426b, "ROM:miui, user manually refuse OVERLAY_PERMISSION");
            i iVar2 = this.f148440b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$e */
    public class e implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148442a;

        /* renamed from: b */
        public final /* synthetic */ i f148443b;

        public e(final Context val$context, final i val$onConfirmResult) {
            this.f148442a = val$context;
            this.f148443b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) {
            if (confirm) {
                C41209d.m166607a(this.f148442a);
                i iVar = this.f148443b;
                if (iVar != null) {
                    iVar.mo165629a(confirm);
                    return;
                }
                return;
            }
            C6335d.m22919d().mo22907e(C40759a.f148426b, "ROM:miui, user manually refuse OVERLAY_PERMISSION");
            i iVar2 = this.f148443b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$f */
    public class f implements i {

        /* renamed from: a */
        public final /* synthetic */ Context f148445a;

        /* renamed from: b */
        public final /* synthetic */ i f148446b;

        public f(final Context val$context, final i val$onConfirmResult) {
            this.f148445a = val$context;
            this.f148446b = val$onConfirmResult;
        }

        @Override // p1018vj.C40759a.i
        /* renamed from: a */
        public void mo165629a(boolean confirm) {
            if (confirm) {
                try {
                    C40759a.m165608f(this.f148445a);
                    i iVar = this.f148446b;
                    if (iVar != null) {
                        iVar.mo165629a(confirm);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C40759a.f148426b, (String) null, e11);
                }
            } else {
                C6335d.m22919d().mo22905d(C40759a.f148426b, "user manually refuse OVERLAY_PERMISSION");
            }
            i iVar2 = this.f148446b;
            if (iVar2 != null) {
                iVar2.mo165629a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ i f148448a;

        public g(final i val$result) {
            this.f148448a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f148448a.mo165629a(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ i f148450a;

        public h(final i val$result) {
            this.f148450a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f148450a.mo165629a(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vj.a$i */
    public interface i {
        /* renamed from: a */
        void mo165629a(boolean confirm);
    }

    /* renamed from: b */
    public void m165612b(Context context) {
        m165613c(context, null);
    }

    /* renamed from: f */
    public static void m165608f(Context context) throws IllegalAccessException, NoSuchFieldException {
        Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get(null).toString());
        intent.setFlags(268435456);
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        m165610u(context, intent);
    }

    /* renamed from: i */
    public static C40759a m165609i() {
        if (f148428d == null) {
            synchronized (C40759a.class) {
                try {
                    if (f148428d == null) {
                        f148428d = new C40759a();
                    }
                } finally {
                }
            }
        }
        return f148428d;
    }

    /* renamed from: u */
    public static void m165610u(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, f148427c);
        } else {
            m165610u(context, intent);
        }
    }

    /* renamed from: a */
    public final void m165611a(final Context context, i onConfirmResult) {
        m165628t(context, new a(context, onConfirmResult));
    }

    /* renamed from: c */
    public void m165613c(Context context, i onConfirmResult) {
        if (Build.VERSION.SDK_INT >= 23) {
            m165615e(context, onConfirmResult);
            return;
        }
        if (C41211f.m166619d()) {
            m165623o(context, onConfirmResult);
            return;
        }
        if (C41211f.m166618c()) {
            m165621m(context, onConfirmResult);
            return;
        }
        if (C41211f.m166617b()) {
            m165619k(context, onConfirmResult);
        } else if (C41211f.m166616a()) {
            m165611a(context, onConfirmResult);
        } else if (C41211f.m166620e()) {
            m165624p(context, onConfirmResult);
        }
    }

    /* renamed from: d */
    public boolean m165614d(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            if (C41211f.m166619d()) {
                return m165622n(context);
            }
            if (C41211f.m166618c()) {
                return m165620l(context);
            }
            if (C41211f.m166617b()) {
                return m165618j(context);
            }
            if (C41211f.m166616a()) {
                return m165626r(context);
            }
            if (C41211f.m166620e()) {
                return m165625q(context);
            }
        }
        return m165616g(context);
    }

    /* renamed from: k */
    public final void m165619k(final Context context, i onConfirmResult) {
        m165628t(context, new b(context, onConfirmResult));
    }

    /* renamed from: m */
    public final void m165621m(final Context context, i onConfirmResult) {
        m165628t(context, new c(context, onConfirmResult));
    }

    /* renamed from: o */
    public final void m165623o(final Context context, i onConfirmResult) {
        m165628t(context, new d(context, onConfirmResult));
    }

    /* renamed from: p */
    public final void m165624p(final Context context, i onConfirmResult) {
        m165628t(context, new e(context, onConfirmResult));
    }

    /* renamed from: s */
    public final void m165627s(Context context, String message, final i result) {
        Dialog dialog = this.f148429a;
        if (dialog != null && dialog.isShowing()) {
            this.f148429a.dismiss();
        }
        CustomerDialog customerDialogM24862G = new CustomerDialog(context).m24858C(message).m24869N("去开启", new h(result)).m24862G(C25727R.string.cancel, new g(result));
        this.f148429a = customerDialogM24862G;
        customerDialogM24862G.show();
    }

    /* renamed from: t */
    public final void m165628t(Context context, i result) {
        m165627s(context, "此功能需开启悬浮窗权限\n请开启后重试", result);
    }

    /* renamed from: e */
    public final void m165615e(final Context context, i onConfirmResult) {
        if (C41211f.m166618c()) {
            m165621m(context, onConfirmResult);
        } else if (Build.VERSION.SDK_INT >= 23) {
            m165628t(context, new f(context, onConfirmResult));
        }
    }

    /* renamed from: g */
    public final boolean m165616g(Context context) {
        if (C41211f.m166618c()) {
            return m165620l(context);
        }
        Boolean bool = Boolean.TRUE;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                bool = (Boolean) Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, context);
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(f148426b, (String) null, e11);
            }
        }
        return bool.booleanValue();
    }

    /* renamed from: h */
    public final int m165617h(Context context, float dp2) {
        return (int) ((dp2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: j */
    public final boolean m165618j(Context context) {
        return C41206a.m166590b(context);
    }

    /* renamed from: l */
    public final boolean m165620l(Context context) {
        return C41207b.m166594b(context);
    }

    /* renamed from: n */
    public final boolean m165622n(Context context) {
        return C41208c.m166598b(context);
    }

    /* renamed from: q */
    public final boolean m165625q(Context context) {
        return C41209d.m166608b(context);
    }

    /* renamed from: r */
    public final boolean m165626r(Context context) {
        return C41210e.m166612b(context);
    }
}
