package com.chaoxing.mobile.rklive;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkReplayOperationLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: A */
    public boolean f80059A;

    /* renamed from: B */
    public boolean f80060B;

    /* renamed from: C */
    public Runnable f80061C;

    /* renamed from: D */
    public InterfaceC21683d f80062D;

    /* renamed from: a */
    public RelativeLayout f80063a;

    /* renamed from: b */
    public TextView f80064b;

    /* renamed from: c */
    public TextView f80065c;

    /* renamed from: d */
    public TextView f80066d;

    /* renamed from: e */
    public TextView f80067e;

    /* renamed from: f */
    public TextView f80068f;

    /* renamed from: g */
    public RelativeLayout f80069g;

    /* renamed from: h */
    public TextView f80070h;

    /* renamed from: i */
    public LinearLayout f80071i;

    /* renamed from: j */
    public TextView f80072j;

    /* renamed from: k */
    public TextView f80073k;

    /* renamed from: l */
    public SeekBar f80074l;

    /* renamed from: m */
    public TextView f80075m;

    /* renamed from: n */
    public TextView f80076n;

    /* renamed from: o */
    public TextView f80077o;

    /* renamed from: p */
    public LinearLayout f80078p;

    /* renamed from: q */
    public TextView f80079q;

    /* renamed from: r */
    public TextView f80080r;

    /* renamed from: s */
    public TextView f80081s;

    /* renamed from: t */
    public View f80082t;

    /* renamed from: u */
    public TextView f80083u;

    /* renamed from: v */
    public boolean f80084v;

    /* renamed from: w */
    public float f80085w;

    /* renamed from: x */
    public float f80086x;

    /* renamed from: y */
    public boolean f80087y;

    /* renamed from: z */
    public boolean f80088z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkReplayOperationLayout$a */
    public class ViewOnTouchListenerC21680a implements View.OnTouchListener {
        public ViewOnTouchListenerC21680a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        RkReplayOperationLayout.this.f80086x = event.getX();
                        float f11 = RkReplayOperationLayout.this.f80086x - RkReplayOperationLayout.this.f80085w;
                        if (Math.abs(f11) >= 3.0f && RkReplayOperationLayout.this.f80083u.getVisibility() != 0) {
                            RkReplayOperationLayout.this.f80083u.setVisibility(0);
                        }
                        RkReplayOperationLayout rkReplayOperationLayout = RkReplayOperationLayout.this;
                        rkReplayOperationLayout.f80085w = rkReplayOperationLayout.f80086x;
                        if (Math.abs(f11) >= 3.0f && RkReplayOperationLayout.this.f80062D != null) {
                            RkReplayOperationLayout.this.f80062D.mo85532k0(f11);
                        }
                    }
                } else {
                    RkReplayOperationLayout.this.f80084v = !r4.f80084v;
                    RkReplayOperationLayout rkReplayOperationLayout2 = RkReplayOperationLayout.this;
                    rkReplayOperationLayout2.m85923I(rkReplayOperationLayout2.f80084v);
                    if (RkReplayOperationLayout.this.f80083u.getVisibility() != 8) {
                        RkReplayOperationLayout.this.f80083u.setVisibility(8);
                    }
                }
            } else {
                RkReplayOperationLayout.this.f80085w = event.getX();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkReplayOperationLayout$b */
    public class C21681b implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        public int f80090a = 0;

        public C21681b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            this.f80090a = progress;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (RkReplayOperationLayout.this.f80062D != null) {
                RkReplayOperationLayout.this.f80062D.mo85529f2(this.f80090a);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkReplayOperationLayout$c */
    public class RunnableC21682c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21682c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkReplayOperationLayout.this.f80084v = false;
            RkReplayOperationLayout rkReplayOperationLayout = RkReplayOperationLayout.this;
            rkReplayOperationLayout.m85923I(rkReplayOperationLayout.f80084v);
            if (RkReplayOperationLayout.this.f80062D != null) {
                RkReplayOperationLayout.this.f80062D.mo85533m0(RkReplayOperationLayout.this.f80084v);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkReplayOperationLayout$d */
    public interface InterfaceC21683d {
        /* renamed from: O */
        void mo85519O(boolean isPlaying);

        /* renamed from: S3 */
        void mo85521S3(float speed);

        /* renamed from: V */
        boolean mo85524V();

        /* renamed from: X */
        void mo85525X();

        /* renamed from: b0 */
        void mo85526b0(boolean isVideoVisible);

        /* renamed from: c0 */
        void mo85527c0(boolean isDanmakuOn);

        /* renamed from: f2 */
        void mo85529f2(long progress);

        /* renamed from: j0 */
        void mo85531j0();

        /* renamed from: k0 */
        void mo85532k0(float deltaX);

        /* renamed from: m0 */
        void mo85533m0(boolean isVisible);

        void onBack();

        /* renamed from: p3 */
        boolean mo85536p3();

        /* renamed from: w */
        void mo85539w();
    }

    public RkReplayOperationLayout(Context context) {
        super(context);
        this.f80084v = true;
        this.f80087y = true;
        this.f80088z = true;
        this.f80059A = true;
        this.f80060B = false;
        this.f80061C = new RunnableC21682c();
        m85936u();
    }

    /* renamed from: y */
    public RkReplayOperationLayout m85940y(long currentTime) {
        long jRound = Math.round(currentTime / 1000.0d) * 1000;
        this.f80075m.setText(C21754t1.m86085c(jRound));
        this.f80074l.setProgress((int) jRound);
        return this;
    }

    /* renamed from: z */
    public RkReplayOperationLayout m85941z(long endTime) {
        long jRound = Math.round(endTime / 1000.0d) * 1000;
        this.f80076n.setText(C21754t1.m86085c(jRound));
        this.f80074l.setMax((int) jRound);
        return this;
    }

    /* renamed from: A */
    public RkReplayOperationLayout m85915A(String time) {
        this.f80083u.setText(time);
        return this;
    }

    /* renamed from: B */
    public RkReplayOperationLayout m85916B(boolean isVisible) {
        this.f80066d.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: C */
    public RkReplayOperationLayout m85917C(boolean isVisible) {
        this.f80073k.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: D */
    public RkReplayOperationLayout m85918D(boolean isVisible) {
        this.f80067e.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: E */
    public RkReplayOperationLayout m85919E(boolean isVisible) {
        this.f80068f.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: F */
    public RkReplayOperationLayout m85920F(int visibility) {
        this.f80077o.setVisibility(visibility);
        return this;
    }

    /* renamed from: G */
    public RkReplayOperationLayout m85921G(boolean isVisible) {
        this.f80072j.setVisibility(isVisible ? 0 : 8);
        return this;
    }

    /* renamed from: H */
    public RkReplayOperationLayout m85922H(boolean isPlaying) {
        this.f80088z = isPlaying;
        if (isPlaying) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_play);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80070h.setCompoundDrawables(drawable, null, null, null);
            return this;
        }
        Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_pause);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        this.f80070h.setCompoundDrawables(drawable2, null, null, null);
        return this;
    }

    /* renamed from: I */
    public final void m85923I(boolean isToolBarVisible) {
        this.f80063a.setVisibility(isToolBarVisible ? 0 : 8);
        this.f80069g.setVisibility(isToolBarVisible ? 0 : 8);
        this.f80078p.setVisibility(8);
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85533m0(isToolBarVisible);
        }
        if (!isToolBarVisible) {
            removeCallbacks(this.f80061C);
        } else {
            removeCallbacks(this.f80061C);
            postDelayed(this.f80061C, 5000L);
        }
    }

    /* renamed from: J */
    public RkReplayOperationLayout m85924J(boolean isVideoVisible) {
        this.f80087y = isVideoVisible;
        m85925j();
        return this;
    }

    public RelativeLayout getBottomBar() {
        return this.f80069g;
    }

    public SeekBar getVideoProgress() {
        return this.f80074l;
    }

    /* renamed from: j */
    public final void m85925j() throws Resources.NotFoundException {
        if (this.f80087y) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_show_video);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80067e.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_hide_video);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80067e.setCompoundDrawables(drawable2, null, null, null);
        }
    }

    /* renamed from: k */
    public final boolean m85926k() {
        InterfaceC21683d interfaceC21683d = this.f80062D;
        return interfaceC21683d == null || interfaceC21683d.mo85536p3();
    }

    /* renamed from: l */
    public final void m85927l() {
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.onBack();
        }
    }

    /* renamed from: m */
    public final void m85928m() {
        this.f80060B = !this.f80060B;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C6514d.m23592a(getContext(), 44.0f), (int) C6514d.m23592a(getContext(), 90.0f));
        layoutParams.addRule(2, C8207R.id.bottom_bar);
        layoutParams.leftMargin = (int) (this.f80071i.getLeft() - C6514d.m23592a(getContext(), 10.0f));
        layoutParams.bottomMargin = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f80078p.setLayoutParams(layoutParams);
        int iM23592a = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f80078p.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
        this.f80078p.setGravity(1);
        this.f80078p.setVisibility(this.f80060B ? 0 : 8);
    }

    /* renamed from: n */
    public final void m85929n() {
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85531j0();
        }
    }

    /* renamed from: o */
    public final void m85930o() throws Resources.NotFoundException {
        boolean z11 = this.f80059A;
        this.f80059A = !z11;
        if (z11) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_switch_danmaku_off);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80073k.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_switch_danmaku_on);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80073k.setCompoundDrawables(drawable2, null, null, null);
        }
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85527c0(this.f80059A);
        }
    }

    /* renamed from: p */
    public final void m85931p() throws Resources.NotFoundException {
        boolean z11 = this.f80088z;
        this.f80088z = !z11;
        if (z11) {
            Drawable drawable = getResources().getDrawable(C8207R.drawable.rk_pause);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f80070h.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = getResources().getDrawable(C8207R.drawable.rk_play);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f80070h.setCompoundDrawables(drawable2, null, null, null);
        }
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85519O(this.f80088z);
        }
    }

    /* renamed from: q */
    public final void m85932q() {
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85525X();
        }
    }

    /* renamed from: r */
    public final void m85933r() throws Resources.NotFoundException {
        this.f80087y = !this.f80087y;
        m85925j();
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85526b0(this.f80087y);
        }
    }

    /* renamed from: s */
    public final void m85934s(float speed) {
        this.f80078p.setVisibility(8);
        this.f80077o.setText("x" + speed);
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85521S3(speed);
        }
    }

    public void setOnRkReplayOperationListener(InterfaceC21683d onRkReplayOperationListener) {
        this.f80062D = onRkReplayOperationListener;
        if (onRkReplayOperationListener != null) {
            this.f80077o.setVisibility(onRkReplayOperationListener.mo85524V() ? 0 : 8);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnVideoProgressTouchListener(View.OnTouchListener onTouchListener) {
        this.f80074l.setOnTouchListener(onTouchListener);
    }

    /* renamed from: t */
    public final void m85935t() {
        InterfaceC21683d interfaceC21683d = this.f80062D;
        if (interfaceC21683d != null) {
            interfaceC21683d.mo85539w();
        }
    }

    /* renamed from: v */
    public final void m85937v() {
        this.f80082t.setOnTouchListener(new ViewOnTouchListenerC21680a());
        this.f80074l.setOnSeekBarChangeListener(new C21681b());
        this.f80064b.setOnClickListener(this);
        this.f80066d.setOnClickListener(this);
        this.f80067e.setOnClickListener(this);
        this.f80068f.setOnClickListener(this);
        this.f80070h.setOnClickListener(this);
        this.f80072j.setOnClickListener(this);
        this.f80073k.setOnClickListener(this);
        this.f80077o.setOnClickListener(this);
        this.f80079q.setOnClickListener(this);
        this.f80080r.setOnClickListener(this);
        this.f80081s.setOnClickListener(this);
    }

    /* renamed from: x */
    public RkReplayOperationLayout m85939x(CharSequence name) {
        this.f80065c.setText(name);
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.back) {
            m85927l();
        } else if (id2 == C8207R.id.switch_video_doc) {
            m85932q();
        } else if (id2 == C8207R.id.switch_video_visible) {
            m85933r();
        } else if (id2 == C8207R.id.share) {
            m85929n();
        } else if (id2 == C8207R.id.play) {
            m85931p();
        } else if (id2 == C8207R.id.zoom) {
            m85935t();
        } else if (id2 == C8207R.id.switch_danmaku) {
            m85930o();
        } else if (id2 == C8207R.id.video_speed) {
            m85928m();
        } else if (id2 == C8207R.id.video_speed_1) {
            m85934s(1.0f);
        } else if (id2 == C8207R.id.video_speed_2) {
            m85934s(1.3f);
        } else if (id2 == C8207R.id.video_speed_3) {
            m85934s(1.5f);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u */
    public final void m85936u() {
        m85938w();
        m85937v();
        m85923I(this.f80084v);
    }

    /* renamed from: w */
    public final void m85938w() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_rk_operation_replay, this);
        setBackgroundColor(getResources().getColor(C8207R.color.transparent));
        this.f80063a = (RelativeLayout) findViewById(C8207R.id.top_bar);
        this.f80064b = (TextView) findViewById(C8207R.id.back);
        this.f80065c = (TextView) findViewById(C8207R.id.course_name);
        this.f80066d = (TextView) findViewById(C8207R.id.share);
        this.f80067e = (TextView) findViewById(C8207R.id.switch_video_visible);
        this.f80068f = (TextView) findViewById(C8207R.id.switch_video_doc);
        this.f80069g = (RelativeLayout) findViewById(C8207R.id.bottom_bar);
        this.f80070h = (TextView) findViewById(C8207R.id.play);
        this.f80071i = (LinearLayout) findViewById(C8207R.id.llo_right);
        this.f80072j = (TextView) findViewById(C8207R.id.zoom);
        this.f80073k = (TextView) findViewById(C8207R.id.switch_danmaku);
        this.f80074l = (SeekBar) findViewById(C8207R.id.video_progress);
        this.f80075m = (TextView) findViewById(C8207R.id.current_time);
        this.f80076n = (TextView) findViewById(C8207R.id.end_time);
        this.f80077o = (TextView) findViewById(C8207R.id.video_speed);
        this.f80078p = (LinearLayout) findViewById(C8207R.id.select_speed_layout);
        this.f80079q = (TextView) findViewById(C8207R.id.video_speed_1);
        this.f80080r = (TextView) findViewById(C8207R.id.video_speed_2);
        this.f80081s = (TextView) findViewById(C8207R.id.video_speed_3);
        this.f80078p.setVisibility(8);
        this.f80082t = findViewById(C8207R.id.focus_view);
        TextView textView = (TextView) findViewById(C8207R.id.scroll_time);
        this.f80083u = textView;
        textView.setVisibility(8);
    }

    public RkReplayOperationLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f80084v = true;
        this.f80087y = true;
        this.f80088z = true;
        this.f80059A = true;
        this.f80060B = false;
        this.f80061C = new RunnableC21682c();
        m85936u();
    }

    public RkReplayOperationLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f80084v = true;
        this.f80087y = true;
        this.f80088z = true;
        this.f80059A = true;
        this.f80060B = false;
        this.f80061C = new RunnableC21682c();
        m85936u();
    }
}
