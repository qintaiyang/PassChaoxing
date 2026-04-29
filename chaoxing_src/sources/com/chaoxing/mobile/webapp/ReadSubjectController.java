package com.chaoxing.mobile.webapp;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.p260ui.ReadSubjectFloatView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.util.C26117w;
import ga.C33328b;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadSubjectController implements LifecycleOwner {

    /* renamed from: f */
    public static final String f84440f = "readSubjectFloatLogoUrl";

    /* renamed from: g */
    public static final String f84441g = "readSubjectFloatOpenUrl";

    /* renamed from: h */
    public static final String f84442h = "readSubjectFloatStatus";

    /* renamed from: i */
    public static ReadSubjectController f84443i = new ReadSubjectController();

    /* renamed from: j */
    public static String f84444j;

    /* renamed from: k */
    public static String f84445k;

    /* renamed from: a */
    public ReadSubjectFloatView f84446a;

    /* renamed from: c */
    public boolean f84448c;

    /* renamed from: e */
    public LifecycleRegistry f84450e;

    /* renamed from: b */
    public InterfaceC24057a f84447b = new C22861a();

    /* renamed from: d */
    public InterfaceC8103d f84449d = new C22862b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ReadSubjectController$a */
    public class C22861a extends C24062c0 {
        public C22861a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            if (ReadSubjectController.this.f84446a == null || !ReadSubjectController.this.f84448c) {
                return;
            }
            if (!ReadSubjectController.m91828k(ReadSubjectController.this.f84446a.getContext())) {
                ReadSubjectController.this.m91830g();
            } else {
                ReadSubjectController.this.f84446a.m93417B();
                ReadSubjectController.this.f84448c = true;
            }
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            ReadSubjectController.this.m91832m();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ReadSubjectController$b */
    public class C22862b extends C8115p {
        public C22862b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (ReadSubjectController.this.f84446a == null || !ReadSubjectController.this.f84448c || AccountManager.m97946E().m98012c0() || !ReadSubjectController.m91828k(ReadSubjectController.this.f84446a.getContext())) {
                return;
            }
            ReadSubjectController.this.f84446a.m93417B();
            ReadSubjectController.this.f84448c = true;
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (ReadSubjectController.this.f84446a != null) {
                ReadSubjectController readSubjectController = ReadSubjectController.this;
                readSubjectController.f84448c = readSubjectController.f84446a.m93424w();
                ReadSubjectController.this.f84446a.m93422u();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ReadSubjectController$c */
    public class C22863c implements ReadSubjectFloatView.InterfaceC23314f {
        public C22863c() {
        }

        @Override // com.chaoxing.mobile.webapp.p260ui.ReadSubjectFloatView.InterfaceC23314f
        public void onClick() {
            String unused = ReadSubjectController.f84445k = ReadSubjectController.m91827j(C6759c.m24570a());
            if (!C26117w.m106867s(ReadSubjectController.f84445k)) {
                C22674c.m90872c(C6759c.m24570a(), null, ReadSubjectController.f84445k);
            }
            ReadSubjectController.this.m91832m();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ReadSubjectController$d */
    public class DialogInterfaceOnClickListenerC22864d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f84454a;

        public DialogInterfaceOnClickListenerC22864d(final Activity val$activity) {
            this.f84454a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ReadSubjectController.this.m91831l(this.f84454a);
        }
    }

    /* renamed from: g */
    public void m91830g() {
        this.f84448c = false;
        ReadSubjectFloatView readSubjectFloatView = this.f84446a;
        if (readSubjectFloatView != null) {
            readSubjectFloatView.m93426y();
            this.f84446a = null;
        }
        C8104e.m30969l().m30988v(this.f84449d);
    }

    /* renamed from: h */
    public static ReadSubjectController m91825h() {
        return f84443i;
    }

    /* renamed from: i */
    public static String m91826i(Context context) {
        if (!C26117w.m106867s(f84444j)) {
            return f84444j;
        }
        String strM91367f = C22775j0.m91367f(context, f84440f + AccountManager.m97946E().m97969F().getPuid(), "");
        f84444j = strM91367f;
        return strM91367f;
    }

    /* renamed from: j */
    public static String m91827j(Context context) {
        if (!C26117w.m106867s(f84445k)) {
            return f84445k;
        }
        String strM91367f = C22775j0.m91367f(context, f84441g + AccountManager.m97946E().m97969F().getPuid(), "");
        f84445k = strM91367f;
        return strM91367f;
    }

    /* renamed from: k */
    public static boolean m91828k(Context context) {
        try {
            return ((Boolean) C22775j0.m91366e(context, f84442h + AccountManager.m97946E().m97969F().getPuid(), Boolean.FALSE)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: n */
    public static void m91829n(Context context, String imgUrl, String url, boolean status) {
        f84444j = imgUrl;
        f84445k = url;
        C22775j0.m91371j(context, f84441g + AccountManager.m97946E().m97969F().getPuid(), url);
        C22775j0.m91371j(context, f84440f + AccountManager.m97946E().m97969F().getPuid(), imgUrl);
        C22775j0.m91370i(context, f84442h + AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(status));
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f84450e;
    }

    /* renamed from: l */
    public final void m91831l(Context activity) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
        activity.startActivity(intent);
    }

    /* renamed from: m */
    public void m91832m() {
        ReadSubjectFloatView readSubjectFloatView = this.f84446a;
        if (readSubjectFloatView != null) {
            readSubjectFloatView.m93422u();
        }
    }

    /* renamed from: p */
    public final void m91834p(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24883z(C8207R.string.comon_permission_system_alert_window);
        customerDialog.m24867L(C8207R.string.camera_no_pression_open_setting, new DialogInterfaceOnClickListenerC22864d(activity)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    private ReadSubjectController() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f84450e = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        AccountManager.m97946E().m98021l(this, this.f84447b);
    }

    /* renamed from: o */
    public void m91833o(Activity context) {
        if (C33328b.m135101a(context) && m91828k(C6759c.m24570a())) {
            if (C33960f.m137127c(m91827j(context))) {
                m91830g();
                return;
            }
            f84444j = m91826i(C6759c.m24570a());
            C8104e.m30969l().m30971d(this.f84449d);
            if (this.f84446a == null) {
                ReadSubjectFloatView readSubjectFloatView = new ReadSubjectFloatView(C6759c.m24570a());
                this.f84446a = readSubjectFloatView;
                readSubjectFloatView.m93416A();
            }
            this.f84446a.setLogo(f84444j);
            this.f84446a.setOnClickListener(new C22863c());
            if (!this.f84446a.m93424w() && !AccountManager.m97946E().m98012c0()) {
                this.f84446a.m93417B();
            }
        }
    }
}
