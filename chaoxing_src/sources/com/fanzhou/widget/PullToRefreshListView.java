package com.fanzhou.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Scroller;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshListView extends ListView implements AbsListView.OnScrollListener {

    /* renamed from: A */
    public static final int f100496A = 3;

    /* renamed from: v */
    public static final String f100497v = "PullToRefreshListView";

    /* renamed from: w */
    public static final int f100498w = 0;

    /* renamed from: x */
    public static final int f100499x = 1;

    /* renamed from: y */
    public static final int f100500y = 2;

    /* renamed from: z */
    public static final int f100501z = 3;

    /* renamed from: a */
    public LayoutInflater f100502a;

    /* renamed from: b */
    public View f100503b;

    /* renamed from: c */
    public TextView f100504c;

    /* renamed from: d */
    public TextView f100505d;

    /* renamed from: e */
    public ImageView f100506e;

    /* renamed from: f */
    public ProgressBar f100507f;

    /* renamed from: g */
    public RotateAnimation f100508g;

    /* renamed from: h */
    public RotateAnimation f100509h;

    /* renamed from: i */
    public boolean f100510i;

    /* renamed from: j */
    public int f100511j;

    /* renamed from: k */
    public int f100512k;

    /* renamed from: l */
    public int f100513l;

    /* renamed from: m */
    public int f100514m;

    /* renamed from: n */
    public int f100515n;

    /* renamed from: o */
    public boolean f100516o;

    /* renamed from: p */
    public InterfaceC26152c f100517p;

    /* renamed from: q */
    public AbsListView.OnScrollListener f100518q;

    /* renamed from: r */
    public boolean f100519r;

    /* renamed from: s */
    public Scroller f100520s;

    /* renamed from: t */
    public int f100521t;

    /* renamed from: u */
    public Handler f100522u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshListView$a */
    public class RunnableC26150a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC26150a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PullToRefreshListView.this.m107130n();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshListView$b */
    public class RunnableC26151b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC26151b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PullToRefreshListView.this.m107129m();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshListView$c */
    public interface InterfaceC26152c {
        void onRefresh();
    }

    public PullToRefreshListView(Context context) {
        super(context);
        this.f100521t = 600;
        this.f100522u = new Handler();
        mo107121e(context);
    }

    /* renamed from: m */
    public final void m107129m() {
        this.f100515n = 2;
        m107120d();
        m107124h();
    }

    /* renamed from: c */
    public void mo107119c() {
        addHeaderView(this.f100503b, null, true);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f100520s.computeScrollOffset()) {
            this.f100503b.setPadding(0, this.f100520s.getCurrY() - this.f100512k, 0, 0);
            postInvalidate();
        }
        super.computeScroll();
    }

    /* renamed from: d */
    public void m107120d() {
        int i11 = this.f100515n;
        if (i11 == 0) {
            this.f100506e.setVisibility(0);
            this.f100507f.setVisibility(8);
            this.f100504c.setVisibility(0);
            this.f100506e.clearAnimation();
            this.f100506e.startAnimation(this.f100508g);
            this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_release_label2));
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，松开刷新");
            return;
        }
        if (i11 == 1) {
            this.f100506e.setImageResource(C25727R.drawable.icon_refresh);
            this.f100507f.setVisibility(8);
            this.f100504c.setVisibility(0);
            this.f100506e.clearAnimation();
            this.f100506e.setVisibility(0);
            if (this.f100516o) {
                this.f100516o = false;
                this.f100506e.clearAnimation();
                this.f100506e.startAnimation(this.f100509h);
                this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            } else {
                this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            }
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，下拉刷新");
            return;
        }
        if (i11 == 2) {
            this.f100503b.setPadding(0, 0, 0, 0);
            this.f100507f.setVisibility(0);
            this.f100506e.clearAnimation();
            this.f100506e.setVisibility(8);
            this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_refreshing_label2));
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态,正在刷新...");
            return;
        }
        if (i11 != 3) {
            return;
        }
        this.f100503b.setPadding(0, this.f100512k * (-1), 0, 0);
        this.f100507f.setVisibility(8);
        this.f100506e.clearAnimation();
        this.f100506e.setImageResource(C25727R.drawable.refresh_completed);
        this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
        C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，done");
    }

    /* renamed from: f */
    public boolean m107122f() {
        return this.f100515n == 2;
    }

    public int getFirstItemIndex() {
        return this.f100514m;
    }

    public int getRefreshState() {
        return this.f100515n;
    }

    /* renamed from: h */
    public final void m107124h() {
        InterfaceC26152c interfaceC26152c = this.f100517p;
        if (interfaceC26152c != null) {
            interfaceC26152c.onRefresh();
        }
    }

    /* renamed from: i */
    public void m107125i() {
        int i11 = this.f100515n;
        if (i11 != 3) {
            if (i11 != 2 || this.f100520s.computeScrollOffset()) {
                m107130n();
                return;
            }
            Scroller scroller = this.f100520s;
            int i12 = this.f100512k;
            scroller.startScroll(0, i12, 0, -i12, this.f100521t);
            postInvalidate();
            this.f100522u.postDelayed(new RunnableC26150a(), this.f100521t);
        }
    }

    /* renamed from: j */
    public void mo107126j() {
        int i11 = this.f100515n;
        if (i11 != 2) {
            if (i11 == 1) {
                this.f100515n = 3;
                m107120d();
                C6335d.m22919d().mo22905d("PullToRefreshListView", "由下拉刷新状态，到done状态");
            }
            if (this.f100515n == 0) {
                this.f100515n = 2;
                m107120d();
                m107124h();
                C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态，到done状态");
            }
        }
        this.f100510i = false;
        this.f100516o = false;
    }

    /* renamed from: k */
    public void m107127k() {
        if (this.f100515n != 3 || this.f100520s.computeScrollOffset()) {
            return;
        }
        this.f100507f.setVisibility(0);
        this.f100506e.clearAnimation();
        this.f100506e.setVisibility(8);
        this.f100504c.setText(getContext().getString(C25727R.string.pull_to_refresh_refreshing_label2));
        this.f100520s.startScroll(0, 0, 0, this.f100512k, this.f100521t);
        postInvalidate();
        this.f100522u.postDelayed(new RunnableC26151b(), this.f100521t);
    }

    /* renamed from: l */
    public void mo107128l(int left, int top2, int right, int bottom) {
        this.f100503b.setPadding(left, top2, right, bottom);
    }

    /* renamed from: n */
    public final void m107130n() {
        if (this.f100515n != 3) {
            this.f100515n = 3;
            this.f100505d.setText("最近更新:" + new Date().toLocaleString());
            m107120d();
            invalidateViews();
            setSelection(0);
        }
    }

    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        this.f100514m = firstVisibleItem;
        AbsListView.OnScrollListener onScrollListener = this.f100518q;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    public void onScrollStateChanged(AbsListView view, int scrollState) {
        AbsListView.OnScrollListener onScrollListener = this.f100518q;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, scrollState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f100519r) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    mo107126j();
                } else if (action == 2) {
                    int y11 = (int) event.getY();
                    if (!this.f100510i && this.f100514m == 0) {
                        C6335d.m22919d().mo22905d("PullToRefreshListView", "在move时候记录下位置");
                        this.f100510i = true;
                        this.f100513l = y11;
                    }
                    int i11 = this.f100515n;
                    if (i11 != 2 && this.f100510i) {
                        if (i11 == 0) {
                            setSelection(0);
                            int i12 = this.f100513l;
                            if ((y11 - i12) / 3 < this.f100512k && y11 - i12 > 0) {
                                this.f100515n = 1;
                                m107120d();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态转变到下拉刷新状态");
                            } else if (y11 - i12 <= 0) {
                                this.f100515n = 3;
                                m107120d();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态转变到done状态");
                            }
                        }
                        if (this.f100515n == 1) {
                            setSelection(0);
                            int i13 = this.f100513l;
                            if ((y11 - i13) / 3 >= this.f100512k) {
                                this.f100515n = 0;
                                this.f100516o = true;
                                m107120d();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由done或者下拉刷新状态转变到松开刷新");
                            } else if (y11 - i13 <= 0) {
                                this.f100515n = 3;
                                m107120d();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由DOne或者下拉刷新状态转变到done状态");
                            }
                        }
                        if (this.f100515n == 3 && y11 - this.f100513l > 0) {
                            this.f100515n = 1;
                            m107120d();
                        }
                        int i14 = this.f100515n;
                        if (i14 == 1 || i14 == 0) {
                            mo107128l(0, ((y11 - this.f100513l) / 3) - this.f100512k, 0, 0);
                        }
                    }
                } else if (action == 3) {
                }
            } else if (this.f100514m == 0 && !this.f100510i) {
                this.f100510i = true;
                this.f100513l = (int) event.getY();
                C6335d.m22919d().mo22905d("PullToRefreshListView", "在down时候记录当前位置‘");
            }
        }
        try {
            return super.onTouchEvent(event);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public void setAdapter(BaseAdapter adapter) {
        this.f100505d.setText("最近更新:" + new Date().toLocaleString());
        super.setAdapter((ListAdapter) adapter);
    }

    public void setCanRefresh(boolean canRefresh) {
        this.f100519r = canRefresh;
    }

    public void setOnRefreshListener(InterfaceC26152c refreshListener) {
        this.f100517p = refreshListener;
        this.f100519r = true;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener l11) {
        this.f100518q = l11;
    }

    public void setTopTextColor(int id2) {
        this.f100504c.setTextColor(id2);
    }

    /* renamed from: e */
    public void mo107121e(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f100502a = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.pull_to_refresh_header1, (ViewGroup) null);
        this.f100503b = viewInflate;
        this.f100506e = (ImageView) viewInflate.findViewById(C25727R.id.head_arrowImageView);
        this.f100507f = (ProgressBar) this.f100503b.findViewById(C25727R.id.head_progressBar);
        this.f100504c = (TextView) this.f100503b.findViewById(C25727R.id.head_tipsTextView);
        this.f100505d = (TextView) this.f100503b.findViewById(C25727R.id.head_lastUpdatedTextView);
        m107123g(this.f100503b);
        this.f100512k = this.f100503b.getMeasuredHeight();
        this.f100511j = this.f100503b.getMeasuredWidth();
        this.f100503b.setPadding(0, this.f100512k * (-1), 0, 0);
        this.f100503b.invalidate();
        C6335d.m22919d().mo22905d("PullToRefreshListView", "sizewidth:" + this.f100511j + " height:" + this.f100512k);
        setHeaderDividersEnabled(false);
        super.setOnScrollListener(this);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
        this.f100508g = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f100508g.setDuration(250L);
        this.f100508g.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f100509h = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f100509h.setDuration(200L);
        this.f100509h.setFillAfter(true);
        this.f100515n = 3;
        this.f100519r = false;
        this.f100520s = new Scroller(getContext());
    }

    /* renamed from: g */
    public void m107123g(View child) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        child.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    public PullToRefreshListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100521t = 600;
        this.f100522u = new Handler();
        mo107121e(context);
    }

    public PullToRefreshListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100521t = 600;
        this.f100522u = new Handler();
        mo107121e(context);
    }
}
