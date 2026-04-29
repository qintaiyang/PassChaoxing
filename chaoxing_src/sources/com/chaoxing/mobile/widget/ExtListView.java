package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExtListView extends ListView implements AbsListView.OnScrollListener {

    /* renamed from: q */
    public static final int f86251q = 0;

    /* renamed from: r */
    public static final int f86252r = 1;

    /* renamed from: s */
    public static final int f86253s = 400;

    /* renamed from: t */
    public static final int f86254t = 50;

    /* renamed from: u */
    public static final float f86255u = 1.8f;

    /* renamed from: a */
    public float f86256a;

    /* renamed from: b */
    public Scroller f86257b;

    /* renamed from: c */
    public AbsListView.OnScrollListener f86258c;

    /* renamed from: d */
    public InterfaceC23380c f86259d;

    /* renamed from: e */
    public ExtListViewHeader f86260e;

    /* renamed from: f */
    public RelativeLayout f86261f;

    /* renamed from: g */
    public TextView f86262g;

    /* renamed from: h */
    public int f86263h;

    /* renamed from: i */
    public boolean f86264i;

    /* renamed from: j */
    public boolean f86265j;

    /* renamed from: k */
    public ExtListViewFooter f86266k;

    /* renamed from: l */
    public boolean f86267l;

    /* renamed from: m */
    public boolean f86268m;

    /* renamed from: n */
    public boolean f86269n;

    /* renamed from: o */
    public int f86270o;

    /* renamed from: p */
    public int f86271p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.ExtListView$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC23378a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC23378a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ExtListView extListView = ExtListView.this;
            extListView.f86263h = extListView.f86261f.getHeight();
            ExtListView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.ExtListView$b */
    public class ViewOnClickListenerC23379b implements View.OnClickListener {
        public ViewOnClickListenerC23379b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ExtListView.this.f86265j) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                ExtListView.this.m93742h();
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.ExtListView$c */
    public interface InterfaceC23380c {
        /* renamed from: a */
        void mo66542a(TextView tvTime);

        /* renamed from: b */
        void mo66543b();

        void onRefresh();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.ExtListView$d */
    public interface InterfaceC23381d extends AbsListView.OnScrollListener {
        /* renamed from: i2 */
        void mo53330i2(View view);
    }

    public ExtListView(Context context) {
        super(context);
        this.f86256a = -1.0f;
        this.f86264i = true;
        this.f86265j = false;
        this.f86269n = false;
        m93738d(context);
    }

    /* renamed from: h */
    public void m93742h() {
        synchronized (this) {
            try {
                if (this.f86268m) {
                    return;
                }
                this.f86268m = true;
                this.f86266k.setState(2);
                InterfaceC23380c interfaceC23380c = this.f86259d;
                if (interfaceC23380c != null) {
                    interfaceC23380c.mo66543b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public void m93743i() {
        synchronized (this) {
            try {
                if (this.f86265j) {
                    return;
                }
                this.f86265j = true;
                this.f86260e.setState(2);
                InterfaceC23380c interfaceC23380c = this.f86259d;
                if (interfaceC23380c != null) {
                    interfaceC23380c.onRefresh();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f86257b.computeScrollOffset()) {
            if (this.f86271p == 0) {
                this.f86260e.setVisiableHeight(this.f86257b.getCurrY());
            } else {
                this.f86266k.setBottomMargin(this.f86257b.getCurrY());
            }
            postInvalidate();
            m93739e();
        }
        super.computeScroll();
    }

    /* renamed from: d */
    public final void m93738d(Context context) {
        this.f86257b = new Scroller(context, new DecelerateInterpolator());
        super.setOnScrollListener(this);
        ExtListViewHeader extListViewHeader = new ExtListViewHeader(context);
        this.f86260e = extListViewHeader;
        this.f86261f = (RelativeLayout) extListViewHeader.findViewById(C8207R.id.xlistview_header_content);
        this.f86262g = (TextView) this.f86260e.findViewById(C8207R.id.xlistview_header_time);
        addHeaderView(this.f86260e);
        this.f86266k = new ExtListViewFooter(context);
        this.f86260e.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC23378a());
    }

    /* renamed from: e */
    public final void m93739e() {
        AbsListView.OnScrollListener onScrollListener = this.f86258c;
        if (onScrollListener instanceof InterfaceC23381d) {
            ((InterfaceC23381d) onScrollListener).mo53330i2(this);
        }
    }

    /* renamed from: f */
    public final void m93740f() {
        int bottomMargin = this.f86266k.getBottomMargin();
        if (bottomMargin > 0) {
            this.f86271p = 1;
            this.f86257b.startScroll(0, bottomMargin, 0, -bottomMargin, 400);
            invalidate();
        }
    }

    /* renamed from: g */
    public final void m93741g() {
        int i11;
        int visiableHeight = this.f86260e.getVisiableHeight();
        if (visiableHeight == 0) {
            return;
        }
        boolean z11 = this.f86265j;
        if (!z11 || visiableHeight > this.f86263h) {
            if (!z11 || visiableHeight <= (i11 = this.f86263h)) {
                i11 = 0;
            }
            this.f86271p = 0;
            this.f86257b.startScroll(0, visiableHeight, 0, i11 - visiableHeight, 400);
            invalidate();
        }
    }

    /* renamed from: j */
    public void m93744j() {
        if (this.f86268m) {
            this.f86268m = false;
            this.f86266k.setState(0);
        }
    }

    /* renamed from: k */
    public void m93745k() {
        if (this.f86265j) {
            this.f86265j = false;
            m93741g();
        }
    }

    /* renamed from: l */
    public final void m93746l(float delta) {
        int bottomMargin = this.f86266k.getBottomMargin() + ((int) delta);
        if (this.f86267l && !this.f86268m) {
            if (bottomMargin > 50) {
                this.f86266k.setState(1);
            } else {
                this.f86266k.setState(0);
            }
        }
        this.f86266k.setBottomMargin(bottomMargin);
    }

    /* renamed from: m */
    public final void m93747m(float delta) {
        InterfaceC23380c interfaceC23380c = this.f86259d;
        if (interfaceC23380c != null) {
            interfaceC23380c.mo66542a(this.f86262g);
        }
        ExtListViewHeader extListViewHeader = this.f86260e;
        extListViewHeader.setVisiableHeight(((int) delta) + extListViewHeader.getVisiableHeight());
        if (this.f86264i && !this.f86265j) {
            if (this.f86260e.getVisiableHeight() > this.f86263h) {
                this.f86260e.setState(1);
            } else {
                this.f86260e.setState(0);
            }
        }
        setSelection(0);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        this.f86270o = totalItemCount;
        AbsListView.OnScrollListener onScrollListener = this.f86258c;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        AbsListView.OnScrollListener onScrollListener = this.f86258c;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, scrollState);
        }
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (this.f86256a == -1.0f) {
            this.f86256a = ev2.getRawY();
        }
        int action = ev2.getAction();
        if (action == 0) {
            this.f86256a = ev2.getRawY();
        } else if (action == 1) {
            this.f86256a = -1.0f;
            if (getFirstVisiblePosition() == 0) {
                if (this.f86264i && this.f86260e.getVisiableHeight() > this.f86263h) {
                    m93743i();
                }
                m93741g();
            }
            if (getLastVisiblePosition() == this.f86270o - 1) {
                if (this.f86267l && this.f86266k.getBottomMargin() > 50) {
                    m93742h();
                }
                m93740f();
            }
        } else if (action == 2) {
            float rawY = ev2.getRawY() - this.f86256a;
            this.f86256a = ev2.getRawY();
            if (!this.f86268m && getFirstVisiblePosition() == 0 && (this.f86260e.getVisiableHeight() > 0 || rawY > 0.0f)) {
                m93747m(rawY / 1.8f);
                m93739e();
            }
            if (!this.f86265j && getLastVisiblePosition() == this.f86270o - 1 && (this.f86266k.getBottomMargin() > 0 || rawY < 0.0f)) {
                m93746l((-rawY) / 1.8f);
            }
        }
        return super.onTouchEvent(ev2);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        if (!this.f86269n) {
            this.f86269n = true;
            addFooterView(this.f86266k);
        }
        super.setAdapter(adapter);
    }

    public void setListViewListener(InterfaceC23380c l11) {
        this.f86259d = l11;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener l11) {
        this.f86258c = l11;
    }

    public void setPullLoadEnable(boolean enable) {
        this.f86267l = enable;
        if (!enable) {
            this.f86266k.m93748a();
            this.f86266k.setOnClickListener(null);
        } else {
            this.f86268m = false;
            this.f86266k.m93752e();
            this.f86266k.setState(0);
            this.f86266k.setOnClickListener(new ViewOnClickListenerC23379b());
        }
    }

    public void setPullRefreshEnable(boolean enable) {
        this.f86264i = enable;
        if (enable) {
            this.f86261f.setVisibility(0);
        } else {
            this.f86261f.setVisibility(4);
        }
    }

    public void setRefreshTime(String time) {
        this.f86262g.setText(time);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev2);
        if (zOnInterceptTouchEvent) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return zOnInterceptTouchEvent;
    }

    public ExtListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86256a = -1.0f;
        this.f86264i = true;
        this.f86265j = false;
        this.f86269n = false;
        m93738d(context);
    }

    public ExtListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86256a = -1.0f;
        this.f86264i = true;
        this.f86265j = false;
        this.f86269n = false;
        m93738d(context);
    }
}
