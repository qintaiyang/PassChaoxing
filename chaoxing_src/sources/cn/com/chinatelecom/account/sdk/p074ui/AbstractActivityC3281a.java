package cn.com.chinatelecom.account.sdk.p074ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC3236c;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import cn.com.chinatelecom.account.sdk.p072a.C3267d;
import cn.com.chinatelecom.account.sdk.p073b.C3269a;
import cn.com.chinatelecom.account.sdk.p073b.C3270b;
import cn.com.chinatelecom.account.sdk.p074ui.DialogC3282b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractActivityC3281a extends Activity implements View.OnClickListener, InterfaceC3283c {

    /* renamed from: a */
    protected View f4545a;

    /* renamed from: b */
    protected View f4546b;

    /* renamed from: c */
    protected View f4547c;

    /* renamed from: d */
    protected TextView f4548d;

    /* renamed from: e */
    protected TextView f4549e;

    /* renamed from: f */
    protected TextView f4550f;

    /* renamed from: g */
    protected ImageView f4551g;

    /* renamed from: h */
    protected CheckBox f4552h;

    /* renamed from: i */
    protected TextView f4553i;

    /* renamed from: j */
    protected View f4554j;

    /* renamed from: k */
    protected View f4555k;

    /* renamed from: l */
    protected View f4556l;

    /* renamed from: m */
    protected View f4557m;

    /* renamed from: n */
    protected View f4558n;

    /* renamed from: o */
    protected AuthPageConfig f4559o;

    /* renamed from: p */
    protected AuthViewConfig f4560p;

    /* renamed from: q */
    protected C3264a f4561q;

    /* renamed from: r */
    protected Context f4562r;

    /* renamed from: a */
    private void m6124a() {
        this.f4545a = findViewById(this.f4559o.m5884b());
        this.f4548d = (TextView) findViewById(this.f4559o.m5885c());
        this.f4546b = findViewById(this.f4559o.m5887e());
        if (this.f4559o.m5888f() != 0) {
            this.f4551g = (ImageView) findViewById(this.f4559o.m5888f());
        }
        this.f4550f = (TextView) findViewById(this.f4559o.m5889g());
        this.f4553i = (TextView) findViewById(this.f4559o.m5892j());
        if (this.f4559o.m5890h() != 0) {
            this.f4547c = findViewById(this.f4559o.m5890h());
        }
        if (this.f4559o.m5886d() != 0) {
            TextView textView = (TextView) findViewById(this.f4559o.m5886d());
            this.f4549e = textView;
            textView.setText(C3264a.m6044a().m6057d());
            if (C3264a.m6044a().m6058e()) {
                this.f4549e.setCompoundDrawables(null, null, null, null);
            }
        }
        if (this.f4559o.m5891i() != 0) {
            this.f4552h = (CheckBox) findViewById(this.f4559o.m5891i());
        }
    }

    /* renamed from: b */
    public abstract String mo6110b();

    /* renamed from: c */
    public abstract void mo6111c();

    /* renamed from: a */
    private void m6125a(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) PrivacyWebviewActivity.class);
        intent.putExtra("privacyProtocolUrl", str);
        intent.putExtra("privacyProtocolTitle", str2);
        startActivity(intent);
    }

    /* renamed from: d */
    private void m6126d() {
        this.f4545a.setOnClickListener(this);
        this.f4546b.setOnClickListener(this);
        View view = this.f4547c;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AuthViewConfig authViewConfig = this.f4560p;
        if (authViewConfig == null || authViewConfig.f4332T == 0) {
            m6130n();
        }
    }

    /* renamed from: k */
    private void m6127k() {
        if (this.f4559o.m5901s() != 0) {
            this.f4554j = findViewById(this.f4559o.m5901s());
        }
        if (this.f4559o.m5902t() != 0) {
            this.f4555k = findViewById(this.f4559o.m5902t());
        }
        if (this.f4559o.m5903u() != 0) {
            this.f4556l = findViewById(this.f4559o.m5903u());
        }
        if (this.f4559o.m5904v() != 0) {
            this.f4557m = findViewById(this.f4559o.m5904v());
        }
        if (this.f4559o.m5905w() != 0) {
            this.f4558n = findViewById(this.f4559o.m5905w());
        }
    }

    /* renamed from: l */
    private void m6128l() {
        if (this.f4554j != null && this.f4559o.m5906x() != null) {
            this.f4554j.setOnClickListener(this.f4559o.m5906x());
        }
        if (this.f4555k != null && this.f4559o.m5907y() != null) {
            this.f4555k.setOnClickListener(this.f4559o.m5907y());
        }
        if (this.f4556l != null && this.f4559o.m5908z() != null) {
            this.f4556l.setOnClickListener(this.f4559o.m5908z());
        }
        if (this.f4557m != null && this.f4559o.m5872A() != null) {
            this.f4557m.setOnClickListener(this.f4559o.m5872A());
        }
        if (this.f4558n == null || this.f4559o.m5873B() == null) {
            return;
        }
        this.f4558n.setOnClickListener(this.f4559o.m5873B());
    }

    /* renamed from: m */
    private boolean m6129m() {
        return this.f4552h.isChecked();
    }

    /* renamed from: n */
    private void m6130n() {
        try {
            CharSequence text = this.f4553i.getText();
            if (text.length() >= 18) {
                String str = (String) this.f4553i.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                try {
                    spannableStringBuilder.setSpan(new C3269a(this, C3264a.m6044a().m6054b(null), "", 0, str), 5, 18, 33);
                    this.f4553i.setText(spannableStringBuilder);
                    this.f4553i.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f4553i.setHighlightColor(getResources().getColor(R.color.transparent));
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                }
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: o */
    private void m6131o() {
        C3270b c3270b = new C3270b(this, this.f4560p);
        c3270b.mo6098a();
        c3270b.mo6100b();
        c3270b.mo6101c();
        c3270b.mo6102d();
        c3270b.mo6103e();
        c3270b.mo6104f();
        c3270b.mo6105g();
        c3270b.mo6099a(this.f4559o, this);
    }

    /* renamed from: g */
    public void m6134g() {
        TextView textView = this.f4548d;
        if (textView != null) {
            textView.setText(C3264a.m6044a().m6056c());
        }
    }

    /* renamed from: h */
    public void m6135h() {
        if (this.f4559o == null) {
            return;
        }
        final DialogC3282b dialogC3282b = new DialogC3282b(this, getResources().getIdentifier("CtAuthDialog", "style", getPackageName()));
        dialogC3282b.m6145a(new DialogC3282b.a() { // from class: cn.com.chinatelecom.account.sdk.ui.a.2
            @Override // cn.com.chinatelecom.account.sdk.p074ui.DialogC3282b.a
            /* renamed from: a */
            public void mo6138a() {
                DialogC3282b dialogC3282b2 = dialogC3282b;
                if (dialogC3282b2 != null) {
                    dialogC3282b2.dismiss();
                }
                AbstractActivityC3281a.this.mo6132e();
            }
        });
    }

    /* renamed from: i */
    public void m6136i() {
        try {
            this.f4546b.setEnabled(false);
            this.f4546b.setClickable(false);
            ImageView imageView = this.f4551g;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, getResources().getIdentifier("ct_account_rotate_anim_iv", "anim", getPackageName()));
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.f4551g.startAnimation(animationLoadAnimation);
            this.f4550f.setVisibility(8);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m6137j() {
        try {
            this.f4546b.setClickable(true);
            this.f4546b.setEnabled(true);
            ImageView imageView = this.f4551g;
            if (imageView == null) {
                return;
            }
            imageView.clearAnimation();
            this.f4551g.setVisibility(8);
            this.f4550f.setVisibility(0);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c
    /* renamed from: e */
    public void mo6132e() {
        C3251f.m5821a(mo6110b()).m5812b(C3252g.m5841f(this)).m5815c();
        if (!this.f4561q.m6055b()) {
            m6136i();
            C3225a.m5671a().m5677a((CtSetting) null, new InterfaceC3236c() { // from class: cn.com.chinatelecom.account.sdk.ui.a.1
                @Override // cn.com.chinatelecom.account.api.InterfaceC3236c
                /* renamed from: a */
                public void mo5726a(String str) {
                    C3264a.m6044a().m6049a(AbstractActivityC3281a.this, str, (TextView) null);
                }
            });
        } else {
            this.f4546b.setEnabled(false);
            this.f4546b.setClickable(false);
            C3264a.m6044a().m6048a((Context) this);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c
    /* renamed from: f */
    public void mo6133f() {
        C3251f.m5821a(mo6110b()).m5812b(C3252g.m5841f(this)).m5816c(0L);
        this.f4561q.m6052a(C3255j.m5870j());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == this.f4559o.m5884b()) {
            mo6111c();
        } else if (view.getId() == this.f4559o.m5887e()) {
            if (this.f4552h != null && !m6129m()) {
                m6135h();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            mo6132e();
        } else if (view.getId() == this.f4559o.m5890h()) {
            mo6133f();
        } else if (view.getId() == this.f4559o.m5892j()) {
            m6125a(this.f4561q.m6054b(null), "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f4562r = getApplicationContext();
        this.f4559o = C3267d.m6067a().m6072b();
        this.f4560p = C3267d.m6067a().m6074c();
        C3264a c3264aM6044a = C3264a.m6044a();
        this.f4561q = c3264aM6044a;
        c3264aM6044a.m6050a((Context) this, false, mo6110b());
        AuthPageConfig authPageConfig = this.f4559o;
        if (authPageConfig != null && authPageConfig.m5883a() != 0) {
            setContentView(this.f4559o.m5883a());
            m6124a();
            m6127k();
            m6128l();
            m6126d();
            m6134g();
            if (this.f4560p != null) {
                m6131o();
                return;
            }
            return;
        }
        mo6111c();
    }
}
