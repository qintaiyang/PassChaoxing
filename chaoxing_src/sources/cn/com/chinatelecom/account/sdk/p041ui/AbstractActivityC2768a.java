package cn.com.chinatelecom.account.sdk.p041ui;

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
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC2723c;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import cn.com.chinatelecom.account.sdk.p039a.C2754d;
import cn.com.chinatelecom.account.sdk.p040b.C2756a;
import cn.com.chinatelecom.account.sdk.p040b.C2757b;
import cn.com.chinatelecom.account.sdk.p041ui.DialogC2769b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractActivityC2768a extends Activity implements View.OnClickListener, InterfaceC2770c {

    /* renamed from: a */
    protected View f2844a;

    /* renamed from: b */
    protected View f2845b;

    /* renamed from: c */
    protected View f2846c;

    /* renamed from: d */
    protected TextView f2847d;

    /* renamed from: e */
    protected TextView f2848e;

    /* renamed from: f */
    protected TextView f2849f;

    /* renamed from: g */
    protected ImageView f2850g;

    /* renamed from: h */
    protected CheckBox f2851h;

    /* renamed from: i */
    protected TextView f2852i;

    /* renamed from: j */
    protected View f2853j;

    /* renamed from: k */
    protected View f2854k;

    /* renamed from: l */
    protected View f2855l;

    /* renamed from: m */
    protected View f2856m;

    /* renamed from: n */
    protected View f2857n;

    /* renamed from: o */
    protected AuthPageConfig f2858o;

    /* renamed from: p */
    protected AuthViewConfig f2859p;

    /* renamed from: q */
    protected C2751a f2860q;

    /* renamed from: r */
    protected Context f2861r;

    /* renamed from: a */
    private void m2833a() {
        this.f2844a = findViewById(this.f2858o.m2593b());
        this.f2847d = (TextView) findViewById(this.f2858o.m2594c());
        this.f2845b = findViewById(this.f2858o.m2596e());
        if (this.f2858o.m2597f() != 0) {
            this.f2850g = (ImageView) findViewById(this.f2858o.m2597f());
        }
        this.f2849f = (TextView) findViewById(this.f2858o.m2598g());
        this.f2852i = (TextView) findViewById(this.f2858o.m2601j());
        if (this.f2858o.m2599h() != 0) {
            this.f2846c = findViewById(this.f2858o.m2599h());
        }
        if (this.f2858o.m2595d() != 0) {
            TextView textView = (TextView) findViewById(this.f2858o.m2595d());
            this.f2848e = textView;
            textView.setText(C2751a.m2753a().m2766d());
            if (C2751a.m2753a().m2767e()) {
                this.f2848e.setCompoundDrawables(null, null, null, null);
            }
        }
        if (this.f2858o.m2600i() != 0) {
            this.f2851h = (CheckBox) findViewById(this.f2858o.m2600i());
        }
    }

    /* renamed from: b */
    public abstract String mo2819b();

    /* renamed from: c */
    public abstract void mo2820c();

    /* renamed from: a */
    private void m2834a(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) PrivacyWebviewActivity.class);
        intent.putExtra("privacyProtocolUrl", str);
        intent.putExtra("privacyProtocolTitle", str2);
        startActivity(intent);
    }

    /* renamed from: d */
    private void m2835d() {
        this.f2844a.setOnClickListener(this);
        this.f2845b.setOnClickListener(this);
        View view = this.f2846c;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AuthViewConfig authViewConfig = this.f2859p;
        if (authViewConfig == null || authViewConfig.f2631T == 0) {
            m2839n();
        }
    }

    /* renamed from: k */
    private void m2836k() {
        if (this.f2858o.m2610s() != 0) {
            this.f2853j = findViewById(this.f2858o.m2610s());
        }
        if (this.f2858o.m2611t() != 0) {
            this.f2854k = findViewById(this.f2858o.m2611t());
        }
        if (this.f2858o.m2612u() != 0) {
            this.f2855l = findViewById(this.f2858o.m2612u());
        }
        if (this.f2858o.m2613v() != 0) {
            this.f2856m = findViewById(this.f2858o.m2613v());
        }
        if (this.f2858o.m2614w() != 0) {
            this.f2857n = findViewById(this.f2858o.m2614w());
        }
    }

    /* renamed from: l */
    private void m2837l() {
        if (this.f2853j != null && this.f2858o.m2615x() != null) {
            this.f2853j.setOnClickListener(this.f2858o.m2615x());
        }
        if (this.f2854k != null && this.f2858o.m2616y() != null) {
            this.f2854k.setOnClickListener(this.f2858o.m2616y());
        }
        if (this.f2855l != null && this.f2858o.m2617z() != null) {
            this.f2855l.setOnClickListener(this.f2858o.m2617z());
        }
        if (this.f2856m != null && this.f2858o.m2581A() != null) {
            this.f2856m.setOnClickListener(this.f2858o.m2581A());
        }
        if (this.f2857n == null || this.f2858o.m2582B() == null) {
            return;
        }
        this.f2857n.setOnClickListener(this.f2858o.m2582B());
    }

    /* renamed from: m */
    private boolean m2838m() {
        return this.f2851h.isChecked();
    }

    /* renamed from: n */
    private void m2839n() {
        try {
            CharSequence text = this.f2852i.getText();
            if (text.length() >= 18) {
                String str = (String) this.f2852i.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                try {
                    spannableStringBuilder.setSpan(new C2756a(this, C2751a.m2753a().m2763b(null), "", 0, str), 5, 18, 33);
                    this.f2852i.setText(spannableStringBuilder);
                    this.f2852i.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f2852i.setHighlightColor(getResources().getColor(R.color.transparent));
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* renamed from: o */
    private void m2840o() {
        C2757b c2757b = new C2757b(this, this.f2859p);
        c2757b.mo2807a();
        c2757b.mo2809b();
        c2757b.mo2810c();
        c2757b.mo2811d();
        c2757b.mo2812e();
        c2757b.mo2813f();
        c2757b.mo2814g();
        c2757b.mo2808a(this.f2858o, this);
    }

    /* renamed from: g */
    public void m2843g() {
        TextView textView = this.f2847d;
        if (textView != null) {
            textView.setText(C2751a.m2753a().m2765c());
        }
    }

    /* renamed from: h */
    public void m2844h() {
        if (this.f2858o == null) {
            return;
        }
        final DialogC2769b dialogC2769b = new DialogC2769b(this, getResources().getIdentifier("CtAuthDialog", "style", getPackageName()));
        dialogC2769b.m2854a(new DialogC2769b.a() { // from class: cn.com.chinatelecom.account.sdk.ui.a.2
            @Override // cn.com.chinatelecom.account.sdk.p041ui.DialogC2769b.a
            /* renamed from: a */
            public void mo2847a() {
                DialogC2769b dialogC2769b2 = dialogC2769b;
                if (dialogC2769b2 != null) {
                    dialogC2769b2.dismiss();
                }
                AbstractActivityC2768a.this.mo2841e();
            }
        });
    }

    /* renamed from: i */
    public void m2845i() {
        try {
            this.f2845b.setEnabled(false);
            this.f2845b.setClickable(false);
            ImageView imageView = this.f2850g;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, getResources().getIdentifier("ct_account_rotate_anim_iv", "anim", getPackageName()));
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.f2850g.startAnimation(animationLoadAnimation);
            this.f2849f.setVisibility(8);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m2846j() {
        try {
            this.f2845b.setClickable(true);
            this.f2845b.setEnabled(true);
            ImageView imageView = this.f2850g;
            if (imageView == null) {
                return;
            }
            imageView.clearAnimation();
            this.f2850g.setVisibility(8);
            this.f2849f.setVisibility(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c
    /* renamed from: e */
    public void mo2841e() {
        C2738f.m2530a(mo2819b()).m2521b(C2739g.m2550f(this)).m2524c();
        if (!this.f2860q.m2764b()) {
            m2845i();
            C2712a.m2380a().m2386a((CtSetting) null, new InterfaceC2723c() { // from class: cn.com.chinatelecom.account.sdk.ui.a.1
                @Override // cn.com.chinatelecom.account.api.InterfaceC2723c
                /* renamed from: a */
                public void mo2435a(String str) {
                    C2751a.m2753a().m2758a(AbstractActivityC2768a.this, str, (TextView) null);
                }
            });
        } else {
            this.f2845b.setEnabled(false);
            this.f2845b.setClickable(false);
            C2751a.m2753a().m2757a((Context) this);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c
    /* renamed from: f */
    public void mo2842f() {
        C2738f.m2530a(mo2819b()).m2521b(C2739g.m2550f(this)).m2525c(0L);
        this.f2860q.m2761a(C2742j.m2579j());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == this.f2858o.m2593b()) {
            mo2820c();
        } else if (view.getId() == this.f2858o.m2596e()) {
            if (this.f2851h != null && !m2838m()) {
                m2844h();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            mo2841e();
        } else if (view.getId() == this.f2858o.m2599h()) {
            mo2842f();
        } else if (view.getId() == this.f2858o.m2601j()) {
            m2834a(this.f2860q.m2763b(null), "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2861r = getApplicationContext();
        this.f2858o = C2754d.m2776a().m2781b();
        this.f2859p = C2754d.m2776a().m2783c();
        C2751a c2751aM2753a = C2751a.m2753a();
        this.f2860q = c2751aM2753a;
        c2751aM2753a.m2759a((Context) this, false, mo2819b());
        AuthPageConfig authPageConfig = this.f2858o;
        if (authPageConfig != null && authPageConfig.m2592a() != 0) {
            setContentView(this.f2858o.m2592a());
            m2833a();
            m2836k();
            m2837l();
            m2835d();
            m2843g();
            if (this.f2859p != null) {
                m2840o();
                return;
            }
            return;
        }
        mo2820c();
    }
}
