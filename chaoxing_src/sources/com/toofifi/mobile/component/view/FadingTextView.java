package com.toofifi.mobile.component.view;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.toofifi.mobile.component.net.UdpService;
import t20.C40138i;
import u20.C40430j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FadingTextView extends AppCompatEditText {

    /* renamed from: a */
    public String f116678a;

    /* renamed from: b */
    public long f116679b;

    /* renamed from: c */
    public boolean f116680c;

    /* renamed from: d */
    public float f116681d;

    /* renamed from: e */
    public float f116682e;

    /* renamed from: f */
    public boolean f116683f;

    /* renamed from: g */
    public long f116684g;

    /* renamed from: h */
    public final AlphaAnimation f116685h;

    /* renamed from: i */
    public InterfaceC30579c f116686i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.FadingTextView$a */
    public class ViewOnTouchListenerC30577a implements View.OnTouchListener {
        public ViewOnTouchListenerC30577a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws InterruptedException {
            if (motionEvent.getActionMasked() == 0) {
                FadingTextView.this.f116683f = true;
            } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                FadingTextView.this.f116683f = false;
            }
            if (motionEvent.getActionMasked() == 2) {
                if (SystemClock.uptimeMillis() - FadingTextView.this.f116684g <= 50) {
                    return true;
                }
                FadingTextView.this.f116684g = SystemClock.uptimeMillis();
            }
            if (motionEvent.getActionMasked() == 0) {
                FadingTextView.this.f116679b = SystemClock.uptimeMillis();
                FadingTextView.this.f116681d = motionEvent.getX(0);
                FadingTextView.this.f116682e = motionEvent.getY(0);
                FadingTextView.this.f116680c = false;
            } else if (motionEvent.getActionMasked() == 1 && SystemClock.uptimeMillis() - FadingTextView.this.f116679b <= 400 && Math.abs(motionEvent.getX(0) - FadingTextView.this.f116681d) < 10.0f && Math.abs(motionEvent.getY(0) - FadingTextView.this.f116682e) < 10.0f) {
                FadingTextView.this.f116680c = true;
                ((InputMethodManager) FadingTextView.this.getContext().getSystemService("input_method")).showSoftInput(FadingTextView.this, 0);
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
    /* renamed from: com.toofifi.mobile.component.view.FadingTextView$b */
    public class AnimationAnimationListenerC30578b implements Animation.AnimationListener {

        /* renamed from: a */
        public final FadingTextView f116688a;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.f116688a.f116686i != null) {
                this.f116688a.f116686i.m124101a(this.f116688a.getText());
            }
            this.f116688a.setText("");
        }

        public AnimationAnimationListenerC30578b(FadingTextView fadingTextView, FadingTextView fadingTextView2) {
            this.f116688a = fadingTextView2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.FadingTextView$c */
    public interface InterfaceC30579c {
        /* renamed from: a */
        boolean m124101a(CharSequence charSequence);

        /* renamed from: b */
        boolean m124102b(int i11, KeyEvent keyEvent);
    }

    public FadingTextView(Context context) {
        super(context);
        this.f116678a = "FadingTextView";
        this.f116679b = 0L;
        this.f116680c = false;
        this.f116683f = false;
        this.f116684g = 0L;
        this.f116685h = new AlphaAnimation(1.0f, 0.0f);
        m124099m();
    }

    public FadingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116678a = "FadingTextView";
        this.f116679b = 0L;
        this.f116680c = false;
        this.f116683f = false;
        this.f116684g = 0L;
        this.f116685h = new AlphaAnimation(1.0f, 0.0f);
        m124099m();
    }

    /* renamed from: m */
    private void m124099m() {
        this.f116685h.setDuration(800L);
        this.f116685h.setFillAfter(false);
        this.f116685h.setAnimationListener(new AnimationAnimationListenerC30578b(this, this));
        setOnTouchListener(new ViewOnTouchListenerC30577a());
    }

    /* renamed from: n */
    public final void m124100n() {
        this.f116685h.reset();
        startAnimation(this.f116685h);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i11, KeyEvent keyEvent) {
        InterfaceC30579c interfaceC30579c = this.f116686i;
        if (interfaceC30579c != null) {
            interfaceC30579c.m124102b(i11, keyEvent);
        }
        return super.onKeyPreIme(i11, keyEvent);
    }

    public void setInterceptor(InterfaceC30579c interfaceC30579c) {
        this.f116686i = interfaceC30579c;
    }

    public FadingTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116678a = "FadingTextView";
        this.f116679b = 0L;
        this.f116680c = false;
        this.f116683f = false;
        this.f116684g = 0L;
        this.f116685h = new AlphaAnimation(1.0f, 0.0f);
        m124099m();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        if (!TextUtils.isEmpty(charSequence)) {
            m124100n();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }
}
