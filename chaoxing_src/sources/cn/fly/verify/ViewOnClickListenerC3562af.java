package cn.fly.verify;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.p074ui.AuthActivity;
import cn.fly.tools.FlyUIShell;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p088ui.component.CommonProgressDialog;
import cn.fly.verify.p088ui.component.OneKeyLoginLayout;
import cn.fly.verify.util.C3623l;
import cn.fly.verify.util.C3626o;
import com.cmic.gen.sdk.view.GenLoginAuthActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

@NBSInstrumented
/* renamed from: cn.fly.verify.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC3562af implements Application.ActivityLifecycleCallbacks, View.OnClickListener, InterfaceC3637y {

    /* renamed from: e */
    private static ViewOnClickListenerC3562af f6305e;

    /* renamed from: a */
    private Context f6306a;

    /* renamed from: b */
    private Activity f6307b;

    /* renamed from: c */
    private Activity f6308c;

    /* renamed from: d */
    private ViewGroup f6309d;

    /* renamed from: h */
    private LinearLayout f6312h;

    /* renamed from: i */
    private CheckBox f6313i;

    /* renamed from: j */
    private ImageView f6314j;

    /* renamed from: k */
    private TextView f6315k;

    /* renamed from: l */
    private TextView f6316l;

    /* renamed from: m */
    private C3563ag f6317m;

    /* renamed from: n */
    private String f6318n;

    /* renamed from: o */
    private OneKeyLoginLayout f6319o;

    /* renamed from: q */
    private OAuthPageEventCallback.OAuthPageEventWrapper f6321q;

    /* renamed from: r */
    private C3596u f6322r;

    /* renamed from: f */
    private Application.ActivityLifecycleCallbacks f6310f = null;

    /* renamed from: g */
    private ComponentCallbacks f6311g = null;

    /* renamed from: p */
    private boolean f6320p = false;

    /* renamed from: a */
    public static ViewOnClickListenerC3562af m8451a(Context context) {
        if (f6305e == null) {
            synchronized (C3559ac.class) {
                try {
                    if (f6305e == null) {
                        f6305e = new ViewOnClickListenerC3562af(context);
                    }
                } finally {
                }
            }
        }
        return f6305e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        OAuthPageEventCallback.PageClosedCallback pageClosedCallback;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityDestroyed.");
                C3583i.m8849a().m8851a((Activity) null);
            }
        } catch (Throwable unused) {
        }
        this.f6307b = null;
        try {
            if (activity instanceof AuthActivity) {
                this.f6308c = null;
                if (this.f6311g != null) {
                    activity.getApplication().unregisterComponentCallbacks(this.f6311g);
                    this.f6311g = null;
                }
                OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f6321q;
                if (oAuthPageEventWrapper != null && (pageClosedCallback = oAuthPageEventWrapper.pageclosed) != null) {
                    try {
                        pageClosedCallback.handle();
                    } catch (Throwable th2) {
                        C3634v.m9149a(th2, "pageclosed ==> User Code error");
                    }
                }
                CommonProgressDialog.dismissProgressDialog();
                OneKeyLoginLayout oneKeyLoginLayout = this.f6319o;
                if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
                    this.f6319o.getLoginAdapter().onDestroy();
                }
                this.f6312h = null;
                this.f6313i = null;
                this.f6314j = null;
                this.f6315k = null;
                this.f6316l = null;
                this.f6309d = null;
                this.f6319o = null;
                this.f6321q = null;
                C3583i.m8849a().m8857a(true);
                C3583i.m8849a().m8860b(false);
                C3636x.m9181b().m9191a(true);
            }
        } catch (NoClassDefFoundError unused2) {
            C3583i.m8849a().m8857a(true);
            C3583i.m8849a().m8860b(false);
        }
    }

    /* renamed from: a */
    private static List<View> m8452a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                arrayList.add(childAt);
                arrayList.addAll(m8452a(childAt));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Activity m8456b() {
        return this.f6307b;
    }

    /* renamed from: c */
    public void m8457c() {
        if (this.f6308c != null) {
            OneKeyLoginLayout oneKeyLoginLayout = this.f6319o;
            if (oneKeyLoginLayout != null) {
                this.f6320p = oneKeyLoginLayout.getCheckboxState();
            }
            OneKeyLoginLayout oneKeyLoginLayout2 = new OneKeyLoginLayout(this.f6308c, "CTCC", this);
            this.f6319o = oneKeyLoginLayout2;
            this.f6308c.setContentView(oneKeyLoginLayout2);
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this.f6308c.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f6309d = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            this.f6319o.resetCheckboxState(this.f6320p);
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void cancelLogin() {
        ImageView imageView = this.f6314j;
        if (imageView != null) {
            imageView.performClick();
        }
        CtAuth.getInstance().finishAuthActivity();
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void customizeLogin() {
        OAuthPageEventCallback.LoginBtnClickedCallback loginBtnClickedCallback;
        C3596u c3596u = this.f6322r;
        if (c3596u != null) {
            c3596u.m9009a("CTCC", C3579e.f6557a.get(), "login_start");
        }
        CheckBox checkBox = this.f6313i;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        LinearLayout linearLayout = this.f6312h;
        if (linearLayout != null) {
            linearLayout.performClick();
        }
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f6321q;
        if (oAuthPageEventWrapper == null || (loginBtnClickedCallback = oAuthPageEventWrapper.loginBtnClicked) == null) {
            return;
        }
        try {
            loginBtnClickedCallback.handle();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "loginBtnClicked ==> User Code error");
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void doOtherLogin() {
        TextView textView = this.f6315k;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public String getFakeNumber() {
        return TextUtils.isEmpty(this.f6318n) ? "" : this.f6318n;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC3570d<VerifyResult> abstractC3570dM8431e;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3583i.m8849a().m8851a(activity);
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityCreated.");
            }
        } catch (Throwable unused) {
        }
        try {
            if (activity instanceof AuthActivity) {
                Intent intent = activity.getIntent();
                if (intent == null) {
                    intent = new Intent();
                    intent.putExtra("needSetView", true);
                }
                activity.setIntent(intent);
                if (bundle == null) {
                    this.f6322r = C3636x.m9181b().m9187a();
                    if (!C3623l.m9090c().equals("CTCC") || (abstractC3570dM8431e = C3559ac.m8410d().m8431e()) == null || !abstractC3570dM8431e.f6518a.getAndSet(true)) {
                        m8454d();
                        C3626o.m9136b(activity);
                        C3563ag c3563agM9127a = C3626o.m9127a(activity.getResources().getConfiguration().orientation);
                        this.f6317m = c3563agM9127a;
                        C3626o.m9129a(activity, c3563agM9127a);
                        C3626o.m9137b(activity, this.f6317m);
                        C3626o.m9128a(activity);
                        if (C3623l.m9090c().equals("CTCC")) {
                            C3636x.m9181b().m9191a(false);
                            C3596u c3596u = this.f6322r;
                            if (c3596u != null) {
                                c3596u.m9009a("CTCC", C3579e.f6557a.get(), "open_authpage_end");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C3634v.m9147a("auth success after timeout");
                    C3596u c3596u2 = this.f6322r;
                    if (c3596u2 != null) {
                        c3596u2.m9009a("CTCC", (String) null, "timeout_success");
                        this.f6322r.m9013b();
                    }
                }
                activity.finish();
            }
        } catch (NoClassDefFoundError unused2) {
            C3583i.m8849a().m8860b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityPaused.");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        OneKeyLoginLayout oneKeyLoginLayout;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityResumed.");
            }
        } catch (Throwable unused) {
        }
        this.f6307b = activity;
        try {
            if (!(activity instanceof AuthActivity) || (oneKeyLoginLayout = this.f6319o) == null || oneKeyLoginLayout.getLoginAdapter() == null) {
                return;
            }
            this.f6319o.getLoginAdapter().onResume();
        } catch (NoClassDefFoundError unused2) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityStarted.");
            }
        } catch (Throwable unused) {
        }
        this.f6307b = activity;
        try {
            if (activity instanceof AuthActivity) {
                C3636x.m9181b().m9191a(false);
                this.f6308c = activity;
                ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
                Intent intent = activity.getIntent();
                boolean booleanExtra = true;
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("needSetView", true);
                    intent.putExtra("needSetView", false);
                    activity.setIntent(intent);
                }
                for (View view : m8452a(viewGroup)) {
                    if (view.getId() == ResHelper.getIdRes(this.f6306a, "ct_account_login_btn")) {
                        this.f6312h = (LinearLayout) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f6306a, "ct_auth_privacy_checkbox")) {
                        this.f6313i = (CheckBox) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f6306a, "ct_account_nav_goback")) {
                        this.f6314j = (ImageView) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f6306a, "ct_account_other_login_way")) {
                        this.f6315k = (TextView) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f6306a, "ct_account_desensphone")) {
                        this.f6316l = (TextView) view;
                    }
                    if (booleanExtra) {
                        viewGroup.setVisibility(8);
                    }
                }
                TextView textView = this.f6316l;
                if (textView != null) {
                    this.f6318n = textView.getText().toString();
                }
                if (booleanExtra) {
                    m8453a(activity);
                }
            }
        } catch (NoClassDefFoundError unused2) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3634v.m9147a(activity.getClass().getSimpleName() + " onActivityStopped.");
            }
        } catch (Throwable unused) {
        }
    }

    private ViewOnClickListenerC3562af(Context context) {
        this.f6306a = null;
        if (context != null) {
            this.f6306a = context.getApplicationContext();
        }
    }

    /* renamed from: d */
    private void m8454d() {
        OAuthPageEventCallback.PageOpenedCallback pageOpenedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM8892h = C3585k.m8878a().m8892h();
        this.f6321q = oAuthPageEventWrapperM8892h;
        if (oAuthPageEventWrapperM8892h != null && (pageOpenedCallback = oAuthPageEventWrapperM8892h.pageOpened) != null) {
            try {
                pageOpenedCallback.handle();
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "pageOpened ==> User Code error");
            }
        }
        PageCallback pageCallbackM8894j = C3585k.m8878a().m8894j();
        if (pageCallbackM8894j != null) {
            pageCallbackM8894j.pageCallback(6119140, C3623l.m9081a("oauthpage_opened", "oauthpage opened"));
        }
        C3583i.m8849a().m8860b(true);
    }

    /* renamed from: a */
    public void m8455a() {
        if (this.f6307b != null) {
            this.f6307b = null;
            this.f6308c = null;
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public AbstractC3570d<VerifyResult> getCallback() {
        return C3559ac.m8410d().m8431e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3563ag c3563ag;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        ViewGroup viewGroup = this.f6309d;
        if (viewGroup != null && id2 == viewGroup.getId() && (c3563ag = this.f6317m) != null && c3563ag.m8556aT()) {
            cancelLogin();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a */
    private void m8453a(Activity activity) {
        OneKeyLoginLayout oneKeyLoginLayout = new OneKeyLoginLayout(activity, "CTCC", this);
        this.f6319o = oneKeyLoginLayout;
        activity.setContentView(oneKeyLoginLayout);
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        this.f6309d = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
