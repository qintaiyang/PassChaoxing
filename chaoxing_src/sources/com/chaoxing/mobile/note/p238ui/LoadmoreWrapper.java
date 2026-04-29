package com.chaoxing.mobile.note.p238ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chaoxing.mobile.note.p238ui.C18555q2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LoadmoreWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: f */
    public static final int f63961f = 2147483645;

    /* renamed from: a */
    public RecyclerView.Adapter f63962a;

    /* renamed from: b */
    public View f63963b;

    /* renamed from: c */
    public int f63964c;

    /* renamed from: d */
    public boolean f63965d;

    /* renamed from: e */
    public InterfaceC17799b f63966e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.LoadmoreWrapper$a */
    public class C17798a implements C18555q2.b {
        public C17798a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.C18555q2.b
        /* renamed from: a */
        public int mo69533a(GridLayoutManager layoutManager, GridLayoutManager.SpanSizeLookup oldLookup, int position) {
            if (LoadmoreWrapper.this.m69528p(position)) {
                return layoutManager.getSpanCount();
            }
            if (oldLookup != null) {
                return oldLookup.getSpanSize(position);
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.LoadmoreWrapper$b */
    public interface InterfaceC17799b {
        /* renamed from: m0 */
        void mo69534m0();
    }

    /* renamed from: q */
    private void m69526q(RecyclerView.ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f63962a.getItemCount() + (this.f63965d ? 1 : 0);
    }

    /* renamed from: o */
    public boolean m69527o() {
        return this.f63965d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C18555q2.m72840a(this.f63962a, recyclerView, new C17798a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        this.f63962a.onViewAttachedToWindow(holder);
        if (m69528p(holder.getLayoutPosition())) {
            m69526q(holder);
        }
    }

    /* renamed from: p */
    public final boolean m69528p(int position) {
        return this.f63965d && position >= this.f63962a.getItemCount();
    }

    /* renamed from: r */
    public void m69529r(boolean hasMoreData) {
        this.f63965d = hasMoreData;
    }

    /* renamed from: s */
    public LoadmoreWrapper m69530s(int layoutId) {
        this.f63964c = layoutId;
        return this;
    }

    /* renamed from: t */
    public LoadmoreWrapper m69531t(View loadMoreView) {
        this.f63963b = loadMoreView;
        return this;
    }

    /* renamed from: u */
    public LoadmoreWrapper m69532u(InterfaceC17799b loadMoreListener) {
        if (loadMoreListener != null) {
            this.f63966e = loadMoreListener;
        }
        return this;
    }

    public LoadmoreWrapper(RecyclerView.Adapter adapter) {
        this.f63962a = adapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m69528p(position)) {
            return 2147483645;
        }
        return this.f63962a.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (m69528p(position)) {
            InterfaceC17799b interfaceC17799b = this.f63966e;
            if (interfaceC17799b != null) {
                interfaceC17799b.mo69534m0();
                return;
            }
            return;
        }
        this.f63962a.onBindViewHolder(holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == 2147483645) {
            if (this.f63963b != null) {
                return RecycleViewHolder.m70967j(parent.getContext(), this.f63963b);
            }
            return RecycleViewHolder.m70968k(parent.getContext(), parent, this.f63964c);
        }
        return this.f63962a.onCreateViewHolder(parent, viewType);
    }
}
