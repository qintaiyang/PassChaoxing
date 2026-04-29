package com.fanzhou.refresh;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import aw.InterfaceC2812a;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.internal.LoadingLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshListView extends PullToRefreshAdapterViewBase<ListView> {

    /* renamed from: T */
    public LoadingLayout f98943T;

    /* renamed from: U */
    public LoadingLayout f98944U;

    /* renamed from: V */
    public FrameLayout f98945V;

    /* renamed from: W */
    public boolean f98946W;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class InternalListView extends ListView implements InterfaceC2812a {

        /* renamed from: a */
        public boolean f98947a;

        public InternalListView(Context context, AttributeSet attrs) {
            super(context, attrs);
            this.f98947a = false;
        }

        @Override // android.widget.AdapterView
        public void setAdapter(ListAdapter adapter) {
            if (PullToRefreshListView.this.f98945V != null && !this.f98947a) {
                addFooterView(PullToRefreshListView.this.f98945V, null, false);
                this.f98947a = true;
            }
            super.setAdapter(adapter);
        }

        @Override // android.widget.AdapterView, aw.InterfaceC2812a
        public void setEmptyView(View emptyView) {
            PullToRefreshListView.this.setEmptyView(emptyView);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
            } catch (IndexOutOfBoundsException e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent ev2) {
            try {
                return super.dispatchTouchEvent(ev2);
            } catch (IndexOutOfBoundsException e11) {
                e11.printStackTrace();
                return false;
            }
        }

        @Override // aw.InterfaceC2812a
        public void setEmptyViewInternal(View emptyView) {
            super.setEmptyView(emptyView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.fanzhou.refresh.PullToRefreshListView$b */
    public final class C25866b extends InternalListView {
        public C25866b(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.view.View
        public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
            boolean zOverScrollBy = super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            C25875d.m105692d(PullToRefreshListView.this, deltaX, scrollX, deltaY, scrollY, isTouchEvent);
            return zOverScrollBy;
        }
    }

    public PullToRefreshListView(Context context) {
        super(context);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshListView$a */
    public static /* synthetic */ class C25865a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98949a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f98949a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.MANUAL_REFRESH_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98949a[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f98949a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PullToRefreshListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshAdapterViewBase, com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: C */
    public void mo105622C(final boolean doScroll) {
        LoadingLayout footerLayout;
        int count;
        int scrollY;
        LoadingLayout loadingLayout;
        LoadingLayout loadingLayout2;
        ListAdapter adapter = ((ListView) this.f98917j).getAdapter();
        if (!this.f98946W || !getShowViewWhileRefreshing() || adapter == null || adapter.isEmpty()) {
            super.mo105622C(doScroll);
            return;
        }
        super.mo105622C(false);
        int i11 = C25865a.f98949a[getCurrentMode().ordinal()];
        if (i11 == 1 || i11 == 2) {
            footerLayout = getFooterLayout();
            LoadingLayout loadingLayout3 = this.f98944U;
            LoadingLayout loadingLayout4 = this.f98943T;
            count = ((ListView) this.f98917j).getCount() - 1;
            scrollY = getScrollY() - getFooterSize();
            loadingLayout = loadingLayout3;
            loadingLayout2 = loadingLayout4;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.f98943T;
            loadingLayout2 = this.f98944U;
            scrollY = getScrollY() + getHeaderSize();
            count = 0;
        }
        footerLayout.m105717k();
        footerLayout.m105712a();
        loadingLayout2.setVisibility(8);
        loadingLayout.setVisibility(0);
        loadingLayout.m105715g();
        if (doScroll) {
            m105667s();
            setHeaderScroll(scrollY);
            ((ListView) this.f98917j).setSelection(count);
            m105646N(0);
        }
    }

    @Override // com.fanzhou.refresh.PullToRefreshAdapterViewBase, com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: E */
    public void mo105624E() {
        LoadingLayout footerLayout;
        LoadingLayout loadingLayout;
        int i11;
        if (!this.f98946W) {
            super.mo105624E();
            return;
        }
        int i12 = C25865a.f98949a[getCurrentMode().ordinal()];
        int i13 = 1;
        if (i12 == 1 || i12 == 2) {
            footerLayout = getFooterLayout();
            loadingLayout = this.f98944U;
            int count = ((ListView) this.f98917j).getCount() - 1;
            int footerSize = getFooterSize();
            i13 = Math.abs(((ListView) this.f98917j).getLastVisiblePosition() - count) <= 1 ? 1 : 0;
            i = count;
            i11 = footerSize;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.f98943T;
            i11 = -getHeaderSize();
            if (Math.abs(((ListView) this.f98917j).getFirstVisiblePosition()) > 1) {
                i13 = 0;
            }
        }
        if (loadingLayout.getVisibility() == 0) {
            footerLayout.m105718m();
            loadingLayout.setVisibility(8);
            if (i13 != 0 && getState() != PullToRefreshBase.State.MANUAL_REFRESHING) {
                ((ListView) this.f98917j).setSelection(i);
                setHeaderScroll(i11);
            }
        }
        super.mo105624E();
    }

    /* renamed from: b0 */
    public ListView m105680b0(Context context, AttributeSet attrs) {
        return new C25866b(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    public PullToRefreshListView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public ListView mo105666r(Context context, AttributeSet attrs, int viewType) {
        ListView listViewM105680b0 = m105680b0(context, attrs);
        listViewM105680b0.setId(R.id.list);
        return listViewM105680b0;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: q */
    public C25874c mo105665q(final boolean includeStart, final boolean includeEnd) {
        C25874c c25874cMo105665q = super.mo105665q(includeStart, includeEnd);
        if (this.f98946W) {
            PullToRefreshBase.Mode mode = getMode();
            if (includeStart && mode.showHeaderLoadingLayout()) {
                c25874cMo105665q.m105688a(this.f98943T);
            }
            if (includeEnd && mode.showFooterLoadingLayout()) {
                c25874cMo105665q.m105688a(this.f98944U);
            }
        }
        return c25874cMo105665q;
    }

    @Override // com.fanzhou.refresh.PullToRefreshAdapterViewBase, com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: t */
    public void mo105631t(TypedArray a11) {
        super.mo105631t(a11);
        boolean z11 = a11.getBoolean(C25727R.styleable.PullToRefresh_ptrListViewExtrasEnabled, true);
        this.f98946W = z11;
        if (z11) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 1);
            FrameLayout frameLayout = new FrameLayout(getContext());
            LoadingLayout loadingLayoutM105664p = m105664p(getContext(), PullToRefreshBase.Mode.PULL_FROM_START, a11);
            this.f98943T = loadingLayoutM105664p;
            loadingLayoutM105664p.setVisibility(8);
            frameLayout.addView(this.f98943T, layoutParams);
            ((ListView) this.f98917j).addHeaderView(frameLayout, null, false);
            this.f98945V = new FrameLayout(getContext());
            LoadingLayout loadingLayoutM105664p2 = m105664p(getContext(), PullToRefreshBase.Mode.PULL_FROM_END, a11);
            this.f98944U = loadingLayoutM105664p2;
            loadingLayoutM105664p2.setVisibility(8);
            this.f98945V.addView(this.f98944U, layoutParams);
            if (!a11.hasValue(C25727R.styleable.PullToRefresh_ptrScrollingWhileRefreshingEnabled)) {
                setScrollingWhileRefreshingEnabled(true);
            }
        }
    }

    public PullToRefreshListView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle style) {
        super(context, mode, style);
    }
}
