package com.chaoxing.mobile.miaoyan;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import cn.fly.verify.FlyVerify;
import cn.fly.verify.p088ui.component.CommonProgressDialog;
import cn.fly.verify.p088ui.component.LoginAdapter;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.miaoyan.MobPrivacyView;
import com.chaoxing.mobile.miaoyan.ViewOnClickListenerC17175a;
import com.chaoxing.mobile.study.account.QuickLoginSelector;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1088xj.C41409a;
import p1088xj.C41412d;
import p1156zg.C41939h;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.miaoyan.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC17175a extends LoginAdapter implements View.OnClickListener {

    /* renamed from: a */
    public CToolbar f61396a;

    /* renamed from: b */
    public TextView f61397b;

    /* renamed from: c */
    public TextView f61398c;

    /* renamed from: d */
    public TextView f61399d;

    /* renamed from: e */
    public TextView f61400e;

    /* renamed from: f */
    public MobPrivacyView f61401f;

    /* renamed from: g */
    public View f61402g;

    /* renamed from: h */
    public final CToolbar.InterfaceC8173c f61403h = new CToolbar.InterfaceC8173c() { // from class: xj.b
        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public final void onActionClick(CToolbar cToolbar, View view) {
            ViewOnClickListenerC17175a.m66628a(this.f150654a, cToolbar, view);
        }
    };

    /* renamed from: i */
    public final MobPrivacyView.InterfaceC17174b f61404i = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.a$a */
    public class a implements MobPrivacyView.InterfaceC17174b {
        @Override // com.chaoxing.mobile.miaoyan.MobPrivacyView.InterfaceC17174b
        /* renamed from: c */
        public void mo66627c(int operatorType) {
            if (operatorType == 1) {
                C22674c.m90871b(ViewOnClickListenerC17175a.this.getActivity(), ViewOnClickListenerC17175a.this.getActivity().getString(C8207R.string.cx_shanyan_yidong_privacy), "https://wap.cmpassport.com/resources/html/contract.html");
            } else if (operatorType == 2) {
                C22674c.m90871b(ViewOnClickListenerC17175a.this.getActivity(), ViewOnClickListenerC17175a.this.getActivity().getString(C8207R.string.cx_shanyan_liantong_privacy), "https://wap.cmpassport.com/resources/html/contract.html");
            } else if (operatorType == 3) {
                C22674c.m90871b(ViewOnClickListenerC17175a.this.getActivity(), ViewOnClickListenerC17175a.this.getActivity().getString(C8207R.string.cx_shanyan_dianxin_privacy), "https://wap.cmpassport.com/resources/html/contract.html");
            }
        }

        public a() {
        }

        @Override // com.chaoxing.mobile.miaoyan.MobPrivacyView.InterfaceC17174b
        /* renamed from: a */
        public void mo66625a() {
            C32300a.m131644a().m131646b().mo4595a(ViewOnClickListenerC17175a.this.getActivity(), new WebLink().setUrl(PrivacyPolicyHelper.f26885b));
        }

        @Override // com.chaoxing.mobile.miaoyan.MobPrivacyView.InterfaceC17174b
        /* renamed from: b */
        public void mo66626b() {
            C32300a.m131644a().m131646b().mo4595a(ViewOnClickListenerC17175a.this.getActivity(), new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
        }
    }

    /* renamed from: b */
    public final GradientDrawable m66629b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FF0099FF"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getActivity(), 4.0f));
        return gradientDrawable;
    }

    /* renamed from: c */
    public final GradientDrawable m66630c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable.setStroke((int) C6514d.m23592a(getActivity(), 1.0f), Color.parseColor("#FFE6E6E6"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getActivity(), 4.0f));
        return gradientDrawable;
    }

    /* renamed from: d */
    public final void m66631d() {
        this.f61402g.setVisibility(8);
    }

    /* renamed from: f */
    public final void m66633f(View view) {
        this.f61402g = view.findViewById(C8207R.id.pb_loading);
        this.f61396a = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f61397b = (TextView) view.findViewById(C8207R.id.tv_number);
        this.f61398c = (TextView) view.findViewById(C8207R.id.tv_slogan);
        this.f61399d = (TextView) view.findViewById(C8207R.id.tv_login);
        this.f61400e = (TextView) view.findViewById(C8207R.id.tv_other_login);
        this.f61401f = (MobPrivacyView) view.findViewById(C8207R.id.view_privacy);
        this.f61396a.setOnActionClickListener(this.f61403h);
        this.f61399d.setOnClickListener(this);
        this.f61400e.setOnClickListener(this);
        this.f61401f.setOnPrivacyClickListener(this.f61404i);
    }

    /* renamed from: g */
    public final boolean m66634g() {
        return MobManager.f61385g == MobManager.Mode.Login;
    }

    /* renamed from: h */
    public final void m66635h() {
        if (!this.f61401f.m66623g()) {
            C6518a.m23606k(getActivity(), getActivity().getString(C8207R.string.cx_shanyan_privacy_toast)).m23623s();
            return;
        }
        m66642o();
        getAgreementCheckbox().setChecked(true);
        getLoginBtn().performClick();
        CommonProgressDialog.dismissProgressDialog();
        C41939h.m169691c().m169700l();
    }

    /* renamed from: k */
    public final void m66638k() {
        this.f61399d.setText(m66634g() ? C8207R.string.cx_shanyan_mobile_one_click_login : C8207R.string.cx_shanyan_mobile_one_click_resister);
        this.f61399d.setBackground(m66629b());
        this.f61400e.setText(m66634g() ? C8207R.string.cx_shanyan_other_mobile_login : C8207R.string.cx_shanyan_other_mobile_register);
        this.f61400e.setBackground(m66630c());
    }

    /* renamed from: o */
    public final void m66642o() {
        this.f61402g.setVisibility(0);
    }

    @Subscribe
    public void onReceiveLoadingEvent(C41409a event) {
        if (event.f150653a) {
            m66642o();
        } else {
            m66631d();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m66628a(ViewOnClickListenerC17175a viewOnClickListenerC17175a, CToolbar cToolbar, View view) {
        viewOnClickListenerC17175a.getClass();
        if (view == cToolbar.getLeftAction()) {
            FlyVerify.finishOAuthPage();
        } else if (view == cToolbar.getRightAction()) {
            C22674c.m90871b(viewOnClickListenerC17175a.getActivity(), viewOnClickListenerC17175a.getActivity().getString(C8207R.string.setting_feedback), C40492a.m164689N1());
        }
    }

    /* renamed from: e */
    public final void m66632e() {
        getBodyView().setVisibility(8);
        getTitlelayout().setVisibility(8);
        View viewInflate = View.inflate(getActivity(), C8207R.layout.activity_login_miaoyan, null);
        ((LinearLayout) getContainerView()).addView(viewInflate, new LinearLayout.LayoutParams(-1, -1));
        m66633f(viewInflate);
        m66641n();
        m66640m();
        m66638k();
    }

    /* renamed from: i */
    public final void m66636i() {
        if (m66634g()) {
            QuickLoginSelector.m87994a().m87999f(getActivity());
        } else {
            QuickLoginSelector.m87994a().m88000g(getActivity());
        }
    }

    /* renamed from: j */
    public final void m66637j() {
        Activity activity = getActivity();
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(activity.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(activity.getWindow(), -1, true);
        }
    }

    /* renamed from: l */
    public final void m66639l() {
        this.f61397b.setText(getSecurityPhoneText().getText().toString());
    }

    /* renamed from: m */
    public final void m66640m() {
        String string;
        int iM167711a = C41412d.m167711a();
        if (iM167711a == 1) {
            string = getActivity().getString(C8207R.string.cx_shanyan_yidong_authentication);
        } else if (iM167711a == 2) {
            string = getActivity().getString(C8207R.string.cx_shanyan_liangtong_authentication);
        } else if (iM167711a == 3) {
            string = getActivity().getString(C8207R.string.cx_shanyan_dianxin_authentication);
        } else {
            string = "";
        }
        this.f61398c.setText(string);
    }

    /* renamed from: n */
    public final void m66641n() {
        String string;
        if (m66634g()) {
            string = getActivity().getString(C8207R.string.cx_shanyan_mobile_quick_login);
        } else {
            string = getActivity().getString(C25727R.string.register_tip_title);
        }
        this.f61396a.setTitle(string);
        this.f61396a.getRightAction().setText(getActivity().getString(C8207R.string.service_online));
        this.f61396a.getRightAction().setTextSize(2, 13.0f);
        this.f61396a.getRightAction().setTextColor(Color.parseColor("#FF999999"));
        this.f61396a.getRightAction().setVisibility(0);
    }

    @Override // cn.fly.verify.p088ui.component.LoginAdapter, android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        super.onClick(view);
        if (view == this.f61399d) {
            m66635h();
        } else if (view == this.f61400e) {
            m66636i();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // cn.fly.verify.p088ui.component.LoginAdapter
    public void onCreate() {
        super.onCreate();
        getActivity().overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.slide_out_right);
        EventBus.getDefault().register(this);
        m66637j();
        MobManager.m66607e().m66612h();
        m66632e();
    }

    @Override // cn.fly.verify.p088ui.component.LoginAdapter
    public void onDestroy() {
        MobManager.m66607e().m66613j();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // cn.fly.verify.p088ui.component.LoginAdapter
    public void onResume() {
        super.onResume();
        m66639l();
    }
}
