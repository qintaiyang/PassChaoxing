package com.fanzhou.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshExpandableListView extends ExpandableListView implements AbsListView.OnScrollListener {

    /* renamed from: s */
    public static final String f100470s = "PullToRefreshListView";

    /* renamed from: t */
    public static final int f100471t = 0;

    /* renamed from: u */
    public static final int f100472u = 1;

    /* renamed from: v */
    public static final int f100473v = 2;

    /* renamed from: w */
    public static final int f100474w = 3;

    /* renamed from: x */
    public static final int f100475x = 4;

    /* renamed from: y */
    public static final int f100476y = 3;

    /* renamed from: a */
    public LayoutInflater f100477a;

    /* renamed from: b */
    public View f100478b;

    /* renamed from: c */
    public TextView f100479c;

    /* renamed from: d */
    public TextView f100480d;

    /* renamed from: e */
    public ImageView f100481e;

    /* renamed from: f */
    public ProgressBar f100482f;

    /* renamed from: g */
    public RotateAnimation f100483g;

    /* renamed from: h */
    public RotateAnimation f100484h;

    /* renamed from: i */
    public boolean f100485i;

    /* renamed from: j */
    public int f100486j;

    /* renamed from: k */
    public int f100487k;

    /* renamed from: l */
    public int f100488l;

    /* renamed from: m */
    public int f100489m;

    /* renamed from: n */
    public int f100490n;

    /* renamed from: o */
    public boolean f100491o;

    /* renamed from: p */
    public InterfaceC26148a f100492p;

    /* renamed from: q */
    public AbsListView.OnScrollListener f100493q;

    /* renamed from: r */
    public boolean f100494r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshExpandableListView$a */
    public interface InterfaceC26148a {
        void onRefresh();
    }

    public PullToRefreshExpandableListView(Context context) {
        super(context);
        m107109c(context);
    }

    /* renamed from: g */
    public void m107113g() {
        this.f100490n = 3;
        this.f100480d.setText("最近更新:" + new Date().toLocaleString());
        m107108b();
        invalidateViews();
        setSelection(0);
    }

    /* renamed from: h */
    public void m107114h() {
        this.f100490n = 2;
        m107108b();
        m107112f();
    }

    /* renamed from: i */
    public void m107115i() {
        this.f100490n = 2;
        m107108b();
    }

    /* renamed from: a */
    public void m107107a() {
        addHeaderView(this.f100478b, null, true);
    }

    /* renamed from: b */
    public final void m107108b() {
        int i11 = this.f100490n;
        if (i11 == 0) {
            this.f100481e.setVisibility(0);
            this.f100482f.setVisibility(8);
            this.f100479c.setVisibility(0);
            this.f100481e.clearAnimation();
            this.f100481e.startAnimation(this.f100483g);
            this.f100479c.setText(getContext().getString(C25727R.string.pull_to_refresh_release_label2));
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，松开刷新");
            return;
        }
        if (i11 == 1) {
            this.f100481e.setImageResource(C25727R.drawable.icon_refresh);
            this.f100482f.setVisibility(8);
            this.f100479c.setVisibility(0);
            this.f100481e.clearAnimation();
            this.f100481e.setVisibility(0);
            if (this.f100491o) {
                this.f100491o = false;
                this.f100481e.clearAnimation();
                this.f100481e.startAnimation(this.f100484h);
                this.f100479c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            } else {
                this.f100479c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            }
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，下拉刷新");
            return;
        }
        if (i11 == 2) {
            this.f100478b.setPadding(0, 0, 0, 0);
            this.f100482f.setVisibility(0);
            this.f100481e.clearAnimation();
            this.f100481e.setVisibility(8);
            this.f100479c.setText(getContext().getString(C25727R.string.pull_to_refresh_refreshing_label2));
            C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态,正在刷新...");
            return;
        }
        if (i11 != 3) {
            return;
        }
        this.f100478b.setPadding(0, this.f100487k * (-1), 0, 0);
        this.f100482f.setVisibility(8);
        this.f100481e.clearAnimation();
        this.f100481e.setImageResource(C25727R.drawable.refresh_completed);
        this.f100479c.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
        C6335d.m22919d().mo22905d("PullToRefreshListView", "当前状态，done");
    }

    /* renamed from: d */
    public boolean m107110d() {
        return this.f100490n == 2;
    }

    /* renamed from: f */
    public final void m107112f() {
        InterfaceC26148a interfaceC26148a = this.f100492p;
        if (interfaceC26148a != null) {
            interfaceC26148a.onRefresh();
        }
    }

    public int getFirstItemIndex() {
        return this.f100489m;
    }

    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        this.f100489m = firstVisibleItem;
        AbsListView.OnScrollListener onScrollListener = this.f100493q;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    public void onScrollStateChanged(AbsListView view, int scrollState) {
        AbsListView.OnScrollListener onScrollListener = this.f100493q;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, scrollState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f100494r) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    int i11 = this.f100490n;
                    if (i11 != 2 && i11 != 4) {
                        if (i11 == 1) {
                            this.f100490n = 3;
                            m107108b();
                            C6335d.m22919d().mo22905d("PullToRefreshListView", "由下拉刷新状态，到done状态");
                        }
                        if (this.f100490n == 0) {
                            this.f100490n = 2;
                            m107108b();
                            m107112f();
                            C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态，到done状态");
                        }
                    }
                    this.f100485i = false;
                    this.f100491o = false;
                } else if (action == 2) {
                    int y11 = (int) event.getY();
                    if (!this.f100485i && this.f100489m == 0) {
                        C6335d.m22919d().mo22905d("PullToRefreshListView", "在move时候记录下位置");
                        this.f100485i = true;
                        this.f100488l = y11;
                    }
                    int i12 = this.f100490n;
                    if (i12 != 2 && this.f100485i && i12 != 4) {
                        if (i12 == 0) {
                            setSelection(0);
                            int i13 = this.f100488l;
                            if ((y11 - i13) / 3 < this.f100487k && y11 - i13 > 0) {
                                this.f100490n = 1;
                                m107108b();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态转变到下拉刷新状态");
                            } else if (y11 - i13 <= 0) {
                                this.f100490n = 3;
                                m107108b();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由松开刷新状态转变到done状态");
                            }
                        }
                        if (this.f100490n == 1) {
                            setSelection(0);
                            int i14 = this.f100488l;
                            if ((y11 - i14) / 3 >= this.f100487k) {
                                this.f100490n = 0;
                                this.f100491o = true;
                                m107108b();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由done或者下拉刷新状态转变到松开刷新");
                            } else if (y11 - i14 <= 0) {
                                this.f100490n = 3;
                                m107108b();
                                C6335d.m22919d().mo22905d("PullToRefreshListView", "由DOne或者下拉刷新状态转变到done状态");
                            }
                        }
                        if (this.f100490n == 3 && y11 - this.f100488l > 0) {
                            this.f100490n = 1;
                            m107108b();
                        }
                        int i15 = this.f100490n;
                        if (i15 == 1 || i15 == 0) {
                            this.f100478b.setPadding(0, ((y11 - this.f100488l) / 3) - this.f100487k, 0, 0);
                        }
                    }
                } else if (action == 3) {
                }
            } else if (this.f100489m == 0 && !this.f100485i) {
                this.f100485i = true;
                this.f100488l = (int) event.getY();
                C6335d.m22919d().mo22905d("PullToRefreshListView", "在down时候记录当前位置‘");
            }
        }
        return super.onTouchEvent(event);
    }

    public void setAdapter(BaseAdapter adapter) {
        this.f100480d.setText("最近更新:" + new Date().toLocaleString());
        super.setAdapter((ListAdapter) adapter);
    }

    public void setOnRefreshListener(InterfaceC26148a refreshListener) {
        this.f100492p = refreshListener;
        this.f100494r = true;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener l11) {
        this.f100493q = l11;
    }

    public void setTopTextColor(int id2) {
        this.f100479c.setTextColor(id2);
    }

    public PullToRefreshExpandableListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m107109c(context);
    }

    /* renamed from: c */
    public final void m107109c(Context context) {
        setCacheColorHint(context.getResources().getColor(R.color.transparent));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f100477a = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.pull_to_refresh_header1, (ViewGroup) null);
        this.f100478b = viewInflate;
        this.f100481e = (ImageView) viewInflate.findViewById(C25727R.id.head_arrowImageView);
        this.f100482f = (ProgressBar) this.f100478b.findViewById(C25727R.id.head_progressBar);
        this.f100479c = (TextView) this.f100478b.findViewById(C25727R.id.head_tipsTextView);
        this.f100480d = (TextView) this.f100478b.findViewById(C25727R.id.head_lastUpdatedTextView);
        m107111e(this.f100478b);
        this.f100487k = this.f100478b.getMeasuredHeight();
        this.f100486j = this.f100478b.getMeasuredWidth();
        this.f100478b.setPadding(0, this.f100487k * (-1), 0, 0);
        this.f100478b.invalidate();
        C6335d.m22919d().mo22905d("PullToRefreshListView", "sizewidth:" + this.f100486j + " height:" + this.f100487k);
        setHeaderDividersEnabled(false);
        super.setOnScrollListener(this);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
        this.f100483g = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f100483g.setDuration(250L);
        this.f100483g.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f100484h = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f100484h.setDuration(200L);
        this.f100484h.setFillAfter(true);
        this.f100490n = 3;
        this.f100494r = false;
    }

    /* renamed from: e */
    public final void m107111e(View child) {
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

    public PullToRefreshExpandableListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m107109c(context);
    }
}
