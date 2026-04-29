package com.chaoxing.reminder.view;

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
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: a */
    public Scroller f90311a;

    /* renamed from: b */
    public Activity f90312b;

    /* renamed from: c */
    public InterfaceC23974a f90313c;

    /* renamed from: d */
    public List<ViewPager> f90314d;

    /* renamed from: e */
    public int f90315e;

    /* renamed from: f */
    public int f90316f;

    /* renamed from: g */
    public int f90317g;

    /* renamed from: h */
    public int f90318h;

    /* renamed from: i */
    public boolean f90319i;

    /* renamed from: j */
    public boolean f90320j;

    /* renamed from: k */
    public int f90321k;

    /* renamed from: l */
    public boolean f90322l;

    /* renamed from: m */
    public boolean f90323m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.SwipeBackLayout$a */
    public interface InterfaceC23974a {
        /* renamed from: Q */
        void m97745Q();
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final ViewPager m97740c(List<ViewPager> list, MotionEvent motionEvent) {
        if (list != null && !list.isEmpty()) {
            Rect rect = new Rect();
            for (ViewPager viewPager : list) {
                viewPager.getHitRect(rect);
                if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    return viewPager;
                }
            }
        }
        return null;
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f90314d = new LinkedList();
        this.f90311a = new Scroller(context);
        this.f90315e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m97738a(Activity activity) {
        this.f90312b = activity;
        if (activity instanceof InterfaceC23974a) {
            this.f90313c = (InterfaceC23974a) activity;
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2);
        viewGroup.addView(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f90311a.computeScrollOffset()) {
            scrollTo(this.f90311a.getCurrX(), this.f90311a.getCurrY());
            postInvalidate();
        }
        if (this.f90311a.isFinished() && this.f90320j) {
            InterfaceC23974a interfaceC23974a = this.f90313c;
            if (interfaceC23974a != null) {
                interfaceC23974a.m97745Q();
            } else {
                this.f90312b.finish();
            }
        }
    }

    /* renamed from: d */
    public boolean m97741d() {
        return this.f90322l;
    }

    /* renamed from: e */
    public boolean m97742e() {
        return this.f90323m;
    }

    /* renamed from: g */
    public final void m97744g() {
        int scrollX = this.f90321k + getScrollX();
        this.f90311a.startScroll(getScrollX(), 0, (-scrollX) + 1, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f90322l) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ViewPager viewPagerM97740c = m97740c(this.f90314d, motionEvent);
        if (viewPagerM97740c != null && viewPagerM97740c.getCurrentItem() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int rawX = (int) motionEvent.getRawX();
            this.f90318h = rawX;
            this.f90316f = rawX;
            if (this.f90323m && rawX > this.f90315e) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.f90317g = (int) motionEvent.getRawY();
        } else if (action == 2 && ((int) motionEvent.getRawX()) - this.f90316f > this.f90315e && Math.abs(((int) motionEvent.getRawY()) - this.f90317g) < this.f90315e) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setForbidSlide(boolean z11) {
        this.f90322l = z11;
    }

    public void setScreenEdge(boolean z11) {
        this.f90323m = z11;
    }

    /* renamed from: b */
    public final void m97739b(List<ViewPager> list, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof ViewPager) {
                list.add((ViewPager) childAt);
            } else if (childAt instanceof ViewGroup) {
                m97739b(list, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: f */
    public final void m97743f() {
        int scrollX = getScrollX();
        this.f90311a.startScroll(getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            this.f90321k = getWidth();
            m97739b(this.f90314d, this);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                int rawX = (int) motionEvent.getRawX();
                int i11 = this.f90318h - rawX;
                this.f90318h = rawX;
                if (rawX - this.f90316f > this.f90315e && Math.abs(((int) motionEvent.getRawY()) - this.f90317g) < this.f90315e) {
                    this.f90319i = true;
                }
                if (rawX - this.f90316f >= 0 && this.f90319i) {
                    scrollBy(i11, 0);
                }
            }
        } else {
            this.f90319i = false;
            if (getScrollX() <= (-this.f90321k) / 2) {
                this.f90320j = true;
                m97744g();
            } else {
                m97743f();
                this.f90320j = false;
            }
        }
        return true;
    }
}
