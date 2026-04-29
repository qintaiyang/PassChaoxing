package com.toofifi.mobile.component.view;

import a30.ApplicationC0064a;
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
import com.toofifi.mobile.utils.C30688d;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TouchPadView extends RelativeLayout {

    /* renamed from: a */
    public boolean f116739a;

    /* renamed from: b */
    public long f116740b;

    /* renamed from: c */
    public byte[] f116741c;

    /* renamed from: d */
    public Lock f116742d;

    /* renamed from: e */
    public int f116743e;

    /* renamed from: f */
    public long f116744f;

    /* renamed from: g */
    public boolean f116745g;

    /* renamed from: h */
    public float f116746h;

    /* renamed from: i */
    public float f116747i;

    /* renamed from: j */
    public int f116748j;

    /* renamed from: k */
    public int f116749k;

    /* renamed from: l */
    public int f116750l;

    /* renamed from: m */
    public int f116751m;

    /* renamed from: n */
    public DatagramSocket f116752n;

    /* renamed from: o */
    public InetAddress f116753o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.TouchPadView$a */
    public class ViewOnTouchListenerC30589a implements View.OnTouchListener {
        public ViewOnTouchListenerC30589a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            if (motionEvent.getActionMasked() == 0) {
                TouchPadView.this.f116739a = true;
            } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                TouchPadView.this.f116739a = false;
            }
            TouchPadView.this.m124143d((RelativeLayout) view, motionEvent);
            TouchPadView.this.m124145f(motionEvent);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.TouchPadView$b */
    public class AnimationAnimationListenerC30590b implements Animation.AnimationListener {

        /* renamed from: a */
        public final ImageView f116755a;

        /* renamed from: b */
        public ViewGroup f116756b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.view.TouchPadView$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    AnimationAnimationListenerC30590b.this.f116756b.removeView(AnimationAnimationListenerC30590b.this.f116755a);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public AnimationAnimationListenerC30590b(ViewGroup viewGroup, ImageView imageView) {
            this.f116755a = imageView;
            this.f116756b = viewGroup;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f116755a.setVisibility(8);
            this.f116755a.clearAnimation();
            TouchPadView.this.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public TouchPadView(Context context) {
        super(context);
        this.f116739a = false;
        this.f116740b = 0L;
        this.f116741c = new byte[72];
        this.f116742d = new ReentrantLock();
        this.f116743e = 0;
        this.f116744f = 0L;
        this.f116745g = false;
        this.f116748j = 720;
        this.f116749k = 720;
        this.f116750l = 1920;
        this.f116751m = 1280;
        m124144e();
    }

    public TouchPadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116739a = false;
        this.f116740b = 0L;
        this.f116741c = new byte[72];
        this.f116742d = new ReentrantLock();
        this.f116743e = 0;
        this.f116744f = 0L;
        this.f116745g = false;
        this.f116748j = 720;
        this.f116749k = 720;
        this.f116750l = 1920;
        this.f116751m = 1280;
        m124144e();
    }

    /* renamed from: d */
    public final void m124143d(RelativeLayout relativeLayout, MotionEvent motionEvent) throws Resources.NotFoundException {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ((int) motionEvent.getX()) - 15;
        layoutParams.topMargin = ((int) motionEvent.getY()) - 15;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(C30454R.drawable.touch_ball);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C30454R.anim.alpha_scale_out);
        animationLoadAnimation.setAnimationListener(new AnimationAnimationListenerC30590b(relativeLayout, imageView));
        imageView.startAnimation(animationLoadAnimation);
    }

    /* renamed from: e */
    public final void m124144e() {
        setOnTouchListener(new ViewOnTouchListenerC30589a());
    }

    public TouchPadView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116739a = false;
        this.f116740b = 0L;
        this.f116741c = new byte[72];
        this.f116742d = new ReentrantLock();
        this.f116743e = 0;
        this.f116744f = 0L;
        this.f116745g = false;
        this.f116748j = 720;
        this.f116749k = 720;
        this.f116750l = 1920;
        this.f116751m = 1280;
        m124144e();
    }

    /* renamed from: f */
    public final void m124145f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        if (action == 2) {
            this.f116745g = false;
            if (SystemClock.uptimeMillis() - this.f116740b > 40) {
                this.f116740b = SystemClock.uptimeMillis();
            } else {
                return;
            }
        } else if (action == 0) {
            this.f116744f = SystemClock.uptimeMillis();
            this.f116746h = motionEvent.getX(0);
            this.f116747i = motionEvent.getY(0);
            this.f116745g = false;
        } else if (action == 1 && SystemClock.uptimeMillis() - this.f116744f <= 400 && Math.abs(motionEvent.getX(0) - this.f116746h) < 10.0f && Math.abs(motionEvent.getY(0) - this.f116747i) < 10.0f) {
            this.f116745g = true;
        }
        this.f116742d.lock();
        int i11 = this.f116743e;
        byte[] bArr = this.f116741c;
        if (i11 == 2) {
            bArr[0] = 1;
            if (this.f116745g) {
                bArr[61] = 0;
            } else {
                bArr[61] = (byte) pointerCount;
            }
        } else {
            bArr[0] = 2;
            bArr[61] = (byte) pointerCount;
        }
        this.f116741c[62] = (byte) i11;
        byte[] bArrM124467f = C30688d.m124467f(action);
        System.arraycopy(bArrM124467f, 0, this.f116741c, 63, 4);
        System.arraycopy(bArrM124467f, 0, this.f116741c, 67, 4);
        this.f116741c[71] = (byte) this.f116743e;
        for (int i12 = 0; i12 <= pointerCount - 1 && i12 < 10; i12++) {
            byte[] bArr2 = this.f116741c;
            int i13 = i12 * 6;
            bArr2[i13 + 1] = (byte) actionMasked;
            bArr2[i13 + 2] = (byte) i12;
            int x11 = (int) motionEvent.getX(i12);
            int y11 = (int) motionEvent.getY(i12);
            int width = (this.f116750l * x11) / getWidth();
            if (this.f116743e == 2) {
                byte[] bArr3 = this.f116741c;
                bArr3[i13 + 3] = (byte) (x11 & 255);
                bArr3[i13 + 4] = (byte) ((x11 >> 8) & 255);
            } else {
                byte[] bArr4 = this.f116741c;
                bArr4[i13 + 3] = (byte) (width & 255);
                bArr4[i13 + 4] = (byte) ((width >> 8) & 255);
            }
            int height = (this.f116751m * y11) / getHeight();
            if (this.f116743e == 2) {
                byte[] bArr5 = this.f116741c;
                bArr5[i13 + 5] = (byte) (y11 & 255);
                bArr5[i13 + 6] = (byte) ((y11 >> 8) & 255);
            } else {
                byte[] bArr6 = this.f116741c;
                bArr6[i13 + 5] = (byte) (height & 255);
                bArr6[i13 + 6] = (byte) ((height >> 8) & 255);
            }
        }
        ApplicationC0064a.m247b().f216a.m123757L(C40428h.f147602n, this.f116741c);
        this.f116742d.unlock();
    }
}
