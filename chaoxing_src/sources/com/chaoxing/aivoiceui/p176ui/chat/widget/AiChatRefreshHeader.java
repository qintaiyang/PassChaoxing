package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.chaoxing.aivoiceui.C5421R;
import p186d8.InterfaceC5724a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatRefreshHeader extends LinearLayout implements InterfaceC5724a {

    /* renamed from: a */
    public ProgressBar f16753a;

    /* renamed from: b */
    public LinearLayout f16754b;

    /* renamed from: c */
    public int f16755c;

    /* renamed from: d */
    public int f16756d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRefreshHeader$a */
    public class C5569a implements ValueAnimator.AnimatorUpdateListener {
        public C5569a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AiChatRefreshHeader.this.setVisibleHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRefreshHeader$b */
    public class C5570b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f16758a;

        public C5570b(int i9) {
            this.f16758a = i9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f16758a == 0) {
                AiChatRefreshHeader.this.setState(0);
            }
        }
    }

    @Override // p186d8.InterfaceC5724a
    /* renamed from: c */
    public void mo18354c() {
        setState(3);
        m18357g(0);
    }

    /* renamed from: f */
    public void m18356f() {
        setState(0);
        setVisibleHeight(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisibleHeight(int i9) {
        if (i9 < 0) {
            i9 = 0;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f16754b.getLayoutParams();
        layoutParams.height = i9;
        this.f16754b.setLayoutParams(layoutParams);
    }

    /* renamed from: e */
    public final void m18355e(Context context) {
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C5421R.layout.cxai_view_chat_refresh, (ViewGroup) null);
        this.f16754b = linearLayout;
        addView(linearLayout, layoutParams);
        this.f16753a = (ProgressBar) findViewById(C5421R.id.pb_progress);
        measure(-1, -2);
        this.f16756d = getMeasuredHeight();
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // p186d8.InterfaceC5724a
    public int getState() {
        return this.f16755c;
    }

    @Override // p186d8.InterfaceC5724a
    public int getVisibleHeight() {
        return this.f16754b.getHeight();
    }

    @Override // p186d8.InterfaceC5724a
    public void setState(int i9) {
        if (i9 == this.f16755c) {
            return;
        }
        this.f16753a.setVisibility(0);
        this.f16755c = i9;
    }

    public AiChatRefreshHeader(Context context) {
        super(context);
        this.f16755c = 0;
        setOrientation(1);
        setTag("refresh_header");
        m18355e(context);
    }

    @Override // p186d8.InterfaceC5724a
    /* renamed from: a */
    public void mo18352a(float f10) {
        if (getVisibleHeight() > 0 || f10 > 0.0f) {
            setVisibleHeight(((int) f10) + getVisibleHeight());
            if (this.f16755c <= 1) {
                if (getVisibleHeight() > this.f16756d) {
                    setState(1);
                } else {
                    setState(0);
                }
            }
        }
    }

    @Override // p186d8.InterfaceC5724a
    /* renamed from: b */
    public boolean mo18353b() {
        boolean z9;
        int i9 = 0;
        if (getVisibleHeight() > this.f16756d && this.f16755c < 2) {
            setState(2);
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f16755c == 2) {
            i9 = this.f16756d;
        }
        m18357g(i9);
        return z9;
    }

    /* renamed from: g */
    public final void m18357g(int i9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getVisibleHeight(), i9);
        valueAnimatorOfInt.setDuration(300L).start();
        valueAnimatorOfInt.addUpdateListener(new C5569a());
        valueAnimatorOfInt.addListener(new C5570b(i9));
        valueAnimatorOfInt.start();
    }
}
