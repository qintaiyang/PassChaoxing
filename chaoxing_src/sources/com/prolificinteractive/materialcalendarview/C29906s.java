package com.prolificinteractive.materialcalendarview;

import android.animation.Animator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p1139yz.InterfaceC41794g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.prolificinteractive.materialcalendarview.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29906s {

    /* renamed from: j */
    public static final int f113350j = 400;

    /* renamed from: k */
    public static final int f113351k = 20;

    /* renamed from: a */
    public final TextView f113352a;

    /* renamed from: c */
    public final int f113354c;

    /* renamed from: d */
    public final int f113355d;

    /* renamed from: e */
    public final int f113356e;

    /* renamed from: b */
    @NonNull
    public InterfaceC41794g f113353b = InterfaceC41794g.f151586b;

    /* renamed from: f */
    public final Interpolator f113357f = new DecelerateInterpolator(2.0f);

    /* renamed from: g */
    public int f113358g = 0;

    /* renamed from: h */
    public long f113359h = 0;

    /* renamed from: i */
    public CalendarDay f113360i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.s$a */
    public class a extends C29889a {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f113361a;

        /* renamed from: b */
        public final /* synthetic */ int f113362b;

        public a(CharSequence charSequence, int i11) {
            this.f113361a = charSequence;
            this.f113362b = i11;
        }

        @Override // com.prolificinteractive.materialcalendarview.C29889a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C29906s c29906s = C29906s.this;
            c29906s.m121002h(c29906s.f113352a, 0);
            C29906s.this.f113352a.setAlpha(1.0f);
        }

        @Override // com.prolificinteractive.materialcalendarview.C29889a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C29906s.this.f113352a.setText(this.f113361a);
            C29906s c29906s = C29906s.this;
            c29906s.m121002h(c29906s.f113352a, this.f113362b);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = C29906s.this.f113352a.animate();
            if (C29906s.this.f113358g == 1) {
                viewPropertyAnimatorAnimate.translationX(0.0f);
            } else {
                viewPropertyAnimatorAnimate.translationY(0.0f);
            }
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(C29906s.this.f113355d).setInterpolator(C29906s.this.f113357f).setListener(new C29889a()).start();
        }
    }

    /* renamed from: g */
    public final void m121001g(long j11, CalendarDay calendarDay, boolean z11) {
        this.f113352a.animate().cancel();
        m121002h(this.f113352a, 0);
        this.f113352a.setAlpha(1.0f);
        this.f113359h = j11;
        CharSequence charSequenceMo169065a = this.f113353b.mo169065a(calendarDay);
        if (z11) {
            int i11 = this.f113356e * (this.f113360i.isBefore(calendarDay) ? 1 : -1);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f113352a.animate();
            if (this.f113358g == 1) {
                viewPropertyAnimatorAnimate.translationX(i11 * (-1));
            } else {
                viewPropertyAnimatorAnimate.translationY(i11 * (-1));
            }
            viewPropertyAnimatorAnimate.alpha(0.0f).setDuration(this.f113355d).setInterpolator(this.f113357f).setListener(new a(charSequenceMo169065a, i11)).start();
        } else {
            this.f113352a.setText(charSequenceMo169065a);
        }
        this.f113360i = calendarDay;
    }

    /* renamed from: h */
    public final void m121002h(TextView textView, int i11) {
        if (this.f113358g == 1) {
            textView.setTranslationX(i11);
        } else {
            textView.setTranslationY(i11);
        }
    }

    /* renamed from: i */
    public int m121003i() {
        return this.f113358g;
    }

    /* renamed from: j */
    public void m121004j(int i11) {
        this.f113358g = i11;
    }

    /* renamed from: k */
    public void m121005k(CalendarDay calendarDay) {
        this.f113360i = calendarDay;
    }

    /* renamed from: l */
    public void m121006l(@Nullable InterfaceC41794g interfaceC41794g) {
        if (interfaceC41794g == null) {
            interfaceC41794g = InterfaceC41794g.f151586b;
        }
        this.f113353b = interfaceC41794g;
    }

    public C29906s(TextView textView) {
        this.f113352a = textView;
        Resources resources = textView.getResources();
        this.f113354c = 400;
        this.f113355d = resources.getInteger(android.R.integer.config_shortAnimTime) / 2;
        this.f113356e = (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics());
    }

    /* renamed from: f */
    public void m121000f(CalendarDay calendarDay) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (calendarDay != null) {
            if (TextUtils.isEmpty(this.f113352a.getText()) || jCurrentTimeMillis - this.f113359h < this.f113354c) {
                m121001g(jCurrentTimeMillis, calendarDay, false);
            }
            if (!calendarDay.equals(this.f113360i)) {
                if (calendarDay.getMonth() != this.f113360i.getMonth() || calendarDay.getYear() != this.f113360i.getYear()) {
                    m121001g(jCurrentTimeMillis, calendarDay, true);
                }
            }
        }
    }
}
