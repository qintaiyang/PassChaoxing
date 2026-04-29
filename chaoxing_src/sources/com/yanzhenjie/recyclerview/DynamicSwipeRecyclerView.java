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
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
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
public class DynamicSwipeRecyclerView extends RecyclerView {

    /* renamed from: A */
    public static final int f124319A = 1;

    /* renamed from: B */
    public static final int f124320B = -1;

    /* renamed from: C */
    public static final int f124321C = -1;

    /* renamed from: a */
    public int f124322a;

    /* renamed from: b */
    public SwipeMenuLayout f124323b;

    /* renamed from: c */
    public int f124324c;

    /* renamed from: d */
    public int f124325d;

    /* renamed from: e */
    public int f124326e;

    /* renamed from: f */
    public boolean f124327f;

    /* renamed from: g */
    public DefaultItemTouchHelper f124328g;

    /* renamed from: h */
    public InterfaceC37626h f124329h;

    /* renamed from: i */
    public InterfaceC37623e f124330i;

    /* renamed from: j */
    public InterfaceC37621c f124331j;

    /* renamed from: k */
    public InterfaceC37622d f124332k;

    /* renamed from: l */
    public C37619a f124333l;

    /* renamed from: m */
    public boolean f124334m;

    /* renamed from: n */
    public List<Integer> f124335n;

    /* renamed from: o */
    public int f124336o;

    /* renamed from: p */
    public RecyclerView.AdapterDataObserver f124337p;

    /* renamed from: q */
    public List<View> f124338q;

    /* renamed from: r */
    public List<View> f124339r;

    /* renamed from: s */
    public int f124340s;

    /* renamed from: t */
    public boolean f124341t;

    /* renamed from: u */
    public boolean f124342u;

    /* renamed from: v */
    public boolean f124343v;

    /* renamed from: w */
    public boolean f124344w;

    /* renamed from: x */
    public boolean f124345x;

    /* renamed from: y */
    public SwipeRecyclerView.InterfaceC32250h f124346y;

    /* renamed from: z */
    public SwipeRecyclerView.InterfaceC32249g f124347z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$a */
    public class C32234a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f124348a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f124349b;

        public C32234a(final GridLayoutManager val$gridLayoutManager, final GridLayoutManager.SpanSizeLookup val$spanSizeLookupHolder) {
            this.f124348a = val$gridLayoutManager;
            this.f124349b = val$spanSizeLookupHolder;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            if (DynamicSwipeRecyclerView.this.f124333l.m154640z(position) || DynamicSwipeRecyclerView.this.f124333l.m154639y(position)) {
                return this.f124348a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f124349b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(position - DynamicSwipeRecyclerView.this.getHeaderCount());
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$b */
    public class C32235b extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            DynamicSwipeRecyclerView.this.f124333l.notifyItemRangeChanged(positionStart + DynamicSwipeRecyclerView.this.getHeaderCount(), itemCount);
        }

        public C32235b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            DynamicSwipeRecyclerView.this.f124333l.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            DynamicSwipeRecyclerView.this.f124333l.notifyItemRangeInserted(positionStart + DynamicSwipeRecyclerView.this.getHeaderCount(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            DynamicSwipeRecyclerView.this.f124333l.notifyItemMoved(fromPosition + DynamicSwipeRecyclerView.this.getHeaderCount(), toPosition + DynamicSwipeRecyclerView.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            DynamicSwipeRecyclerView.this.f124333l.notifyItemRangeRemoved(positionStart + DynamicSwipeRecyclerView.this.getHeaderCount(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount, Object payload) {
            DynamicSwipeRecyclerView.this.f124333l.notifyItemRangeChanged(positionStart + DynamicSwipeRecyclerView.this.getHeaderCount(), itemCount, payload);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$c */
    public @interface InterfaceC32236c {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$d */
    public static class C32237d implements InterfaceC37621c {

        /* renamed from: a */
        public DynamicSwipeRecyclerView f124352a;

        /* renamed from: b */
        public InterfaceC37621c f124353b;

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            int headerCount = position - this.f124352a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124353b.mo20919a(itemView, headerCount);
            }
        }

        public C32237d(DynamicSwipeRecyclerView recyclerView, InterfaceC37621c listener) {
            this.f124352a = recyclerView;
            this.f124353b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$e */
    public static class C32238e implements InterfaceC37622d {

        /* renamed from: a */
        public DynamicSwipeRecyclerView f124354a;

        /* renamed from: b */
        public InterfaceC37622d f124355b;

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View itemView, int position) {
            int headerCount = position - this.f124354a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124355b.mo23858m(itemView, headerCount);
            }
        }

        public C32238e(DynamicSwipeRecyclerView recyclerView, InterfaceC37622d listener) {
            this.f124354a = recyclerView;
            this.f124355b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$f */
    public static class C32239f implements InterfaceC37623e {

        /* renamed from: a */
        public DynamicSwipeRecyclerView f124356a;

        /* renamed from: b */
        public InterfaceC37623e f124357b;

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            int headerCount = position - this.f124356a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124357b.mo23861a7(menuBridge, headerCount);
            }
        }

        public C32239f(DynamicSwipeRecyclerView recyclerView, InterfaceC37623e listener) {
            this.f124356a = recyclerView;
            this.f124357b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$g */
    public interface InterfaceC32240g {
        /* renamed from: b */
        void m131344b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView$h */
    public interface InterfaceC32241h {
        /* renamed from: a */
        void m131345a(SwipeRecyclerView.InterfaceC32249g loadMoreListener);

        /* renamed from: f */
        void m131346f();

        /* renamed from: g */
        void m131347g(boolean dataEmpty, boolean hasMore);

        /* renamed from: h */
        void m131348h(int errorCode, String errorMessage);
    }

    public DynamicSwipeRecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: n */
    public void m131331n(int errorCode, String errorMessage) {
        this.f124341t = false;
        this.f124343v = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124346y;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31686h(errorCode, errorMessage);
        }
    }

    /* renamed from: o */
    public final void m131332o(boolean dataEmpty, boolean hasMore) {
        this.f124341t = false;
        this.f124343v = false;
        this.f124344w = dataEmpty;
        this.f124345x = hasMore;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124346y;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31685g(dataEmpty, hasMore);
        }
    }

    /* renamed from: t */
    public void m131337t(int position) {
        m131339v(position, 1, 200);
    }

    /* renamed from: u */
    public void m131338u(int position, int duration) {
        m131339v(position, 1, duration);
    }

    /* renamed from: w */
    public void m131340w(int position) {
        m131339v(position, -1, 200);
    }

    /* renamed from: x */
    public void m131341x(int position, int duration) {
        m131339v(position, -1, duration);
    }

    public DynamicSwipeRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    private void m131318e() {
        if (this.f124343v) {
            return;
        }
        if (!this.f124342u) {
            SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124346y;
            if (interfaceC32250h != null) {
                interfaceC32250h.mo31679a(this.f124347z);
                return;
            }
            return;
        }
        if (this.f124341t || this.f124344w || !this.f124345x) {
            return;
        }
        this.f124341t = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h2 = this.f124346y;
        if (interfaceC32250h2 != null) {
            interfaceC32250h2.mo31684f();
        }
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f124347z;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    /* renamed from: A */
    public void m131319A() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        m131320b(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    /* renamed from: b */
    public void m131320b(View view) {
        this.f124339r.add(view);
        C37619a c37619a = this.f124333l;
        if (c37619a != null) {
            c37619a.m154632q(view);
        }
    }

    /* renamed from: c */
    public void m131321c(View view) {
        this.f124338q.add(view);
        C37619a c37619a = this.f124333l;
        if (c37619a != null) {
            c37619a.m154634s(view);
        }
    }

    /* renamed from: d */
    public final void m131322d(String message) {
        if (this.f124333l != null) {
            throw new IllegalStateException(message);
        }
    }

    /* renamed from: f */
    public int m131323f(int position) {
        C37619a c37619a = this.f124333l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.getItemViewType(position);
    }

    /* renamed from: g */
    public final View m131324g(View itemView) {
        if (itemView instanceof SwipeMenuLayout) {
            return itemView;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(itemView);
        while (!arrayList.isEmpty()) {
            View view = (View) arrayList.remove(0);
            if (view instanceof ViewGroup) {
                if (view instanceof SwipeMenuLayout) {
                    return view;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    arrayList.add(viewGroup.getChildAt(i11));
                }
            }
        }
        return itemView;
    }

    public int getFooterCount() {
        C37619a c37619a = this.f124333l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154635u();
    }

    public int getHeaderCount() {
        C37619a c37619a = this.f124333l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154636v();
    }

    public RecyclerView.Adapter getOriginAdapter() {
        C37619a c37619a = this.f124333l;
        if (c37619a == null) {
            return null;
        }
        return c37619a.m154637w();
    }

    /* renamed from: h */
    public final boolean m131325h(int x11, int y11, boolean defaultValue) {
        int i11 = this.f124325d - x11;
        int i12 = this.f124326e - y11;
        if (Math.abs(i11) > this.f124322a && Math.abs(i11) > Math.abs(i12)) {
            return false;
        }
        if (Math.abs(i12) >= this.f124322a || Math.abs(i11) >= this.f124322a) {
            return defaultValue;
        }
        return false;
    }

    /* renamed from: i */
    public final void m131326i() {
        if (this.f124328g == null) {
            DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
            this.f124328g = defaultItemTouchHelper;
            defaultItemTouchHelper.attachToRecyclerView(this);
        }
    }

    /* renamed from: l */
    public boolean m131329l() {
        return this.f124334m;
    }

    /* renamed from: m */
    public boolean m131330m(int position) {
        return !this.f124335n.contains(Integer.valueOf(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        this.f124340s = state;
    }

    /* renamed from: p */
    public void m131333p(View view) {
        this.f124339r.remove(view);
        C37619a c37619a = this.f124333l;
        if (c37619a != null) {
            c37619a.m154625C(view);
        }
    }

    /* renamed from: q */
    public void m131334q(View view) {
        this.f124338q.remove(view);
        C37619a c37619a = this.f124333l;
        if (c37619a != null) {
            c37619a.m154626D(view);
        }
    }

    /* renamed from: r */
    public void m131335r(int position, boolean enabled) {
        if (enabled) {
            if (this.f124335n.contains(Integer.valueOf(position))) {
                this.f124335n.remove(Integer.valueOf(position));
            }
        } else {
            if (this.f124335n.contains(Integer.valueOf(position))) {
                return;
            }
            this.f124335n.add(Integer.valueOf(position));
        }
    }

    /* renamed from: s */
    public void m131336s() {
        SwipeMenuLayout swipeMenuLayout = this.f124323b;
        if (swipeMenuLayout == null || !swipeMenuLayout.mo131385l()) {
            return;
        }
        this.f124323b.mo131378e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        C37619a c37619a = this.f124333l;
        if (c37619a != null) {
            c37619a.m154637w().unregisterAdapterDataObserver(this.f124337p);
        }
        if (adapter == null) {
            this.f124333l = null;
        } else {
            adapter.registerAdapterDataObserver(this.f124337p);
            C37619a c37619a2 = new C37619a(getContext(), adapter);
            this.f124333l = c37619a2;
            c37619a2.m154627E(this.f124331j);
            this.f124333l.m154628F(this.f124332k);
            this.f124333l.m154630H(this.f124329h);
            this.f124333l.m154629G(this.f124330i);
            if (this.f124338q.size() > 0) {
                Iterator<View> it = this.f124338q.iterator();
                while (it.hasNext()) {
                    this.f124333l.m154633r(it.next());
                }
            }
            if (this.f124339r.size() > 0) {
                Iterator<View> it2 = this.f124339r.iterator();
                while (it2.hasNext()) {
                    this.f124333l.m154631p(it2.next());
                }
            }
        }
        super.setAdapter(this.f124333l);
    }

    public void setAutoLoadMore(boolean autoLoadMore) {
        this.f124342u = autoLoadMore;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C32234a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(SwipeRecyclerView.InterfaceC32249g listener) {
        this.f124347z = listener;
    }

    public void setLoadMoreView(SwipeRecyclerView.InterfaceC32250h view) {
        this.f124346y = view;
    }

    public void setOnItemClickListener(InterfaceC37621c listener) {
        if (listener == null) {
            return;
        }
        m131322d("Cannot set item click listener, setAdapter has already been called.");
        this.f124331j = new C32237d(this, listener);
    }

    public void setOnItemLongClickListener(InterfaceC37622d listener) {
        if (listener == null) {
            return;
        }
        m131322d("Cannot set item long click listener, setAdapter has already been called.");
        this.f124332k = new C32238e(this, listener);
    }

    public void setOnItemMenuClickListener(InterfaceC37623e listener) {
        if (listener == null) {
            return;
        }
        m131322d("Cannot set menu item click listener, setAdapter has already been called.");
        this.f124330i = new C32239f(this, listener);
    }

    public void setPreLoadCount(int preLoadCount) {
        this.f124336o = preLoadCount;
    }

    public void setSwipeItemMenuEnabled(boolean enabled) {
        this.f124334m = enabled;
    }

    public void setSwipeMenuCreator(InterfaceC37626h menuCreator) {
        if (menuCreator == null) {
            return;
        }
        m131322d("Cannot set menu creator, setAdapter has already been called.");
        this.f124329h = menuCreator;
    }

    /* renamed from: v */
    public void m131339v(int position, int direction, int duration) {
        SwipeMenuLayout swipeMenuLayout = this.f124323b;
        if (swipeMenuLayout != null && swipeMenuLayout.mo131385l()) {
            this.f124323b.mo131378e();
        }
        int headerCount = position + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View viewM131324g = m131324g(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (viewM131324g instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) viewM131324g;
                this.f124323b = swipeMenuLayout2;
                if (direction == -1) {
                    this.f124324c = headerCount;
                    swipeMenuLayout2.mo131380g(duration);
                } else if (direction == 1) {
                    this.f124324c = headerCount;
                    swipeMenuLayout2.mo131386m(duration);
                }
            }
        }
    }

    public DynamicSwipeRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f124324c = -1;
        this.f124334m = true;
        this.f124335n = new ArrayList();
        this.f124336o = 1;
        this.f124337p = new C32235b();
        this.f124338q = new ArrayList();
        this.f124339r = new ArrayList();
        this.f124340s = -1;
        this.f124341t = false;
        this.f124342u = true;
        this.f124343v = false;
        this.f124344w = true;
        this.f124345x = false;
        this.f124322a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* renamed from: j */
    public boolean m131327j() {
        m131326i();
        return this.f124328g.m131472d();
    }

    /* renamed from: k */
    public boolean m131328k() {
        m131326i();
        return this.f124328g.m131473e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r1 != 3) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        SwipeMenuLayout swipeMenuLayout;
        boolean z11;
        SwipeMenuLayout swipeMenuLayout2;
        ViewParent parent;
        boolean z12;
        boolean z13;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(e11);
        if (!this.f124327f && this.f124329h != null) {
            boolean z14 = true;
            if (e11.getPointerCount() > 1) {
                return true;
            }
            int action = e11.getAction();
            int x11 = (int) e11.getX();
            int y11 = (int) e11.getY();
            int childAdapterPosition = getChildAdapterPosition(findChildViewUnder(x11, y11));
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                View viewM131324g = m131324g(viewHolderFindViewHolderForAdapterPosition.itemView);
                if (viewM131324g instanceof SwipeMenuLayout) {
                    swipeMenuLayout = (SwipeMenuLayout) viewM131324g;
                } else {
                    swipeMenuLayout = null;
                }
                if (this.f124334m && !this.f124335n.contains(Integer.valueOf(childAdapterPosition))) {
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
                                zOnInterceptTouchEvent = m131325h(x11, y11, zOnInterceptTouchEvent);
                                if (this.f124323b == null || (parent = getParent()) == null) {
                                    return zOnInterceptTouchEvent;
                                }
                                int i11 = this.f124325d - x11;
                                if (i11 > 0 && (this.f124323b.m131395v() || this.f124323b.mo131374a())) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (i11 < 0 && (this.f124323b.m131394u() || this.f124323b.mo131375b())) {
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
                        return m131325h(x11, y11, zOnInterceptTouchEvent);
                    }
                    this.f124325d = x11;
                    this.f124326e = y11;
                    if (childAdapterPosition != this.f124324c && (swipeMenuLayout2 = this.f124323b) != null && swipeMenuLayout2.mo131385l()) {
                        this.f124323b.mo131378e();
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        this.f124323b = null;
                        this.f124324c = -1;
                        return z14;
                    }
                    if (swipeMenuLayout != null) {
                        this.f124323b = swipeMenuLayout;
                        this.f124324c = childAdapterPosition;
                    }
                    return z14;
                }
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int dx2, int dy2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + this.f124336o) {
                int i11 = this.f124340s;
                if (i11 == 1 || i11 == 2) {
                    m131318e();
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
                if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + this.f124336o) {
                    int i12 = this.f124340s;
                    if (i12 == 1 || i12 == 2) {
                        m131318e();
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e11) {
        SwipeMenuLayout swipeMenuLayout;
        if (e11.getAction() == 2 && (swipeMenuLayout = this.f124323b) != null && swipeMenuLayout.mo131385l()) {
            this.f124323b.mo131378e();
        }
        return super.onTouchEvent(e11);
    }

    public void setItemViewSwipeEnabled(boolean canSwipe) {
        m131326i();
        this.f124327f = canSwipe;
        this.f124328g.m131474f(canSwipe);
    }

    public void setLongPressDragEnabled(boolean canDrag) {
        m131326i();
        this.f124328g.m131475g(canDrag);
    }

    public void setOnItemMoveListener(InterfaceC37865b listener) {
        m131326i();
        this.f124328g.m131476h(listener);
    }

    public void setOnItemMovementListener(InterfaceC37866c listener) {
        m131326i();
        this.f124328g.m131477i(listener);
    }

    public void setOnItemStateChangedListener(InterfaceC37867d listener) {
        m131326i();
        this.f124328g.m131478j(listener);
    }

    /* renamed from: y */
    public void m131342y(RecyclerView.ViewHolder viewHolder) {
        m131326i();
        this.f124328g.startDrag(viewHolder);
    }

    /* renamed from: z */
    public void m131343z(RecyclerView.ViewHolder viewHolder) {
        m131326i();
        this.f124328g.startSwipe(viewHolder);
    }
}
