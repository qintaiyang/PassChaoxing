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
public class PullToRefreshAndLoadExpandableListView extends PullToRefreshExpandableListView {

    /* renamed from: A */
    public View f100396A;

    /* renamed from: B */
    public int f100397B;

    /* renamed from: C */
    public int f100398C;

    /* renamed from: D */
    public int f100399D;

    /* renamed from: E */
    public boolean f100400E;

    /* renamed from: F */
    public boolean f100401F;

    /* renamed from: G */
    public InterfaceC26139b f100402G;

    /* renamed from: H */
    public TextView f100403H;

    /* renamed from: I */
    public Handler f100404I;

    /* renamed from: J */
    public View f100405J;

    /* renamed from: K */
    public int f100406K;

    /* renamed from: z */
    public View f100407z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshAndLoadExpandableListView$a */
    public class RunnableC26138a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC26138a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PullToRefreshAndLoadExpandableListView.this.f100401F && !PullToRefreshAndLoadExpandableListView.this.f100400E && PullToRefreshAndLoadExpandableListView.this.f100402G != null && PullToRefreshAndLoadExpandableListView.this.getCount() - PullToRefreshAndLoadExpandableListView.this.getLastVisiblePosition() < 5) {
                PullToRefreshAndLoadExpandableListView.this.f100400E = true;
                PullToRefreshAndLoadExpandableListView.this.f100402G.mo99122a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshAndLoadExpandableListView$b */
    public interface InterfaceC26139b {
        /* renamed from: a */
        void mo99122a();
    }

    public PullToRefreshAndLoadExpandableListView(Context context) {
        this(context, null);
    }

    /* renamed from: t */
    public void m107061t() {
        m107062u(false, null);
    }

    /* renamed from: u */
    public void m107062u(boolean isTip4AllPagesLoaded, String tipStr) {
        this.f100400E = false;
        if (!isTip4AllPagesLoaded || getChildCount() >= getCount() || getChildCount() == 0 || getChildCount() == getHeaderViewsCount() + getFooterViewsCount()) {
            this.f100407z.setVisibility(8);
        } else {
            this.f100407z.setVisibility(0);
            this.f100396A.setVisibility(8);
            if (!C26117w.m106867s(tipStr)) {
                this.f100403H.setText(tipStr);
            } else if (this.f100401F) {
                this.f100403H.setText(C25727R.string.loading);
            } else {
                this.f100403H.setText(getContext().getString(C25727R.string.list_end));
            }
        }
        this.f100404I.postDelayed(new RunnableC26138a(), 300L);
    }

    public PullToRefreshAndLoadExpandableListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100404I = new Handler();
        m107057p();
    }

    public InterfaceC26139b getLoadNextPageListener() {
        return this.f100402G;
    }

    /* renamed from: j */
    public void m107055j(boolean isByPage) {
        if (!isByPage) {
            removeFooterView(this.f100407z);
            setFooterDividersEnabled(true);
        } else {
            if (getFooterViewsCount() == 0) {
                addFooterView(this.f100407z);
            }
            setFooterDividersEnabled(false);
        }
    }

    /* renamed from: o */
    public void m107056o() {
        this.f100405J.setVisibility(8);
    }

    /* renamed from: q */
    public boolean m107058q() {
        return this.f100397B > this.f100399D;
    }

    /* renamed from: r */
    public boolean m107059r() {
        return this.f100401F;
    }

    /* renamed from: s */
    public boolean m107060s() {
        return this.f100400E;
    }

    public void setHasMoreData(boolean isHasMoreData) {
        this.f100401F = isHasMoreData;
    }

    public void setLoadNextPageListener(InterfaceC26139b loadNextPageListener) {
        this.f100402G = loadNextPageListener;
    }

    public void setThemeMode(int mode) {
        TextView textView;
        if (this.f100407z == null || (textView = this.f100403H) == null) {
            return;
        }
        textView.setTextColor(C26118x.m106876b(getContext(), C25727R.color.CommentTextColor, mode));
        this.f100405J.setBackgroundResource(C26118x.m106879e(getContext(), C25727R.color.background, mode));
        setTopTextColor(C26118x.m106876b(getContext(), C25727R.color.CommentTextColor, mode));
    }

    @Override // com.fanzhou.widget.PullToRefreshExpandableListView, android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        super.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        this.f100398C = firstVisibleItem + visibleItemCount;
        this.f100399D = visibleItemCount;
        this.f100397B = totalItemCount;
    }

    @Override // com.fanzhou.widget.PullToRefreshExpandableListView, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        super.onScrollStateChanged(view, scrollState);
        if (this.f100397B == this.f100398C && scrollState == 0 && this.f100401F && !this.f100400E) {
            this.f100400E = true;
            this.f100407z.setVisibility(0);
            InterfaceC26139b interfaceC26139b = this.f100402G;
            if (interfaceC26139b != null) {
                interfaceC26139b.mo99122a();
            }
        }
    }

    /* renamed from: p */
    public final void m107057p() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.listview_footer_common, (ViewGroup) null);
        this.f100407z = viewInflate;
        this.f100405J = viewInflate.findViewById(C25727R.id.rlWaitMore);
        this.f100396A = this.f100407z.findViewById(C25727R.id.head_progressBar);
        this.f100403H = (TextView) this.f100407z.findViewById(C25727R.id.tv_loading);
        m107055j(true);
    }

    public PullToRefreshAndLoadExpandableListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100404I = new Handler();
        m107057p();
    }
}
