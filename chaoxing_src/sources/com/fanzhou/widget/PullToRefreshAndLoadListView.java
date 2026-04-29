package com.fanzhou.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26118x;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshAndLoadListView extends PullToRefreshListView {

    /* renamed from: B */
    public View f100408B;

    /* renamed from: C */
    public View f100409C;

    /* renamed from: D */
    public int f100410D;

    /* renamed from: E */
    public int f100411E;

    /* renamed from: F */
    public int f100412F;

    /* renamed from: G */
    public boolean f100413G;

    /* renamed from: H */
    public boolean f100414H;

    /* renamed from: I */
    public InterfaceC26141b f100415I;

    /* renamed from: J */
    public TextView f100416J;

    /* renamed from: K */
    public Handler f100417K;

    /* renamed from: L */
    public View f100418L;

    /* renamed from: M */
    public int f100419M;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshAndLoadListView$a */
    public class RunnableC26140a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC26140a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PullToRefreshAndLoadListView.this.f100414H && !PullToRefreshAndLoadListView.this.f100413G && PullToRefreshAndLoadListView.this.f100415I != null && PullToRefreshAndLoadListView.this.getCount() - PullToRefreshAndLoadListView.this.getLastVisiblePosition() < 5) {
                PullToRefreshAndLoadListView.this.f100413G = true;
                PullToRefreshAndLoadListView.this.f100415I.mo34648a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshAndLoadListView$b */
    public interface InterfaceC26141b {
        /* renamed from: a */
        void mo34648a();
    }

    public PullToRefreshAndLoadListView(Context context) {
        super(context);
        this.f100417K = new Handler();
        m107069t();
    }

    /* renamed from: y */
    public void m107074y() {
        m107075z(false, null);
    }

    /* renamed from: z */
    public void m107075z(boolean isTip4AllPagesLoaded, String tipStr) {
        this.f100413G = false;
        if (!isTip4AllPagesLoaded || getChildCount() >= getCount() || getChildCount() == 0) {
            this.f100418L.setVisibility(8);
        } else {
            this.f100418L.setVisibility(0);
            this.f100409C.setVisibility(8);
            if (!C26117w.m106867s(tipStr)) {
                this.f100416J.setText(tipStr);
            } else if (this.f100414H) {
                this.f100416J.setText(C25727R.string.listview_loading);
            } else {
                this.f100416J.setText(getContext().getString(C25727R.string.list_end));
            }
        }
        this.f100417K.postDelayed(new RunnableC26140a(), 300L);
    }

    /* renamed from: A */
    public void m107067A() {
        removeFooterView(this.f100408B);
    }

    public InterfaceC26141b getLoadNextPageListener() {
        return this.f100415I;
    }

    /* renamed from: s */
    public void m107068s() {
        removeFooterView(this.f100408B);
        addFooterView(this.f100408B);
        setFooterDividersEnabled(false);
    }

    public void setFooterBackground(int color) {
        this.f100408B.setBackgroundColor(color);
    }

    public void setFooterPaddingBottom(int dp2) {
        this.f100418L.setPadding(0, 0, 0, dp2);
    }

    public void setHasMoreData(boolean isHasMoreData) {
        this.f100414H = isHasMoreData;
    }

    public void setLoadNextPageListener(InterfaceC26141b loadNextPageListener) {
        this.f100415I = loadNextPageListener;
    }

    public void setLoadingNextPage(boolean loadingNextPage) {
        this.f100413G = loadingNextPage;
    }

    public void setRlWaitMoreVisibility(int visibility) {
        View view = this.f100418L;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setThemeMode(int mode) {
        TextView textView;
        if (this.f100408B == null || (textView = this.f100416J) == null) {
            return;
        }
        textView.setTextColor(C26118x.m106876b(getContext(), C25727R.color.CommentTextColor3, mode));
        this.f100418L.setBackgroundResource(C26118x.m106879e(getContext(), C25727R.color.background, mode));
        setTopTextColor(C26118x.m106876b(getContext(), C25727R.color.CommentTextColor, mode));
    }

    /* renamed from: u */
    public boolean m107070u() {
        return this.f100410D > this.f100412F;
    }

    /* renamed from: v */
    public boolean m107071v() {
        return this.f100414H;
    }

    /* renamed from: w */
    public boolean m107072w() {
        return this.f100413G;
    }

    /* renamed from: x */
    public void m107073x(boolean isByPage) {
        if (!isByPage) {
            removeFooterView(this.f100408B);
            setFooterDividersEnabled(true);
        } else {
            if (getFooterViewsCount() == 0) {
                addFooterView(this.f100408B);
            }
            setFooterDividersEnabled(false);
        }
    }

    @Override // com.fanzhou.widget.PullToRefreshListView, android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        super.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        this.f100411E = firstVisibleItem + visibleItemCount;
        this.f100412F = visibleItemCount;
        this.f100410D = totalItemCount;
    }

    @Override // com.fanzhou.widget.PullToRefreshListView, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        super.onScrollStateChanged(view, scrollState);
        if (this.f100410D == this.f100411E && scrollState == 0 && this.f100414H && !this.f100413G) {
            this.f100413G = true;
            this.f100418L.setVisibility(0);
            InterfaceC26141b interfaceC26141b = this.f100415I;
            if (interfaceC26141b != null) {
                interfaceC26141b.mo34648a();
            }
        }
    }

    /* renamed from: t */
    public final void m107069t() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.listview_footer_common, (ViewGroup) null);
        this.f100408B = viewInflate;
        this.f100418L = viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f100409C = this.f100408B.findViewById(C25727R.id.head_progressBar);
        this.f100416J = (TextView) this.f100408B.findViewById(C25727R.id.tv_loading);
        m107073x(true);
        this.f100418L.setVisibility(8);
    }

    public PullToRefreshAndLoadListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100417K = new Handler();
        m107069t();
    }

    public PullToRefreshAndLoadListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100417K = new Handler();
        m107069t();
    }
}
