package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshView extends LinearLayout {

    /* renamed from: A */
    public static final int f100523A = 2;

    /* renamed from: B */
    public static final int f100524B = 3;

    /* renamed from: C */
    public static final int f100525C = 4;

    /* renamed from: D */
    public static final int f100526D = 0;

    /* renamed from: E */
    public static final int f100527E = 1;

    /* renamed from: z */
    public static final String f100528z = "PullToRefreshView";

    /* renamed from: a */
    public boolean f100529a;

    /* renamed from: b */
    public boolean f100530b;

    /* renamed from: c */
    public int f100531c;

    /* renamed from: d */
    public boolean f100532d;

    /* renamed from: e */
    public View f100533e;

    /* renamed from: f */
    public View f100534f;

    /* renamed from: g */
    public AdapterView<?> f100535g;

    /* renamed from: h */
    public ScrollView f100536h;

    /* renamed from: i */
    public int f100537i;

    /* renamed from: j */
    public int f100538j;

    /* renamed from: k */
    public ImageView f100539k;

    /* renamed from: l */
    public ImageView f100540l;

    /* renamed from: m */
    public TextView f100541m;

    /* renamed from: n */
    public TextView f100542n;

    /* renamed from: o */
    public TextView f100543o;

    /* renamed from: p */
    public ProgressBar f100544p;

    /* renamed from: q */
    public ProgressBar f100545q;

    /* renamed from: r */
    public LayoutInflater f100546r;

    /* renamed from: s */
    public int f100547s;

    /* renamed from: t */
    public int f100548t;

    /* renamed from: u */
    public int f100549u;

    /* renamed from: v */
    public RotateAnimation f100550v;

    /* renamed from: w */
    public RotateAnimation f100551w;

    /* renamed from: x */
    public InterfaceC26153a f100552x;

    /* renamed from: y */
    public InterfaceC26154b f100553y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshView$a */
    public interface InterfaceC26153a {
        /* renamed from: a */
        void m107147a(PullToRefreshView view);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshView$b */
    public interface InterfaceC26154b {
        /* renamed from: u7 */
        void mo51922u7(PullToRefreshView view);
    }

    public PullToRefreshView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100529a = false;
        this.f100530b = false;
        m107138h();
    }

    /* renamed from: e */
    public void m107135e() {
        this.f100548t = 4;
        setHeaderTopMargin(-(this.f100537i + this.f100538j));
        this.f100540l.setVisibility(8);
        this.f100540l.clearAnimation();
        this.f100540l.setImageDrawable(null);
        this.f100545q.setVisibility(0);
        this.f100542n.setText(C25727R.string.pull_to_refresh_refreshing_label);
        InterfaceC26153a interfaceC26153a = this.f100552x;
        if (interfaceC26153a != null) {
            interfaceC26153a.m107147a(this);
        }
    }

    /* renamed from: g */
    public final void m107137g() {
        this.f100547s = 4;
        setHeaderTopMargin(0);
        this.f100539k.setVisibility(8);
        this.f100539k.clearAnimation();
        this.f100539k.setImageDrawable(null);
        this.f100544p.setVisibility(0);
        this.f100541m.setText(C25727R.string.pull_to_refresh_refreshing_label);
        InterfaceC26154b interfaceC26154b = this.f100553y;
        if (interfaceC26154b != null) {
            interfaceC26154b.mo51922u7(this);
        }
    }

    private int getHeaderTopMargin() {
        return ((LinearLayout.LayoutParams) this.f100533e.getLayoutParams()).topMargin;
    }

    private void setHeaderTopMargin(int topMargin) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f100533e.getLayoutParams();
        layoutParams.topMargin = topMargin;
        this.f100533e.setLayoutParams(layoutParams);
        invalidate();
    }

    /* renamed from: a */
    public final void m107131a() {
        View viewInflate = this.f100546r.inflate(C25727R.layout.pull_to_refresh_footer, (ViewGroup) this, false);
        this.f100534f = viewInflate;
        this.f100540l = (ImageView) viewInflate.findViewById(C25727R.id.pull_to_load_image);
        this.f100542n = (TextView) this.f100534f.findViewById(C25727R.id.pull_to_load_text);
        this.f100545q = (ProgressBar) this.f100534f.findViewById(C25727R.id.pull_to_load_progress);
        m107143m(this.f100534f);
        this.f100538j = this.f100534f.getMeasuredHeight();
        addView(this.f100534f, new LinearLayout.LayoutParams(-1, this.f100538j));
    }

    /* renamed from: b */
    public final void m107132b() {
        View viewInflate = this.f100546r.inflate(C25727R.layout.pull_to_refresh_header, (ViewGroup) this, false);
        this.f100533e = viewInflate;
        this.f100539k = (ImageView) viewInflate.findViewById(C25727R.id.head_arrowImageView);
        this.f100541m = (TextView) this.f100533e.findViewById(C25727R.id.head_tipsTextView);
        this.f100543o = (TextView) this.f100533e.findViewById(C25727R.id.head_lastUpdatedTextView);
        this.f100544p = (ProgressBar) this.f100533e.findViewById(C25727R.id.head_progressBar);
        m107143m(this.f100533e);
        this.f100537i = this.f100533e.getMeasuredHeight();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.f100537i);
        layoutParams.topMargin = -this.f100537i;
        addView(this.f100533e, layoutParams);
    }

    /* renamed from: c */
    public final int m107133c(int deltaY) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f100533e.getLayoutParams();
        float f11 = layoutParams.topMargin + (deltaY * 0.3f);
        layoutParams.topMargin = (int) f11;
        this.f100533e.setLayoutParams(layoutParams);
        C6335d.m22919d().mo22907e(f100528z, "changingHeaderViewTopMargin = " + f11);
        requestLayout();
        invalidate();
        return layoutParams.topMargin;
    }

    /* renamed from: h */
    public final void m107138h() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f100550v = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f100550v.setDuration(250L);
        this.f100550v.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f100551w = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f100551w.setDuration(250L);
        this.f100551w.setFillAfter(true);
        this.f100546r = LayoutInflater.from(getContext());
        m107132b();
    }

    /* renamed from: j */
    public boolean m107140j() {
        return this.f100529a;
    }

    /* renamed from: k */
    public boolean m107141k() {
        return this.f100530b;
    }

    /* renamed from: l */
    public final boolean m107142l(int deltaY) {
        if (this.f100547s != 4 && this.f100548t != 4) {
            AdapterView<?> adapterView = this.f100535g;
            if (adapterView != null) {
                if (deltaY > 0) {
                    View childAt = adapterView.getChildAt(0);
                    if (childAt == null) {
                        return false;
                    }
                    if (this.f100535g.getFirstVisiblePosition() == 0 && childAt.getTop() == 0) {
                        this.f100549u = 1;
                        return true;
                    }
                    int top2 = childAt.getTop();
                    int paddingTop = this.f100535g.getPaddingTop();
                    if (this.f100535g.getFirstVisiblePosition() == 0 && Math.abs(top2 - paddingTop) <= 8) {
                        this.f100549u = 1;
                        return true;
                    }
                } else if (deltaY < 0) {
                    View childAt2 = adapterView.getChildAt(adapterView.getChildCount() - 1);
                    if (childAt2 == null) {
                        return false;
                    }
                    if (childAt2.getBottom() <= getHeight() && this.f100535g.getLastVisiblePosition() == this.f100535g.getCount() - 1) {
                        this.f100549u = 0;
                        return true;
                    }
                }
            }
            ScrollView scrollView = this.f100536h;
            if (scrollView != null) {
                View childAt3 = scrollView.getChildAt(0);
                if (deltaY > 0 && this.f100536h.getScrollY() == 0) {
                    this.f100549u = 1;
                    return true;
                }
                if (deltaY < 0 && childAt3.getMeasuredHeight() <= getHeight() + this.f100536h.getScrollY()) {
                    this.f100549u = 0;
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public void m107144n() {
        setHeaderTopMargin(-this.f100537i);
        this.f100540l.setVisibility(0);
        this.f100542n.setText(C25727R.string.loading_more);
        this.f100545q.setVisibility(8);
        this.f100548t = 2;
    }

    /* renamed from: o */
    public void m107145o() {
        setHeaderTopMargin(-this.f100537i);
        this.f100539k.setVisibility(0);
        this.f100539k.setImageResource(C25727R.drawable.ic_pulltorefresh_arrow);
        this.f100541m.setText(C25727R.string.pull_to_refresh_pull_label);
        this.f100544p.setVisibility(8);
        this.f100543o.setText("上次更新  " + new Date().toLocaleString());
        this.f100547s = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f100532d) {
            return true;
        }
        int rawY = (int) event.getRawY();
        int action = event.getAction();
        if (action == 1) {
            int headerTopMargin = getHeaderTopMargin();
            int i11 = this.f100549u;
            if (i11 == 1) {
                if (headerTopMargin < 0) {
                    setHeaderTopMargin(-this.f100537i);
                } else if (this.f100530b) {
                    m107137g();
                }
            } else if (i11 == 0) {
                int iAbs = Math.abs(headerTopMargin);
                int i12 = this.f100537i;
                if (iAbs < this.f100538j + i12) {
                    setHeaderTopMargin(-i12);
                } else if (this.f100529a) {
                    m107135e();
                }
            }
        } else if (action == 2) {
            int i13 = rawY - this.f100531c;
            int i14 = this.f100549u;
            if (i14 == 1) {
                C6335d.m22919d().mo22909i(f100528z, " pull down!parent view move!");
                if (this.f100530b) {
                    m107136f(i13);
                }
            } else if (i14 == 0) {
                C6335d.m22919d().mo22909i(f100528z, "pull up!parent view move!");
                if (this.f100529a) {
                    m107134d(i13);
                }
            }
            this.f100531c = rawY;
        } else if (action == 3) {
        }
        return super.onTouchEvent(event);
    }

    public void setFootViewAuto(boolean isFootViewAuto) {
        this.f100529a = isFootViewAuto;
    }

    public void setHeadViewAuto(boolean isHeadViewAuto) {
        this.f100530b = isHeadViewAuto;
    }

    public void setLastUpdated(CharSequence lastUpdated) {
        if (lastUpdated == null) {
            this.f100543o.setVisibility(8);
        } else {
            this.f100543o.setVisibility(0);
            this.f100543o.setText(lastUpdated);
        }
    }

    public void setOnFooterRefreshListener(InterfaceC26153a footerRefreshListener) {
        this.f100552x = footerRefreshListener;
    }

    public void setOnHeaderRefreshListener(InterfaceC26154b headerRefreshListener) {
        this.f100553y = headerRefreshListener;
    }

    /* renamed from: d */
    public final void m107134d(int deltaY) {
        int iM107133c = m107133c(deltaY);
        if (Math.abs(iM107133c) >= this.f100537i + this.f100538j && this.f100548t != 3) {
            this.f100542n.setText(C25727R.string.pull_to_refresh_release_label);
            this.f100540l.clearAnimation();
            this.f100540l.startAnimation(this.f100550v);
            this.f100548t = 3;
            return;
        }
        if (Math.abs(iM107133c) < this.f100537i + this.f100538j) {
            this.f100540l.clearAnimation();
            this.f100540l.startAnimation(this.f100550v);
            this.f100542n.setText(C25727R.string.pull_to_refresh_pull_label);
            this.f100548t = 2;
        }
    }

    /* renamed from: f */
    public final void m107136f(int deltaY) {
        int iM107133c = m107133c(deltaY);
        if (iM107133c >= 0 && this.f100547s != 3) {
            this.f100541m.setText(C25727R.string.pull_to_refresh_release_label);
            this.f100543o.setVisibility(0);
            this.f100539k.startAnimation(this.f100550v);
            this.f100547s = 3;
            return;
        }
        if (iM107133c < 0 && iM107133c > (-this.f100537i)) {
            this.f100539k.clearAnimation();
            this.f100539k.startAnimation(this.f100550v);
            this.f100541m.setText(C25727R.string.pull_to_refresh_pull_label);
            this.f100547s = 2;
        }
    }

    /* renamed from: i */
    public final void m107139i() {
        int childCount = getChildCount();
        if (childCount >= 3) {
            for (int i11 = 0; i11 < childCount - 1; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof AdapterView) {
                    this.f100535g = (AdapterView) childAt;
                }
                if (childAt instanceof ScrollView) {
                    this.f100536h = (ScrollView) childAt;
                }
            }
            if (this.f100535g == null && this.f100536h == null) {
                throw new IllegalArgumentException("must contain a AdapterView or ScrollView in this layout!");
            }
            return;
        }
        throw new IllegalArgumentException("this layout must contain 3 child views,and AdapterView or ScrollView must in the second position!");
    }

    /* renamed from: m */
    public final void m107143m(View child) {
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

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m107131a();
        m107139i();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        int rawY = (int) e11.getRawY();
        int action = e11.getAction();
        if (action != 0) {
            if (action == 2 && m107142l(rawY - this.f100531c)) {
                return true;
            }
            return false;
        }
        this.f100531c = rawY;
        return false;
    }

    /* renamed from: p */
    public void m107146p(CharSequence lastUpdated) {
        setLastUpdated(lastUpdated);
        m107145o();
    }

    public PullToRefreshView(Context context) {
        super(context);
        this.f100529a = false;
        this.f100530b = false;
        m107138h();
    }
}
