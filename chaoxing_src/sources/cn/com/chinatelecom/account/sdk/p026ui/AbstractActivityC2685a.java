package cn.com.chinatelecom.account.sdk.p026ui;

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
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC2640c;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p024a.C2668a;
import cn.com.chinatelecom.account.sdk.p024a.C2671d;
import cn.com.chinatelecom.account.sdk.p025b.C2673a;
import cn.com.chinatelecom.account.sdk.p025b.C2674b;
import cn.com.chinatelecom.account.sdk.p026ui.DialogC2686b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.sdk.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractActivityC2685a extends Activity implements View.OnClickListener, InterfaceC2687c {

    /* renamed from: a */
    protected View f2602a;

    /* renamed from: b */
    protected View f2603b;

    /* renamed from: c */
    protected View f2604c;

    /* renamed from: d */
    protected TextView f2605d;

    /* renamed from: e */
    protected TextView f2606e;

    /* renamed from: f */
    protected TextView f2607f;

    /* renamed from: g */
    protected ImageView f2608g;

    /* renamed from: h */
    protected CheckBox f2609h;

    /* renamed from: i */
    protected TextView f2610i;

    /* renamed from: j */
    protected View f2611j;

    /* renamed from: k */
    protected View f2612k;

    /* renamed from: l */
    protected View f2613l;

    /* renamed from: m */
    protected View f2614m;

    /* renamed from: n */
    protected View f2615n;

    /* renamed from: o */
    protected AuthPageConfig f2616o;

    /* renamed from: p */
    protected AuthViewConfig f2617p;

    /* renamed from: q */
    protected C2668a f2618q;

    /* renamed from: r */
    protected Context f2619r;

    /* renamed from: a */
    private void m2528a() {
        this.f2602a = findViewById(this.f2616o.m2288b());
        this.f2605d = (TextView) findViewById(this.f2616o.m2289c());
        this.f2603b = findViewById(this.f2616o.m2291e());
        if (this.f2616o.m2292f() != 0) {
            this.f2608g = (ImageView) findViewById(this.f2616o.m2292f());
        }
        this.f2607f = (TextView) findViewById(this.f2616o.m2293g());
        this.f2610i = (TextView) findViewById(this.f2616o.m2296j());
        if (this.f2616o.m2294h() != 0) {
            this.f2604c = findViewById(this.f2616o.m2294h());
        }
        if (this.f2616o.m2290d() != 0) {
            TextView textView = (TextView) findViewById(this.f2616o.m2290d());
            this.f2606e = textView;
            textView.setText(C2668a.m2448a().m2461d());
            if (C2668a.m2448a().m2462e()) {
                this.f2606e.setCompoundDrawables(null, null, null, null);
            }
        }
        if (this.f2616o.m2295i() != 0) {
            this.f2609h = (CheckBox) findViewById(this.f2616o.m2295i());
        }
    }

    /* renamed from: b */
    public abstract String mo2514b();

    /* renamed from: c */
    public abstract void mo2515c();

    /* renamed from: a */
    private void m2529a(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) PrivacyWebviewActivity.class);
        intent.putExtra("privacyProtocolUrl", str);
        intent.putExtra("privacyProtocolTitle", str2);
        startActivity(intent);
    }

    /* renamed from: d */
    private void m2530d() {
        this.f2602a.setOnClickListener(this);
        this.f2603b.setOnClickListener(this);
        View view = this.f2604c;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AuthViewConfig authViewConfig = this.f2617p;
        if (authViewConfig == null || authViewConfig.f2389T == 0) {
            m2534n();
        }
    }

    /* renamed from: k */
    private void m2531k() {
        if (this.f2616o.m2305s() != 0) {
            this.f2611j = findViewById(this.f2616o.m2305s());
        }
        if (this.f2616o.m2306t() != 0) {
            this.f2612k = findViewById(this.f2616o.m2306t());
        }
        if (this.f2616o.m2307u() != 0) {
            this.f2613l = findViewById(this.f2616o.m2307u());
        }
        if (this.f2616o.m2308v() != 0) {
            this.f2614m = findViewById(this.f2616o.m2308v());
        }
        if (this.f2616o.m2309w() != 0) {
            this.f2615n = findViewById(this.f2616o.m2309w());
        }
    }

    /* renamed from: l */
    private void m2532l() {
        if (this.f2611j != null && this.f2616o.m2310x() != null) {
            this.f2611j.setOnClickListener(this.f2616o.m2310x());
        }
        if (this.f2612k != null && this.f2616o.m2311y() != null) {
            this.f2612k.setOnClickListener(this.f2616o.m2311y());
        }
        if (this.f2613l != null && this.f2616o.m2312z() != null) {
            this.f2613l.setOnClickListener(this.f2616o.m2312z());
        }
        if (this.f2614m != null && this.f2616o.m2276A() != null) {
            this.f2614m.setOnClickListener(this.f2616o.m2276A());
        }
        if (this.f2615n == null || this.f2616o.m2277B() == null) {
            return;
        }
        this.f2615n.setOnClickListener(this.f2616o.m2277B());
    }

    /* renamed from: m */
    private boolean m2533m() {
        return this.f2609h.isChecked();
    }

    /* renamed from: n */
    private void m2534n() {
        try {
            CharSequence text = this.f2610i.getText();
            if (text.length() >= 18) {
                String str = (String) this.f2610i.getTag();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                try {
                    spannableStringBuilder.setSpan(new C2673a(this, C2668a.m2448a().m2458b(null), "", 0, str), 5, 18, 33);
                    this.f2610i.setText(spannableStringBuilder);
                    this.f2610i.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f2610i.setHighlightColor(getResources().getColor(R.color.transparent));
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: o */
    private void m2535o() {
        C2674b c2674b = new C2674b(this, this.f2617p);
        c2674b.mo2502a();
        c2674b.mo2504b();
        c2674b.mo2505c();
        c2674b.mo2506d();
        c2674b.mo2507e();
        c2674b.mo2508f();
        c2674b.mo2509g();
        c2674b.mo2503a(this.f2616o, this);
    }

    /* renamed from: g */
    public void m2538g() {
        TextView textView = this.f2605d;
        if (textView != null) {
            textView.setText(C2668a.m2448a().m2460c());
        }
    }

    /* renamed from: h */
    public void m2539h() {
        if (this.f2616o == null) {
            return;
        }
        final DialogC2686b dialogC2686b = new DialogC2686b(this, getResources().getIdentifier("CtAuthDialog", "style", getPackageName()));
        dialogC2686b.m2549a(new DialogC2686b.a() { // from class: cn.com.chinatelecom.account.sdk.ui.a.2
            @Override // cn.com.chinatelecom.account.sdk.p026ui.DialogC2686b.a
            /* renamed from: a */
            public void mo2542a() {
                DialogC2686b dialogC2686b2 = dialogC2686b;
                if (dialogC2686b2 != null) {
                    dialogC2686b2.dismiss();
                }
                AbstractActivityC2685a.this.mo2536e();
            }
        });
    }

    /* renamed from: i */
    public void m2540i() {
        try {
            this.f2603b.setEnabled(false);
            this.f2603b.setClickable(false);
            ImageView imageView = this.f2608g;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, getResources().getIdentifier("ct_account_rotate_anim_iv", "anim", getPackageName()));
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.f2608g.startAnimation(animationLoadAnimation);
            this.f2607f.setVisibility(8);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m2541j() {
        try {
            this.f2603b.setClickable(true);
            this.f2603b.setEnabled(true);
            ImageView imageView = this.f2608g;
            if (imageView == null) {
                return;
            }
            imageView.clearAnimation();
            this.f2608g.setVisibility(8);
            this.f2607f.setVisibility(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c
    /* renamed from: e */
    public void mo2536e() {
        C2655f.m2225a(mo2514b()).m2216b(C2656g.m2245f(this)).m2219c();
        if (!this.f2618q.m2459b()) {
            m2540i();
            C2629a.m2075a().m2081a((CtSetting) null, new InterfaceC2640c() { // from class: cn.com.chinatelecom.account.sdk.ui.a.1
                @Override // cn.com.chinatelecom.account.api.InterfaceC2640c
                /* renamed from: a */
                public void mo2130a(String str) {
                    C2668a.m2448a().m2453a(AbstractActivityC2685a.this, str, (TextView) null);
                }
            });
        } else {
            this.f2603b.setEnabled(false);
            this.f2603b.setClickable(false);
            C2668a.m2448a().m2452a((Context) this);
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c
    /* renamed from: f */
    public void mo2537f() {
        C2655f.m2225a(mo2514b()).m2216b(C2656g.m2245f(this)).m2220c(0L);
        this.f2618q.m2456a(C2659j.m2274j());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == this.f2616o.m2288b()) {
            mo2515c();
        } else if (view.getId() == this.f2616o.m2291e()) {
            if (this.f2609h != null && !m2533m()) {
                m2539h();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            mo2536e();
        } else if (view.getId() == this.f2616o.m2294h()) {
            mo2537f();
        } else if (view.getId() == this.f2616o.m2296j()) {
            m2529a(this.f2618q.m2458b(null), "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2619r = getApplicationContext();
        this.f2616o = C2671d.m2471a().m2476b();
        this.f2617p = C2671d.m2471a().m2478c();
        C2668a c2668aM2448a = C2668a.m2448a();
        this.f2618q = c2668aM2448a;
        c2668aM2448a.m2454a((Context) this, false, mo2514b());
        AuthPageConfig authPageConfig = this.f2616o;
        if (authPageConfig != null && authPageConfig.m2287a() != 0) {
            setContentView(this.f2616o.m2287a());
            m2528a();
            m2531k();
            m2532l();
            m2530d();
            m2538g();
            if (this.f2617p != null) {
                m2535o();
                return;
            }
            return;
        }
        mo2515c();
    }
}
