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
import cn.com.chinatelecom.account.sdk.p041ui.AuthActivity;
import cn.fly.tools.FlyUIShell;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p055ui.component.CommonProgressDialog;
import cn.fly.verify.p055ui.component.OneKeyLoginLayout;
import cn.fly.verify.util.C3107l;
import cn.fly.verify.util.C3110o;
import com.cmic.gen.sdk.view.GenLoginAuthActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

@NBSInstrumented
/* renamed from: cn.fly.verify.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC3046af implements Application.ActivityLifecycleCallbacks, View.OnClickListener, InterfaceC3121y {

    /* renamed from: e */
    private static ViewOnClickListenerC3046af f4598e;

    /* renamed from: a */
    private Context f4599a;

    /* renamed from: b */
    private Activity f4600b;

    /* renamed from: c */
    private Activity f4601c;

    /* renamed from: d */
    private ViewGroup f4602d;

    /* renamed from: h */
    private LinearLayout f4605h;

    /* renamed from: i */
    private CheckBox f4606i;

    /* renamed from: j */
    private ImageView f4607j;

    /* renamed from: k */
    private TextView f4608k;

    /* renamed from: l */
    private TextView f4609l;

    /* renamed from: m */
    private C3047ag f4610m;

    /* renamed from: n */
    private String f4611n;

    /* renamed from: o */
    private OneKeyLoginLayout f4612o;

    /* renamed from: q */
    private OAuthPageEventCallback.OAuthPageEventWrapper f4614q;

    /* renamed from: r */
    private C3080u f4615r;

    /* renamed from: f */
    private Application.ActivityLifecycleCallbacks f4603f = null;

    /* renamed from: g */
    private ComponentCallbacks f4604g = null;

    /* renamed from: p */
    private boolean f4613p = false;

    /* renamed from: a */
    public static ViewOnClickListenerC3046af m5160a(Context context) {
        if (f4598e == null) {
            synchronized (C3043ac.class) {
                try {
                    if (f4598e == null) {
                        f4598e = new ViewOnClickListenerC3046af(context);
                    }
                } finally {
                }
            }
        }
        return f4598e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        OAuthPageEventCallback.PageClosedCallback pageClosedCallback;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityDestroyed.");
                C3067i.m5558a().m5560a((Activity) null);
            }
        } catch (Throwable unused) {
        }
        this.f4600b = null;
        try {
            if (activity instanceof AuthActivity) {
                this.f4601c = null;
                if (this.f4604g != null) {
                    activity.getApplication().unregisterComponentCallbacks(this.f4604g);
                    this.f4604g = null;
                }
                OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f4614q;
                if (oAuthPageEventWrapper != null && (pageClosedCallback = oAuthPageEventWrapper.pageclosed) != null) {
                    try {
                        pageClosedCallback.handle();
                    } catch (Throwable th) {
                        C3118v.m5858a(th, "pageclosed ==> User Code error");
                    }
                }
                CommonProgressDialog.dismissProgressDialog();
                OneKeyLoginLayout oneKeyLoginLayout = this.f4612o;
                if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
                    this.f4612o.getLoginAdapter().onDestroy();
                }
                this.f4605h = null;
                this.f4606i = null;
                this.f4607j = null;
                this.f4608k = null;
                this.f4609l = null;
                this.f4602d = null;
                this.f4612o = null;
                this.f4614q = null;
                C3067i.m5558a().m5566a(true);
                C3067i.m5558a().m5569b(false);
                C3120x.m5890b().m5900a(true);
            }
        } catch (NoClassDefFoundError unused2) {
            C3067i.m5558a().m5566a(true);
            C3067i.m5558a().m5569b(false);
        }
    }

    /* renamed from: a */
    private static List<View> m5161a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                View childAt = viewGroup.getChildAt(i9);
                arrayList.add(childAt);
                arrayList.addAll(m5161a(childAt));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Activity m5165b() {
        return this.f4600b;
    }

    /* renamed from: c */
    public void m5166c() {
        if (this.f4601c != null) {
            OneKeyLoginLayout oneKeyLoginLayout = this.f4612o;
            if (oneKeyLoginLayout != null) {
                this.f4613p = oneKeyLoginLayout.getCheckboxState();
            }
            OneKeyLoginLayout oneKeyLoginLayout2 = new OneKeyLoginLayout(this.f4601c, "CTCC", this);
            this.f4612o = oneKeyLoginLayout2;
            this.f4601c.setContentView(oneKeyLoginLayout2);
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this.f4601c.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f4602d = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            this.f4612o.resetCheckboxState(this.f4613p);
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void cancelLogin() {
        ImageView imageView = this.f4607j;
        if (imageView != null) {
            imageView.performClick();
        }
        CtAuth.getInstance().finishAuthActivity();
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void customizeLogin() {
        OAuthPageEventCallback.LoginBtnClickedCallback loginBtnClickedCallback;
        C3080u c3080u = this.f4615r;
        if (c3080u != null) {
            c3080u.m5718a("CTCC", C3063e.f4850a.get(), "login_start");
        }
        CheckBox checkBox = this.f4606i;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        LinearLayout linearLayout = this.f4605h;
        if (linearLayout != null) {
            linearLayout.performClick();
        }
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f4614q;
        if (oAuthPageEventWrapper == null || (loginBtnClickedCallback = oAuthPageEventWrapper.loginBtnClicked) == null) {
            return;
        }
        try {
            loginBtnClickedCallback.handle();
        } catch (Throwable th) {
            C3118v.m5858a(th, "loginBtnClicked ==> User Code error");
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void doOtherLogin() {
        TextView textView = this.f4608k;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public String getFakeNumber() {
        return TextUtils.isEmpty(this.f4611n) ? "" : this.f4611n;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC3054d<VerifyResult> abstractC3054dM5140e;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3067i.m5558a().m5560a(activity);
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityCreated.");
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
                    this.f4615r = C3120x.m5890b().m5896a();
                    if (!C3107l.m5799c().equals("CTCC") || (abstractC3054dM5140e = C3043ac.m5119d().m5140e()) == null || !abstractC3054dM5140e.f4811a.getAndSet(true)) {
                        m5163d();
                        C3110o.m5845b(activity);
                        C3047ag c3047agM5836a = C3110o.m5836a(activity.getResources().getConfiguration().orientation);
                        this.f4610m = c3047agM5836a;
                        C3110o.m5838a(activity, c3047agM5836a);
                        C3110o.m5846b(activity, this.f4610m);
                        C3110o.m5837a(activity);
                        if (C3107l.m5799c().equals("CTCC")) {
                            C3120x.m5890b().m5900a(false);
                            C3080u c3080u = this.f4615r;
                            if (c3080u != null) {
                                c3080u.m5718a("CTCC", C3063e.f4850a.get(), "open_authpage_end");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C3118v.m5856a("auth success after timeout");
                    C3080u c3080u2 = this.f4615r;
                    if (c3080u2 != null) {
                        c3080u2.m5718a("CTCC", (String) null, "timeout_success");
                        this.f4615r.m5722b();
                    }
                }
                activity.finish();
            }
        } catch (NoClassDefFoundError unused2) {
            C3067i.m5558a().m5569b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityPaused.");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        OneKeyLoginLayout oneKeyLoginLayout;
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityResumed.");
            }
        } catch (Throwable unused) {
        }
        this.f4600b = activity;
        try {
            if (!(activity instanceof AuthActivity) || (oneKeyLoginLayout = this.f4612o) == null || oneKeyLoginLayout.getLoginAdapter() == null) {
                return;
            }
            this.f4612o.getLoginAdapter().onResume();
        } catch (NoClassDefFoundError unused2) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityStarted.");
            }
        } catch (Throwable unused) {
        }
        this.f4600b = activity;
        try {
            if (activity instanceof AuthActivity) {
                C3120x.m5890b().m5900a(false);
                this.f4601c = activity;
                ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
                Intent intent = activity.getIntent();
                boolean booleanExtra = true;
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("needSetView", true);
                    intent.putExtra("needSetView", false);
                    activity.setIntent(intent);
                }
                for (View view : m5161a(viewGroup)) {
                    if (view.getId() == ResHelper.getIdRes(this.f4599a, "ct_account_login_btn")) {
                        this.f4605h = (LinearLayout) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f4599a, "ct_auth_privacy_checkbox")) {
                        this.f4606i = (CheckBox) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f4599a, "ct_account_nav_goback")) {
                        this.f4607j = (ImageView) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f4599a, "ct_account_other_login_way")) {
                        this.f4608k = (TextView) view;
                    }
                    if (view.getId() == ResHelper.getIdRes(this.f4599a, "ct_account_desensphone")) {
                        this.f4609l = (TextView) view;
                    }
                    if (booleanExtra) {
                        viewGroup.setVisibility(8);
                    }
                }
                TextView textView = this.f4609l;
                if (textView != null) {
                    this.f4611n = textView.getText().toString();
                }
                if (booleanExtra) {
                    m5162a(activity);
                }
            }
        } catch (NoClassDefFoundError unused2) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            if ((activity instanceof FlyUIShell) || (activity instanceof AuthActivity) || (activity instanceof GenLoginAuthActivity)) {
                C3118v.m5856a(activity.getClass().getSimpleName() + " onActivityStopped.");
            }
        } catch (Throwable unused) {
        }
    }

    private ViewOnClickListenerC3046af(Context context) {
        this.f4599a = null;
        if (context != null) {
            this.f4599a = context.getApplicationContext();
        }
    }

    /* renamed from: d */
    private void m5163d() {
        OAuthPageEventCallback.PageOpenedCallback pageOpenedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM5601h = C3069k.m5587a().m5601h();
        this.f4614q = oAuthPageEventWrapperM5601h;
        if (oAuthPageEventWrapperM5601h != null && (pageOpenedCallback = oAuthPageEventWrapperM5601h.pageOpened) != null) {
            try {
                pageOpenedCallback.handle();
            } catch (Throwable th) {
                C3118v.m5858a(th, "pageOpened ==> User Code error");
            }
        }
        PageCallback pageCallbackM5603j = C3069k.m5587a().m5603j();
        if (pageCallbackM5603j != null) {
            pageCallbackM5603j.pageCallback(6119140, C3107l.m5790a("oauthpage_opened", "oauthpage opened"));
        }
        C3067i.m5558a().m5569b(true);
    }

    /* renamed from: a */
    public void m5164a() {
        if (this.f4600b != null) {
            this.f4600b = null;
            this.f4601c = null;
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public AbstractC3054d<VerifyResult> getCallback() {
        return C3043ac.m5119d().m5140e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3047ag c3047ag;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id = view.getId();
        ViewGroup viewGroup = this.f4602d;
        if (viewGroup != null && id == viewGroup.getId() && (c3047ag = this.f4610m) != null && c3047ag.m5265aT()) {
            cancelLogin();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a */
    private void m5162a(Activity activity) {
        OneKeyLoginLayout oneKeyLoginLayout = new OneKeyLoginLayout(activity, "CTCC", this);
        this.f4612o = oneKeyLoginLayout;
        activity.setContentView(oneKeyLoginLayout);
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        this.f4602d = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
