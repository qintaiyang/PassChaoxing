package com.chaoxing.mobile.fanya;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class BaseArrayRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final int f42078d = 20000;

    /* renamed from: e */
    public static final int f42079e = 25000;

    /* renamed from: a */
    public SparseArrayCompat<View> f42080a = new SparseArrayCompat<>();

    /* renamed from: b */
    public SparseArrayCompat<View> f42081b = new SparseArrayCompat<>();

    /* renamed from: c */
    public InterfaceC12227c f42082c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter$a */
    public class C12225a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f42083a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f42084b;

        public C12225a(final GridLayoutManager val$gridLayoutManager, final GridLayoutManager.SpanSizeLookup val$spanSizeLookup) {
            this.f42083a = val$gridLayoutManager;
            this.f42084b = val$spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            int itemViewType = BaseArrayRecyclerViewAdapter.this.getItemViewType(position);
            if (BaseArrayRecyclerViewAdapter.this.f42080a.get(itemViewType) != null) {
                return this.f42083a.getSpanCount();
            }
            if (BaseArrayRecyclerViewAdapter.this.f42081b.get(itemViewType) != null) {
                return this.f42083a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f42084b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(position);
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter$b */
    public class C12226b extends RecyclerView.ViewHolder {
        public C12226b(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter$c */
    public interface InterfaceC12227c {
        /* renamed from: a */
        void mo26403a(View view);
    }

    /* renamed from: r */
    public abstract int mo26338r();

    /* renamed from: u */
    public abstract int mo26339u(int position);

    /* renamed from: x */
    public abstract void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position);

    /* renamed from: y */
    public abstract RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return this.f42080a.get(viewType) != null ? new C12226b(this.f42080a.get(viewType)) : this.f42081b.get(viewType) != null ? new C12226b(this.f42081b.get(viewType)) : mo26341y(parent, viewType);
    }

    /* renamed from: p */
    public void m47209p(View view) {
        this.f42081b.put(m47211s() + 25000, view);
    }

    /* renamed from: q */
    public void m47210q(View view) {
        this.f42080a.put(m47212t() + 20000, view);
    }

    /* renamed from: s */
    public int m47211s() {
        return this.f42081b.size();
    }

    /* renamed from: t */
    public int m47212t() {
        return this.f42080a.size();
    }

    /* renamed from: z */
    public void m47215z(InterfaceC12227c onFooterShowListener) {
        this.f42082c = onFooterShowListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m47212t() + mo26338r() + m47211s();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m47214w(position)) {
            return this.f42080a.keyAt(position);
        }
        if (m47213v(position)) {
            return this.f42081b.keyAt((position - m47212t()) - mo26338r());
        }
        return mo26339u(position - m47212t());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C12225a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (!m47214w(position)) {
            if (m47213v(position)) {
                InterfaceC12227c interfaceC12227c = this.f42082c;
                if (interfaceC12227c != null) {
                    interfaceC12227c.mo26403a(this.f42081b.valueAt((position - m47212t()) - mo26338r()));
                    return;
                }
                return;
            }
            mo26340x(holder, position - m47212t());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams;
        int layoutPosition = holder.getLayoutPosition();
        if ((m47214w(layoutPosition) || m47213v(layoutPosition)) && (layoutParams = holder.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    /* renamed from: v */
    public boolean m47213v(int pos) {
        if (pos >= m47212t() + mo26338r()) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public boolean m47214w(int pos) {
        if (pos < m47212t()) {
            return true;
        }
        return false;
    }
}
