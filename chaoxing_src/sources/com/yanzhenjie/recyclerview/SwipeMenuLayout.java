package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.yanzhenjie.recyclerview.AbstractC32258a;
import com.yanzhenjie.recyclerview.p494x.C32265R;
import m30.InterfaceC37620b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SwipeMenuLayout extends FrameLayout implements InterfaceC37620b {

    /* renamed from: v */
    public static final int f124366v = 200;

    /* renamed from: a */
    public int f124367a;

    /* renamed from: b */
    public int f124368b;

    /* renamed from: c */
    public int f124369c;

    /* renamed from: d */
    public float f124370d;

    /* renamed from: e */
    public int f124371e;

    /* renamed from: f */
    public int f124372f;

    /* renamed from: g */
    public int f124373g;

    /* renamed from: h */
    public int f124374h;

    /* renamed from: i */
    public int f124375i;

    /* renamed from: j */
    public int f124376j;

    /* renamed from: k */
    public View f124377k;

    /* renamed from: l */
    public C32259b f124378l;

    /* renamed from: m */
    public C32260c f124379m;

    /* renamed from: n */
    public AbstractC32258a f124380n;

    /* renamed from: o */
    public boolean f124381o;

    /* renamed from: p */
    public boolean f124382p;

    /* renamed from: q */
    public boolean f124383q;

    /* renamed from: r */
    public OverScroller f124384r;

    /* renamed from: s */
    public VelocityTracker f124385s;

    /* renamed from: t */
    public int f124386t;

    /* renamed from: u */
    public int f124387u;

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: a */
    public boolean mo131374a() {
        C32259b c32259b = this.f124378l;
        return (c32259b == null || c32259b.m131466i(getScrollX())) ? false : true;
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: b */
    public boolean mo131375b() {
        C32260c c32260c = this.f124379m;
        return (c32260c == null || c32260c.m131466i(getScrollX())) ? false : true;
    }

    @Override // android.view.View
    public void computeScroll() {
        AbstractC32258a abstractC32258a;
        if (!this.f124384r.computeScrollOffset() || (abstractC32258a = this.f124380n) == null) {
            return;
        }
        if (abstractC32258a instanceof C32260c) {
            scrollTo(Math.abs(this.f124384r.getCurrX()), 0);
            invalidate();
        } else {
            scrollTo(-Math.abs(this.f124384r.getCurrX()), 0);
            invalidate();
        }
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: d */
    public boolean mo131377d() {
        C32260c c32260c = this.f124379m;
        return c32260c != null && c32260c.mo131468k(getScrollX());
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: e */
    public void mo131378e() {
        mo131379f(this.f124371e);
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: f */
    public void mo131379f(int i11) {
        AbstractC32258a abstractC32258a = this.f124380n;
        if (abstractC32258a != null) {
            abstractC32258a.mo131458a(this.f124384r, getScrollX(), i11);
            invalidate();
        }
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: g */
    public void mo131380g(int i11) {
        C32260c c32260c = this.f124379m;
        if (c32260c != null) {
            this.f124380n = c32260c;
            m131398y(i11);
        }
    }

    public float getOpenPercent() {
        return this.f124370d;
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: i */
    public void mo131382i() {
        mo131380g(this.f124371e);
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: j */
    public boolean mo131383j() {
        C32259b c32259b = this.f124378l;
        return c32259b != null && c32259b.mo131468k(getScrollX());
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: k */
    public void mo131384k() {
        mo131386m(this.f124371e);
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: m */
    public void mo131386m(int i11) {
        C32259b c32259b = this.f124378l;
        if (c32259b != null) {
            this.f124380n = c32259b;
            m131398y(i11);
        }
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: n */
    public void mo131387n() {
        m131398y(this.f124371e);
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: o */
    public void mo131388o() {
        C32260c c32260c = this.f124379m;
        if (c32260c != null) {
            this.f124380n = c32260c;
            mo131378e();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        View view = this.f124377k;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.f124377k.getMeasuredHeightAndState();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f124377k.getLayoutParams();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + layoutParams.topMargin;
            this.f124377k.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        C32259b c32259b = this.f124378l;
        if (c32259b != null) {
            View viewM131463f = c32259b.m131463f();
            int measuredWidthAndState2 = viewM131463f.getMeasuredWidthAndState();
            int measuredHeightAndState2 = viewM131463f.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) viewM131463f.getLayoutParams()).topMargin;
            viewM131463f.layout(-measuredWidthAndState2, paddingTop2, 0, measuredHeightAndState2 + paddingTop2);
        }
        C32260c c32260c = this.f124379m;
        if (c32260c != null) {
            View viewM131463f2 = c32260c.m131463f();
            int measuredWidthAndState3 = viewM131463f2.getMeasuredWidthAndState();
            int measuredHeightAndState3 = viewM131463f2.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) viewM131463f2.getLayoutParams()).topMargin;
            int measuredWidthAndState4 = getMeasuredWidthAndState();
            viewM131463f2.layout(measuredWidthAndState4, paddingTop3, measuredWidthAndState3 + measuredWidthAndState4, measuredHeightAndState3 + paddingTop3);
        }
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: p */
    public boolean mo131389p() {
        C32259b c32259b = this.f124378l;
        return c32259b != null && c32259b.mo131467j(getScrollX());
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: q */
    public boolean mo131390q() {
        C32260c c32260c = this.f124379m;
        return c32260c != null && c32260c.mo131467j(getScrollX());
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: r */
    public void mo131391r() {
        C32259b c32259b = this.f124378l;
        if (c32259b != null) {
            this.f124380n = c32259b;
            mo131378e();
        }
    }

    /* renamed from: s */
    public float m131392s(float f11) {
        return (float) Math.sin((float) ((f11 - 0.5f) * 0.4712389167638204d));
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        AbstractC32258a abstractC32258a = this.f124380n;
        if (abstractC32258a == null) {
            super.scrollTo(i11, i12);
            return;
        }
        AbstractC32258a.a aVarMo131461d = abstractC32258a.mo131461d(i11, i12);
        this.f124381o = aVarMo131461d.f124473c;
        if (aVarMo131461d.f124471a != getScrollX()) {
            super.scrollTo(aVarMo131461d.f124471a, aVarMo131461d.f124472b);
        }
    }

    public void setOpenPercent(float f11) {
        this.f124370d = f11;
    }

    public void setScrollerDuration(int i11) {
        this.f124371e = i11;
    }

    public void setSwipeEnable(boolean z11) {
        this.f124383q = z11;
    }

    /* renamed from: u */
    public boolean m131394u() {
        C32259b c32259b = this.f124378l;
        return c32259b != null && c32259b.m131460c();
    }

    /* renamed from: v */
    public boolean m131395v() {
        C32260c c32260c = this.f124379m;
        return c32260c != null && c32260c.m131460c();
    }

    /* renamed from: w */
    public boolean m131396w() {
        return this.f124383q;
    }

    /* renamed from: x */
    public final void m131397x(int i11, int i12) {
        if (this.f124380n != null) {
            if (Math.abs(getScrollX()) < this.f124380n.m131463f().getWidth() * this.f124370d) {
                mo131378e();
                return;
            }
            if (Math.abs(i11) > this.f124372f || Math.abs(i12) > this.f124372f) {
                if (mo131381h()) {
                    mo131378e();
                    return;
                } else {
                    mo131387n();
                    return;
                }
            }
            if (mo131385l()) {
                mo131378e();
            } else {
                mo131387n();
            }
        }
    }

    /* renamed from: y */
    public final void m131398y(int i11) {
        AbstractC32258a abstractC32258a = this.f124380n;
        if (abstractC32258a != null) {
            abstractC32258a.mo131459b(this.f124384r, getScrollX(), i11);
            invalidate();
        }
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f124367a = 0;
        this.f124368b = 0;
        this.f124369c = 0;
        this.f124370d = 0.5f;
        this.f124371e = 200;
        this.f124383q = true;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C32265R.styleable.SwipeMenuLayout);
        this.f124367a = typedArrayObtainStyledAttributes.getResourceId(C32265R.styleable.SwipeMenuLayout_leftViewId, this.f124367a);
        this.f124368b = typedArrayObtainStyledAttributes.getResourceId(C32265R.styleable.SwipeMenuLayout_contentViewId, this.f124368b);
        this.f124369c = typedArrayObtainStyledAttributes.getResourceId(C32265R.styleable.SwipeMenuLayout_rightViewId, this.f124369c);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f124372f = viewConfiguration.getScaledTouchSlop();
        this.f124386t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f124387u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f124384r = new OverScroller(getContext());
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: c */
    public boolean mo131376c() {
        if (!mo131374a() && !mo131390q()) {
            return false;
        }
        return true;
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: h */
    public boolean mo131381h() {
        if (!mo131383j() && !mo131377d()) {
            return false;
        }
        return true;
    }

    @Override // m30.InterfaceC37620b
    /* renamed from: l */
    public boolean mo131385l() {
        if (!mo131389p() && !mo131390q()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f124367a;
        if (i11 != 0 && this.f124378l == null) {
            this.f124378l = new C32259b(findViewById(i11));
        }
        int i12 = this.f124369c;
        if (i12 != 0 && this.f124379m == null) {
            this.f124379m = new C32260c(findViewById(i12));
        }
        int i13 = this.f124368b;
        if (i13 != 0 && this.f124377k == null) {
            this.f124377k = findViewById(i13);
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setClickable(true);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setText("You may not have set the ContentView.");
        this.f124377k = textView;
        addView(textView);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (m131396w()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (!this.f124384r.isFinished()) {
                                this.f124384r.abortAnimation();
                            }
                            return false;
                        }
                    } else {
                        int x11 = (int) (motionEvent.getX() - this.f124375i);
                        int y11 = (int) (motionEvent.getY() - this.f124376j);
                        if (Math.abs(x11) <= this.f124372f || Math.abs(x11) <= Math.abs(y11)) {
                            return false;
                        }
                        return true;
                    }
                } else {
                    AbstractC32258a abstractC32258a = this.f124380n;
                    if (abstractC32258a != null && abstractC32258a.mo131465h(getWidth(), motionEvent.getX())) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!mo131385l() || !z11) {
                        return false;
                    }
                    mo131378e();
                    return true;
                }
            } else {
                int x12 = (int) motionEvent.getX();
                this.f124373g = x12;
                this.f124375i = x12;
                this.f124376j = (int) motionEvent.getY();
                return false;
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m131396w()) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.f124385s == null) {
            this.f124385s = VelocityTracker.obtain();
        }
        this.f124385s.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f124382p = false;
                        if (!this.f124384r.isFinished()) {
                            this.f124384r.abortAnimation();
                        } else {
                            m131397x((int) (this.f124375i - motionEvent.getX()), (int) (this.f124376j - motionEvent.getY()));
                        }
                    }
                } else {
                    int x11 = (int) (this.f124373g - motionEvent.getX());
                    int y11 = (int) (this.f124374h - motionEvent.getY());
                    if (!this.f124382p && Math.abs(x11) > this.f124372f && Math.abs(x11) > Math.abs(y11)) {
                        this.f124382p = true;
                    }
                    if (this.f124382p) {
                        if (this.f124380n == null || this.f124381o) {
                            if (x11 < 0) {
                                C32259b c32259b = this.f124378l;
                                if (c32259b != null) {
                                    this.f124380n = c32259b;
                                } else {
                                    this.f124380n = this.f124379m;
                                }
                            } else {
                                C32260c c32260c = this.f124379m;
                                if (c32260c != null) {
                                    this.f124380n = c32260c;
                                } else {
                                    this.f124380n = this.f124378l;
                                }
                            }
                        }
                        scrollBy(x11, 0);
                        this.f124373g = (int) motionEvent.getX();
                        this.f124374h = (int) motionEvent.getY();
                        this.f124381o = false;
                    }
                }
            } else {
                int x12 = (int) (this.f124375i - motionEvent.getX());
                int y12 = (int) (this.f124376j - motionEvent.getY());
                this.f124382p = false;
                this.f124385s.computeCurrentVelocity(1000, this.f124387u);
                int xVelocity = (int) this.f124385s.getXVelocity();
                int iAbs = Math.abs(xVelocity);
                if (iAbs > this.f124386t) {
                    if (this.f124380n != null) {
                        int iM131393t = m131393t(motionEvent, iAbs);
                        if (this.f124380n instanceof C32260c) {
                            if (xVelocity < 0) {
                                m131398y(iM131393t);
                            } else {
                                mo131379f(iM131393t);
                            }
                        } else if (xVelocity > 0) {
                            m131398y(iM131393t);
                        } else {
                            mo131379f(iM131393t);
                        }
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                } else {
                    m131397x(x12, y12);
                }
                this.f124385s.clear();
                this.f124385s.recycle();
                this.f124385s = null;
                if (Math.abs(this.f124375i - motionEvent.getX()) > this.f124372f || Math.abs(this.f124376j - motionEvent.getY()) > this.f124372f || mo131389p() || mo131390q()) {
                    motionEvent.setAction(3);
                    super.onTouchEvent(motionEvent);
                    return true;
                }
            }
        } else {
            this.f124373g = (int) motionEvent.getX();
            this.f124374h = (int) motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: t */
    public final int m131393t(MotionEvent motionEvent, int i11) {
        int iAbs;
        int x11 = (int) (motionEvent.getX() - getScrollX());
        int iM131464g = this.f124380n.m131464g();
        int i12 = iM131464g / 2;
        float f11 = iM131464g;
        float f12 = i12;
        float fM131392s = f12 + (m131392s(Math.min(1.0f, (Math.abs(x11) * 1.0f) / f11)) * f12);
        if (i11 > 0) {
            iAbs = Math.round(Math.abs(fM131392s / i11) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(x11) / f11) + 1.0f) * 100.0f);
        }
        return Math.min(iAbs, this.f124371e);
    }
}
