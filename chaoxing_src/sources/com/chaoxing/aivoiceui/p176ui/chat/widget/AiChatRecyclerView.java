package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p186d8.C5725b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatRecyclerView extends RecyclerView {

    /* renamed from: w */
    public static final int f16728w = 300;

    /* renamed from: a */
    public C5725b f16729a;

    /* renamed from: b */
    public final List<View> f16730b;

    /* renamed from: c */
    public final List<View> f16731c;

    /* renamed from: d */
    public final List<View> f16732d;

    /* renamed from: e */
    public int f16733e;

    /* renamed from: f */
    public boolean f16734f;

    /* renamed from: g */
    public boolean f16735g;

    /* renamed from: h */
    public boolean f16736h;

    /* renamed from: i */
    public boolean f16737i;

    /* renamed from: j */
    public boolean f16738j;

    /* renamed from: k */
    public InterfaceC5566d f16739k;

    /* renamed from: l */
    public InterfaceC5565c f16740l;

    /* renamed from: m */
    public float f16741m;

    /* renamed from: n */
    public float f16742n;

    /* renamed from: o */
    public boolean f16743o;

    /* renamed from: p */
    public AiChatRefreshHeader f16744p;

    /* renamed from: q */
    public InterfaceC5568f f16745q;

    /* renamed from: r */
    public boolean f16746r;

    /* renamed from: s */
    public InterfaceC5567e f16747s;

    /* renamed from: t */
    public final GestureDetector f16748t;

    /* renamed from: u */
    public RecyclerView.AdapterDataObserver f16749u;

    /* renamed from: v */
    public boolean f16750v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$a */
    public class C5563a extends GestureDetector.SimpleOnGestureListener {
        public C5563a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (AiChatRecyclerView.this.f16747s == null) {
                return false;
            }
            AiChatRecyclerView.this.f16747s.onClick();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$b */
    public class C5564b extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i9, int i10) {
            AiChatRecyclerView.this.f16729a.notifyItemRangeChanged(i9 + AiChatRecyclerView.this.getHeaderCount(), i10);
        }

        public C5564b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            AiChatRecyclerView.this.f16729a.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i9, int i10) {
            AiChatRecyclerView.this.f16729a.notifyItemRangeInserted(i9 + AiChatRecyclerView.this.getHeaderCount(), i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i9, int i10, int i11) {
            AiChatRecyclerView.this.f16729a.notifyItemMoved(i9 + AiChatRecyclerView.this.getHeaderCount(), i10 + AiChatRecyclerView.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i9, int i10) {
            AiChatRecyclerView.this.f16729a.notifyItemRangeRemoved(i9 + AiChatRecyclerView.this.getHeaderCount(), i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i9, int i10, Object obj) {
            AiChatRecyclerView.this.f16729a.notifyItemRangeChanged(i9 + AiChatRecyclerView.this.getHeaderCount(), i10, obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$c */
    public interface InterfaceC5565c {
        /* renamed from: b */
        void mo18350b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$d */
    public interface InterfaceC5566d {
        /* renamed from: f */
        void mo18325f();

        /* renamed from: g */
        void mo18326g(boolean z9, boolean z10);

        /* renamed from: h */
        void mo18327h(int i9, String str);

        /* renamed from: i */
        void mo18328i(InterfaceC5565c interfaceC5565c);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$e */
    public interface InterfaceC5567e {
        void onClick();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiChatRecyclerView$f */
    public interface InterfaceC5568f {
        void onRefresh();
    }

    public AiChatRecyclerView(@NonNull Context context) {
        super(context);
        this.f16730b = new ArrayList();
        this.f16731c = new ArrayList();
        this.f16732d = new ArrayList();
        this.f16734f = false;
        this.f16735g = true;
        this.f16736h = false;
        this.f16737i = true;
        this.f16738j = false;
        this.f16741m = -1.0f;
        this.f16742n = 2.5f;
        this.f16748t = new GestureDetector(getContext(), new C5563a());
        this.f16749u = new C5564b();
        this.f16750v = true;
        init();
    }

    /* renamed from: q */
    public void m18345q(int i9, String str) {
        this.f16734f = false;
        this.f16736h = true;
        InterfaceC5566d interfaceC5566d = this.f16739k;
        if (interfaceC5566d != null) {
            interfaceC5566d.mo18327h(i9, str);
        }
    }

    /* renamed from: r */
    public final void m18346r(boolean z9, boolean z10) {
        this.f16734f = false;
        this.f16736h = false;
        this.f16737i = z9;
        this.f16738j = z10;
        InterfaceC5566d interfaceC5566d = this.f16739k;
        if (interfaceC5566d != null) {
            interfaceC5566d.mo18326g(z9, z10);
        }
        Object obj = this.f16739k;
        if (obj instanceof View) {
            m18347s((View) obj);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m18329a(AiChatRecyclerView aiChatRecyclerView) {
        InterfaceC5568f interfaceC5568f = aiChatRecyclerView.f16745q;
        if (interfaceC5568f != null) {
            interfaceC5568f.onRefresh();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m18331c(AiChatRecyclerView aiChatRecyclerView) {
        InterfaceC5568f interfaceC5568f = aiChatRecyclerView.f16745q;
        if (interfaceC5568f != null) {
            interfaceC5568f.onRefresh();
        }
    }

    /* renamed from: i */
    private void m18334i() {
        if (this.f16736h) {
            return;
        }
        if (!this.f16735g) {
            InterfaceC5566d interfaceC5566d = this.f16739k;
            if (interfaceC5566d != null) {
                interfaceC5566d.mo18328i(this.f16740l);
                return;
            }
            return;
        }
        if (this.f16734f || this.f16737i || !this.f16738j) {
            return;
        }
        this.f16734f = true;
        InterfaceC5566d interfaceC5566d2 = this.f16739k;
        if (interfaceC5566d2 != null) {
            interfaceC5566d2.mo18325f();
        }
        InterfaceC5565c interfaceC5565c = this.f16740l;
        if (interfaceC5565c != null) {
            interfaceC5565c.mo18350b();
        }
    }

    private void init() {
        this.f16744p = new AiChatRefreshHeader(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f16748t.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f */
    public void m18336f(View view) {
        this.f16731c.add(view);
        C5725b c5725b = this.f16729a;
        if (c5725b != null) {
            c5725b.m19249o(view);
        }
    }

    /* renamed from: g */
    public void m18337g(View view) {
        this.f16730b.add(view);
        C5725b c5725b = this.f16729a;
        if (c5725b != null) {
            c5725b.m19251q(view);
        }
    }

    public int getFooterCount() {
        C5725b c5725b = this.f16729a;
        if (c5725b == null) {
            return 0;
        }
        return c5725b.m19255u();
    }

    public int getHeaderCount() {
        C5725b c5725b = this.f16729a;
        if (c5725b == null) {
            return 0;
        }
        return c5725b.m19256v();
    }

    public int getPullHeaderSize() {
        return (!this.f16743o || this.f16745q == null) ? 0 : 1;
    }

    /* renamed from: k */
    public int m18340k(int i9) {
        C5725b c5725b = this.f16729a;
        if (c5725b == null) {
            return 0;
        }
        return c5725b.getItemViewType(i9);
    }

    /* renamed from: n */
    public final boolean m18342n() {
        AiChatRefreshHeader aiChatRefreshHeader = this.f16744p;
        return (aiChatRefreshHeader == null || aiChatRefreshHeader.getParent() == null) ? false : true;
    }

    /* renamed from: o */
    public boolean m18343o() {
        return this.f16743o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i9) {
        this.f16733e = i9;
        if (i9 == 1) {
            this.f16750v = false;
        } else {
            if (i9 != 0 || this.f16750v) {
                return;
            }
            this.f16750v = m18338h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f16741m == -1.0f) {
            this.f16741m = motionEvent.getRawY();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16741m = motionEvent.getRawY();
        } else if (action != 2) {
            this.f16741m = -1.0f;
            if (this.f16743o && m18342n() && this.f16745q != null && this.f16744p.mo18353b()) {
                postDelayed(new Runnable() { // from class: d8.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AiChatRecyclerView.m18329a(this.f17776a);
                    }
                }, 300L);
            }
        } else {
            float rawY = motionEvent.getRawY() - this.f16741m;
            this.f16741m = motionEvent.getRawY();
            if (this.f16743o && this.f16745q != null && m18342n()) {
                this.f16744p.mo18352a(rawY / this.f16742n);
                if (this.f16744p.getVisibleHeight() > 0 && this.f16744p.getState() < 2) {
                    motionEvent.setAction(0);
                    super.onTouchEvent(motionEvent);
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public boolean m18344p() {
        return this.f16750v;
    }

    /* renamed from: s */
    public void m18347s(View view) {
        this.f16731c.remove(view);
        C5725b c5725b = this.f16729a;
        if (c5725b != null) {
            c5725b.m19245D(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        C5725b c5725b = this.f16729a;
        if (c5725b != null) {
            c5725b.m19257w().unregisterAdapterDataObserver(this.f16749u);
        }
        if (adapter == null) {
            this.f16729a = null;
        } else {
            adapter.registerAdapterDataObserver(this.f16749u);
            this.f16729a = new C5725b(getContext(), adapter);
            if (!this.f16730b.isEmpty()) {
                Iterator<View> it = this.f16730b.iterator();
                while (it.hasNext()) {
                    this.f16729a.m19250p(it.next());
                }
            }
            if (!this.f16731c.isEmpty()) {
                Iterator<View> it2 = this.f16731c.iterator();
                while (it2.hasNext()) {
                    this.f16729a.m19248n(it2.next());
                }
            }
            if (this.f16743o) {
                this.f16729a.m19252r(this.f16744p);
            }
        }
        super.setAdapter(this.f16729a);
    }

    public void setAutoLoadMore(boolean z9) {
        this.f16735g = z9;
    }

    public void setCheckMode(boolean z9) {
        this.f16746r = z9;
    }

    public void setLoadMoreListener(InterfaceC5565c interfaceC5565c) {
        this.f16740l = interfaceC5565c;
    }

    public void setLoadMoreView(InterfaceC5566d interfaceC5566d) {
        this.f16739k = interfaceC5566d;
    }

    public void setOnBlankSpaceClickListener(InterfaceC5567e interfaceC5567e) {
        this.f16747s = interfaceC5567e;
    }

    public void setOnRefreshListener(InterfaceC5568f interfaceC5568f) {
        this.f16745q = interfaceC5568f;
    }

    public void setRefreshEnabled(boolean z9) {
        if (this.f16743o == z9) {
            return;
        }
        this.f16743o = z9;
        if (this.f16729a != null) {
            this.f16744p.m18356f();
            if (z9) {
                this.f16732d.add(this.f16744p);
                this.f16729a.m19253s(this.f16744p);
            } else {
                this.f16732d.remove(this.f16744p);
                this.f16729a.m19247F(this.f16744p);
            }
        }
    }

    public void setRefreshing(boolean z9) {
        if (!z9) {
            if (getPullHeaderSize() > 0) {
                this.f16744p.mo18354c();
            }
        } else {
            if (getPullHeaderSize() == 0 || this.f16744p.getState() == 2) {
                return;
            }
            this.f16744p.setState(2);
            postDelayed(new Runnable() { // from class: d8.c
                @Override // java.lang.Runnable
                public final void run() {
                    AiChatRecyclerView.m18331c(this.f17775a);
                }
            }, 300L);
        }
    }

    public void setStayBottom(boolean z9) {
        this.f16750v = z9;
    }

    /* renamed from: t */
    public void m18348t(View view) {
        this.f16730b.remove(view);
        C5725b c5725b = this.f16729a;
        if (c5725b != null) {
            c5725b.m19246E(view);
        }
    }

    /* renamed from: u */
    public void m18349u(long j9) {
        postDelayed(new Runnable() { // from class: d8.e
            @Override // java.lang.Runnable
            public final void run() {
                AiChatRecyclerView aiChatRecyclerView = this.f17777a;
                aiChatRecyclerView.smoothScrollBy(0, (int) (-C5133d.m15540a(aiChatRecyclerView.getContext(), 48.0f)));
            }
        }, j9);
    }

    private int getFirstVisiblePosition() {
        if (getLayoutManager() instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        }
        return -1;
    }

    /* renamed from: m */
    private boolean m18335m() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return false;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == this.f16729a.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m18338h() {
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
    public int m18339j(int i9) {
        return getHeaderCount() + i9;
    }

    /* renamed from: l */
    public int m18341l(int i9) {
        return i9 - getHeaderCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!super.onInterceptTouchEvent(motionEvent) && !this.f16746r) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i9, int i10) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1 + this.f16732d.size()) {
                int i11 = this.f16733e;
                if (i11 == 1 || i11 == 2) {
                    m18334i();
                }
            }
        }
    }

    public AiChatRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16730b = new ArrayList();
        this.f16731c = new ArrayList();
        this.f16732d = new ArrayList();
        this.f16734f = false;
        this.f16735g = true;
        this.f16736h = false;
        this.f16737i = true;
        this.f16738j = false;
        this.f16741m = -1.0f;
        this.f16742n = 2.5f;
        this.f16748t = new GestureDetector(getContext(), new C5563a());
        this.f16749u = new C5564b();
        this.f16750v = true;
        init();
    }

    public AiChatRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16730b = new ArrayList();
        this.f16731c = new ArrayList();
        this.f16732d = new ArrayList();
        this.f16734f = false;
        this.f16735g = true;
        this.f16736h = false;
        this.f16737i = true;
        this.f16738j = false;
        this.f16741m = -1.0f;
        this.f16742n = 2.5f;
        this.f16748t = new GestureDetector(getContext(), new C5563a());
        this.f16749u = new C5564b();
        this.f16750v = true;
        init();
    }
}
