package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p508d8.C32442b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatRecyclerView extends RecyclerView {

    /* renamed from: w */
    public static final int f18455w = 300;

    /* renamed from: a */
    public C32442b f18456a;

    /* renamed from: b */
    public final List<View> f18457b;

    /* renamed from: c */
    public final List<View> f18458c;

    /* renamed from: d */
    public final List<View> f18459d;

    /* renamed from: e */
    public int f18460e;

    /* renamed from: f */
    public boolean f18461f;

    /* renamed from: g */
    public boolean f18462g;

    /* renamed from: h */
    public boolean f18463h;

    /* renamed from: i */
    public boolean f18464i;

    /* renamed from: j */
    public boolean f18465j;

    /* renamed from: k */
    public InterfaceC6092d f18466k;

    /* renamed from: l */
    public InterfaceC6091c f18467l;

    /* renamed from: m */
    public float f18468m;

    /* renamed from: n */
    public float f18469n;

    /* renamed from: o */
    public boolean f18470o;

    /* renamed from: p */
    public AiChatRefreshHeader f18471p;

    /* renamed from: q */
    public InterfaceC6094f f18472q;

    /* renamed from: r */
    public boolean f18473r;

    /* renamed from: s */
    public InterfaceC6093e f18474s;

    /* renamed from: t */
    public final GestureDetector f18475t;

    /* renamed from: u */
    public RecyclerView.AdapterDataObserver f18476u;

    /* renamed from: v */
    public boolean f18477v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$a */
    public class C6089a extends GestureDetector.SimpleOnGestureListener {
        public C6089a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (AiChatRecyclerView.this.f18474s == null) {
                return false;
            }
            AiChatRecyclerView.this.f18474s.onClick();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$b */
    public class C6090b extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            AiChatRecyclerView.this.f18456a.notifyItemRangeChanged(i11 + AiChatRecyclerView.this.getHeaderCount(), i12);
        }

        public C6090b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            AiChatRecyclerView.this.f18456a.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            AiChatRecyclerView.this.f18456a.notifyItemRangeInserted(i11 + AiChatRecyclerView.this.getHeaderCount(), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i11, int i12, int i13) {
            AiChatRecyclerView.this.f18456a.notifyItemMoved(i11 + AiChatRecyclerView.this.getHeaderCount(), i12 + AiChatRecyclerView.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            AiChatRecyclerView.this.f18456a.notifyItemRangeRemoved(i11 + AiChatRecyclerView.this.getHeaderCount(), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12, Object obj) {
            AiChatRecyclerView.this.f18456a.notifyItemRangeChanged(i11 + AiChatRecyclerView.this.getHeaderCount(), i12, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$c */
    public interface InterfaceC6091c {
        /* renamed from: b */
        void mo21599b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$d */
    public interface InterfaceC6092d {
        /* renamed from: f */
        void mo21574f();

        /* renamed from: g */
        void mo21575g(boolean z11, boolean z12);

        /* renamed from: h */
        void mo21576h(int i11, String str);

        /* renamed from: i */
        void mo21577i(InterfaceC6091c interfaceC6091c);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$e */
    public interface InterfaceC6093e {
        void onClick();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$f */
    public interface InterfaceC6094f {
        void onRefresh();
    }

    public AiChatRecyclerView(@NonNull Context context) {
        super(context);
        this.f18457b = new ArrayList();
        this.f18458c = new ArrayList();
        this.f18459d = new ArrayList();
        this.f18461f = false;
        this.f18462g = true;
        this.f18463h = false;
        this.f18464i = true;
        this.f18465j = false;
        this.f18468m = -1.0f;
        this.f18469n = 2.5f;
        this.f18475t = new GestureDetector(getContext(), new C6089a());
        this.f18476u = new C6090b();
        this.f18477v = true;
        init();
    }

    /* renamed from: q */
    public void m21594q(int i11, String str) {
        this.f18461f = false;
        this.f18463h = true;
        InterfaceC6092d interfaceC6092d = this.f18466k;
        if (interfaceC6092d != null) {
            interfaceC6092d.mo21576h(i11, str);
        }
    }

    /* renamed from: r */
    public final void m21595r(boolean z11, boolean z12) {
        this.f18461f = false;
        this.f18463h = false;
        this.f18464i = z11;
        this.f18465j = z12;
        InterfaceC6092d interfaceC6092d = this.f18466k;
        if (interfaceC6092d != null) {
            interfaceC6092d.mo21575g(z11, z12);
        }
        Object obj = this.f18466k;
        if (obj instanceof View) {
            m21596s((View) obj);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m21578a(AiChatRecyclerView aiChatRecyclerView) {
        InterfaceC6094f interfaceC6094f = aiChatRecyclerView.f18472q;
        if (interfaceC6094f != null) {
            interfaceC6094f.onRefresh();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m21580c(AiChatRecyclerView aiChatRecyclerView) {
        InterfaceC6094f interfaceC6094f = aiChatRecyclerView.f18472q;
        if (interfaceC6094f != null) {
            interfaceC6094f.onRefresh();
        }
    }

    /* renamed from: i */
    private void m21583i() {
        if (this.f18463h) {
            return;
        }
        if (!this.f18462g) {
            InterfaceC6092d interfaceC6092d = this.f18466k;
            if (interfaceC6092d != null) {
                interfaceC6092d.mo21577i(this.f18467l);
                return;
            }
            return;
        }
        if (this.f18461f || this.f18464i || !this.f18465j) {
            return;
        }
        this.f18461f = true;
        InterfaceC6092d interfaceC6092d2 = this.f18466k;
        if (interfaceC6092d2 != null) {
            interfaceC6092d2.mo21574f();
        }
        InterfaceC6091c interfaceC6091c = this.f18467l;
        if (interfaceC6091c != null) {
            interfaceC6091c.mo21599b();
        }
    }

    private void init() {
        this.f18471p = new AiChatRefreshHeader(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f18475t.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f */
    public void m21585f(View view) {
        this.f18458c.add(view);
        C32442b c32442b = this.f18456a;
        if (c32442b != null) {
            c32442b.m132087o(view);
        }
    }

    /* renamed from: g */
    public void m21586g(View view) {
        this.f18457b.add(view);
        C32442b c32442b = this.f18456a;
        if (c32442b != null) {
            c32442b.m132089q(view);
        }
    }

    public int getFooterCount() {
        C32442b c32442b = this.f18456a;
        if (c32442b == null) {
            return 0;
        }
        return c32442b.m132093u();
    }

    public int getHeaderCount() {
        C32442b c32442b = this.f18456a;
        if (c32442b == null) {
            return 0;
        }
        return c32442b.m132094v();
    }

    public int getPullHeaderSize() {
        return (!this.f18470o || this.f18472q == null) ? 0 : 1;
    }

    /* renamed from: k */
    public int m21589k(int i11) {
        C32442b c32442b = this.f18456a;
        if (c32442b == null) {
            return 0;
        }
        return c32442b.getItemViewType(i11);
    }

    /* renamed from: n */
    public final boolean m21591n() {
        AiChatRefreshHeader aiChatRefreshHeader = this.f18471p;
        return (aiChatRefreshHeader == null || aiChatRefreshHeader.getParent() == null) ? false : true;
    }

    /* renamed from: o */
    public boolean m21592o() {
        return this.f18470o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i11) {
        this.f18460e = i11;
        if (i11 == 1) {
            this.f18477v = false;
        } else {
            if (i11 != 0 || this.f18477v) {
                return;
            }
            this.f18477v = m21587h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f18468m == -1.0f) {
            this.f18468m = motionEvent.getRawY();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18468m = motionEvent.getRawY();
        } else if (action != 2) {
            this.f18468m = -1.0f;
            if (this.f18470o && m21591n() && this.f18472q != null && this.f18471p.mo21602b()) {
                postDelayed(new Runnable() { // from class: d8.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AiChatRecyclerView.m21578a(this.f125461a);
                    }
                }, 300L);
            }
        } else {
            float rawY = motionEvent.getRawY() - this.f18468m;
            this.f18468m = motionEvent.getRawY();
            if (this.f18470o && this.f18472q != null && m21591n()) {
                this.f18471p.mo21601a(rawY / this.f18469n);
                if (this.f18471p.getVisibleHeight() > 0 && this.f18471p.getState() < 2) {
                    motionEvent.setAction(0);
                    super.onTouchEvent(motionEvent);
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public boolean m21593p() {
        return this.f18477v;
    }

    /* renamed from: s */
    public void m21596s(View view) {
        this.f18458c.remove(view);
        C32442b c32442b = this.f18456a;
        if (c32442b != null) {
            c32442b.m132083D(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        C32442b c32442b = this.f18456a;
        if (c32442b != null) {
            c32442b.m132095w().unregisterAdapterDataObserver(this.f18476u);
        }
        if (adapter == null) {
            this.f18456a = null;
        } else {
            adapter.registerAdapterDataObserver(this.f18476u);
            this.f18456a = new C32442b(getContext(), adapter);
            if (!this.f18457b.isEmpty()) {
                Iterator<View> it = this.f18457b.iterator();
                while (it.hasNext()) {
                    this.f18456a.m132088p(it.next());
                }
            }
            if (!this.f18458c.isEmpty()) {
                Iterator<View> it2 = this.f18458c.iterator();
                while (it2.hasNext()) {
                    this.f18456a.m132086n(it2.next());
                }
            }
            if (this.f18470o) {
                this.f18456a.m132090r(this.f18471p);
            }
        }
        super.setAdapter(this.f18456a);
    }

    public void setAutoLoadMore(boolean z11) {
        this.f18462g = z11;
    }

    public void setCheckMode(boolean z11) {
        this.f18473r = z11;
    }

    public void setLoadMoreListener(InterfaceC6091c interfaceC6091c) {
        this.f18467l = interfaceC6091c;
    }

    public void setLoadMoreView(InterfaceC6092d interfaceC6092d) {
        this.f18466k = interfaceC6092d;
    }

    public void setOnBlankSpaceClickListener(InterfaceC6093e interfaceC6093e) {
        this.f18474s = interfaceC6093e;
    }

    public void setOnRefreshListener(InterfaceC6094f interfaceC6094f) {
        this.f18472q = interfaceC6094f;
    }

    public void setRefreshEnabled(boolean z11) {
        if (this.f18470o == z11) {
            return;
        }
        this.f18470o = z11;
        if (this.f18456a != null) {
            this.f18471p.m21605f();
            if (z11) {
                this.f18459d.add(this.f18471p);
                this.f18456a.m132091s(this.f18471p);
            } else {
                this.f18459d.remove(this.f18471p);
                this.f18456a.m132085F(this.f18471p);
            }
        }
    }

    public void setRefreshing(boolean z11) {
        if (!z11) {
            if (getPullHeaderSize() > 0) {
                this.f18471p.mo21603c();
            }
        } else {
            if (getPullHeaderSize() == 0 || this.f18471p.getState() == 2) {
                return;
            }
            this.f18471p.setState(2);
            postDelayed(new Runnable() { // from class: d8.c
                @Override // java.lang.Runnable
                public final void run() {
                    AiChatRecyclerView.m21580c(this.f125460a);
                }
            }, 300L);
        }
    }

    public void setStayBottom(boolean z11) {
        this.f18477v = z11;
    }

    /* renamed from: t */
    public void m21597t(View view) {
        this.f18457b.remove(view);
        C32442b c32442b = this.f18456a;
        if (c32442b != null) {
            c32442b.m132084E(view);
        }
    }

    /* renamed from: u */
    public void m21598u(long j11) {
        postDelayed(new Runnable() { // from class: d8.e
            @Override // java.lang.Runnable
            public final void run() {
                AiChatRecyclerView aiChatRecyclerView = this.f125462a;
                aiChatRecyclerView.smoothScrollBy(0, (int) (-C5659d.m18810a(aiChatRecyclerView.getContext(), 48.0f)));
            }
        }, j11);
    }

    private int getFirstVisiblePosition() {
        if (getLayoutManager() instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        }
        return -1;
    }

    /* renamed from: m */
    private boolean m21584m() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return false;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == this.f18456a.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m21587h() {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (firstVisiblePosition == 0) {
            return true;
        }
        if (firstVisiblePosition == 1 && getChildAt(0).getBottom() - getMeasuredHeight() < 300) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public int m21588j(int i11) {
        return getHeaderCount() + i11;
    }

    /* renamed from: l */
    public int m21590l(int i11) {
        return i11 - getHeaderCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!super.onInterceptTouchEvent(motionEvent) && !this.f18473r) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i11, int i12) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1 + this.f18459d.size()) {
                int i13 = this.f18460e;
                if (i13 == 1 || i13 == 2) {
                    m21583i();
                }
            }
        }
    }

    public AiChatRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18457b = new ArrayList();
        this.f18458c = new ArrayList();
        this.f18459d = new ArrayList();
        this.f18461f = false;
        this.f18462g = true;
        this.f18463h = false;
        this.f18464i = true;
        this.f18465j = false;
        this.f18468m = -1.0f;
        this.f18469n = 2.5f;
        this.f18475t = new GestureDetector(getContext(), new C6089a());
        this.f18476u = new C6090b();
        this.f18477v = true;
        init();
    }

    public AiChatRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18457b = new ArrayList();
        this.f18458c = new ArrayList();
        this.f18459d = new ArrayList();
        this.f18461f = false;
        this.f18462g = true;
        this.f18463h = false;
        this.f18464i = true;
        this.f18465j = false;
        this.f18468m = -1.0f;
        this.f18469n = 2.5f;
        this.f18475t = new GestureDetector(getContext(), new C6089a());
        this.f18476u = new C6090b();
        this.f18477v = true;
        init();
    }
}
