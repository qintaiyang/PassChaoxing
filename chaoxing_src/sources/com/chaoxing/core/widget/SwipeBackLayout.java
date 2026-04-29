package com.chaoxing.core.widget;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: a */
    public Scroller f21204a;

    /* renamed from: b */
    public Activity f21205b;

    /* renamed from: c */
    public InterfaceC6814a f21206c;

    /* renamed from: d */
    public List<ViewPager> f21207d;

    /* renamed from: e */
    public int f21208e;

    /* renamed from: f */
    public int f21209f;

    /* renamed from: g */
    public int f21210g;

    /* renamed from: h */
    public int f21211h;

    /* renamed from: i */
    public boolean f21212i;

    /* renamed from: j */
    public boolean f21213j;

    /* renamed from: k */
    public int f21214k;

    /* renamed from: l */
    public boolean f21215l;

    /* renamed from: m */
    public boolean f21216m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.SwipeBackLayout$a */
    public interface InterfaceC6814a {
        /* renamed from: Q */
        void mo24522Q();
    }

    public SwipeBackLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final ViewPager m24952c(List<ViewPager> mViewPagers, MotionEvent ev2) {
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
        this.f21207d = new LinkedList();
        this.f21204a = new Scroller(context);
        this.f21208e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m24950a(Activity activity) {
        this.f21205b = activity;
        if (activity instanceof InterfaceC6814a) {
            this.f21206c = (InterfaceC6814a) activity;
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2);
        viewGroup.addView(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f21204a.computeScrollOffset()) {
            scrollTo(this.f21204a.getCurrX(), this.f21204a.getCurrY());
            postInvalidate();
        }
        if (this.f21204a.isFinished() && this.f21213j) {
            InterfaceC6814a interfaceC6814a = this.f21206c;
            if (interfaceC6814a != null) {
                interfaceC6814a.mo24522Q();
                return;
            }
            Activity activity = this.f21205b;
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* renamed from: d */
    public boolean m24953d() {
        return this.f21215l;
    }

    /* renamed from: e */
    public boolean m24954e() {
        return this.f21216m;
    }

    /* renamed from: g */
    public final void m24956g() {
        int scrollX = this.f21214k + getScrollX();
        this.f21204a.startScroll(getScrollX(), 0, (-scrollX) + 1, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f21215l) {
            return super.onInterceptTouchEvent(ev2);
        }
        ViewPager viewPagerM24952c = m24952c(this.f21207d, ev2);
        if (viewPagerM24952c != null && viewPagerM24952c.getCurrentItem() != 0) {
            return super.onInterceptTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 0) {
            int rawX = (int) ev2.getRawX();
            this.f21211h = rawX;
            this.f21209f = rawX;
            if (this.f21216m && rawX > this.f21208e) {
                return super.onInterceptTouchEvent(ev2);
            }
            this.f21210g = (int) ev2.getRawY();
        } else if (action == 2 && ((int) ev2.getRawX()) - this.f21209f > this.f21208e && Math.abs(((int) ev2.getRawY()) - this.f21210g) < this.f21208e) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public void setCallBackListener(InterfaceC6814a callBackListener) {
        this.f21206c = callBackListener;
    }

    public void setForbidSlide(boolean isForbidSlide) {
        this.f21215l = isForbidSlide;
    }

    public void setScreenEdge(boolean isScreenEdge) {
        this.f21216m = isScreenEdge;
    }

    /* renamed from: b */
    public final void m24951b(List<ViewPager> viewPagers, ViewGroup parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            if (childAt instanceof ViewPager) {
                viewPagers.add((ViewPager) childAt);
            } else if (childAt instanceof ViewGroup) {
                m24951b(viewPagers, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: f */
    public final void m24955f() {
        int scrollX = getScrollX();
        this.f21204a.startScroll(getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (changed) {
            this.f21214k = getWidth();
            m24951b(this.f21207d, this);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 1) {
            if (action == 2) {
                int rawX = (int) event.getRawX();
                int i11 = this.f21211h - rawX;
                this.f21211h = rawX;
                if (rawX - this.f21209f > this.f21208e && Math.abs(((int) event.getRawY()) - this.f21210g) < this.f21208e) {
                    this.f21212i = true;
                }
                if (rawX - this.f21209f >= 0 && this.f21212i) {
                    scrollBy(i11, 0);
                }
            }
        } else {
            this.f21212i = false;
            if (getScrollX() <= (-this.f21214k) / 2) {
                this.f21213j = true;
                m24956g();
            } else {
                m24955f();
                this.f21213j = false;
            }
        }
        return true;
    }
}
