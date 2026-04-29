package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.touch.DefaultItemTouchHelper;
import com.yanzhenjie.recyclerview.widget.DefaultLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37619a;
import m30.C37625g;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import n30.InterfaceC37865b;
import n30.InterfaceC37866c;
import n30.InterfaceC37867d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SwipeRecyclerView extends RecyclerView {

    /* renamed from: A */
    public static final int f124390A = -1;

    /* renamed from: B */
    public static final int f124391B = -1;

    /* renamed from: z */
    public static final int f124392z = 1;

    /* renamed from: a */
    public int f124393a;

    /* renamed from: b */
    public SwipeMenuLayout f124394b;

    /* renamed from: c */
    public int f124395c;

    /* renamed from: d */
    public int f124396d;

    /* renamed from: e */
    public int f124397e;

    /* renamed from: f */
    public boolean f124398f;

    /* renamed from: g */
    public DefaultItemTouchHelper f124399g;

    /* renamed from: h */
    public InterfaceC37626h f124400h;

    /* renamed from: i */
    public InterfaceC37623e f124401i;

    /* renamed from: j */
    public InterfaceC37621c f124402j;

    /* renamed from: k */
    public InterfaceC37622d f124403k;

    /* renamed from: l */
    public C37619a f124404l;

    /* renamed from: m */
    public boolean f124405m;

    /* renamed from: n */
    public List<Integer> f124406n;

    /* renamed from: o */
    public RecyclerView.AdapterDataObserver f124407o;

    /* renamed from: p */
    public List<View> f124408p;

    /* renamed from: q */
    public List<View> f124409q;

    /* renamed from: r */
    public int f124410r;

    /* renamed from: s */
    public boolean f124411s;

    /* renamed from: t */
    public boolean f124412t;

    /* renamed from: u */
    public boolean f124413u;

    /* renamed from: v */
    public boolean f124414v;

    /* renamed from: w */
    public boolean f124415w;

    /* renamed from: x */
    public InterfaceC32250h f124416x;

    /* renamed from: y */
    public InterfaceC32249g f124417y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$a */
    public class C32243a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f124418a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f124419b;

        public C32243a(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.f124418a = gridLayoutManager;
            this.f124419b = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            if (SwipeRecyclerView.this.f124404l.m154640z(i11) || SwipeRecyclerView.this.f124404l.m154639y(i11)) {
                return this.f124418a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f124419b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i11 - SwipeRecyclerView.this.getHeaderCount());
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$b */
    public class C32244b extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            SwipeRecyclerView.this.f124404l.notifyItemRangeChanged(i11 + SwipeRecyclerView.this.getHeaderCount(), i12);
        }

        public C32244b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            SwipeRecyclerView.this.f124404l.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            SwipeRecyclerView.this.f124404l.notifyItemRangeInserted(i11 + SwipeRecyclerView.this.getHeaderCount(), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i11, int i12, int i13) {
            SwipeRecyclerView.this.f124404l.notifyItemMoved(i11 + SwipeRecyclerView.this.getHeaderCount(), i12 + SwipeRecyclerView.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            SwipeRecyclerView.this.f124404l.notifyItemRangeRemoved(i11 + SwipeRecyclerView.this.getHeaderCount(), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12, Object obj) {
            SwipeRecyclerView.this.f124404l.notifyItemRangeChanged(i11 + SwipeRecyclerView.this.getHeaderCount(), i12, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$c */
    public @interface InterfaceC32245c {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$d */
    public static class C32246d implements InterfaceC37621c {

        /* renamed from: a */
        public SwipeRecyclerView f124422a;

        /* renamed from: b */
        public InterfaceC37621c f124423b;

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int i11) {
            int headerCount = i11 - this.f124422a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124423b.mo20919a(view, headerCount);
            }
        }

        public C32246d(SwipeRecyclerView swipeRecyclerView, InterfaceC37621c interfaceC37621c) {
            this.f124422a = swipeRecyclerView;
            this.f124423b = interfaceC37621c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$e */
    public static class C32247e implements InterfaceC37622d {

        /* renamed from: a */
        public SwipeRecyclerView f124424a;

        /* renamed from: b */
        public InterfaceC37622d f124425b;

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int i11) {
            int headerCount = i11 - this.f124424a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124425b.mo23858m(view, headerCount);
            }
        }

        public C32247e(SwipeRecyclerView swipeRecyclerView, InterfaceC37622d interfaceC37622d) {
            this.f124424a = swipeRecyclerView;
            this.f124425b = interfaceC37622d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$f */
    public static class C32248f implements InterfaceC37623e {

        /* renamed from: a */
        public SwipeRecyclerView f124426a;

        /* renamed from: b */
        public InterfaceC37623e f124427b;

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g c37625g, int i11) {
            int headerCount = i11 - this.f124426a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124427b.mo23861a7(c37625g, headerCount);
            }
        }

        public C32248f(SwipeRecyclerView swipeRecyclerView, InterfaceC37623e interfaceC37623e) {
            this.f124426a = swipeRecyclerView;
            this.f124427b = interfaceC37623e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$g */
    public interface InterfaceC32249g {
        /* renamed from: b */
        void mo26576b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$h */
    public interface InterfaceC32250h {
        /* renamed from: a */
        void mo31679a(InterfaceC32249g interfaceC32249g);

        /* renamed from: f */
        void mo31684f();

        /* renamed from: g */
        void mo31685g(boolean z11, boolean z12);

        /* renamed from: h */
        void mo31686h(int i11, String str);
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: n */
    public void m131416n(int i11, String str) {
        this.f124411s = false;
        this.f124413u = true;
        InterfaceC32250h interfaceC32250h = this.f124416x;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31686h(i11, str);
        }
    }

    /* renamed from: o */
    public final void m131417o(boolean z11, boolean z12) {
        this.f124411s = false;
        this.f124413u = false;
        this.f124414v = z11;
        this.f124415w = z12;
        InterfaceC32250h interfaceC32250h = this.f124416x;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31685g(z11, z12);
        }
    }

    /* renamed from: t */
    public void m131422t(int i11) {
        m131424v(i11, 1, 200);
    }

    /* renamed from: u */
    public void m131423u(int i11, int i12) {
        m131424v(i11, 1, i12);
    }

    /* renamed from: w */
    public void m131425w(int i11) {
        m131424v(i11, -1, 200);
    }

    /* renamed from: x */
    public void m131426x(int i11, int i12) {
        m131424v(i11, -1, i12);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m131403d(String str) {
        if (this.f124404l != null) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: e */
    private void m131404e() {
        if (this.f124413u) {
            return;
        }
        if (!this.f124412t) {
            InterfaceC32250h interfaceC32250h = this.f124416x;
            if (interfaceC32250h != null) {
                interfaceC32250h.mo31679a(this.f124417y);
                return;
            }
            return;
        }
        if (this.f124411s || this.f124414v || !this.f124415w) {
            return;
        }
        this.f124411s = true;
        InterfaceC32250h interfaceC32250h2 = this.f124416x;
        if (interfaceC32250h2 != null) {
            interfaceC32250h2.mo31684f();
        }
        InterfaceC32249g interfaceC32249g = this.f124417y;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    /* renamed from: g */
    private View m131405g(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    arrayList.add(viewGroup.getChildAt(i11));
                }
            }
        }
        return view;
    }

    /* renamed from: h */
    private boolean m131406h(int i11, int i12, boolean z11) {
        int i13 = this.f124396d - i11;
        int i14 = this.f124397e - i12;
        if (Math.abs(i13) > this.f124393a && Math.abs(i13) > Math.abs(i14)) {
            return false;
        }
        if (Math.abs(i14) >= this.f124393a || Math.abs(i13) >= this.f124393a) {
            return z11;
        }
        return false;
    }

    /* renamed from: i */
    private void m131407i() {
        if (this.f124399g == null) {
            DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
            this.f124399g = defaultItemTouchHelper;
            defaultItemTouchHelper.attachToRecyclerView(this);
        }
    }

    /* renamed from: A */
    public void m131408A() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        m131409b(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    /* renamed from: b */
    public void m131409b(View view) {
        this.f124409q.add(view);
        C37619a c37619a = this.f124404l;
        if (c37619a != null) {
            c37619a.m154632q(view);
        }
    }

    /* renamed from: c */
    public void m131410c(View view) {
        this.f124408p.add(view);
        C37619a c37619a = this.f124404l;
        if (c37619a != null) {
            c37619a.m154634s(view);
        }
    }

    /* renamed from: f */
    public int m131411f(int i11) {
        C37619a c37619a = this.f124404l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.getItemViewType(i11);
    }

    public int getFooterCount() {
        C37619a c37619a = this.f124404l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154635u();
    }

    public int getHeaderCount() {
        C37619a c37619a = this.f124404l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154636v();
    }

    public RecyclerView.Adapter getOriginAdapter() {
        C37619a c37619a = this.f124404l;
        if (c37619a == null) {
            return null;
        }
        return c37619a.m154637w();
    }

    /* renamed from: l */
    public boolean m131414l() {
        return this.f124405m;
    }

    /* renamed from: m */
    public boolean m131415m(int i11) {
        return !this.f124406n.contains(Integer.valueOf(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i11) {
        this.f124410r = i11;
    }

    /* renamed from: p */
    public void m131418p(View view) {
        this.f124409q.remove(view);
        C37619a c37619a = this.f124404l;
        if (c37619a != null) {
            c37619a.m154625C(view);
        }
    }

    /* renamed from: q */
    public void m131419q(View view) {
        this.f124408p.remove(view);
        C37619a c37619a = this.f124404l;
        if (c37619a != null) {
            c37619a.m154626D(view);
        }
    }

    /* renamed from: r */
    public void m131420r(int i11, boolean z11) {
        if (z11) {
            if (this.f124406n.contains(Integer.valueOf(i11))) {
                this.f124406n.remove(Integer.valueOf(i11));
            }
        } else {
            if (this.f124406n.contains(Integer.valueOf(i11))) {
                return;
            }
            this.f124406n.add(Integer.valueOf(i11));
        }
    }

    /* renamed from: s */
    public void m131421s() {
        SwipeMenuLayout swipeMenuLayout = this.f124394b;
        if (swipeMenuLayout == null || !swipeMenuLayout.mo131385l()) {
            return;
        }
        this.f124394b.mo131378e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        C37619a c37619a = this.f124404l;
        if (c37619a != null) {
            c37619a.m154637w().unregisterAdapterDataObserver(this.f124407o);
        }
        if (adapter == null) {
            this.f124404l = null;
        } else {
            adapter.registerAdapterDataObserver(this.f124407o);
            C37619a c37619a2 = new C37619a(getContext(), adapter);
            this.f124404l = c37619a2;
            c37619a2.m154627E(this.f124402j);
            this.f124404l.m154628F(this.f124403k);
            this.f124404l.m154630H(this.f124400h);
            this.f124404l.m154629G(this.f124401i);
            if (this.f124408p.size() > 0) {
                Iterator<View> it = this.f124408p.iterator();
                while (it.hasNext()) {
                    this.f124404l.m154633r(it.next());
                }
            }
            if (this.f124409q.size() > 0) {
                Iterator<View> it2 = this.f124409q.iterator();
                while (it2.hasNext()) {
                    this.f124404l.m154631p(it2.next());
                }
            }
        }
        super.setAdapter(this.f124404l);
    }

    public void setAutoLoadMore(boolean z11) {
        this.f124412t = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C32243a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(InterfaceC32249g interfaceC32249g) {
        this.f124417y = interfaceC32249g;
    }

    public void setLoadMoreView(InterfaceC32250h interfaceC32250h) {
        this.f124416x = interfaceC32250h;
    }

    public void setOnItemClickListener(InterfaceC37621c interfaceC37621c) {
        if (interfaceC37621c == null) {
            return;
        }
        m131403d("Cannot set item click listener, setAdapter has already been called.");
        this.f124402j = new C32246d(this, interfaceC37621c);
    }

    public void setOnItemLongClickListener(InterfaceC37622d interfaceC37622d) {
        if (interfaceC37622d == null) {
            return;
        }
        m131403d("Cannot set item long click listener, setAdapter has already been called.");
        this.f124403k = new C32247e(this, interfaceC37622d);
    }

    public void setOnItemMenuClickListener(InterfaceC37623e interfaceC37623e) {
        if (interfaceC37623e == null) {
            return;
        }
        m131403d("Cannot set menu item click listener, setAdapter has already been called.");
        this.f124401i = new C32248f(this, interfaceC37623e);
    }

    public void setSwipeItemMenuEnabled(boolean z11) {
        this.f124405m = z11;
    }

    public void setSwipeMenuCreator(InterfaceC37626h interfaceC37626h) {
        if (interfaceC37626h == null) {
            return;
        }
        m131403d("Cannot set menu creator, setAdapter has already been called.");
        this.f124400h = interfaceC37626h;
    }

    /* renamed from: v */
    public void m131424v(int i11, int i12, int i13) {
        SwipeMenuLayout swipeMenuLayout = this.f124394b;
        if (swipeMenuLayout != null && swipeMenuLayout.mo131385l()) {
            this.f124394b.mo131378e();
        }
        int headerCount = i11 + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View viewM131405g = m131405g(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (viewM131405g instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) viewM131405g;
                this.f124394b = swipeMenuLayout2;
                if (i12 == -1) {
                    this.f124395c = headerCount;
                    swipeMenuLayout2.mo131380g(i13);
                } else if (i12 == 1) {
                    this.f124395c = headerCount;
                    swipeMenuLayout2.mo131386m(i13);
                }
            }
        }
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f124395c = -1;
        this.f124405m = true;
        this.f124406n = new ArrayList();
        this.f124407o = new C32244b();
        this.f124408p = new ArrayList();
        this.f124409q = new ArrayList();
        this.f124410r = -1;
        this.f124411s = false;
        this.f124412t = true;
        this.f124413u = false;
        this.f124414v = true;
        this.f124415w = false;
        this.f124393a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* renamed from: j */
    public boolean m131412j() {
        m131407i();
        return this.f124399g.m131472d();
    }

    /* renamed from: k */
    public boolean m131413k() {
        m131407i();
        return this.f124399g.m131473e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r1 != 3) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        boolean z11;
        SwipeMenuLayout swipeMenuLayout2;
        ViewParent parent;
        boolean z12;
        boolean z13;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (!this.f124398f && this.f124400h != null) {
            boolean z14 = true;
            if (motionEvent.getPointerCount() > 1) {
                return true;
            }
            int action = motionEvent.getAction();
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            int childAdapterPosition = getChildAdapterPosition(findChildViewUnder(x11, y11));
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                View viewM131405g = m131405g(viewHolderFindViewHolderForAdapterPosition.itemView);
                if (viewM131405g instanceof SwipeMenuLayout) {
                    swipeMenuLayout = (SwipeMenuLayout) viewM131405g;
                } else {
                    swipeMenuLayout = null;
                }
                if (this.f124405m && !this.f124406n.contains(Integer.valueOf(childAdapterPosition))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (swipeMenuLayout != null) {
                    swipeMenuLayout.setSwipeEnable(z11);
                }
                if (z11) {
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                zOnInterceptTouchEvent = m131406h(x11, y11, zOnInterceptTouchEvent);
                                if (this.f124394b == null || (parent = getParent()) == null) {
                                    return zOnInterceptTouchEvent;
                                }
                                int i11 = this.f124396d - x11;
                                if (i11 > 0 && (this.f124394b.m131395v() || this.f124394b.mo131374a())) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (i11 < 0 && (this.f124394b.m131394u() || this.f124394b.mo131375b())) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (!z12 && !z13) {
                                    z14 = false;
                                }
                                parent.requestDisallowInterceptTouchEvent(z14);
                            }
                        }
                        return m131406h(x11, y11, zOnInterceptTouchEvent);
                    }
                    this.f124396d = x11;
                    this.f124397e = y11;
                    if (childAdapterPosition != this.f124395c && (swipeMenuLayout2 = this.f124394b) != null && swipeMenuLayout2.mo131385l()) {
                        this.f124394b.mo131378e();
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        this.f124394b = null;
                        this.f124395c = -1;
                        return z14;
                    }
                    if (swipeMenuLayout != null) {
                        this.f124394b = swipeMenuLayout;
                        this.f124395c = childAdapterPosition;
                    }
                    return z14;
                }
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i11, int i12) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i13 = this.f124410r;
                if (i13 == 1 || i13 == 2) {
                    m131404e();
                    return;
                }
                return;
            }
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int itemCount2 = layoutManager.getItemCount();
            if (itemCount2 > 0) {
                int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
                if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + 1) {
                    int i14 = this.f124410r;
                    if (i14 == 1 || i14 == 2) {
                        m131404e();
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        if (motionEvent.getAction() == 2 && (swipeMenuLayout = this.f124394b) != null && swipeMenuLayout.mo131385l()) {
            this.f124394b.mo131378e();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setItemViewSwipeEnabled(boolean z11) {
        m131407i();
        this.f124398f = z11;
        this.f124399g.m131474f(z11);
    }

    public void setLongPressDragEnabled(boolean z11) {
        m131407i();
        this.f124399g.m131475g(z11);
    }

    public void setOnItemMoveListener(InterfaceC37865b interfaceC37865b) {
        m131407i();
        this.f124399g.m131476h(interfaceC37865b);
    }

    public void setOnItemMovementListener(InterfaceC37866c interfaceC37866c) {
        m131407i();
        this.f124399g.m131477i(interfaceC37866c);
    }

    public void setOnItemStateChangedListener(InterfaceC37867d interfaceC37867d) {
        m131407i();
        this.f124399g.m131478j(interfaceC37867d);
    }

    /* renamed from: y */
    public void m131427y(RecyclerView.ViewHolder viewHolder) {
        m131407i();
        this.f124399g.startDrag(viewHolder);
    }

    /* renamed from: z */
    public void m131428z(RecyclerView.ViewHolder viewHolder) {
        m131407i();
        this.f124399g.startSwipe(viewHolder);
    }
}
