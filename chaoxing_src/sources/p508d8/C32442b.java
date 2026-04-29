package p508d8;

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
public class C32442b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: e */
    public static final int f125453e = 100000;

    /* renamed from: f */
    public static final int f125454f = 200000;

    /* renamed from: g */
    public static final int f125455g = 300000;

    /* renamed from: a */
    public SparseArrayCompat<View> f125456a = new SparseArrayCompat<>();

    /* renamed from: b */
    public SparseArrayCompat<View> f125457b = new SparseArrayCompat<>();

    /* renamed from: c */
    public SparseArrayCompat<View> f125458c = new SparseArrayCompat<>();

    /* renamed from: d */
    public RecyclerView.Adapter f125459d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d8.b$a */
    public static class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    /* renamed from: B */
    public boolean m132081B(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof a) {
            return true;
        }
        return m132080A(viewHolder.getAdapterPosition());
    }

    /* renamed from: D */
    public void m132083D(View view) {
        int iIndexOfValue = this.f125457b.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f125457b.removeAt(iIndexOfValue);
        notifyItemRemoved(m132094v() + m132092t() + iIndexOfValue);
    }

    /* renamed from: E */
    public void m132084E(View view) {
        int iIndexOfValue = this.f125456a.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f125456a.removeAt(iIndexOfValue);
        notifyItemRemoved(iIndexOfValue);
    }

    /* renamed from: F */
    public void m132085F(View view) {
        int iIndexOfValue = this.f125458c.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f125458c.removeAt(iIndexOfValue);
        notifyItemRemoved(m132094v() + m132092t() + m132093u() + iIndexOfValue);
    }

    /* renamed from: n */
    public void m132086n(View view) {
        this.f125457b.put(m132093u() + 200000, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f125459d.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (m132081B(viewHolder)) {
            return;
        }
        this.f125459d.onBindViewHolder(viewHolder, i11 - m132094v(), list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View view = this.f125456a.get(i11);
        if (view != null) {
            return new a(view);
        }
        View view2 = this.f125457b.get(i11);
        if (view2 != null) {
            return new a(view2);
        }
        View view3 = this.f125458c.get(i11);
        return view3 != null ? new a(view3) : this.f125459d.onCreateViewHolder(viewGroup, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f125459d.onDetachedFromRecyclerView(recyclerView);
    }

    /* renamed from: p */
    public void m132088p(View view) {
        this.f125456a.put(m132094v() + 100000, view);
    }

    /* renamed from: r */
    public boolean m132090r(View view) {
        if (!this.f125458c.isEmpty()) {
            return false;
        }
        this.f125458c.put(m132096x() + 300000, view);
        return true;
    }

    /* renamed from: t */
    public final int m132092t() {
        return this.f125459d.getItemCount();
    }

    /* renamed from: u */
    public int m132093u() {
        return this.f125457b.size();
    }

    /* renamed from: v */
    public int m132094v() {
        return this.f125456a.size();
    }

    /* renamed from: w */
    public RecyclerView.Adapter m132095w() {
        return this.f125459d;
    }

    /* renamed from: x */
    public int m132096x() {
        return this.f125458c.size();
    }

    /* renamed from: z */
    public boolean m132098z(int i11) {
        return i11 >= 0 && i11 < m132094v();
    }

    public C32442b(Context context, RecyclerView.Adapter adapter) {
        this.f125459d = adapter;
    }

    /* renamed from: A */
    public boolean m132080A(int i11) {
        if (!m132098z(i11) && !m132097y(i11) && !m132082C(i11)) {
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public boolean m132082C(int i11) {
        if (i11 >= m132094v() + m132092t() + m132093u()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m132094v() + m132092t() + m132093u() + m132096x();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        if (m132080A(i11)) {
            return (-i11) - 1;
        }
        return this.f125459d.getItemId(i11 - m132094v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (m132098z(i11)) {
            return this.f125456a.keyAt(i11);
        }
        if (m132097y(i11)) {
            return this.f125457b.keyAt((i11 - m132094v()) - m132092t());
        }
        if (m132082C(i11)) {
            return this.f125458c.keyAt(((i11 - m132094v()) - m132092t()) - m132093u());
        }
        return this.f125459d.getItemViewType(i11 - m132094v());
    }

    /* renamed from: o */
    public void m132087o(View view) {
        m132086n(view);
        notifyItemInserted(((m132094v() + m132092t()) + m132093u()) - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m132081B(viewHolder)) {
            return this.f125459d.onFailedToRecycleView(viewHolder);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (m132081B(viewHolder)) {
            return;
        }
        this.f125459d.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m132081B(viewHolder)) {
            this.f125459d.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m132081B(viewHolder)) {
            this.f125459d.onViewRecycled(viewHolder);
        }
    }

    /* renamed from: q */
    public void m132089q(View view) {
        m132088p(view);
        notifyItemInserted(m132094v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: s */
    public void m132091s(View view) {
        if (m132090r(view)) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z11) {
        super.setHasStableIds(z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: y */
    public boolean m132097y(int i11) {
        if (i11 >= m132094v() + m132092t() && i11 < m132094v() + m132092t() + m132093u()) {
            return true;
        }
        return false;
    }
}
