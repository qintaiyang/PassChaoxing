package com.chaoxing.mobile.study.home.mainpage.view.horizontal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.C22346a;
import p1127ym.InterfaceC41668a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: A */
    public static final int f82335A = -1;

    /* renamed from: B */
    public static final String f82336B = "extra_position";

    /* renamed from: C */
    public static final int f82337C = 300;

    /* renamed from: D */
    public static final int f82338D = 2100;

    /* renamed from: E */
    public static final int f82339E = 1;

    /* renamed from: F */
    public static final float f82340F = 0.6f;

    /* renamed from: d */
    public int f82344d;

    /* renamed from: e */
    public int f82345e;

    /* renamed from: f */
    public int f82346f;

    /* renamed from: g */
    public int f82347g;

    /* renamed from: h */
    public int f82348h;

    /* renamed from: i */
    public int f82349i;

    /* renamed from: j */
    public int f82350j;

    /* renamed from: n */
    public C22346a.a f82354n;

    /* renamed from: o */
    public boolean f82355o;

    /* renamed from: p */
    public Context f82356p;

    /* renamed from: r */
    public int f82358r;

    /* renamed from: t */
    public boolean f82360t;

    /* renamed from: w */
    public int f82363w;

    /* renamed from: x */
    public int f82364x;

    /* renamed from: z */
    public InterfaceC41668a f82366z;

    /* renamed from: q */
    public int f82357q = 300;

    /* renamed from: l */
    public int f82352l = -1;

    /* renamed from: k */
    public int f82351k = -1;

    /* renamed from: u */
    public int f82361u = 2100;

    /* renamed from: v */
    public boolean f82362v = false;

    /* renamed from: b */
    public Point f82342b = new Point();

    /* renamed from: c */
    public Point f82343c = new Point();

    /* renamed from: a */
    public Point f82341a = new Point();

    /* renamed from: m */
    public SparseArray<View> f82353m = new SparseArray<>();

    /* renamed from: y */
    @NonNull
    public InterfaceC22337d f82365y = new C22338e();

    /* renamed from: s */
    public int f82359s = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Direction {
        START { // from class: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction.1
            @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction
            public int applyTo(int delta) {
                return delta * (-1);
            }

            @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction
            public boolean sameAs(int direction) {
                return direction < 0;
            }
        },
        END { // from class: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction.2
            @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction
            public boolean sameAs(int direction) {
                return direction > 0;
            }

            @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.Direction
            public int applyTo(int delta) {
                return delta;
            }
        };

        public abstract int applyTo(int delta);

        public abstract boolean sameAs(int direction);

        public static Direction fromDelta(int delta) {
            return delta > 0 ? END : START;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager$b */
    public class C22335b extends LinearSmoothScroller {
        public C22335b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDxToMakeVisible(View view, int snapPreference) {
            return HLayoutManager.this.f82354n.mo89020g(-HLayoutManager.this.f82350j);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDyToMakeVisible(View view, int snapPreference) {
            return HLayoutManager.this.f82354n.mo89018e(-HLayoutManager.this.f82350j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public PointF computeScrollVectorForPosition(int targetPosition) {
            return new PointF(HLayoutManager.this.f82354n.mo89020g(HLayoutManager.this.f82350j), HLayoutManager.this.f82354n.mo89018e(HLayoutManager.this.f82350j));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateTimeForScrolling(int dx2) {
            return (int) (Math.max(0.01f, Math.min(Math.abs(dx2), HLayoutManager.this.f82347g) / HLayoutManager.this.f82347g) * HLayoutManager.this.f82357q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager$c */
    public interface InterfaceC22336c {
        /* renamed from: c */
        int mo88981c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager$d */
    public interface InterfaceC22337d {
        /* renamed from: a */
        void mo88982a();

        /* renamed from: b */
        void mo88983b();

        /* renamed from: c */
        void mo88984c();

        /* renamed from: d */
        void mo88985d(boolean isBoundReached);

        /* renamed from: e */
        void mo88986e();

        /* renamed from: k0 */
        void mo88987k0(float currentViewPosition);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager$e */
    public class C22338e implements InterfaceC22337d {
        public C22338e() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: d */
        public void mo88985d(boolean isBoundReached) {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: k0 */
        public void mo88987k0(float currentViewPosition) {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: a */
        public void mo88982a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: b */
        public void mo88983b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: c */
        public void mo88984c() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: e */
        public void mo88986e() {
        }
    }

    /* renamed from: E */
    public void m88946E(RecyclerView.Recycler recycler) {
        View viewM88944C = m88944C(0, recycler);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM88944C.getLayoutParams();
        int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewM88944C) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewM88944C) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        this.f82344d = decoratedMeasuredWidth / 2;
        this.f82345e = decoratedMeasuredHeight / 2;
        int iMo89022i = this.f82354n.mo89022i(decoratedMeasuredWidth, decoratedMeasuredHeight);
        this.f82347g = iMo89022i;
        this.f82346f = iMo89022i * this.f82358r;
        detachAndScrapView(viewM88944C, recycler);
    }

    /* renamed from: J */
    public final void m88951J(RecyclerView.Recycler recycler, Direction direction, int endBound) {
        int iApplyTo = direction.applyTo(1);
        int i11 = this.f82352l;
        boolean z11 = i11 == -1 || !direction.sameAs(i11 - this.f82351k);
        Point point = this.f82341a;
        Point point2 = this.f82343c;
        point.set(point2.x, point2.y);
        int i12 = this.f82351k;
        while (true) {
            i12 += iApplyTo;
            if (!m88948G(i12)) {
                return;
            }
            if (i12 == this.f82352l) {
                z11 = true;
            }
            this.f82354n.mo89015b(direction.applyTo(this.f82347g), this.f82341a);
            if (m88949H(this.f82341a, endBound)) {
                m88950I(recycler, i12, this.f82341a);
            } else if (z11) {
                return;
            }
        }
    }

    /* renamed from: P */
    public void m88957P(RecyclerView.Recycler recycler) {
        for (int i11 = 0; i11 < this.f82353m.size(); i11++) {
            recycler.recycleView(this.f82353m.valueAt(i11));
        }
        this.f82353m.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        this.f82352l = -1;
        this.f82350j = 0;
        this.f82349i = 0;
        if (newAdapter instanceof InterfaceC22336c) {
            this.f82351k = ((InterfaceC22336c) newAdapter).mo88981c();
        } else {
            this.f82351k = 0;
        }
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f82351k = Math.min(Math.max(0, this.f82351k), getItemCount() - 1);
        this.f82360t = true;
    }

    /* renamed from: z */
    public View m88980z() {
        return getChildAt(0);
    }

    /* renamed from: D */
    public int m88945D() {
        int i11 = this.f82349i;
        if (i11 == 0) {
            return this.f82351k;
        }
        int i12 = this.f82352l;
        return i12 != -1 ? i12 : this.f82351k + Direction.fromDelta(i11).applyTo(1);
    }

    /* renamed from: F */
    public final boolean m88947F() {
        return ((float) Math.abs(this.f82349i)) >= ((float) this.f82347g) * 0.6f;
    }

    /* renamed from: G */
    public final boolean m88948G(int itemPosition) {
        return itemPosition >= 0 && itemPosition < getItemCount();
    }

    /* renamed from: H */
    public final boolean m88949H(Point viewCenter, int endBound) {
        return this.f82354n.mo89021h(viewCenter, this.f82344d, this.f82345e, endBound, this.f82346f);
    }

    /* renamed from: I */
    public void m88950I(RecyclerView.Recycler recycler, int position, Point viewCenter) {
        if (position < 0) {
            return;
        }
        View view = this.f82353m.get(position);
        if (view != null) {
            attachView(view);
            this.f82353m.remove(position);
            return;
        }
        View viewM88944C = m88944C(position, recycler);
        int i11 = viewCenter.x;
        int i12 = this.f82344d;
        int i13 = viewCenter.y;
        int i14 = this.f82345e;
        layoutDecoratedWithMargins(viewM88944C, i11 - i12, i13 - i14, i11 + i12, i13 + i14);
    }

    /* renamed from: K */
    public final void m88952K() {
        this.f82365y.mo88987k0(-Math.min(Math.max(-1.0f, this.f82349i / (this.f82352l != -1 ? Math.abs(this.f82349i + this.f82350j) : this.f82347g)), 1.0f));
    }

    /* renamed from: L */
    public final void m88953L() {
        int iAbs = Math.abs(this.f82349i);
        int i11 = this.f82347g;
        if (iAbs > i11) {
            int i12 = this.f82349i;
            int i13 = i12 / i11;
            this.f82351k += i13;
            this.f82349i = i12 - (i13 * i11);
        }
        if (m88947F()) {
            this.f82351k += Direction.fromDelta(this.f82349i).applyTo(1);
            this.f82349i = -m88942A(this.f82349i);
        }
        this.f82352l = -1;
        this.f82350j = 0;
    }

    /* renamed from: M */
    public void m88954M(int velocityX, int velocityY) {
        int iMo89023j = this.f82354n.mo89023j(velocityX, velocityY);
        int iM88973s = m88973s(this.f82351k + Direction.fromDelta(iMo89023j).applyTo(this.f82362v ? Math.abs(iMo89023j / this.f82361u) : 1));
        if (iMo89023j * this.f82349i < 0 || !m88948G(iM88973s)) {
            m88958Q();
        } else {
            m88968a0(iM88973s);
        }
    }

    /* renamed from: N */
    public final void m88955N(int position) {
        if (this.f82351k != position) {
            this.f82351k = position;
            this.f82360t = true;
        }
    }

    /* renamed from: O */
    public final boolean m88956O() {
        int i11 = this.f82352l;
        if (i11 != -1) {
            this.f82351k = i11;
            this.f82352l = -1;
            this.f82349i = 0;
        }
        Direction directionFromDelta = Direction.fromDelta(this.f82349i);
        if (Math.abs(this.f82349i) == this.f82347g) {
            this.f82351k += directionFromDelta.applyTo(1);
            this.f82349i = 0;
        }
        if (m88947F()) {
            this.f82350j = m88942A(this.f82349i);
        } else {
            this.f82350j = -this.f82349i;
        }
        if (this.f82350j == 0) {
            return true;
        }
        m88967Z();
        return false;
    }

    /* renamed from: Q */
    public void m88958Q() {
        int i11 = -this.f82349i;
        this.f82350j = i11;
        if (i11 != 0) {
            m88967Z();
        }
    }

    /* renamed from: S */
    public void m88960S(InterfaceC41668a itemTransformer) {
        this.f82366z = itemTransformer;
    }

    /* renamed from: T */
    public void m88961T(int offscreenItems) {
        this.f82358r = offscreenItems;
        this.f82346f = this.f82347g * offscreenItems;
        requestLayout();
    }

    /* renamed from: U */
    public void m88962U(InterfaceC22337d listener) {
        if (listener != null) {
            this.f82365y = listener;
        }
    }

    /* renamed from: V */
    public void m88963V(boolean result) {
        this.f82362v = result;
    }

    /* renamed from: W */
    public void m88964W(int threshold) {
        this.f82361u = threshold;
    }

    /* renamed from: X */
    public void m88965X(int timeForItemSettle) {
        this.f82357q = timeForItemSettle;
    }

    /* renamed from: Y */
    public void m88966Y(int transformClampItemCount) {
        this.f82359s = transformClampItemCount;
        m88970p();
    }

    /* renamed from: Z */
    public final void m88967Z() {
        C22335b c22335b = new C22335b(this.f82356p);
        c22335b.setTargetPosition(this.f82351k);
        startSmoothScroll(c22335b);
    }

    /* renamed from: a0 */
    public final void m88968a0(int position) {
        int i11 = this.f82351k;
        if (i11 == position) {
            return;
        }
        this.f82350j = -this.f82349i;
        this.f82350j += Direction.fromDelta(position - i11).applyTo(Math.abs(position - this.f82351k) * this.f82347g);
        this.f82352l = position;
        m88967Z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f82354n.mo89025l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f82354n.mo89024k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int positionStart, int itemCount) {
        int iMin = this.f82351k;
        if (iMin == -1) {
            iMin = 0;
        } else if (iMin >= positionStart) {
            iMin = Math.min(iMin + itemCount, getItemCount() - 1);
        }
        m88955N(iMin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int positionStart, int itemCount) {
        int iMax = this.f82351k;
        if (getItemCount() == 0) {
            iMax = -1;
        } else {
            int i11 = this.f82351k;
            if (i11 >= positionStart) {
                if (i11 < positionStart + itemCount) {
                    this.f82351k = -1;
                }
                iMax = Math.max(0, this.f82351k - itemCount);
            }
        }
        m88955N(iMax);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        if (this.f82355o) {
            this.f82365y.mo88983b();
            this.f82355o = false;
        } else if (this.f82360t) {
            this.f82365y.mo88984c();
            this.f82360t = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        this.f82351k = ((Bundle) state).getInt(f82336B);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        int i11 = this.f82352l;
        if (i11 != -1) {
            this.f82351k = i11;
        }
        bundle.putInt(f82336B, this.f82351k);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int state) {
        int i11 = this.f82348h;
        if (i11 == 0 && i11 != state) {
            this.f82365y.mo88986e();
        }
        if (state == 0) {
            if (!m88956O()) {
                return;
            } else {
                this.f82365y.mo88982a();
            }
        } else if (state == 1) {
            m88953L();
        }
        this.f82348h = state;
    }

    /* renamed from: p */
    public void m88970p() {
        if (this.f82366z != null) {
            int i11 = this.f82347g * this.f82359s;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                this.f82366z.mo168823a(childAt, m88977w(childAt, i11));
            }
        }
    }

    /* renamed from: q */
    public void m88971q() {
        this.f82353m.clear();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            this.f82353m.put(getPosition(childAt), childAt);
        }
        for (int i12 = 0; i12 < this.f82353m.size(); i12++) {
            detachView(this.f82353m.valueAt(i12));
        }
    }

    /* renamed from: r */
    public int m88972r(Direction direction) {
        int iAbs;
        boolean z11;
        int i11 = this.f82350j;
        if (i11 != 0) {
            return Math.abs(i11);
        }
        boolean z12 = false;
        iAbs = 0;
        int iAbs2 = 0;
        z12 = false;
        boolean z13 = direction.applyTo(this.f82349i) > 0;
        if (direction == Direction.START && this.f82351k == 0) {
            int i12 = this.f82349i;
            z11 = i12 == 0;
            if (!z11) {
                iAbs2 = Math.abs(i12);
            }
        } else {
            if (direction != Direction.END || this.f82351k != getItemCount() - 1) {
                iAbs = z13 ? this.f82347g - Math.abs(this.f82349i) : this.f82347g + Math.abs(this.f82349i);
                this.f82365y.mo88985d(z12);
                return iAbs;
            }
            int i13 = this.f82349i;
            z11 = i13 == 0;
            if (!z11) {
                iAbs2 = Math.abs(i13);
            }
        }
        iAbs = iAbs2;
        z12 = z11;
        this.f82365y.mo88985d(z12);
        return iAbs;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        if (this.f82351k == position) {
            return;
        }
        this.f82351k = position;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        if (this.f82351k != position && this.f82352l == -1 && m88974t(state, position)) {
            if (this.f82351k == -1) {
                this.f82351k = position;
            } else {
                m88968a0(position);
            }
        }
    }

    /* renamed from: t */
    public final boolean m88974t(RecyclerView.State state, int targetPosition) {
        return targetPosition >= 0 && targetPosition < state.getItemCount();
    }

    /* renamed from: u */
    public final void m88975u(RecyclerView.State state) {
        int i11 = this.f82351k;
        if (i11 == -1 || i11 >= state.getItemCount()) {
            this.f82351k = 0;
        }
    }

    /* renamed from: w */
    public final float m88977w(View v11, int maxDistance) {
        return Math.min(Math.max(-1.0f, this.f82354n.mo89017d(this.f82342b, getDecoratedLeft(v11) + this.f82344d, getDecoratedTop(v11) + this.f82345e) / maxDistance), 1.0f);
    }

    /* renamed from: x */
    public int m88978x() {
        return this.f82351k;
    }

    /* renamed from: y */
    public int m88979y() {
        return this.f82346f;
    }

    public HLayoutManager(@NonNull Context context, @NonNull C22346a.a orientation) {
        this.f82356p = context;
        this.f82354n = orientation;
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getItemCount() == 0) {
            return 0;
        }
        return (int) (computeScrollRange(state) / getItemCount());
    }

    private int computeScrollOffset(RecyclerView.State state) {
        int iComputeScrollExtent = computeScrollExtent(state);
        return (this.f82351k * iComputeScrollExtent) + ((int) ((this.f82349i / this.f82347g) * iComputeScrollExtent));
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (getItemCount() == 0) {
            return 0;
        }
        return this.f82347g * (getItemCount() - 1);
    }

    /* renamed from: A */
    public final int m88942A(int dx2) {
        return Direction.fromDelta(dx2).applyTo(this.f82347g - Math.abs(this.f82349i));
    }

    /* renamed from: B */
    public View m88943B() {
        return getChildAt(getChildCount() - 1);
    }

    /* renamed from: C */
    public View m88944C(int position, RecyclerView.Recycler recycler) {
        View viewForPosition = recycler.getViewForPosition(position);
        addView(viewForPosition);
        measureChildWithMargins(viewForPosition, 0, 0);
        return viewForPosition;
    }

    /* renamed from: R */
    public int m88959R(int amount, RecyclerView.Recycler recycler) {
        Direction directionFromDelta;
        int iM88972r;
        if (getChildCount() == 0 || (iM88972r = m88972r((directionFromDelta = Direction.fromDelta(amount)))) <= 0) {
            return 0;
        }
        int iApplyTo = directionFromDelta.applyTo(Math.min(iM88972r, Math.abs(amount)));
        this.f82349i += iApplyTo;
        int i11 = this.f82350j;
        if (i11 != 0) {
            this.f82350j = i11 - iApplyTo;
        }
        offsetChildrenHorizontal(-iApplyTo);
        if (this.f82354n.mo89019f(this)) {
            m88976v(recycler);
        }
        m88952K();
        m88970p();
        return iApplyTo;
    }

    /* renamed from: b0 */
    public void m88969b0(RecyclerView.State state) {
        if (!state.isMeasuring() && (getWidth() != this.f82363w || getHeight() != this.f82364x)) {
            this.f82363w = getWidth();
            this.f82364x = getHeight();
            removeAllViews();
        }
        this.f82342b.set(getWidth() / 2, getHeight() / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
        if (getChildCount() > 0) {
            AccessibilityRecordCompat accessibilityRecordCompatAsRecord = AccessibilityEventCompat.asRecord(event);
            accessibilityRecordCompatAsRecord.setFromIndex(getPosition(m88980z()));
            accessibilityRecordCompatAsRecord.setToIndex(getPosition(m88943B()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z11 = false;
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            this.f82352l = -1;
            this.f82351k = -1;
            this.f82350j = 0;
            this.f82349i = 0;
            return;
        }
        m88975u(state);
        m88969b0(state);
        if (!this.f82355o) {
            if (getChildCount() == 0) {
                z11 = true;
            }
            this.f82355o = z11;
            if (z11) {
                m88946E(recycler);
            }
        }
        detachAndScrapAttachedViews(recycler);
        m88976v(recycler);
        m88970p();
    }

    /* renamed from: s */
    public final int m88973s(int position) {
        int itemCount = getItemCount();
        int i11 = this.f82351k;
        if (i11 != 0 && position < 0) {
            return 0;
        }
        int i12 = itemCount - 1;
        if (i11 != i12 && position >= itemCount) {
            return i12;
        }
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m88959R(dx2, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m88959R(dy2, recycler);
    }

    /* renamed from: v */
    public void m88976v(RecyclerView.Recycler recycler) {
        m88971q();
        this.f82354n.mo89016c(this.f82342b, this.f82349i, this.f82343c);
        int iMo89014a = this.f82354n.mo89014a(getWidth(), getHeight());
        if (m88949H(this.f82343c, iMo89014a)) {
            m88950I(recycler, this.f82351k, this.f82343c);
        }
        m88951J(recycler, Direction.START, iMo89014a);
        m88951J(recycler, Direction.END, iMo89014a);
        m88957P(recycler);
    }
}
