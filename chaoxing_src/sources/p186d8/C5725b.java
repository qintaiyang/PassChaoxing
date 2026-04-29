package p186d8;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: d8.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5725b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f17768e = 100000;

    /* renamed from: f */
    public static final int f17769f = 200000;

    /* renamed from: g */
    public static final int f17770g = 300000;

    /* renamed from: a */
    public SparseArrayCompat<View> f17771a = new SparseArrayCompat<>();

    /* renamed from: b */
    public SparseArrayCompat<View> f17772b = new SparseArrayCompat<>();

    /* renamed from: c */
    public SparseArrayCompat<View> f17773c = new SparseArrayCompat<>();

    /* renamed from: d */
    public RecyclerView.Adapter f17774d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d8.b$a */
    public static class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    /* renamed from: B */
    public boolean m19243B(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof a) {
            return true;
        }
        return m19242A(viewHolder.getAdapterPosition());
    }

    /* renamed from: D */
    public void m19245D(View view) {
        int iIndexOfValue = this.f17772b.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f17772b.removeAt(iIndexOfValue);
        notifyItemRemoved(m19256v() + m19254t() + iIndexOfValue);
    }

    /* renamed from: E */
    public void m19246E(View view) {
        int iIndexOfValue = this.f17771a.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f17771a.removeAt(iIndexOfValue);
        notifyItemRemoved(iIndexOfValue);
    }

    /* renamed from: F */
    public void m19247F(View view) {
        int iIndexOfValue = this.f17773c.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f17773c.removeAt(iIndexOfValue);
        notifyItemRemoved(m19256v() + m19254t() + m19255u() + iIndexOfValue);
    }

    /* renamed from: n */
    public void m19248n(View view) {
        this.f17772b.put(m19255u() + f17769f, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f17774d.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (m19243B(viewHolder)) {
            return;
        }
        this.f17774d.onBindViewHolder(viewHolder, i9 - m19256v(), list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        View view = this.f17771a.get(i9);
        if (view != null) {
            return new a(view);
        }
        View view2 = this.f17772b.get(i9);
        if (view2 != null) {
            return new a(view2);
        }
        View view3 = this.f17773c.get(i9);
        return view3 != null ? new a(view3) : this.f17774d.onCreateViewHolder(viewGroup, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f17774d.onDetachedFromRecyclerView(recyclerView);
    }

    /* renamed from: p */
    public void m19250p(View view) {
        this.f17771a.put(m19256v() + 100000, view);
    }

    /* renamed from: r */
    public boolean m19252r(View view) {
        if (!this.f17773c.isEmpty()) {
            return false;
        }
        this.f17773c.put(m19258x() + 300000, view);
        return true;
    }

    /* renamed from: t */
    public final int m19254t() {
        return this.f17774d.getItemCount();
    }

    /* renamed from: u */
    public int m19255u() {
        return this.f17772b.size();
    }

    /* renamed from: v */
    public int m19256v() {
        return this.f17771a.size();
    }

    /* renamed from: w */
    public RecyclerView.Adapter m19257w() {
        return this.f17774d;
    }

    /* renamed from: x */
    public int m19258x() {
        return this.f17773c.size();
    }

    /* renamed from: z */
    public boolean m19260z(int i9) {
        return i9 >= 0 && i9 < m19256v();
    }

    public C5725b(Context context, RecyclerView.Adapter adapter) {
        this.f17774d = adapter;
    }

    /* renamed from: A */
    public boolean m19242A(int i9) {
        if (!m19260z(i9) && !m19259y(i9) && !m19244C(i9)) {
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public boolean m19244C(int i9) {
        if (i9 >= m19256v() + m19254t() + m19255u()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m19256v() + m19254t() + m19255u() + m19258x();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i9) {
        if (m19242A(i9)) {
            return (-i9) - 1;
        }
        return this.f17774d.getItemId(i9 - m19256v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i9) {
        if (m19260z(i9)) {
            return this.f17771a.keyAt(i9);
        }
        if (m19259y(i9)) {
            return this.f17772b.keyAt((i9 - m19256v()) - m19254t());
        }
        if (m19244C(i9)) {
            return this.f17773c.keyAt(((i9 - m19256v()) - m19254t()) - m19255u());
        }
        return this.f17774d.getItemViewType(i9 - m19256v());
    }

    /* renamed from: o */
    public void m19249o(View view) {
        m19248n(view);
        notifyItemInserted(((m19256v() + m19254t()) + m19255u()) - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m19243B(viewHolder)) {
            return this.f17774d.onFailedToRecycleView(viewHolder);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (m19243B(viewHolder)) {
            return;
        }
        this.f17774d.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m19243B(viewHolder)) {
            this.f17774d.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m19243B(viewHolder)) {
            this.f17774d.onViewRecycled(viewHolder);
        }
    }

    /* renamed from: q */
    public void m19251q(View view) {
        m19250p(view);
        notifyItemInserted(m19256v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: s */
    public void m19253s(View view) {
        if (m19252r(view)) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z9) {
        super.setHasStableIds(z9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: y */
    public boolean m19259y(int i9) {
        if (i9 >= m19256v() + m19254t() && i9 < m19256v() + m19254t() + m19255u()) {
            return true;
        }
        return false;
    }
}
