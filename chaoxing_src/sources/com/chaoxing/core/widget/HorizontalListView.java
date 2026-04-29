package com.chaoxing.core.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HorizontalListView extends AdapterView<ListAdapter> {

    /* renamed from: a */
    public boolean f21155a;

    /* renamed from: b */
    public ListAdapter f21156b;

    /* renamed from: c */
    public int f21157c;

    /* renamed from: d */
    public int f21158d;

    /* renamed from: e */
    public int f21159e;

    /* renamed from: f */
    public int f21160f;

    /* renamed from: g */
    public int f21161g;

    /* renamed from: h */
    public int f21162h;

    /* renamed from: i */
    public Scroller f21163i;

    /* renamed from: j */
    public GestureDetector f21164j;

    /* renamed from: k */
    public Queue<View> f21165k;

    /* renamed from: l */
    public AdapterView.OnItemSelectedListener f21166l;

    /* renamed from: m */
    public AdapterView.OnItemClickListener f21167m;

    /* renamed from: n */
    public AdapterView.OnItemLongClickListener f21168n;

    /* renamed from: o */
    public boolean f21169o;

    /* renamed from: p */
    public DataSetObserver f21170p;

    /* renamed from: q */
    public GestureDetector.OnGestureListener f21171q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.HorizontalListView$a */
    public class C6805a extends DataSetObserver {
        public C6805a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            synchronized (HorizontalListView.this) {
                HorizontalListView.this.f21169o = true;
            }
            HorizontalListView.this.invalidate();
            HorizontalListView.this.requestLayout();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            HorizontalListView.this.m24931p();
            HorizontalListView.this.invalidate();
            HorizontalListView.this.requestLayout();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.HorizontalListView$b */
    public class RunnableC6806b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6806b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HorizontalListView.this.requestLayout();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.HorizontalListView$c */
    public class C6807c extends GestureDetector.SimpleOnGestureListener {
        public C6807c() {
        }

        /* renamed from: a */
        public final boolean m24933a(MotionEvent e11, View child) {
            Rect rect = new Rect();
            int[] iArr = new int[2];
            child.getLocationOnScreen(iArr);
            int i11 = iArr[0];
            int width = child.getWidth() + i11;
            int i12 = iArr[1];
            rect.set(i11, i12, width, child.getHeight() + i12);
            return rect.contains((int) e11.getRawX(), (int) e11.getRawY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            int childCount = HorizontalListView.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = HorizontalListView.this.getChildAt(i11);
                if (m24933a(e11, childAt)) {
                    if (HorizontalListView.this.f21168n != null) {
                        AdapterView.OnItemLongClickListener onItemLongClickListener = HorizontalListView.this.f21168n;
                        HorizontalListView horizontalListView = HorizontalListView.this;
                        int i12 = horizontalListView.f21157c + 1 + i11;
                        HorizontalListView horizontalListView2 = HorizontalListView.this;
                        onItemLongClickListener.onItemLongClick(horizontalListView, childAt, i12, horizontalListView2.f21156b.getItemId(horizontalListView2.f21157c + 1 + i11));
                        return;
                    }
                    return;
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            C6335d.m22919d().mo22909i("lkl", "ondown@@@@@@");
            return HorizontalListView.this.m24927l(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            C6335d.m22919d().mo22909i("lkl", "onFling@@@@@@");
            return HorizontalListView.this.m24928m(e12, e22, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            HorizontalListView horizontalListView;
            C6335d.m22919d().mo22909i("lkl", "onscroll@@@@@@");
            synchronized (HorizontalListView.this) {
                horizontalListView = HorizontalListView.this;
                horizontalListView.f21160f += (int) distanceX;
            }
            horizontalListView.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            C6335d.m22919d().mo22909i("lkl", "onSingletapConfrimed@@@@@@");
            int i11 = 0;
            while (true) {
                if (i11 >= HorizontalListView.this.getChildCount()) {
                    break;
                }
                View childAt = HorizontalListView.this.getChildAt(i11);
                if (m24933a(e11, childAt)) {
                    if (HorizontalListView.this.f21167m != null) {
                        AdapterView.OnItemClickListener onItemClickListener = HorizontalListView.this.f21167m;
                        HorizontalListView horizontalListView = HorizontalListView.this;
                        int i12 = horizontalListView.f21157c + 1 + i11;
                        HorizontalListView horizontalListView2 = HorizontalListView.this;
                        onItemClickListener.onItemClick(horizontalListView, childAt, i12, horizontalListView2.f21156b.getItemId(horizontalListView2.f21157c + 1 + i11));
                    }
                    if (HorizontalListView.this.f21166l != null) {
                        AdapterView.OnItemSelectedListener onItemSelectedListener = HorizontalListView.this.f21166l;
                        HorizontalListView horizontalListView3 = HorizontalListView.this;
                        int i13 = horizontalListView3.f21157c + 1 + i11;
                        HorizontalListView horizontalListView4 = HorizontalListView.this;
                        onItemSelectedListener.onItemSelected(horizontalListView3, childAt, i13, horizontalListView4.f21156b.getItemId(horizontalListView4.f21157c + 1 + i11));
                    }
                } else {
                    i11++;
                }
            }
            return true;
        }
    }

    public HorizontalListView(Context context) {
        super(context);
        this.f21155a = true;
        this.f21157c = -1;
        this.f21158d = 0;
        this.f21161g = Integer.MAX_VALUE;
        this.f21162h = 0;
        this.f21165k = new LinkedList();
        this.f21169o = false;
        this.f21170p = new C6805a();
        this.f21171q = new C6807c();
        m24926k();
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    /* renamed from: k */
    public final synchronized void m24926k() {
        this.f21157c = -1;
        this.f21158d = 0;
        this.f21162h = 0;
        this.f21159e = 0;
        this.f21160f = 0;
        this.f21161g = Integer.MAX_VALUE;
        this.f21163i = new Scroller(getContext());
        this.f21164j = new GestureDetector(getContext(), this.f21171q);
    }

    /* renamed from: m */
    public boolean m24928m(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        synchronized (this) {
            this.f21163i.fling(this.f21160f, 0, (int) (-velocityX), 0, 0, this.f21161g, 0, 0);
        }
        requestLayout();
        return true;
    }

    /* renamed from: o */
    public final void m24930o(final int dx2) {
        View childAt = getChildAt(0);
        while (childAt != null && childAt.getRight() + dx2 <= 0) {
            this.f21162h += childAt.getMeasuredWidth();
            this.f21165k.offer(childAt);
            removeViewInLayout(childAt);
            this.f21157c++;
            childAt = getChildAt(0);
        }
        View childAt2 = getChildAt(getChildCount() - 1);
        while (childAt2 != null && childAt2.getLeft() + dx2 >= getWidth()) {
            this.f21165k.offer(childAt2);
            removeViewInLayout(childAt2);
            this.f21158d--;
            childAt2 = getChildAt(getChildCount() - 1);
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public synchronized void onLayout(boolean changed, int left, int top2, int right, int bottom) throws Throwable {
        try {
            try {
                super.onLayout(changed, left, top2, right, bottom);
                if (this.f21156b == null) {
                    return;
                }
                if (this.f21169o) {
                    int i11 = this.f21159e;
                    m24926k();
                    removeAllViewsInLayout();
                    this.f21160f = i11;
                    this.f21169o = false;
                }
                if (this.f21163i.computeScrollOffset()) {
                    this.f21160f = this.f21163i.getCurrX();
                }
                if (this.f21160f <= 0) {
                    this.f21160f = 0;
                    this.f21163i.forceFinished(true);
                }
                int i12 = this.f21160f;
                int i13 = this.f21161g;
                if (i12 >= i13) {
                    this.f21160f = i13;
                    this.f21163i.forceFinished(true);
                }
                int i14 = this.f21159e - this.f21160f;
                m24930o(i14);
                m24923h(i14);
                m24929n(i14);
                this.f21159e = this.f21160f;
                if (!this.f21163i.isFinished()) {
                    post(new RunnableC6806b());
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* renamed from: p */
    public final synchronized void m24931p() {
        m24926k();
        removeAllViewsInLayout();
        requestLayout();
    }

    /* renamed from: q */
    public synchronized void m24932q(int x11) {
        Scroller scroller = this.f21163i;
        int i11 = this.f21160f;
        scroller.startScroll(i11, 0, x11 - i11, 0);
        requestLayout();
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f21156b;
    }

    /* renamed from: i */
    public final void m24924i(int leftEdge, final int dx2) {
        int i11;
        while (leftEdge + dx2 > 0 && (i11 = this.f21157c) >= 0) {
            View view = this.f21156b.getView(i11, this.f21165k.poll(), this);
            m24922g(view, 0);
            leftEdge -= view.getMeasuredWidth();
            this.f21157c--;
            this.f21162h -= view.getMeasuredWidth();
        }
    }

    /* renamed from: j */
    public final void m24925j(int rightEdge, final int dx2) {
        while (rightEdge + dx2 < getWidth() && this.f21158d < this.f21156b.getCount()) {
            View view = this.f21156b.getView(this.f21158d, this.f21165k.poll(), this);
            m24922g(view, -1);
            rightEdge += view.getMeasuredWidth();
            if (this.f21158d == this.f21156b.getCount() - 1) {
                this.f21161g = (this.f21159e + rightEdge) - getWidth();
            }
            if (this.f21161g < 0) {
                this.f21161g = 0;
            }
            this.f21158d++;
        }
    }

    /* renamed from: l */
    public boolean m24927l(MotionEvent e11) {
        this.f21163i.forceFinished(true);
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        ListAdapter listAdapter = this.f21156b;
        if (listAdapter != null) {
            listAdapter.unregisterDataSetObserver(this.f21170p);
        }
        this.f21156b = adapter;
        adapter.registerDataSetObserver(this.f21170p);
        m24931p();
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener listener) {
        this.f21167m = listener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener listener) {
        this.f21168n = listener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener listener) {
        this.f21166l = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        return this.f21164j.onTouchEvent(ev2) | super.dispatchTouchEvent(ev2);
    }

    /* renamed from: g */
    public final void m24922g(final View child, int viewPos) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        addViewInLayout(child, viewPos, layoutParams, true);
        child.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
    }

    /* renamed from: h */
    public final void m24923h(final int dx2) {
        int right;
        View childAt = getChildAt(getChildCount() - 1);
        int left = 0;
        if (childAt != null) {
            right = childAt.getRight();
        } else {
            right = 0;
        }
        m24925j(right, dx2);
        View childAt2 = getChildAt(0);
        if (childAt2 != null) {
            left = childAt2.getLeft();
        }
        m24924i(left, dx2);
    }

    /* renamed from: n */
    public final void m24929n(final int dx2) {
        if (getChildCount() > 0) {
            int paddingRight = this.f21162h + dx2;
            this.f21162h = paddingRight;
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                int measuredWidth = childAt.getMeasuredWidth();
                childAt.layout(paddingRight, 0, paddingRight + measuredWidth, childAt.getMeasuredHeight());
                paddingRight += measuredWidth + childAt.getPaddingRight();
            }
        }
    }

    public HorizontalListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f21155a = true;
        this.f21157c = -1;
        this.f21158d = 0;
        this.f21161g = Integer.MAX_VALUE;
        this.f21162h = 0;
        this.f21165k = new LinkedList();
        this.f21169o = false;
        this.f21170p = new C6805a();
        this.f21171q = new C6807c();
        m24926k();
    }

    @Override // android.widget.AdapterView
    public void setSelection(int position) {
    }
}
