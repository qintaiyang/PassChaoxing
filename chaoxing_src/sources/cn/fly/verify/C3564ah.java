package cn.fly.verify;

import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3561ae;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.p088ui.BasePage;
import cn.fly.verify.p088ui.component.CommonProgressDialog;
import cn.fly.verify.p088ui.component.OneKeyLoginLayout;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3623l;
import cn.fly.verify.util.C3626o;

/* renamed from: cn.fly.verify.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3564ah extends BasePage implements InterfaceC3637y {

    /* renamed from: a */
    private AbstractC3570d<VerifyResult> f6470a;

    /* renamed from: b */
    private C3563ag f6471b;

    /* renamed from: c */
    private C3561ae.a f6472c;

    /* renamed from: d */
    private AbstractC3570d<C3556a> f6473d;

    /* renamed from: e */
    private boolean f6474e;

    /* renamed from: f */
    private boolean f6475f;

    /* renamed from: g */
    private boolean f6476g = false;

    /* renamed from: h */
    private int f6477h;

    /* renamed from: i */
    private ViewGroup f6478i;

    /* renamed from: j */
    private OneKeyLoginLayout f6479j;

    /* renamed from: k */
    private OAuthPageEventCallback.OAuthPageEventWrapper f6480k;

    /* renamed from: l */
    private String f6481l;

    /* renamed from: m */
    private String f6482m;

    /* renamed from: n */
    private int f6483n;

    /* renamed from: o */
    private Integer f6484o;

    /* renamed from: p */
    private String f6485p;

    /* renamed from: q */
    private C3596u f6486q;

    /* renamed from: r */
    private String f6487r;

    /* renamed from: c */
    private void m8753c() {
        OneKeyLoginLayout oneKeyLoginLayout = new OneKeyLoginLayout(this.activity, this.f6487r, this, this.f6481l);
        this.f6479j = oneKeyLoginLayout;
        this.activity.setContentView(oneKeyLoginLayout);
        Activity activity = this.activity;
        if (activity != null) {
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f6478i = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
        }
    }

    /* renamed from: a */
    public void m8755a() {
        OneKeyLoginLayout oneKeyLoginLayout = this.f6479j;
        if (oneKeyLoginLayout != null) {
            this.f6476g = oneKeyLoginLayout.getCheckboxState();
        }
        onCreate();
        OneKeyLoginLayout oneKeyLoginLayout2 = this.f6479j;
        if (oneKeyLoginLayout2 != null) {
            oneKeyLoginLayout2.resetCheckboxState(this.f6476g);
        }
        onResume();
    }

    /* renamed from: b */
    public void m8756b() {
        C3563ag c3563ag;
        Activity activity;
        int animRes;
        Activity activity2;
        String str;
        int animRes2;
        C3585k.m8878a().m8891g();
        C3583i.m8849a().m8857a(true);
        C3583i.m8849a().m8860b(false);
        if (this.activity == null || (c3563ag = this.f6471b) == null) {
            return;
        }
        if (c3563ag.m8590an()) {
            activity = this.activity;
            animRes = this.f6471b.m8594aq();
            animRes2 = this.f6471b.m8595ar();
        } else {
            if (this.f6471b.m8578ah()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_in");
                activity2 = this.activity;
                str = "fly_verify_translate_out";
            } else if (this.f6471b.m8582aj()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_right_in");
                activity2 = this.activity;
                str = "fly_verify_translate_left_out";
            } else if (this.f6471b.m8580ai()) {
                activity = this.activity;
                animRes = ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_in");
                activity2 = this.activity;
                str = "fly_verify_translate_bottom_out";
            } else {
                if (!this.f6471b.m8584ak()) {
                    if (this.f6471b.m8586al()) {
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

    @Override // cn.fly.verify.InterfaceC3637y
    public void cancelLogin() {
        AbstractC3570d<VerifyResult> abstractC3570d = this.f6470a;
        if (abstractC3570d != null) {
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_CANCEL_LOGIN));
        }
        m8756b();
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void customizeLogin() {
        final String strM8758a;
        OAuthPageEventCallback.LoginBtnClickedCallback loginBtnClickedCallback;
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f6480k;
        if (oAuthPageEventWrapper != null && (loginBtnClickedCallback = oAuthPageEventWrapper.loginBtnClicked) != null) {
            try {
                loginBtnClickedCallback.handle();
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "loginBtnClicked User code error");
            }
        }
        C3596u c3596u = this.f6486q;
        if (c3596u != null) {
            c3596u.m9009a(this.f6487r, this.f6482m, "login_start");
        }
        try {
            strM8758a = C3565ai.m8758a(this.f6482m, this.f6483n, this.f6484o, this.f6485p);
        } catch (Throwable th3) {
            C3634v.m9148a(th3);
            strM8758a = null;
        }
        C3556a c3556aM8858b = C3583i.m8849a().m8858b();
        if (c3556aM8858b == null || !c3556aM8858b.m8375f(this.f6482m)) {
            C3634v.m9147a("Get access code from operator server");
            if (this.f6487r.equals("CUCC")) {
                C3560ad.m8436d().mo8398c(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.ah.1
                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo8403a(C3556a c3556a) {
                        if (C3564ah.this.f6470a != null && !TextUtils.isEmpty(strM8758a)) {
                            C3564ah.this.f6470a.mo8403a((AbstractC3570d) new VerifyResult(c3556a.m8372e(), strM8758a, C3564ah.this.f6487r));
                        }
                        if (C3564ah.this.f6474e) {
                            C3564ah.this.m8756b();
                        }
                    }

                    @Override // cn.fly.verify.AbstractC3570d
                    /* renamed from: a */
                    public void mo8402a(VerifyException verifyException) {
                        if (C3564ah.this.f6470a != null) {
                            C3564ah.this.f6470a.mo8402a(verifyException);
                        }
                        if (C3564ah.this.f6474e) {
                            C3564ah.this.m8756b();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.f6470a != null && !TextUtils.isEmpty(strM8758a)) {
            this.f6470a.mo8403a((AbstractC3570d<VerifyResult>) new VerifyResult(c3556aM8858b.m8372e(), strM8758a, this.f6487r));
        }
        if (this.f6474e) {
            m8756b();
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public void doOtherLogin() {
        AbstractC3570d<VerifyResult> abstractC3570d = this.f6470a;
        if (abstractC3570d != null) {
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_LOGIN));
        }
        if (this.f6475f) {
            m8756b();
        }
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public AbstractC3570d<VerifyResult> getCallback() {
        return this.f6470a;
    }

    @Override // cn.fly.verify.InterfaceC3637y
    public String getFakeNumber() {
        if (!TextUtils.isEmpty(this.f6481l)) {
            return this.f6481l;
        }
        C3556a c3556aM8858b = C3583i.m8849a().m8858b();
        return c3556aM8858b != null ? c3556aM8858b.m8376g() : "";
    }

    public C3564ah(int i11, boolean z11, boolean z12, AbstractC3570d<VerifyResult> abstractC3570d, C3561ae.a aVar, String str) {
        this.f6474e = z11;
        this.f6475f = z12;
        this.f6477h = i11;
        this.f6470a = abstractC3570d;
        this.f6472c = aVar;
        this.f6481l = str;
        C3560ad c3560adM8436d = C3560ad.m8436d();
        this.f6487r = "CUCC";
        this.f6482m = c3560adM8436d.f6793b;
        this.f6483n = c3560adM8436d.f6795d;
        this.f6484o = c3560adM8436d.f6796e;
        this.f6485p = c3560adM8436d.f6797f;
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public int getContentViewId() {
        return ResHelper.getLayoutRes(getContext(), "fly_verify_page_one_key_login");
    }

    @Override // cn.fly.tools.FakeActivity
    public void onDestroy() {
        OAuthPageEventCallback.PageClosedCallback pageClosedCallback;
        C3636x.m9181b().m9191a(true);
        super.onDestroy();
        this.f6470a = null;
        this.f6473d = null;
        C3634v.m9147a("OneKeyLoginPage onDestroy.");
        C3561ae.a aVar = this.f6472c;
        if (aVar != null) {
            aVar.mo8450a();
        }
        OneKeyLoginLayout oneKeyLoginLayout = this.f6479j;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.f6479j.getLoginAdapter().onDestroy();
        }
        CommonProgressDialog.dismissProgressDialog();
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper = this.f6480k;
        if (oAuthPageEventWrapper != null && (pageClosedCallback = oAuthPageEventWrapper.pageclosed) != null) {
            try {
                pageClosedCallback.handle();
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "pageclosed User code error");
            }
        }
    }

    @Override // cn.fly.tools.FakeActivity
    public boolean onKeyEvent(int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i11 == 4) {
            cancelLogin();
            return true;
        }
        return super.onKeyEvent(i11, keyEvent);
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public boolean onLeftEvent() {
        cancelLogin();
        return true;
    }

    @Override // cn.fly.tools.FakeActivity
    public void onResume() {
        super.onResume();
        OneKeyLoginLayout oneKeyLoginLayout = this.f6479j;
        if (oneKeyLoginLayout != null && oneKeyLoginLayout.getLoginAdapter() != null) {
            this.f6479j.getLoginAdapter().onResume();
        }
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public void onViewClicked(View view) {
        C3563ag c3563ag;
        super.onViewClicked(view);
        int id2 = view.getId();
        ViewGroup viewGroup = this.f6478i;
        if (viewGroup != null && id2 == viewGroup.getId() && (c3563ag = this.f6471b) != null && c3563ag.m8556aT()) {
            cancelLogin();
        }
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public void onViewCreated(Throwable th2) {
        OAuthPageEventCallback.PageOpenedCallback pageOpenedCallback;
        AbstractC3570d<VerifyResult> abstractC3570d;
        C3596u c3596uM9187a = C3636x.m9181b().m9187a();
        this.f6486q = c3596uM9187a;
        if (c3596uM9187a != null && th2 != null && (abstractC3570d = this.f6470a) != null) {
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), C3623l.m9082a(th2)));
            finish();
            return;
        }
        AbstractC3570d<VerifyResult> abstractC3570dM8442e = C3560ad.m8436d().m8442e();
        if (abstractC3570dM8442e != null && abstractC3570dM8442e.f6518a.getAndSet(true)) {
            C3634v.m9147a("auth success after timeout");
            C3596u c3596u = this.f6486q;
            if (c3596u != null) {
                c3596u.m9009a(this.f6487r, this.f6482m, "timeout_success");
                this.f6486q.m9013b();
            }
            finish();
            return;
        }
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM8892h = C3585k.m8878a().m8892h();
        this.f6480k = oAuthPageEventWrapperM8892h;
        if (oAuthPageEventWrapperM8892h != null && (pageOpenedCallback = oAuthPageEventWrapperM8892h.pageOpened) != null) {
            try {
                pageOpenedCallback.handle();
            } catch (Throwable th3) {
                C3634v.m9149a(th3, "pageOpened User code error");
            }
        }
        PageCallback pageCallbackM8894j = C3585k.m8878a().m8894j();
        if (pageCallbackM8894j != null) {
            pageCallbackM8894j.pageCallback(6119140, C3623l.m9081a("oauthpage_opened", "oauthpage opened"));
        }
        C3583i.m8849a().m8860b(true);
        C3626o.m9128a(this.activity);
        Activity activity = this.activity;
        if (activity != null) {
            C3563ag c3563agM9127a = C3626o.m9127a(activity.getResources().getConfiguration().orientation);
            this.f6471b = c3563agM9127a;
            C3626o.m9129a(this.activity, c3563agM9127a);
            C3626o.m9136b(this.activity);
            C3626o.m9137b(this.activity, this.f6471b);
            C3563ag c3563ag = this.f6471b;
            if ((c3563ag == null || !c3563ag.m8596as()) && C3616e.m9050m() >= 21) {
                this.activity.getWindow().clearFlags(Integer.MIN_VALUE);
            }
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this.activity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
            this.f6478i = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            m8753c();
        }
        C3636x.m9181b().m9191a(false);
        C3596u c3596u2 = this.f6486q;
        if (c3596u2 != null) {
            c3596u2.m9009a(this.f6487r, this.f6482m, "open_authpage_end");
        }
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public void getTitleStyle(BasePage.TitleStyle titleStyle) {
    }
}
