package com.toofifi.mobile.component.view.sticky;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class StickyListView extends ListView {

    /* renamed from: a */
    public final Rect f116759a;

    /* renamed from: b */
    public final PointF f116760b;

    /* renamed from: c */
    public int f116761c;

    /* renamed from: d */
    public View f116762d;

    /* renamed from: e */
    public MotionEvent f116763e;

    /* renamed from: f */
    public GradientDrawable f116764f;

    /* renamed from: g */
    public int f116765g;

    /* renamed from: h */
    public int f116766h;

    /* renamed from: i */
    public AbsListView.OnScrollListener f116767i;

    /* renamed from: j */
    public C30594d f116768j;

    /* renamed from: k */
    public C30594d f116769k;

    /* renamed from: l */
    public int f116770l;

    /* renamed from: m */
    public final AbsListView.OnScrollListener f116771m;

    /* renamed from: n */
    public final DataSetObserver f116772n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.sticky.StickyListView$a */
    public class C30591a implements AbsListView.OnScrollListener {
        public C30591a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            AbsListView.OnScrollListener onScrollListener = StickyListView.this.f116767i;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i11, i12, i13);
            }
            ListAdapter adapter = StickyListView.this.getAdapter();
            if (adapter == null || i12 == 0) {
                return;
            }
            if (!StickyListView.m124148f(adapter, adapter.getItemViewType(i11))) {
                int iM124149a = StickyListView.this.m124149a(i11);
                if (iM124149a > -1) {
                    StickyListView.this.m124151c(iM124149a, i11, i12);
                    return;
                }
            } else if (StickyListView.this.getChildAt(0).getTop() != StickyListView.this.getPaddingTop()) {
                StickyListView.this.m124151c(i11, i11, i12);
                return;
            }
            StickyListView.this.m124154g();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            AbsListView.OnScrollListener onScrollListener = StickyListView.this.f116767i;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.sticky.StickyListView$b */
    public class C30592b extends DataSetObserver {
        public C30592b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            StickyListView.this.m124156i();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            StickyListView.this.m124156i();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.view.sticky.StickyListView$c */
    public class RunnableC30593c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30593c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            StickyListView.this.m124156i();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.sticky.StickyListView$d */
    public static class C30594d {

        /* renamed from: a */
        public View f116776a;

        /* renamed from: b */
        public int f116777b;

        /* renamed from: c */
        public long f116778c;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.view.sticky.StickyListView$e */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC30595e extends ListAdapter {
        /* renamed from: a */
        boolean mo5011a(int i11);
    }

    public StickyListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116759a = new Rect();
        this.f116760b = new PointF();
        this.f116771m = new C30591a();
        this.f116772n = new C30592b();
        m124155h();
    }

    /* renamed from: b */
    public final void m124150b() {
        this.f116762d = null;
        MotionEvent motionEvent = this.f116763e;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f116763e = null;
        }
    }

    /* renamed from: c */
    public void m124151c(int i11, int i12, int i13) {
        int i14;
        if (i13 < 2) {
            m124154g();
            return;
        }
        C30594d c30594d = this.f116769k;
        if (c30594d != null && c30594d.f116777b != i11) {
            m124154g();
        }
        if (this.f116769k == null) {
            C30594d c30594d2 = this.f116768j;
            this.f116768j = null;
            if (c30594d2 == null) {
                c30594d2 = new C30594d();
            }
            View view = getAdapter().getView(i11, c30594d2.f116776a, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int mode = View.MeasureSpec.getMode(layoutParams.height);
            int size = View.MeasureSpec.getSize(layoutParams.height);
            if (mode == 0) {
                mode = 1073741824;
            }
            int height = (getHeight() - getListPaddingTop()) - getListPaddingBottom();
            if (size > height) {
                size = height;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((getWidth() - getListPaddingLeft()) - getListPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            this.f116770l = 0;
            c30594d2.f116776a = view;
            c30594d2.f116777b = i11;
            c30594d2.f116778c = getAdapter().getItemId(i11);
            this.f116769k = c30594d2;
        }
        int i15 = i11 + 1;
        if (i15 < getCount()) {
            int i16 = i13 - (i15 - i12);
            ListAdapter adapter = getAdapter();
            int count = adapter.getCount();
            if (getLastVisiblePosition() < count) {
                if (i15 + i16 >= count) {
                    i16 = count - i15;
                }
                for (int i17 = 0; i17 < i16; i17++) {
                    i14 = i15 + i17;
                    if (m124148f(adapter, adapter.getItemViewType(i14))) {
                        break;
                    }
                }
                i14 = -1;
            } else {
                i14 = -1;
            }
            if (i14 <= -1) {
                this.f116770l = 0;
                this.f116765g = Integer.MAX_VALUE;
                return;
            }
            View childAt = getChildAt(i14 - i12);
            int bottom = this.f116769k.f116776a.getBottom() + getPaddingTop();
            if (childAt != null) {
                this.f116765g = childAt.getTop() - bottom;
            }
            int i18 = this.f116765g;
            if (i18 < 0) {
                this.f116770l = i18;
            } else {
                this.f116770l = 0;
            }
        }
    }

    public StickyListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116759a = new Rect();
        this.f116760b = new PointF();
        this.f116771m = new C30591a();
        this.f116772n = new C30592b();
        m124155h();
    }

    /* renamed from: f */
    public static boolean m124148f(ListAdapter listAdapter, int i11) {
        if (listAdapter instanceof HeaderViewListAdapter) {
            listAdapter = ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        }
        return ((InterfaceC30595e) listAdapter).mo5011a(i11);
    }

    /* renamed from: d */
    public void m124152d(boolean z11) {
        int i11;
        if (z11) {
            if (this.f116764f != null) {
                return;
            }
            this.f116764f = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ffa0a0a0"), Color.parseColor("#50a0a0a0"), Color.parseColor("#00a0a0a0")});
            i11 = (int) (getResources().getDisplayMetrics().density * 8.0f);
        } else {
            if (this.f116764f == null) {
                return;
            }
            this.f116764f = null;
            i11 = 0;
        }
        this.f116766h = i11;
    }

    /* renamed from: e */
    public final boolean m124153e(View view, float f11, float f12) {
        view.getHitRect(this.f116759a);
        Rect rect = this.f116759a;
        int i11 = rect.top;
        int i12 = this.f116770l;
        rect.top = i11 + i12;
        rect.bottom += i12 + getPaddingTop();
        this.f116759a.left += getPaddingLeft();
        this.f116759a.right -= getPaddingRight();
        return this.f116759a.contains((int) f11, (int) f12);
    }

    /* renamed from: g */
    public void m124154g() {
        C30594d c30594d = this.f116769k;
        if (c30594d != null) {
            this.f116768j = c30594d;
            this.f116769k = null;
        }
    }

    /* renamed from: h */
    public final void m124155h() {
        setOnScrollListener(this.f116771m);
        this.f116761c = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        m124152d(true);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null) {
            if (!(listAdapter instanceof InterfaceC30595e)) {
                throw new IllegalArgumentException("Does your adapter implement StickyListAdapter?");
            }
            if (listAdapter.getViewTypeCount() < 2) {
                throw new IllegalArgumentException("Does your adapter handle at least two types of views in getViewTypeCount() method: items and sections?");
            }
        }
        ListAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.unregisterDataSetObserver(this.f116772n);
        }
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f116772n);
        }
        if (adapter != listAdapter) {
            m124154g();
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (onScrollListener == this.f116771m) {
            super.setOnScrollListener(onScrollListener);
        } else {
            this.f116767i = onScrollListener;
        }
    }

    /* renamed from: a */
    public int m124149a(int i11) {
        ListAdapter adapter = getAdapter();
        if (i11 >= adapter.getCount()) {
            return -1;
        }
        if (adapter instanceof SectionIndexer) {
            SectionIndexer sectionIndexer = (SectionIndexer) adapter;
            int positionForSection = sectionIndexer.getPositionForSection(sectionIndexer.getSectionForPosition(i11));
            if (m124148f(adapter, adapter.getItemViewType(positionForSection))) {
                return positionForSection;
            }
        }
        while (i11 >= 0) {
            if (m124148f(adapter, adapter.getItemViewType(i11))) {
                return i11;
            }
            i11--;
        }
        return -1;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int iMin;
        super.dispatchDraw(canvas);
        if (this.f116769k != null) {
            int listPaddingLeft = getListPaddingLeft();
            int listPaddingTop = getListPaddingTop();
            View view = this.f116769k.f116776a;
            canvas.save();
            int height = view.getHeight();
            if (this.f116764f == null) {
                iMin = 0;
            } else {
                iMin = Math.min(this.f116766h, this.f116765g);
            }
            canvas.clipRect(listPaddingLeft, listPaddingTop, view.getWidth() + listPaddingLeft, height + iMin + listPaddingTop);
            canvas.translate(listPaddingLeft, listPaddingTop + this.f116770l);
            drawChild(canvas, this.f116769k.f116776a, getDrawingTime());
            GradientDrawable gradientDrawable = this.f116764f;
            if (gradientDrawable != null && this.f116765g > 0) {
                gradientDrawable.setBounds(this.f116769k.f116776a.getLeft(), this.f116769k.f116776a.getBottom(), this.f116769k.f116776a.getRight(), this.f116769k.f116776a.getBottom() + this.f116766h);
                this.f116764f.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AdapterView.OnItemClickListener onItemClickListener;
        C30594d c30594d;
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0 && this.f116762d == null && (c30594d = this.f116769k) != null && m124153e(c30594d.f116776a, x11, y11)) {
            this.f116762d = this.f116769k.f116776a;
            PointF pointF = this.f116760b;
            pointF.x = x11;
            pointF.y = y11;
            this.f116763e = MotionEvent.obtain(motionEvent);
        }
        View view = this.f116762d;
        if (view != null) {
            if (m124153e(view, x11, y11)) {
                this.f116762d.dispatchTouchEvent(motionEvent);
            }
            if (action == 1) {
                super.dispatchTouchEvent(motionEvent);
                if (this.f116769k != null && (onItemClickListener = getOnItemClickListener()) != null && getAdapter().isEnabled(this.f116769k.f116777b)) {
                    View view2 = this.f116769k.f116776a;
                    playSoundEffect(0);
                    if (view2 != null) {
                        view2.sendAccessibilityEvent(1);
                    }
                    C30594d c30594d2 = this.f116769k;
                    onItemClickListener.onItemClick(this, view2, c30594d2.f116777b, c30594d2.f116778c);
                }
            } else {
                if (action != 3) {
                    if (action == 2 && Math.abs(y11 - this.f116760b.y) > this.f116761c) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                        this.f116762d.dispatchTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                        super.dispatchTouchEvent(this.f116763e);
                        super.dispatchTouchEvent(motionEvent);
                    }
                }
                return true;
            }
            m124150b();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i */
    public void m124156i() {
        int firstVisiblePosition;
        int iM124149a;
        m124154g();
        ListAdapter adapter = getAdapter();
        if (adapter != null && adapter.getCount() > 0 && (iM124149a = m124149a((firstVisiblePosition = getFirstVisiblePosition()))) != -1) {
            m124151c(iM124149a, firstVisiblePosition, getLastVisiblePosition() - firstVisiblePosition);
        }
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f116769k != null && ((i13 - i11) - getPaddingLeft()) - getPaddingRight() != this.f116769k.f116776a.getWidth()) {
            m124156i();
        }
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new RunnableC30593c());
    }

    public void setShadowVisible(boolean z11) {
        m124152d(z11);
        C30594d c30594d = this.f116769k;
        if (c30594d != null) {
            View view = c30594d.f116776a;
            invalidate(view.getLeft(), view.getTop(), view.getRight(), view.getBottom() + this.f116766h);
        }
    }
}
