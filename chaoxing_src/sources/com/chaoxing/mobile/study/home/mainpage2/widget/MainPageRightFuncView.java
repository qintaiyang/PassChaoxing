package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRightFuncView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f83349a;

    /* renamed from: b */
    public ImageView f83350b;

    /* renamed from: c */
    public TextView f83351c;

    /* renamed from: d */
    public View f83352d;

    /* renamed from: e */
    public ImageView f83353e;

    /* renamed from: f */
    public TextView f83354f;

    /* renamed from: g */
    public Animation f83355g;

    /* renamed from: h */
    public InterfaceC22576b f83356h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageRightFuncView$a */
    public class AnimationAnimationListenerC22575a implements Animation.AnimationListener {
        public AnimationAnimationListenerC22575a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (MainPageRightFuncView.this.f83356h != null) {
                MainPageRightFuncView.this.f83356h.mo89166a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainPageRightFuncView$b */
    public interface InterfaceC22576b {
        /* renamed from: a */
        void mo89166a();

        /* renamed from: b */
        void mo89167b();
    }

    public MainPageRightFuncView(Context context) {
        this(context, null);
    }

    public MainPageRightFuncView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m90285b() {
        if (this.f83355g == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
            this.f83355g = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.f83355g.setDuration(300L);
            this.f83355g.setRepeatCount(0);
            this.f83355g.setFillAfter(true);
            this.f83355g.setAnimationListener(new AnimationAnimationListenerC22575a());
        }
        if (!this.f83355g.hasEnded()) {
            this.f83355g.cancel();
        }
        this.f83353e.startAnimation(this.f83355g);
    }

    /* renamed from: d */
    public void m90287d(int mode) {
        this.f83349a.setVisibility(0);
        this.f83352d.setVisibility(8);
        this.f83350b.setImageResource(mode == 0 ? C8207R.drawable.ic_record_icon_mode : C8207R.drawable.ic_record_list_mode);
        this.f83351c.setText(mode == 0 ? "图标" : "列表");
        setVisibility(0);
    }

    /* renamed from: e */
    public void m90288e() {
        this.f83349a.setVisibility(8);
        this.f83352d.setVisibility(0);
        setVisibility(0);
    }

    public void setOnFuncCallback(InterfaceC22576b callback) {
        this.f83356h = callback;
    }

    public MainPageRightFuncView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m90286c();
    }

    /* renamed from: c */
    public final void m90286c() {
        View.inflate(getContext(), C8207R.layout.view_main_page_right_func, this);
        this.f83349a = findViewById(C8207R.id.view_record_mode);
        this.f83350b = (ImageView) findViewById(C8207R.id.iv_record_mode);
        this.f83351c = (TextView) findViewById(C8207R.id.tv_record_mode);
        this.f83349a.setVisibility(8);
        this.f83352d = findViewById(C8207R.id.view_refresh);
        this.f83353e = (ImageView) findViewById(C8207R.id.iv_refresh);
        this.f83354f = (TextView) findViewById(C8207R.id.tv_refresh);
        this.f83352d.setVisibility(8);
        this.f83354f.setText(C8207R.string.string_home_record_refresh);
        this.f83349a.setOnClickListener(this);
        this.f83352d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83349a) {
            InterfaceC22576b interfaceC22576b = this.f83356h;
            if (interfaceC22576b != null) {
                interfaceC22576b.mo89167b();
            }
        } else if (v11 == this.f83352d) {
            m90285b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
