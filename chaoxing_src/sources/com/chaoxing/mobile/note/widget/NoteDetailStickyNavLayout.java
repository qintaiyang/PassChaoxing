package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.note.util.C18594l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailStickyNavLayout extends LinearLayout {

    /* renamed from: a */
    public View f68746a;

    /* renamed from: b */
    public View f68747b;

    /* renamed from: c */
    public View f68748c;

    /* renamed from: d */
    public View f68749d;

    /* renamed from: e */
    public RecyclerView f68750e;

    /* renamed from: f */
    public AbsListView f68751f;

    /* renamed from: g */
    public ScrollView f68752g;

    /* renamed from: h */
    public WebView f68753h;

    /* renamed from: i */
    public ViewPager f68754i;

    /* renamed from: j */
    public View f68755j;

    /* renamed from: k */
    public View f68756k;

    /* renamed from: l */
    public RecyclerView f68757l;

    /* renamed from: m */
    public AbsListView f68758m;

    /* renamed from: n */
    public ScrollView f68759n;

    /* renamed from: o */
    public WebView f68760o;

    /* renamed from: p */
    public OverScroller f68761p;

    /* renamed from: q */
    public VelocityTracker f68762q;

    /* renamed from: r */
    public int f68763r;

    /* renamed from: s */
    public int f68764s;

    /* renamed from: t */
    public int f68765t;

    /* renamed from: u */
    public boolean f68766u;

    /* renamed from: v */
    public float f68767v;

    /* renamed from: w */
    public float f68768w;

    /* renamed from: x */
    public NoteDetailRefreshLayout f68769x;

    /* renamed from: y */
    public RecyclerView.OnScrollListener f68770y;

    /* renamed from: z */
    public AbsListView.OnScrollListener f68771z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailStickyNavLayout$a */
    public class C18852a extends ViewPager.SimpleOnPageChangeListener {
        public C18852a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            NoteDetailStickyNavLayout.this.m74380i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailStickyNavLayout$b */
    public class C18853b extends RecyclerView.OnScrollListener {
        public C18853b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            NoteDetailRefreshLayout noteDetailRefreshLayout;
            if ((newState == 0 || newState == 2) && (noteDetailRefreshLayout = NoteDetailStickyNavLayout.this.f68769x) != null && noteDetailRefreshLayout.m74350H(recyclerView)) {
                NoteDetailStickyNavLayout.this.f68769x.m74356k();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailStickyNavLayout$c */
    public class C18854c implements AbsListView.OnScrollListener {
        public C18854c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int scrollState) {
            NoteDetailRefreshLayout noteDetailRefreshLayout;
            if ((scrollState == 0 || scrollState == 2) && (noteDetailRefreshLayout = NoteDetailStickyNavLayout.this.f68769x) != null && noteDetailRefreshLayout.m74348F(absListView)) {
                NoteDetailStickyNavLayout.this.f68769x.m74356k();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* renamed from: c */
    public final void m74374c(Context context) {
        setOrientation(1);
        this.f68761p = new OverScroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f68763r = viewConfiguration.getScaledTouchSlop();
        this.f68764s = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f68765t = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    /* renamed from: f */
    public final boolean m74377f() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int paddingTop = iArr[1] + getPaddingTop();
        this.f68747b.getLocationOnScreen(iArr);
        return iArr[1] - ((ViewGroup.MarginLayoutParams) this.f68747b.getLayoutParams()).topMargin == paddingTop;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int orientation) {
        if (1 == orientation) {
            super.setOrientation(1);
        }
    }

    private int getHeaderViewHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68746a.getLayoutParams();
        return this.f68746a.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getNavViewHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68747b.getLayoutParams();
        return this.f68747b.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: b */
    public void m74373b(int velocityY) {
        this.f68761p.fling(0, getScrollY(), 0, velocityY, 0, 0, 0, getHeaderViewHeight());
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f68761p.computeScrollOffset()) {
            scrollTo(0, this.f68761p.getCurrY());
            invalidate();
        }
    }

    /* renamed from: d */
    public final void m74375d() {
        if (this.f68762q == null) {
            this.f68762q = VelocityTracker.obtain();
        }
    }

    /* renamed from: e */
    public boolean m74376e() {
        if (this.f68749d != null || C18594l.m73160h(this.f68753h) || C18594l.m73160h(this.f68752g) || C18594l.m73157e(this.f68751f) || C18594l.m73159g(this.f68750e)) {
            return true;
        }
        if (this.f68754i != null) {
            return m74378g();
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m74378g() {
        if (this.f68755j == null) {
            m74380i();
        }
        return this.f68749d != null || C18594l.m73160h(this.f68760o) || C18594l.m73160h(this.f68759n) || C18594l.m73157e(this.f68758m) || C18594l.m73159g(this.f68757l);
    }

    /* renamed from: h */
    public final void m74379h() {
        VelocityTracker velocityTracker = this.f68762q;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f68762q = null;
        }
    }

    /* renamed from: i */
    public final void m74380i() {
        int currentItem = this.f68754i.getCurrentItem();
        PagerAdapter adapter = this.f68754i.getAdapter();
        if (!(adapter instanceof FragmentPagerAdapter) && !(adapter instanceof FragmentStatePagerAdapter)) {
            throw new IllegalStateException(NoteDetailStickyNavLayout.class.getSimpleName() + "的第三个子控件为ViewPager时，其adapter必须是FragmentPagerAdapter或者FragmentStatePagerAdapter");
        }
        View view = ((Fragment) adapter.instantiateItem((ViewGroup) this.f68754i, currentItem)).getView();
        this.f68755j = view;
        this.f68756k = null;
        this.f68758m = null;
        this.f68757l = null;
        this.f68759n = null;
        this.f68760o = null;
        if (view instanceof AbsListView) {
            AbsListView absListView = (AbsListView) view;
            this.f68758m = absListView;
            absListView.setOnScrollListener(this.f68771z);
            if (m74377f()) {
                return;
            }
            this.f68758m.setSelection(0);
            return;
        }
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            this.f68757l = recyclerView;
            recyclerView.removeOnScrollListener(this.f68770y);
            this.f68757l.addOnScrollListener(this.f68770y);
            if (m74377f()) {
                return;
            }
            this.f68757l.scrollToPosition(0);
            return;
        }
        if (view instanceof ScrollView) {
            this.f68759n = (ScrollView) view;
            if (m74377f()) {
                return;
            }
            ScrollView scrollView = this.f68759n;
            scrollView.scrollTo(scrollView.getScrollX(), 0);
            return;
        }
        if (!(view instanceof WebView)) {
            this.f68756k = view;
            return;
        }
        this.f68760o = (WebView) view;
        if (m74377f()) {
            return;
        }
        WebView webView = this.f68760o;
        webView.scrollTo(webView.getScrollX(), 0);
    }

    /* renamed from: k */
    public void m74382k() {
        C18594l.m73165m(this.f68752g);
        C18594l.m73166n(this.f68750e);
        C18594l.m73164l(this.f68751f);
        if (this.f68754i != null) {
            if (this.f68755j == null) {
                m74380i();
            }
            C18594l.m73165m(this.f68759n);
            C18594l.m73166n(this.f68757l);
            C18594l.m73164l(this.f68758m);
        }
    }

    /* renamed from: l */
    public boolean m74383l() {
        if (this.f68769x == null) {
            return false;
        }
        if (this.f68749d != null || C18594l.m73163k(this.f68753h) || C18594l.m73161i(this.f68752g)) {
            return true;
        }
        AbsListView absListView = this.f68751f;
        if (absListView != null) {
            return this.f68769x.m74348F(absListView);
        }
        RecyclerView recyclerView = this.f68750e;
        if (recyclerView != null) {
            return this.f68769x.m74350H(recyclerView);
        }
        if (this.f68754i != null) {
            if (this.f68755j == null) {
                m74380i();
            }
            if (this.f68756k != null || C18594l.m73163k(this.f68760o) || C18594l.m73161i(this.f68759n)) {
                return true;
            }
            AbsListView absListView2 = this.f68758m;
            if (absListView2 != null) {
                return this.f68769x.m74348F(absListView2);
            }
            RecyclerView recyclerView2 = this.f68757l;
            if (recyclerView2 != null) {
                return this.f68769x.m74350H(recyclerView2);
            }
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        if (y11 < 0) {
            y11 = 0;
        }
        int headerViewHeight = getHeaderViewHeight();
        if (y11 > headerViewHeight) {
            y11 = headerViewHeight;
        }
        if (y11 != getScrollY()) {
            super.scrollTo(x11, y11);
        }
    }

    public void setRefreshLayout(NoteDetailRefreshLayout refreshLayout) {
        this.f68769x = refreshLayout;
    }

    public NoteDetailStickyNavLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68766u = true;
        this.f68770y = new C18853b();
        this.f68771z = new C18854c();
        m74374c(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        float y11 = ev2.getY();
        int action = ev2.getAction();
        if (action != 0) {
            if (action == 2) {
                float f11 = y11 - this.f68767v;
                this.f68767v = y11;
                if (m74376e() && m74377f()) {
                    if (f11 >= 0.0f && !this.f68766u) {
                        this.f68766u = true;
                        return m74381j(ev2);
                    }
                    if (f11 <= 0.0f && this.f68766u) {
                        this.f68766u = false;
                        return m74381j(ev2);
                    }
                }
            }
        } else {
            this.f68767v = y11;
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: j */
    public final boolean m74381j(MotionEvent ev2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
        ev2.setAction(3);
        dispatchTouchEvent(ev2);
        motionEventObtain.setAction(0);
        return dispatchTouchEvent(motionEventObtain);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == 3) {
            this.f68746a = getChildAt(0);
            this.f68747b = getChildAt(1);
            View childAt = getChildAt(2);
            this.f68748c = childAt;
            if (childAt instanceof AbsListView) {
                AbsListView absListView = (AbsListView) childAt;
                this.f68751f = absListView;
                absListView.setOnScrollListener(this.f68771z);
                return;
            }
            if (childAt instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) childAt;
                this.f68750e = recyclerView;
                recyclerView.addOnScrollListener(this.f68770y);
                return;
            } else {
                if (childAt instanceof ScrollView) {
                    this.f68752g = (ScrollView) childAt;
                    return;
                }
                if (childAt instanceof WebView) {
                    this.f68753h = (WebView) childAt;
                    return;
                } else {
                    if (childAt instanceof ViewPager) {
                        ViewPager viewPager = (ViewPager) childAt;
                        this.f68754i = viewPager;
                        viewPager.addOnPageChangeListener(new C18852a());
                        return;
                    }
                    this.f68749d = childAt;
                    return;
                }
            }
        }
        throw new IllegalStateException(NoteDetailStickyNavLayout.class.getSimpleName() + "必须有且只有三个子控件");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        float y11 = ev2.getY();
        int action = ev2.getAction();
        if (action != 0) {
            if (action == 2 && Math.abs(y11 - this.f68768w) > this.f68763r && (!m74377f() || (m74376e() && m74377f() && this.f68766u))) {
                this.f68768w = y11;
                return true;
            }
        } else {
            this.f68768w = y11;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        measureChild(this.f68748c, widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(heightMeasureSpec) - getNavViewHeight(), 1073741824));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        m74375d();
        this.f68762q.addMovement(event);
        float y11 = event.getY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        m74379h();
                        if (!this.f68761p.isFinished()) {
                            this.f68761p.abortAnimation();
                        }
                    }
                } else {
                    float f11 = y11 - this.f68768w;
                    this.f68768w = y11;
                    if (Math.abs(f11) > 0.0f) {
                        scrollBy(0, (int) (-f11));
                    }
                }
            } else {
                this.f68762q.computeCurrentVelocity(1000, this.f68764s);
                int yVelocity = (int) this.f68762q.getYVelocity();
                if (Math.abs(yVelocity) > this.f68765t) {
                    m74373b(-yVelocity);
                }
                m74379h();
            }
        } else {
            if (!this.f68761p.isFinished()) {
                this.f68761p.abortAnimation();
            }
            this.f68768w = y11;
        }
        return true;
    }
}
