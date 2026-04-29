package com.chaoxing.mobile.group.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: a */
    public Scroller f56993a;

    /* renamed from: b */
    public Activity f56994b;

    /* renamed from: c */
    public InterfaceC15981a f56995c;

    /* renamed from: d */
    public List<ViewPager> f56996d;

    /* renamed from: e */
    public int f56997e;

    /* renamed from: f */
    public int f56998f;

    /* renamed from: g */
    public int f56999g;

    /* renamed from: h */
    public int f57000h;

    /* renamed from: i */
    public boolean f57001i;

    /* renamed from: j */
    public boolean f57002j;

    /* renamed from: k */
    public int f57003k;

    /* renamed from: l */
    public boolean f57004l;

    /* renamed from: m */
    public boolean f57005m;

    /* renamed from: n */
    public Context f57006n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.SwipeBackLayout$a */
    public interface InterfaceC15981a {
        /* renamed from: Q */
        void mo56375Q();
    }

    public SwipeBackLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final ViewPager m61849c(List<ViewPager> mViewPagers, MotionEvent ev2) {
        if (mViewPagers != null && !mViewPagers.isEmpty()) {
            Rect rect = new Rect();
            for (ViewPager viewPager : mViewPagers) {
                viewPager.getHitRect(rect);
                if (rect.contains((int) ev2.getRawX(), (int) ev2.getRawY())) {
                    return viewPager;
                }
            }
        }
        return null;
    }

    public SwipeBackLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f56996d = new LinkedList();
        this.f57006n = context;
        this.f56993a = new Scroller(context);
        this.f56997e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m61847a(Activity activity) {
        this.f56994b = activity;
        if (activity instanceof InterfaceC15981a) {
            this.f56995c = (InterfaceC15981a) activity;
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2);
        viewGroup.addView(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f56993a.computeScrollOffset()) {
            scrollTo(this.f56993a.getCurrX(), this.f56993a.getCurrY());
            postInvalidate();
        }
        if (this.f56993a.isFinished() && this.f57002j) {
            InterfaceC15981a interfaceC15981a = this.f56995c;
            if (interfaceC15981a != null) {
                interfaceC15981a.mo56375Q();
            } else {
                this.f56994b.finish();
            }
        }
    }

    /* renamed from: d */
    public boolean m61850d() {
        return this.f57004l;
    }

    /* renamed from: e */
    public boolean m61851e() {
        return this.f57005m;
    }

    /* renamed from: g */
    public final void m61853g() {
        InterfaceC15981a interfaceC15981a = this.f56995c;
        if (interfaceC15981a != null) {
            interfaceC15981a.mo56375Q();
        } else {
            this.f56994b.finish();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f57004l || this.f57002j) {
            return super.onInterceptTouchEvent(ev2);
        }
        ViewPager viewPagerM61849c = m61849c(this.f56996d, ev2);
        if (viewPagerM61849c != null && viewPagerM61849c.getCurrentItem() != 0) {
            return super.onInterceptTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 0) {
            int rawX = (int) ev2.getRawX();
            this.f57000h = rawX;
            this.f56998f = rawX;
            if (this.f57005m && rawX > this.f56997e) {
                return super.onInterceptTouchEvent(ev2);
            }
            this.f56999g = (int) ev2.getRawY();
        } else if (action == 2 && ((int) ev2.getRawX()) - this.f56998f > this.f56997e && Math.abs(((int) ev2.getRawY()) - this.f56999g) < this.f56997e) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public void setForbidSlide(boolean isForbidSlide) {
        this.f57004l = isForbidSlide;
    }

    public void setScreenEdge(boolean isScreenEdge) {
        this.f57005m = isScreenEdge;
    }

    /* renamed from: b */
    public final void m61848b(List<ViewPager> viewPagers, ViewGroup parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            if (childAt instanceof ViewPager) {
                viewPagers.add((ViewPager) childAt);
            } else if (childAt instanceof ViewGroup) {
                m61848b(viewPagers, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: f */
    public final void m61852f() {
        int scrollX = getScrollX();
        this.f56993a.startScroll(getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (changed) {
            this.f57003k = getWidth();
            m61848b(this.f56996d, this);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 1) {
            if (action == 2) {
                if (this.f57002j) {
                    return false;
                }
                int rawX = (int) event.getRawX();
                this.f57000h = rawX;
                if (rawX - this.f56998f > this.f56997e && Math.abs(((int) event.getRawY()) - this.f56999g) < this.f56997e) {
                    this.f57001i = true;
                }
                if (this.f57001i && rawX - this.f56998f >= C6514d.m23592a(getContext(), 40.0f)) {
                    m61853g();
                    this.f57002j = true;
                }
            }
        } else {
            this.f57001i = false;
            if (!this.f57002j) {
                if (getScrollX() <= (-C6514d.m23592a(this.f57006n, 40.0f))) {
                    this.f57002j = true;
                    m61853g();
                } else {
                    m61852f();
                    this.f57002j = false;
                }
            }
        }
        return true;
    }
}
