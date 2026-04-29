package com.fanzhou.refresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import aw.InterfaceC2812a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.internal.IndicatorLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {

    /* renamed from: L */
    public boolean f98886L;

    /* renamed from: M */
    public AbsListView.OnScrollListener f98887M;

    /* renamed from: N */
    public PullToRefreshBase.InterfaceC25855e f98888N;

    /* renamed from: O */
    public View f98889O;

    /* renamed from: P */
    public IndicatorLayout f98890P;

    /* renamed from: Q */
    public IndicatorLayout f98891Q;

    /* renamed from: R */
    public boolean f98892R;

    /* renamed from: S */
    public boolean f98893S;

    public PullToRefreshAdapterViewBase(Context context) {
        super(context);
        this.f98893S = true;
        ((AbsListView) this.f98917j).setOnScrollListener(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshAdapterViewBase$a */
    public static /* synthetic */ class C25850a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98894a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f98894a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98894a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: V */
    public static FrameLayout.LayoutParams m105620V(ViewGroup.LayoutParams lp2) {
        if (lp2 == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(lp2);
        if (lp2 instanceof LinearLayout.LayoutParams) {
            layoutParams.gravity = ((LinearLayout.LayoutParams) lp2).gravity;
            return layoutParams;
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    private boolean getShowIndicatorInternal() {
        return this.f98892R && mo105655g();
    }

    /* renamed from: W */
    public final boolean m105627W() {
        View childAt;
        Adapter adapter = ((AbsListView) this.f98917j).getAdapter();
        if (adapter != null && !adapter.isEmpty()) {
            return ((AbsListView) this.f98917j).getFirstVisiblePosition() <= 1 && (childAt = ((AbsListView) this.f98917j).getChildAt(0)) != null && childAt.getTop() >= ((AbsListView) this.f98917j).getTop();
        }
        C6335d.m22919d().mo22905d("PullToRefresh", "isFirstItemVisible. Empty View.");
        return true;
    }

    /* renamed from: X */
    public final boolean m105628X() {
        Adapter adapter = ((AbsListView) this.f98917j).getAdapter();
        if (adapter == null || adapter.isEmpty()) {
            C6335d.m22919d().mo22905d("PullToRefresh", "isLastItemVisible. Empty View.");
            return true;
        }
        int count = ((AbsListView) this.f98917j).getCount();
        int lastVisiblePosition = ((AbsListView) this.f98917j).getLastVisiblePosition();
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isLastItemVisible. Last Item Position: ");
        sb2.append(count - 1);
        sb2.append(" Last Visible Pos: ");
        sb2.append(lastVisiblePosition);
        abstractC6346oM22919d.mo22905d("PullToRefresh", sb2.toString());
        if (lastVisiblePosition >= count - 2) {
            View childAt = ((AbsListView) this.f98917j).getChildAt(lastVisiblePosition - ((AbsListView) this.f98917j).getFirstVisiblePosition());
            if (childAt != null && childAt.getBottom() <= ((AbsListView) this.f98917j).getBottom()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Y */
    public final void m105629Y() {
        if (this.f98890P != null) {
            getRefreshableViewWrapper().removeView(this.f98890P);
            this.f98890P = null;
        }
        if (this.f98891Q != null) {
            getRefreshableViewWrapper().removeView(this.f98891Q);
            this.f98891Q = null;
        }
    }

    /* renamed from: Z */
    public final void m105630Z() {
        if (this.f98890P != null) {
            if (mo105652d() || !mo105633y()) {
                if (this.f98890P.m105708b()) {
                    this.f98890P.m105707a();
                }
            } else if (!this.f98890P.m105708b()) {
                this.f98890P.m105711e();
            }
        }
        if (this.f98891Q != null) {
            if (mo105652d() || !mo105632x()) {
                if (this.f98891Q.m105708b()) {
                    this.f98891Q.m105707a();
                }
            } else {
                if (this.f98891Q.m105708b()) {
                    return;
                }
                this.f98891Q.m105711e();
            }
        }
    }

    public boolean getShowIndicator() {
        return this.f98892R;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(final AbsListView view, final int state) {
        PullToRefreshBase.InterfaceC25855e interfaceC25855e;
        if (state == 0 && (interfaceC25855e = this.f98888N) != null && this.f98886L) {
            interfaceC25855e.m105673a();
        }
        AbsListView.OnScrollListener onScrollListener = this.f98887M;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, state);
        }
    }

    public void setAdapter(ListAdapter adapter) {
        ((AdapterView) this.f98917j).setAdapter(adapter);
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener listener) {
        ((AbsListView) this.f98917j).setOnItemClickListener(listener);
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.InterfaceC25855e listener) {
        this.f98888N = listener;
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener listener) {
        this.f98887M = listener;
    }

    public final void setScrollEmptyView(boolean doScroll) {
        this.f98893S = doScroll;
    }

    public void setShowIndicator(boolean showIndicator) {
        this.f98892R = showIndicator;
        if (getShowIndicatorInternal()) {
            m105626U();
        } else {
            m105629Y();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: t */
    public void mo105631t(TypedArray a11) {
        this.f98892R = a11.getBoolean(C25727R.styleable.PullToRefresh_ptrShowIndicator, !mo105659k());
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: B */
    public void mo105621B() {
        super.mo105621B();
        if (getShowIndicatorInternal()) {
            int i11 = C25850a.f98894a[getCurrentMode().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    this.f98890P.m105709c();
                    return;
                }
                return;
            }
            this.f98891Q.m105709c();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: C */
    public void mo105622C(boolean doScroll) {
        super.mo105622C(doScroll);
        if (getShowIndicatorInternal()) {
            m105630Z();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: D */
    public void mo105623D() {
        super.mo105623D();
        if (getShowIndicatorInternal()) {
            int i11 = C25850a.f98894a[getCurrentMode().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    this.f98890P.m105710d();
                    return;
                }
                return;
            }
            this.f98891Q.m105710d();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: E */
    public void mo105624E() {
        super.mo105624E();
        if (getShowIndicatorInternal()) {
            m105630Z();
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: T */
    public void mo105625T() {
        super.mo105625T();
        if (getShowIndicatorInternal()) {
            m105626U();
        } else {
            m105629Y();
        }
    }

    /* renamed from: U */
    public final void m105626U() {
        IndicatorLayout indicatorLayout;
        IndicatorLayout indicatorLayout2;
        PullToRefreshBase.Mode mode = getMode();
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        if (mode.showHeaderLoadingLayout() && this.f98890P == null) {
            this.f98890P = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_START);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = getResources().getDimensionPixelSize(C25727R.dimen.indicator_right_padding);
            layoutParams.gravity = 53;
            refreshableViewWrapper.addView(this.f98890P, layoutParams);
        } else if (!mode.showHeaderLoadingLayout() && (indicatorLayout = this.f98890P) != null) {
            refreshableViewWrapper.removeView(indicatorLayout);
            this.f98890P = null;
        }
        if (mode.showFooterLoadingLayout() && this.f98891Q == null) {
            this.f98891Q = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_END);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = getResources().getDimensionPixelSize(C25727R.dimen.indicator_right_padding);
            layoutParams2.gravity = 85;
            refreshableViewWrapper.addView(this.f98891Q, layoutParams2);
            return;
        }
        if (!mode.showFooterLoadingLayout() && (indicatorLayout2 = this.f98891Q) != null) {
            refreshableViewWrapper.removeView(indicatorLayout2);
            this.f98891Q = null;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(final AbsListView view, final int firstVisibleItem, final int visibleItemCount, final int totalItemCount) {
        boolean z11;
        C6335d.m22919d().mo22905d("PullToRefresh", "First Visible: " + firstVisibleItem + ". Visible Count: " + visibleItemCount + ". Total Items:" + totalItemCount);
        if (this.f98888N != null) {
            if (totalItemCount > 0 && firstVisibleItem + visibleItemCount >= totalItemCount - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f98886L = z11;
        }
        if (getShowIndicatorInternal()) {
            m105630Z();
        }
        AbsListView.OnScrollListener onScrollListener = this.f98887M;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
        View view = this.f98889O;
        if (view != null && !this.f98893S) {
            view.scrollTo(-l11, -t11);
        }
    }

    public final void setEmptyView(View newEmptyView) {
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        View view = this.f98889O;
        if (view != null) {
            refreshableViewWrapper.removeView(view);
        }
        if (newEmptyView != null) {
            newEmptyView.setClickable(true);
            ViewParent parent = newEmptyView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(newEmptyView);
            }
            FrameLayout.LayoutParams layoutParamsM105620V = m105620V(newEmptyView.getLayoutParams());
            if (layoutParamsM105620V != null) {
                refreshableViewWrapper.addView(newEmptyView, layoutParamsM105620V);
            } else {
                refreshableViewWrapper.addView(newEmptyView);
            }
        }
        T t11 = this.f98917j;
        if (t11 instanceof InterfaceC2812a) {
            ((InterfaceC2812a) t11).setEmptyViewInternal(newEmptyView);
        } else {
            ((AbsListView) t11).setEmptyView(newEmptyView);
        }
        this.f98889O = newEmptyView;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: x */
    public boolean mo105632x() {
        return m105628X();
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: y */
    public boolean mo105633y() {
        return m105627W();
    }

    public PullToRefreshAdapterViewBase(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f98893S = true;
        ((AbsListView) this.f98917j).setOnScrollListener(this);
    }

    public PullToRefreshAdapterViewBase(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        this.f98893S = true;
        ((AbsListView) this.f98917j).setOnScrollListener(this);
    }

    public PullToRefreshAdapterViewBase(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animStyle) {
        super(context, mode, animStyle);
        this.f98893S = true;
        ((AbsListView) this.f98917j).setOnScrollListener(this);
    }
}
