package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23072h;
import com.chaoxing.mobile.webapp.jsprotocal.SpinnerMenu;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CUSTOM_TOPBTN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23266u extends AbstractC22898a {

    /* renamed from: s */
    public static final int f85822s = 44032;

    /* renamed from: k */
    public WebToolbar f85823k;

    /* renamed from: l */
    public View f85824l;

    /* renamed from: m */
    public SpinnerMenu f85825m;

    /* renamed from: n */
    public C23072h f85826n;

    /* renamed from: o */
    public CourseTopicListTitleBarDialog f85827o;

    /* renamed from: p */
    public SpinnerMenu.SpinnerChild f85828p;

    /* renamed from: q */
    public CourseTopicListTitleBarDialog.InterfaceC15974e<SpinnerMenu.SpinnerChild> f85829q;

    /* renamed from: r */
    public DialogInterface.OnDismissListener f85830r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.u$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C23266u.this.f84537h != null) {
                if (C23266u.this.f85825m.getShow() == 1) {
                    C23266u.this.f84537h.mo93508I8(1);
                } else {
                    C23266u.this.f84537h.mo93508I8(-1);
                }
            }
            C23266u.this.m93220S();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.u$b */
    public class b implements CourseTopicListTitleBarDialog.InterfaceC15974e<SpinnerMenu.SpinnerChild> {
        public b() {
        }

        @Override // com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog.InterfaceC15974e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49479a(SpinnerMenu.SpinnerChild item) {
            if (C23266u.this.f85827o != null) {
                C23266u.this.f85827o.dismiss();
            }
            if (item == null) {
                return;
            }
            C23266u c23266u = C23266u.this;
            c23266u.f85828p = item;
            c23266u.m93218R(item.getMenu());
            C23266u c23266u2 = C23266u.this;
            c23266u2.m91917r(c23266u2.f84532c, item.getOption());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.u$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (C23266u.this.f84537h != null) {
                C23266u.this.f84537h.mo93508I8(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m93218R(String title) {
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v != null) {
            interfaceC23363v.mo93549d4(title);
        }
    }

    /* renamed from: Q */
    public final void m93219Q() {
        List<SpinnerMenu.SpinnerChild> children = this.f85825m.getChildren();
        for (int i11 = 0; i11 < children.size(); i11++) {
            SpinnerMenu.SpinnerChild spinnerChild = children.get(i11);
            if (spinnerChild != null) {
                spinnerChild.setbId(i11);
                spinnerChild.setbName(spinnerChild.getMenu());
            }
        }
        int activeIndex = this.f85825m.getActiveIndex();
        if (activeIndex < 0 || activeIndex >= children.size()) {
            return;
        }
        this.f85828p = children.get(this.f85825m.getActiveIndex());
    }

    /* renamed from: S */
    public final void m93220S() {
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog = new CourseTopicListTitleBarDialog(this.f84530a, C8207R.style.StudyTheme_Light_Dialog);
        this.f85827o = courseTopicListTitleBarDialog;
        courseTopicListTitleBarDialog.m61820m(this.f85829q);
        this.f85827o.setCanceledOnTouchOutside(true);
        this.f85827o.setOnDismissListener(this.f85830r);
        this.f85827o.m61819l(this.f85825m.getChildren());
        this.f85827o.m61821n(f85822s);
        this.f85827o.m61818k(this.f85828p);
        this.f85827o.m61823p(this.f85825m.getEnableSearchbar() == 1);
        this.f85827o.m61822o(this.f85825m.getSearchbarTipMsg());
        this.f85827o.show();
    }

    public C23266u(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85829q = new b();
        this.f85830r = new c();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog;
        if (requestCode == 44032 && resultCode == -1 && (courseTopicListTitleBarDialog = this.f85827o) != null) {
            courseTopicListTitleBarDialog.m61817j(data);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                SpinnerMenu spinnerMenu = (SpinnerMenu) C41243d.m166798a().m107935r(value, SpinnerMenu.class);
                this.f85825m = spinnerMenu;
                if (this.f84537h != null) {
                    if (spinnerMenu.getShow() == 1) {
                        this.f84537h.mo93508I8(0);
                    } else {
                        this.f84537h.mo93508I8(-1);
                    }
                }
                SpinnerMenu spinnerMenu2 = this.f85825m;
                if (spinnerMenu2 != null && spinnerMenu2.getChildren() != null && !this.f85825m.getChildren().isEmpty()) {
                    m93219Q();
                    if (this.f85828p != null) {
                        m93218R(this.f85825m.getActiveMenu());
                        if (this.f85824l != null && this.f85825m.getShow() == 1) {
                            this.f85824l.setOnClickListener(new a());
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        WebToolbar webToolbar = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f85823k = webToolbar;
        if (webToolbar != null) {
            this.f85824l = webToolbar.getTitleView();
        }
    }
}
