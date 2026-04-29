package com.yarolegovich.discretescrollview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager;
import com.yarolegovich.discretescrollview.DSVOrientation;
import com.yarolegovich.discretescrollview.DiscreteScrollView;
import java.util.Locale;
import p30.InterfaceC38901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yarolegovich.discretescrollview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32278a extends RecyclerView.LayoutManager {

    /* renamed from: d */
    public int f124518d;

    /* renamed from: e */
    public int f124519e;

    /* renamed from: f */
    public int f124520f;

    /* renamed from: g */
    public int f124521g;

    /* renamed from: h */
    public int f124522h;

    /* renamed from: i */
    public int f124523i;

    /* renamed from: j */
    public int f124524j;

    /* renamed from: n */
    public DSVOrientation.InterfaceC32269a f124528n;

    /* renamed from: o */
    public boolean f124529o;

    /* renamed from: p */
    public Context f124530p;

    /* renamed from: r */
    public int f124532r;

    /* renamed from: t */
    public boolean f124534t;

    /* renamed from: w */
    public int f124537w;

    /* renamed from: x */
    public int f124538x;

    /* renamed from: y */
    @NonNull
    public final c f124539y;

    /* renamed from: z */
    public InterfaceC38901a f124540z;

    /* renamed from: q */
    public int f124531q = 300;

    /* renamed from: l */
    public int f124526l = -1;

    /* renamed from: k */
    public int f124525k = -1;

    /* renamed from: u */
    public int f124535u = 2100;

    /* renamed from: v */
    public boolean f124536v = false;

    /* renamed from: b */
    public Point f124516b = new Point();

    /* renamed from: c */
    public Point f124517c = new Point();

    /* renamed from: a */
    public Point f124515a = new Point();

    /* renamed from: m */
    public SparseArray<View> f124527m = new SparseArray<>();

    /* renamed from: A */
    public C32280c f124514A = new C32280c(this);

    /* renamed from: s */
    public int f124533s = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.a$a */
    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDxToMakeVisible(View view, int i11) {
            return C32278a.this.f124528n.mo131522b(-C32278a.this.f124524j);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDyToMakeVisible(View view, int i11) {
            return C32278a.this.f124528n.mo131519a(-C32278a.this.f124524j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public PointF computeScrollVectorForPosition(int i11) {
            return new PointF(C32278a.this.f124528n.mo131522b(C32278a.this.f124524j), C32278a.this.f124528n.mo131519a(C32278a.this.f124524j));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateTimeForScrolling(int i11) {
            return (int) (Math.max(0.01f, Math.min(Math.abs(i11), C32278a.this.f124521g) / C32278a.this.f124521g) * C32278a.this.f124531q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.a$b */
    public interface b {
        /* renamed from: a */
        int mo131548a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.a$c */
    public interface c {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f124526l = -1;
        this.f124524j = 0;
        this.f124523i = 0;
        this.f124525k = adapter2 instanceof b ? ((b) adapter2).mo131548a() : 0;
        this.f124514A.m131578e();
    }

    /* renamed from: A */
    public void m131552A(InterfaceC38901a interfaceC38901a) {
        this.f124540z = interfaceC38901a;
    }

    /* renamed from: B */
    public void m131553B(boolean z11) {
        this.f124536v = z11;
    }

    /* renamed from: C */
    public final boolean m131554C() {
        return ((float) Math.abs(this.f124523i)) >= ((float) this.f124521g) * 0.6f;
    }

    /* renamed from: E */
    public View m131556E() {
        return this.f124514A.m131576c(r0.m131574a() - 1);
    }

    /* renamed from: F */
    public void m131557F() {
        int i11 = -this.f124523i;
        this.f124524j = i11;
        if (i11 != 0) {
            m131559H();
        }
    }

    /* renamed from: G */
    public void m131558G(int i11) {
        this.f124535u = i11;
    }

    /* renamed from: H */
    public final void m131559H() {
        a aVar = new a(this.f124530p);
        aVar.setTargetPosition(this.f124525k);
        this.f124514A.m131584k(aVar);
    }

    /* renamed from: I */
    public void m131560I(int i11) {
        this.f124531q = i11;
    }

    /* renamed from: J */
    public void m131561J(int i11) {
        this.f124533s = i11;
        m131567t();
    }

    /* renamed from: K */
    public final void m131562K(int i11) {
        int i12 = this.f124525k;
        if (i12 == i11) {
            return;
        }
        this.f124524j = -this.f124523i;
        this.f124524j += Direction.fromDelta(i11 - i12).applyTo(Math.abs(i11 - this.f124525k) * this.f124521g);
        this.f124526l = i11;
        m131559H();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f124528n.mo131521a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f124528n.mo131524b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004e A[PHI: r2
  0x004e: PHI (r2v15 boolean) = (r2v13 boolean), (r2v24 boolean) binds: [B:30:0x004c, B:20:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050 A[PHI: r2
  0x0050: PHI (r2v21 boolean) = (r2v13 boolean), (r2v24 boolean) binds: [B:30:0x004c, B:20:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m131564o(int i11, RecyclerView.Recycler recycler) {
        int iAbs;
        boolean z11;
        int iAbs2;
        int iApplyTo;
        int i12;
        if (this.f124514A.m131574a() == 0) {
            return 0;
        }
        Direction directionFromDelta = Direction.fromDelta(i11);
        int i13 = this.f124524j;
        if (i13 != 0) {
            iAbs2 = Math.abs(i13);
        } else {
            boolean z12 = directionFromDelta.applyTo(this.f124523i) > 0;
            if (directionFromDelta == Direction.START && this.f124525k == 0) {
                z11 = this.f124523i == 0;
                if (z11) {
                }
            } else if (directionFromDelta == Direction.END && this.f124525k == this.f124514A.m131591r() - 1) {
                z11 = this.f124523i == 0;
                iAbs = z11 ? 0 : Math.abs(this.f124523i);
            } else {
                iAbs = z12 ? this.f124521g - Math.abs(this.f124523i) : this.f124521g + Math.abs(this.f124523i);
                z11 = false;
            }
            DiscreteScrollView.C32277d c32277d = (DiscreteScrollView.C32277d) this.f124539y;
            if (DiscreteScrollView.this.f124512d) {
                DiscreteScrollView.this.setOverScrollMode(z11 ? 0 : 2);
            }
            iAbs2 = iAbs;
        }
        if (iAbs2 <= 0) {
            return 0;
        }
        int iApplyTo2 = directionFromDelta.applyTo(Math.min(iAbs2, Math.abs(i11)));
        this.f124523i += iApplyTo2;
        int i14 = this.f124524j;
        if (i14 != 0) {
            this.f124524j = i14 - iApplyTo2;
        }
        this.f124528n.mo131525c(-iApplyTo2, this.f124514A);
        if (this.f124528n.mo131528f(this)) {
            m131570w(recycler);
        }
        float f11 = -Math.min(Math.max(-1.0f, this.f124523i / (this.f124526l != -1 ? Math.abs(this.f124523i + this.f124524j) : this.f124521g)), 1.0f);
        DiscreteScrollView.C32277d c32277d2 = (DiscreteScrollView.C32277d) this.f124539y;
        if (!DiscreteScrollView.this.f124510b.isEmpty()) {
            int currentItem = DiscreteScrollView.this.getCurrentItem();
            C32278a c32278a = DiscreteScrollView.this.f124509a;
            int i15 = c32278a.f124523i;
            if (i15 == 0) {
                iApplyTo = c32278a.f124525k;
            } else {
                int i16 = c32278a.f124526l;
                if (i16 != -1) {
                    i12 = i16;
                    if (currentItem != i12) {
                        DiscreteScrollView discreteScrollView = DiscreteScrollView.this;
                        DiscreteScrollView.m131535f(discreteScrollView, f11, currentItem, i12, discreteScrollView.m131541a(currentItem), DiscreteScrollView.this.m131541a(i12));
                    }
                } else {
                    iApplyTo = c32278a.f124525k + Direction.fromDelta(i15).applyTo(1);
                }
            }
            i12 = iApplyTo;
            if (currentItem != i12) {
            }
        }
        m131567t();
        return iApplyTo2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        int iMin = this.f124525k;
        if (iMin == -1) {
            iMin = 0;
        } else if (iMin >= i11) {
            iMin = Math.min(iMin + i12, this.f124514A.m131591r() - 1);
        }
        if (this.f124525k != iMin) {
            this.f124525k = iMin;
            this.f124534t = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f124525k = Math.min(Math.max(0, this.f124525k), this.f124514A.m131591r() - 1);
        this.f124534t = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        int iMax = this.f124525k;
        if (this.f124514A.m131591r() == 0) {
            iMax = -1;
        } else {
            int i13 = this.f124525k;
            if (i13 >= i11) {
                if (i13 < i11 + i12) {
                    this.f124525k = -1;
                }
                iMax = Math.max(0, this.f124525k - i12);
            }
        }
        if (this.f124525k != iMax) {
            this.f124525k = iMax;
            this.f124534t = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        if (this.f124529o) {
            DiscreteScrollView.C32277d c32277d = (DiscreteScrollView.C32277d) this.f124539y;
            DiscreteScrollView.this.post(new RunnableC32279b(c32277d));
            this.f124529o = false;
        } else if (this.f124534t) {
            DiscreteScrollView.m131534e(DiscreteScrollView.this);
            this.f124534t = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        this.f124525k = ((Bundle) parcelable).getInt(HLayoutManager.f82336B);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        int i11 = this.f124526l;
        if (i11 != -1) {
            this.f124525k = i11;
        }
        bundle.putInt(HLayoutManager.f82336B, this.f124525k);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i11) {
        int i12;
        RecyclerView.ViewHolder viewHolderM131541a;
        int i13;
        RecyclerView.ViewHolder viewHolderM131541a2;
        int i14 = this.f124522h;
        if (i14 == 0 && i14 != i11) {
            DiscreteScrollView.C32277d c32277d = (DiscreteScrollView.C32277d) this.f124539y;
            if (!DiscreteScrollView.this.f124510b.isEmpty() && (viewHolderM131541a2 = DiscreteScrollView.this.m131541a((i13 = DiscreteScrollView.this.f124509a.f124525k))) != null) {
                DiscreteScrollView.m131536g(DiscreteScrollView.this, viewHolderM131541a2, i13);
            }
        }
        if (i11 == 0) {
            int i15 = this.f124526l;
            if (i15 != -1) {
                this.f124525k = i15;
                this.f124526l = -1;
                this.f124523i = 0;
            }
            Direction directionFromDelta = Direction.fromDelta(this.f124523i);
            if (Math.abs(this.f124523i) == this.f124521g) {
                this.f124525k += directionFromDelta.applyTo(1);
                this.f124523i = 0;
            }
            this.f124524j = m131554C() ? Direction.fromDelta(this.f124523i).applyTo(this.f124521g - Math.abs(this.f124523i)) : -this.f124523i;
            if (this.f124524j != 0) {
                m131559H();
                return;
            }
            DiscreteScrollView.C32277d c32277d2 = (DiscreteScrollView.C32277d) this.f124539y;
            if ((!DiscreteScrollView.this.f124511c.isEmpty() || !DiscreteScrollView.this.f124510b.isEmpty()) && (viewHolderM131541a = DiscreteScrollView.this.m131541a((i12 = DiscreteScrollView.this.f124509a.f124525k))) != null) {
                DiscreteScrollView.m131539j(DiscreteScrollView.this, viewHolderM131541a, i12);
                DiscreteScrollView.m131540k(DiscreteScrollView.this, viewHolderM131541a, i12);
            }
        } else if (i11 == 1) {
            int iAbs = Math.abs(this.f124523i);
            int i16 = this.f124521g;
            if (iAbs > i16) {
                int i17 = this.f124523i;
                int i18 = i17 / i16;
                this.f124525k += i18;
                this.f124523i = i17 - (i18 * i16);
            }
            if (m131554C()) {
                this.f124525k += Direction.fromDelta(this.f124523i).applyTo(1);
                this.f124523i = -Direction.fromDelta(this.f124523i).applyTo(this.f124521g - Math.abs(this.f124523i));
            }
            this.f124526l = -1;
            this.f124524j = 0;
        }
        this.f124522h = i11;
    }

    /* renamed from: r */
    public View m131566r() {
        return this.f124514A.m131576c(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        if (this.f124525k == i11) {
            return;
        }
        this.f124525k = i11;
        this.f124514A.m131587n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i11) {
        if (this.f124525k == i11 || this.f124526l != -1) {
            return;
        }
        if (i11 < 0 || i11 >= state.getItemCount()) {
            throw new IllegalArgumentException(String.format(Locale.US, "target position out of bounds: position=%d, itemCount=%d", Integer.valueOf(i11), Integer.valueOf(state.getItemCount())));
        }
        if (this.f124525k == -1) {
            this.f124525k = i11;
        } else {
            m131562K(i11);
        }
    }

    /* renamed from: t */
    public void m131567t() {
        if (this.f124540z != null) {
            int i11 = this.f124521g * this.f124533s;
            for (int i12 = 0; i12 < this.f124514A.m131574a(); i12++) {
                View viewM131576c = this.f124514A.m131576c(i12);
                this.f124540z.m158851a(viewM131576c, Math.min(Math.max(-1.0f, this.f124528n.mo131527e(this.f124516b, getDecoratedLeft(viewM131576c) + this.f124518d, getDecoratedTop(viewM131576c) + this.f124519e) / i11), 1.0f));
            }
        }
    }

    /* renamed from: u */
    public void m131568u(int i11) {
        this.f124532r = i11;
        this.f124520f = this.f124521g * i11;
        this.f124514A.m131587n();
    }

    /* renamed from: v */
    public void m131569v(int i11, int i12) {
        int iMo131530h = this.f124528n.mo131530h(i11, i12);
        int iApplyTo = this.f124525k + Direction.fromDelta(iMo131530h).applyTo(this.f124536v ? Math.abs(iMo131530h / this.f124535u) : 1);
        int iM131591r = this.f124514A.m131591r();
        int i13 = this.f124525k;
        if (i13 == 0 || iApplyTo >= 0) {
            int i14 = iM131591r - 1;
            if (i13 != i14 && iApplyTo >= iM131591r) {
                iApplyTo = i14;
            }
        } else {
            iApplyTo = 0;
        }
        if (iMo131530h * this.f124523i >= 0 && iApplyTo >= 0 && iApplyTo < this.f124514A.m131591r()) {
            m131562K(iApplyTo);
            return;
        }
        int i15 = -this.f124523i;
        this.f124524j = i15;
        if (i15 != 0) {
            m131559H();
        }
    }

    /* renamed from: w */
    public void m131570w(RecyclerView.Recycler recycler) {
        this.f124527m.clear();
        for (int i11 = 0; i11 < this.f124514A.m131574a(); i11++) {
            View viewM131576c = this.f124514A.m131576c(i11);
            this.f124527m.put(this.f124514A.m131592s(viewM131576c), viewM131576c);
        }
        for (int i12 = 0; i12 < this.f124527m.size(); i12++) {
            this.f124514A.m131589p(this.f124527m.valueAt(i12));
        }
        this.f124528n.mo131526d(this.f124516b, this.f124523i, this.f124517c);
        int iMo131520a = this.f124528n.mo131520a(this.f124514A.m131593t(), this.f124514A.m131585l());
        if (this.f124528n.mo131531i(this.f124517c, this.f124518d, this.f124519e, iMo131520a, this.f124520f)) {
            m131571x(recycler, this.f124525k, this.f124517c);
        }
        m131572y(recycler, Direction.START, iMo131520a);
        m131572y(recycler, Direction.END, iMo131520a);
        for (int i13 = 0; i13 < this.f124527m.size(); i13++) {
            View viewValueAt = this.f124527m.valueAt(i13);
            this.f124514A.getClass();
            recycler.recycleView(viewValueAt);
        }
        this.f124527m.clear();
    }

    /* renamed from: x */
    public void m131571x(RecyclerView.Recycler recycler, int i11, Point point) {
        if (i11 < 0) {
            return;
        }
        View view = this.f124527m.get(i11);
        if (view != null) {
            this.f124514A.m131580g(view);
            this.f124527m.remove(i11);
            return;
        }
        View viewM131577d = this.f124514A.m131577d(i11, recycler);
        C32280c c32280c = this.f124514A;
        int i12 = point.x;
        int i13 = this.f124518d;
        int i14 = point.y;
        int i15 = this.f124519e;
        c32280c.m131581h(viewM131577d, i12 - i13, i14 - i15, i12 + i13, i14 + i15);
    }

    /* renamed from: y */
    public final void m131572y(RecyclerView.Recycler recycler, Direction direction, int i11) {
        int iApplyTo = direction.applyTo(1);
        int i12 = this.f124526l;
        boolean z11 = i12 == -1 || !direction.sameAs(i12 - this.f124525k);
        Point point = this.f124515a;
        Point point2 = this.f124517c;
        point.set(point2.x, point2.y);
        int i13 = this.f124525k;
        while (true) {
            i13 += iApplyTo;
            if (i13 < 0 || i13 >= this.f124514A.m131591r()) {
                return;
            }
            if (i13 == this.f124526l) {
                z11 = true;
            }
            this.f124528n.mo131529g(direction, this.f124521g, this.f124515a);
            if (this.f124528n.mo131531i(this.f124515a, this.f124518d, this.f124519e, i11, this.f124520f)) {
                m131571x(recycler, i13, this.f124515a);
            } else if (z11) {
                return;
            }
        }
    }

    public C32278a(@NonNull Context context, @NonNull c cVar, @NonNull DSVOrientation dSVOrientation) {
        this.f124530p = context;
        this.f124539y = cVar;
        this.f124528n = dSVOrientation.createHelper();
    }

    /* renamed from: D */
    public final int m131555D(RecyclerView.State state) {
        int iM131565p = m131565p(state);
        return (this.f124525k * iM131565p) + ((int) ((this.f124523i / this.f124521g) * iM131565p));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m131565p(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m131555D(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m131563n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m131565p(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m131555D(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m131563n();
    }

    /* renamed from: n */
    public final int m131563n() {
        if (getItemCount() == 0) {
            return 0;
        }
        return this.f124521g * (getItemCount() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.f124514A.m131574a() > 0) {
            AccessibilityRecordCompat accessibilityRecordCompatAsRecord = AccessibilityEventCompat.asRecord(accessibilityEvent);
            accessibilityRecordCompatAsRecord.setFromIndex(getPosition(m131566r()));
            accessibilityRecordCompatAsRecord.setToIndex(getPosition(m131556E()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z11;
        if (state.getItemCount() == 0) {
            this.f124514A.m131590q(recycler);
            this.f124526l = -1;
            this.f124525k = -1;
            this.f124524j = 0;
            this.f124523i = 0;
            return;
        }
        int i11 = this.f124525k;
        if (i11 == -1 || i11 >= state.getItemCount()) {
            this.f124525k = 0;
        }
        if (!state.isMeasuring() && (this.f124514A.m131593t() != this.f124537w || this.f124514A.m131585l() != this.f124538x)) {
            this.f124537w = this.f124514A.m131593t();
            this.f124538x = this.f124514A.m131585l();
            this.f124514A.m131578e();
        }
        this.f124516b.set(this.f124514A.m131593t() / 2, this.f124514A.m131585l() / 2);
        if (!this.f124529o) {
            if (this.f124514A.m131574a() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f124529o = z11;
            if (z11) {
                View viewM131577d = this.f124514A.m131577d(0, recycler);
                int iM131586m = this.f124514A.m131586m(viewM131577d);
                int iM131575b = this.f124514A.m131575b(viewM131577d);
                this.f124518d = iM131586m / 2;
                this.f124519e = iM131575b / 2;
                int iMo131523b = this.f124528n.mo131523b(iM131586m, iM131575b);
                this.f124521g = iMo131523b;
                this.f124520f = iMo131523b * this.f124532r;
                this.f124514A.m131582i(viewM131577d, recycler);
            }
        }
        this.f124514A.m131583j(recycler);
        m131570w(recycler);
        m131567t();
    }

    /* renamed from: p */
    public final int m131565p(RecyclerView.State state) {
        if (getItemCount() == 0) {
            return 0;
        }
        return (int) (m131563n() / getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m131564o(i11, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m131564o(i11, recycler);
    }

    /* renamed from: z */
    public void m131573z(DSVOrientation dSVOrientation) {
        this.f124528n = dSVOrientation.createHelper();
        this.f124514A.m131578e();
        this.f124514A.m131587n();
    }
}
