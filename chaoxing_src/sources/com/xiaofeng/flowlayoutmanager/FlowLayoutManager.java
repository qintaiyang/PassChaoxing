package com.xiaofeng.flowlayoutmanager;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import h30.C33535a;
import h30.C33536b;
import h30.C33537c;
import i30.C33825a;
import i30.C33826b;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: i */
    public static final String f121707i = "FlowLayoutManager";

    /* renamed from: a */
    public RecyclerView f121708a;

    /* renamed from: b */
    public int f121709b = 0;

    /* renamed from: c */
    public RecyclerView.Recycler f121710c;

    /* renamed from: d */
    public C33535a f121711d;

    /* renamed from: e */
    public C33535a f121712e;

    /* renamed from: f */
    public C33537c f121713f;

    /* renamed from: g */
    public C33825a f121714g;

    /* renamed from: h */
    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener f121715h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaofeng.flowlayoutmanager.FlowLayoutManager$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC31814a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView f121716a;

        public ViewTreeObserverOnGlobalLayoutListenerC31814a(RecyclerView recyclerView) {
            this.f121716a = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f121716a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            FlowLayoutManager.this.f121715h = null;
            FlowLayoutManager flowLayoutManager = FlowLayoutManager.this;
            flowLayoutManager.f121714g.m136862h(flowLayoutManager.f121713f.m135755h());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaofeng.flowlayoutmanager.FlowLayoutManager$b */
    public class C31815b extends LinearSmoothScroller {
        public C31815b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i11) {
            FlowLayoutManager flowLayoutManager = FlowLayoutManager.this;
            return new PointF(0.0f, flowLayoutManager.m128183F(i11, flowLayoutManager.f121710c));
        }
    }

    /* renamed from: F */
    public final int m128183F(int i11, RecyclerView.Recycler recycler) {
        int iM128179B = m128179B(0);
        if (iM128179B == i11) {
            return m128202Y() - getDecoratedTop(getChildAt(0));
        }
        if (i11 <= iM128179B) {
            int iM128205r = m128189L().x;
            int iM128202Y = m128202Y() - getDecoratedTop(getChildAt(0));
            Rect rect = new Rect();
            C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
            int i12 = 0;
            for (int i13 = 0; i13 <= iM128179B; i13++) {
                View viewForPosition = recycler.getViewForPosition(i13);
                if (m128208u(viewForPosition, iM128205r, iM128202Y, i12, rect)) {
                    int iM128205r2 = m128205r(m128189L().x, rect);
                    int iHeight = rect.height();
                    if (i13 >= i11) {
                        iM128202Y += iHeight;
                    }
                    c33536bM135747b.f128358b = 1;
                    i12 = iHeight;
                    iM128205r = iM128205r2;
                } else {
                    iM128205r = m128205r(iM128205r, rect);
                    int iMax = Math.max(i12, getDecoratedMeasuredHeight(viewForPosition));
                    c33536bM135747b.f128358b++;
                    i12 = iMax;
                }
            }
            return -iM128202Y;
        }
        int iM128179B2 = m128179B(getChildCount() - 1);
        if (iM128179B2 >= i11) {
            return getDecoratedTop(getChildAt((getChildCount() - 1) - (iM128179B2 - i11))) - m128202Y();
        }
        int decoratedBottom = getDecoratedBottom(getChildAt(m128182E(getChildCount() - 1))) - m128202Y();
        int i14 = m128189L().x;
        Rect rect2 = new Rect();
        C33536b c33536bM135747b2 = C33536b.m135747b(this.f121711d);
        int iM128206s = i14;
        int iMax2 = 0;
        for (int i15 = iM128179B2 + 1; i15 != i11; i15++) {
            View viewForPosition2 = recycler.getViewForPosition(i15);
            if (m128209v(viewForPosition2, iM128206s, decoratedBottom, iMax2, c33536bM135747b2, rect2)) {
                iM128206s = m128206s(m128189L().x, rect2, c33536bM135747b2);
                decoratedBottom = rect2.top;
                iMax2 = rect2.height();
                c33536bM135747b2.f128358b = 1;
            } else {
                iM128206s = m128206s(iM128206s, rect2, c33536bM135747b2);
                iMax2 = Math.max(iMax2, getDecoratedMeasuredHeight(viewForPosition2));
                c33536bM135747b2.f128358b++;
            }
            recycler.recycleView(viewForPosition2);
        }
        return decoratedBottom;
    }

    /* renamed from: K */
    public final boolean m128188K(int i11, C33536b c33536b) {
        if (i11 == 0) {
            return true;
        }
        return C31816c.f121719a[c33536b.f128357a.f128355a.ordinal()] != 1 ? getDecoratedLeft(getChildAt(i11)) <= m128190M() : getDecoratedRight(getChildAt(i11)) >= m128197T();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12) {
        this.f121714g.m136869o(i11, i12);
        super.onItemsUpdated(recyclerView, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (i11 == 0 || getItemCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(getChildCount() - 1);
        View childAt3 = getChildAt(m128182E(0));
        View childAt4 = getChildAt(m128182E(getChildCount() - 1));
        boolean z11 = m128180C(childAt) == 0 && getDecoratedTop(childAt3) >= m128202Y();
        boolean z12 = m128180C(childAt2) == this.f121708a.getAdapter().getItemCount() - 1 && getDecoratedBottom(childAt4) <= m128207t();
        if (i11 > 0 && z12) {
            return 0;
        }
        if (i11 >= 0 || !z11) {
            return i11 > 0 ? m128213z(i11, recycler) : m128212y(i11, recycler);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    /* renamed from: v */
    public final boolean m128209v(View view, int i11, int i12, int i13, C33536b c33536b, Rect rect) {
        measureChildWithMargins(view, 0, 0);
        int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view);
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view);
        if (C31816c.f121719a[c33536b.f128357a.f128355a.ordinal()] == 1) {
            if (C33537c.m135749f(i11, decoratedMeasuredWidth, m128190M(), m128197T(), c33536b)) {
                rect.left = m128197T() - decoratedMeasuredWidth;
                rect.top = i12 + i13;
                rect.right = m128197T();
                rect.bottom = rect.top + decoratedMeasuredHeight;
                return true;
            }
            rect.left = i11 - decoratedMeasuredWidth;
            rect.top = i12;
            rect.right = i11;
            rect.bottom = i12 + decoratedMeasuredHeight;
            return false;
        }
        if (!C33537c.m135749f(i11, decoratedMeasuredWidth, m128190M(), m128197T(), c33536b)) {
            rect.left = i11;
            rect.top = i12;
            rect.right = i11 + decoratedMeasuredWidth;
            rect.bottom = i12 + decoratedMeasuredHeight;
            return false;
        }
        int iM128190M = m128190M();
        rect.left = iM128190M;
        int i14 = i12 + i13;
        rect.top = i14;
        rect.right = iM128190M + decoratedMeasuredWidth;
        rect.bottom = i14 + decoratedMeasuredHeight;
        return true;
    }

    /* renamed from: y */
    public final int m128212y(int i11, RecyclerView.Recycler recycler) {
        int iM128202Y = m128202Y() - getDecoratedTop(getChildAt(m128182E(0)));
        if (iM128202Y > Math.abs(i11)) {
            offsetChildrenVertical(-i11);
            return i11;
        }
        while (m128179B(0) > 0) {
            m128204q(recycler);
            iM128202Y += getDecoratedMeasuredHeight(getChildAt(m128182E(0)));
            if (iM128202Y >= Math.abs(i11)) {
                break;
            }
        }
        if (iM128202Y < Math.abs(i11)) {
            i11 = -iM128202Y;
        }
        offsetChildrenVertical(-i11);
        while (!m128191N(getChildCount() - 1)) {
            m128195R(getChildCount() - 1, recycler);
        }
        this.f121709b = m128179B(0);
        return i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaofeng.flowlayoutmanager.FlowLayoutManager$c */
    public static /* synthetic */ class C31816c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f121719a;

        static {
            int[] iArr = new int[Alignment.values().length];
            f121719a = iArr;
            try {
                iArr[Alignment.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121719a[Alignment.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: C */
    public final int m128180C(View view) {
        if (view == null) {
            return -1;
        }
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewAdapterPosition();
    }

    /* renamed from: H */
    public final boolean m128185H(int i11) {
        return m128186I(i11, C33536b.m135747b(this.f121711d));
    }

    /* renamed from: I */
    public final boolean m128186I(int i11, C33536b c33536b) {
        if ((C33537c.m135748b(c33536b.f128357a) && c33536b.f128358b == c33536b.f128357a.f128356b) || getChildCount() == 0 || i11 == getChildCount() - 1) {
            return true;
        }
        return m128188K(i11 + 1, c33536b);
    }

    /* renamed from: J */
    public final boolean m128187J(int i11) {
        return m128188K(i11, C33536b.m135747b(this.f121711d));
    }

    /* renamed from: L */
    public final Point m128189L() {
        return this.f121713f.m135751c(C33536b.m135747b(this.f121711d));
    }

    /* renamed from: O */
    public FlowLayoutManager m128192O(int i11) {
        if (this.f121713f == null) {
            this.f121711d.f128356b = i11;
        } else {
            this.f121712e.f128356b = i11;
        }
        C33825a c33825a = this.f121714g;
        if (c33825a != null) {
            c33825a.m136859e();
        }
        C33537c c33537c = this.f121713f;
        if (c33537c != null) {
            this.f121714g = new C33825a(i11, c33537c.m135755h());
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7 A[SYNTHETIC] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m128193P(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM128206s;
        int iMax;
        int iMax2;
        int i11;
        C33536b c33536b;
        int iM128206s2;
        C33536b c33536b2;
        Rect rect;
        View view;
        Rect rect2;
        int i12;
        int iM128179B = m128179B(0);
        if (iM128179B == -1) {
            detachAndScrapAttachedViews(recycler);
            return;
        }
        if (iM128179B < 0) {
            iM128179B = 0;
        }
        Point pointM135751c = this.f121713f.m135751c(C33536b.m135747b(this.f121711d));
        int i13 = pointM135751c.x;
        int i14 = pointM135751c.y;
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        detachAndScrapAttachedViews(recycler);
        C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
        C33536b c33536bM135746a = C33536b.m135746a(c33536bM135747b);
        c33536bM135746a.f128357a.f128356b = this.f121712e.f128356b;
        int i15 = iM128179B;
        int i16 = i14;
        int i17 = i13;
        int i18 = i17;
        int i19 = 0;
        int i21 = 0;
        while (true) {
            if (i15 >= state.getItemCount()) {
                break;
            }
            View viewForPosition = recycler.getViewForPosition(i15);
            boolean zM128184G = m128184G(viewForPosition);
            boolean zM128209v = m128209v(viewForPosition, i17, i14, i19, c33536bM135747b, rect3);
            Rect rect5 = rect3;
            int i22 = i19;
            int i23 = i17;
            C33536b c33536b3 = c33536bM135747b;
            Rect rect6 = rect4;
            if (zM128209v) {
                Point pointM128201X = m128201X(rect5, c33536b3);
                iM128206s = pointM128201X.x;
                i14 = pointM128201X.y;
                iMax = rect5.height();
                c33536b3.f128358b = 1;
            } else {
                iM128206s = m128206s(i23, rect5, c33536b3);
                iMax = Math.max(i22, rect5.height());
                c33536b3.f128358b++;
            }
            int i24 = i14;
            int i25 = iM128206s;
            int i26 = iMax;
            if (zM128184G) {
                iMax2 = i21;
                i11 = i16;
                c33536b = c33536b3;
                iM128206s2 = i18;
                c33536b2 = c33536bM135746a;
                rect = rect5;
                view = viewForPosition;
                rect2 = rect6;
            } else {
                C33536b c33536b4 = c33536bM135746a;
                int i27 = i21;
                i11 = i16;
                rect = rect5;
                c33536b = c33536b3;
                view = viewForPosition;
                int i28 = i18;
                rect2 = rect6;
                c33536b2 = c33536b4;
                if (m128209v(view, i28, i11, i27, c33536b4, rect2)) {
                    Point pointM128201X2 = m128201X(rect2, c33536b2);
                    int i29 = pointM128201X2.x;
                    int i31 = pointM128201X2.y;
                    int iHeight = rect2.height();
                    c33536b2.f128358b = 1;
                    i12 = iHeight;
                    iM128206s2 = i29;
                    i11 = i31;
                    View view2 = view;
                    int i32 = iM128206s2;
                    int i33 = i11;
                    if (m128210w(true, iM128206s2, i11, rect.width() + iM128206s2, rect.height() + i11)) {
                        recycler.recycleView(view2);
                        break;
                    }
                    if (zM128184G) {
                        addDisappearingView(view2);
                    } else {
                        addView(view2);
                    }
                    layoutDecorated(view2, rect.left, rect.top, rect.right, rect.bottom);
                    i15++;
                    c33536bM135747b = c33536b;
                    i17 = i25;
                    i16 = i33;
                    i14 = i24;
                    i19 = i26;
                    i21 = i12;
                    rect4 = rect2;
                    rect3 = rect;
                    c33536bM135746a = c33536b2;
                    i18 = i32;
                } else {
                    iM128206s2 = m128206s(i28, rect2, c33536b2);
                    iMax2 = Math.max(i27, rect2.height());
                    c33536b2.f128358b++;
                }
            }
            i12 = iMax2;
            View view22 = view;
            int i322 = iM128206s2;
            int i332 = i11;
            if (m128210w(true, iM128206s2, i11, rect.width() + iM128206s2, rect.height() + i11)) {
            }
        }
        this.f121711d = C33535a.m135745a(this.f121712e);
    }

    /* renamed from: Q */
    public final void m128194Q(RecyclerView.Recycler recycler) {
        detachAndScrapAttachedViews(recycler);
        Point pointM128189L = m128189L();
        int iM128206s = pointM128189L.x;
        int i11 = pointM128189L.y;
        int itemCount = getItemCount();
        Rect rect = new Rect();
        C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
        int i12 = this.f121709b;
        int iHeight = 0;
        int i13 = i11;
        while (i12 < itemCount) {
            View viewForPosition = recycler.getViewForPosition(i12);
            boolean zM128209v = m128209v(viewForPosition, iM128206s, i13, iHeight, c33536bM135747b, rect);
            int i14 = iM128206s;
            int i15 = i13;
            int i16 = iHeight;
            C33536b c33536b = c33536bM135747b;
            if (!m128211x(false, rect)) {
                recycler.recycleView(viewForPosition);
                return;
            }
            addView(viewForPosition);
            layoutDecorated(viewForPosition, rect.left, rect.top, rect.right, rect.bottom);
            this.f121714g.m136877w(i12, new Point(rect.width(), rect.height()));
            if (zM128209v) {
                Point pointM128200W = m128200W(rect);
                int i17 = pointM128200W.x;
                int i18 = pointM128200W.y;
                iHeight = rect.height();
                c33536b.f128358b = 1;
                i13 = i18;
                iM128206s = i17;
            } else {
                iM128206s = m128206s(i14, rect, c33536b);
                int iMax = Math.max(i16, rect.height());
                c33536b.f128358b++;
                iHeight = iMax;
                i13 = i15;
            }
            i12++;
            c33536bM135747b = c33536b;
        }
    }

    /* renamed from: S */
    public FlowLayoutManager m128196S() {
        if (this.f121713f == null) {
            this.f121711d.f128356b = 0;
        } else {
            this.f121712e.f128356b = 0;
        }
        C33825a c33825a = this.f121714g;
        if (c33825a != null) {
            c33825a.m136859e();
        }
        C33537c c33537c = this.f121713f;
        if (c33537c != null) {
            this.f121714g = new C33825a(0, c33537c.m135755h());
        }
        return this;
    }

    /* renamed from: U */
    public FlowLayoutManager m128198U(Alignment alignment) {
        this.f121712e.f128355a = alignment;
        return this;
    }

    /* renamed from: V */
    public FlowLayoutManager m128199V() {
        if (this.f121713f == null) {
            this.f121711d.f128356b = 1;
        } else {
            this.f121712e.f128356b = 1;
        }
        C33825a c33825a = this.f121714g;
        if (c33825a != null) {
            c33825a.m136859e();
        }
        C33537c c33537c = this.f121713f;
        if (c33537c != null) {
            this.f121714g = new C33825a(1, c33537c.m135755h());
        }
        return this;
    }

    /* renamed from: W */
    public final Point m128200W(Rect rect) {
        return m128201X(rect, C33536b.m135747b(this.f121711d));
    }

    /* renamed from: X */
    public final Point m128201X(Rect rect, C33536b c33536b) {
        return C31816c.f121719a[c33536b.f128357a.f128355a.ordinal()] != 1 ? new Point(m128190M() + rect.width(), rect.top) : new Point(m128197T() - rect.width(), rect.top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        this.f121714g.m136856b(i11, i12);
        super.onItemsAdded(recyclerView, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f121711d = C33535a.m135745a(this.f121712e);
        C33825a c33825a = this.f121714g;
        if (c33825a != null) {
            c33825a.m136859e();
        }
        this.f121714g = new C33825a(this.f121711d.f128356b, this.f121713f.m135755h());
        super.onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        this.f121714g.m136873s(i11, i12, i13);
        super.onItemsMoved(recyclerView, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        this.f121714g.m136876v(i11, i12);
        super.onItemsRemoved(recyclerView, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f121714g.m136879y() || getChildCount() == 0) {
            if (this.f121714g.m136861g() != this.f121713f.m135755h()) {
                this.f121714g.m136862h(this.f121713f.m135755h());
            }
            this.f121710c = recycler;
            if (state.isPreLayout()) {
                m128193P(recycler, state);
                return;
            }
            this.f121714g.m136878x();
            m128194Q(recycler);
            this.f121714g.m136863i();
        }
    }

    /* renamed from: p */
    public final void m128203p(RecyclerView.Recycler recycler) {
        int i11 = m128189L().x;
        int decoratedBottom = getDecoratedBottom(getChildAt(m128182E(getChildCount() - 1)));
        int iM128179B = m128179B(getChildCount() - 1) + 1;
        if (iM128179B == getItemCount()) {
            return;
        }
        Rect rect = new Rect();
        C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
        int i12 = iM128179B;
        boolean z11 = true;
        int iM128206s = i11;
        while (i12 < getItemCount()) {
            View viewForPosition = recycler.getViewForPosition(i12);
            boolean zM128209v = m128209v(viewForPosition, iM128206s, decoratedBottom, 0, c33536bM135747b, rect);
            int i13 = iM128206s;
            C33536b c33536b = c33536bM135747b;
            Rect rect2 = rect;
            int i14 = decoratedBottom;
            this.f121714g.m136877w(i12, new Point(rect2.width(), rect2.height()));
            if (zM128209v && !z11) {
                recycler.recycleView(viewForPosition);
                c33536b.f128358b = 1;
                return;
            }
            addView(viewForPosition);
            layoutDecorated(viewForPosition, rect2.left, rect2.top, rect2.right, rect2.bottom);
            iM128206s = m128206s(i13, rect2, c33536b);
            i12++;
            c33536b.f128358b++;
            z11 = false;
            decoratedBottom = i14;
            rect = rect2;
            c33536bM135747b = c33536b;
        }
    }

    /* renamed from: q */
    public final void m128204q(RecyclerView.Recycler recycler) {
        int i11;
        int iMax;
        FlowLayoutManager flowLayoutManager = this;
        int i12 = flowLayoutManager.m128189L().x;
        int decoratedTop = flowLayoutManager.getDecoratedTop(flowLayoutManager.getChildAt(flowLayoutManager.m128182E(0)));
        LinkedList linkedList = new LinkedList();
        int iM128179B = flowLayoutManager.m128179B(0) - 1;
        Rect rect = new Rect();
        C33536b c33536bM135747b = C33536b.m135747b(flowLayoutManager.f121711d);
        int iM128179B2 = flowLayoutManager.m128179B(0);
        if (flowLayoutManager.f121714g.m136868n(iM128179B2)) {
            int iM136871q = flowLayoutManager.f121714g.m136871q(iM128179B2) - 1;
            C33826b c33826bM136865k = flowLayoutManager.f121714g.m136865k(iM136871q);
            int iM136864j = flowLayoutManager.f121714g.m136864j(iM136871q);
            for (int i13 = 0; i13 < c33826bM136865k.f129205a; i13++) {
                View viewForPosition = recycler.getViewForPosition(iM136864j + i13);
                flowLayoutManager.addView(viewForPosition, i13);
                linkedList.add(viewForPosition);
            }
            i11 = c33826bM136865k.f129207c;
        } else {
            int iM128206s = i12;
            i11 = 0;
            boolean z11 = true;
            for (int i14 = 0; i14 <= iM128179B; i14++) {
                View viewForPosition2 = recycler.getViewForPosition(i14);
                boolean zM128209v = flowLayoutManager.m128209v(viewForPosition2, iM128206s, 0, i11, c33536bM135747b, rect);
                flowLayoutManager.f121714g.m136877w(i14, new Point(rect.width(), rect.height()));
                flowLayoutManager.addView(viewForPosition2, linkedList.size());
                if (!zM128209v || z11) {
                    iM128206s = flowLayoutManager.m128206s(iM128206s, rect, c33536bM135747b);
                    iMax = Math.max(i11, rect.height());
                    c33536bM135747b.f128358b++;
                    z11 = false;
                } else {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        flowLayoutManager.removeAndRecycleView((View) it.next(), recycler);
                    }
                    linkedList.clear();
                    iM128206s = flowLayoutManager.m128206s(flowLayoutManager.m128189L().x, rect, c33536bM135747b);
                    iMax = rect.height();
                    c33536bM135747b.f128358b = 1;
                }
                i11 = iMax;
                linkedList.add(viewForPosition2);
            }
        }
        int i15 = flowLayoutManager.m128189L().x;
        int i16 = decoratedTop - i11;
        C33536b c33536bM135747b2 = C33536b.m135747b(flowLayoutManager.f121711d);
        int iM128206s2 = i15;
        int i17 = 0;
        boolean z12 = true;
        while (i17 < linkedList.size()) {
            View view = (View) linkedList.get(i17);
            int i18 = iM128206s2;
            int i19 = i16;
            int i21 = i11;
            C33536b c33536b = c33536bM135747b2;
            if (flowLayoutManager.m128209v(view, iM128206s2, i16, i11, c33536bM135747b2, rect) && z12) {
                int iHeight = rect.height();
                rect.top -= iHeight;
                rect.bottom -= iHeight;
                z12 = false;
            }
            flowLayoutManager = this;
            flowLayoutManager.layoutDecorated(view, rect.left, rect.top, rect.right, rect.bottom);
            iM128206s2 = flowLayoutManager.m128206s(i18, rect, c33536b);
            i17++;
            i11 = i21;
            i16 = i19;
            c33536bM135747b2 = c33536b;
        }
    }

    /* renamed from: r */
    public final int m128205r(int i11, Rect rect) {
        return m128206s(i11, rect, C33536b.m135747b(this.f121711d));
    }

    /* renamed from: s */
    public final int m128206s(int i11, Rect rect, C33536b c33536b) {
        return C31816c.f121719a[c33536b.f128357a.f128355a.ordinal()] != 1 ? i11 + rect.width() : i11 - rect.width();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.f121709b = i11;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i11) {
        C31815b c31815b = new C31815b(recyclerView.getContext());
        c31815b.setTargetPosition(i11);
        startSmoothScroll(c31815b);
    }

    /* renamed from: u */
    public final boolean m128208u(View view, int i11, int i12, int i13, Rect rect) {
        return m128209v(view, i11, i12, i13, C33536b.m135747b(this.f121711d), rect);
    }

    /* renamed from: w */
    public final boolean m128210w(boolean z11, int i11, int i12, int i13, int i14) {
        if (this.f121708a.getLayoutParams().height == -2) {
            return true;
        }
        return Rect.intersects(new Rect(m128190M(), m128202Y(), m128197T(), m128207t()), new Rect(i11, i12, i13, i14));
    }

    /* renamed from: x */
    public final boolean m128211x(boolean z11, Rect rect) {
        if (z11 || this.f121708a.getLayoutParams().height != -2) {
            return Rect.intersects(new Rect(m128190M(), m128202Y(), m128197T(), m128207t()), rect);
        }
        return true;
    }

    public FlowLayoutManager() {
        C33535a c33535a = new C33535a();
        this.f121711d = c33535a;
        this.f121712e = C33535a.m135745a(c33535a);
    }

    /* renamed from: A */
    public final List<View> m128178A(int i11) {
        while (!m128187J(i11)) {
            i11--;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(getChildAt(i11));
        C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
        for (int i12 = i11 + 1; i12 < getChildCount() && !m128188K(i12, c33536bM135747b); i12++) {
            linkedList.add(getChildAt(i12));
        }
        return linkedList;
    }

    /* renamed from: B */
    public final int m128179B(int i11) {
        return m128180C(getChildAt(i11));
    }

    /* renamed from: D */
    public int m128181D(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
    }

    /* renamed from: E */
    public final int m128182E(int i11) {
        View childAt = getChildAt(i11);
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(childAt);
        int decoratedMeasuredHeight2 = getDecoratedMeasuredHeight(childAt);
        C33536b c33536bM135747b = C33536b.m135747b(this.f121711d);
        int i12 = i11;
        int i13 = i12;
        while (i12 >= 0 && !m128188K(i12, c33536bM135747b)) {
            View childAt2 = getChildAt(i12);
            if (getDecoratedMeasuredHeight(childAt2) > decoratedMeasuredHeight) {
                decoratedMeasuredHeight = getDecoratedMeasuredHeight(childAt2);
                i13 = i12;
            }
            i12--;
        }
        if (decoratedMeasuredHeight < getDecoratedMeasuredHeight(getChildAt(i12))) {
            decoratedMeasuredHeight = getDecoratedMeasuredHeight(getChildAt(i12));
        } else {
            i12 = i13;
        }
        int decoratedMeasuredHeight3 = decoratedMeasuredHeight2;
        int i14 = i11;
        while (i11 < getChildCount() && !m128186I(i11, c33536bM135747b)) {
            View childAt3 = getChildAt(i11);
            if (getDecoratedMeasuredHeight(childAt3) > decoratedMeasuredHeight3) {
                decoratedMeasuredHeight3 = getDecoratedMeasuredHeight(childAt3);
                i14 = i11;
            }
            i11++;
        }
        if (decoratedMeasuredHeight3 < getDecoratedMeasuredHeight(getChildAt(i11))) {
            decoratedMeasuredHeight3 = getDecoratedMeasuredHeight(getChildAt(i11));
        } else {
            i11 = i14;
        }
        if (decoratedMeasuredHeight >= decoratedMeasuredHeight3) {
            return i12;
        }
        return i11;
    }

    /* renamed from: G */
    public final boolean m128184G(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).isItemRemoved();
    }

    /* renamed from: M */
    public final int m128190M() {
        return getPaddingLeft();
    }

    /* renamed from: N */
    public final boolean m128191N(int i11) {
        View childAt = getChildAt(m128182E(i11));
        return Rect.intersects(new Rect(m128190M(), m128202Y(), m128197T(), m128207t()), new Rect(m128190M(), getDecoratedTop(childAt), m128197T(), getDecoratedBottom(childAt)));
    }

    /* renamed from: R */
    public final void m128195R(int i11, RecyclerView.Recycler recycler) {
        Iterator<View> it = m128178A(i11).iterator();
        while (it.hasNext()) {
            removeAndRecycleView(it.next(), recycler);
        }
    }

    /* renamed from: T */
    public final int m128197T() {
        return getWidth() - getPaddingRight();
    }

    /* renamed from: Y */
    public final int m128202Y() {
        return getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        boolean z11;
        boolean z12;
        if (getChildCount() == 0) {
            return false;
        }
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(getChildCount() - 1);
        View childAt3 = getChildAt(m128182E(0));
        View childAt4 = getChildAt(m128182E(getChildCount() - 1));
        if (m128180C(childAt) == 0 && getDecoratedTop(childAt3) >= m128202Y()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (m128180C(childAt2) == this.f121708a.getAdapter().getItemCount() - 1 && getDecoratedBottom(childAt4) <= m128207t()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z11 && z12) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f121708a = recyclerView;
        C33537c c33537c = new C33537c(this, recyclerView);
        this.f121713f = c33537c;
        this.f121714g = new C33825a(this.f121711d.f128356b, c33537c.m135755h());
        if (this.f121713f.m135755h() == 0) {
            if (this.f121715h == null) {
                this.f121715h = new ViewTreeObserverOnGlobalLayoutListenerC31814a(recyclerView);
            }
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(this.f121715h);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f121715h != null) {
            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f121715h);
            this.f121715h = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12, Object obj) {
        this.f121714g.m136869o(i11, i12);
        super.onItemsUpdated(recyclerView, i11, i12, obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setAutoMeasureEnabled(boolean z11) {
        super.setAutoMeasureEnabled(z11);
    }

    /* renamed from: t */
    public final int m128207t() {
        return getHeight() - getPaddingBottom();
    }

    /* renamed from: z */
    public final int m128213z(int i11, RecyclerView.Recycler recycler) {
        int decoratedBottom = getDecoratedBottom(getChildAt(m128182E(getChildCount() - 1))) - m128207t();
        if (decoratedBottom >= i11) {
            offsetChildrenVertical(-i11);
            return i11;
        }
        while (m128179B(getChildCount() - 1) < getItemCount() - 1) {
            m128203p(recycler);
            decoratedBottom += getDecoratedMeasuredHeight(getChildAt(m128182E(getChildCount() - 1)));
            if (decoratedBottom >= i11) {
                break;
            }
        }
        if (decoratedBottom < i11) {
            i11 = decoratedBottom;
        }
        offsetChildrenVertical(-i11);
        while (!m128191N(0)) {
            m128195R(0, recycler);
        }
        this.f121709b = m128179B(0);
        return i11;
    }
}
