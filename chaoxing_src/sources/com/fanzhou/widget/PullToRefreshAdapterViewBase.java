package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.fanzhou.widget.PullToRefreshBase;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {

    /* renamed from: A */
    public AbsListView.OnScrollListener f100389A;

    /* renamed from: B */
    public PullToRefreshBase.InterfaceC26142a f100390B;

    /* renamed from: C */
    public View f100391C;

    /* renamed from: D */
    public FrameLayout f100392D;

    /* renamed from: E */
    public ImageView f100393E;

    /* renamed from: z */
    public int f100394z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshAdapterViewBase$a */
    public class ViewOnClickListenerC26137a implements View.OnClickListener {
        public ViewOnClickListenerC26137a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            T t11 = PullToRefreshAdapterViewBase.this.f100437j;
            if (t11 instanceof ListView) {
                ((ListView) t11).setSelection(0);
            } else if (t11 instanceof GridView) {
                ((GridView) t11).setSelection(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public PullToRefreshAdapterViewBase(Context context) {
        super(context);
        this.f100394z = -1;
        ((AbsListView) this.f100437j).setOnScrollListener(this);
    }

    @Override // android.view.View
    public abstract ContextMenu.ContextMenuInfo getContextMenuInfo();

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(final AbsListView view, final int firstVisibleItem, final int visibleItemCount, final int totalItemCount) {
        PullToRefreshBase.InterfaceC26142a interfaceC26142a = this.f100390B;
        if (interfaceC26142a != null && visibleItemCount > 0 && firstVisibleItem + visibleItemCount == totalItemCount && firstVisibleItem != this.f100394z) {
            this.f100394z = firstVisibleItem;
            interfaceC26142a.m107089a();
        }
        AbsListView.OnScrollListener onScrollListener = this.f100389A;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(final AbsListView view, final int scrollState) {
        AbsListView.OnScrollListener onScrollListener = this.f100389A;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, scrollState);
        }
    }

    @Override // com.fanzhou.widget.PullToRefreshBase
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo107045a(Context context, T refreshableView) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f100392D = frameLayout;
        frameLayout.addView(refreshableView, -1, -1);
        addView(this.f100392D, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    /* renamed from: r */
    public final boolean m107049r() {
        View childAt;
        if (((AbsListView) this.f100437j).getCount() == 0) {
            return true;
        }
        return ((AbsListView) this.f100437j).getFirstVisiblePosition() == 0 && (childAt = ((AbsListView) this.f100437j).getChildAt(0)) != null && childAt.getTop() >= ((AbsListView) this.f100437j).getTop();
    }

    /* renamed from: s */
    public final boolean m107050s() {
        int count = ((AbsListView) this.f100437j).getCount();
        int lastVisiblePosition = ((AbsListView) this.f100437j).getLastVisiblePosition();
        if (count == 0) {
            return true;
        }
        if (lastVisiblePosition == count - 1) {
            View childAt = ((AbsListView) this.f100437j).getChildAt(lastVisiblePosition - ((AbsListView) this.f100437j).getFirstVisiblePosition());
            if (childAt != null && childAt.getBottom() <= ((AbsListView) this.f100437j).getBottom()) {
                return true;
            }
        }
        return false;
    }

    public void setBackToTopView(ImageView mTopImageView) {
        this.f100393E = mTopImageView;
        mTopImageView.setOnClickListener(new ViewOnClickListenerC26137a());
    }

    public final void setEmptyView(View newEmptyView) {
        View view = this.f100391C;
        if (view != null) {
            this.f100392D.removeView(view);
        }
        if (newEmptyView != null) {
            ViewParent parent = newEmptyView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(newEmptyView);
            }
            this.f100392D.addView(newEmptyView, -1, -1);
        }
        T t11 = this.f100437j;
        if (t11 instanceof InterfaceC26165a) {
            ((InterfaceC26165a) t11).setEmptyViewInternal(newEmptyView);
        } else {
            ((AbsListView) t11).setEmptyView(newEmptyView);
        }
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.InterfaceC26142a listener) {
        this.f100390B = listener;
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener listener) {
        this.f100389A = listener;
    }

    @Override // com.fanzhou.widget.PullToRefreshBase
    /* renamed from: h */
    public boolean mo107046h() {
        return m107049r();
    }

    @Override // com.fanzhou.widget.PullToRefreshBase
    /* renamed from: i */
    public boolean mo107047i() {
        return m107050s();
    }

    public PullToRefreshAdapterViewBase(Context context, int mode) {
        super(context, mode);
        this.f100394z = -1;
        ((AbsListView) this.f100437j).setOnScrollListener(this);
    }

    public PullToRefreshAdapterViewBase(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100394z = -1;
        ((AbsListView) this.f100437j).setOnScrollListener(this);
    }
}
