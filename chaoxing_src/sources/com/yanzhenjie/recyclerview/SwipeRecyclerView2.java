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
public class SwipeRecyclerView2 extends RecyclerView {

    /* renamed from: B */
    public static final int f124428B = 1;

    /* renamed from: C */
    public static final int f124429C = -1;

    /* renamed from: D */
    public static final int f124430D = -1;

    /* renamed from: A */
    public SwipeRecyclerView.InterfaceC32249g f124431A;

    /* renamed from: a */
    public int f124432a;

    /* renamed from: b */
    public SwipeMenuLayout f124433b;

    /* renamed from: c */
    public int f124434c;

    /* renamed from: d */
    public int f124435d;

    /* renamed from: e */
    public int f124436e;

    /* renamed from: f */
    public boolean f124437f;

    /* renamed from: g */
    public DefaultItemTouchHelper f124438g;

    /* renamed from: h */
    public InterfaceC37626h f124439h;

    /* renamed from: i */
    public InterfaceC37623e f124440i;

    /* renamed from: j */
    public InterfaceC37621c f124441j;

    /* renamed from: k */
    public InterfaceC37622d f124442k;

    /* renamed from: l */
    public C37619a f124443l;

    /* renamed from: m */
    public boolean f124444m;

    /* renamed from: n */
    public List<Integer> f124445n;

    /* renamed from: o */
    public boolean f124446o;

    /* renamed from: p */
    public InterfaceC32257g f124447p;

    /* renamed from: q */
    public RecyclerView.AdapterDataObserver f124448q;

    /* renamed from: r */
    public List<View> f124449r;

    /* renamed from: s */
    public List<View> f124450s;

    /* renamed from: t */
    public int f124451t;

    /* renamed from: u */
    public boolean f124452u;

    /* renamed from: v */
    public boolean f124453v;

    /* renamed from: w */
    public boolean f124454w;

    /* renamed from: x */
    public boolean f124455x;

    /* renamed from: y */
    public boolean f124456y;

    /* renamed from: z */
    public SwipeRecyclerView.InterfaceC32250h f124457z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$a */
    public class C32251a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f124458a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f124459b;

        public C32251a(final GridLayoutManager val$gridLayoutManager, final GridLayoutManager.SpanSizeLookup val$spanSizeLookupHolder) {
            this.f124458a = val$gridLayoutManager;
            this.f124459b = val$spanSizeLookupHolder;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            if (SwipeRecyclerView2.this.f124443l.m154640z(position) || SwipeRecyclerView2.this.f124443l.m154639y(position)) {
                return this.f124458a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f124459b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(position - SwipeRecyclerView2.this.getHeaderCount());
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$b */
    public class C32252b extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            SwipeRecyclerView2.this.f124443l.notifyItemRangeChanged(positionStart + SwipeRecyclerView2.this.getHeaderCount(), itemCount);
        }

        public C32252b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            SwipeRecyclerView2.this.f124443l.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            SwipeRecyclerView2.this.f124443l.notifyItemRangeInserted(positionStart + SwipeRecyclerView2.this.getHeaderCount(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            SwipeRecyclerView2.this.f124443l.notifyItemMoved(fromPosition + SwipeRecyclerView2.this.getHeaderCount(), toPosition + SwipeRecyclerView2.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            SwipeRecyclerView2.this.f124443l.notifyItemRangeRemoved(positionStart + SwipeRecyclerView2.this.getHeaderCount(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount, Object payload) {
            SwipeRecyclerView2.this.f124443l.notifyItemRangeChanged(positionStart + SwipeRecyclerView2.this.getHeaderCount(), itemCount, payload);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$c */
    public @interface InterfaceC32253c {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$d */
    public static class C32254d implements InterfaceC37621c {

        /* renamed from: a */
        public SwipeRecyclerView2 f124462a;

        /* renamed from: b */
        public InterfaceC37621c f124463b;

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            int headerCount = position - this.f124462a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124463b.mo20919a(itemView, headerCount);
            }
        }

        public C32254d(SwipeRecyclerView2 recyclerView, InterfaceC37621c listener) {
            this.f124462a = recyclerView;
            this.f124463b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$e */
    public static class C32255e implements InterfaceC37622d {

        /* renamed from: a */
        public SwipeRecyclerView2 f124464a;

        /* renamed from: b */
        public InterfaceC37622d f124465b;

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View itemView, int position) {
            int headerCount = position - this.f124464a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124465b.mo23858m(itemView, headerCount);
            }
        }

        public C32255e(SwipeRecyclerView2 recyclerView, InterfaceC37622d listener) {
            this.f124464a = recyclerView;
            this.f124465b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$f */
    public static class C32256f implements InterfaceC37623e {

        /* renamed from: a */
        public SwipeRecyclerView2 f124466a;

        /* renamed from: b */
        public InterfaceC37623e f124467b;

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            int headerCount = position - this.f124466a.getHeaderCount();
            if (headerCount >= 0) {
                this.f124467b.mo23861a7(menuBridge, headerCount);
            }
        }

        public C32256f(SwipeRecyclerView2 recyclerView, InterfaceC37623e listener) {
            this.f124466a = recyclerView;
            this.f124467b = listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView2$g */
    public interface InterfaceC32257g {
        /* renamed from: a */
        boolean mo88822a(RecyclerView.ViewHolder viewHolder, int adapterPosition);
    }

    public SwipeRecyclerView2(Context context) {
        this(context, null);
    }

    /* renamed from: p */
    public void m131447p(int errorCode, String errorMessage) {
        this.f124452u = false;
        this.f124454w = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124457z;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31686h(errorCode, errorMessage);
        }
    }

    /* renamed from: q */
    public final void m131448q(boolean dataEmpty, boolean hasMore) {
        this.f124452u = false;
        this.f124454w = false;
        this.f124455x = dataEmpty;
        this.f124456y = hasMore;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124457z;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31685g(dataEmpty, hasMore);
        }
    }

    /* renamed from: v */
    public void m131453v(int position) {
        m131455x(position, 1, 200);
    }

    /* renamed from: w */
    public void m131454w(int position, int duration) {
        m131455x(position, 1, duration);
    }

    /* renamed from: y */
    public void m131456y(int position) {
        m131455x(position, -1, 200);
    }

    /* renamed from: z */
    public void m131457z(int position, int duration) {
        m131455x(position, -1, duration);
    }

    public SwipeRecyclerView2(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    private void m131430d(String message) {
        if (this.f124443l != null) {
            throw new IllegalStateException(message);
        }
    }

    /* renamed from: e */
    private void m131431e() {
        if (this.f124454w) {
            return;
        }
        if (!this.f124453v) {
            SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f124457z;
            if (interfaceC32250h != null) {
                interfaceC32250h.mo31679a(this.f124431A);
                return;
            }
            return;
        }
        if (this.f124452u || this.f124455x || !this.f124456y) {
            return;
        }
        this.f124452u = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h2 = this.f124457z;
        if (interfaceC32250h2 != null) {
            interfaceC32250h2.mo31684f();
        }
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f124431A;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    /* renamed from: g */
    private View m131432g(View itemView) {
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

    /* renamed from: i */
    private boolean m131433i(int x11, int y11, boolean defaultValue) {
        int i11 = this.f124435d - x11;
        int i12 = this.f124436e - y11;
        if (Math.abs(i11) > this.f124432a && Math.abs(i11) > Math.abs(i12)) {
            return false;
        }
        if (Math.abs(i12) >= this.f124432a || Math.abs(i11) >= this.f124432a) {
            return defaultValue;
        }
        return false;
    }

    /* renamed from: j */
    private void m131434j() {
        if (this.f124438g == null) {
            DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
            this.f124438g = defaultItemTouchHelper;
            defaultItemTouchHelper.attachToRecyclerView(this);
        }
    }

    /* renamed from: C */
    public void m131437C() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        m131438b(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    /* renamed from: b */
    public void m131438b(View view) {
        this.f124450s.add(view);
        C37619a c37619a = this.f124443l;
        if (c37619a != null) {
            c37619a.m154632q(view);
        }
    }

    /* renamed from: c */
    public void m131439c(View view) {
        this.f124449r.add(view);
        C37619a c37619a = this.f124443l;
        if (c37619a != null) {
            c37619a.m154634s(view);
        }
    }

    /* renamed from: f */
    public int m131440f(int position) {
        C37619a c37619a = this.f124443l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.getItemViewType(position);
    }

    public int getFooterCount() {
        C37619a c37619a = this.f124443l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154635u();
    }

    public int getHeaderCount() {
        C37619a c37619a = this.f124443l;
        if (c37619a == null) {
            return 0;
        }
        return c37619a.m154636v();
    }

    public RecyclerView.Adapter getOriginAdapter() {
        C37619a c37619a = this.f124443l;
        if (c37619a == null) {
            return null;
        }
        return c37619a.m154637w();
    }

    /* renamed from: h */
    public final void m131441h(int x11, int y11) {
        int i11 = this.f124435d - x11;
        int i12 = this.f124436e - y11;
        SwipeMenuLayout swipeMenuLayout = this.f124433b;
        if (swipeMenuLayout == null || swipeMenuLayout.getParent() == null || this.f124446o || Math.abs(i11) <= this.f124432a || Math.abs(i11) <= Math.abs(i12)) {
            return;
        }
        this.f124433b.getParent().requestDisallowInterceptTouchEvent(true);
        this.f124435d = x11;
        this.f124436e = y11;
        this.f124446o = true;
    }

    /* renamed from: m */
    public boolean m131444m() {
        SwipeMenuLayout swipeMenuLayout = this.f124433b;
        return swipeMenuLayout != null && swipeMenuLayout.mo131385l();
    }

    /* renamed from: n */
    public boolean m131445n() {
        return this.f124444m;
    }

    /* renamed from: o */
    public boolean m131446o(int position) {
        return !this.f124445n.contains(Integer.valueOf(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        this.f124451t = state;
    }

    /* renamed from: r */
    public void m131449r(View view) {
        this.f124450s.remove(view);
        C37619a c37619a = this.f124443l;
        if (c37619a != null) {
            c37619a.m154625C(view);
        }
    }

    /* renamed from: s */
    public void m131450s(View view) {
        this.f124449r.remove(view);
        C37619a c37619a = this.f124443l;
        if (c37619a != null) {
            c37619a.m154626D(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        C37619a c37619a = this.f124443l;
        if (c37619a != null) {
            c37619a.m154637w().unregisterAdapterDataObserver(this.f124448q);
        }
        if (adapter == null) {
            this.f124443l = null;
        } else {
            adapter.registerAdapterDataObserver(this.f124448q);
            C37619a c37619a2 = new C37619a(getContext(), adapter);
            this.f124443l = c37619a2;
            c37619a2.m154627E(this.f124441j);
            this.f124443l.m154628F(this.f124442k);
            this.f124443l.m154630H(this.f124439h);
            this.f124443l.m154629G(this.f124440i);
            if (this.f124449r.size() > 0) {
                Iterator<View> it = this.f124449r.iterator();
                while (it.hasNext()) {
                    this.f124443l.m154633r(it.next());
                }
            }
            if (this.f124450s.size() > 0) {
                Iterator<View> it2 = this.f124450s.iterator();
                while (it2.hasNext()) {
                    this.f124443l.m154631p(it2.next());
                }
            }
        }
        super.setAdapter(this.f124443l);
    }

    public void setAutoLoadMore(boolean autoLoadMore) {
        this.f124453v = autoLoadMore;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C32251a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(SwipeRecyclerView.InterfaceC32249g listener) {
        this.f124431A = listener;
    }

    public void setLoadMoreView(SwipeRecyclerView.InterfaceC32250h view) {
        this.f124457z = view;
    }

    public void setOnItemClickListener(InterfaceC37621c listener) {
        if (listener == null) {
            return;
        }
        m131430d("Cannot set item click listener, setAdapter has already been called.");
        this.f124441j = new C32254d(this, listener);
    }

    public void setOnItemLongClickListener(InterfaceC37622d listener) {
        if (listener == null) {
            return;
        }
        m131430d("Cannot set item long click listener, setAdapter has already been called.");
        this.f124442k = new C32255e(this, listener);
    }

    public void setOnItemMenuClickListener(InterfaceC37623e listener) {
        if (listener == null) {
            return;
        }
        m131430d("Cannot set menu item click listener, setAdapter has already been called.");
        this.f124440i = new C32256f(this, listener);
    }

    public void setOnItemTouchCallback(InterfaceC32257g onItemTouchCallback) {
        this.f124447p = onItemTouchCallback;
    }

    public void setSwipeItemMenuEnabled(boolean enabled) {
        this.f124444m = enabled;
    }

    public void setSwipeMenuCreator(InterfaceC37626h menuCreator) {
        if (menuCreator == null) {
            return;
        }
        m131430d("Cannot set menu creator, setAdapter has already been called.");
        this.f124439h = menuCreator;
    }

    /* renamed from: t */
    public void m131451t(int position, boolean enabled) {
        if (enabled) {
            if (this.f124445n.contains(Integer.valueOf(position))) {
                this.f124445n.remove(Integer.valueOf(position));
            }
        } else {
            if (this.f124445n.contains(Integer.valueOf(position))) {
                return;
            }
            this.f124445n.add(Integer.valueOf(position));
        }
    }

    /* renamed from: u */
    public void m131452u() {
        SwipeMenuLayout swipeMenuLayout = this.f124433b;
        if (swipeMenuLayout == null || !swipeMenuLayout.mo131385l()) {
            return;
        }
        this.f124433b.mo131378e();
    }

    /* renamed from: x */
    public void m131455x(int position, int direction, int duration) {
        SwipeMenuLayout swipeMenuLayout = this.f124433b;
        if (swipeMenuLayout != null && swipeMenuLayout.mo131385l()) {
            this.f124433b.mo131378e();
        }
        int headerCount = position + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View viewM131432g = m131432g(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (viewM131432g instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) viewM131432g;
                this.f124433b = swipeMenuLayout2;
                if (direction == -1) {
                    this.f124434c = headerCount;
                    swipeMenuLayout2.mo131380g(duration);
                } else if (direction == 1) {
                    this.f124434c = headerCount;
                    swipeMenuLayout2.mo131386m(duration);
                }
            }
        }
    }

    public SwipeRecyclerView2(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f124434c = -1;
        this.f124444m = true;
        this.f124445n = new ArrayList();
        this.f124448q = new C32252b();
        this.f124449r = new ArrayList();
        this.f124450s = new ArrayList();
        this.f124451t = -1;
        this.f124452u = false;
        this.f124453v = true;
        this.f124454w = false;
        this.f124455x = true;
        this.f124456y = false;
        this.f124432a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* renamed from: A */
    public void m131435A(RecyclerView.ViewHolder viewHolder) {
        m131434j();
        this.f124438g.startDrag(viewHolder);
    }

    /* renamed from: B */
    public void m131436B(RecyclerView.ViewHolder viewHolder) {
        m131434j();
        this.f124438g.startSwipe(viewHolder);
    }

    /* renamed from: k */
    public boolean m131442k() {
        m131434j();
        return this.f124438g.m131472d();
    }

    /* renamed from: l */
    public boolean m131443l() {
        m131434j();
        return this.f124438g.m131473e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r1 != 3) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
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
        InterfaceC32257g interfaceC32257g;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(e11);
        if (!this.f124437f && this.f124439h != null) {
            boolean z14 = true;
            if (e11.getPointerCount() > 1) {
                return true;
            }
            int action = e11.getAction();
            int x11 = (int) e11.getX();
            int y11 = (int) e11.getY();
            View viewFindChildViewUnder = findChildViewUnder(x11, y11);
            if (viewFindChildViewUnder != null) {
                int childAdapterPosition = getChildAdapterPosition(viewFindChildViewUnder);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View viewM131432g = m131432g(viewHolderFindViewHolderForAdapterPosition.itemView);
                    if (viewM131432g instanceof SwipeMenuLayout) {
                        swipeMenuLayout = (SwipeMenuLayout) viewM131432g;
                    } else {
                        swipeMenuLayout = null;
                    }
                    if (this.f124444m && !this.f124445n.contains(Integer.valueOf(childAdapterPosition))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (swipeMenuLayout != null) {
                        swipeMenuLayout.setSwipeEnable(z11);
                    }
                    if (z11) {
                        if (viewHolderFindViewHolderForAdapterPosition != null && (interfaceC32257g = this.f124447p) != null) {
                            boolean zMo88822a = interfaceC32257g.mo88822a(viewHolderFindViewHolderForAdapterPosition, childAdapterPosition);
                            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                            if (view instanceof SwipeMenuLayout) {
                                ((SwipeMenuLayout) view).setSwipeEnable(zMo88822a);
                            }
                        }
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    if (this.f124433b != null && (parent = getParent()) != null) {
                                        int i11 = this.f124435d - x11;
                                        if (i11 > 0 && (this.f124433b.m131395v() || this.f124433b.mo131374a())) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (i11 < 0 && (this.f124433b.m131394u() || this.f124433b.mo131375b())) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (!z12 && !z13) {
                                            z14 = false;
                                        }
                                        parent.requestDisallowInterceptTouchEvent(z14);
                                        m131441h(x11, y11);
                                    }
                                }
                            }
                            this.f124446o = false;
                            return zOnInterceptTouchEvent;
                        }
                        this.f124435d = x11;
                        this.f124436e = y11;
                        if (childAdapterPosition != this.f124434c && (swipeMenuLayout2 = this.f124433b) != null && swipeMenuLayout2.mo131385l()) {
                            this.f124433b.mo131378e();
                            zOnInterceptTouchEvent = true;
                        }
                        if (swipeMenuLayout != null) {
                            this.f124433b = swipeMenuLayout;
                            this.f124434c = childAdapterPosition;
                        }
                        if (zOnInterceptTouchEvent) {
                            this.f124433b = null;
                            this.f124434c = -1;
                        }
                    }
                }
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int dx2, int dy2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i11 = this.f124451t;
                if (i11 == 1 || i11 == 2) {
                    m131431e();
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
                    int i12 = this.f124451t;
                    if (i12 == 1 || i12 == 2) {
                        m131431e();
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e11) {
        SwipeMenuLayout swipeMenuLayout;
        if (e11.getAction() == 2 && (swipeMenuLayout = this.f124433b) != null && swipeMenuLayout.mo131385l()) {
            this.f124433b.mo131378e();
            this.f124433b = null;
            this.f124434c = -1;
        }
        return super.onTouchEvent(e11);
    }

    public void setItemViewSwipeEnabled(boolean canSwipe) {
        m131434j();
        this.f124437f = canSwipe;
        this.f124438g.m131474f(canSwipe);
    }

    public void setLongPressDragEnabled(boolean canDrag) {
        m131434j();
        this.f124438g.m131475g(canDrag);
    }

    public void setOnItemMoveListener(InterfaceC37865b listener) {
        m131434j();
        this.f124438g.m131476h(listener);
    }

    public void setOnItemMovementListener(InterfaceC37866c listener) {
        m131434j();
        this.f124438g.m131477i(listener);
    }

    public void setOnItemStateChangedListener(InterfaceC37867d listener) {
        m131434j();
        this.f124438g.m131478j(listener);
    }
}
