package com.chaoxing.mobile.chat.widget;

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
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordListView extends ListView implements AbsListView.OnScrollListener {

    /* renamed from: A */
    public static final int f33741A = 2;

    /* renamed from: B */
    public static final int f33742B = 3;

    /* renamed from: C */
    public static final int f33743C = 4;

    /* renamed from: D */
    public static final int f33744D = 3;

    /* renamed from: x */
    public static final String f33745x = "ChatRecordListView";

    /* renamed from: y */
    public static final int f33746y = 0;

    /* renamed from: z */
    public static final int f33747z = 1;

    /* renamed from: a */
    public LayoutInflater f33748a;

    /* renamed from: b */
    public View f33749b;

    /* renamed from: c */
    public TextView f33750c;

    /* renamed from: d */
    public TextView f33751d;

    /* renamed from: e */
    public ImageView f33752e;

    /* renamed from: f */
    public ProgressBar f33753f;

    /* renamed from: g */
    public RotateAnimation f33754g;

    /* renamed from: h */
    public RotateAnimation f33755h;

    /* renamed from: i */
    public boolean f33756i;

    /* renamed from: j */
    public int f33757j;

    /* renamed from: k */
    public int f33758k;

    /* renamed from: l */
    public int f33759l;

    /* renamed from: m */
    public int f33760m;

    /* renamed from: n */
    public int f33761n;

    /* renamed from: o */
    public boolean f33762o;

    /* renamed from: p */
    public InterfaceC10091a f33763p;

    /* renamed from: q */
    public AbsListView.OnScrollListener f33764q;

    /* renamed from: r */
    public boolean f33765r;

    /* renamed from: s */
    public int f33766s;

    /* renamed from: t */
    public int f33767t;

    /* renamed from: u */
    public int f33768u;

    /* renamed from: v */
    public boolean f33769v;

    /* renamed from: w */
    public boolean f33770w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordListView$a */
    public interface InterfaceC10091a {
        void onRefresh();
    }

    public ChatRecordListView(Context context) {
        super(context);
        this.f33766s = 0;
        this.f33767t = 0;
        this.f33768u = 0;
        this.f33769v = false;
        this.f33770w = false;
        m38494c(context);
    }

    /* renamed from: j */
    public void m38501j() {
        this.f33761n = 3;
        this.f33751d.setText("最近更新:" + new Date().toLocaleString());
        m38493b();
        invalidateViews();
    }

    /* renamed from: k */
    public void m38502k() {
        this.f33761n = 2;
        m38493b();
        m38500i();
    }

    /* renamed from: a */
    public void m38492a() {
        addHeaderView(this.f33749b, null, true);
    }

    /* renamed from: b */
    public final void m38493b() {
        int i11 = this.f33761n;
        if (i11 == 0) {
            this.f33753f.setVisibility(0);
            return;
        }
        if (i11 == 1) {
            this.f33752e.setVisibility(8);
            this.f33753f.setVisibility(8);
            this.f33750c.setVisibility(8);
            if (!this.f33762o) {
                this.f33750c.setText("下拉刷新");
                return;
            } else {
                this.f33762o = false;
                this.f33750c.setText("下拉刷新");
                return;
            }
        }
        if (i11 == 2) {
            this.f33749b.setPadding(0, 0, 0, 0);
            this.f33753f.setVisibility(0);
        } else {
            if (i11 != 3) {
                return;
            }
            this.f33749b.setPadding(0, this.f33758k * (-1), 0, 0);
            this.f33753f.setVisibility(8);
            this.f33752e.clearAnimation();
            this.f33752e.setImageResource(C25727R.drawable.refresh_completed);
            this.f33750c.setText("下拉刷新");
        }
    }

    /* renamed from: c */
    public final void m38494c(Context context) {
        this.f33768u = (int) C6514d.m23592a(context, 30.0f);
        setCacheColorHint(context.getResources().getColor(R.color.transparent));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f33748a = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.pull_to_refresh_header1, (ViewGroup) null);
        this.f33749b = viewInflate;
        this.f33752e = (ImageView) viewInflate.findViewById(C25727R.id.head_arrowImageView);
        this.f33753f = (ProgressBar) this.f33749b.findViewById(C8207R.id.head_progressBar);
        this.f33750c = (TextView) this.f33749b.findViewById(C25727R.id.head_tipsTextView);
        this.f33751d = (TextView) this.f33749b.findViewById(C25727R.id.head_lastUpdatedTextView);
        m38499h(this.f33749b);
        this.f33758k = this.f33749b.getMeasuredHeight();
        this.f33757j = this.f33749b.getMeasuredWidth();
        this.f33749b.setPadding(0, this.f33758k * (-1), 0, 0);
        this.f33749b.invalidate();
        setHeaderDividersEnabled(false);
        super.setOnScrollListener(this);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
        this.f33754g = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f33754g.setDuration(250L);
        this.f33754g.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f33755h = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f33755h.setDuration(200L);
        this.f33755h.setFillAfter(true);
        this.f33761n = 3;
        this.f33765r = false;
        int height = C6515e.m23597b(C6515e.m23600e(context)).getHeight();
        this.f33766s = height;
        this.f33767t = height / 4;
        setTranscriptMode(1);
        View view = new View(getContext());
        view.setLayoutParams(new AbsListView.LayoutParams(1, 1));
        addFooterView(view);
    }

    /* renamed from: d */
    public boolean m38495d() {
        return this.f33769v;
    }

    /* renamed from: e */
    public boolean m38496e() {
        return this.f33770w;
    }

    /* renamed from: f */
    public boolean m38497f() {
        return this.f33761n == 2;
    }

    /* renamed from: i */
    public final void m38500i() {
        InterfaceC10091a interfaceC10091a = this.f33763p;
        if (interfaceC10091a != null) {
            interfaceC10091a.onRefresh();
        }
    }

    /* renamed from: l */
    public void m38503l() {
        this.f33749b.setPadding(0, 0, 0, 0);
        this.f33752e.setVisibility(8);
        this.f33750c.setVisibility(8);
        this.f33753f.setVisibility(0);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        this.f33760m = firstVisibleItem;
        AbsListView.OnScrollListener onScrollListener = this.f33764q;
        if (onScrollListener != null) {
            onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        AbsListView.OnScrollListener onScrollListener = this.f33764q;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(view, scrollState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f33765r) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    int i11 = this.f33761n;
                    if (i11 != 2 && i11 != 4) {
                        if (i11 == 1) {
                            this.f33761n = 3;
                            m38493b();
                        }
                        if (this.f33761n == 0) {
                            this.f33761n = 2;
                            m38493b();
                            m38500i();
                        }
                    }
                    this.f33756i = false;
                    this.f33762o = false;
                } else if (action == 2) {
                    int y11 = (int) event.getY();
                    if (!this.f33756i && this.f33760m == 0) {
                        this.f33756i = true;
                        this.f33759l = y11;
                    }
                    int i12 = this.f33761n;
                    if (i12 != 2 && this.f33756i && i12 != 4) {
                        if (i12 == 0) {
                            setSelection(0);
                            int i13 = this.f33759l;
                            if ((y11 - i13) / 3 < this.f33758k && y11 - i13 > 0) {
                                this.f33761n = 1;
                                m38493b();
                            } else if (y11 - i13 <= 0) {
                                this.f33761n = 3;
                                m38493b();
                            }
                        }
                        if (this.f33761n == 1) {
                            setSelection(0);
                            int i14 = this.f33759l;
                            if ((y11 - i14) / 3 >= this.f33758k) {
                                this.f33761n = 0;
                                this.f33762o = true;
                                m38493b();
                            } else if (y11 - i14 <= 0) {
                                this.f33761n = 3;
                                m38493b();
                            }
                        }
                        if (this.f33761n == 3 && y11 - this.f33759l > 0) {
                            this.f33761n = 1;
                            m38493b();
                        }
                        int i15 = this.f33761n;
                        if (i15 == 1 || i15 == 0) {
                            this.f33749b.setPadding(0, ((y11 - this.f33759l) / 3) - this.f33758k, 0, 0);
                        }
                    }
                } else if (action == 3) {
                }
            } else if (this.f33760m == 0 && !this.f33756i) {
                this.f33756i = true;
                this.f33759l = (int) event.getY();
            }
        }
        try {
            return super.onTouchEvent(event);
        } catch (Exception unused) {
            return false;
        }
    }

    public void setAdapter(BaseAdapter adapter) {
        this.f33751d.setText("最近更新:" + new Date().toLocaleString());
        super.setAdapter((ListAdapter) adapter);
    }

    public void setDisableSelection(boolean disableSelection) {
        this.f33769v = disableSelection;
    }

    public void setOnPause(boolean onPause) {
        this.f33770w = onPause;
    }

    public void setOnRefreshListener(InterfaceC10091a refreshListener) {
        this.f33763p = refreshListener;
        this.f33765r = true;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener l11) {
        this.f33764q = l11;
    }

    @Override // android.widget.ListView, android.widget.AdapterView
    public void setSelection(int position) {
        if (this.f33769v) {
            return;
        }
        super.setSelection(position);
    }

    @Override // android.widget.AbsListView
    public void setSelectionFromTop(int position, int y11) {
        if (this.f33769v) {
            return;
        }
        super.setSelectionFromTop(position, y11);
    }

    /* renamed from: g */
    public boolean m38498g() {
        if (getLastVisiblePosition() + 1 == getCount()) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final void m38499h(View child) {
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

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        int count;
        super.onSizeChanged(w11, h11, oldw, oldh);
        if (Math.abs(oldh - h11) >= this.f33768u && !this.f33770w && getAdapter() != null && (count = getAdapter().getCount()) > 0) {
            setSelection(count);
        }
    }

    public ChatRecordListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33766s = 0;
        this.f33767t = 0;
        this.f33768u = 0;
        this.f33769v = false;
        this.f33770w = false;
        m38494c(context);
    }

    public ChatRecordListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33766s = 0;
        this.f33767t = 0;
        this.f33768u = 0;
        this.f33769v = false;
        this.f33770w = false;
        m38494c(context);
    }
}
