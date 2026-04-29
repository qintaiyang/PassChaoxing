package com.chaoxing.mobile.live;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import master.flame.danmaku.p765ui.widget.DanmakuView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveReplayOperationLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f59040a;

    /* renamed from: b */
    public ImageButton f59041b;

    /* renamed from: c */
    public RoundedImageView f59042c;

    /* renamed from: d */
    public TextView f59043d;

    /* renamed from: e */
    public ImageButton f59044e;

    /* renamed from: f */
    public ImageButton f59045f;

    /* renamed from: g */
    public ImageButton f59046g;

    /* renamed from: h */
    public LinearLayout f59047h;

    /* renamed from: i */
    public TextView f59048i;

    /* renamed from: j */
    public TextView f59049j;

    /* renamed from: k */
    public TextView f59050k;

    /* renamed from: l */
    public SeekBar f59051l;

    /* renamed from: m */
    public TextView f59052m;

    /* renamed from: n */
    public TextView f59053n;

    /* renamed from: o */
    public TextView f59054o;

    /* renamed from: p */
    public LiveVideoControlView f59055p;

    /* renamed from: q */
    public TextView f59056q;

    /* renamed from: r */
    public TextView f59057r;

    /* renamed from: s */
    public TextView f59058s;

    /* renamed from: t */
    public TextView f59059t;

    /* renamed from: u */
    public TextView f59060u;

    /* renamed from: v */
    public C16679p1 f59061v;

    /* renamed from: w */
    public InterfaceC16686q3 f59062w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplayOperationLayout$a */
    public class C16546a extends C16691r3 {
        public C16546a() {
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: A */
        public void mo63929A(float percent) {
            super.mo63929A(percent);
            LiveReplayOperationLayout.this.m64283x(percent);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: B */
        public void mo63930B(float percent) {
            super.mo63930B(percent);
            LiveReplayOperationLayout.this.m64268i(percent);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: E */
        public void mo63933E() {
            super.mo63933E();
            LiveReplayOperationLayout.this.m64272m();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: H */
        public void mo64188H() {
            super.mo64188H();
            LiveReplayOperationLayout.this.m64281v();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        public void onProgress(float percent) {
            super.onProgress(percent);
            LiveReplayOperationLayout.this.m64276q(percent);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: y */
        public void mo63939y() {
            super.mo63939y();
            LiveReplayOperationLayout.this.m64271l();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: z */
        public void mo63940z() {
            super.mo63940z();
            LiveReplayOperationLayout.this.m64282w();
        }
    }

    public LiveReplayOperationLayout(Context context) {
        super(context);
        m64234A();
    }

    /* renamed from: B */
    public final void m64235B() {
        this.f59041b.setOnClickListener(this);
        this.f59044e.setOnClickListener(this);
        this.f59045f.setOnClickListener(this);
        this.f59046g.setOnClickListener(this);
        this.f59054o.setOnClickListener(this);
        this.f59049j.setOnClickListener(this);
        this.f59048i.setOnClickListener(this);
        this.f59053n.setOnClickListener(this);
        this.f59060u.setOnClickListener(this);
        this.f59058s.setOnClickListener(this);
        this.f59056q.setOnClickListener(this);
        this.f59057r.setOnClickListener(this);
        this.f59055p.setOnLiveOperationListener(new C16546a());
    }

    /* renamed from: E */
    public LiveReplayOperationLayout m64238E(int visibility) {
        this.f59041b.setVisibility(visibility);
        return this;
    }

    /* renamed from: F */
    public LiveReplayOperationLayout m64239F(int visibility) {
        this.f59047h.setVisibility(visibility);
        return this;
    }

    /* renamed from: G */
    public LiveReplayOperationLayout m64240G(String time) {
        this.f59050k.setText(time);
        return this;
    }

    /* renamed from: H */
    public LiveReplayOperationLayout m64241H(int visibility) {
        this.f59050k.setVisibility(visibility);
        return this;
    }

    /* renamed from: I */
    public LiveReplayOperationLayout m64242I(int visibility) {
        this.f59060u.setVisibility(visibility);
        return this;
    }

    /* renamed from: J */
    public LiveReplayOperationLayout m64243J(int visibility) {
        this.f59045f.setVisibility(visibility);
        return this;
    }

    /* renamed from: K */
    public LiveReplayOperationLayout m64244K(int duration) {
        this.f59051l.setMax(duration);
        return this;
    }

    /* renamed from: L */
    public LiveReplayOperationLayout m64245L(int visibility) {
        this.f59046g.setVisibility(visibility);
        return this;
    }

    /* renamed from: N */
    public LiveReplayOperationLayout m64247N(int visibility) {
        this.f59049j.setVisibility(visibility);
        return this;
    }

    /* renamed from: O */
    public LiveReplayOperationLayout m64248O(int resid) {
        this.f59053n.setBackgroundResource(resid);
        return this;
    }

    /* renamed from: P */
    public LiveReplayOperationLayout m64249P(CharSequence count) {
        this.f59059t.setText(count);
        return this;
    }

    /* renamed from: Q */
    public LiveReplayOperationLayout m64250Q(int visibility) {
        this.f59059t.setVisibility(visibility);
        return this;
    }

    /* renamed from: R */
    public LiveReplayOperationLayout m64251R(boolean isEnable) {
        this.f59053n.setEnabled(isEnable);
        return this;
    }

    /* renamed from: S */
    public LiveReplayOperationLayout m64252S(int visibility) {
        this.f59053n.setVisibility(visibility);
        return this;
    }

    /* renamed from: T */
    public LiveReplayOperationLayout m64253T(int progress) {
        this.f59051l.setProgress(progress);
        return this;
    }

    /* renamed from: U */
    public LiveReplayOperationLayout m64254U(int resid) {
        this.f59048i.setBackgroundResource(resid);
        return this;
    }

    /* renamed from: V */
    public LiveReplayOperationLayout m64255V(CharSequence count) {
        this.f59058s.setText(count);
        return this;
    }

    /* renamed from: W */
    public LiveReplayOperationLayout m64256W(int visibility) {
        this.f59058s.setVisibility(visibility);
        return this;
    }

    /* renamed from: X */
    public LiveReplayOperationLayout m64257X(boolean isEnable) {
        this.f59048i.setEnabled(isEnable);
        return this;
    }

    /* renamed from: Y */
    public LiveReplayOperationLayout m64258Y(int visibility) {
        this.f59048i.setVisibility(visibility);
        return this;
    }

    /* renamed from: Z */
    public LiveReplayOperationLayout m64259Z(int visibility) {
        this.f59056q.setVisibility(visibility);
        return this;
    }

    /* renamed from: a0 */
    public LiveReplayOperationLayout m64260a0(int visibility) {
        this.f59051l.setVisibility(visibility);
        return this;
    }

    /* renamed from: b0 */
    public LiveReplayOperationLayout m64261b0(int visibility) {
        this.f59040a.setVisibility(visibility);
        return this;
    }

    /* renamed from: c0 */
    public LiveReplayOperationLayout m64262c0(String time) {
        this.f59052m.setText(time);
        return this;
    }

    /* renamed from: d0 */
    public LiveReplayOperationLayout m64263d0(int visibility) {
        this.f59052m.setVisibility(visibility);
        return this;
    }

    /* renamed from: e0 */
    public LiveReplayOperationLayout m64264e0(int visibility) {
        this.f59057r.setVisibility(visibility);
        return this;
    }

    /* renamed from: f0 */
    public LiveReplayOperationLayout m64265f0(int visibility) {
        this.f59054o.setVisibility(visibility);
        return this;
    }

    /* renamed from: g0 */
    public LiveReplayOperationLayout m64266g0(Animation animation) {
        this.f59053n.startAnimation(animation);
        return this;
    }

    public C16679p1 getDanmakuProxy() {
        return this.f59061v;
    }

    public CharSequence getRewardCount() {
        return this.f59058s.getText();
    }

    /* renamed from: h */
    public final void m64267h() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.onBack();
        }
    }

    /* renamed from: i */
    public final void m64268i(float percent) {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63930B(percent);
        }
    }

    /* renamed from: j */
    public final void m64269j() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo64191x();
        }
    }

    /* renamed from: k */
    public final void m64270k() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63934F();
        }
    }

    /* renamed from: l */
    public final void m64271l() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63939y();
        }
    }

    /* renamed from: m */
    public final void m64272m() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63933E();
        }
    }

    /* renamed from: n */
    public final void m64273n() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63935G();
        }
    }

    /* renamed from: o */
    public final void m64274o() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.onPlay();
        }
    }

    /* renamed from: p */
    public final void m64275p() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo64190b();
        }
    }

    /* renamed from: q */
    public final void m64276q(float percent) {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.onProgress(percent);
        }
    }

    /* renamed from: r */
    public final void m64277r() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo64189a();
        }
    }

    /* renamed from: s */
    public final void m64278s() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63936I();
        }
    }

    public void setOnLiveOperationListener(InterfaceC16686q3 onLiveOperationListener) {
        this.f59062w = onLiveOperationListener;
    }

    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener listener) {
        this.f59051l.setOnSeekBarChangeListener(listener);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnSeekBarTouchListener(View.OnTouchListener onSeekBarTouchListener) {
        this.f59051l.setOnTouchListener(onSeekBarTouchListener);
    }

    /* renamed from: t */
    public final void m64279t() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63932D();
        }
    }

    /* renamed from: u */
    public final void m64280u() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63931C();
        }
    }

    /* renamed from: v */
    public final void m64281v() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo64188H();
        }
    }

    /* renamed from: w */
    public final void m64282w() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63940z();
        }
    }

    /* renamed from: x */
    public final void m64283x(float percent) {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63929A(percent);
        }
    }

    /* renamed from: y */
    public final void m64284y() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63937c();
        }
    }

    /* renamed from: z */
    public final void m64285z() {
        InterfaceC16686q3 interfaceC16686q3 = this.f59062w;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63938w();
        }
    }

    public LiveReplayOperationLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m64234A();
    }

    /* renamed from: A */
    public final void m64234A() {
        m64236C();
        m64235B();
    }

    /* renamed from: C */
    public final void m64236C() {
        View.inflate(getContext(), C8207R.layout.view_replay_operation, this);
        this.f59040a = (RelativeLayout) findViewById(C8207R.id.top_bar);
        this.f59041b = (ImageButton) findViewById(C8207R.id.ibtn_left);
        this.f59042c = (RoundedImageView) findViewById(C8207R.id.iv_anchor);
        this.f59043d = (TextView) findViewById(C8207R.id.tv_anchor);
        this.f59044e = (ImageButton) findViewById(C8207R.id.btnRotateSurface);
        this.f59045f = (ImageButton) findViewById(C8207R.id.ibtn_forward);
        this.f59046g = (ImageButton) findViewById(C8207R.id.ibtn_right);
        this.f59047h = (LinearLayout) findViewById(C8207R.id.bottom_bar);
        this.f59048i = (TextView) findViewById(C8207R.id.btn_live_reward);
        this.f59049j = (TextView) findViewById(C8207R.id.ibtn_play);
        this.f59050k = (TextView) findViewById(C8207R.id.tv_current_timer);
        this.f59051l = (SeekBar) findViewById(C8207R.id.sb_progress);
        this.f59052m = (TextView) findViewById(C8207R.id.tv_timer);
        this.f59053n = (TextView) findViewById(C8207R.id.btn_praise);
        this.f59054o = (TextView) findViewById(C8207R.id.ibtn_zoom);
        this.f59055p = (LiveVideoControlView) findViewById(C8207R.id.control_view);
        this.f59061v = C16679p1.m64731k((DanmakuView) findViewById(C8207R.id.danmaku_view));
        this.f59056q = (TextView) findViewById(C8207R.id.screen_shot);
        this.f59057r = (TextView) findViewById(C8207R.id.write_note);
        this.f59058s = (TextView) findViewById(C8207R.id.tv_reward_count);
        this.f59059t = (TextView) findViewById(C8207R.id.tv_praise_count);
        this.f59060u = (TextView) findViewById(C8207R.id.tv_edit);
    }

    /* renamed from: D */
    public LiveReplayOperationLayout m64237D(String avatar, View.OnClickListener l12, CharSequence name, View.OnClickListener l22) {
        C26119y.m106942q(getContext(), avatar, this.f59042c, C25727R.drawable.icon_user_head_portrait);
        this.f59042c.setOnClickListener(l12);
        this.f59043d.setText(name);
        this.f59043d.setOnClickListener(l22);
        return this;
    }

    /* renamed from: M */
    public LiveReplayOperationLayout m64246M(int resid) {
        Drawable drawable = getResources().getDrawable(resid);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f59049j.setCompoundDrawables(drawable, null, null, null);
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.ibtn_left) {
            m64267h();
        } else if (id2 == C8207R.id.btnRotateSurface) {
            m64279t();
        } else if (id2 == C8207R.id.ibtn_forward) {
            m64270k();
        } else if (id2 == C8207R.id.ibtn_right) {
            m64273n();
        } else if (id2 == C8207R.id.btn_live_reward) {
            m64277r();
        } else if (id2 == C8207R.id.ibtn_play) {
            m64274o();
        } else if (id2 == C8207R.id.btn_praise) {
            m64275p();
        } else if (id2 == C8207R.id.ibtn_zoom) {
            m64285z();
        } else if (id2 == C8207R.id.tv_edit) {
            m64269j();
        } else if (id2 == C8207R.id.tv_reward_count) {
            m64278s();
        } else if (id2 == C8207R.id.screen_shot) {
            m64280u();
        } else if (id2 == C8207R.id.write_note) {
            m64284y();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public LiveReplayOperationLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64234A();
    }
}
