package com.toofifi.mobile.component.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.net.UdpService;
import t20.C40138i;
import u20.C40430j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MousePadView extends RelativeLayout {

    /* renamed from: a */
    public boolean f116689a;

    /* renamed from: b */
    public long f116690b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.MousePadView$a */
    public class ViewOnTouchListenerC30580a implements View.OnTouchListener {
        public ViewOnTouchListenerC30580a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws InterruptedException, Resources.NotFoundException {
            if (motionEvent.getActionMasked() == 0) {
                MousePadView.this.f116689a = true;
            } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                MousePadView.this.f116689a = false;
            }
            MousePadView.this.m124107e((RelativeLayout) view, motionEvent);
            if (motionEvent.getActionMasked() == 2) {
                if (SystemClock.uptimeMillis() - MousePadView.this.f116690b <= 50) {
                    return true;
                }
                MousePadView.this.f116690b = SystemClock.uptimeMillis();
            }
            try {
                C40138i c40138iM164340c = C40430j.m164340c();
                c40138iM164340c.f146312a = motionEvent.getX(0);
                c40138iM164340c.f146313b = motionEvent.getY(0);
                c40138iM164340c.f146314c = motionEvent.getActionMasked();
                motionEvent.getEventTime();
                UdpService.f116163v1.put(c40138iM164340c);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.MousePadView$b */
    public class AnimationAnimationListenerC30581b implements Animation.AnimationListener {

        /* renamed from: a */
        public final ImageView f116692a;

        /* renamed from: b */
        public ViewGroup f116693b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.view.MousePadView$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    AnimationAnimationListenerC30581b.this.f116693b.removeView(AnimationAnimationListenerC30581b.this.f116692a);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public AnimationAnimationListenerC30581b(ViewGroup viewGroup, ImageView imageView) {
            this.f116692a = imageView;
            this.f116693b = viewGroup;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f116692a.setVisibility(8);
            this.f116692a.clearAnimation();
            MousePadView.this.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public MousePadView(Context context) {
        super(context);
        this.f116689a = false;
        this.f116690b = 0L;
        m124108f();
    }

    public MousePadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116689a = false;
        this.f116690b = 0L;
        m124108f();
    }

    /* renamed from: e */
    public final void m124107e(RelativeLayout relativeLayout, MotionEvent motionEvent) throws Resources.NotFoundException {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ((int) motionEvent.getX()) - 15;
        layoutParams.topMargin = ((int) motionEvent.getY()) - 15;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(C30454R.drawable.touch_ball);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C30454R.anim.alpha_scale_out);
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC30581b(relativeLayout, imageView));
        imageView.startAnimation(animationLoadAnimation);
    }

    /* renamed from: f */
    public final void m124108f() {
        setOnTouchListener(new ViewOnTouchListenerC30580a());
    }

    /* renamed from: g */
    public void m124109g() {
        if (UdpService.f116163v1.size() > 0) {
            C40430j.m164344g(UdpService.f116163v1.poll());
        }
    }

    public MousePadView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116689a = false;
        this.f116690b = 0L;
        m124108f();
    }
}
