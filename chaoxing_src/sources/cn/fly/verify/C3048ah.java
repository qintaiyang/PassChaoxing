package cn.fly.verify;

import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3045ae;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p055ui.BasePage;
import cn.fly.verify.p055ui.component.CommonProgressDialog;
import cn.fly.verify.p055ui.component.OneKeyLoginLayout;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3107l;
import cn.fly.verify.util.C3110o;

/* renamed from: cn.fly.verify.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3048ah extends BasePage implements InterfaceC3121y {

    /* renamed from: a */
    private AbstractC3054d<VerifyResult> f4763a;

    /* renamed from: b */
    private C3047ag f4764b;

    /* renamed from: c */
    private C3045ae.a f4765c;

    /* renamed from: d */
    private AbstractC3054d<C3040a> f4766d;

    /* renamed from: e */
    private boolean f4767e;

    /* renamed from: f */
    private boolean f4768f;

    /* renamed from: g */
    private boolean f4769g = false;

    /* renamed from: h */
    private int f4770h;

    /* renamed from: i */
    private ViewGroup f4771i;

    /* renamed from: j */
    private OneKeyLoginLayout f4772j;

    /* renamed from: k */
    private OAuthPageEventCallback.OAuthPageEventWrapper f4773k;

    /* renamed from: l */
    private String f4774l;

    /* renamed from: m */
    private String f4775m;

    /* renamed from: n */
    private int f4776n;

    /* renamed from: o */
    private Integer f4777o;

    /* renamed from: p */
    private String f4778p;

    /* renamed from: q */
    private C3080u f4779q;

    /* renamed from: r */
    private String f4780r;

    /* renamed from: c */
    private void m5462c() {
        OneKeyLoginLayout oneKeyLoginLayout = new OneKeyLoginLayout(this.activity, this.f4780r, this, this.f4774l);
        this.f4772j = oneKeyLoginLayout;
        this.activity.setContentView(oneKeyLoginLayout);
        Activity activity = this.activity;
        if (activity != null) {
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f4771i = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
        }
    }

    /* renamed from: a */
    public void m5464a() {
        OneKeyLoginLayout oneKeyLoginLayout = this.f4772j;
        if (oneKeyLoginLayout != null) {
            this.f4769g = oneKeyLoginLayout.getCheckboxState();
        }
        onCreate();
        OneKeyLoginLayout oneKeyLoginLayout2 = this.f4772j;
        if (oneKeyLoginLayout2 != null) {
            oneKeyLoginLayout2.resetCheckboxState(this.f4769g);
        }
        onResume();
    }

    /* renamed from: b */
    public void m5465b() {
        C3047ag c3047ag;
        Activity activity;
        int animRes;
        Activity activity2;
        String str;
        int animRes2;
        C3069k.m5587a().m5600g();
        C3067i.m5558a().m5566a(true);
        C3067i.m5558a().m5569b(false);
        if (this.activity == null || (c3047ag = this.f4764b) == null) {
            return;
        }
        if (c3047ag.m5299an()) {
            activity = this.activity;
            animRes = this.f4764b.m5303aq();
            animRes2 = this.f4764b.m5304ar();
        } else {
            if (this.f4764b.m5287ah()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_in");
                activity2 = this.activity;
                str = "fly_verify_translate_out";
            } else if (this.f4764b.m5291aj()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_right_in");
                activity2 = this.activity;
                str = "fly_verify_translate_left_out";
            } else if (this.f4764b.m5289ai()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_in");
                activity2 = this.activity;
                str = "fly_verify_translate_bottom_out";
            } else {
                if (!this.f4764b.m5293ak()) {
                    if (this.f4764b.m5295al()) {
                        activity = this.activity;
                        animRes = ResHelper.getAnimRes(activity, "fly_verify_fade_in");
                        activity2 = this.activity;
                        str = "fly_verify_fade_out";
                    }
                    this.activity.finish();
                }
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_zoom_in");
                activity2 = this.activity;
                str = "fly_verify_zoom_out";
            }
            animRes2 = ResHelper.getAnimRes(activity2, str);
        }
        activity.overridePendingTransition(animRes, animRes2);
        this.activity.finish();
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void cancelLogin() {
        AbstractC3054d<VerifyResult> abstractC3054d = this.f4763a;
        if (abstractC3054d != null) {
            abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_CANCEL_LOGIN));
        }
        m5465b();
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void customizeLogin() {
        final String strM5467a;
        OAuthPageEventCallback.LoginBtnClickedCallback loginBtnClickedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f4773k;
        if (oAuthPageEventWrapper != null && (loginBtnClickedCallback = oAuthPageEventWrapper.loginBtnClicked) != null) {
            try {
                loginBtnClickedCallback.handle();
            } catch (Throwable th) {
                C3118v.m5858a(th, "loginBtnClicked User code error");
            }
        }
        C3080u c3080u = this.f4779q;
        if (c3080u != null) {
            c3080u.m5718a(this.f4780r, this.f4775m, "login_start");
        }
        try {
            strM5467a = C3049ai.m5467a(this.f4775m, this.f4776n, this.f4777o, this.f4778p);
        } catch (Throwable th2) {
            C3118v.m5857a(th2);
            strM5467a = null;
        }
        C3040a c3040aM5567b = C3067i.m5558a().m5567b();
        if (c3040aM5567b == null || !c3040aM5567b.m5084f(this.f4775m)) {
            C3118v.m5856a("Get access code from operator server");
            if (this.f4780r.equals("CUCC")) {
                C3044ad.m5145d().mo5107c(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.ah.1
                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo5112a(C3040a c3040a) {
                        if (C3048ah.this.f4763a != null && !TextUtils.isEmpty(strM5467a)) {
                            C3048ah.this.f4763a.mo5112a((AbstractC3054d) new VerifyResult(c3040a.m5081e(), strM5467a, C3048ah.this.f4780r));
                        }
                        if (C3048ah.this.f4767e) {
                            C3048ah.this.m5465b();
                        }
                    }

                    @Override // cn.fly.verify.AbstractC3054d
                    /* renamed from: a */
                    public void mo5111a(VerifyException verifyException) {
                        if (C3048ah.this.f4763a != null) {
                            C3048ah.this.f4763a.mo5111a(verifyException);
                        }
                        if (C3048ah.this.f4767e) {
                            C3048ah.this.m5465b();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.f4763a != null && !TextUtils.isEmpty(strM5467a)) {
            this.f4763a.mo5112a((AbstractC3054d<VerifyResult>) new VerifyResult(c3040aM5567b.m5081e(), strM5467a, this.f4780r));
        }
        if (this.f4767e) {
            m5465b();
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public void doOtherLogin() {
        AbstractC3054d<VerifyResult> abstractC3054d = this.f4763a;
        if (abstractC3054d != null) {
            abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_OTHER_LOGIN));
        }
        if (this.f4768f) {
            m5465b();
        }
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public AbstractC3054d<VerifyResult> getCallback() {
        return this.f4763a;
    }

    @Override // cn.fly.verify.InterfaceC3121y
    public String getFakeNumber() {
        if (!TextUtils.isEmpty(this.f4774l)) {
            return this.f4774l;
        }
        C3040a c3040aM5567b = C3067i.m5558a().m5567b();
        return c3040aM5567b != null ? c3040aM5567b.m5085g() : "";
    }

    public C3048ah(int i9, boolean z9, boolean z10, AbstractC3054d<VerifyResult> abstractC3054d, C3045ae.a aVar, String str) {
        this.f4767e = z9;
        this.f4768f = z10;
        this.f4770h = i9;
        this.f4763a = abstractC3054d;
        this.f4765c = aVar;
        this.f4774l = str;
        C3044ad c3044adM5145d = C3044ad.m5145d();
        this.f4780r = "CUCC";
        this.f4775m = c3044adM5145d.f5086b;
        this.f4776n = c3044adM5145d.f5088d;
        this.f4777o = c3044adM5145d.f5089e;
        this.f4778p = c3044adM5145d.f5090f;
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public int getContentViewId() {
        return ResHelper.getLayoutRes(getContext(), "fly_verify_page_one_key_login");
    }

    @Override // cn.fly.tools.FakeActivity
    public void onDestroy() {
        OAuthPageEventCallback.PageClosedCallback pageClosedCallback;
        C3120x.m5890b().m5900a(true);
        super.onDestroy();
        this.f4763a = null;
        this.f4766d = null;
        C3118v.m5856a("OneKeyLoginPage onDestroy.");
        C3045ae.a aVar = this.f4765c;
        if (aVar != null) {
            aVar.mo5159a();
        }
        OneKeyLoginLayout oneKeyLoginLayout = this.f4772j;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.f4772j.getLoginAdapter().onDestroy();
        }
        CommonProgressDialog.dismissProgressDialog();
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f4773k;
        if (oAuthPageEventWrapper != null && (pageClosedCallback = oAuthPageEventWrapper.pageclosed) != null) {
            try {
                pageClosedCallback.handle();
            } catch (Throwable th) {
                C3118v.m5858a(th, "pageclosed User code error");
            }
        }
    }

    @Override // cn.fly.tools.FakeActivity
    public boolean onKeyEvent(int i9, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i9 == 4) {
            cancelLogin();
            return true;
        }
        return super.onKeyEvent(i9, keyEvent);
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public boolean onLeftEvent() {
        cancelLogin();
        return true;
    }

    @Override // cn.fly.tools.FakeActivity
    public void onResume() {
        super.onResume();
        OneKeyLoginLayout oneKeyLoginLayout = this.f4772j;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.f4772j.getLoginAdapter().onResume();
        }
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public void onViewClicked(View view) {
        C3047ag c3047ag;
        super.onViewClicked(view);
        int id = view.getId();
        ViewGroup viewGroup = this.f4771i;
        if (viewGroup != null && id == viewGroup.getId() && (c3047ag = this.f4764b) != null && c3047ag.m5265aT()) {
            cancelLogin();
        }
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public void onViewCreated(Throwable th) {
        OAuthPageEventCallback.PageOpenedCallback pageOpenedCallback;
        AbstractC3054d<VerifyResult> abstractC3054d;
        C3080u c3080uM5896a = C3120x.m5890b().m5896a();
        this.f4779q = c3080uM5896a;
        if (c3080uM5896a != null && th != null && (abstractC3054d = this.f4763a) != null) {
            abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), C3107l.m5791a(th)));
            finish();
            return;
        }
        AbstractC3054d<VerifyResult> abstractC3054dM5151e = C3044ad.m5145d().m5151e();
        if (abstractC3054dM5151e != null && abstractC3054dM5151e.f4811a.getAndSet(true)) {
            C3118v.m5856a("auth success after timeout");
            C3080u c3080u = this.f4779q;
            if (c3080u != null) {
                c3080u.m5718a(this.f4780r, this.f4775m, "timeout_success");
                this.f4779q.m5722b();
            }
            finish();
            return;
        }
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM5601h = C3069k.m5587a().m5601h();
        this.f4773k = oAuthPageEventWrapperM5601h;
        if (oAuthPageEventWrapperM5601h != null && (pageOpenedCallback = oAuthPageEventWrapperM5601h.pageOpened) != null) {
            try {
                pageOpenedCallback.handle();
            } catch (Throwable th2) {
                C3118v.m5858a(th2, "pageOpened User code error");
            }
        }
        PageCallback pageCallbackM5603j = C3069k.m5587a().m5603j();
        if (pageCallbackM5603j != null) {
            pageCallbackM5603j.pageCallback(6119140, C3107l.m5790a("oauthpage_opened", "oauthpage opened"));
        }
        C3067i.m5558a().m5569b(true);
        C3110o.m5837a(this.activity);
        Activity activity = this.activity;
        if (activity != null) {
            C3047ag c3047agM5836a = C3110o.m5836a(activity.getResources().getConfiguration().orientation);
            this.f4764b = c3047agM5836a;
            C3110o.m5838a(this.activity, c3047agM5836a);
            C3110o.m5845b(this.activity);
            C3110o.m5846b(this.activity, this.f4764b);
            C3047ag c3047ag = this.f4764b;
            if ((c3047ag == null || !c3047ag.m5305as()) && C3100e.m5759m() >= 21) {
                this.activity.getWindow().clearFlags(Integer.MIN_VALUE);
            }
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this.activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f4771i = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            m5462c();
        }
        C3120x.m5890b().m5900a(false);
        C3080u c3080u2 = this.f4779q;
        if (c3080u2 != null) {
            c3080u2.m5718a(this.f4780r, this.f4775m, "open_authpage_end");
        }
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public void getTitleStyle(BasePage.TitleStyle titleStyle) {
    }
}
