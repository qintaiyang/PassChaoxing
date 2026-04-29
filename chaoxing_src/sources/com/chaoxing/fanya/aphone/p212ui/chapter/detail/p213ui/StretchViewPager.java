package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StretchViewPager extends ViewPager implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: p */
    public static final String f22075p = "StretchViewPager";

    /* renamed from: q */
    public static final int f22076q = 0;

    /* renamed from: r */
    public static final int f22077r = 1;

    /* renamed from: s */
    public static final int f22078s = 16;

    /* renamed from: t */
    public static final int f22079t = 17;

    /* renamed from: u */
    public static boolean f22080u;

    /* renamed from: a */
    public int f22081a;

    /* renamed from: b */
    public int f22082b;

    /* renamed from: c */
    public int f22083c;

    /* renamed from: d */
    public int f22084d;

    /* renamed from: e */
    public int f22085e;

    /* renamed from: f */
    public int f22086f;

    /* renamed from: g */
    public boolean f22087g;

    /* renamed from: h */
    public InterfaceC6993a f22088h;

    /* renamed from: i */
    public final ValueAnimator f22089i;

    /* renamed from: j */
    public int f22090j;

    /* renamed from: k */
    public int f22091k;

    /* renamed from: l */
    public int f22092l;

    /* renamed from: m */
    public boolean f22093m;

    /* renamed from: n */
    public View f22094n;

    /* renamed from: o */
    public View f22095o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.StretchViewPager$a */
    public interface InterfaceC6993a {
        /* renamed from: d */
        void mo25918d(int direction, int distance);

        /* renamed from: e */
        void mo25919e(int direction, int distance);

        void onRelease(int direction);
    }

    public StretchViewPager(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        try {
            int action = ev2.getAction() & 255;
            if (action == 0) {
                this.f22091k = getScrollX();
                int width = getWidth();
                this.f22086f = ((int) Math.round((this.f22091k * 1.0d) / width)) * width;
                this.f22084d = (int) ev2.getX();
                this.f22087g = false;
                this.f22090j = ev2.getPointerId(0);
            } else if (action == 2) {
                int iFindPointerIndex = ev2.findPointerIndex(this.f22090j);
                if (getAdapter() != null && -1 != iFindPointerIndex) {
                    int x11 = (int) ev2.getX(iFindPointerIndex);
                    int i11 = x11 - this.f22084d;
                    this.f22085e = i11;
                    this.f22084d = x11;
                    if (!this.f22087g) {
                        this.f22087g = m25938t(i11);
                    }
                }
            }
            return super.dispatchTouchEvent(ev2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[Catch: Exception -> 0x000e, TryCatch #0 {Exception -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:10:0x0010, B:36:0x005b, B:19:0x0023, B:21:0x0027, B:23:0x0039, B:28:0x0049, B:30:0x004d, B:32:0x0053, B:34:0x0057), top: B:40:0x0001 }] */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
        try {
            if (getCurrentItem() == 0 && getChildCount() == 0) {
                return false;
            }
            int action = ev2.getAction() & 255;
            if (action == 1) {
                if (this.f22087g) {
                    m25941x();
                    return true;
                }
            } else {
                if (action == 2) {
                    int iFindPointerIndex = ev2.findPointerIndex(this.f22090j);
                    if (getAdapter() != null && -1 != iFindPointerIndex) {
                        if (this.f22087g) {
                            m25940w(this.f22085e);
                        }
                    }
                    return true;
                }
                if (action != 3) {
                    if (action == 5 && this.f22087g) {
                        int actionIndex = ev2.getActionIndex();
                        this.f22084d = (int) ev2.getX(actionIndex);
                        this.f22090j = ev2.getPointerId(actionIndex);
                        return true;
                    }
                }
            }
            return super.onTouchEvent(ev2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public StretchViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f22081a = 0;
        this.f22082b = 17;
        this.f22083c = 0;
        this.f22084d = 0;
        this.f22085e = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        this.f22089i = valueAnimatorOfInt;
        this.f22091k = 0;
        this.f22092l = 0;
        this.f22093m = false;
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(this);
    }

    private int getScrollDistance() {
        return this.f22086f - getScrollX();
    }

    public int getRefreshModel() {
        return this.f22081a;
    }

    public int getStretchModel() {
        return this.f22082b;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        if (this.f22093m) {
            float animatedFraction = animation.getAnimatedFraction();
            int scrollDistance = getScrollDistance();
            int i11 = this.f22092l;
            int i12 = ((int) ((animatedFraction > 1.0f ? 1.0d : animatedFraction) * (scrollDistance + i11))) - i11;
            this.f22092l = i11 + i12;
            scrollBy(i12, 0);
            if (1.0f <= animatedFraction || scrollDistance == 0) {
                InterfaceC6993a interfaceC6993a = this.f22088h;
                if (interfaceC6993a != null) {
                    interfaceC6993a.onRelease(this.f22083c);
                }
                removeView(this.f22094n);
                removeView(this.f22095o);
                this.f22092l = 0;
                this.f22093m = false;
            }
        }
    }

    /* renamed from: q */
    public void m25935q(String msg) {
        if (f22080u) {
            C6335d.m22919d().mo22907e(f22075p, msg);
        }
    }

    /* renamed from: r */
    public final void m25936r(View view) {
        ViewPager.LayoutParams layoutParams = new ViewPager.LayoutParams();
        layoutParams.isDecor = true;
        addView(view, layoutParams);
    }

    /* renamed from: s */
    public final void m25937s() {
        View view;
        View view2;
        if (this.f22083c == 1 && (view2 = this.f22094n) != null && view2.getParent() == null) {
            m25936r(this.f22094n);
        } else if (this.f22083c == 16 && (view = this.f22095o) != null && view.getParent() == null) {
            m25936r(this.f22095o);
        }
    }

    public void setAnimDuration(int duration) {
        this.f22089i.setDuration(duration);
    }

    public void setAnimInterpolator(Interpolator interpolator) {
        this.f22089i.setInterpolator(interpolator);
    }

    public void setOnStretchListener(InterfaceC6993a l11) {
        this.f22088h = l11;
    }

    public void setStretchModel(int model) {
        this.f22082b = model;
    }

    /* renamed from: t */
    public final boolean m25938t(int distanceX) {
        int i11 = this.f22081a;
        boolean z11 = (i11 & 1) > 0;
        boolean z12 = (i11 & 16) > 0;
        int i12 = this.f22082b;
        boolean z13 = (i12 & 1) > 0;
        boolean z14 = (i12 & 16) > 0;
        if ((z13 || z11) && getCurrentItem() == 0 && distanceX > 0) {
            this.f22083c = 1;
        } else {
            if ((!z14 && !z12) || getAdapter().getCount() != getCurrentItem() + 1 || distanceX >= 0) {
                this.f22083c = 0;
            }
            this.f22083c = 16;
        }
        return !this.f22093m;
    }

    /* renamed from: u */
    public final void m25939u() {
        if (this.f22089i.isRunning()) {
            this.f22089i.cancel();
        }
        this.f22093m = true;
        this.f22089i.start();
    }

    /* renamed from: v */
    public void mo25920v() {
        if (this.f22089i.isRunning()) {
            this.f22089i.cancel();
        }
        this.f22084d = 0;
        this.f22085e = 0;
        this.f22086f = 0;
        this.f22087g = false;
        this.f22091k = 0;
        this.f22092l = 0;
        this.f22093m = false;
        View view = this.f22094n;
        if (view != null && view.getParent() == this) {
            removeView(this.f22094n);
        }
        View view2 = this.f22095o;
        if (view2 != null && view2.getParent() == this) {
            removeView(this.f22095o);
        }
        scrollTo(0, 0);
    }

    /* renamed from: y */
    public void m25942y(View leftView, View rightView) {
        this.f22094n = leftView;
        this.f22095o = rightView;
        if (leftView != null) {
            this.f22081a |= 1;
        }
        if (rightView != null) {
            this.f22081a |= 16;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        try {
            return super.onInterceptTouchEvent(ev2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) throws Resources.NotFoundException {
        int i11;
        super.onLayout(changed, l11, t11, r11, b11);
        View childAt = getChildAt(getChildCount() - 1);
        if (childAt != null) {
            if (this.f22094n == childAt || this.f22095o == childAt) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f22086f;
                if (childAt == this.f22094n) {
                    i11 = -measuredWidth;
                } else {
                    i11 = measuredWidth;
                }
                int i13 = i12 + i11;
                childAt.layout(i13, 0, measuredWidth + i13, getMeasuredHeight());
            }
        }
    }

    /* renamed from: w */
    public final void m25940w(int x11) {
        double dAbs;
        int i11;
        m25937s();
        int width = (getWidth() * 8) / 10;
        int iAbs = Math.abs(getScrollX() - this.f22091k);
        double dSignum = Math.signum(-x11);
        if (iAbs > width * 0.9d) {
            if (iAbs > width) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            dAbs = i11;
        } else {
            dAbs = Math.abs(x11) * 0.75d;
        }
        scrollBy((int) (dSignum * dAbs), 0);
        InterfaceC6993a interfaceC6993a = this.f22088h;
        if (interfaceC6993a != null) {
            interfaceC6993a.mo25918d(this.f22083c, getScrollDistance());
        }
    }

    /* renamed from: x */
    public final void m25941x() {
        int scrollDistance = getScrollDistance();
        InterfaceC6993a interfaceC6993a = this.f22088h;
        if (interfaceC6993a != null) {
            interfaceC6993a.mo25919e(this.f22083c, Math.abs(scrollDistance));
        }
        m25939u();
    }
}
