package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.chaoxing.aivoiceui.C5947R;
import p508d8.InterfaceC32441a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatRefreshHeader extends LinearLayout implements InterfaceC32441a {

    /* renamed from: a */
    public ProgressBar f18480a;

    /* renamed from: b */
    public LinearLayout f18481b;

    /* renamed from: c */
    public int f18482c;

    /* renamed from: d */
    public int f18483d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRefreshHeader$a */
    public class C6095a implements ValueAnimator.AnimatorUpdateListener {
        public C6095a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AiChatRefreshHeader.this.setVisibleHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRefreshHeader$b */
    public class C6096b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f18485a;

        public C6096b(int i11) {
            this.f18485a = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f18485a == 0) {
                AiChatRefreshHeader.this.setState(0);
            }
        }
    }

    @Override // p508d8.InterfaceC32441a
    /* renamed from: c */
    public void mo21603c() {
        setState(3);
        m21606g(0);
    }

    /* renamed from: f */
    public void m21605f() {
        setState(0);
        setVisibleHeight(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisibleHeight(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f18481b.getLayoutParams();
        layoutParams.height = i11;
        this.f18481b.setLayoutParams(layoutParams);
    }

    /* renamed from: e */
    public final void m21604e(Context context) {
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C5947R.layout.cxai_view_chat_refresh, (ViewGroup) null);
        this.f18481b = linearLayout;
        addView(linearLayout, layoutParams);
        this.f18480a = (ProgressBar) findViewById(C5947R.id.pb_progress);
        measure(-1, -2);
        this.f18483d = getMeasuredHeight();
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // p508d8.InterfaceC32441a
    public int getState() {
        return this.f18482c;
    }

    @Override // p508d8.InterfaceC32441a
    public int getVisibleHeight() {
        return this.f18481b.getHeight();
    }

    @Override // p508d8.InterfaceC32441a
    public void setState(int i11) {
        if (i11 == this.f18482c) {
            return;
        }
        this.f18480a.setVisibility(0);
        this.f18482c = i11;
    }

    public AiChatRefreshHeader(Context context) {
        super(context);
        this.f18482c = 0;
        setOrientation(1);
        setTag("refresh_header");
        m21604e(context);
    }

    @Override // p508d8.InterfaceC32441a
    /* renamed from: a */
    public void mo21601a(float f11) {
        if (getVisibleHeight() > 0 || f11 > 0.0f) {
            setVisibleHeight(((int) f11) + getVisibleHeight());
            if (this.f18482c <= 1) {
                if (getVisibleHeight() > this.f18483d) {
                    setState(1);
                } else {
                    setState(0);
                }
            }
        }
    }

    @Override // p508d8.InterfaceC32441a
    /* renamed from: b */
    public boolean mo21602b() {
        boolean z11;
        int i11 = 0;
        if (getVisibleHeight() > this.f18483d && this.f18482c < 2) {
            setState(2);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f18482c == 2) {
            i11 = this.f18483d;
        }
        m21606g(i11);
        return z11;
    }

    /* renamed from: g */
    public final void m21606g(int i11) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getVisibleHeight(), i11);
        valueAnimatorOfInt.setDuration(300L).start();
        valueAnimatorOfInt.addUpdateListener(new C6095a());
        valueAnimatorOfInt.addListener(new C6096b(i11));
        valueAnimatorOfInt.start();
    }
}
